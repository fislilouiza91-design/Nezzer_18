package com.uc.webview.internal.setup.verify;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import com.uc.webview.base.Log;
import java.security.PublicKey;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e extends f {
    public e(Context context, PublicKey[] publicKeyArr) {
        super(context, publicKeyArr);
    }

    @Override // com.uc.webview.internal.setup.verify.f
    public final String a() {
        return "Verifier.dexAS";
    }

    @Override // com.uc.webview.internal.setup.verify.f
    public final Signature[] a(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
            if (packageInfo != null) {
                return packageInfo.signatures;
            }
            return null;
        } catch (Throwable th2) {
            Log.e("Verifier.dexAS", "exception", th2);
            return null;
        }
    }
}
