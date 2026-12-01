package com.uc.webview.internal.stats;

import android.text.TextUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b0 {
    public final StringBuilder a;

    public b0() {
        StringBuilder sb = new StringBuilder();
        this.a = sb;
        com.lazada.msg.ui.component.translationpanel.i.b(sb, "lt", "=", "uc", "`");
    }

    public final b0 a(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            com.lazada.msg.ui.component.translationpanel.i.b(this.a, str, "=", str2, "`");
        }
        return this;
    }
}
