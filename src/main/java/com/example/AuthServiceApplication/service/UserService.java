package com.example.AuthServiceApplication.service;



import com.example.AuthServiceApplication.dto.request.UserRequest;
import com.example.AuthServiceApplication.dto.response.UserResponse;

import java.util.List;

public interface UserService {

    UserResponse registerUser(UserRequest request);

    UserResponse getUser(Long id);

    List<UserResponse> getAllUsers();

    UserResponse updateUser(Long id, UserRequest request);

    void deleteUser(Long id);
}

