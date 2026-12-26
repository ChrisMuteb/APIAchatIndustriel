package com.lasuperbe.APIAchatIndustriel.controller;

import com.lasuperbe.APIAchatIndustriel.exception.APIAchatIndustrielBadRequestException;
import com.lasuperbe.APIAchatIndustriel.exception.APIAchatIndustrielUnAuthorizedException;
import com.lasuperbe.APIAchatIndustriel.exception.APIAchatIndustrielValidationErrorException;
import com.lasuperbe.APIAchatIndustriel.model.dto.APIAchatIndustrielAuthLogin;
import org.springframework.web.bind.annotation.*;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@RestController
@RequestMapping("/v1/auth")
public class APIAchatIndustrielAuthController {

    @PostMapping("/login")
    public String login(@RequestBody APIAchatIndustrielAuthLogin apiAchatIndustrielAuthLogin) throws APIAchatIndustrielBadRequestException, APIAchatIndustrielValidationErrorException, APIAchatIndustrielUnAuthorizedException {
        String username = apiAchatIndustrielAuthLogin.getUsername();
        String password = apiAchatIndustrielAuthLogin.getPassword();

        if(apiAchatIndustrielAuthLogin == null || username.isBlank() || password.isBlank())
            throw new APIAchatIndustrielBadRequestException("username or password must be filled");

        Pattern pattern = Pattern.compile("[a-z]*");
        Matcher matcher = pattern.matcher(username.toLowerCase());
        if(!matcher.matches())
            throw new APIAchatIndustrielValidationErrorException("Does not match the pattern expected");

        if(!username.equals("cka") || !password.equals("cka"))
            throw new APIAchatIndustrielUnAuthorizedException("Failure to connect");



        return "login in successfully: now return a token";
    }
}
