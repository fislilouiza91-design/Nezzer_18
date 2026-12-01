package org.android.spdy;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.security.cert.CertPathValidator;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertificateFactory;
import java.security.cert.PKIXParameters;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class QuicProofVerifier {
    private static final String TAG = "tnetsdk.QuicProofVerifier";

    public static int VerifyProof(String str, String[] strArr) {
        CertificateFactory certificateFactory;
        if (a.f) {
            try {
                a aVar = a.h;
                aVar.getClass();
                synchronized (a.g) {
                    if (aVar.d == null) {
                        try {
                            aVar.d = CertificateFactory.getInstance("X.509");
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    certificateFactory = aVar.d;
                }
                if (certificateFactory != null) {
                    ArrayList arrayList = new ArrayList();
                    PKIXParameters pKIXParametersFromPresetCA = getPKIXParametersFromPresetCA();
                    CertPathValidator certPathValidatorB = a.h.b();
                    if (pKIXParametersFromPresetCA != null && certPathValidatorB != null) {
                        for (String str2 : strArr) {
                            arrayList.add((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(str2.getBytes(StandardCharsets.ISO_8859_1))));
                        }
                        try {
                            certPathValidatorB.validate(certificateFactory.generateCertPath(arrayList), pKIXParametersFromPresetCA);
                        } catch (CertPathValidatorException e2) {
                            spduLog.Tloge(TAG, null, "validator excetion", "e", e2);
                        }
                        return 1;
                    }
                    spduLog.Logd(TAG, "Initialize fail, params = " + pKIXParametersFromPresetCA + " validator = " + certPathValidatorB);
                }
            } catch (Throwable th) {
                th.printStackTrace();
                return 0;
            }
        }
        return 0;
    }

    private static PKIXParameters getPKIXParametersFromPresetCA() {
        PKIXParameters pKIXParameters;
        a aVar = a.h;
        aVar.getClass();
        synchronized (a.g) {
            pKIXParameters = aVar.b;
        }
        if (pKIXParameters != null) {
            return pKIXParameters;
        }
        HashSet hashSetC = aVar.c();
        if (hashSetC == null) {
            return null;
        }
        return aVar.d(hashSetC);
    }
}
