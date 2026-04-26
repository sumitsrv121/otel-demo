package org.sumit.srv.otel;

import io.micrometer.observation.annotation.Observed;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class HomeController {
    private static final Logger log = LoggerFactory.getLogger(HomeController.class);


    @GetMapping("/")
    @Observed(name = "my-operation")
    public String home() {
        log.info("Home endpoint called");
        return "Hello World!";
    }

    @GetMapping("/greet/{name}")
    public String greet(@PathVariable("name") String name) {
        log.info("Greeting user: {}", name);
        simulateWork(50L);
        return String.format("Hello, %s", name);
    }

    @GetMapping("/slow")
    public String slow() {
        log.info("Starting slow operation");
        simulateWork(500L);
        log.info("Slow operation is complete!");
        return "Done!";
    }

    private void simulateWork(Long duration) {
        try {
            Thread.sleep(duration);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

}
