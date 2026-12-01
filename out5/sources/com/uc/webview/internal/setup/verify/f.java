package com.uc.webview.internal.setup.verify;

import android.content.Context;
import android.content.pm.Signature;
import android.os.SystemClock;
import com.uc.webview.base.Log;
import java.security.PublicKey;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class f {
    public final boolean a;

    public f(Context context, PublicKey[] publicKeyArr) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        SystemClock.currentThreadTimeMillis();
        PublicKey[] publicKeyArrA = i.a(a(context));
        boolean z = false;
        if (publicKeyArrA != null && publicKeyArrA.length > 0) {
            if (publicKeyArr != null && publicKeyArrA.length == publicKeyArr.length) {
                int i = 0;
                while (true) {
                    if (i >= publicKeyArrA.length) {
                        z = true;
                        break;
                    } else {
                        if (!publicKeyArrA[i].equals(publicKeyArr[i])) {
                            Log.d(a(), "verify: failed, invalid keys");
                            break;
                        }
                        i++;
                    }
                }
            } else {
                Log.d(a(), "verify: failed, invalid keys");
                break;
            }
        } else {
            Log.d(a(), "verify: failed, no pubkeys");
        }
        this.a = z;
        String strA = a();
        StringBuilder sbA = sf.g.a("result=", ", cost=", z);
        sbA.append(System.currentTimeMillis() - jCurrentTimeMillis);
        Log.d(strA, sbA.toString());
    }

    public abstract String a();

    public abstract Signature[] a(Context context);
}
