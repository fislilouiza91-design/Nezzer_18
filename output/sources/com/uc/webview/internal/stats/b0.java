package com.uc.webview.internal.stats;

import android.text.TextUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StringBuilder f49826a;

    public b0() {
        StringBuilder sb2 = new StringBuilder();
        this.f49826a = sb2;
        com.lazada.msg.ui.component.translationpanel.i.b(sb2, "lt", "=", "uc", "`");
    }

    public final b0 a(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            com.lazada.msg.ui.component.translationpanel.i.b(this.f49826a, str, "=", str2, "`");
        }
        return this;
    }
}
