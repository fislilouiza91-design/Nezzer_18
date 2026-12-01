package com.google.android.gms.dynamite;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.i;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import com.huawei.hms.framework.common.ExceptionCode;
import ii1.f;
import ii1.g;
import ii1.h;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
public final class DynamiteModule {

    @Nullable
    @GuardedBy("DynamiteModule.class")
    public static Boolean e = null;

    @Nullable
    @GuardedBy("DynamiteModule.class")
    public static String f = null;

    @GuardedBy("DynamiteModule.class")
    public static boolean g = false;

    @GuardedBy("DynamiteModule.class")
    public static int h = -1;

    @Nullable
    @GuardedBy("DynamiteModule.class")
    public static Boolean i;

    @Nullable
    @GuardedBy("DynamiteModule.class")
    public static zzq m;

    @Nullable
    @GuardedBy("DynamiteModule.class")
    public static zzr n;
    public final Context a;
    public static final ThreadLocal j = new ThreadLocal();
    public static final f k = new f();
    public static final com.google.android.gms.dynamite.a l = new com.google.android.gms.dynamite.a();

    @NonNull
    @KeepForSdk
    public static final b b = new b();

    @NonNull
    @KeepForSdk
    public static final c c = new c();

    @NonNull
    @KeepForSdk
    public static final d d = new d();

    @DynamiteApi
    public static class DynamiteLoaderClassLoader {

        @Nullable
        @GuardedBy("DynamiteLoaderClassLoader.class")
        public static ClassLoader sClassLoader;
    }

    @KeepForSdk
    public static class LoadingException extends Exception {
        public /* synthetic */ LoadingException(String str, h hVar) {
            super(str);
        }

        public /* synthetic */ LoadingException(String str, Throwable th, h hVar) {
            super(str, th);
        }
    }

    public interface a {

        /* JADX INFO: renamed from: com.google.android.gms.dynamite.DynamiteModule$a$a, reason: collision with other inner class name */
        @KeepForSdk
        public interface InterfaceC0026a {
            int a(@NonNull Context context, @NonNull String str, boolean z) throws LoadingException;

            int b(@NonNull Context context, @NonNull String str);
        }

        @KeepForSdk
        public static class b {

            @KeepForSdk
            public int a = 0;

            @KeepForSdk
            public int b = 0;

            @KeepForSdk
            public int c = 0;
        }

        @NonNull
        @KeepForSdk
        b a(@NonNull Context context, @NonNull String str, @NonNull InterfaceC0026a interfaceC0026a) throws LoadingException;
    }

    public DynamiteModule(Context context) {
        this.a = context;
    }

