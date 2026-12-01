package com.alibaba.motu.crashreporter;

import com.alibaba.motu.crashreporter.e.a;
import com.google.android.play.core.splitinstall.internal.i0;
import java.util.AbstractMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class e<T extends a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractMap f12672a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f12673a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f12674b;

        public a(String str, Object obj) {
            this.f12673a = str;
            this.f12674b = obj;
        }
    }

    public final void a(T t7) {
        if (i0.d(t7.f12673a) || t7.f12674b == null) {
            return;
        }
        AbstractMap abstractMap = this.f12672a;
        String str = t7.f12673a;
        abstractMap.put(str, t7);
    }
}
