package com.treina.service;

import com.treina.dto.UserRequest;
import com.treina.dto.UserResponse;
import com.treina.model.User;
import com.treina.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository  userRepository;

    public UserResponse create(UserRequest userRequest){
        User user = new User(userRequest.getName(), userRequest.getEmail());

        return new UserResponse(userRequest.getName(), userRequest.getEmail());
    }
    public void delete (Long id){
        userRepository.deleteById(id);
    }
   public Optional<User> findById(Long id){
    return userRepository.findById(id);
   }
}
