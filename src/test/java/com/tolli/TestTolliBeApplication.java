package com.tolli;

import org.springframework.boot.SpringApplication;

public class TestTolliBeApplication {

    public static void main(String[] args) {
        SpringApplication.from(TolliBeApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
