package com.google.android.gms.internal.auth;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c3 implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Comparable f43614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f43615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f3 f43616c;

    public c3(f3 f3Var, Comparable comparable, Object obj) {
        this.f43616c = f3Var;
        this.f43614a = comparable;
        this.f43615b = obj;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f43614a.compareTo(((c3) obj).f43614a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.f43614a;
                if (comparable == null) {
                    zEquals = key == null;
                } else {
                    zEquals = comparable.equals(key);
                }
                if (zEquals) {
                    Object obj2 = this.f43615b;
                    Object value = entry.getValue();
                    if (obj2 == null) {
                        zEquals2 = value == null;
                    } else {
                        zEquals2 = obj2.equals(value);
                    }
                    if (zEquals2) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f43614a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f43615b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f43614a;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f43615b;
        return (obj != null ? obj.hashCode() : 0) ^ iHashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        int i12 = f3.f43638g;
        this.f43616c.g();
        Object obj2 = this.f43615b;
        this.f43615b = obj;
        return obj2;
    }

    public final String toString() {
        return com.aliexpress.framework.base.a.a(String.valueOf(this.f43614a), "=", String.valueOf(this.f43615b));
    }
}
