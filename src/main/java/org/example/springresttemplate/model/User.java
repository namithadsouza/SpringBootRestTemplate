package org.example.springresttemplate.model;

import lombok.Builder;
import lombok.Data;

@Data

public class User {
    /*
    {
  "id": 1,
  "name": "Leanne Graham",
  "username": "Bret",
  "email": "Sincere@april.biz",
  "address":
  },
  "phone": "1-770-736-8031 x56442",
  "website": "hildegard.org",
  "company":
}
     */
    int id;
    String name;
    String username;
    String email;
    Address address;
    String phone;
    String website;
    Company company;

    User(){

    }
}
