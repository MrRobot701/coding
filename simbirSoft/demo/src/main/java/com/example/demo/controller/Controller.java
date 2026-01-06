package com.example.demo.controller;

import com.example.demo.annotations.Example;
import com.example.demo.model.DummyModel;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
public class Controller {

    @Example(author = "Me",
            date = "22.8.1488",
            reviewers = {"fucker1", "fucker2"})
    @Example(author = "Me",
            date = "22.8.1488",
            reviewers = {"fucker1", "fucker2"})
    @GetMapping("/nigger")
    public String supBitch() {
        return "What's up nigger?";
    }

    @GetMapping("/niggerByName")
    public String messageByName(@RequestParam(value = "name", required = true) String name,
                                @RequestParam(name = "age", required = false) Integer age) {
        String result = "The nigger's name " + name + "!";
        result = age != null ? result + "<br>This nigger is " + age + " years old": result;
        return result;
    }

    @GetMapping("/niggerBy{name}Name")
    public String messageByName(@PathVariable(value = "name")String name) {
        return "Asuh " + name + ", wow yankee with no brim bruh!";
    }

    @PostMapping(value = "/realNigger", produces = MediaType.TEXT_PLAIN_VALUE)
    public String message(@RequestBody DummyModel model) {
        return "fuck you " + model.getName() + " !";
    }

    @PostMapping(value = "/realNigger", produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public DummyModel messageWithJSON(@RequestBody DummyModel model) {
        if ("Andrey".equals(model.getName())) {
            model.setSex('m');
        }
        return model;
    }
}
