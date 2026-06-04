package com.tobi.SpringDemo.Controller;

// import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
// import org.springframework.web.bind.annotation.ResponseBody;

@RestController
public class HelloController {
    @RequestMapping("/")
    // @ResponseBody
    public String generate() {
        return "Hello World";
    }
}
