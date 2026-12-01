package com.google.android.gms.internal.auth;

import com.google.android.gms.internal.auth.q1;
import com.google.android.gms.internal.auth.s1;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class s1<MessageType extends s1<MessageType, BuilderType>, BuilderType extends q1<MessageType, BuilderType>> extends x0<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    protected j3 zzc;
    private int zzd;

    public s1() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = j3.f43660e;
    }

    public static s1 a(Class cls) {
        Map map = zzb;
        s1 s1Var = (s1) map.get(cls);
        if (s1Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                s1Var = (s1) map.get(cls);
            } catch (ClassNotFoundException e12) {
                throw new IllegalStateException("Class initialization cannot fail.", e12);
            }
        }
        if (s1Var != null) {
            return s1Var;
        }
        s1 s1Var2 = (s1) ((s1) s3.c(cls)).h(6);
        if (s1Var2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, s1Var2);
        return s1Var2;
    }

    public static Object c(Method method, l2 l2Var, Object... objArr) {
        try {
            return method.invoke(l2Var, objArr);
        } catch (IllegalAccessException e12) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e12);
        } catch (InvocationTargetException e13) {
            Throwable cause = e13.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static void e(y3 y3Var) {
        y3Var.d();
        zzb.put(y3.class, y3Var);
    }

    public final s1 b() {
        return (s1) h(4);
    }

    public final void d() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return t2.f43728c.a(getClass()).b(this, (s1) obj);
    }

    public final void f() {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final boolean g() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public abstract Object h(int i12);

    public final int hashCode() {
        if (g()) {
            return t2.f43728c.a(getClass()).c(this);
        }
        int i12 = this.zza;
        if (i12 != 0) {
            return i12;
        }
        int iC = t2.f43728c.a(getClass()).c(this);
        this.zza = iC;
        return iC;
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = n2.f43672a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(string);
        n2.c(this, sb2, 0);
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.auth.m2
    public final /* synthetic */ s1 zze() {
        return (s1) h(6);
    }
}
