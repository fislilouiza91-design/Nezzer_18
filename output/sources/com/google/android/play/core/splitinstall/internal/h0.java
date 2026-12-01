package com.google.android.play.core.splitinstall.internal;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f46266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Field f46267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class f46268c;

    public h0(Object obj, Field field, Class cls) {
        this.f46266a = obj;
        this.f46267b = field;
        this.f46268c = cls;
    }

    public final Object a() {
        Object obj = this.f46266a;
        Field field = this.f46267b;
        Class cls = this.f46268c;
        try {
            return cls.cast(field.get(obj));
        } catch (Exception e12) {
            String name = field.getName();
            String name2 = obj.getClass().getName();
            String name3 = cls.getName();
            StringBuilder sbC = ag0.i.c("Failed to get value of field ", name, " of type ", name2, " on object of type ");
            sbC.append(name3);
            throw new zzbl(sbC.toString(), e12);
        }
    }

    public final void b(Object obj) {
        Object obj2 = this.f46266a;
        Field field = this.f46267b;
        try {
            field.set(obj2, obj);
        } catch (Exception e12) {
            String name = field.getName();
            String name2 = obj2.getClass().getName();
            String name3 = this.f46268c.getName();
            StringBuilder sbC = ag0.i.c("Failed to set value of field ", name, " of type ", name2, " on object of type ");
            sbC.append(name3);
            throw new zzbl(sbC.toString(), e12);
        }
    }
}
