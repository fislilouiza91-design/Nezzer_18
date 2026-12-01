package com.alibaba.android.umbrella.performance;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.measurement.internal.j9;
import com.google.android.gms.measurement.internal.m9;
import com.google.android.gms.measurement.internal.p3;
import com.google.android.gms.measurement.internal.r9;
import com.google.android.gms.measurement.internal.x4;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements r9 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static c f9289b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f9290a;

    public static c b() {
        if (f9289b == null) {
            c cVar = new c();
            cVar.f9290a = new HashMap(5);
            f9289b = cVar;
        }
        return f9289b;
    }

    public void a(Bundle bundle, String str) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        m9 m9Var = (m9) this.f9290a;
        if (!zIsEmpty) {
            m9Var.f().o(new j9(this, str, bundle));
            return;
        }
        x4 x4Var = m9Var.l;
        if (x4Var != null) {
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.f.b("_err", "AppId not known when logging event");
        }
    }

    public ProcessEntity c(String str) {
        HashMap map;
        if (TextUtils.isEmpty(str) || (map = (HashMap) this.f9290a) == null || !map.containsKey(str)) {
            return null;
        }
        return (ProcessEntity) map.get(str);
    }
}
