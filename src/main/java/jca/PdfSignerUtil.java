package jca;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.Security;
import java.security.cert.Certificate;

import org.bouncycastle.jce.provider.BouncyCastleProvider;

import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.PdfStamper;
import com.itextpdf.text.pdf.security.BouncyCastleDigest;
import com.itextpdf.text.pdf.security.DigestAlgorithms;
import com.itextpdf.text.pdf.security.ExternalDigest;
import com.itextpdf.text.pdf.security.ExternalSignature;
import com.itextpdf.text.pdf.security.MakeSignature;
import com.itextpdf.text.pdf.security.PrivateKeySignature;

public class PdfSignerUtil {

    public static void main(String[] args) {
        try {
            Security.addProvider(new BouncyCastleProvider());

            String src = "javanotes5.pdf";
            String dest = "signed.pdf";

            // Load PKCS12 keystore
            KeyStore ks = KeyStore.getInstance("PKCS12");
            ks.load(new FileInputStream("manish.keystore"), "123456".toCharArray());

            String alias = "manish";
            PrivateKey pk = (PrivateKey) ks.getKey(alias, "123456".toCharArray());
            Certificate[] chain = ks.getCertificateChain(alias);

            // PdfReader + stamper
            PdfReader reader = new PdfReader(src);
            FileOutputStream os = new FileOutputStream(dest);
            PdfStamper stamper = PdfStamper.createSignature(reader, os, '\0');

            com.itextpdf.text.pdf.PdfSignatureAppearance appearance =
                    stamper.getSignatureAppearance();

            appearance.setReason("Signed by iText 5");
            appearance.setLocation("India");

            // IMPORTANT: assign a signature field name (not null)
            appearance.setVisibleSignature(new Rectangle(0, 0, 0, 0), 1, "Signature1");

            // Sign
            ExternalDigest digest = new BouncyCastleDigest();
            ExternalSignature signature =
                    new PrivateKeySignature(pk, DigestAlgorithms.SHA256, "BC");

            // CRITICAL FIX — non-null CMS params
            MakeSignature.signDetached(
                    appearance,
                    digest,
                    signature,
                    chain,
                    null,    // No CRL
                    null,    // No OCSP
                    null,    // TSA
                    8192, MakeSignature.CryptoStandard.CMS
            );

            System.out.println("PDF signed successfully (certificate included)!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
