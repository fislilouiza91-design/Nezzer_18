package com.etao.feimagesearch.cip.ar;

import am1.d;
import android.app.Application;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public static String a() {
        NetworkInfo activeNetworkInfo;
        Application applicationA = d.b.a();
        return (applicationA == null || (activeNetworkInfo = ((ConnectivityManager) applicationA.getSystemService("connectivity")).getActiveNetworkInfo()) == null) ? false : activeNetworkInfo.isAvailable() ? "" : d.b.a().getString(2131887938);
    }
}
