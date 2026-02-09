package org.example.springresttemplate.service;

import org.example.springresttemplate.interfaces.UserService;
import org.example.springresttemplate.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
public class UseService implements UserService {

    @Autowired
    private RestTemplate restTemplate;

    private final String baseUrl = "https://jsonplaceholder.typicode.com";

    @Override
    public List<User> listAllUsers() {
        String url = baseUrl + "/users";
        //ResponseEntity<User[]> entity = restTemplate.getForEntity(url, User[].class);
        User[] users = restTemplate.getForObject(url, User[].class);
        return Arrays.asList(users);
    }

    @Override
    public User getUserById(int id) {
        String url = baseUrl + "/users/{id}";
        User user = restTemplate.getForObject(url, User.class);
        return user;
    }
}
