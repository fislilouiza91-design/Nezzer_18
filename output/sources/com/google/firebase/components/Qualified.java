package com.google.firebase.components;

import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class Qualified<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<? extends Annotation> f46354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class<T> f46355b;

    public @interface Unqualified {
    }

    public Qualified(Class<? extends Annotation> cls, Class<T> cls2) {
        this.f46354a = cls;
        this.f46355b = cls2;
    }

    public static <T> Qualified<T> a(Class<T> cls) {
        return new Qualified<>(Unqualified.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Qualified.class != obj.getClass()) {
            return false;
        }
        Qualified qualified = (Qualified) obj;
        if (this.f46355b.equals(qualified.f46355b)) {
            return this.f46354a.equals(qualified.f46354a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f46354a.hashCode() + (this.f46355b.hashCode() * 31);
    }

    public final String toString() {
        Class<T> cls = this.f46355b;
        Class<? extends Annotation> cls2 = this.f46354a;
        if (cls2 == Unqualified.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
