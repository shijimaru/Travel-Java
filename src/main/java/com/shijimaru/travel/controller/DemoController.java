package com.shijimaru.travel.controller;

import com.shijimaru.travel.dto.EchoResponse;
import com.shijimaru.travel.dto.HelloResponse;
import com.shijimaru.travel.service.DemoService;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@Validated
public class DemoController {

    private final DemoService demoService;

    public DemoController(DemoService demoService) {
        this.demoService = demoService;
    }

    @GetMapping("/hello")
    public HelloResponse helloResponse(){
        return demoService.hello();
    }

    @GetMapping("/echo")
    public EchoResponse echoResponse(@RequestParam @NotBlank @Size(max = 30) String text){
        return demoService.echo(text);
    }

}
