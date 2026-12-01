package com.uc.webview.internal.setup.component;

import android.text.TextUtils;
import com.uc.webview.base.GlobalSettings;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f49543a;

    static {
        String str = GlobalSettings.get(194, "");
        f49543a = (TextUtils.isEmpty(str) || "disable".equals(str)) ? false : true;
    }
}
