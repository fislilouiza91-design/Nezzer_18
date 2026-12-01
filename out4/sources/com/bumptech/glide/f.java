package com.bumptech.glide;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f {
    public final Map<Class<?>, Object> a;

    public static final class a {
        public final HashMap a = new HashMap();
    }

    public f(a aVar) {
        this.a = Collections.unmodifiableMap(new HashMap(aVar.a));
    }
}
