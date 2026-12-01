package com.uc.webview.internal.setup.verify;

import android.content.Context;
import com.uc.webview.base.Log;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class j {
    public static boolean a(Context context, String str) {
        try {
            g gVar = new g(str);
            if (!gVar.f49801b) {
                Log.d("Verifier.dex", "verify: invalid dex {" + gVar.toString() + "}");
                return false;
            }
            if (new e(context, gVar.f49803d).f49799a) {
                Log.d("Verifier.dex", "verify: app ok");
                return true;
            }
            if (new h(context, gVar.f49803d).f49799a) {
                Log.d("Verifier.dex", "verify: inner ok");
                return true;
            }
            return false;
        } catch (Throwable th2) {
            Log.e("Verifier.dex", "verify: exception", th2);
        }
    }
}
