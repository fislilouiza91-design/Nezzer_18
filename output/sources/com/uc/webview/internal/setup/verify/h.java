package com.uc.webview.internal.setup.verify;

import android.content.Context;
import android.content.pm.Signature;
import com.uc.webview.base.Log;
import java.nio.ByteBuffer;
import java.security.PublicKey;
import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h extends f {
    public h(Context context, PublicKey[] publicKeyArr) {
        super(context, publicKeyArr);
    }

    @Override // com.uc.webview.internal.setup.verify.f
    public final String a() {
        return "Verifier.dexIS";
    }

    @Override // com.uc.webview.internal.setup.verify.f
    public final Signature[] a(Context context) {
        try {
            X509Certificate[][] x509CertificateArrE = c.e(ByteBuffer.wrap(i.a()));
            Signature[] signatureArr = new Signature[x509CertificateArrE.length];
            for (int i12 = 0; i12 < x509CertificateArrE.length; i12++) {
                signatureArr[i12] = new Signature(x509CertificateArrE[i12][0].getEncoded());
            }
            return signatureArr;
        } catch (Throwable th2) {
            Log.e("Verifier.dexIS", "exception", th2);
            return null;
        }
    }
}
