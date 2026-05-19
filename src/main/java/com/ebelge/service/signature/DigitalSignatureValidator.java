package com.ebelge.service.signature;

import org.apache.xml.security.Init;
import org.apache.xml.security.signature.XMLSignature;
import org.apache.xml.security.utils.Constants;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.xml.sax.InputSource;

import javax.xml.parsers.DocumentBuilderFactory;
import java.io.StringReader;

import org.springframework.stereotype.Component;

@Component
public class DigitalSignatureValidator {

    static {
        Init.init();
    }

    public boolean validateSignature(String xml) {
        try {
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            dbf.setNamespaceAware(true);
            Document doc = dbf.newDocumentBuilder().parse(new InputSource(new StringReader(xml)));

            Element signatureElement = (Element) doc.getElementsByTagNameNS(Constants.SignatureSpecNS, "Signature").item(0);
            if (signatureElement == null) return false;

            XMLSignature signature = new XMLSignature(signatureElement, "");
            // Production'da sertifika zinciri ve CRL/OCSP kontrolü eklenmeli
            return signature.checkSignatureValue(signature.getKeyInfo().getPublicKey());
        } catch (Exception e) {
            return false;
        }
    }
}
