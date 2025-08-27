package com.Ed.RegisterUser.business;

import com.Ed.RegisterUser.infrastructure.entitys.User;
import com.Ed.RegisterUser.infrastructure.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public void saveUser(User user){
        repository.saveAndFlush(user);
    }

    public User searchUserEmail(String email){

        return repository.findByEmail(email).orElseThrow(
                () -> new RuntimeException("Email não encontrado")
        );
    }

    public void deleteUserEmail(String email){
        repository.deleteByEmail(email);
    }

    public void updateUserId(Integer id, User user){
        User usuarioEntity = repository.findById(id).orElseThrow(() ->
                new RuntimeException("Usuario não encontrado"));

        User userUpdated = User.builder()
                .email(user.getEmail() != null ? user.getEmail() :
                        usuarioEntity.getEmail())

                .nome(user.getNome() != null ? user.getNome() :
                        usuarioEntity.getNome())

                .id(usuarioEntity.getId())
                .build();

        repository.saveAndFlush(userUpdated);
    }
}
