package com.logger.logger;

import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.slf4j.Logger;


public class hellocontroller {
    private static Logger logger = (Logger) LoggerFactory.getLogger(hellocontroller.class);

    @GetMapping("/hello")
    public String hello() {
        logger.info("Recieved request for /hello");
        logger.debug("processing /hellocontroller.....");
        return "Hello , SPRING BOOT APP this is logging";
    }

}
