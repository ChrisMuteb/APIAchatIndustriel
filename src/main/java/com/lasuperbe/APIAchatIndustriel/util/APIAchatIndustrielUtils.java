package com.lasuperbe.APIAchatIndustriel.util;

import com.google.common.hash.Hashing;
import jakarta.persistence.criteria.From;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

public class APIAchatIndustrielUtils {

    public static final String SECRET = "XRY123DFG654UVE";

    // Design a token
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

    // Reverse engineer token
    public static String[] splitGeneratedToken(String generatedToken){
        String value = generatedToken.substring(7);
        return value.split("\\.");
    }

    public static String FromBase64URLToString(String base64Url){
        byte[] decodedBytes = Base64.getDecoder().decode(base64Url);
        return new String(decodedBytes);
    }

    public static Boolean isSha256Equals(String receivedSignature, String contenue){

        String signedOriginalContenue = signatureHashMac(contenue);
        return receivedSignature.equals(signedOriginalContenue);
    }

    public static Map<String, String> userTable(){
        Map<String, String> users = new HashMap<>();
        users.put("cka", "cka");
        users.put("ibnd", "ibnd");
        return users;
    }
}
