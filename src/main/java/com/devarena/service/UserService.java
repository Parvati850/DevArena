package com.devarena.service;

import com.devarena.dto.UserRegistrationDTO;
import com.devarena.entity.User;

public interface UserService {
    User registerUser(UserRegistrationDTO registrationDTO);
    User findByUsername(String username);
}
