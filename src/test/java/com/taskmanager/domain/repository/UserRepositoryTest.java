package com.taskmanager.domain.repository;


import com.taskmanager.domain.entity.User;
import com.taskmanager.domain.enums.UserStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
public class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void shouldSaveAndFindUser() {
        // Given
        User user = User.builder()
                .firstName("Juan")
                .lastName("Pérez")
                .email("juan@example.com")
                .status(UserStatus.ACTIVE)
                .build();

        // When
        User saved = userRepository.save(user);

        // Then
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getCreatedAt()).isNotNull();
        assertThat(saved.getUpdatedAt()).isNotNull();
    }

    @Test
    void shouldFindByEmail() {
        // Given
        User user = User.builder()
                .firstName("Juan")
                .lastName("Pérez")
                .email("juan@example.com")
                .status(UserStatus.ACTIVE)
                .build();
        userRepository.save(user);

        // When
        Optional<User> found = userRepository.findByEmail("juan@example.com");

        // Then
        assertThat(found).isPresent();
        assertThat(found.get().getFirstName()).isEqualTo("Juan");
    }

    @Test
    void shouldReturnTrueWhenEmailExists() {
        // Given
        User user = User.builder()
                .firstName("Juan")
                .lastName("Pérez")
                .email("juan@example.com")
                .status(UserStatus.ACTIVE)
                .build();
        userRepository.save(user);

        // When
        boolean exists = userRepository.existsByEmail("juan@example.com");

        // Then
        assertThat(exists).isTrue();
    }
}
