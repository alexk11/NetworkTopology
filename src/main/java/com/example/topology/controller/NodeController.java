package com.example.topology.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/node")
public class NodeController {

    private final Logger LOGGER = LoggerFactory.getLogger(this.getClass());

    private final static String STATIC_DATA = "ip_\n\n";

    @GetMapping(path = "/{input}")
    public ResponseEntity<String> getData(@PathVariable String input) {
        LOGGER.info("GET request received with the input = {}", input);
        return ResponseEntity.ok().body(STATIC_DATA + input);
    }

    @PostMapping(path = "/setValue")
    public ResponseEntity<String> addData(@RequestBody String data) {
        //return ResponseEntity.ok().body(this.service.processData(data));
        return ResponseEntity.ok().body("smth");
    }

}

