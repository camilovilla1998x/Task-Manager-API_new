package com.taskmanager.domain.repository;

import com.taskmanager.domain.entity.User;
import com.taskmanager.domain.enums.UserStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {

    /**
     * Busca un usuario por email.
     *
     * @param email el email del usuario
     * @return Optional con el usuario si existe, vacío si no
     */
    Optional<User> findByEmail(String email);

    /**
     * Verifica si existe un usuario con el email dado.
     * Útil para validaciones de email duplicado.
     *
     * @param email el email a verificar
     * @return true si existe, false si no
     */
    boolean existsByEmail(String email);

    /**
     * Busca todos los usuarios con un status específico.
     *
     * @param status el status del usuario
     * @return lista de usuarios con ese status
     */
    List<User> findByStatus(UserStatus status);

    /**
     * Verifica si existe un usuario con el email dado,
     * EXCLUYENDO un id específico.
     * Útil para validar email único en actualizaciones.
     *
     * @param email el email a verificar
     * @param id el id del usuario a excluir
     * @return true si existe otro usuario con ese email
     */
    boolean existsByEmailAndIdNot(String email, Long id);
}
