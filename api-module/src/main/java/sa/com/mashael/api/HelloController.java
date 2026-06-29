package sa.com.mashael.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * A simple REST Controller to verify that our API module is up and running.
 */
@RestController
public class HelloController {

    @GetMapping("/api/hello")
    public String sayHello() {
        return "Hello World! Your Maven Multi-Module Enterprise Application is running successfully.";
    }
}