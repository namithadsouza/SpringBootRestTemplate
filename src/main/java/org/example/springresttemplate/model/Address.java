package org.example.springresttemplate.model;

import lombok.Builder;
import lombok.Data;

@Data

public class Address {
    /*
    {
    "street": "Kulas Light",
    "suite": "Apt. 556",
    "city": "Gwenborough",
    "zipcode": "92998-3874",
    "geo":
    }
     */
    String street;
    String suite;
    String city;
    String zipcode;
    Geo geo;

    Address() {
    }

}
