package br.edu.atitus.greetingservice.controllers;

import br.edu.atitus.greetingservice.model.Person;
import br.edu.atitus.greetingservice.service.GreetingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/greeting")
public class GreetingController {

    private final GreetingService service;

    public GreetingController(GreetingService service) {
        this.service = service;
    }

    @GetMapping
    public String greetDefault() {
        return service.greet(null);
    }

    @GetMapping("/{name}")
    public String greetByName(@PathVariable String name) {
        return service.greet(name);
    }

    @PostMapping
    public String greetPost(@RequestBody Person person) {
        return service.greet(person.getName());
    }
}