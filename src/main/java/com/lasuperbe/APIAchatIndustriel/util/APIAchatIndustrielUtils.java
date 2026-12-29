package com.lasuperbe.APIAchatIndustriel.util;

import com.google.common.hash.Hashing;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

public class APIAchatIndustrielUtils {

    public static final String SECRET = "XRY123DFG654UVE";

    public static String contenueToBase64URL(String contenue){
        return Base64.getEncoder().encodeToString(contenue.getBytes(StandardCharsets.UTF_8));
    }

    public static String signatureHashMac(String contenue){
        String input = contenue + SECRET;
        return Hashing.sha256().hashString(input, StandardCharsets.UTF_8).toString();
    }

    public static String generateToken(String contenue, String signature){
        return contenue + "." + signature;
    }

    public static Map<String, String> userTable(){
        Map<String, String> users = new HashMap<>();
        users.put("cka", "cka");
        users.put("ibnd", "ibnd");
        return users;
    }
}
