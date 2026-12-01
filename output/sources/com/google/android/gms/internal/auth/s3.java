package com.google.android.gms.internal.auth;

import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f43708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class f43709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r3 f43710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f43711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f43712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f43713f;

    /* JADX WARN: Code duplicated, block: B:11:0x004b  */
    /* JADX WARN: Code duplicated, block: B:4:0x001e  */
    /* JADX WARN: Code duplicated, block: B:50:0x017a A[PHI: r0
      0x017a: PHI (r0v40 java.lang.reflect.Field) = (r0v33 java.lang.reflect.Field), (r0v35 java.lang.reflect.Field) binds: [B:43:0x0169, B:49:0x0178] A[DONT_GENERATE, DONT_INLINE]] */
    static {
        r3 p3Var;
        Field declaredField;
        boolean z12;
        boolean z13;
        Field declaredField2;
        Field field;
        r3 r3Var;
        Unsafe unsafeE = e();
        f43708a = unsafeE;
        int i12 = z0.f43765a;
        f43709b = Memory.class;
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
        f43710c = p3Var;
        if (p3Var == null) {
            z12 = false;
        } else {
            try {
                Class<?> cls3 = p3Var.f43707a.getClass();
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
                    z12 = false;
                } else {
                    z12 = true;
                }
            } catch (Throwable th2) {
                Logger.getLogger(s3.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th2.toString()));
            }
        }
        f43711d = z12;
        r3 r3Var2 = f43710c;
        if (r3Var2 == null) {
            z13 = false;
        } else {
            try {
                Class<?> cls4 = r3Var2.f43707a.getClass();
                cls4.getMethod("objectFieldOffset", Field.class);
                cls4.getMethod("arrayBaseOffset", Class.class);
                cls4.getMethod("arrayIndexScale", Class.class);
                cls4.getMethod("getInt", Object.class, cls);
                cls4.getMethod("putInt", Object.class, cls, cls2);
                cls4.getMethod("getLong", Object.class, cls);
                cls4.getMethod("putLong", Object.class, cls, cls);
                cls4.getMethod("getObject", Object.class, cls);
                cls4.getMethod("putObject", Object.class, cls, Object.class);
                z13 = true;
            } catch (Throwable th3) {
                Logger.getLogger(s3.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th3.toString()));
                z13 = false;
            }
        }
        f43712e = z13;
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
        int i13 = z0.f43765a;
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
        if (field != null && (r3Var = f43710c) != null) {
            r3Var.f43707a.objectFieldOffset(field);
        }
        f43713f = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static int a(Object obj, long j12) {
        return f43710c.f43707a.getInt(obj, j12);
    }

    public static long b(Object obj, long j12) {
        return f43710c.f43707a.getLong(obj, j12);
    }

    public static Object c(Class cls) {
        try {
            return f43708a.allocateInstance(cls);
        } catch (InstantiationException e12) {
            throw new IllegalStateException(e12);
        }
    }

    public static Object d(Object obj, long j12) {
        return f43710c.f43707a.getObject(obj, j12);
    }

    public static Unsafe e() {
        try {
            return (Unsafe) AccessController.doPrivileged(new o3());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* synthetic */ void f(Object obj, long j12, boolean z12) {
        r3 r3Var = f43710c;
        long j13 = (-4) & j12;
        int i12 = r3Var.f43707a.getInt(obj, j13);
        int i13 = ((~((int) j12)) & 3) << 3;
        r3Var.f43707a.putInt(obj, j13, ((z12 ? 1 : 0) << i13) | ((~(CommonSearchBar.STROKE_ALPHA_OPAQUE << i13)) & i12));
    }

    public static /* synthetic */ void g(Object obj, long j12, boolean z12) {
        r3 r3Var = f43710c;
        long j13 = (-4) & j12;
        int i12 = (((int) j12) & 3) << 3;
        r3Var.f43707a.putInt(obj, j13, ((z12 ? 1 : 0) << i12) | ((~(CommonSearchBar.STROKE_ALPHA_OPAQUE << i12)) & r3Var.f43707a.getInt(obj, j13)));
    }

    public static void h(Object obj, int i12, long j12) {
        f43710c.f43707a.putInt(obj, j12, i12);
    }

    public static void i(Object obj, long j12, long j13) {
        f43710c.f43707a.putLong(obj, j12, j13);
    }

    public static void j(long j12, Object obj, Object obj2) {
        f43710c.f43707a.putObject(obj, j12, obj2);
    }

    public static /* bridge */ /* synthetic */ boolean k(long j12, Object obj) {
        return ((byte) ((f43710c.f43707a.getInt(obj, (-4) & j12) >>> ((int) (((~j12) & 3) << 3))) & CommonSearchBar.STROKE_ALPHA_OPAQUE)) != 0;
    }

    public static /* bridge */ /* synthetic */ boolean l(long j12, Object obj) {
        return ((byte) ((f43710c.f43707a.getInt(obj, (-4) & j12) >>> ((int) ((j12 & 3) << 3))) & CommonSearchBar.STROKE_ALPHA_OPAQUE)) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean m(Class cls) {
        int i12 = z0.f43765a;
        try {
            Class cls2 = f43709b;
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
        if (f43712e) {
            f43710c.f43707a.arrayBaseOffset(cls);
        }
    }

    public static void o(Class cls) {
        if (f43712e) {
            f43710c.f43707a.arrayIndexScale(cls);
        }
    }
}
