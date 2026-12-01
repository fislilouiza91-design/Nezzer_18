package com.aliexpress.android.aeflash.health.tools;

import ah.q;
import ah.s;
import ah.t;
import ah.u;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class StaticHook {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final Method a;
    public static final Method b;
    public static Object c;
    public static long d;
    public static long e;
    public static long f;
    public static long g;
    public static long h;
    public static long i;
    public static long j;
    public static long k;
    public static long l;
    public static long m;
    public static boolean n;
    public static final AtomicBoolean o = new AtomicBoolean();

    @Keep
    public static class Helper {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public int a;
        public int b;

        @Keep
        public static final class A {
            private transient Object a;
            private transient int ac;
            private transient Object b;
            private transient Object c;
            private transient Object d;
            private transient Object[] e;
            private transient String f;
            private transient Object g;
            private transient Object h;
            private transient long i;
            private transient long m;
            private transient long s;
        }

        @Keep
        public static class B {
            private Object a;

            /* JADX INFO: renamed from: ar, reason: collision with root package name */
            protected long f1ar;
            Object b;
            private Object c;
            protected int h;
        }

        @Keep
        public static class C extends B {
            private Object a;
        }

        @Keep
        public static class D {
            private Object h;
            private Object m;
        }

        public static void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-378930383")) {
                iSurgeon.surgeon$dispatch("-378930383", new Object[0]);
            }
        }

        public static void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-378900592")) {
                iSurgeon.surgeon$dispatch("-378900592", new Object[0]);
            }
        }
    }

    static {
        try {
            a = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
        } catch (Exception e2) {
            fv.a.c("StaticHook", "reflect utils init error", e2, new Object[0]);
        }
        try {
            Class.class.getMethod("getMethod", String.class, Class[].class);
        } catch (Exception e3) {
            fv.a.c("StaticHook", "reflect utils init error", e3, new Object[0]);
        }
        try {
            b = Class.class.getMethod("getDeclaredField", String.class);
        } catch (Exception e4) {
            fv.a.c("StaticHook", "reflect utils init error", e4, new Object[0]);
        }
    }

    public static boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2026175679")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2026175679", new Object[0])).booleanValue();
        }
        h();
        return Build.VERSION.SDK_INT >= 26 && n;
    }

    public static Field b(Class<?> cls, String str) throws IllegalAccessException, InvocationTargetException {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-638010512") ? (Field) iSurgeon.surgeon$dispatch("-638010512", new Object[]{cls, str}) : (Field) b.invoke(cls, str);
    }

    public static Field c(Class<?> cls, String str, e<Long> eVar) throws Throwable {
        int i2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1666652423")) {
            return (Field) iSurgeon.surgeon$dispatch("-1666652423", new Object[]{cls, str, eVar});
        }
        if (a() && !TextUtils.isEmpty(str)) {
            Unsafe unsafe = (Unsafe) c;
            long j2 = unsafe.getLong(cls, eVar.get().longValue());
            if (j2 > 0) {
                i2 = unsafe.getInt(j2);
                if (i2 > 0) {
                    fv.a.d("StaticHook", "get field by address", "clazz", cls, AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, Long.valueOf(j2), "numFields", Integer.valueOf(i2));
                    MethodHandle methodHandleA = u.a(q.c(), Helper.class.getDeclaredField("a"));
                    int i3 = 0;
                    while (i3 < i2) {
                        int i4 = i2;
                        MethodHandle methodHandle = methodHandleA;
                        unsafe.putLong(methodHandle, g, (((long) i3) * h) + j2 + i);
                        unsafe.putObject(methodHandle, l, (Object) null);
                        try {
                            s.d(q.c(), methodHandle);
                        } catch (Throwable unused) {
                        }
                        Field field = (Field) unsafe.getObject(t.c(unsafe.getObject(methodHandle, l)), m);
                        fv.a.d("StaticHook", "getDeclaredFieldByAddress", "clazz", cls, "name", field.getName(), "index", Integer.valueOf(i3));
                        if (str.equals(field.getName())) {
                            fv.a.d("StaticHook", "get sFields by address success!", "field", field);
                            return field;
                        }
                        i3++;
                        i2 = i4;
                        methodHandleA = methodHandle;
                    }
                }
            } else {
                i2 = 0;
            }
            fv.a.d("StaticHook", "get field by address < 0", "clazz", cls, AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, Long.valueOf(j2), "numFields", Integer.valueOf(i2));
        }
        return null;
    }

    public static Method d(Class cls, String str, Class... clsArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "153262581")) {
            return (Method) iSurgeon.surgeon$dispatch("153262581", new Object[]{cls, str, clsArr});
        }
        try {
            try {
                return (Method) a.invoke(cls, str, clsArr);
            } catch (Throwable th) {
                fv.a.c("StaticHook", "getDeclaredMethodByAddress err", th, new Object[0]);
                return null;
            }
        } catch (Throwable unused) {
            return (Method) f(cls, str, clsArr);
        }
    }

    public static Field e(Class cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "599115061")) {
            return (Field) iSurgeon.surgeon$dispatch("599115061", new Object[]{cls, "mService"});
        }
        try {
            try {
                return b(cls, "mService");
            } catch (Throwable unused) {
                return c(cls, "mService", new androidx.concurrent.futures.a());
            }
        } catch (Throwable th) {
            fv.a.c("StaticHook", "getInstanceField err", th, new Object[0]);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [java.lang.reflect.Member] */
    public static Member f(Class cls, String str, Class... clsArr) throws Throwable {
        int i2;
        Class<?>[] parameterTypes;
        Class cls2 = cls;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "812104486")) {
            return (Member) iSurgeon.surgeon$dispatch("812104486", new Object[]{cls2, str, clsArr});
        }
        Class<?>[] clsArr2 = null;
        if (a() && !TextUtils.isEmpty(str)) {
            Unsafe unsafe = (Unsafe) c;
            long j2 = unsafe.getLong(cls2, d);
            String str2 = "StaticHook";
            if (j2 > 0) {
                i2 = unsafe.getInt(j2);
                if (i2 > 0) {
                    fv.a.d("StaticHook", "getMemberByAddress", "clazz", cls2, "methods", Long.valueOf(j2), "mtdCount", Integer.valueOf(i2));
                    char c2 = 2;
                    MethodHandle methodHandleUnreflect = q.c().unreflect(Helper.class.getDeclaredMethod("a", new Class[0]));
                    int i3 = 0;
                    while (i3 < i2) {
                        String str3 = str2;
                        unsafe.putLong(methodHandleUnreflect, g, (((long) i3) * j) + k + j2);
                        MethodHandle methodHandle = methodHandleUnreflect;
                        unsafe.putObject(methodHandle, l, clsArr2);
                        try {
                            s.d(q.c(), methodHandle);
                        } catch (Throwable unused) {
                        }
                        Member member = (Member) unsafe.getObject(t.c(unsafe.getObject(methodHandle, l)), m);
                        String name = member.getName();
                        Integer numValueOf = Integer.valueOf(i3);
                        Class<?>[] clsArr3 = clsArr2;
                        Object[] objArr = new Object[6];
                        objArr[0] = "clazz";
                        objArr[1] = cls2;
                        objArr[c2] = "name";
                        objArr[3] = name;
                        objArr[4] = "index";
                        objArr[5] = numValueOf;
                        fv.a.d(str3, "getMemberByAddress", objArr);
                        if (member.getName().equals(str)) {
                            if (member instanceof Method) {
                                parameterTypes = ((Method) member).getParameterTypes();
                            } else {
                                parameterTypes = member instanceof Constructor ? ((Constructor) member).getParameterTypes() : clsArr3;
                            }
                            if (parameterTypes != null && clsArr.length == parameterTypes.length) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 >= clsArr.length) {
                                        fv.a.d(str3, "getMemberByAddress success!", "member", member);
                                        return member;
                                    }
                                    if (clsArr[i4] != parameterTypes[i4]) {
                                        break;
                                    }
                                    i4++;
                                }
                            }
                        }
                        i3++;
                        cls2 = cls;
                        str2 = str3;
                        clsArr2 = clsArr3;
                        c2 = 2;
                        methodHandleUnreflect = methodHandle;
                    }
                }
            } else {
                i2 = 0;
            }
            fv.a.d("StaticHook", "getMemberByAddress < 0", "clazz", cls, "methods", Long.valueOf(j2), "mtdCount", Integer.valueOf(i2));
            return null;
        }
        return clsArr2;
    }

    public static Field g(Class<?> cls, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1519600388")) {
            return (Field) iSurgeon.surgeon$dispatch("-1519600388", new Object[]{cls, str});
        }
        try {
            try {
                return b(cls, str);
            } catch (Throwable th) {
                fv.a.c("StaticHook", "getStaticField err", th, new Object[0]);
                return null;
            }
        } catch (Throwable unused) {
            return c(cls, str, new d(0));
        }
    }

    public static void h() {
        int i2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1747556760")) {
            iSurgeon.surgeon$dispatch("-1747556760", new Object[0]);
            return;
        }
        if (o.getAndSet(true) || (i2 = Build.VERSION.SDK_INT) < 26 || i2 > 34) {
            return;
        }
        try {
            Object objInvoke = Unsafe.class.getDeclaredMethod("getUnsafe", new Class[0]).invoke(null, new Object[0]);
            c = objInvoke;
            fv.a.d("StaticHook", "getUnsafe", "unsafe", objInvoke);
            Unsafe unsafe = (Unsafe) c;
            d = unsafe.objectFieldOffset(Helper.A.class.getDeclaredField("m"));
            e = unsafe.objectFieldOffset(Helper.A.class.getDeclaredField("i"));
            f = unsafe.objectFieldOffset(Helper.A.class.getDeclaredField("s"));
            g = unsafe.objectFieldOffset(Helper.B.class.getDeclaredField("ar"));
            l = unsafe.objectFieldOffset(Helper.C.class.getDeclaredField("a"));
            m = unsafe.objectFieldOffset(Helper.D.class.getDeclaredField("m"));
            MethodHandle methodHandleUnreflect = q.c().unreflect(Helper.class.getDeclaredMethod("a", new Class[0]));
            MethodHandle methodHandleUnreflect2 = q.c().unreflect(Helper.class.getDeclaredMethod("b", new Class[0]));
            long j2 = unsafe.getLong(Helper.class, d);
            long j3 = unsafe.getLong(methodHandleUnreflect, g);
            try {
                long j4 = unsafe.getLong(methodHandleUnreflect2, g);
                long j5 = j4 - j3;
                j = j5;
                k = (j3 - j2) - j5;
                fv.a.d("StaticHook", "unsafeInit method", "startAddress", Long.valueOf(j2), "aAddress", Long.valueOf(j3), "bAddress", Long.valueOf(j4), "mtdSize", Long.valueOf(j), "mtdBias", Long.valueOf(k));
                MethodHandle methodHandleA = u.a(q.c(), Helper.class.getDeclaredField("a"));
                MethodHandle methodHandleA2 = u.a(q.c(), Helper.class.getDeclaredField("b"));
                long j6 = unsafe.getLong(Helper.class, e);
                long j7 = unsafe.getLong(methodHandleA, g);
                long j8 = unsafe.getLong(methodHandleA2, g);
                h = j8 - j7;
                i = j7 - j6;
                fv.a.d("StaticHook", "unsafeInit field", "startAddress", Long.valueOf(j6), "aAddress", Long.valueOf(j7), "bAddress", Long.valueOf(j8), "fieldSize", Long.valueOf(h), "fieldBias", Long.valueOf(i));
                if (j > 0 && h > 0) {
                    n = true;
                }
                fv.a.d("StaticHook", "unsafeInit", "unsafeAvailable", Boolean.valueOf(n));
            } catch (Throwable th) {
                th = th;
                fv.a.c("StaticHook", "unsafeInit err", th, new Object[0]);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
