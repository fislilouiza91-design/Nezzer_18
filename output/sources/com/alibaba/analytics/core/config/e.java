package com.alibaba.analytics.core.config;

import android.text.TextUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f11002a = false;

    public static void b(String str) {
        ph.e.f("SpdyCloseCallbackConfigListener", "parseConfig value", str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if ("1".equalsIgnoreCase(str)) {
            f11002a = true;
        } else {
            f11002a = false;
        }
    }

    @Override // com.alibaba.analytics.core.config.f.a
    public final void a(String str, String str2) {
        b(str2);
    }
}
