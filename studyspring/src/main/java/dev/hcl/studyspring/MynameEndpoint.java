package dev.hcl.studyspring;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class MynameEndpoint {
    @GetMapping("/doom")
    String movie()
    {
        return("I AM DOOM");
    }
}
