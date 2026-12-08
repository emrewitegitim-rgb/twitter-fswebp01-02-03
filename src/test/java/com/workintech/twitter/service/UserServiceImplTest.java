package com.workintech.twitter.service;

import com.workintech.twitter.dto.UserResponse;
import com.workintech.twitter.entity.User;
import com.workintech.twitter.exception.TwitterException;
import com.workintech.twitter.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    private UserServiceImpl userService;

    private User user;

    @BeforeEach
    void setUp() {
        userService = new UserServiceImpl(userRepository, passwordEncoder);

        user = new User();
        user.setId(1L);
        user.setUsername("EmreSahiner");
        user.setEmail("emre@wit.com.tr");
        user.setPassword("encoded-password");
        user.setAuthority("ADMIN");
    }

    // ---------- findByEmail (via getByEmail / loadUserByUsername) ----------

    @Test
    void getByEmail_returnsUserResponse_whenUserExists() {
        when(userRepository.findByEmail("emre@wit.com.tr")).thenReturn(Optional.of(user));

        UserResponse response = userService.getByEmail("emre@wit.com.tr");

        assertThat(response.id()).isEqualTo(1L);
        assertThat(response.username()).isEqualTo("EmreSahiner");
        assertThat(response.email()).isEqualTo("emre@wit.com.tr");
        verify(userRepository).findByEmail("emre@wit.com.tr");
    }

    @Test
    void getByEmail_throws_whenUserDoesNotExist() {
        when(userRepository.findByEmail("missing@wit.com.tr")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> userService.getByEmail("missing@wit.com.tr"))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("User not found with this email");
    }

    @Test
    void loadUserByUsername_returnsUserDetailsWithStoredAuthority() {
        when(userRepository.findByEmail("emre@wit.com.tr")).thenReturn(Optional.of(user));

        UserDetails details = userService.loadUserByUsername("emre@wit.com.tr");

        assertThat(details.getUsername()).isEqualTo("emre@wit.com.tr");
        assertThat(details.getPassword()).isEqualTo("encoded-password");
        assertThat(details.getAuthorities())
                .extracting(GrantedAuthority::getAuthority)
                .containsExactly("ADMIN");
    }

    @Test
    void loadUserByUsername_throwsUsernameNotFound_whenUserDoesNotExist() {
        when(userRepository.findByEmail("missing@wit.com.tr")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> userService.loadUserByUsername("missing@wit.com.tr"))
                .isInstanceOf(UsernameNotFoundException.class)
                .hasMessageContaining("missing@wit.com.tr");
    }

    // ---------- createUser ----------

    @Test
    void createUser_encodesPasswordAndSavesUser() {
        User request = new User();
        request.setUsername("EmreSahiner");
        request.setEmail("emre@wit.com.tr");
        request.setPassword("12345678");
        request.setAuthority("ADMIN");

        when(passwordEncoder.encode("12345678")).thenReturn("encoded-password");
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> {
            User saved = invocation.getArgument(0);
            saved.setId(1L);
            return saved;
        });

        UserResponse response = userService.createUser(request);

        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
        verify(userRepository).save(captor.capture());
        User saved = captor.getValue();

        assertThat(saved.getUsername()).isEqualTo("EmreSahiner");
        assertThat(saved.getEmail()).isEqualTo("emre@wit.com.tr");
        assertThat(saved.getPassword()).isEqualTo("encoded-password");
        assertThat(saved.getAuthority()).isEqualTo("ADMIN");

        assertThat(response).isEqualTo(new UserResponse(1L, "EmreSahiner", "emre@wit.com.tr"));
    }

    @Test
    void createUser_throwsConflict_whenEmailAlreadyExists() {
        User request = new User();
        request.setEmail("emre@wit.com.tr");
        request.setPassword("12345678");
        when(userRepository.findByEmail("emre@wit.com.tr")).thenReturn(Optional.of(user));

        assertThatThrownBy(() -> userService.createUser(request))
                .isInstanceOf(TwitterException.class)
                .hasMessageContaining("emre@wit.com.tr")
                .extracting(e -> ((TwitterException) e).getStatus())
                .isEqualTo(HttpStatus.CONFLICT);
        verify(passwordEncoder, never()).encode(any());
        verify(userRepository, never()).save(any());
    }

    @Test
    void createUser_doesNotSave_whenPasswordEncodingFails() {
        User request = new User();
        request.setPassword("12345678");
        when(passwordEncoder.encode("12345678")).thenThrow(new IllegalStateException("encoder down"));

        assertThatThrownBy(() -> userService.createUser(request))
                .isInstanceOf(IllegalStateException.class);
        verify(userRepository, never()).save(any());
    }
}
