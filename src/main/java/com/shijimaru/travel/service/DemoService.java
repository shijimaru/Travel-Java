package com.shijimaru.travel.service;

import com.shijimaru.travel.dto.EchoResponse;
import com.shijimaru.travel.dto.HelloResponse;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

@Service
public class DemoService {
    public HelloResponse hello(){
        String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm"));
        return new HelloResponse("Hello", LocalTime.now().toString());
    }

    public EchoResponse echo(String text){
        return new EchoResponse(text);
    }
}
