package com.google.android.play.core.splitinstall.internal;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class h0 {
    public final Object a;
    public final Field b;
    public final Class c;

    public h0(Object obj, Field field, Class cls) {
        this.a = obj;
        this.b = field;
        this.c = cls;
    }

    public final Object a() {
        Object obj = this.a;
        Field field = this.b;
        Class cls = this.c;
        try {
            return cls.cast(field.get(obj));
        } catch (Exception e) {
            String name = field.getName();
            String name2 = obj.getClass().getName();
            String name3 = cls.getName();
            StringBuilder sbC = ag0.i.c("Failed to get value of field ", name, " of type ", name2, " on object of type ");
            sbC.append(name3);
            throw new zzbl(sbC.toString(), e);
        }
    }

    public final void b(Object obj) {
        Object obj2 = this.a;
        Field field = this.b;
        try {
            field.set(obj2, obj);
        } catch (Exception e) {
            String name = field.getName();
            String name2 = obj2.getClass().getName();
            String name3 = this.c.getName();
            StringBuilder sbC = ag0.i.c("Failed to set value of field ", name, " of type ", name2, " on object of type ");
            sbC.append(name3);
            throw new zzbl(sbC.toString(), e);
        }
    }
}
