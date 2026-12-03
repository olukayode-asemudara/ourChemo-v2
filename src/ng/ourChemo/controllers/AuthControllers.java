package ng.ourChemo.controllers;

import ng.ourChemo.dtos.requests.DeleteUserRequest;
import ng.ourChemo.dtos.requests.LoginUserRequest;
import ng.ourChemo.dtos.requests.LogoutUserRequest;
import ng.ourChemo.dtos.requests.RegisterUserRequest;
import ng.ourChemo.dtos.requests.UpdateUserRequest;
import ng.ourChemo.dtos.responses.DeleteUserResponse;
import ng.ourChemo.dtos.responses.LoginUserResponse;
import ng.ourChemo.dtos.responses.LogoutUserResponse;
import ng.ourChemo.dtos.responses.RegisterUserResponse;
import ng.ourChemo.dtos.responses.UpdateUserResponse;
import ng.ourChemo.services.AuthServices;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthControllers {

    private final AuthServices authServices;

    public AuthControllers(AuthServices authServices) {
        this.authServices = authServices;
    }

    @PostMapping("/register")
    public RegisterUserResponse registerChemist(@RequestBody RegisterUserRequest registerUserRequest) {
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

    @PutMapping("/update")
    public UpdateUserResponse updateChemist(@RequestBody UpdateUserRequest updateUserRequest) {
        return authServices.updateUser(updateUserRequest);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<DeleteUserResponse> deleteUser(@RequestBody DeleteUserRequest deleteUserRequest) {
        DeleteUserResponse response = authServices.deleteUser(deleteUserRequest);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
