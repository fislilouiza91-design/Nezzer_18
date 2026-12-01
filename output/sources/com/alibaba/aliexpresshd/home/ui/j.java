package com.alibaba.aliexpresshd.home.ui;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.gms.internal.measurement.zzki;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class j implements androidx.core.view.g0, uu1.n {
    public static int a(int i12, int i13, int i14) {
        return zzki.zzx(i12) + i13 + i14;
    }

    public static int b(int i12, int i13, Map map) {
        return (map.hashCode() + i12) * i13;
    }

    @Override // androidx.core.view.g0
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        return MainActivity.z(view, windowInsetsCompat);
    }

    @Override // uu1.n
    public void subscribe(uu1.m mVar) {
        com.aliexpress.module.global.payment.test.b.N2(mVar);
    }
}
