package org.example.springresttemplate.model;

import lombok.Builder;
import lombok.Data;

@Data

public class Company {
    /*
    {
    "name": "Romaguera-Crona",
    "catchPhrase": "Multi-layered client-server neural-net",
    "bs": "harness real-time e-markets"
    }
    */
    String namel;
    String catchPhrase;
    String bs;

    Company() {

    }
}
