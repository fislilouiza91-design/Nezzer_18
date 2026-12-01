package com.google.android.gms.internal.auth;

import com.google.android.gms.internal.auth.q1;
import com.google.android.gms.internal.auth.s1;
import com.huawei.hms.framework.common.NetworkUtil;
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
        this.zzc = j3.e;
    }

    public static s1 a(Class cls) {
        Map map = zzb;
        s1 s1Var = (s1) map.get(cls);
        if (s1Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                s1Var = (s1) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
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
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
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
        this.zzd &= NetworkUtil.UNAVAILABLE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return t2.c.a(getClass()).b(this, (s1) obj);
    }

    public final void f() {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | NetworkUtil.UNAVAILABLE;
    }

    public final boolean g() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public abstract Object h(int i);

    public final int hashCode() {
        if (g()) {
            return t2.c.a(getClass()).c(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iC = t2.c.a(getClass()).c(this);
        this.zza = iC;
        return iC;
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = n2.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        n2.c(this, sb, 0);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.auth.m2
    public final /* synthetic */ s1 zze() {
        return (s1) h(6);
    }
}
