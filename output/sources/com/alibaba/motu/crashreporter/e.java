package com.alibaba.motu.crashreporter;

import com.alibaba.motu.crashreporter.e.a;
import com.google.android.play.core.splitinstall.internal.i0;
import java.util.AbstractMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class e<T extends a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractMap f14789a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f14790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f14791b;

        public a(String str, Object obj) {
            this.f14790a = str;
            this.f14791b = obj;
        }
    }

    public final void a(T t7) {
        if (i0.d(t7.f14790a) || t7.f14791b == null) {
            return;
        }
        AbstractMap abstractMap = this.f14789a;
        String str = t7.f14790a;
        abstractMap.put(str, t7);
    }
}
