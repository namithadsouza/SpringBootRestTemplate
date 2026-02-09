package org.example.springresttemplate;

import lombok.extern.slf4j.Slf4j;
import org.example.springresttemplate.model.User;
import org.example.springresttemplate.service.UseService;
import org.slf4j.Logger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@Slf4j
@SpringBootApplication
public class SpringRestTemplateApplication {

    public static void main(String[] args) {
        ApplicationContext applicationContext = SpringApplication.run(SpringRestTemplateApplication.class, args);
        UseService useService = applicationContext.getBean(UseService.class);
        List<User> users = useService.listAllUsers();
        log.info(String.valueOf(users.get(1)));
    }

}
