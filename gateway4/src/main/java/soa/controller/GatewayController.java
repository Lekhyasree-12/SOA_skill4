package soa.controller;

import org.springframework.web.bind.annotation.*;
import soa.service.GatewayService;

@RestController
@RequestMapping("/gateway")
public class GatewayController {

    private final GatewayService gatewayService;

    public GatewayController(GatewayService gatewayService) {
        this.gatewayService = gatewayService;
    }

    // 1. Signup
    @PostMapping("/signup")
    public Object signup(@RequestBody String request) {

        return gatewayService.invokePostService(
                "signupmodule1",
                "signup",
                request
        );
    }

    // 2. Login
    @PostMapping("/login")
    public Object login(@RequestBody String request) {

        return gatewayService.invokePostService(
                "loginmodule1",
                "login",
                request
        );
    }

    // 3. Get user from SignupModule
    @GetMapping("/signup/{username}")
    public Object getUser(@PathVariable String username) {

        return gatewayService.invokeService(
                "signupmodule1",
                "signup/" + username
        );
    }

    // 4. Get account by username - JWT required
    @GetMapping("/account/{username}")
    public Object getAccount(
            @PathVariable String username,
            @RequestHeader("Authorization") String token) {

        return gatewayService.invokeServiceWithToken(
                "accountmodule",
                "account/" + username,
                token
        );
    }
}