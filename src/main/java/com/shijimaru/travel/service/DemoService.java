package com.shijimaru.travel.service;

import com.shijimaru.travel.dto.EchoResponse;
import com.shijimaru.travel.dto.HelloResponse;
import org.springframework.stereotype.Service;

import java.time.LocalTime;

@Service
public class DemoService {
    public HelloResponse hello(){
        return new HelloResponse("Hello", LocalTime.now().toString());
    }

    public EchoResponse echo(String text){
        return new EchoResponse(text);
    }
}
