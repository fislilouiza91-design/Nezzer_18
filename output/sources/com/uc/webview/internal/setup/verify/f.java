package com.uc.webview.internal.setup.verify;

import android.content.Context;
import android.content.pm.Signature;
import android.os.SystemClock;
import com.uc.webview.base.Log;
import java.security.PublicKey;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f49799a;

    public f(Context context, PublicKey[] publicKeyArr) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        SystemClock.currentThreadTimeMillis();
        PublicKey[] publicKeyArrA = i.a(a(context));
        boolean z12 = false;
        if (publicKeyArrA != null && publicKeyArrA.length > 0) {
            if (publicKeyArr != null && publicKeyArrA.length == publicKeyArr.length) {
                int i12 = 0;
                while (true) {
                    if (i12 >= publicKeyArrA.length) {
                        z12 = true;
                        break;
                    } else {
                        if (!publicKeyArrA[i12].equals(publicKeyArr[i12])) {
                            Log.d(a(), "verify: failed, invalid keys");
                            break;
                        }
                        i12++;
                    }
                }
            } else {
                Log.d(a(), "verify: failed, invalid keys");
                break;
            }
        } else {
            Log.d(a(), "verify: failed, no pubkeys");
        }
        this.f49799a = z12;
        String strA = a();
        StringBuilder sbA = sf.g.a("result=", ", cost=", z12);
        sbA.append(System.currentTimeMillis() - jCurrentTimeMillis);
        Log.d(strA, sbA.toString());
    }

    public abstract String a();

    public abstract Signature[] a(Context context);
}
