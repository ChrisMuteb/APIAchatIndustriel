package com.lasuperbe.APIAchatIndustriel.controller;

import com.lasuperbe.APIAchatIndustriel.exception.APIAchatIndustrielBadRequestException;
import com.lasuperbe.APIAchatIndustriel.exception.APIAchatIndustrielUnAuthorizedException;
import com.lasuperbe.APIAchatIndustriel.exception.APIAchatIndustrielValidationErrorException;
import com.lasuperbe.APIAchatIndustriel.model.dto.APIAchatIndustrielAuthLogin;
import com.lasuperbe.APIAchatIndustriel.model.dto.APIAchatIndustrielAuthSignup;
import com.lasuperbe.APIAchatIndustriel.model.dto.APIAchatIndustrileAuthResponse;
import com.lasuperbe.APIAchatIndustriel.util.APIAchatIndustrielUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@RestController
@RequestMapping("/v1/auth")
public class APIAchatIndustrielAuthController {

    @PostMapping("/signup")
    public String signup(@RequestBody APIAchatIndustrielAuthSignup apiAchatIndustrielAuthSignup) throws APIAchatIndustrielValidationErrorException, APIAchatIndustrielBadRequestException {

        if(apiAchatIndustrielAuthSignup == null || apiAchatIndustrielAuthSignup.getUsername().isBlank() || apiAchatIndustrielAuthSignup.getPassword().isBlank() || apiAchatIndustrielAuthSignup.getEmail().isBlank())
            throw new APIAchatIndustrielBadRequestException("No respect of field constraint");

        String username = apiAchatIndustrielAuthSignup.getUsername();
        String password = apiAchatIndustrielAuthSignup.getPassword();
        String email = apiAchatIndustrielAuthSignup.getEmail();

        Pattern pattern = Pattern.compile("[a-z]*");
        Pattern pattern_email = Pattern.compile("^(.+)@(\\S+)$");
        Matcher matcher = pattern.matcher(username.toLowerCase());
        Matcher matcher_email = pattern_email.matcher(email);
        if(!matcher.matches() || !matcher_email.matches())
            throw new APIAchatIndustrielValidationErrorException("Fields must not be empty");

        Map<String, String> users = APIAchatIndustrielUtils.userTable();
        users.put(username, password);

        return "Account created!";
    }

    @PostMapping("/login")
    public ResponseEntity<APIAchatIndustrileAuthResponse> login(@RequestBody APIAchatIndustrielAuthLogin apiAchatIndustrielAuthLogin) throws APIAchatIndustrielBadRequestException, APIAchatIndustrielValidationErrorException, APIAchatIndustrielUnAuthorizedException {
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

        String contenue = APIAchatIndustrielUtils.contenueToBase64URL(username);
        String signature = APIAchatIndustrielUtils.signatureHashMac(contenue);
        String token = APIAchatIndustrielUtils.generateToken(contenue, signature);

        APIAchatIndustrileAuthResponse apiAchatIndustrileAuthResponse = new APIAchatIndustrileAuthResponse();
        apiAchatIndustrileAuthResponse.setAccessToken(token);
        apiAchatIndustrileAuthResponse.setExpiresIn("3600");
        apiAchatIndustrileAuthResponse.setTokenType("Bearer");

        return ResponseEntity.status(HttpStatus.OK).body(apiAchatIndustrileAuthResponse);
    }
}
