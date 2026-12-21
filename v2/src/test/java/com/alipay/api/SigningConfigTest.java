package com.alipay.api;

import com.alipay.api.internal.util.AlipaySignature;
import com.alipay.api.request.AlipayTradeAppPayRequest;
import org.junit.BeforeClass;
import org.junit.Test;

import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.Signature;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

import static org.junit.Assert.*;

@SuppressWarnings("deprecation")
public class SigningConfigTest {
    private static final String CONTENT = "subject=中文";
    private static final String UTF8 = "UTF-8";
    private static KeyPair pair;
    private static String publicKey;
    private static String otherKey;

    @BeforeClass
    public static void generateKeys() throws Exception {
        KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
        generator.initialize(2048);
        pair = generator.generateKeyPair();
        publicKey = Base64.getEncoder().encodeToString(pair.getPublic().getEncoded());
        otherKey = Base64.getEncoder().encodeToString(generator.generateKeyPair().getPublic().getEncoded());
    }

    private static String sign(String content, boolean rsa2) throws Exception {
        Signature signer = Signature.getInstance(rsa2 ? "SHA256withRSA" : "SHA1withRSA");
        signer.initSign(pair.getPrivate());
        signer.update(content.getBytes(StandardCharsets.UTF_8));
        return Base64.getEncoder().encodeToString(signer.sign());
    }

    @Test
    public void contentUsesOnlyTheSelectedAlgorithm() throws Exception {
        for (boolean rsa2 : new boolean[]{false, true}) {
            String signature = sign(CONTENT, rsa2);
            assertEquals(rsa2, AlipaySignature.rsaCheck(CONTENT, signature, publicKey, UTF8, "RSA2"));
            assertEquals(rsa2, AlipaySignature.rsa256CheckContent(CONTENT, signature, publicKey, UTF8));
            assertEquals(!rsa2, AlipaySignature.rsaCheck(CONTENT, signature, publicKey, UTF8, "RSA"));
            assertEquals(!rsa2, AlipaySignature.rsaCheckContent(CONTENT, signature, publicKey, UTF8));
        }
    }

    @Test
    public void notificationFieldDoesNotSelectTheAlgorithm() throws Exception {
        for (boolean rsa2 : new boolean[]{false, true}) {
            for (String field : new String[]{null, "RSA", "RSA2"}) {
                Map<String, String> params = new HashMap<>();
                params.put("subject", "中文");
                if (field != null) {
                    params.put("sign_type", field);
                }
                params.put("sign", sign(CONTENT, rsa2));
                assertEquals(!rsa2, AlipaySignature.rsaCheckV1(new HashMap<>(params), publicKey, UTF8));
                assertEquals(rsa2, AlipaySignature.rsaCheckV1(new HashMap<>(params), publicKey, UTF8, "RSA2"));

                String v2 = field == null ? CONTENT : "sign_type=" + field + "&" + CONTENT;
                params.put("sign", sign(v2, rsa2));
                assertEquals(!rsa2, AlipaySignature.rsaCheckV2(new HashMap<>(params), publicKey, UTF8));
                assertEquals(rsa2, AlipaySignature.rsaCheckV2(new HashMap<>(params), publicKey, UTF8, "RSA2"));
            }
        }
    }

    @Test
    public void modifiedContentAndWrongKeyAreRejected() throws Exception {
        for (String type : new String[]{"RSA", "RSA2"}) {
            String signature = sign(CONTENT, "RSA2".equals(type));
            assertFalse(AlipaySignature.rsaCheck(CONTENT + "!", signature, publicKey, UTF8, type));
            assertFalse(AlipaySignature.rsaCheck(CONTENT, signature, otherKey, UTF8, type));
        }
    }

    @Test(expected = AlipayApiException.class)
    public void malformedSignatureIsRejected() throws Exception {
        AlipaySignature.rsaCheck(CONTENT, "not-a-signature", publicKey, UTF8, "RSA2");
    }

    @Test(expected = AlipayApiException.class)
    public void unknownAlgorithmIsRejected() throws Exception {
        AlipaySignature.rsaCheck(CONTENT, sign(CONTENT, true), publicKey, UTF8, "unknown");
    }

    @Test
    public void onlyImplicitRsaOverloadsAreDeprecated() throws Exception {
        for (String name : new String[]{"rsaCheckV1", "rsaCheckV2", "rsaCertCheckV1", "rsaCertCheckV2"}) {
            assertTrue(AlipaySignature.class.getMethod(name, Map.class, String.class, String.class)
                    .isAnnotationPresent(Deprecated.class));
            assertFalse(AlipaySignature.class.getMethod(name, Map.class, String.class, String.class, String.class)
                    .isAnnotationPresent(Deprecated.class));
        }
        assertTrue(AlipaySignature.class.getMethod("rsaCheckContent",
                String.class, String.class, String.class, String.class).isAnnotationPresent(Deprecated.class));
        assertFalse(DefaultAlipayClient.class.getConstructor(AlipayConfig.class).isAnnotationPresent(Deprecated.class));
        for (int count = 3; count <= 7; count++) {
            Class<?>[] types = new Class<?>[count];
            java.util.Arrays.fill(types, String.class);
            assertEquals(count < 7, DefaultAlipayClient.class.getConstructor(types).isAnnotationPresent(Deprecated.class));
        }
    }

    @Test
    public void clientDefaultsRemainCompatible() throws Exception {
        String key = Base64.getEncoder().encodeToString(pair.getPrivate().getEncoded());
        String url = "https://example.invalid/";
        AlipayConfig config = new AlipayConfig();
        config.setServerUrl(url);
        config.setAppId("test");
        config.setPrivateKey(key);
        assertEquals("RSA2", config.getSignType());
        assertSignType(new DefaultAlipayClient(config), "RSA2");
        assertSignType(new DefaultAlipayClient(url, "test", key), "RSA");
        assertSignType(new DefaultAlipayClient(url, "test", key, "json"), "RSA");
        assertSignType(new DefaultAlipayClient(url, "test", key, "json", UTF8), "RSA");
        assertSignType(new DefaultAlipayClient(url, "test", key, "json", UTF8, publicKey), "RSA");
    }

    private static void assertSignType(AlipayClient client, String expected) throws Exception {
        AlipayTradeAppPayRequest request = new AlipayTradeAppPayRequest();
        request.setBizContent("{}");
        String body = client.sdkExecute(request).getBody();
        assertTrue(("&" + body + "&").contains("&sign_type=" + expected + "&"));
    }
}
