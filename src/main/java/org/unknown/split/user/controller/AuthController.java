package org.unknown.split.user.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.unknown.split.common.shared.GlobalDTO;
import org.unknown.split.user.service.IUserService;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class AuthController {

    private IUserService userService;

    @PostMapping("/register")
    public ResponseEntity<GlobalDTO<String>> register(){
        //TODO: create the register (register aspect, token generation, and user saving)
        return ResponseEntity.ok().body(new GlobalDTO<>("", "", true));
    }
}
