package com.alibaba.analytics.core.config;

import android.text.TextUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class s implements f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f11059a = true;

    public static void b(String str) {
        ph.e.f("XmoduleConfigListener", "parseConfig value", str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if ("0".equalsIgnoreCase(str)) {
            f11059a = false;
        } else {
            f11059a = true;
        }
    }

    @Override // com.alibaba.analytics.core.config.f.a
    public final void a(String str, String str2) {
        b(str2);
    }
}
