package hello.hello_spring.controller;

import org.springframework.core.io.ClassPathResource;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import java.io.IOException;

@RestController
public class JsonController {

    @GetMapping(value = "/{filename}", produces = MediaType.APPLICATION_JSON_VALUE)
    public byte[] serveFile(@PathVariable String filename) throws IOException {
        ClassPathResource res = new ClassPathResource("static/" + filename);

        return res.getInputStream().readAllBytes();
    }
}
