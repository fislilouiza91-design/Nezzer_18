package com.google.android.gms.internal.auth;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s3 {
    public static final Unsafe a;
    public static final Class b;
    public static final r3 c;
    public static final boolean d;
    public static final boolean e;
    public static final boolean f;

    /* JADX WARN: Code duplicated, block: B:11:0x004b  */
    /* JADX WARN: Code duplicated, block: B:4:0x001e  */
    /* JADX WARN: Code duplicated, block: B:50:0x017a A[PHI: r0
      0x017a: PHI (r0v40 java.lang.reflect.Field) = (r0v33 java.lang.reflect.Field), (r0v35 java.lang.reflect.Field) binds: [B:43:0x0169, B:49:0x0178] A[DONT_GENERATE, DONT_INLINE]] */
    static {
        r3 p3Var;
        Field declaredField;
        boolean z;
        boolean z2;
        Field declaredField2;
        Field field;
        r3 r3Var;
        Unsafe unsafeE = e();
        a = unsafeE;
        int i = z0.a;
        b = Memory.class;
        Class<?> cls = Long.TYPE;
        boolean zM = m(cls);
        Class<?> cls2 = Integer.TYPE;
        boolean zM2 = m(cls2);
        if (unsafeE == null) {
            p3Var = null;
        } else if (zM) {
            p3Var = new q3(unsafeE);
        } else if (zM2) {
            p3Var = new p3(unsafeE);
        } else {
            p3Var = null;
        }
        c = p3Var;
        if (p3Var == null) {
            z = false;
        } else {
            try {
                Class<?> cls3 = p3Var.a.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
                try {
                    declaredField = Buffer.class.getDeclaredField("effectiveDirectAddress");
                } catch (Throwable unused) {
                    declaredField = null;
                }
                if (declaredField == null) {
                    try {
                        declaredField = Buffer.class.getDeclaredField("address");
                    } catch (Throwable unused2) {
                        declaredField = null;
                    }
                    if (declaredField == null || declaredField.getType() != cls) {
                        declaredField = null;
                    }
                }
                if (declaredField == null) {
                    z = false;
                } else {
                    z = true;
                }
            } catch (Throwable th) {
                Logger.getLogger(s3.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
            }
        }
        d = z;
        r3 r3Var2 = c;
        if (r3Var2 == null) {
            z2 = false;
        } else {
            try {
                Class<?> cls4 = r3Var2.a.getClass();
                cls4.getMethod("objectFieldOffset", Field.class);
                cls4.getMethod("arrayBaseOffset", Class.class);
                cls4.getMethod("arrayIndexScale", Class.class);
                cls4.getMethod("getInt", Object.class, cls);
                cls4.getMethod("putInt", Object.class, cls, cls2);
                cls4.getMethod("getLong", Object.class, cls);
                cls4.getMethod("putLong", Object.class, cls, cls);
                cls4.getMethod("getObject", Object.class, cls);
                cls4.getMethod("putObject", Object.class, cls, Object.class);
                z2 = true;
            } catch (Throwable th2) {
                Logger.getLogger(s3.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th2.toString()));
                z2 = false;
            }
        }
        e = z2;
        n(byte[].class);
        n(boolean[].class);
        o(boolean[].class);
        n(int[].class);
        o(int[].class);
        n(long[].class);
        o(long[].class);
        n(float[].class);
        o(float[].class);
        n(double[].class);
        o(double[].class);
        n(Object[].class);
        o(Object[].class);
        int i2 = z0.a;
        try {
            declaredField2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
        } catch (Throwable unused3) {
            declaredField2 = null;
        }
        if (declaredField2 == null) {
            try {
                declaredField2 = Buffer.class.getDeclaredField("address");
            } catch (Throwable unused4) {
                declaredField2 = null;
            }
            if (declaredField2 == null || declaredField2.getType() != cls) {
                field = null;
            } else {
                field = declaredField2;
            }
        } else {
            field = declaredField2;
        }
        if (field != null && (r3Var = c) != null) {
            r3Var.a.objectFieldOffset(field);
        }
        f = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static int a(Object obj, long j) {
        return c.a.getInt(obj, j);
    }

    public static long b(Object obj, long j) {
        return c.a.getLong(obj, j);
    }

    public static Object c(Class cls) {
        try {
            return a.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public static Object d(Object obj, long j) {
        return c.a.getObject(obj, j);
    }

    public static Unsafe e() {
        try {
            return (Unsafe) AccessController.doPrivileged(new o3());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* synthetic */ void f(Object obj, long j, boolean z) {
        r3 r3Var = c;
        long j2 = (-4) & j;
        int i = r3Var.a.getInt(obj, j2);
        int i2 = ((~((int) j)) & 3) << 3;
        r3Var.a.putInt(obj, j2, ((z ? 1 : 0) << i2) | ((~(255 << i2)) & i));
    }

    public static /* synthetic */ void g(Object obj, long j, boolean z) {
        r3 r3Var = c;
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        r3Var.a.putInt(obj, j2, ((z ? 1 : 0) << i) | ((~(255 << i)) & r3Var.a.getInt(obj, j2)));
    }

    public static void h(Object obj, int i, long j) {
        c.a.putInt(obj, j, i);
    }

    public static void i(Object obj, long j, long j2) {
        c.a.putLong(obj, j, j2);
    }

    public static void j(long j, Object obj, Object obj2) {
        c.a.putObject(obj, j, obj2);
    }

    public static /* bridge */ /* synthetic */ boolean k(long j, Object obj) {
        return ((byte) ((c.a.getInt(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0;
    }

    public static /* bridge */ /* synthetic */ boolean l(long j, Object obj) {
        return ((byte) ((c.a.getInt(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean m(Class cls) {
        int i = z0.a;
        try {
            Class cls2 = b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void n(Class cls) {
        if (e) {
            c.a.arrayBaseOffset(cls);
        }
    }

    public static void o(Class cls) {
        if (e) {
            c.a.arrayIndexScale(cls);
        }
    }
}
