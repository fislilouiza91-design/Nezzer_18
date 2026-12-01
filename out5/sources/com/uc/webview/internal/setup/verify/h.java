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
            for (int i = 0; i < x509CertificateArrE.length; i++) {
                signatureArr[i] = new Signature(x509CertificateArrE[i][0].getEncoded());
            }
            return signatureArr;
        } catch (Throwable th) {
            Log.e("Verifier.dexIS", "exception", th);
            return null;
        }
    }
}
