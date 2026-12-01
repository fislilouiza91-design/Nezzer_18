package com.aidc.immortal;

import android.util.Base64;
import com.aliexpress.app.AEApp;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements com.bumptech.glide.manager.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static AEApp f6247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile String f6248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile String f6249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile String f6250d;

    public static String a(String str) {
        return new String(Base64.decode(str, 0));
    }
}
