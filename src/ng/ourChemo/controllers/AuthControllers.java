package ng.ourChemo.controllers;

import ng.ourChemo.dtos.requests.DeleteUserRequest;
import ng.ourChemo.dtos.requests.LoginUserRequest;
import ng.ourChemo.dtos.requests.LogoutUserRequest;
import ng.ourChemo.dtos.requests.RegisterUserRequest;
import ng.ourChemo.dtos.responses.DeleteUserResponse;
import ng.ourChemo.dtos.responses.LoginUserResponse;
import ng.ourChemo.dtos.responses.LogoutUserResponse;
import ng.ourChemo.dtos.responses.RegisterUserResponse;
import ng.ourChemo.services.AuthServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthControllers {

    @Autowired
    private AuthServices authServices;

//    @GetMapping("/test")
//    public String test() {
//        return "Auth controller is working!";
//    }

    @PostMapping("/register")
    public RegisterUserResponse registerChemist(
            @RequestBody RegisterUserRequest registerUserRequest) {

        return authServices.registerUser(registerUserRequest);
    }

    @PostMapping("/login")
    public LoginUserResponse loginChemist(@RequestBody LoginUserRequest loginUserRequest) {
        return authServices.loginUser(loginUserRequest);
    }

    @PostMapping("/logout")
    public LogoutUserResponse logoutChemist(@RequestBody LogoutUserRequest logoutUserRequest) {
        return authServices.logoutUser(logoutUserRequest);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<DeleteUserResponse> deleteUser(@RequestBody DeleteUserRequest deleteUserRequest) {
        DeleteUserResponse response = authServices.deleteUser(deleteUserRequest);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}