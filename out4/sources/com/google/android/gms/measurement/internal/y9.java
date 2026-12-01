package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class y9 {
    public final x4 a;

    public y9(x4 x4Var) {
        this.a = x4Var;
    }

    @WorkerThread
    public final void a(Bundle bundle, String str) {
        String string;
        x4 x4Var = this.a;
        v4 v4Var = x4Var.j;
        x4.k(v4Var);
        v4Var.g();
        if (x4Var.g()) {
            return;
        }
        if (bundle.isEmpty()) {
            string = null;
        } else {
            if (true == str.isEmpty()) {
                str = "auto";
            }
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            string = builder.build().toString();
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        d4 d4Var = x4Var.h;
        x4.i(d4Var);
        d4Var.u.b(string);
        x4.i(d4Var);
        x4Var.n.getClass();
        d4Var.v.b(System.currentTimeMillis());
    }

    public final boolean b() {
        d4 d4Var = this.a.h;
        x4.i(d4Var);
        return d4Var.v.a() > 0;
    }

    public final boolean c() {
        if (!b()) {
            return false;
        }
        x4 x4Var = this.a;
        x4Var.n.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        d4 d4Var = x4Var.h;
        x4.i(d4Var);
        return jCurrentTimeMillis - d4Var.v.a() > x4Var.g.l(null, g3.T);
    }
}
