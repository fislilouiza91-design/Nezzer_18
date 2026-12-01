package com.aliexpress.w.library.widget;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k {

    @Nullable
    public static final Drawable a;

    @Nullable
    public static final Drawable b;
    public static final int c;
    public static final int d;

    static {
        Resources resources = com.aidc.immortal.a.a.getResources();
        ThreadLocal threadLocal = androidx.core.content.res.a.a;
        a = androidx.core.content.res.a.a.a(resources, 2131233083, (Resources.Theme) null);
        b = androidx.core.content.res.a.a.a(com.aidc.immortal.a.a.getResources(), 2131233085, (Resources.Theme) null);
        c = androidx.core.content.res.a.b(com.aidc.immortal.a.a.getResources(), 2131100308, (Resources.Theme) null);
        d = androidx.core.content.res.a.b(com.aidc.immortal.a.a.getResources(), 2131100726, (Resources.Theme) null);
    }
}
