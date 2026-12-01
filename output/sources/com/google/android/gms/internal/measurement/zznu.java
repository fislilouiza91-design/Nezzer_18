package com.google.android.gms.internal.measurement;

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
final class zznu {
    static final long zza;
    static final boolean zzb;
    private static final Unsafe zzc;
    private static final Class zzd;
    private static final boolean zze;
    private static final zznt zzf;
    private static final boolean zzg;
    private static final boolean zzh;

    /* JADX WARN: Code duplicated, block: B:11:0x003f  */
    static {
        boolean z12;
        boolean z13;
        zznt zzntVar;
        Unsafe unsafeZzg = zzg();
        zzc = unsafeZzg;
        int i12 = zzjm.zza;
        zzd = Memory.class;
        Class<?> cls = Long.TYPE;
        boolean zZzv = zzv(cls);
        zze = zZzv;
        Class<?> cls2 = Integer.TYPE;
        boolean zZzv2 = zzv(cls2);
        zznt zznrVar = null;
        if (unsafeZzg != null) {
            if (zZzv) {
                zznrVar = new zzns(unsafeZzg);
            } else if (zZzv2) {
                zznrVar = new zznr(unsafeZzg);
            }
        }
        zzf = zznrVar;
        if (zznrVar == null) {
            z12 = false;
        } else {
            try {
                Class<?> cls3 = zznrVar.zza.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
                if (zzB() == null) {
                    z12 = false;
                } else {
                    z12 = true;
                }
            } catch (Throwable th2) {
                zzh(th2);
            }
        }
        zzg = z12;
        zznt zzntVar2 = zzf;
        if (zzntVar2 == null) {
            z13 = false;
        } else {
            try {
                Class<?> cls4 = zzntVar2.zza.getClass();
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
                zzh(th3);
                z13 = false;
            }
        }
        zzh = z13;
        zza = zzz(byte[].class);
        zzz(boolean[].class);
        zzA(boolean[].class);
        zzz(int[].class);
        zzA(int[].class);
        zzz(long[].class);
        zzA(long[].class);
        zzz(float[].class);
        zzA(float[].class);
        zzz(double[].class);
        zzA(double[].class);
        zzz(Object[].class);
        zzA(Object[].class);
        Field fieldZzB = zzB();
        if (fieldZzB != null && (zzntVar = zzf) != null) {
            zzntVar.zza.objectFieldOffset(fieldZzB);
        }
        zzb = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private zznu() {
    }

    private static int zzA(Class cls) {
        if (zzh) {
            return zzf.zza.arrayIndexScale(cls);
        }
        return -1;
    }

    private static Field zzB() {
        int i12 = zzjm.zza;
        Field fieldZzC = zzC(Buffer.class, "effectiveDirectAddress");
        if (fieldZzC != null) {
            return fieldZzC;
        }
        Field fieldZzC2 = zzC(Buffer.class, "address");
        if (fieldZzC2 == null || fieldZzC2.getType() != Long.TYPE) {
            return null;
        }
        return fieldZzC2;
    }

    private static Field zzC(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzD(Object obj, long j12, byte b12) {
        zznt zzntVar = zzf;
        long j13 = (-4) & j12;
        int i12 = zzntVar.zza.getInt(obj, j13);
        int i13 = ((~((int) j12)) & 3) << 3;
        zzntVar.zza.putInt(obj, j13, ((255 & b12) << i13) | (i12 & (~(CommonSearchBar.STROKE_ALPHA_OPAQUE << i13))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzE(Object obj, long j12, byte b12) {
        zznt zzntVar = zzf;
        long j13 = (-4) & j12;
        int i12 = (((int) j12) & 3) << 3;
        zzntVar.zza.putInt(obj, j13, ((255 & b12) << i12) | (zzntVar.zza.getInt(obj, j13) & (~(CommonSearchBar.STROKE_ALPHA_OPAQUE << i12))));
    }

    public static double zza(Object obj, long j12) {
        return zzf.zza(obj, j12);
    }

    public static float zzb(Object obj, long j12) {
        return zzf.zzb(obj, j12);
    }

    public static int zzc(Object obj, long j12) {
        return zzf.zza.getInt(obj, j12);
    }

    public static long zzd(Object obj, long j12) {
        return zzf.zza.getLong(obj, j12);
    }

    public static Object zze(Class cls) {
        try {
            return zzc.allocateInstance(cls);
        } catch (InstantiationException e12) {
            throw new IllegalStateException(e12);
        }
    }

    public static Object zzf(Object obj, long j12) {
        return zzf.zza.getObject(obj, j12);
    }

    public static Unsafe zzg() {
        try {
            return (Unsafe) AccessController.doPrivileged(new zznq());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ void zzh(Throwable th2) {
        Logger.getLogger(zznu.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th2.toString()));
    }

    public static void zzm(Object obj, long j12, boolean z12) {
        zzf.zzc(obj, j12, z12);
    }

    public static void zzn(byte[] bArr, long j12, byte b12) {
        zzf.zzd(bArr, zza + j12, b12);
    }

    public static void zzo(Object obj, long j12, double d12) {
        zzf.zze(obj, j12, d12);
    }

    public static void zzp(Object obj, long j12, float f12) {
        zzf.zzf(obj, j12, f12);
    }

    public static void zzq(Object obj, long j12, int i12) {
        zzf.zza.putInt(obj, j12, i12);
    }

    public static void zzr(Object obj, long j12, long j13) {
        zzf.zza.putLong(obj, j12, j13);
    }

    public static void zzs(Object obj, long j12, Object obj2) {
        zzf.zza.putObject(obj, j12, obj2);
    }

    public static /* bridge */ /* synthetic */ boolean zzt(Object obj, long j12) {
        return ((byte) ((zzf.zza.getInt(obj, (-4) & j12) >>> ((int) (((~j12) & 3) << 3))) & CommonSearchBar.STROKE_ALPHA_OPAQUE)) != 0;
    }

    public static /* bridge */ /* synthetic */ boolean zzu(Object obj, long j12) {
        return ((byte) ((zzf.zza.getInt(obj, (-4) & j12) >>> ((int) ((j12 & 3) << 3))) & CommonSearchBar.STROKE_ALPHA_OPAQUE)) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean zzv(Class cls) {
        int i12 = zzjm.zza;
        try {
            Class cls2 = zzd;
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

    public static boolean zzw(Object obj, long j12) {
        return zzf.zzg(obj, j12);
    }

    public static boolean zzx() {
        return zzh;
    }

    public static boolean zzy() {
        return zzg;
    }

    private static int zzz(Class cls) {
        if (zzh) {
            return zzf.zza.arrayBaseOffset(cls);
        }
        return -1;
    }
}
