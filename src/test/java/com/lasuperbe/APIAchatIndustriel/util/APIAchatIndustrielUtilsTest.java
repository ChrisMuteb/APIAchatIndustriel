package com.lasuperbe.APIAchatIndustriel.util;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static com.lasuperbe.APIAchatIndustriel.util.APIAchatIndustrielUtils.isSha256Equals;

public class APIAchatIndustrielUtilsTest {

    @Test
    public void encodeToBase64URL(){
        String contenue = APIAchatIndustrielUtils.contenueToBase64URL("cka");

        Assertions.assertEquals("Y2th", contenue);
    }

    @Test
    public void decodeFromBase64URL(){
        String value = APIAchatIndustrielUtils.FromBase64URLToString("Y2th");
        Assertions.assertEquals("cka", value);
    }

    @Test
    public void compareSignature(){
        Boolean value = isSha256Equals(
                "680a9c6d5ad5cf2da4146e42480bca1c150a2d1fc90f12da8182f1ee90367153", "Y2th"
        );

        Assertions.assertTrue(value);
    }
}