    @KeepForSdk
    public static int a(@NonNull Context context, @NonNull String str) {
        try {
            Class<?> clsLoadClass = context.getApplicationContext().getClassLoader().loadClass("com.google.android.gms.dynamite.descriptors." + str + ".ModuleDescriptor");
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (com.google.android.gms.common.internal.f.a(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            String.valueOf(declaredField.get(null));
            return 0;
        } catch (ClassNotFoundException unused) {
            return 0;
        } catch (Exception e2) {
            "Failed to load module descriptor class: ".concat(String.valueOf(e2.getMessage()));
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:114:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:117:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:122:0x01ce A[Catch: all -> 0x017b, TryCatch #6 {all -> 0x017b, blocks: (B:7:0x0032, B:17:0x0058, B:122:0x01ce, B:123:0x01e0, B:97:0x0172, B:98:0x017a, B:106:0x018a, B:108:0x0191, B:110:0x019f, B:120:0x01c5, B:121:0x01cd, B:103:0x0180, B:104:0x0181, B:105:0x0189, B:124:0x01e1, B:125:0x020c, B:21:0x0068, B:27:0x0074, B:30:0x007d, B:34:0x0083, B:36:0x008b, B:38:0x008f, B:39:0x009a, B:46:0x00a8, B:54:0x00ca, B:56:0x00d2, B:58:0x00da, B:59:0x00e3, B:53:0x00be, B:62:0x00e6, B:63:0x00e7, B:64:0x00ef, B:65:0x00f0, B:66:0x00f8, B:69:0x00fb, B:70:0x00fc, B:72:0x0102, B:74:0x0109, B:76:0x0111, B:82:0x013c, B:84:0x0142, B:85:0x014a, B:86:0x0152, B:77:0x0120, B:78:0x0128, B:80:0x012b, B:81:0x0134, B:87:0x0153, B:88:0x015b, B:89:0x015c, B:90:0x0164, B:96:0x0171), top: B:145:0x0032, inners: #0, #9, #8 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x0064 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x0069 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x007e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0058 A[Catch: all -> 0x017b, TRY_LEAVE, TryCatch #6 {all -> 0x017b, blocks: (B:7:0x0032, B:17:0x0058, B:122:0x01ce, B:123:0x01e0, B:97:0x0172, B:98:0x017a, B:106:0x018a, B:108:0x0191, B:110:0x019f, B:120:0x01c5, B:121:0x01cd, B:103:0x0180, B:104:0x0181, B:105:0x0189, B:124:0x01e1, B:125:0x020c, B:21:0x0068, B:27:0x0074, B:30:0x007d, B:34:0x0083, B:36:0x008b, B:38:0x008f, B:39:0x009a, B:46:0x00a8, B:54:0x00ca, B:56:0x00d2, B:58:0x00da, B:59:0x00e3, B:53:0x00be, B:62:0x00e6, B:63:0x00e7, B:64:0x00ef, B:65:0x00f0, B:66:0x00f8, B:69:0x00fb, B:70:0x00fc, B:72:0x0102, B:74:0x0109, B:76:0x0111, B:82:0x013c, B:84:0x0142, B:85:0x014a, B:86:0x0152, B:77:0x0120, B:78:0x0128, B:80:0x012b, B:81:0x0134, B:87:0x0153, B:88:0x015b, B:89:0x015c, B:90:0x0164, B:96:0x0171), top: B:145:0x0032, inners: #0, #9, #8 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0066  */
    /* JADX WARN: Code duplicated, block: B:24:0x006f A[Catch: all -> 0x0165, TryCatch #2 {, blocks: (B:22:0x0069, B:24:0x006f, B:25:0x0071, B:93:0x0167, B:94:0x016f), top: B:142:0x0069 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0074 A[Catch: all -> 0x00b5, LoadingException -> 0x00b8, RemoteException -> 0x00bb, TRY_ENTER, TryCatch #8 {RemoteException -> 0x00bb, LoadingException -> 0x00b8, all -> 0x00b5, blocks: (B:21:0x0068, B:27:0x0074, B:30:0x007d, B:34:0x0083, B:36:0x008b, B:38:0x008f, B:39:0x009a, B:46:0x00a8, B:54:0x00ca, B:56:0x00d2, B:58:0x00da, B:59:0x00e3, B:53:0x00be, B:62:0x00e6, B:63:0x00e7, B:64:0x00ef, B:65:0x00f0, B:66:0x00f8, B:69:0x00fb, B:70:0x00fc, B:72:0x0102, B:74:0x0109, B:76:0x0111, B:82:0x013c, B:84:0x0142, B:85:0x014a, B:86:0x0152, B:77:0x0120, B:78:0x0128, B:80:0x012b, B:81:0x0134, B:87:0x0153, B:88:0x015b, B:89:0x015c, B:90:0x0164, B:96:0x0171), top: B:148:0x0068, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x007b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0083 A[Catch: all -> 0x00b5, LoadingException -> 0x00b8, RemoteException -> 0x00bb, TRY_ENTER, TryCatch #8 {RemoteException -> 0x00bb, LoadingException -> 0x00b8, all -> 0x00b5, blocks: (B:21:0x0068, B:27:0x0074, B:30:0x007d, B:34:0x0083, B:36:0x008b, B:38:0x008f, B:39:0x009a, B:46:0x00a8, B:54:0x00ca, B:56:0x00d2, B:58:0x00da, B:59:0x00e3, B:53:0x00be, B:62:0x00e6, B:63:0x00e7, B:64:0x00ef, B:65:0x00f0, B:66:0x00f8, B:69:0x00fb, B:70:0x00fc, B:72:0x0102, B:74:0x0109, B:76:0x0111, B:82:0x013c, B:84:0x0142, B:85:0x014a, B:86:0x0152, B:77:0x0120, B:78:0x0128, B:80:0x012b, B:81:0x0134, B:87:0x0153, B:88:0x015b, B:89:0x015c, B:90:0x0164, B:96:0x0171), top: B:148:0x0068, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00f0 A[Catch: all -> 0x00b5, LoadingException -> 0x00b8, RemoteException -> 0x00bb, TryCatch #8 {RemoteException -> 0x00bb, LoadingException -> 0x00b8, all -> 0x00b5, blocks: (B:21:0x0068, B:27:0x0074, B:30:0x007d, B:34:0x0083, B:36:0x008b, B:38:0x008f, B:39:0x009a, B:46:0x00a8, B:54:0x00ca, B:56:0x00d2, B:58:0x00da, B:59:0x00e3, B:53:0x00be, B:62:0x00e6, B:63:0x00e7, B:64:0x00ef, B:65:0x00f0, B:66:0x00f8, B:69:0x00fb, B:70:0x00fc, B:72:0x0102, B:74:0x0109, B:76:0x0111, B:82:0x013c, B:84:0x0142, B:85:0x014a, B:86:0x0152, B:77:0x0120, B:78:0x0128, B:80:0x012b, B:81:0x0134, B:87:0x0153, B:88:0x015b, B:89:0x015c, B:90:0x0164, B:96:0x0171), top: B:148:0x0068, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x00fc A[Catch: all -> 0x00b5, LoadingException -> 0x00b8, RemoteException -> 0x00bb, TryCatch #8 {RemoteException -> 0x00bb, LoadingException -> 0x00b8, all -> 0x00b5, blocks: (B:21:0x0068, B:27:0x0074, B:30:0x007d, B:34:0x0083, B:36:0x008b, B:38:0x008f, B:39:0x009a, B:46:0x00a8, B:54:0x00ca, B:56:0x00d2, B:58:0x00da, B:59:0x00e3, B:53:0x00be, B:62:0x00e6, B:63:0x00e7, B:64:0x00ef, B:65:0x00f0, B:66:0x00f8, B:69:0x00fb, B:70:0x00fc, B:72:0x0102, B:74:0x0109, B:76:0x0111, B:82:0x013c, B:84:0x0142, B:85:0x014a, B:86:0x0152, B:77:0x0120, B:78:0x0128, B:80:0x012b, B:81:0x0134, B:87:0x0153, B:88:0x015b, B:89:0x015c, B:90:0x0164, B:96:0x0171), top: B:148:0x0068, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0102 A[Catch: all -> 0x00b5, LoadingException -> 0x00b8, RemoteException -> 0x00bb, TryCatch #8 {RemoteException -> 0x00bb, LoadingException -> 0x00b8, all -> 0x00b5, blocks: (B:21:0x0068, B:27:0x0074, B:30:0x007d, B:34:0x0083, B:36:0x008b, B:38:0x008f, B:39:0x009a, B:46:0x00a8, B:54:0x00ca, B:56:0x00d2, B:58:0x00da, B:59:0x00e3, B:53:0x00be, B:62:0x00e6, B:63:0x00e7, B:64:0x00ef, B:65:0x00f0, B:66:0x00f8, B:69:0x00fb, B:70:0x00fc, B:72:0x0102, B:74:0x0109, B:76:0x0111, B:82:0x013c, B:84:0x0142, B:85:0x014a, B:86:0x0152, B:77:0x0120, B:78:0x0128, B:80:0x012b, B:81:0x0134, B:87:0x0153, B:88:0x015b, B:89:0x015c, B:90:0x0164, B:96:0x0171), top: B:148:0x0068, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0109 A[Catch: all -> 0x00b5, LoadingException -> 0x00b8, RemoteException -> 0x00bb, TryCatch #8 {RemoteException -> 0x00bb, LoadingException -> 0x00b8, all -> 0x00b5, blocks: (B:21:0x0068, B:27:0x0074, B:30:0x007d, B:34:0x0083, B:36:0x008b, B:38:0x008f, B:39:0x009a, B:46:0x00a8, B:54:0x00ca, B:56:0x00d2, B:58:0x00da, B:59:0x00e3, B:53:0x00be, B:62:0x00e6, B:63:0x00e7, B:64:0x00ef, B:65:0x00f0, B:66:0x00f8, B:69:0x00fb, B:70:0x00fc, B:72:0x0102, B:74:0x0109, B:76:0x0111, B:82:0x013c, B:84:0x0142, B:85:0x014a, B:86:0x0152, B:77:0x0120, B:78:0x0128, B:80:0x012b, B:81:0x0134, B:87:0x0153, B:88:0x015b, B:89:0x015c, B:90:0x0164, B:96:0x0171), top: B:148:0x0068, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0111 A[Catch: all -> 0x00b5, LoadingException -> 0x00b8, RemoteException -> 0x00bb, TryCatch #8 {RemoteException -> 0x00bb, LoadingException -> 0x00b8, all -> 0x00b5, blocks: (B:21:0x0068, B:27:0x0074, B:30:0x007d, B:34:0x0083, B:36:0x008b, B:38:0x008f, B:39:0x009a, B:46:0x00a8, B:54:0x00ca, B:56:0x00d2, B:58:0x00da, B:59:0x00e3, B:53:0x00be, B:62:0x00e6, B:63:0x00e7, B:64:0x00ef, B:65:0x00f0, B:66:0x00f8, B:69:0x00fb, B:70:0x00fc, B:72:0x0102, B:74:0x0109, B:76:0x0111, B:82:0x013c, B:84:0x0142, B:85:0x014a, B:86:0x0152, B:77:0x0120, B:78:0x0128, B:80:0x012b, B:81:0x0134, B:87:0x0153, B:88:0x015b, B:89:0x015c, B:90:0x0164, B:96:0x0171), top: B:148:0x0068, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0120 A[Catch: all -> 0x00b5, LoadingException -> 0x00b8, RemoteException -> 0x00bb, TryCatch #8 {RemoteException -> 0x00bb, LoadingException -> 0x00b8, all -> 0x00b5, blocks: (B:21:0x0068, B:27:0x0074, B:30:0x007d, B:34:0x0083, B:36:0x008b, B:38:0x008f, B:39:0x009a, B:46:0x00a8, B:54:0x00ca, B:56:0x00d2, B:58:0x00da, B:59:0x00e3, B:53:0x00be, B:62:0x00e6, B:63:0x00e7, B:64:0x00ef, B:65:0x00f0, B:66:0x00f8, B:69:0x00fb, B:70:0x00fc, B:72:0x0102, B:74:0x0109, B:76:0x0111, B:82:0x013c, B:84:0x0142, B:85:0x014a, B:86:0x0152, B:77:0x0120, B:78:0x0128, B:80:0x012b, B:81:0x0134, B:87:0x0153, B:88:0x015b, B:89:0x015c, B:90:0x0164, B:96:0x0171), top: B:148:0x0068, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0129 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x012b A[Catch: all -> 0x00b5, LoadingException -> 0x00b8, RemoteException -> 0x00bb, TryCatch #8 {RemoteException -> 0x00bb, LoadingException -> 0x00b8, all -> 0x00b5, blocks: (B:21:0x0068, B:27:0x0074, B:30:0x007d, B:34:0x0083, B:36:0x008b, B:38:0x008f, B:39:0x009a, B:46:0x00a8, B:54:0x00ca, B:56:0x00d2, B:58:0x00da, B:59:0x00e3, B:53:0x00be, B:62:0x00e6, B:63:0x00e7, B:64:0x00ef, B:65:0x00f0, B:66:0x00f8, B:69:0x00fb, B:70:0x00fc, B:72:0x0102, B:74:0x0109, B:76:0x0111, B:82:0x013c, B:84:0x0142, B:85:0x014a, B:86:0x0152, B:77:0x0120, B:78:0x0128, B:80:0x012b, B:81:0x0134, B:87:0x0153, B:88:0x015b, B:89:0x015c, B:90:0x0164, B:96:0x0171), top: B:148:0x0068, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0134 A[Catch: all -> 0x00b5, LoadingException -> 0x00b8, RemoteException -> 0x00bb, TryCatch #8 {RemoteException -> 0x00bb, LoadingException -> 0x00b8, all -> 0x00b5, blocks: (B:21:0x0068, B:27:0x0074, B:30:0x007d, B:34:0x0083, B:36:0x008b, B:38:0x008f, B:39:0x009a, B:46:0x00a8, B:54:0x00ca, B:56:0x00d2, B:58:0x00da, B:59:0x00e3, B:53:0x00be, B:62:0x00e6, B:63:0x00e7, B:64:0x00ef, B:65:0x00f0, B:66:0x00f8, B:69:0x00fb, B:70:0x00fc, B:72:0x0102, B:74:0x0109, B:76:0x0111, B:82:0x013c, B:84:0x0142, B:85:0x014a, B:86:0x0152, B:77:0x0120, B:78:0x0128, B:80:0x012b, B:81:0x0134, B:87:0x0153, B:88:0x015b, B:89:0x015c, B:90:0x0164, B:96:0x0171), top: B:148:0x0068, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0142 A[Catch: all -> 0x00b5, LoadingException -> 0x00b8, RemoteException -> 0x00bb, TryCatch #8 {RemoteException -> 0x00bb, LoadingException -> 0x00b8, all -> 0x00b5, blocks: (B:21:0x0068, B:27:0x0074, B:30:0x007d, B:34:0x0083, B:36:0x008b, B:38:0x008f, B:39:0x009a, B:46:0x00a8, B:54:0x00ca, B:56:0x00d2, B:58:0x00da, B:59:0x00e3, B:53:0x00be, B:62:0x00e6, B:63:0x00e7, B:64:0x00ef, B:65:0x00f0, B:66:0x00f8, B:69:0x00fb, B:70:0x00fc, B:72:0x0102, B:74:0x0109, B:76:0x0111, B:82:0x013c, B:84:0x0142, B:85:0x014a, B:86:0x0152, B:77:0x0120, B:78:0x0128, B:80:0x012b, B:81:0x0134, B:87:0x0153, B:88:0x015b, B:89:0x015c, B:90:0x0164, B:96:0x0171), top: B:148:0x0068, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x014a A[Catch: all -> 0x00b5, LoadingException -> 0x00b8, RemoteException -> 0x00bb, TryCatch #8 {RemoteException -> 0x00bb, LoadingException -> 0x00b8, all -> 0x00b5, blocks: (B:21:0x0068, B:27:0x0074, B:30:0x007d, B:34:0x0083, B:36:0x008b, B:38:0x008f, B:39:0x009a, B:46:0x00a8, B:54:0x00ca, B:56:0x00d2, B:58:0x00da, B:59:0x00e3, B:53:0x00be, B:62:0x00e6, B:63:0x00e7, B:64:0x00ef, B:65:0x00f0, B:66:0x00f8, B:69:0x00fb, B:70:0x00fc, B:72:0x0102, B:74:0x0109, B:76:0x0111, B:82:0x013c, B:84:0x0142, B:85:0x014a, B:86:0x0152, B:77:0x0120, B:78:0x0128, B:80:0x012b, B:81:0x0134, B:87:0x0153, B:88:0x015b, B:89:0x015c, B:90:0x0164, B:96:0x0171), top: B:148:0x0068, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0153 A[Catch: all -> 0x00b5, LoadingException -> 0x00b8, RemoteException -> 0x00bb, TryCatch #8 {RemoteException -> 0x00bb, LoadingException -> 0x00b8, all -> 0x00b5, blocks: (B:21:0x0068, B:27:0x0074, B:30:0x007d, B:34:0x0083, B:36:0x008b, B:38:0x008f, B:39:0x009a, B:46:0x00a8, B:54:0x00ca, B:56:0x00d2, B:58:0x00da, B:59:0x00e3, B:53:0x00be, B:62:0x00e6, B:63:0x00e7, B:64:0x00ef, B:65:0x00f0, B:66:0x00f8, B:69:0x00fb, B:70:0x00fc, B:72:0x0102, B:74:0x0109, B:76:0x0111, B:82:0x013c, B:84:0x0142, B:85:0x014a, B:86:0x0152, B:77:0x0120, B:78:0x0128, B:80:0x012b, B:81:0x0134, B:87:0x0153, B:88:0x015b, B:89:0x015c, B:90:0x0164, B:96:0x0171), top: B:148:0x0068, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x015c A[Catch: all -> 0x00b5, LoadingException -> 0x00b8, RemoteException -> 0x00bb, TryCatch #8 {RemoteException -> 0x00bb, LoadingException -> 0x00b8, all -> 0x00b5, blocks: (B:21:0x0068, B:27:0x0074, B:30:0x007d, B:34:0x0083, B:36:0x008b, B:38:0x008f, B:39:0x009a, B:46:0x00a8, B:54:0x00ca, B:56:0x00d2, B:58:0x00da, B:59:0x00e3, B:53:0x00be, B:62:0x00e6, B:63:0x00e7, B:64:0x00ef, B:65:0x00f0, B:66:0x00f8, B:69:0x00fb, B:70:0x00fc, B:72:0x0102, B:74:0x0109, B:76:0x0111, B:82:0x013c, B:84:0x0142, B:85:0x014a, B:86:0x0152, B:77:0x0120, B:78:0x0128, B:80:0x012b, B:81:0x0134, B:87:0x0153, B:88:0x015b, B:89:0x015c, B:90:0x0164, B:96:0x0171), top: B:148:0x0068, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0167 A[Catch: all -> 0x0165, TRY_ENTER, TryCatch #2 {, blocks: (B:22:0x0069, B:24:0x006f, B:25:0x0071, B:93:0x0167, B:94:0x016f), top: B:142:0x0069 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:122:0x01ce, please report this as an issue */
    @NonNull
    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public static DynamiteModule c(@NonNull Context context, @NonNull a aVar, @NonNull String str) throws Throwable {
        long j2;
        DynamiteModule dynamiteModule;
        Boolean bool;
        zzq zzqVarH;
        int iZze;
        IObjectWrapper iObjectWrapperZzh;
        Object objUnwrap;
        DynamiteModule dynamiteModule2;
        g gVar;
        zzr zzrVar;
        g gVar2;
        boolean z;
        Cursor cursor;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new LoadingException("null application Context", null);
        }
        ThreadLocal threadLocal = j;
        g gVar3 = (g) threadLocal.get();
        g gVar4 = new g();
        threadLocal.set(gVar4);
        f fVar = k;
        Long l2 = (Long) fVar.get();
        long jLongValue = l2.longValue();
        try {
            j2 = 0;
            try {
                fVar.set(Long.valueOf(SystemClock.elapsedRealtime()));
                a.b bVarA = aVar.a(context, str, l);
                int i2 = bVarA.a;
                int i3 = bVarA.b;
                h hVar = null;
                int i4 = bVarA.c;
                if (i4 != 0) {
                    if (i4 != -1) {
                        if (i4 == 1 || i3 != 0) {
                            if (i4 == -1) {
                                "Selected local version of ".concat(str);
                                dynamiteModule = new DynamiteModule(applicationContext);
                            } else {
                                try {
                                    if (i4 == 1) {
                                        throw new LoadingException("VersionPolicy returned invalid code:" + i4, null);
                                    }
                                    try {
                                        synchronized (DynamiteModule.class) {
                                            if (g(context)) {
                                                throw new LoadingException("Remote loading disabled", null);
                                            }
                                            bool = e;
                                        }
                                        if (bool != null) {
                                            throw new LoadingException("Failed to determine which loading route to use.", null);
                                        }
                                        if (bool.booleanValue()) {
                                            synchronized (DynamiteModule.class) {
                                                zzrVar = n;
                                            }
                                            if (zzrVar != null) {
                                                throw new LoadingException("DynamiteLoaderV2 was not cached.", null);
                                            }
                                            gVar2 = (g) threadLocal.get();
                                            if (gVar2 != null || gVar2.a == null) {
                                                throw new LoadingException("No result cursor", null);
                                            }
                                            Context applicationContext2 = context.getApplicationContext();
                                            Cursor cursor2 = gVar2.a;
                                            ObjectWrapper.wrap(null);
                                            synchronized (DynamiteModule.class) {
                                                z = h >= 2;
                                            }
                                            Context context2 = (Context) ObjectWrapper.unwrap(z ? zzrVar.zzf(ObjectWrapper.wrap(applicationContext2), str, i3, ObjectWrapper.wrap(cursor2)) : zzrVar.zze(ObjectWrapper.wrap(applicationContext2), str, i3, ObjectWrapper.wrap(cursor2)));
                                            if (context2 == null) {
                                                throw new LoadingException("Failed to get module context", hVar);
                                            }
                                            dynamiteModule2 = new DynamiteModule(context2);
                                        } else {
                                            zzqVarH = h(context);
                                            if (zzqVarH != null) {
                                                throw new LoadingException("Failed to create IDynamiteLoader.", null);
                                            }
                                            iZze = zzqVarH.zze();
                                            if (iZze >= 3) {
                                                gVar = (g) threadLocal.get();
                                                if (gVar != null) {
                                                    throw new LoadingException("No cached result cursor holder", null);
                                                }
                                                iObjectWrapperZzh = zzqVarH.zzi(ObjectWrapper.wrap(context), str, i3, ObjectWrapper.wrap(gVar.a));
                                            } else if (iZze == 2) {
                                                iObjectWrapperZzh = zzqVarH.zzj(ObjectWrapper.wrap(context), str, i3);
                                            } else {
                                                iObjectWrapperZzh = zzqVarH.zzh(ObjectWrapper.wrap(context), str, i3);
                                            }
                                            objUnwrap = ObjectWrapper.unwrap(iObjectWrapperZzh);
                                            if (objUnwrap != null) {
                                                throw new LoadingException("Failed to load remote module.", null);
                                            }
                                            dynamiteModule2 = new DynamiteModule((Context) objUnwrap);
                                        }
                                        dynamiteModule = dynamiteModule2;
                                    } catch (RemoteException e2) {
                                        throw new LoadingException("Failed to load remote module.", e2, null);
                                    } catch (LoadingException e3) {
                                        throw e3;
                                    } catch (Throwable th) {
                                        throw new LoadingException("Failed to load remote module.", th, null);
                                    }
                                } catch (LoadingException e4) {
                                    e4.getMessage();
                                    int i5 = bVarA.a;
                                    if (i5 == 0 || aVar.a(context, str, new e(i5)).c != -1) {
                                        throw new LoadingException("Remote load failed. No local fallback found.", e4, null);
                                    }
                                    "Selected local version of ".concat(str);
                                    dynamiteModule = new DynamiteModule(applicationContext);
                                }
                            }
                            if (jLongValue == 0) {
                                k.remove();
                            } else {
                                k.set(l2);
                            }
                            cursor = gVar4.a;
                            if (cursor != null) {
                                cursor.close();
                            }
                            j.set(gVar3);
                            return dynamiteModule;
                        }
                    } else if (i2 != 0) {
                        i4 = -1;
                        if (i4 == 1) {
                        }
                        if (i4 == -1) {
                            "Selected local version of ".concat(str);
                            dynamiteModule = new DynamiteModule(applicationContext);
                        } else {
                            if (i4 == 1) {
                                throw new LoadingException("VersionPolicy returned invalid code:" + i4, null);
                            }
                            synchronized (DynamiteModule.class) {
                                if (g(context)) {
                                    throw new LoadingException("Remote loading disabled", null);
                                }
                                bool = e;
                                if (bool != null) {
                                    throw new LoadingException("Failed to determine which loading route to use.", null);
                                }
                                if (bool.booleanValue()) {
                                    synchronized (DynamiteModule.class) {
                                        zzrVar = n;
                                        if (zzrVar != null) {
                                            throw new LoadingException("DynamiteLoaderV2 was not cached.", null);
                                        }
                                        gVar2 = (g) threadLocal.get();
                                        if (gVar2 != null) {
                                        }
                                        throw new LoadingException("No result cursor", null);
                                    }
                                }
                                zzqVarH = h(context);
                                if (zzqVarH != null) {
                                    throw new LoadingException("Failed to create IDynamiteLoader.", null);
                                }
                                iZze = zzqVarH.zze();
                                if (iZze >= 3) {
                                    gVar = (g) threadLocal.get();
                                    if (gVar != null) {
                                        throw new LoadingException("No cached result cursor holder", null);
                                    }
                                    iObjectWrapperZzh = zzqVarH.zzi(ObjectWrapper.wrap(context), str, i3, ObjectWrapper.wrap(gVar.a));
                                } else if (iZze == 2) {
                                    iObjectWrapperZzh = zzqVarH.zzj(ObjectWrapper.wrap(context), str, i3);
                                } else {
                                    iObjectWrapperZzh = zzqVarH.zzh(ObjectWrapper.wrap(context), str, i3);
                                }
                                objUnwrap = ObjectWrapper.unwrap(iObjectWrapperZzh);
                                if (objUnwrap != null) {
                                    throw new LoadingException("Failed to load remote module.", null);
                                }
                                dynamiteModule2 = new DynamiteModule((Context) objUnwrap);
                                dynamiteModule = dynamiteModule2;
                            }
                        }
                        if (jLongValue == 0) {
                            k.remove();
                        } else {
                            k.set(l2);
                        }
                        cursor = gVar4.a;
                        if (cursor != null) {
                            cursor.close();
                        }
                        j.set(gVar3);
                        return dynamiteModule;
                    }
                }
                throw new LoadingException("No acceptable module " + str + " found. Local version is " + bVarA.a + " and remote version is " + bVarA.b + ".", null);
            } catch (Throwable th2) {
                th = th2;
                if (jLongValue == j2) {
                    k.remove();
                } else {
                    k.set(l2);
                }
                Cursor cursor3 = gVar4.a;
                if (cursor3 != null) {
                    cursor3.close();
                }
                j.set(gVar3);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            j2 = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0149  */
    /* JADX WARN: Code duplicated, block: B:114:0x015d A[Catch: all -> 0x00d6, TRY_LEAVE, TryCatch #11 {all -> 0x00d6, blocks: (B:3:0x0002, B:63:0x00cb, B:65:0x00d1, B:73:0x00e0, B:105:0x014c, B:114:0x015d, B:130:0x0188, B:131:0x018b, B:125:0x0180, B:71:0x00dc, B:133:0x018d, B:4:0x0003, B:7:0x000a, B:8:0x0027, B:61:0x00c8, B:21:0x004b, B:44:0x00a2, B:47:0x00a5, B:54:0x00bd, B:62:0x00ca, B:60:0x00c3), top: B:147:0x0002, inners: #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0188 A[Catch: all -> 0x00d6, TryCatch #11 {all -> 0x00d6, blocks: (B:3:0x0002, B:63:0x00cb, B:65:0x00d1, B:73:0x00e0, B:105:0x014c, B:114:0x015d, B:130:0x0188, B:131:0x018b, B:125:0x0180, B:71:0x00dc, B:133:0x018d, B:4:0x0003, B:7:0x000a, B:8:0x0027, B:61:0x00c8, B:21:0x004b, B:44:0x00a2, B:47:0x00a5, B:54:0x00bd, B:62:0x00ca, B:60:0x00c3), top: B:147:0x0002, inners: #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:158:? A[Catch: all -> 0x00d6, SYNTHETIC, TRY_LEAVE, TryCatch #11 {all -> 0x00d6, blocks: (B:3:0x0002, B:63:0x00cb, B:65:0x00d1, B:73:0x00e0, B:105:0x014c, B:114:0x015d, B:130:0x0188, B:131:0x018b, B:125:0x0180, B:71:0x00dc, B:133:0x018d, B:4:0x0003, B:7:0x000a, B:8:0x0027, B:61:0x00c8, B:21:0x004b, B:44:0x00a2, B:47:0x00a5, B:54:0x00bd, B:62:0x00ca, B:60:0x00c3), top: B:147:0x0002, inners: #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00b1 A[Catch: all -> 0x0038, TryCatch #12 {all -> 0x0038, blocks: (B:9:0x0028, B:11:0x0034, B:51:0x00ba, B:16:0x003d, B:18:0x0044, B:20:0x004a, B:25:0x0051, B:27:0x0055, B:30:0x005e, B:32:0x0066, B:35:0x006d, B:42:0x0099, B:43:0x00a1, B:38:0x0074, B:40:0x007a, B:41:0x008b, B:46:0x00a4, B:49:0x00a7, B:50:0x00b1, B:17:0x0040), top: B:148:0x0028, inners: #14 }] */
    public static int d(@NonNull Context context, @NonNull String str, boolean z) {
        Throwable th;
        RemoteException remoteException;
        Cursor cursor;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool = e;
                boolean z2 = true;
                int iZzg = 0;
                Cursor cursor2 = null;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            try {
                                ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                                if (classLoader == ClassLoader.getSystemClassLoader()) {
                                    bool = Boolean.FALSE;
                                } else if (classLoader != null) {
                                    try {
                                        f(classLoader);
                                    } catch (LoadingException unused) {
                                    }
                                    bool = Boolean.TRUE;
                                } else {
                                    if (!g(context)) {
                                        return 0;
                                    }
                                    if (g) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    } else {
                                        Boolean bool2 = Boolean.TRUE;
                                        if (bool2.equals(null)) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        } else {
                                            try {
                                                int iE = e(context, str, z, true);
                                                String str2 = f;
                                                if (str2 != null && !str2.isEmpty()) {
                                                    ClassLoader classLoaderA = ii1.d.a();
                                                    if (classLoaderA == null) {
                                                        if (Build.VERSION.SDK_INT >= 29) {
                                                            ii1.b.a();
                                                            String str3 = f;
                                                            com.google.android.gms.common.internal.g.i(str3);
                                                            classLoaderA = ii1.a.a(ClassLoader.getSystemClassLoader(), str3);
                                                        } else {
                                                            String str4 = f;
                                                            com.google.android.gms.common.internal.g.i(str4);
                                                            classLoaderA = new ii1.e(str4, ClassLoader.getSystemClassLoader());
                                                        }
                                                    }
                                                    f(classLoaderA);
                                                    declaredField.set(null, classLoaderA);
                                                    e = bool2;
                                                    return iE;
                                                }
                                                return iE;
                                            } catch (LoadingException unused2) {
                                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                                bool = Boolean.FALSE;
                                            }
                                        }
                                    }
                                }
                                e = bool;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e2) {
                        e2.toString();
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return e(context, str, z, false);
                    } catch (LoadingException e3) {
                        e3.getMessage();
                        return 0;
                    }
                }
                zzq zzqVarH = h(context);
                if (zzqVarH != null) {
                    try {
                        int iZze = zzqVarH.zze();
                        if (iZze >= 3) {
                            ThreadLocal threadLocal = j;
                            g gVar = (g) threadLocal.get();
                            if (gVar == null || (cursor = gVar.a) == null) {
                                Cursor cursor3 = (Cursor) ObjectWrapper.unwrap(zzqVarH.zzk(ObjectWrapper.wrap(context), str, z, ((Long) k.get()).longValue()));
                                if (cursor3 != null) {
                                    try {
                                        if (cursor3.moveToFirst()) {
                                            int i2 = cursor3.getInt(0);
                                            if (i2 > 0) {
                                                g gVar2 = (g) threadLocal.get();
                                                if (gVar2 == null || gVar2.a != null) {
                                                    z2 = false;
                                                } else {
                                                    gVar2.a = cursor3;
                                                }
                                                cursor2 = z2 ? null : cursor3;
                                            }
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                            iZzg = i2;
                                        } else if (cursor3 != null) {
                                            cursor3.close();
                                        }
                                    } catch (RemoteException e4) {
                                        remoteException = e4;
                                        cursor2 = cursor3;
                                        try {
                                            remoteException.getMessage();
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            if (cursor2 != null) {
                                                throw th;
                                            }
                                            cursor2.close();
                                            throw th;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        cursor2 = cursor3;
                                        if (cursor2 != null) {
                                            throw th;
                                        }
                                        cursor2.close();
                                        throw th;
                                    }
                                } else if (cursor3 != null) {
                                    cursor3.close();
                                }
                            } else {
                                iZzg = cursor.getInt(0);
                            }
                        } else {
                            iZzg = iZze == 2 ? zzqVarH.zzg(ObjectWrapper.wrap(context), str, z) : zzqVarH.zzf(ObjectWrapper.wrap(context), str, z);
                        }
                    } catch (RemoteException e5) {
                        remoteException = e5;
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
                return iZzg;
            }
        } catch (Throwable th6) {
            try {
                com.google.android.gms.common.internal.g.i(context);
                throw th6;
            } catch (Exception unused3) {
                throw th6;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:72:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    public static int e(Context context, String str, boolean z, boolean z2) throws Throwable {
        Throwable th;
        Exception exc;
        boolean z3;
        ?? r1 = 0;
        ?? r2 = 0;
        ?? r3 = 0;
        ?? r4 = 0;
        try {
            try {
                boolean z4 = true;
                Cursor cursorQuery = context.getContentResolver().query(new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartTime", String.valueOf(((Long) k.get()).longValue())).build(), null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            boolean z5 = false;
                            int i2 = cursorQuery.getInt(0);
                            if (i2 > 0) {
                                synchronized (DynamiteModule.class) {
                                    try {
                                        f = cursorQuery.getString(2);
                                        int columnIndex = cursorQuery.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            h = cursorQuery.getInt(columnIndex);
                                        }
                                        int columnIndex2 = cursorQuery.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            z3 = cursorQuery.getInt(columnIndex2) != 0;
                                            g = z3;
                                        } else {
                                            z3 = false;
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                g gVar = (g) j.get();
                                if (gVar == null || gVar.a != null) {
                                    z4 = false;
                                } else {
                                    gVar.a = cursorQuery;
                                }
                                z5 = z3;
                                if (z4) {
                                    cursorQuery = null;
                                }
                            }
                            if (z2 && z5) {
                                throw new LoadingException("forcing fallback to container DynamiteLoader impl", r3 == true ? 1 : 0);
                            }
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return i2;
                        }
                    } catch (Exception e2) {
                        exc = e2;
                        if (exc instanceof LoadingException) {
                            throw exc;
                        }
                        throw new LoadingException("V2 version check failed: " + exc.getMessage(), exc, r2 == true ? 1 : 0);
                    }
                }
                throw new LoadingException("Failed to connect to dynamite module ContentResolver.", r4 == true ? 1 : 0);
            } catch (Throwable th3) {
                th = th3;
                r1 = context;
                if (r1 != 0) {
                    throw th;
                }
                r1.close();
                throw th;
            }
        } catch (Exception e3) {
            exc = e3;
        } catch (Throwable th4) {
            th = th4;
            if (r1 != 0) {
                throw th;
            }
            r1.close();
            throw th;
        }
    }

    @GuardedBy("DynamiteModule.class")
    public static void f(ClassLoader classLoader) throws LoadingException {
        zzr zzrVar;
        h hVar = null;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(new Class[0]).newInstance(new Object[0]);
            if (iBinder == null) {
                zzrVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                zzrVar = iInterfaceQueryLocalInterface instanceof zzr ? (zzr) iInterfaceQueryLocalInterface : new zzr(iBinder);
            }
            n = zzrVar;
        } catch (ClassNotFoundException e2) {
            e = e2;
            throw new LoadingException("Failed to instantiate dynamite loader", e, hVar);
        } catch (IllegalAccessException e3) {
            e = e3;
            throw new LoadingException("Failed to instantiate dynamite loader", e, hVar);
        } catch (InstantiationException e4) {
            e = e4;
            throw new LoadingException("Failed to instantiate dynamite loader", e, hVar);
        } catch (NoSuchMethodException e5) {
            e = e5;
            throw new LoadingException("Failed to instantiate dynamite loader", e, hVar);
        } catch (InvocationTargetException e6) {
            e = e6;
            throw new LoadingException("Failed to instantiate dynamite loader", e, hVar);
        }
    }

    @GuardedBy("DynamiteModule.class")
    public static boolean g(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(i)) {
            return true;
        }
        boolean z = false;
        if (i == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", 0);
            if (i.b.b(ExceptionCode.CRASH_EXCEPTION, context) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z = true;
            }
            i = Boolean.valueOf(z);
            if (z && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                g = true;
            }
        }
        return z;
    }

    @Nullable
    public static zzq h(Context context) {
        zzq zzqVar;
        synchronized (DynamiteModule.class) {
            zzq zzqVar2 = m;
            if (zzqVar2 != null) {
                return zzqVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    zzqVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    zzqVar = iInterfaceQueryLocalInterface instanceof zzq ? (zzq) iInterfaceQueryLocalInterface : new zzq(iBinder);
                }
                if (zzqVar != null) {
                    m = zzqVar;
                    return zzqVar;
                }
            } catch (Exception e2) {
                e2.getMessage();
            }
            return null;
        }
    }

    @NonNull
    @KeepForSdk
    public final IBinder b(@NonNull String str) throws LoadingException {
        try {
            return (IBinder) this.a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e2) {
            throw new LoadingException("Failed to instantiate module class: ".concat(str), e2, null);
        }
    }
}
