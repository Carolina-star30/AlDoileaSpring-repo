package com.example.demo.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProiectController {

    @GetMapping("/sal")
    public String mess() {
      return "Salutarrreee  la totiii!!";
    }
}
