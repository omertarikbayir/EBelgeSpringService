package com.ebelge.service.util;

import java.io.InputStream;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;

public class CertificateUtils {

    public static PrivateKey getPrivateKey(String keystorePath, String alias, String password) throws Exception {
        KeyStore ks = KeyStore.getInstance("PKCS12");
        try (InputStream is = CertificateUtils.class.getResourceAsStream(keystorePath)) {
            ks.load(is, password.toCharArray());
            return (PrivateKey) ks.getKey(alias, password.toCharArray());
        }
    }

    public static X509Certificate getCertificate(String keystorePath, String alias, String password) throws Exception {
        KeyStore ks = KeyStore.getInstance("PKCS12");
        try (InputStream is = CertificateUtils.class.getResourceAsStream(keystorePath)) {
            ks.load(is, password.toCharArray());
            return (X509Certificate) ks.getCertificate(alias);
        }
    }

    public static boolean isCertificateValid(X509Certificate cert) {
        try {
            cert.checkValidity();
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
