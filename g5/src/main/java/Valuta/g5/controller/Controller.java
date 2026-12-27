package Valuta.g5.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST-kontroller som hanterar alla inkommande HTTP-anrop från frontend.
 * @author Carl Rydengård
 */
@RestController
@RequestMapping("/backend")
public class Controller {

    @GetMapping("/function")
    public void Hej(){
    }
}