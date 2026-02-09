package org.example.springresttemplate.interfaces;

import org.example.springresttemplate.model.User;

import java.util.List;


public interface UserService {
    List<User> listAllUsers();

    User getUserById(int id);
}
