package com.alison.spring_boot.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import static java.lang.System.*;

//@RestController para Controllers
@RestController
@RequestMapping("/v1/app")
public class helloWord {

    @GetMapping("list")
    public String hello() {
        return "Olá word!";
    }

    //value = {/id} para id na url
    @GetMapping(value = "/{id}" )
    //@ResponseStatus(HttpStatus.ok) para status e o code
    @ResponseStatus(HttpStatus.OK)
    public String listProduct(@PathVariable("id") String pp){
        return "product do id " + pp;
    }

    @PostMapping("/send")
    @ResponseStatus(HttpStatus.CREATED)
    //@RequestBidy para json no corpo
    public String send(@RequestBody String json) {
        return  json;

    }


}
