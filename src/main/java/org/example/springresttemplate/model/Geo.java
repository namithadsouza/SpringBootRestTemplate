package org.example.springresttemplate.model;

import lombok.Builder;
import lombok.Data;

@Data
public class Geo {
    /*
     {
      "lat": "-37.3159",
      "lng": "81.1496"
    }
     */
    String lat;
    String lng;

    Geo() {

    }
}
