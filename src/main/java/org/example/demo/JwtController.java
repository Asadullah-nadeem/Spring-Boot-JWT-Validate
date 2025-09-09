package org.example.demo;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class JwtController {

    @GetMapping("/generate")
    public String generateToken(@RequestParam String username){
        return JwtUtil.generateToken(username);
    }

    @GetMapping("/validate")
    public String validateToken(@RequestParam String token){
        boolean valid = JwtUtil.validateTime(token);
        if (valid){
            return "Valid Token For User: " + JwtUtil.getUsername(token);
        }else {
            return "Invalid Token";
        }
    }
}

//GET http://localhost:8080/api/generate?username=asadullah
// GET http://localhost:8080/api/validate?token=<paste_token_here>