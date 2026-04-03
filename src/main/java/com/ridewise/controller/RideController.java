package com.ridewise.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/rides")
public class RideController {

    @GetMapping
    public String test() {
        return "RideWise API Running";
    }
}
