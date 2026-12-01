package ws1;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.ConditionVariable;
import android.os.Debug;
import android.os.Environment;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StatFs;
import android.os.StrictMode;
import android.taobao.windvane.extra.uc.u;
import aq0.a0;
import com.lazada.msg.ui.component.translationpanel.i;
import com.taobao.message.platform.service.impl.action.messagesetting.MessageSettingAction;
import com.taobao.monitor.impl.data.fps.ScrollFrameCollector;
import com.taobao.powermsg.common.protocol.MsgSubType;
import com.taobao.tao.messagekit.base.network.AccsConnection;
import com.taobao.tao.messagekit.base.network.MtopConnection;
import com.taobao.zcache.global.ZCacheGlobal;
import com.uc.crashsdk.JNIBridge;
import com.uc.crashsdk.export.CustomInfo;
import com.uc.crashsdk.export.ExitType;
import com.uc.crashsdk.export.ICrashClient;
import com.uc.crashsdk.export.LogType;
import io.reactivex.annotations.SchedulerSupport;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements Thread.UncaughtExceptionHandler {
    public static long b;
    public static String i;
    public final ArrayList a = new ArrayList();
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static boolean d = false;
    public static final Random e = new Random();
    public static long f = 0;
    public static long g = -1;
    public static boolean h = true;
    public static String j = "";
    public static String k = null;
    public static String l = null;
    public static String m = null;
    public static final Object n = new Object();
    public static final ConditionVariable o = new ConditionVariable();
    public static final Object p = new Object();
    public static final Object q = new Object();
    public static final Object r = new Object();
    public static final ArrayList<String> s = new ArrayList<>();
    public static int t = 0;
    public static String u = null;
    public static boolean v = false;
    public static String w = null;
    public static String x = null;
    public static final Object y = new Object();
    public static final Object z = new Object();
    public static HashMap A = null;
    public static String B = null;
    public static int C = -1;
    public static int D = -1;
    public static int E = -1;
    public static int F = -1;
    public static int G = -1;
    public static int H = -1;
    public static int I = -1;
    public static String J = "?";
    public static boolean K = false;
    public static boolean L = false;
    public static int M = 0;
    public static int N = 0;
    public static boolean O = false;
    public static final xs1.d P = new xs1.d(MsgSubType.reqMsg);
    public static final c Q = new c();
    public static boolean R = false;
    public static final xs1.d S = new xs1.d(412);
    public static Thread.UncaughtExceptionHandler T = null;
    public static Throwable U = null;
    public static boolean V = false;
    public static boolean W = false;
    public static xs1.d X = null;
    public static final Object Y = new Object();
    public static int Z = 101;
    public static final xs1.d a0 = new xs1.d(407);
    public static final Object b0 = new Object();
    public static volatile boolean c0 = false;
    public static final Object d0 = new Object();
    public static ParcelFileDescriptor e0 = null;
    public static boolean f0 = false;
    public static boolean g0 = false;

    public static class b implements Comparator<File> {
        @Override // java.util.Comparator
        public final /* synthetic */ int compare(File file, File file2) {
            File file3 = file;
            File file4 = file2;
            if (file3.lastModified() > file4.lastModified()) {
                return 1;
            }
            return file3.lastModified() < file4.lastModified() ? -1 : 0;
        }
    }

    public static class c extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            StringBuilder sbG;
            StringBuilder sbG2;
            String action = intent.getAction();
            if (!"android.intent.action.BATTERY_CHANGED".equals(action)) {
                if ("android.intent.action.BATTERY_LOW".equals(action) || "android.intent.action.BATTERY_OKAY".equals(action)) {
                    e.K = "android.intent.action.BATTERY_LOW".equals(action);
                    if (ws1.b.s && (sbG = e.g()) != null) {
                        JNIBridge.set(ScrollFrameCollector.MOVIE_BIG_JANK_FRAME_TIME, sbG.toString());
                    }
                    e.L = true;
                    e.h();
                    return;
                }
                if ("android.intent.action.ANR".equals(action)) {
                    try {
                        e.Y(context);
                        return;
                    } catch (Throwable th) {
                        xs1.f.h(false, th);
                        return;
                    }
                }
                return;
            }
            e.C = intent.getIntExtra("level", -1);
            e.D = intent.getIntExtra("scale", -1);
            e.E = intent.getIntExtra("voltage", -1);
            e.F = intent.getIntExtra("health", -1);
            e.G = intent.getIntExtra("plugged", -1);
            e.H = intent.getIntExtra("status", -1);
            e.I = intent.getIntExtra("temperature", -1);
            e.J = intent.getStringExtra("technology");
            int i = e.M + 1;
            e.M = i;
            if (i >= 2) {
                if (ws1.b.s && (sbG2 = e.g()) != null) {
                    JNIBridge.set(ScrollFrameCollector.MOVIE_BIG_JANK_FRAME_TIME, sbG2.toString());
                }
                e.L = true;
                e.h();
                e.M = 0;
            }
        }
    }

    public static class d {
        public long a = 0;
        public long b = 0;
        public int c = 0;
        public int d = 0;
        public boolean e = false;
        public boolean f = false;
        public boolean g = false;
    }

    public e() {
        try {
            int i2 = g.a.mReservedJavaFileHandleCount;
            for (int i3 = 0; i3 < i2; i3++) {
                try {
                    this.a.add(new FileInputStream("/dev/null"));
                } catch (Exception e2) {
                    xs1.f.h(false, e2);
                    return;
                }
            }
        } catch (Throwable th) {
            xs1.f.h(false, th);
        }
    }

    public static void A(a aVar, String str, long j2) {
        String strNativeDumpThreads;
        String str2 = null;
        if (ws1.b.s) {
            try {
                aVar.flush();
            } catch (Throwable th) {
                xs1.f.h(false, th);
            }
            strNativeDumpThreads = JNIBridge.nativeDumpThreads(str, j2);
            if (g0 || strNativeDumpThreads == null || strNativeDumpThreads.length() >= 512 || !strNativeDumpThreads.startsWith("/") || strNativeDumpThreads.indexOf(10) >= 0) {
                str2 = strNativeDumpThreads;
            } else {
                str2 = strNativeDumpThreads;
                strNativeDumpThreads = u.c(strNativeDumpThreads) ? null : "Can not found ".concat(strNativeDumpThreads);
            }
        } else {
            strNativeDumpThreads = "Native not initialized, skip dump!";
        }
        if (strNativeDumpThreads != null) {
            try {
                aVar.write(strNativeDumpThreads.getBytes("UTF-8"));
                aVar.write("\n".getBytes("UTF-8"));
            } catch (Throwable th2) {
                xs1.f.h(false, th2);
            }
            q(aVar);
        } else if (str2 != null && !g0) {
            L(aVar, str2, 1048576);
            File file = new File(str2);
            if (file.exists()) {
                file.delete();
            }
        }
        try {
            aVar.flush();
        } catch (Throwable th3) {
            xs1.f.h(false, th3);
        }
    }

    public static void B(a aVar, String str, String str2) {
        h = false;
        try {
            Locale locale = Locale.US;
            aVar.write(("$^" + str + "`" + str2 + "^$").getBytes("UTF-8"));
        } catch (Throwable th) {
            xs1.f.h(false, th);
        }
        h = true;
    }

    public static void C(a aVar, String str, HashSet hashSet) {
        if (xs1.f.l(str) || hashSet.contains(str) || str.equals("/storage/emulated")) {
            return;
        }
        hashSet.add(str);
        try {
            StatFs statFs = new StatFs(str);
            long j2 = j(statFs, "getBlockCountLong", "getBlockCount");
            long j3 = j(statFs, "getBlockSizeLong", "getBlockSize");
            if ((j2 / 1024) * j3 < 10240) {
                return;
            }
            long j4 = j(statFs, "getAvailableBlocksLong", "getAvailableBlocks");
            long j5 = j(statFs, "getFreeBlocksLong", "getFreeBlocks");
            try {
                Locale locale = Locale.US;
                aVar.write(str.concat(":\n").getBytes("UTF-8"));
                double d2 = j3;
                aVar.write(("  total:      " + ((long) (((j2 * 1.0d) * d2) / 1024.0d)) + " kB\n").getBytes("UTF-8"));
                aVar.write(("  available:  " + ((long) (((((double) j4) * 1.0d) * d2) / 1024.0d)) + " kB\n").getBytes("UTF-8"));
                aVar.write(("  free:       " + ((long) (((((double) j5) * 1.0d) * d2) / 1024.0d)) + " kB\n").getBytes("UTF-8"));
                aVar.write(("  block size: " + j3 + " B\n\n").getBytes("UTF-8"));
            } catch (Throwable th) {
                v(th, aVar);
            }
        } catch (Throwable unused) {
        }
    }

    public static void D(boolean z2) {
        File[] fileArrListFiles;
        try {
            String str = ws1.b.a;
            if (ws1.b.y(g.f()) && (fileArrListFiles = new File(g.f()).listFiles()) != null) {
                CustomInfo customInfo = g.a;
                int i2 = customInfo.mMaxBuiltinLogFilesCount;
                int i3 = customInfo.mMaxCustomLogFilesCount;
                if (fileArrListFiles.length < Math.min(i2, i3)) {
                    return;
                }
                int i4 = 0;
                int i5 = 0;
                for (File file : fileArrListFiles) {
                    if (R(file)) {
                        i4++;
                    } else {
                        i5++;
                    }
                }
                int i6 = (!z2 || i4 < i2) ? 0 : (i4 - i2) + 1;
                int i7 = (z2 || i5 < i3) ? 0 : (i5 - i3) + 1;
                if (i6 == 0 && i7 == 0) {
                    return;
                }
                Arrays.sort(fileArrListFiles, new b());
                int i8 = i6;
                int i9 = i7;
                for (File file2 : fileArrListFiles) {
                    boolean zR = R(file2);
                    if (zR && i8 > 0) {
                        l7.a.d("Delete oldest crash log: " + file2.getPath());
                        file2.delete();
                        i8 += -1;
                    } else if (!zR && i9 > 0) {
                        l7.a.d("Delete oldest custom log: " + file2.getPath());
                        file2.delete();
                        i9 += -1;
                    }
                    if (i8 == 0 && i9 == 0) {
                        break;
                    }
                }
                f.e(16, i6 + i7);
                if (i6 > 0) {
                    f.e(22, i6);
                }
                if (i7 > 0) {
                    f.e(23, i7);
                }
            }
        } catch (Throwable th) {
            xs1.f.h(false, th);
        }
    }

    public static void E(boolean z2, boolean z3) {
        if (!d) {
            if (ws1.b.s) {
                JNIBridge.set(1, true);
            }
            d = true;
        }
        try {
            String strK0 = k0();
            if (xs1.f.l(strK0)) {
                l7.a.d("CrashHandler url is empty!");
                return;
            }
            if (xs1.e.f(z2 ? 1 : 0, new xs1.d(406, new Object[]{strK0, Boolean.valueOf(z3), Boolean.valueOf(z2)}), 0L) && z2) {
                ConditionVariable conditionVariable = o;
                conditionVariable.close();
                if (conditionVariable.block(3000L)) {
                    return;
                }
                l7.a.d("timeout to wait for uploading");
            }
        } catch (Throwable th) {
            xs1.f.h(false, th);
        }
    }

    public static boolean F() {
        if (f == 0) {
            f = 2L;
            String str = ws1.b.a;
            if (g0("debug.crs.".concat("logs")) == 1) {
                f = 1L;
            }
        }
        return f == 1;
    }

    public static boolean G(ParcelFileDescriptor parcelFileDescriptor) {
        if (f0) {
            l7.a.h("crashsdk", "Can not call setHostFd and getHostFd in the same process!");
            return false;
        }
        if (!ws1.b.s) {
            l7.a.h("crashsdk", "Crash so is not loaded!");
            return false;
        }
        if (e0 != null) {
            l7.a.g("crashsdk", "Has already set host fd!");
        }
        e0 = parcelFileDescriptor;
        int fd = parcelFileDescriptor.getFd();
        int iNativeCmd = (int) JNIBridge.nativeCmd(13, fd, null, null);
        g0 = iNativeCmd != -1;
        return fd == -1 || iNativeCmd != -1;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0125 A[Catch: all -> 0x00aa, TryCatch #7 {all -> 0x00aa, blocks: (B:41:0x0067, B:46:0x0088, B:48:0x0093, B:52:0x009b, B:54:0x00a0, B:56:0x00a6, B:60:0x00af, B:62:0x00b5, B:64:0x00ba, B:66:0x00c0, B:76:0x00dd, B:81:0x00e9, B:80:0x00e6, B:75:0x00da, B:93:0x010f, B:98:0x011b, B:97:0x0118, B:92:0x010c, B:88:0x00fc, B:99:0x011d, B:101:0x0125, B:102:0x0128, B:104:0x0130, B:106:0x0138, B:71:0x00ca, B:45:0x0085, B:42:0x006a, B:77:0x00e1, B:68:0x00c5, B:89:0x00ff, B:94:0x0111, B:72:0x00cd, B:49:0x0096, B:85:0x00f7), top: B:150:0x0067, inners: #1, #4, #6, #8, #10, #11, #13, #15 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0130 A[Catch: all -> 0x00aa, TryCatch #7 {all -> 0x00aa, blocks: (B:41:0x0067, B:46:0x0088, B:48:0x0093, B:52:0x009b, B:54:0x00a0, B:56:0x00a6, B:60:0x00af, B:62:0x00b5, B:64:0x00ba, B:66:0x00c0, B:76:0x00dd, B:81:0x00e9, B:80:0x00e6, B:75:0x00da, B:93:0x010f, B:98:0x011b, B:97:0x0118, B:92:0x010c, B:88:0x00fc, B:99:0x011d, B:101:0x0125, B:102:0x0128, B:104:0x0130, B:106:0x0138, B:71:0x00ca, B:45:0x0085, B:42:0x006a, B:77:0x00e1, B:68:0x00c5, B:89:0x00ff, B:94:0x0111, B:72:0x00cd, B:49:0x0096, B:85:0x00f7), top: B:150:0x0067, inners: #1, #4, #6, #8, #10, #11, #13, #15 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0138 A[Catch: all -> 0x00aa, TRY_LEAVE, TryCatch #7 {all -> 0x00aa, blocks: (B:41:0x0067, B:46:0x0088, B:48:0x0093, B:52:0x009b, B:54:0x00a0, B:56:0x00a6, B:60:0x00af, B:62:0x00b5, B:64:0x00ba, B:66:0x00c0, B:76:0x00dd, B:81:0x00e9, B:80:0x00e6, B:75:0x00da, B:93:0x010f, B:98:0x011b, B:97:0x0118, B:92:0x010c, B:88:0x00fc, B:99:0x011d, B:101:0x0125, B:102:0x0128, B:104:0x0130, B:106:0x0138, B:71:0x00ca, B:45:0x0085, B:42:0x006a, B:77:0x00e1, B:68:0x00c5, B:89:0x00ff, B:94:0x0111, B:72:0x00cd, B:49:0x0096, B:85:0x00f7), top: B:150:0x0067, inners: #1, #4, #6, #8, #10, #11, #13, #15 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0152 A[Catch: all -> 0x0160, TryCatch #0 {all -> 0x0160, blocks: (B:112:0x0149, B:114:0x0152, B:116:0x015c, B:119:0x0162, B:121:0x0166, B:122:0x016d, B:123:0x016f, B:125:0x0173, B:126:0x017b), top: B:136:0x0149, outer: #17 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x015c A[Catch: all -> 0x0160, TryCatch #0 {all -> 0x0160, blocks: (B:112:0x0149, B:114:0x0152, B:116:0x015c, B:119:0x0162, B:121:0x0166, B:122:0x016d, B:123:0x016f, B:125:0x0173, B:126:0x017b), top: B:136:0x0149, outer: #17 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x0166 A[Catch: all -> 0x0160, TryCatch #0 {all -> 0x0160, blocks: (B:112:0x0149, B:114:0x0152, B:116:0x015c, B:119:0x0162, B:121:0x0166, B:122:0x016d, B:123:0x016f, B:125:0x0173, B:126:0x017b), top: B:136:0x0149, outer: #17 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x0173 A[Catch: all -> 0x0160, TryCatch #0 {all -> 0x0160, blocks: (B:112:0x0149, B:114:0x0152, B:116:0x015c, B:119:0x0162, B:121:0x0166, B:122:0x016d, B:123:0x016f, B:125:0x0173, B:126:0x017b), top: B:136:0x0149, outer: #17 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x0149 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x006a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x00c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0055  */
    /* JADX WARN: Code duplicated, block: B:38:0x005c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0065  */
    /* JADX WARN: Code duplicated, block: B:48:0x0093 A[Catch: all -> 0x00aa, TRY_LEAVE, TryCatch #7 {all -> 0x00aa, blocks: (B:41:0x0067, B:46:0x0088, B:48:0x0093, B:52:0x009b, B:54:0x00a0, B:56:0x00a6, B:60:0x00af, B:62:0x00b5, B:64:0x00ba, B:66:0x00c0, B:76:0x00dd, B:81:0x00e9, B:80:0x00e6, B:75:0x00da, B:93:0x010f, B:98:0x011b, B:97:0x0118, B:92:0x010c, B:88:0x00fc, B:99:0x011d, B:101:0x0125, B:102:0x0128, B:104:0x0130, B:106:0x0138, B:71:0x00ca, B:45:0x0085, B:42:0x006a, B:77:0x00e1, B:68:0x00c5, B:89:0x00ff, B:94:0x0111, B:72:0x00cd, B:49:0x0096, B:85:0x00f7), top: B:150:0x0067, inners: #1, #4, #6, #8, #10, #11, #13, #15 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00a0 A[Catch: all -> 0x00aa, TryCatch #7 {all -> 0x00aa, blocks: (B:41:0x0067, B:46:0x0088, B:48:0x0093, B:52:0x009b, B:54:0x00a0, B:56:0x00a6, B:60:0x00af, B:62:0x00b5, B:64:0x00ba, B:66:0x00c0, B:76:0x00dd, B:81:0x00e9, B:80:0x00e6, B:75:0x00da, B:93:0x010f, B:98:0x011b, B:97:0x0118, B:92:0x010c, B:88:0x00fc, B:99:0x011d, B:101:0x0125, B:102:0x0128, B:104:0x0130, B:106:0x0138, B:71:0x00ca, B:45:0x0085, B:42:0x006a, B:77:0x00e1, B:68:0x00c5, B:89:0x00ff, B:94:0x0111, B:72:0x00cd, B:49:0x0096, B:85:0x00f7), top: B:150:0x0067, inners: #1, #4, #6, #8, #10, #11, #13, #15 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00af A[Catch: all -> 0x00aa, TryCatch #7 {all -> 0x00aa, blocks: (B:41:0x0067, B:46:0x0088, B:48:0x0093, B:52:0x009b, B:54:0x00a0, B:56:0x00a6, B:60:0x00af, B:62:0x00b5, B:64:0x00ba, B:66:0x00c0, B:76:0x00dd, B:81:0x00e9, B:80:0x00e6, B:75:0x00da, B:93:0x010f, B:98:0x011b, B:97:0x0118, B:92:0x010c, B:88:0x00fc, B:99:0x011d, B:101:0x0125, B:102:0x0128, B:104:0x0130, B:106:0x0138, B:71:0x00ca, B:45:0x0085, B:42:0x006a, B:77:0x00e1, B:68:0x00c5, B:89:0x00ff, B:94:0x0111, B:72:0x00cd, B:49:0x0096, B:85:0x00f7), top: B:150:0x0067, inners: #1, #4, #6, #8, #10, #11, #13, #15 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00ba A[Catch: all -> 0x00aa, TryCatch #7 {all -> 0x00aa, blocks: (B:41:0x0067, B:46:0x0088, B:48:0x0093, B:52:0x009b, B:54:0x00a0, B:56:0x00a6, B:60:0x00af, B:62:0x00b5, B:64:0x00ba, B:66:0x00c0, B:76:0x00dd, B:81:0x00e9, B:80:0x00e6, B:75:0x00da, B:93:0x010f, B:98:0x011b, B:97:0x0118, B:92:0x010c, B:88:0x00fc, B:99:0x011d, B:101:0x0125, B:102:0x0128, B:104:0x0130, B:106:0x0138, B:71:0x00ca, B:45:0x0085, B:42:0x006a, B:77:0x00e1, B:68:0x00c5, B:89:0x00ff, B:94:0x0111, B:72:0x00cd, B:49:0x0096, B:85:0x00f7), top: B:150:0x0067, inners: #1, #4, #6, #8, #10, #11, #13, #15 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:99:0x011d A[Catch: all -> 0x00aa, TryCatch #7 {all -> 0x00aa, blocks: (B:41:0x0067, B:46:0x0088, B:48:0x0093, B:52:0x009b, B:54:0x00a0, B:56:0x00a6, B:60:0x00af, B:62:0x00b5, B:64:0x00ba, B:66:0x00c0, B:76:0x00dd, B:81:0x00e9, B:80:0x00e6, B:75:0x00da, B:93:0x010f, B:98:0x011b, B:97:0x0118, B:92:0x010c, B:88:0x00fc, B:99:0x011d, B:101:0x0125, B:102:0x0128, B:104:0x0130, B:106:0x0138, B:71:0x00ca, B:45:0x0085, B:42:0x006a, B:77:0x00e1, B:68:0x00c5, B:89:0x00ff, B:94:0x0111, B:72:0x00cd, B:49:0x0096, B:85:0x00f7), top: B:150:0x0067, inners: #1, #4, #6, #8, #10, #11, #13, #15 }] */
    public static boolean H(String str, long j2, StringBuffer stringBuffer, String str2, long j3, ArrayList<String> arrayList, ArrayList<String> arrayList2, ArrayList<String> arrayList3, String str3) {
        FileOutputStream fileOutputStream;
        a aVar;
        String str4;
        ArrayList<String> arrayList4;
        String str5;
        if (j2 == 0) {
            try {
                fileOutputStream = new FileOutputStream(str);
            } catch (Throwable th) {
                th = th;
                fileOutputStream = null;
                aVar = null;
                str4 = null;
                xs1.f.h(false, th);
                if (aVar == null) {
                    xs1.f.f(aVar);
                    xs1.f.f(fileOutputStream);
                    return false;
                }
                if ((j3 & 1) != 0) {
                    try {
                        P(aVar, str, str2);
                        try {
                            aVar.write(stringBuffer.toString().getBytes());
                            aVar.write("\n".getBytes("UTF-8"));
                            aVar.flush();
                        } catch (Throwable th2) {
                            v(th2, aVar);
                        }
                        q(aVar);
                        if ((j3 & 4) != 0) {
                            O(aVar);
                            try {
                                aVar.flush();
                            } catch (Throwable th3) {
                                xs1.f.h(false, th3);
                            }
                            if (arrayList != null) {
                                ws1.a.k(aVar, arrayList);
                            }
                            if (arrayList2 != null) {
                                ws1.a.o(aVar, arrayList2);
                            }
                            if (arrayList3 != null) {
                                ws1.a.s(aVar, arrayList3);
                            }
                            if (str3 != null) {
                                try {
                                    aVar.flush();
                                } catch (Throwable th4) {
                                    v(th4, aVar);
                                }
                                try {
                                    aVar.write("threads dump:\n".getBytes("UTF-8"));
                                } catch (Throwable th5) {
                                    v(th5, aVar);
                                }
                                h = false;
                                w = str3;
                                try {
                                    A(aVar, str3, j2);
                                } catch (Throwable th6) {
                                    v(th6, aVar);
                                }
                                w = str4;
                                h = true;
                                if ((j3 & 8) == 0) {
                                    if ((j3 & 16) != 0) {
                                        d0(aVar);
                                    }
                                    if ((j3 & 2) != 0) {
                                        aVar.f();
                                        y(aVar);
                                    }
                                    if (j2 != 0) {
                                        S(aVar);
                                    }
                                } else {
                                    if ((j3 & 16) != 0) {
                                        d0(aVar);
                                    }
                                    if ((j3 & 2) != 0) {
                                        aVar.f();
                                        y(aVar);
                                    }
                                    if (j2 != 0) {
                                        S(aVar);
                                    }
                                }
                            } else if ((j3 & 8) == 0) {
                                if ((j3 & 16) != 0) {
                                    d0(aVar);
                                }
                                if ((j3 & 2) != 0) {
                                    aVar.f();
                                    y(aVar);
                                }
                                if (j2 != 0) {
                                    S(aVar);
                                }
                            } else {
                                if ((j3 & 16) != 0) {
                                    d0(aVar);
                                }
                                if ((j3 & 2) != 0) {
                                    aVar.f();
                                    y(aVar);
                                }
                                if (j2 != 0) {
                                    S(aVar);
                                }
                            }
                        } else {
                            if (arrayList != null) {
                                ws1.a.k(aVar, arrayList);
                            }
                            if (arrayList2 != null) {
                                ws1.a.o(aVar, arrayList2);
                            }
                            if (arrayList3 != null) {
                                ws1.a.s(aVar, arrayList3);
                            }
                            if (str3 != null) {
                                aVar.flush();
                                aVar.write("threads dump:\n".getBytes("UTF-8"));
                                h = false;
                                w = str3;
                                A(aVar, str3, j2);
                                w = str4;
                                h = true;
                                if ((j3 & 8) == 0) {
                                    if ((j3 & 16) != 0) {
                                        d0(aVar);
                                    }
                                    if ((j3 & 2) != 0) {
                                        aVar.f();
                                        y(aVar);
                                    }
                                    if (j2 != 0) {
                                        S(aVar);
                                    }
                                } else {
                                    if ((j3 & 16) != 0) {
                                        d0(aVar);
                                    }
                                    if ((j3 & 2) != 0) {
                                        aVar.f();
                                        y(aVar);
                                    }
                                    if (j2 != 0) {
                                        S(aVar);
                                    }
                                }
                            } else if ((j3 & 8) == 0) {
                                if ((j3 & 16) != 0) {
                                    d0(aVar);
                                }
                                if ((j3 & 2) != 0) {
                                    aVar.f();
                                    y(aVar);
                                }
                                if (j2 != 0) {
                                    S(aVar);
                                }
                            } else {
                                if ((j3 & 16) != 0) {
                                    d0(aVar);
                                }
                                if ((j3 & 2) != 0) {
                                    aVar.f();
                                    y(aVar);
                                }
                                if (j2 != 0) {
                                    S(aVar);
                                }
                            }
                        }
                    } catch (Throwable th7) {
                        try {
                            v(th7, aVar);
                        } catch (Throwable th8) {
                            xs1.f.f(aVar);
                            xs1.f.f(fileOutputStream);
                            throw th8;
                        }
                    }
                } else {
                    aVar.write(stringBuffer.toString().getBytes());
                    aVar.write("\n".getBytes("UTF-8"));
                    aVar.flush();
                    q(aVar);
                    if ((j3 & 4) != 0) {
                        O(aVar);
                        aVar.flush();
                        if (arrayList != null) {
                            ws1.a.k(aVar, arrayList);
                        }
                        if (arrayList2 != null) {
                            ws1.a.o(aVar, arrayList2);
                        }
                        if (arrayList3 != null) {
                            ws1.a.s(aVar, arrayList3);
                        }
                        if (str3 != null) {
                            aVar.flush();
                            aVar.write("threads dump:\n".getBytes("UTF-8"));
                            h = false;
                            w = str3;
                            A(aVar, str3, j2);
                            w = str4;
                            h = true;
                            if ((j3 & 8) == 0) {
                                if ((j3 & 16) != 0) {
                                    d0(aVar);
                                }
                                if ((j3 & 2) != 0) {
                                    aVar.f();
                                    y(aVar);
                                }
                                if (j2 != 0) {
                                    S(aVar);
                                }
                            } else {
                                if ((j3 & 16) != 0) {
                                    d0(aVar);
                                }
                                if ((j3 & 2) != 0) {
                                    aVar.f();
                                    y(aVar);
                                }
                                if (j2 != 0) {
                                    S(aVar);
                                }
                            }
                        } else if ((j3 & 8) == 0) {
                            if ((j3 & 16) != 0) {
                                d0(aVar);
                            }
                            if ((j3 & 2) != 0) {
                                aVar.f();
                                y(aVar);
                            }
                            if (j2 != 0) {
                                S(aVar);
                            }
                        } else {
                            if ((j3 & 16) != 0) {
                                d0(aVar);
                            }
                            if ((j3 & 2) != 0) {
                                aVar.f();
                                y(aVar);
                            }
                            if (j2 != 0) {
                                S(aVar);
                            }
                        }
                    } else {
                        if (arrayList != null) {
                            ws1.a.k(aVar, arrayList);
                        }
                        if (arrayList2 != null) {
                            ws1.a.o(aVar, arrayList2);
                        }
                        if (arrayList3 != null) {
                            ws1.a.s(aVar, arrayList3);
                        }
                        if (str3 != null) {
                            aVar.flush();
                            aVar.write("threads dump:\n".getBytes("UTF-8"));
                            h = false;
                            w = str3;
                            A(aVar, str3, j2);
                            w = str4;
                            h = true;
                            if ((j3 & 8) == 0) {
                                if ((j3 & 16) != 0) {
                                    d0(aVar);
                                }
                                if ((j3 & 2) != 0) {
                                    aVar.f();
                                    y(aVar);
                                }
                                if (j2 != 0) {
                                    S(aVar);
                                }
                            } else {
                                if ((j3 & 16) != 0) {
                                    d0(aVar);
                                }
                                if ((j3 & 2) != 0) {
                                    aVar.f();
                                    y(aVar);
                                }
                                if (j2 != 0) {
                                    S(aVar);
                                }
                            }
                        } else if ((j3 & 8) == 0) {
                            if ((j3 & 16) != 0) {
                                d0(aVar);
                            }
                            if ((j3 & 2) != 0) {
                                aVar.f();
                                y(aVar);
                            }
                            if (j2 != 0) {
                                S(aVar);
                            }
                        } else {
                            if ((j3 & 16) != 0) {
                                d0(aVar);
                            }
                            if ((j3 & 2) != 0) {
                                aVar.f();
                                y(aVar);
                            }
                            if (j2 != 0) {
                                S(aVar);
                            }
                        }
                    }
                }
                xs1.f.f(aVar);
                xs1.f.f(fileOutputStream);
                try {
                    arrayList4 = s;
                    synchronized (arrayList4) {
                        try {
                            t++;
                            str5 = u;
                            if (str5 != null) {
                                arrayList4.add(str5);
                                if (arrayList4.size() > 3) {
                                    arrayList4.remove(0);
                                }
                                if (ws1.b.s) {
                                    JNIBridge.set(127, u);
                                }
                                u = str4;
                            }
                            if (ws1.b.s) {
                                JNIBridge.set(25, t);
                            }
                            return true;
                        } catch (Throwable th9) {
                            throw th9;
                        }
                    }
                } catch (Throwable th10) {
                    xs1.f.h(false, th10);
                }
            }
        } else {
            fileOutputStream = null;
        }
        try {
            aVar = new a(j2, fileOutputStream);
            try {
                try {
                    synchronized (s) {
                        try {
                            u = str;
                            if (ws1.b.s) {
                                str4 = null;
                                JNIBridge.set(126, u);
                            } else {
                                str4 = null;
                            }
                            if (aVar == null) {
                                xs1.f.f(aVar);
                                xs1.f.f(fileOutputStream);
                                return false;
                            }
                            if ((j3 & 1) != 0) {
                                P(aVar, str, str2);
                                aVar.write(stringBuffer.toString().getBytes());
                                aVar.write("\n".getBytes("UTF-8"));
                                aVar.flush();
                                q(aVar);
                                if ((j3 & 4) != 0) {
                                    O(aVar);
                                    aVar.flush();
                                    if (arrayList != null && arrayList.size() > 0) {
                                        ws1.a.k(aVar, arrayList);
                                    }
                                    if (arrayList2 != null && arrayList2.size() > 0) {
                                        ws1.a.o(aVar, arrayList2);
                                    }
                                    if (arrayList3 != null && arrayList3.size() > 0) {
                                        ws1.a.s(aVar, arrayList3);
                                    }
                                    if (str3 != null) {
                                        aVar.flush();
                                        aVar.write("threads dump:\n".getBytes("UTF-8"));
                                        h = false;
                                        w = str3;
                                        A(aVar, str3, j2);
                                        w = str4;
                                        h = true;
                                        if ((j3 & 8) == 0 && j2 == 0) {
                                            try {
                                                aVar.flush();
                                            } catch (Throwable th11) {
                                                v(th11, aVar);
                                            }
                                            try {
                                                aVar.write("all threads dump:\n".getBytes("UTF-8"));
                                            } catch (Throwable th12) {
                                                v(th12, aVar);
                                            }
                                            v = true;
                                            try {
                                                A(aVar, MessageSettingAction.ALL_SWITCH_TYPE, 0L);
                                            } catch (Throwable th13) {
                                                v(th13, aVar);
                                            }
                                            v = false;
                                            if ((j3 & 16) != 0) {
                                                d0(aVar);
                                            }
                                            if ((j3 & 2) != 0) {
                                                aVar.f();
                                                y(aVar);
                                            }
                                            if (j2 != 0) {
                                                S(aVar);
                                            }
                                        } else {
                                            if ((j3 & 16) != 0) {
                                                d0(aVar);
                                            }
                                            if ((j3 & 2) != 0) {
                                                aVar.f();
                                                y(aVar);
                                            }
                                            if (j2 != 0) {
                                                S(aVar);
                                            }
                                        }
                                    } else if ((j3 & 8) == 0) {
                                        if ((j3 & 16) != 0) {
                                            d0(aVar);
                                        }
                                        if ((j3 & 2) != 0) {
                                            aVar.f();
                                            y(aVar);
                                        }
                                        if (j2 != 0) {
                                            S(aVar);
                                        }
                                    } else {
                                        if ((j3 & 16) != 0) {
                                            d0(aVar);
                                        }
                                        if ((j3 & 2) != 0) {
                                            aVar.f();
                                            y(aVar);
                                        }
                                        if (j2 != 0) {
                                            S(aVar);
                                        }
                                    }
                                } else {
                                    if (arrayList != null) {
                                        ws1.a.k(aVar, arrayList);
                                    }
                                    if (arrayList2 != null) {
                                        ws1.a.o(aVar, arrayList2);
                                    }
                                    if (arrayList3 != null) {
                                        ws1.a.s(aVar, arrayList3);
                                    }
                                    if (str3 != null) {
                                        aVar.flush();
                                        aVar.write("threads dump:\n".getBytes("UTF-8"));
                                        h = false;
                                        w = str3;
                                        A(aVar, str3, j2);
                                        w = str4;
                                        h = true;
                                        if ((j3 & 8) == 0) {
                                            if ((j3 & 16) != 0) {
                                                d0(aVar);
                                            }
                                            if ((j3 & 2) != 0) {
                                                aVar.f();
                                                y(aVar);
                                            }
                                            if (j2 != 0) {
                                                S(aVar);
                                            }
                                        } else {
                                            if ((j3 & 16) != 0) {
                                                d0(aVar);
                                            }
                                            if ((j3 & 2) != 0) {
                                                aVar.f();
                                                y(aVar);
                                            }
                                            if (j2 != 0) {
                                                S(aVar);
                                            }
                                        }
                                    } else if ((j3 & 8) == 0) {
                                        if ((j3 & 16) != 0) {
                                            d0(aVar);
                                        }
                                        if ((j3 & 2) != 0) {
                                            aVar.f();
                                            y(aVar);
                                        }
                                        if (j2 != 0) {
                                            S(aVar);
                                        }
                                    } else {
                                        if ((j3 & 16) != 0) {
                                            d0(aVar);
                                        }
                                        if ((j3 & 2) != 0) {
                                            aVar.f();
                                            y(aVar);
                                        }
                                        if (j2 != 0) {
                                            S(aVar);
                                        }
                                    }
                                }
                            } else {
                                aVar.write(stringBuffer.toString().getBytes());
                                aVar.write("\n".getBytes("UTF-8"));
                                aVar.flush();
                                q(aVar);
                                if ((j3 & 4) != 0) {
                                    O(aVar);
                                    aVar.flush();
                                    if (arrayList != null) {
                                        ws1.a.k(aVar, arrayList);
                                    }
                                    if (arrayList2 != null) {
                                        ws1.a.o(aVar, arrayList2);
                                    }
                                    if (arrayList3 != null) {
                                        ws1.a.s(aVar, arrayList3);
                                    }
                                    if (str3 != null) {
                                        aVar.flush();
                                        aVar.write("threads dump:\n".getBytes("UTF-8"));
                                        h = false;
                                        w = str3;
                                        A(aVar, str3, j2);
                                        w = str4;
                                        h = true;
                                        if ((j3 & 8) == 0) {
                                            if ((j3 & 16) != 0) {
                                                d0(aVar);
                                            }
                                            if ((j3 & 2) != 0) {
                                                aVar.f();
                                                y(aVar);
                                            }
                                            if (j2 != 0) {
                                                S(aVar);
                                            }
                                        } else {
                                            if ((j3 & 16) != 0) {
                                                d0(aVar);
                                            }
                                            if ((j3 & 2) != 0) {
                                                aVar.f();
                                                y(aVar);
                                            }
                                            if (j2 != 0) {
                                                S(aVar);
                                            }
                                        }
                                    } else if ((j3 & 8) == 0) {
                                        if ((j3 & 16) != 0) {
                                            d0(aVar);
                                        }
                                        if ((j3 & 2) != 0) {
                                            aVar.f();
                                            y(aVar);
                                        }
                                        if (j2 != 0) {
                                            S(aVar);
                                        }
                                    } else {
                                        if ((j3 & 16) != 0) {
                                            d0(aVar);
                                        }
                                        if ((j3 & 2) != 0) {
                                            aVar.f();
                                            y(aVar);
                                        }
                                        if (j2 != 0) {
                                            S(aVar);
                                        }
                                    }
                                } else {
                                    if (arrayList != null) {
                                        ws1.a.k(aVar, arrayList);
                                    }
                                    if (arrayList2 != null) {
                                        ws1.a.o(aVar, arrayList2);
                                    }
                                    if (arrayList3 != null) {
                                        ws1.a.s(aVar, arrayList3);
                                    }
                                    if (str3 != null) {
                                        aVar.flush();
                                        aVar.write("threads dump:\n".getBytes("UTF-8"));
                                        h = false;
                                        w = str3;
                                        A(aVar, str3, j2);
                                        w = str4;
                                        h = true;
                                        if ((j3 & 8) == 0) {
                                            if ((j3 & 16) != 0) {
                                                d0(aVar);
                                            }
                                            if ((j3 & 2) != 0) {
                                                aVar.f();
                                                y(aVar);
                                            }
                                            if (j2 != 0) {
                                                S(aVar);
                                            }
                                        } else {
                                            if ((j3 & 16) != 0) {
                                                d0(aVar);
                                            }
                                            if ((j3 & 2) != 0) {
                                                aVar.f();
                                                y(aVar);
                                            }
                                            if (j2 != 0) {
                                                S(aVar);
                                            }
                                        }
                                    } else if ((j3 & 8) == 0) {
                                        if ((j3 & 16) != 0) {
                                            d0(aVar);
                                        }
                                        if ((j3 & 2) != 0) {
                                            aVar.f();
                                            y(aVar);
                                        }
                                        if (j2 != 0) {
                                            S(aVar);
                                        }
                                    } else {
                                        if ((j3 & 16) != 0) {
                                            d0(aVar);
                                        }
                                        if ((j3 & 2) != 0) {
                                            aVar.f();
                                            y(aVar);
                                        }
                                        if (j2 != 0) {
                                            S(aVar);
                                        }
                                    }
                                }
                            }
                            xs1.f.f(aVar);
                            xs1.f.f(fileOutputStream);
                            arrayList4 = s;
                            synchronized (arrayList4) {
                                t++;
                                str5 = u;
                                if (str5 != null) {
                                    arrayList4.add(str5);
                                    if (arrayList4.size() > 3) {
                                        arrayList4.remove(0);
                                    }
                                    if (ws1.b.s) {
                                        JNIBridge.set(127, u);
                                    }
                                    u = str4;
                                }
                                if (ws1.b.s) {
                                    JNIBridge.set(25, t);
                                }
                            }
                            return true;
                        } catch (Throwable th14) {
                            th = th14;
                            str4 = null;
                            try {
                                throw th;
                            } catch (Throwable th15) {
                                th = th15;
                                xs1.f.h(false, th);
                                if (aVar == null) {
                                    xs1.f.f(aVar);
                                    xs1.f.f(fileOutputStream);
                                    return false;
                                }
                                if ((j3 & 1) != 0) {
                                    P(aVar, str, str2);
                                    aVar.write(stringBuffer.toString().getBytes());
                                    aVar.write("\n".getBytes("UTF-8"));
                                    aVar.flush();
                                    q(aVar);
                                    if ((j3 & 4) != 0) {
                                        O(aVar);
                                        aVar.flush();
                                        if (arrayList != null) {
                                            ws1.a.k(aVar, arrayList);
                                        }
                                        if (arrayList2 != null) {
                                            ws1.a.o(aVar, arrayList2);
                                        }
                                        if (arrayList3 != null) {
                                            ws1.a.s(aVar, arrayList3);
                                        }
                                        if (str3 != null) {
                                            aVar.flush();
                                            aVar.write("threads dump:\n".getBytes("UTF-8"));
                                            h = false;
                                            w = str3;
                                            A(aVar, str3, j2);
                                            w = str4;
                                            h = true;
                                            if ((j3 & 8) == 0) {
                                                if ((j3 & 16) != 0) {
                                                    d0(aVar);
                                                }
                                                if ((j3 & 2) != 0) {
                                                    aVar.f();
                                                    y(aVar);
                                                }
                                                if (j2 != 0) {
                                                    S(aVar);
                                                }
                                            } else {
                                                if ((j3 & 16) != 0) {
                                                    d0(aVar);
                                                }
                                                if ((j3 & 2) != 0) {
                                                    aVar.f();
                                                    y(aVar);
                                                }
                                                if (j2 != 0) {
                                                    S(aVar);
                                                }
                                            }
                                        } else if ((j3 & 8) == 0) {
                                            if ((j3 & 16) != 0) {
                                                d0(aVar);
                                            }
                                            if ((j3 & 2) != 0) {
                                                aVar.f();
                                                y(aVar);
                                            }
                                            if (j2 != 0) {
                                                S(aVar);
                                            }
                                        } else {
                                            if ((j3 & 16) != 0) {
                                                d0(aVar);
                                            }
                                            if ((j3 & 2) != 0) {
                                                aVar.f();
                                                y(aVar);
                                            }
                                            if (j2 != 0) {
                                                S(aVar);
                                            }
                                        }
                                    } else {
                                        if (arrayList != null) {
                                            ws1.a.k(aVar, arrayList);
                                        }
                                        if (arrayList2 != null) {
                                            ws1.a.o(aVar, arrayList2);
                                        }
                                        if (arrayList3 != null) {
                                            ws1.a.s(aVar, arrayList3);
                                        }
                                        if (str3 != null) {
                                            aVar.flush();
                                            aVar.write("threads dump:\n".getBytes("UTF-8"));
                                            h = false;
                                            w = str3;
                                            A(aVar, str3, j2);
                                            w = str4;
                                            h = true;
                                            if ((j3 & 8) == 0) {
                                                if ((j3 & 16) != 0) {
                                                    d0(aVar);
                                                }
                                                if ((j3 & 2) != 0) {
                                                    aVar.f();
                                                    y(aVar);
                                                }
                                                if (j2 != 0) {
                                                    S(aVar);
                                                }
                                            } else {
                                                if ((j3 & 16) != 0) {
                                                    d0(aVar);
                                                }
                                                if ((j3 & 2) != 0) {
                                                    aVar.f();
                                                    y(aVar);
                                                }
                                                if (j2 != 0) {
                                                    S(aVar);
                                                }
                                            }
                                        } else if ((j3 & 8) == 0) {
                                            if ((j3 & 16) != 0) {
                                                d0(aVar);
                                            }
                                            if ((j3 & 2) != 0) {
                                                aVar.f();
                                                y(aVar);
                                            }
                                            if (j2 != 0) {
                                                S(aVar);
                                            }
                                        } else {
                                            if ((j3 & 16) != 0) {
                                                d0(aVar);
                                            }
                                            if ((j3 & 2) != 0) {
                                                aVar.f();
                                                y(aVar);
                                            }
                                            if (j2 != 0) {
                                                S(aVar);
                                            }
                                        }
                                    }
                                } else {
                                    aVar.write(stringBuffer.toString().getBytes());
                                    aVar.write("\n".getBytes("UTF-8"));
                                    aVar.flush();
                                    q(aVar);
                                    if ((j3 & 4) != 0) {
                                        O(aVar);
                                        aVar.flush();
                                        if (arrayList != null) {
                                            ws1.a.k(aVar, arrayList);
                                        }
                                        if (arrayList2 != null) {
                                            ws1.a.o(aVar, arrayList2);
                                        }
                                        if (arrayList3 != null) {
                                            ws1.a.s(aVar, arrayList3);
                                        }
                                        if (str3 != null) {
                                            aVar.flush();
                                            aVar.write("threads dump:\n".getBytes("UTF-8"));
                                            h = false;
                                            w = str3;
                                            A(aVar, str3, j2);
                                            w = str4;
                                            h = true;
                                            if ((j3 & 8) == 0) {
                                                if ((j3 & 16) != 0) {
                                                    d0(aVar);
                                                }
                                                if ((j3 & 2) != 0) {
                                                    aVar.f();
                                                    y(aVar);
                                                }
                                                if (j2 != 0) {
                                                    S(aVar);
                                                }
                                            } else {
                                                if ((j3 & 16) != 0) {
                                                    d0(aVar);
                                                }
                                                if ((j3 & 2) != 0) {
                                                    aVar.f();
                                                    y(aVar);
                                                }
                                                if (j2 != 0) {
                                                    S(aVar);
                                                }
                                            }
                                        } else if ((j3 & 8) == 0) {
                                            if ((j3 & 16) != 0) {
                                                d0(aVar);
                                            }
                                            if ((j3 & 2) != 0) {
                                                aVar.f();
                                                y(aVar);
                                            }
                                            if (j2 != 0) {
                                                S(aVar);
                                            }
                                        } else {
                                            if ((j3 & 16) != 0) {
                                                d0(aVar);
                                            }
                                            if ((j3 & 2) != 0) {
                                                aVar.f();
                                                y(aVar);
                                            }
                                            if (j2 != 0) {
                                                S(aVar);
                                            }
                                        }
                                    } else {
                                        if (arrayList != null) {
                                            ws1.a.k(aVar, arrayList);
                                        }
                                        if (arrayList2 != null) {
                                            ws1.a.o(aVar, arrayList2);
                                        }
                                        if (arrayList3 != null) {
                                            ws1.a.s(aVar, arrayList3);
                                        }
                                        if (str3 != null) {
                                            aVar.flush();
                                            aVar.write("threads dump:\n".getBytes("UTF-8"));
                                            h = false;
                                            w = str3;
                                            A(aVar, str3, j2);
                                            w = str4;
                                            h = true;
                                            if ((j3 & 8) == 0) {
                                                if ((j3 & 16) != 0) {
                                                    d0(aVar);
                                                }
                                                if ((j3 & 2) != 0) {
                                                    aVar.f();
                                                    y(aVar);
                                                }
                                                if (j2 != 0) {
                                                    S(aVar);
                                                }
                                            } else {
                                                if ((j3 & 16) != 0) {
                                                    d0(aVar);
                                                }
                                                if ((j3 & 2) != 0) {
                                                    aVar.f();
                                                    y(aVar);
                                                }
                                                if (j2 != 0) {
                                                    S(aVar);
                                                }
                                            }
                                        } else if ((j3 & 8) == 0) {
                                            if ((j3 & 16) != 0) {
                                                d0(aVar);
                                            }
                                            if ((j3 & 2) != 0) {
                                                aVar.f();
                                                y(aVar);
                                            }
                                            if (j2 != 0) {
                                                S(aVar);
                                            }
                                        } else {
                                            if ((j3 & 16) != 0) {
                                                d0(aVar);
                                            }
                                            if ((j3 & 2) != 0) {
                                                aVar.f();
                                                y(aVar);
                                            }
                                            if (j2 != 0) {
                                                S(aVar);
                                            }
                                        }
                                    }
                                }
                                xs1.f.f(aVar);
                                xs1.f.f(fileOutputStream);
                                arrayList4 = s;
                                synchronized (arrayList4) {
                                    t++;
                                    str5 = u;
                                    if (str5 != null) {
                                        arrayList4.add(str5);
                                        if (arrayList4.size() > 3) {
                                            arrayList4.remove(0);
                                        }
                                        if (ws1.b.s) {
                                            JNIBridge.set(127, u);
                                        }
                                        u = str4;
                                    }
                                    if (ws1.b.s) {
                                        JNIBridge.set(25, t);
                                    }
                                    return true;
                                }
                            }
                        }
                    }
                } catch (Throwable th16) {
                    th = th16;
                }
            } catch (Throwable th17) {
                th = th17;
                str4 = null;
                xs1.f.h(false, th);
                if (aVar == null) {
                    xs1.f.f(aVar);
                    xs1.f.f(fileOutputStream);
                    return false;
                }
                if ((j3 & 1) != 0) {
                    P(aVar, str, str2);
                    aVar.write(stringBuffer.toString().getBytes());
                    aVar.write("\n".getBytes("UTF-8"));
                    aVar.flush();
                    q(aVar);
                    if ((j3 & 4) != 0) {
                        O(aVar);
                        aVar.flush();
                        if (arrayList != null) {
                            ws1.a.k(aVar, arrayList);
                        }
                        if (arrayList2 != null) {
                            ws1.a.o(aVar, arrayList2);
                        }
                        if (arrayList3 != null) {
                            ws1.a.s(aVar, arrayList3);
                        }
                        if (str3 != null) {
                            aVar.flush();
                            aVar.write("threads dump:\n".getBytes("UTF-8"));
                            h = false;
                            w = str3;
                            A(aVar, str3, j2);
                            w = str4;
                            h = true;
                            if ((j3 & 8) == 0) {
                                if ((j3 & 16) != 0) {
                                    d0(aVar);
                                }
                                if ((j3 & 2) != 0) {
                                    aVar.f();
                                    y(aVar);
                                }
                                if (j2 != 0) {
                                    S(aVar);
                                }
                            } else {
                                if ((j3 & 16) != 0) {
                                    d0(aVar);
                                }
                                if ((j3 & 2) != 0) {
                                    aVar.f();
                                    y(aVar);
                                }
                                if (j2 != 0) {
                                    S(aVar);
                                }
                            }
                        } else if ((j3 & 8) == 0) {
                            if ((j3 & 16) != 0) {
                                d0(aVar);
                            }
                            if ((j3 & 2) != 0) {
                                aVar.f();
                                y(aVar);
                            }
                            if (j2 != 0) {
                                S(aVar);
                            }
                        } else {
                            if ((j3 & 16) != 0) {
                                d0(aVar);
                            }
                            if ((j3 & 2) != 0) {
                                aVar.f();
                                y(aVar);
                            }
                            if (j2 != 0) {
                                S(aVar);
                            }
                        }
                    } else {
                        if (arrayList != null) {
                            ws1.a.k(aVar, arrayList);
                        }
                        if (arrayList2 != null) {
                            ws1.a.o(aVar, arrayList2);
                        }
                        if (arrayList3 != null) {
                            ws1.a.s(aVar, arrayList3);
                        }
                        if (str3 != null) {
                            aVar.flush();
                            aVar.write("threads dump:\n".getBytes("UTF-8"));
                            h = false;
                            w = str3;
                            A(aVar, str3, j2);
                            w = str4;
                            h = true;
                            if ((j3 & 8) == 0) {
                                if ((j3 & 16) != 0) {
                                    d0(aVar);
                                }
                                if ((j3 & 2) != 0) {
                                    aVar.f();
                                    y(aVar);
                                }
                                if (j2 != 0) {
                                    S(aVar);
                                }
                            } else {
                                if ((j3 & 16) != 0) {
                                    d0(aVar);
                                }
                                if ((j3 & 2) != 0) {
                                    aVar.f();
                                    y(aVar);
                                }
                                if (j2 != 0) {
                                    S(aVar);
                                }
                            }
                        } else if ((j3 & 8) == 0) {
                            if ((j3 & 16) != 0) {
                                d0(aVar);
                            }
                            if ((j3 & 2) != 0) {
                                aVar.f();
                                y(aVar);
                            }
                            if (j2 != 0) {
                                S(aVar);
                            }
                        } else {
                            if ((j3 & 16) != 0) {
                                d0(aVar);
                            }
                            if ((j3 & 2) != 0) {
                                aVar.f();
                                y(aVar);
                            }
                            if (j2 != 0) {
                                S(aVar);
                            }
                        }
                    }
                } else {
                    aVar.write(stringBuffer.toString().getBytes());
                    aVar.write("\n".getBytes("UTF-8"));
                    aVar.flush();
                    q(aVar);
                    if ((j3 & 4) != 0) {
                        O(aVar);
                        aVar.flush();
                        if (arrayList != null) {
                            ws1.a.k(aVar, arrayList);
                        }
                        if (arrayList2 != null) {
                            ws1.a.o(aVar, arrayList2);
                        }
                        if (arrayList3 != null) {
                            ws1.a.s(aVar, arrayList3);
                        }
                        if (str3 != null) {
                            aVar.flush();
                            aVar.write("threads dump:\n".getBytes("UTF-8"));
                            h = false;
                            w = str3;
                            A(aVar, str3, j2);
                            w = str4;
                            h = true;
                            if ((j3 & 8) == 0) {
                                if ((j3 & 16) != 0) {
                                    d0(aVar);
                                }
                                if ((j3 & 2) != 0) {
                                    aVar.f();
                                    y(aVar);
                                }
                                if (j2 != 0) {
                                    S(aVar);
                                }
                            } else {
                                if ((j3 & 16) != 0) {
                                    d0(aVar);
                                }
                                if ((j3 & 2) != 0) {
                                    aVar.f();
                                    y(aVar);
                                }
                                if (j2 != 0) {
                                    S(aVar);
                                }
                            }
                        } else if ((j3 & 8) == 0) {
                            if ((j3 & 16) != 0) {
                                d0(aVar);
                            }
                            if ((j3 & 2) != 0) {
                                aVar.f();
                                y(aVar);
                            }
                            if (j2 != 0) {
                                S(aVar);
                            }
                        } else {
                            if ((j3 & 16) != 0) {
                                d0(aVar);
                            }
                            if ((j3 & 2) != 0) {
                                aVar.f();
                                y(aVar);
                            }
                            if (j2 != 0) {
                                S(aVar);
                            }
                        }
                    } else {
                        if (arrayList != null) {
                            ws1.a.k(aVar, arrayList);
                        }
                        if (arrayList2 != null) {
                            ws1.a.o(aVar, arrayList2);
                        }
                        if (arrayList3 != null) {
                            ws1.a.s(aVar, arrayList3);
                        }
                        if (str3 != null) {
                            aVar.flush();
                            aVar.write("threads dump:\n".getBytes("UTF-8"));
                            h = false;
                            w = str3;
                            A(aVar, str3, j2);
                            w = str4;
                            h = true;
                            if ((j3 & 8) == 0) {
                                if ((j3 & 16) != 0) {
                                    d0(aVar);
                                }
                                if ((j3 & 2) != 0) {
                                    aVar.f();
                                    y(aVar);
                                }
                                if (j2 != 0) {
                                    S(aVar);
                                }
                            } else {
                                if ((j3 & 16) != 0) {
                                    d0(aVar);
                                }
                                if ((j3 & 2) != 0) {
                                    aVar.f();
                                    y(aVar);
                                }
                                if (j2 != 0) {
                                    S(aVar);
                                }
                            }
                        } else if ((j3 & 8) == 0) {
                            if ((j3 & 16) != 0) {
                                d0(aVar);
                            }
                            if ((j3 & 2) != 0) {
                                aVar.f();
                                y(aVar);
                            }
                            if (j2 != 0) {
                                S(aVar);
                            }
                        } else {
                            if ((j3 & 16) != 0) {
                                d0(aVar);
                            }
                            if ((j3 & 2) != 0) {
                                aVar.f();
                                y(aVar);
                            }
                            if (j2 != 0) {
                                S(aVar);
                            }
                        }
                    }
                }
                xs1.f.f(aVar);
                xs1.f.f(fileOutputStream);
                arrayList4 = s;
                synchronized (arrayList4) {
                    t++;
                    str5 = u;
                    if (str5 != null) {
                        arrayList4.add(str5);
                        if (arrayList4.size() > 3) {
                            arrayList4.remove(0);
                        }
                        if (ws1.b.s) {
                            JNIBridge.set(127, u);
                        }
                        u = str4;
                    }
                    if (ws1.b.s) {
                        JNIBridge.set(25, t);
                    }
                    return true;
                }
            }
        } catch (Throwable th18) {
            th = th18;
            str4 = null;
            aVar = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0086  */
    public static boolean I(String str, String str2, boolean z2) {
        boolean z3;
        boolean z4;
        int i2;
        int i3;
        synchronized (r) {
            try {
                File file = new File(g.e() + "customlog");
                String strA = xs1.f.a(file, 1024, false);
                long jCurrentTimeMillis = System.currentTimeMillis();
                StringBuffer stringBuffer = new StringBuffer();
                if (strA == null) {
                    z3 = false;
                    z4 = false;
                    break;
                }
                stringBuffer.append(strA);
                Matcher matcher = Pattern.compile("([^\\n\\r\\t\\s]+) (\\d+) (\\d+)").matcher(stringBuffer);
                int iEnd = 0;
                while (true) {
                    if (!matcher.find(iEnd)) {
                        z3 = false;
                        z4 = false;
                        break;
                    }
                    if (str2.equals(matcher.group(1))) {
                        long j2 = Long.parseLong(matcher.group(2));
                        if (jCurrentTimeMillis - j2 < 86400000) {
                            try {
                                i2 = Integer.parseInt(matcher.group(3));
                            } catch (Exception e2) {
                                xs1.f.h(false, e2);
                                i2 = 0;
                            }
                            i3 = g.a.mMaxCustomLogCountPerTypePerDay;
                            if (i3 >= 0 || i2 < i3) {
                                z4 = false;
                            } else {
                                z4 = true;
                            }
                            Locale locale = Locale.US;
                            stringBuffer.replace(matcher.start(), matcher.end(), str2 + " " + j2 + " " + (i2 + 1));
                            z3 = true;
                            break;
                        }
                        j2 = jCurrentTimeMillis;
                        i2 = 0;
                        i3 = g.a.mMaxCustomLogCountPerTypePerDay;
                        if (i3 >= 0) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        Locale locale2 = Locale.US;
                        stringBuffer.replace(matcher.start(), matcher.end(), str2 + " " + j2 + " " + (i2 + 1));
                        z3 = true;
                        break;
                    }
                    iEnd = matcher.end();
                }
                if (!z3) {
                    Locale locale3 = Locale.US;
                    stringBuffer.append(str2 + " " + jCurrentTimeMillis + " 1\n");
                }
                FileWriter fileWriter = null;
                try {
                    try {
                        FileWriter fileWriter2 = new FileWriter(file);
                        try {
                            String string = stringBuffer.toString();
                            fileWriter2.write(string, 0, string.length());
                            xs1.f.f(fileWriter2);
                        } catch (Exception e3) {
                            e = e3;
                            fileWriter = fileWriter2;
                            xs1.f.h(false, e);
                            xs1.f.f(fileWriter);
                        } catch (Throwable th) {
                            th = th;
                            fileWriter = fileWriter2;
                            xs1.f.f(fileWriter);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception e4) {
                    e = e4;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (!z4) {
            return false;
        }
        xs1.g.i(str, str2, true, z2);
        Locale locale4 = Locale.US;
        l7.a.e("Custom log '" + str2 + "' has reach max count!");
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    public static boolean J(StringBuffer stringBuffer, String str, long j2, ArrayList<String> arrayList, ArrayList<String> arrayList2, ArrayList<String> arrayList3, String str2) {
        long jNativeClientCreateConnection;
        boolean z2;
        long j3;
        boolean zH;
        if (c.get()) {
            l7.a.e("Processing java crash, skip generate custom log: " + str);
            return false;
        }
        boolean z3 = g0 || ws1.b.e();
        if (!z3 && !xs1.c.d()) {
            l7.a.g("DEBUG", "invalid crashsdk");
            return false;
        }
        if (!Z(str)) {
            l7.a.h("DEBUG", "custom log sample miss: " + str);
            return false;
        }
        if (ws1.b.s && JNIBridge.nativeIsCrashing()) {
            l7.a.e("Processing native crash, skip generate custom log: " + str);
            return false;
        }
        if (stringBuffer != null && str != null) {
            String strM = g.f() + l0(str);
            ?? r1 = (j2 & 32) != 0 ? 1 : 0;
            if (z3) {
                jNativeClientCreateConnection = ws1.b.s ? JNIBridge.nativeClientCreateConnection(strM, SchedulerSupport.CUSTOM, str, r1) : 0L;
                if (jNativeClientCreateConnection == 0) {
                    l7.a.h("DEBUG", "skip custom log: ".concat(str));
                    return false;
                }
            } else if (!I(h0(), str, r1)) {
                g.j();
                D(false);
                jNativeClientCreateConnection = 0;
            }
            synchronized (q) {
                z2 = r1;
                j3 = jNativeClientCreateConnection;
                zH = H(strM, j3, stringBuffer, str, j2, arrayList, arrayList2, arrayList3, str2);
            }
            if (zH && !z3) {
                xs1.g.i(h0(), str, false, z2);
            }
            if (j3 != 0) {
                JNIBridge.nativeClientCloseConnection(j3);
            }
            if (zH) {
                if (!z3) {
                    s0(strM);
                }
                if (!z3) {
                    strM = m(n0(strM));
                }
                try {
                    ws1.d.b(strM, h0(), str);
                } catch (Throwable th) {
                    xs1.f.h(false, th);
                }
                if (z2 != 0 && !z3) {
                    try {
                        E(true, false);
                    } catch (Throwable th2) {
                        xs1.f.h(false, th2);
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static void K() {
        String strG = g.g();
        File file = new File(strG);
        if (file.isDirectory()) {
            try {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null && fileArrListFiles.length > 150) {
                    Arrays.sort(fileArrListFiles, new b());
                    int length = fileArrListFiles.length - 150;
                    int i2 = length < 0 ? 0 : length;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int i3 = 0;
                    int i4 = 0;
                    int i5 = 0;
                    while (i3 < fileArrListFiles.length) {
                        File file2 = fileArrListFiles[i3];
                        boolean z2 = i3 < i2;
                        if (!z2 && jCurrentTimeMillis - file2.lastModified() >= 432000000) {
                            z2 = true;
                        }
                        if (!z2) {
                            break;
                        }
                        try {
                            file2.delete();
                            i4++;
                            i5 = 0;
                        } catch (Throwable th) {
                            i5++;
                            xs1.f.h(false, th);
                        }
                        if (i5 >= 3) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                    l7.a.b("Removed " + i4 + " logs in " + strG);
                }
            } catch (Throwable th2) {
                xs1.f.h(false, th2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0021 A[Catch: all -> 0x002b, TryCatch #3 {all -> 0x002b, blocks: (B:3:0x0002, B:11:0x0019, B:14:0x0021, B:18:0x002e, B:40:0x0083, B:42:0x008e, B:38:0x0066, B:9:0x0016), top: B:57:0x0002, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x002e A[Catch: all -> 0x002b, TRY_LEAVE, TryCatch #3 {all -> 0x002b, blocks: (B:3:0x0002, B:11:0x0019, B:14:0x0021, B:18:0x002e, B:40:0x0083, B:42:0x008e, B:38:0x0066, B:9:0x0016), top: B:57:0x0002, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0042 A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:21:0x003b, B:23:0x0042, B:29:0x004f), top: B:51:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0049  */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0083 A[Catch: all -> 0x002b, TryCatch #3 {all -> 0x002b, blocks: (B:3:0x0002, B:11:0x0019, B:14:0x0021, B:18:0x002e, B:40:0x0083, B:42:0x008e, B:38:0x0066, B:9:0x0016), top: B:57:0x0002, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x008e A[Catch: all -> 0x002b, TRY_LEAVE, TryCatch #3 {all -> 0x002b, blocks: (B:3:0x0002, B:11:0x0019, B:14:0x0021, B:18:0x002e, B:40:0x0083, B:42:0x008e, B:38:0x0066, B:9:0x0016), top: B:57:0x0002, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0061 A[EDGE_INSN: B:64:0x0061->B:37:0x0061 BREAK  A[LOOP:1: B:20:0x003a->B:65:?, LOOP_LABEL: LOOP:1: B:20:0x003a->B:65:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x005b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x003b A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:42:0x008e, please report this as an issue */
    public static int L(a aVar, String str, int i2) {
        int i3;
        DataInputStream dataInputStream;
        int i4;
        int i5;
        boolean z2;
        int i6;
        int i7;
        DataInputStream dataInputStream2 = null;
        int i8 = 0;
        try {
            File file = new File(str);
            if (file.exists()) {
                int i9 = 1024;
                byte[] bArr = null;
                while (bArr == null && i9 > 0) {
                    try {
                        bArr = new byte[i9];
                    } catch (Throwable unused) {
                        i9 /= 2;
                        if (i9 < 16) {
                            if (bArr == null) {
                                aVar.write("(alloc buffer failed!)\n".getBytes("UTF-8"));
                                return 0;
                            }
                            dataInputStream = new DataInputStream(new FileInputStream(file));
                            i4 = 0;
                            i5 = 0;
                            loop1: while (true) {
                                z2 = false;
                                while (true) {
                                    try {
                                        i6 = dataInputStream.read(bArr);
                                        if (i6 != -1) {
                                            break loop1;
                                        }
                                        i4 += i6;
                                        i7 = i2 - i5;
                                        if (i6 > i7 + 32) {
                                            i7 = i6;
                                        }
                                        if (i7 > 0) {
                                            aVar.write(bArr, 0, i7);
                                            i5 += i7;
                                        }
                                        if (z2) {
                                            if (i7 >= i6) {
                                            }
                                            z2 = true;
                                        }
                                    } catch (Throwable th) {
                                        dataInputStream2 = dataInputStream;
                                        th = th;
                                        i8 = i5;
                                        try {
                                            v(th, aVar);
                                        } catch (Throwable th2) {
                                            xs1.f.f(dataInputStream2);
                                            throw th2;
                                        }
                                    }
                                }
                            }
                            int i10 = i4;
                            dataInputStream2 = dataInputStream;
                            i3 = i10;
                            i8 = i5;
                            if (i8 > 0) {
                                aVar.write("\n".getBytes("UTF-8"));
                            }
                            if (i8 < i3) {
                                Locale locale = Locale.US;
                                aVar.write(("(truncated " + (i3 - i8) + " bytes)\n").getBytes("UTF-8"));
                            }
                            xs1.f.f(dataInputStream2);
                            q(aVar);
                            return i8;
                        }
                    }
                }
                if (bArr == null) {
                    aVar.write("(alloc buffer failed!)\n".getBytes("UTF-8"));
                    return 0;
                }
                dataInputStream = new DataInputStream(new FileInputStream(file));
                i4 = 0;
                i5 = 0;
                loop1: while (true) {
                    z2 = false;
                    while (true) {
                        i6 = dataInputStream.read(bArr);
                        if (i6 != -1) {
                            break loop1;
                            break loop1;
                        }
                        i4 += i6;
                        i7 = i2 - i5;
                        if (i6 > i7 + 32) {
                            i7 = i6;
                        }
                        if (i7 > 0 && !z2) {
                            aVar.write(bArr, 0, i7);
                            i5 += i7;
                        }
                        if (z2) {
                            if (i7 >= i6 || i5 >= i2) {
                                z2 = true;
                            }
                        }
                    }
                }
                int i11 = i4;
                dataInputStream2 = dataInputStream;
                i3 = i11;
                i8 = i5;
            } else {
                aVar.write(("file: '" + str + "' not exists!\n").getBytes("UTF-8"));
                i3 = 0;
            }
            if (i8 > 0) {
                aVar.write("\n".getBytes("UTF-8"));
            }
            if (i8 < i3) {
                Locale locale2 = Locale.US;
                aVar.write(("(truncated " + (i3 - i8) + " bytes)\n").getBytes("UTF-8"));
            }
        } catch (Throwable th3) {
            th = th3;
            v(th, aVar);
            xs1.f.f(dataInputStream2);
            q(aVar);
            return i8;
        }
        xs1.f.f(dataInputStream2);
        q(aVar);
        return i8;
    }

    public static void M(Context context) {
        if (g.a.mMonitorBattery) {
            try {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
                intentFilter.addAction("android.intent.action.BATTERY_LOW");
                intentFilter.addAction("android.intent.action.BATTERY_OKAY");
                context.registerReceiver(Q, intentFilter, null, xs1.e.a(1));
                R = true;
            } catch (Throwable th) {
                xs1.f.h(false, th);
            }
        }
    }

    public static void N(String str) {
        synchronized (y) {
            x = str;
            String str2 = str + "\n";
            if (ws1.b.i == null) {
                ws1.b.i = g.e() + "up";
            }
            xs1.a.b(ws1.b.i, str2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0081  */
    /* JADX WARN: Code duplicated, block: B:36:0x008b A[Catch: all -> 0x007e, TryCatch #6 {all -> 0x007e, blocks: (B:27:0x0077, B:33:0x0082, B:34:0x0085, B:36:0x008b, B:38:0x008f, B:40:0x0097, B:42:0x009f, B:48:0x00de, B:47:0x00db, B:26:0x0074, B:23:0x0069, B:44:0x00b2), top: B:68:0x0067, inners: #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0069 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00b2 A[EDGE_INSN: B:64:0x00b2->B:44:0x00b2 BREAK  A[LOOP:1: B:34:0x0085->B:76:0x0085], EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void O(a aVar) {
        int i2;
        int i3;
        String line;
        BufferedReader bufferedReader = null;
        try {
            try {
                aVar.write("logcat:\n".getBytes("UTF-8"));
                int i4 = g.a.mMaxJavaLogcatLineCount;
                if (i4 <= 0) {
                    try {
                        aVar.write("[DEBUG] custom java logcat lines count is 0!\n".getBytes("UTF-8"));
                    } catch (Throwable th) {
                        v(th, aVar);
                    }
                    q(aVar);
                    return;
                }
                InputStreamReader inputStreamReader = new InputStreamReader(Runtime.getRuntime().exec(new String[]{"logcat", "-d", "-b", "events", "-b", "main", "-v", "threadtime", "-t", String.valueOf(i4)}).getInputStream());
                int i5 = 8192;
                BufferedReader bufferedReader2 = null;
                while (bufferedReader2 == null && i5 > 0) {
                    try {
                        bufferedReader2 = new BufferedReader(inputStreamReader, i5);
                    } catch (Throwable unused) {
                        i5 /= 2;
                        if (i5 < 512) {
                            break;
                        }
                        if (bufferedReader2 == null) {
                            try {
                                aVar.write("[DEBUG] alloc buffer failed!\n".getBytes("UTF-8"));
                            } catch (Throwable th2) {
                                v(th2, aVar);
                            }
                            q(aVar);
                            xs1.f.f(bufferedReader2);
                            return;
                        }
                        i2 = 0;
                        h = false;
                        i3 = 0;
                        while (true) {
                            line = bufferedReader2.readLine();
                            if (line == null) {
                                i2++;
                                if (i3 >= i4) {
                                }
                            } else {
                                try {
                                    break;
                                } catch (Throwable th3) {
                                    v(th3, aVar);
                                }
                            }
                        }
                        Locale locale = Locale.US;
                        aVar.write(("[DEBUG] Read " + i2 + " lines, wrote " + i3 + " lines.\n").getBytes("UTF-8"));
                        h = true;
                        xs1.f.f(bufferedReader2);
                        q(aVar);
                        return;
                        th = th;
                        bufferedReader = bufferedReader2;
                        h = true;
                        v(th, aVar);
                        xs1.f.f(bufferedReader);
                        q(aVar);
                        return;
                    }
                }
                try {
                    if (bufferedReader2 == null) {
                        aVar.write("[DEBUG] alloc buffer failed!\n".getBytes("UTF-8"));
                        q(aVar);
                        xs1.f.f(bufferedReader2);
                        return;
                    }
                    i2 = 0;
                    h = false;
                    i3 = 0;
                    while (true) {
                        line = bufferedReader2.readLine();
                        if (line == null) {
                            break;
                            break;
                        }
                        i2++;
                        if (i3 >= i4 && !line.contains(" I auditd ") && !line.contains(" I liblog ")) {
                            aVar.write(line.getBytes("UTF-8"));
                            aVar.write("\n".getBytes("UTF-8"));
                            i3++;
                        }
                    }
                    Locale locale2 = Locale.US;
                    aVar.write(("[DEBUG] Read " + i2 + " lines, wrote " + i3 + " lines.\n").getBytes("UTF-8"));
                    h = true;
                    xs1.f.f(bufferedReader2);
                    q(aVar);
                    return;
                } catch (Throwable th4) {
                    th = th4;
                    bufferedReader = bufferedReader2;
                }
                th = th4;
                bufferedReader = bufferedReader2;
                h = true;
                v(th, aVar);
                xs1.f.f(bufferedReader);
                q(aVar);
                return;
            } catch (Throwable th5) {
                th = th5;
            }
            h = true;
            v(th, aVar);
            xs1.f.f(bufferedReader);
            q(aVar);
            return;
        } catch (Throwable th6) {
            xs1.f.f(bufferedReader);
            throw th6;
        }
        th = th5;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0114  */
    /* JADX WARN: Code duplicated, block: B:29:0x0115  */
    /* JADX WARN: Code duplicated, block: B:32:0x011d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0122  */
    /* JADX WARN: Code duplicated, block: B:42:0x016a A[Catch: all -> 0x01b5, TryCatch #3 {all -> 0x01b5, blocks: (B:40:0x0157, B:42:0x016a, B:43:0x016d, B:45:0x01a3, B:49:0x01b9, B:53:0x01dc), top: B:93:0x0157 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x01a3 A[Catch: all -> 0x01b5, TryCatch #3 {all -> 0x01b5, blocks: (B:40:0x0157, B:42:0x016a, B:43:0x016d, B:45:0x01a3, B:49:0x01b9, B:53:0x01dc), top: B:93:0x0157 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:51:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:52:0x01da  */
    /* JADX WARN: Code duplicated, block: B:58:0x0207 A[Catch: all -> 0x020e, TryCatch #7 {all -> 0x020e, blocks: (B:56:0x0203, B:58:0x0207, B:62:0x0212, B:61:0x0210), top: B:101:0x0203 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0210 A[Catch: all -> 0x020e, TryCatch #7 {all -> 0x020e, blocks: (B:56:0x0203, B:58:0x0207, B:62:0x0212, B:61:0x0210), top: B:101:0x0203 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x024c  */
    /* JADX WARN: Code duplicated, block: B:68:0x024d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0255  */
    /* JADX WARN: Code duplicated, block: B:81:0x0282 A[Catch: all -> 0x0295, TRY_LEAVE, TryCatch #2 {all -> 0x0295, blocks: (B:79:0x027b, B:81:0x0282), top: B:91:0x027b }] */
    public static void P(a aVar, String str, String str2) {
        String str3;
        String str4;
        String str5;
        String strT0;
        String str6;
        String strNativeGet;
        String str7;
        String str8;
        String str9;
        try {
            aVar.write("*** *** *** *** *** *** *** *** *** *** *** *** *** *** *** ***\n".getBytes("UTF-8"));
        } catch (Throwable th) {
            v(th, aVar);
        }
        try {
            Locale locale = Locale.US;
            str3 = "";
            try {
                str4 = "UUID: ";
                try {
                    aVar.write(("Basic Information: 'pid: " + Process.myPid() + "/tid: " + Process.myTid() + "/time: " + o0() + "'\n").getBytes("UTF-8"));
                    String strA0 = a0();
                    if (xs1.f.l(l)) {
                        f();
                    }
                    String str10 = l;
                    if (xs1.f.l(k)) {
                        f();
                    }
                    aVar.write(("Cpu Information: 'abi: " + strA0 + "/processor: " + str10 + "/hardware: " + k + "'\n").getBytes("UTF-8"));
                } catch (Throwable th2) {
                    th = th2;
                    v(th, aVar);
                }
            } catch (Throwable th3) {
                th = th3;
                str4 = "UUID: ";
                v(th, aVar);
                Locale locale2 = Locale.US;
                aVar.write(("Mobile Information: 'model: " + Build.MODEL + "/version: " + Build.VERSION.RELEASE + "/sdk: " + Build.VERSION.SDK_INT + "'\n").getBytes("UTF-8"));
                StringBuilder sb = new StringBuilder("Build fingerprint: '");
                sb.append(Build.FINGERPRINT);
                sb.append("'\n");
                aVar.write(sb.toString().getBytes("UTF-8"));
                String strN = n(new Date(b));
                long jMaxMemory = Runtime.getRuntime().maxMemory();
                str8 = xs1.f.d;
                if (str8 != null) {
                    str8 = str3;
                }
                if (ws1.b.a()) {
                    str9 = "fg";
                } else {
                    str9 = "bg";
                }
                aVar.write(("Runtime Information: 'start: " + strN + "/maxheap: " + jMaxMemory + "/primaryabi: " + str8 + "/ground: " + str9 + "'\n").getBytes("UTF-8"));
                Locale locale3 = Locale.US;
                String strB = g.b();
                String strC = g.c();
                String strD = g.d();
                if (ws1.a.g == -1) {
                    ws1.a.B();
                }
                aVar.write(("Application Information: 'version: " + strB + "/subversion: " + strC + "/buildseq: " + strD + "/versioncode: " + ws1.a.g + "'\n").getBytes("UTF-8"));
                str6 = "0";
                if (ws1.b.s) {
                    String strNativeGet2 = JNIBridge.nativeGet(1, 0L, null);
                    strNativeGet = JNIBridge.nativeGet(2, 0L, null);
                    str6 = strNativeGet2;
                } else {
                    strNativeGet = str3;
                }
                aVar.write(("CrashSDK Information: 'version: 3.6.5.3/nativeseq: " + str6 + "/javaseq: 260121105210/arch: " + strNativeGet + "/target: release'\n").getBytes("UTF-8"));
                if (str == null) {
                    str7 = str3;
                } else {
                    str7 = str;
                }
                aVar.write(("Report Name: " + str7.substring(str7.lastIndexOf(47) + 1) + "\n").getBytes("UTF-8"));
                if (g0) {
                    strT0 = t0("UUID");
                } else {
                    strT0 = B;
                }
                aVar.write((str4 + strT0 + "\n").getBytes("UTF-8"));
                aVar.write(("Log Type: " + str2 + "\n").getBytes("UTF-8"));
                str5 = ws1.b.d0;
                if (str5 == null) {
                    str3 = str5;
                }
                if (xs1.f.l(str3)) {
                    str3 = "(none)";
                }
                aVar.write(("Activity: " + str3 + "\n").getBytes("UTF-8"));
                q(aVar);
                ws1.a.j(aVar);
                if (g0) {
                    h = false;
                    aVar.write(t0("HEADER").getBytes("UTF-8"));
                    h = true;
                }
                q(aVar);
            }
        } catch (Throwable th4) {
            th = th4;
            str3 = "";
        }
        try {
            Locale locale4 = Locale.US;
            aVar.write(("Mobile Information: 'model: " + Build.MODEL + "/version: " + Build.VERSION.RELEASE + "/sdk: " + Build.VERSION.SDK_INT + "'\n").getBytes("UTF-8"));
            StringBuilder sb2 = new StringBuilder("Build fingerprint: '");
            sb2.append(Build.FINGERPRINT);
            sb2.append("'\n");
            aVar.write(sb2.toString().getBytes("UTF-8"));
            String strN2 = n(new Date(b));
            long jMaxMemory2 = Runtime.getRuntime().maxMemory();
            str8 = xs1.f.d;
            if (str8 != null) {
                str8 = str3;
            }
            if (ws1.b.a()) {
                str9 = "fg";
            } else {
                str9 = "bg";
            }
            aVar.write(("Runtime Information: 'start: " + strN2 + "/maxheap: " + jMaxMemory2 + "/primaryabi: " + str8 + "/ground: " + str9 + "'\n").getBytes("UTF-8"));
        } catch (Throwable th5) {
            v(th5, aVar);
        }
        try {
            Locale locale5 = Locale.US;
            String strB2 = g.b();
            String strC2 = g.c();
            String strD2 = g.d();
            if (ws1.a.g == -1) {
                ws1.a.B();
            }
            aVar.write(("Application Information: 'version: " + strB2 + "/subversion: " + strC2 + "/buildseq: " + strD2 + "/versioncode: " + ws1.a.g + "'\n").getBytes("UTF-8"));
            str6 = "0";
            if (ws1.b.s) {
                String strNativeGet3 = JNIBridge.nativeGet(1, 0L, null);
                strNativeGet = JNIBridge.nativeGet(2, 0L, null);
                str6 = strNativeGet3;
            } else {
                strNativeGet = str3;
            }
            aVar.write(("CrashSDK Information: 'version: 3.6.5.3/nativeseq: " + str6 + "/javaseq: 260121105210/arch: " + strNativeGet + "/target: release'\n").getBytes("UTF-8"));
            if (str == null) {
                str7 = str3;
            } else {
                str7 = str;
            }
            aVar.write(("Report Name: " + str7.substring(str7.lastIndexOf(47) + 1) + "\n").getBytes("UTF-8"));
        } catch (Throwable th6) {
            v(th6, aVar);
        }
        try {
            if (g0) {
                strT0 = t0("UUID");
            } else {
                strT0 = B;
            }
            aVar.write((str4 + strT0 + "\n").getBytes("UTF-8"));
            aVar.write(("Log Type: " + str2 + "\n").getBytes("UTF-8"));
        } catch (Throwable th7) {
            v(th7, aVar);
        }
        try {
            str5 = ws1.b.d0;
            if (str5 == null) {
                str3 = str5;
            }
            if (xs1.f.l(str3)) {
                str3 = "(none)";
            }
            aVar.write(("Activity: " + str3 + "\n").getBytes("UTF-8"));
        } catch (Throwable th8) {
            v(th8, aVar);
        }
        q(aVar);
        try {
            ws1.a.j(aVar);
            if (g0) {
                h = false;
                aVar.write(t0("HEADER").getBytes("UTF-8"));
                h = true;
            }
        } catch (Throwable th9) {
            v(th9, aVar);
        }
        q(aVar);
    }

    public static void Q(boolean z2) {
        try {
            boolean z3 = g.a.mSyncUploadSetupCrashLogs && ws1.b.b() && !d;
            if (!z3) {
                z3 = g.a.mSyncUploadLogs;
            }
            if (z3) {
                if (!z2) {
                    E(true, false);
                    return;
                }
                String strK0 = k0();
                if (xs1.f.l(strK0)) {
                    return;
                }
                j0();
                s(strK0, false, false);
            }
        } catch (Throwable th) {
            xs1.f.h(false, th);
        }
    }

    public static boolean R(File file) {
        int iIndexOf;
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(95);
        if (iLastIndexOf <= 0 || (iIndexOf = name.indexOf(46, iLastIndexOf)) <= 0) {
            return false;
        }
        String strSubstring = name.substring(iLastIndexOf + 1, iIndexOf);
        return LogType.JAVA_TYPE.equals(strSubstring) || "ucebujava".equals(strSubstring) || LogType.NATIVE_TYPE.equals(strSubstring) || "ucebujni".equals(strSubstring) || LogType.UNEXP_TYPE.equals(strSubstring) || LogType.ANR_TYPE.equals(strSubstring);
    }

    public static void S(a aVar) {
        h = false;
        try {
            aVar.write(t0("LOG_END").concat("\n").getBytes("UTF-8"));
        } catch (Throwable th) {
            xs1.f.h(false, th);
        }
        h = true;
    }

    public static void T(String str) {
        synchronized (z) {
            if (ws1.b.l == null) {
                ws1.b.l = g.e() + "poli";
            }
            xs1.a.b(ws1.b.l, str + "\n");
        }
    }

    public static void U(a aVar) {
        HashSet hashSet;
        Throwable th;
        File[] fileArrListFiles;
        try {
            aVar.write("disk info:\n".getBytes("UTF-8"));
        } catch (Throwable th2) {
            v(th2, aVar);
        }
        if (g0) {
            h = false;
            try {
                aVar.write(t0("FSSTAT").getBytes("UTF-8"));
            } catch (Throwable th3) {
                v(th3, aVar);
            }
            h = true;
        } else {
            try {
                hashSet = new HashSet();
                try {
                    C(aVar, l(new File(xs1.f.b)), hashSet);
                } catch (Throwable th4) {
                    th = th4;
                    v(th, aVar);
                }
            } catch (Throwable th5) {
                hashSet = null;
                th = th5;
            }
            try {
                C(aVar, l(Environment.getExternalStorageDirectory()), hashSet);
                File file = new File("/storage");
                if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
                    for (File file2 : fileArrListFiles) {
                        if (file2.isDirectory()) {
                            C(aVar, l(file2), hashSet);
                        }
                    }
                }
            } catch (Throwable th6) {
                v(th6, aVar);
            }
        }
        q(aVar);
    }

    public static void V(boolean z2) {
        if (R) {
            if (z2 && g.a.mMonitorBattery) {
                return;
            }
        } else if (!z2 || !g.a.mMonitorBattery) {
            return;
        }
        xs1.d dVar = S;
        if (xs1.e.h(dVar)) {
            xs1.e.e(dVar);
        }
        xs1.e.f(0, dVar, 3000L);
    }

    public static void W(a aVar) {
        int i2;
        if (ws1.b.s) {
            String str = g.e() + "fds";
            h = false;
            if (1 == JNIBridge.cmd(17, str)) {
                File file = new File(str);
                try {
                    byte[] bArrQ = xs1.f.q(file);
                    if (bArrQ != null) {
                        aVar.write(bArrQ);
                    }
                } catch (Throwable th) {
                    v(th, aVar);
                }
                try {
                    file.delete();
                } catch (Throwable th2) {
                    v(th2, aVar);
                }
                h = true;
                q(aVar);
            }
            h = true;
            return;
        }
        File[] fileArrListFiles = null;
        try {
            i2 = g.a.mFdDumpMinLimit;
            try {
                fileArrListFiles = new File("/proc/self/fd").listFiles();
                if (fileArrListFiles != null) {
                    Locale locale = Locale.US;
                    aVar.write(("opened file count: " + fileArrListFiles.length + ", write limit: " + i2 + ".\n").getBytes("UTF-8"));
                } else {
                    aVar.write("[DEBUG] listFiles failed!\n".getBytes("UTF-8"));
                }
            } catch (Throwable th3) {
                th = th3;
                v(th, aVar);
            }
        } catch (Throwable th4) {
            th = th4;
            i2 = 900;
        }
        if (fileArrListFiles != null) {
            try {
                if (fileArrListFiles.length >= i2) {
                    aVar.write("opened files:\n".getBytes("UTF-8"));
                    StringBuilder sb = new StringBuilder();
                    try {
                        for (File file2 : fileArrListFiles) {
                            sb.append(file2.getName());
                            sb.append(" -> ");
                            sb.append(file2.getCanonicalPath());
                            sb.append("\n");
                        }
                    } catch (Throwable th5) {
                        v(th5, aVar);
                    }
                    aVar.write(sb.toString().getBytes("UTF-8"));
                }
            } catch (Throwable th6) {
                v(th6, aVar);
            }
        }
        q(aVar);
    }

    public static void X(boolean z2) {
        f.l(false);
        if (z2) {
            f.i(ws1.b.v(), false);
            xs1.g.q();
            return;
        }
        File[] fileArrX = ws1.b.x(".st");
        if (fileArrX != null) {
            for (File file : fileArrX) {
                f.i(file.getAbsolutePath(), false);
            }
        }
        xs1.g.q();
    }

    public static boolean Y(Context context) {
        List<ActivityManager.ProcessErrorStateInfo> processesInErrorState;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null || (processesInErrorState = activityManager.getProcessesInErrorState()) == null) {
            return false;
        }
        int iMyPid = Process.myPid();
        for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
            if (processErrorStateInfo.pid == iMyPid) {
                O = true;
                if (e()) {
                    l7.a.h("crashsdk", "ANR occurred in process: " + processErrorStateInfo.processName);
                }
                if (ws1.b.s) {
                    JNIBridge.set(130, processErrorStateInfo.longMsg);
                    return true;
                }
                return true;
            }
        }
        if (ws1.b.s && !O) {
            JNIBridge.cmd(18);
        }
        return true;
    }

    public static boolean Z(String str) {
        if (g0) {
            return true;
        }
        try {
            return q0(str);
        } catch (Throwable th) {
            xs1.f.h(false, th);
            return true;
        }
    }

    public static void a() {
        if (c0 || ws1.b.e()) {
            return;
        }
        xs1.e.f(1, new xs1.d(408), 1000L);
    }

    public static String a0() {
        String str;
        String str2;
        String str3;
        String str4;
        if (!xs1.f.l(j)) {
            return j;
        }
        String str5 = null;
        try {
            Field declaredField = Build.class.getDeclaredField("SUPPORTED_ABIS");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            if (obj != null && (obj instanceof String[])) {
                String[] strArr = (String[]) obj;
                StringBuilder sb = new StringBuilder();
                int length = strArr.length;
                int i2 = 0;
                boolean z2 = true;
                while (i2 < length) {
                    String str6 = strArr[i2];
                    if (!z2) {
                        sb.append(",");
                    }
                    sb.append(str6);
                    i2++;
                    z2 = false;
                }
                j = sb.toString();
            }
        } catch (Throwable unused) {
        }
        if (xs1.f.l(j)) {
            try {
                str3 = Build.CPU_ABI;
                try {
                    str4 = Build.CPU_ABI2;
                } catch (Throwable unused2) {
                    str4 = null;
                }
            } catch (Throwable unused3) {
                str3 = null;
            }
            boolean zL = xs1.f.l(str3);
            if (!zL) {
                j = str3;
            }
            if (!xs1.f.l(str4)) {
                if (zL) {
                    j = str4;
                } else {
                    j = a0.b(new StringBuilder(), j, ",");
                    j = a0.b(new StringBuilder(), j, str4);
                }
            }
        }
        try {
            Method declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod(MtopConnection.REQ_MODE_GET, String.class, String.class);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                str = (String) declaredMethod.invoke(null, "ro.product.cpu.abi", null);
                try {
                    str2 = (String) declaredMethod.invoke(null, "ro.product.cpu.abi2", null);
                } catch (Throwable th) {
                    th = th;
                    xs1.f.h(false, th);
                    str2 = null;
                }
                str5 = str;
            } else {
                str2 = null;
            }
        } catch (Throwable th2) {
            th = th2;
            str = null;
        }
        try {
            if (!xs1.f.l(str5) && !j.contains(str5)) {
                j += ",";
                j += str5;
            }
            if (!xs1.f.l(str2) && !j.contains(str2)) {
                j += ",";
                j += str2;
            }
        } catch (Throwable th3) {
            xs1.f.h(false, th3);
        }
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0011  */
    public static void b() {
        int i2 = g.a.mAnrTraceStrategy;
        boolean z2 = false;
        boolean z3 = true;
        if (i2 == 0 || i2 == 3 || i2 == 4) {
            if (Build.VERSION.SDK_INT <= 25) {
                boolean z4 = i2 != 0;
                if (i2 == 3) {
                    z4 = System.currentTimeMillis() % 10 == 0;
                }
                if (i2 != 4) {
                    z3 = z4;
                } else if (System.currentTimeMillis() % 3 != 0) {
                    z3 = false;
                }
            }
        } else if (i2 == 1) {
            z3 = false;
        }
        if (!z3) {
            l7.a.d("SIG 3 is disabled by settings");
        }
        boolean zE = ws1.b.e();
        if (Looper.getMainLooper() == Looper.myLooper() || !z3) {
            z2 = z3;
        } else {
            xs1.e.c(2, new xs1.d(413));
        }
        JNIBridge.nativeCmd(7, zE ? 1L : 0L, null, null);
        if (z2) {
            JNIBridge.cmd(8);
        }
    }

    public static void b0(a aVar) {
        Throwable th;
        int i2;
        int length;
        String strTrim;
        File[] fileArrListFiles = null;
        try {
            i2 = g.a.mThreadsDumpMinLimit;
            try {
                fileArrListFiles = new File("/proc/self/task").listFiles();
                if (fileArrListFiles == null || (length = fileArrListFiles.length) < i2) {
                    return;
                }
            } catch (Throwable th2) {
                th = th2;
                xs1.f.h(false, th);
                length = 0;
            }
        } catch (Throwable th3) {
            th = th3;
            i2 = 300;
        }
        if (fileArrListFiles == null) {
            return;
        }
        try {
            aVar.write("threads info:\n".getBytes("UTF-8"));
            Locale locale = Locale.US;
            aVar.write(("threads count: " + length + ", dump limit: " + i2 + ".\n").getBytes("UTF-8"));
            aVar.write(" tid     name\n".getBytes("UTF-8"));
            for (File file : fileArrListFiles) {
                String strA = xs1.f.a(new File(file.getPath(), "comm"), 128, false);
                if (xs1.f.m(strA)) {
                    int iIndexOf = strA.indexOf(0);
                    if (iIndexOf >= 0) {
                        strA = strA.substring(0, iIndexOf);
                    }
                    strTrim = strA.trim();
                } else {
                    strTrim = "";
                }
                aVar.write(String.format(Locale.US, "%5s %s\n", file.getName(), strTrim).getBytes("UTF-8"));
            }
        } catch (Throwable th4) {
            v(th4, aVar);
        }
        q(aVar);
    }

    public static ParcelFileDescriptor c() {
        if (!ws1.b.s) {
            l7.a.h("crashsdk", "Crash so is not loaded!");
            return null;
        }
        synchronized (d0) {
            try {
                ParcelFileDescriptor parcelFileDescriptor = e0;
                if (parcelFileDescriptor != null) {
                    return parcelFileDescriptor;
                }
                int iCmd = (int) JNIBridge.cmd(14);
                if (iCmd == -1) {
                    return null;
                }
                ParcelFileDescriptor parcelFileDescriptorAdoptFd = ParcelFileDescriptor.adoptFd(iCmd);
                e0 = parcelFileDescriptorAdoptFd;
                f0 = true;
                return parcelFileDescriptorAdoptFd;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean c0() {
        try {
            if (xs1.f.m("libcrashsdk.so")) {
                System.loadLibrary("libcrashsdk.so".substring(3, 11));
                return true;
            }
        } catch (Throwable th) {
            xs1.f.h(false, th);
        }
        return false;
    }

    public static void d() {
        String strF = g.f();
        File file = new File(strF);
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                l7.a.e("Ucebu can not list folder: " + strF);
                return;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isFile() && file2.getName().contains("ucebu")) {
                    E(false, false);
                    return;
                }
            }
        }
    }

    public static void d0(a aVar) {
        BufferedReader bufferedReader;
        int iIndexOf;
        if (ws1.b.s) {
            try {
                aVar.write("solib build id:\n".getBytes("UTF-8"));
            } catch (Throwable th) {
                v(th, aVar);
            }
            FileReader fileReader = null;
            try {
                ArrayList arrayList = new ArrayList();
                FileReader fileReader2 = new FileReader(new File("/proc/self/maps"));
                try {
                    bufferedReader = new BufferedReader(fileReader2, 512);
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            if (line.endsWith(".so") && (iIndexOf = line.indexOf(47)) != -1) {
                                String strSubstring = line.substring(iIndexOf);
                                if (strSubstring.contains("/data/") || strSubstring.contains(ws1.a.a)) {
                                    if (!arrayList.contains(strSubstring)) {
                                        arrayList.add(strSubstring);
                                        if (g0) {
                                            try {
                                                StringBuilder sb = new StringBuilder();
                                                sb.append("$^SOBUILDID`" + strSubstring + "^$");
                                                sb.append("\n");
                                                aVar.write(sb.toString().getBytes("UTF-8"));
                                            } catch (Throwable th2) {
                                                v(th2, aVar);
                                            }
                                        } else {
                                            String strNativeGet = JNIBridge.nativeGet(3, 0L, strSubstring);
                                            Locale locale = Locale.US;
                                            aVar.write((strSubstring + ": " + strNativeGet + "\n").getBytes("UTF-8"));
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            fileReader = fileReader2;
                            try {
                                v(th, aVar);
                                xs1.f.f(fileReader);
                                xs1.f.f(bufferedReader);
                                q(aVar);
                            } catch (Throwable th4) {
                                xs1.f.f(fileReader);
                                xs1.f.f(bufferedReader);
                                throw th4;
                            }
                        }
                    }
                    xs1.f.f(fileReader2);
                } catch (Throwable th5) {
                    th = th5;
                    bufferedReader = null;
                }
            } catch (Throwable th6) {
                th = th6;
                bufferedReader = null;
            }
            xs1.f.f(bufferedReader);
            q(aVar);
        }
    }

    public static boolean e() {
        CustomInfo customInfo = g.a;
        if (customInfo == null || customInfo.mPrintStackInfos) {
            return true;
        }
        return F();
    }

    public static String e0() {
        try {
            StringBuilder sb = new StringBuilder("JavaMax:    ");
            sb.append(Runtime.getRuntime().maxMemory() / 1024);
            sb.append(" kB\nJavaTotal:  ");
            sb.append(Runtime.getRuntime().totalMemory() / 1024);
            sb.append(" kB\nJavaFree:   ");
            sb.append(Runtime.getRuntime().freeMemory() / 1024);
            sb.append(" kB\nNativeHeap: ");
            sb.append(Debug.getNativeHeapSize() / 1024);
            sb.append(" kB\nNativeAllocated: ");
            sb.append(Debug.getNativeHeapAllocatedSize() / 1024);
            sb.append(" kB\nNativeFree: ");
            sb.append(Debug.getNativeHeapFreeSize() / 1024);
            sb.append(" kB\n");
            try {
                ActivityManager activityManager = (ActivityManager) xs1.f.a.getSystemService("activity");
                if (activityManager != null) {
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    activityManager.getMemoryInfo(memoryInfo);
                    sb.append("availMem:   ");
                    sb.append(memoryInfo.availMem / 1024);
                    sb.append(" kB\n");
                    sb.append("threshold:  ");
                    sb.append(memoryInfo.threshold / 1024);
                    sb.append(" kB\n");
                    sb.append("lowMemory:  ");
                    sb.append(memoryInfo.lowMemory);
                    sb.append("\n");
                }
            } catch (Throwable th) {
                xs1.f.h(false, th);
            }
            return sb.toString();
        } catch (Throwable th2) {
            xs1.f.h(false, th2);
            return "";
        }
    }

    public static void f() {
        String strTrim;
        BufferedReader bufferedReader;
        Throwable th;
        FileReader fileReader;
        String strTrim2 = "-";
        try {
            strTrim = Build.HARDWARE;
        } catch (Throwable th2) {
            xs1.f.h(false, th2);
            strTrim = "-";
        }
        try {
            fileReader = new FileReader(new File("/proc/cpuinfo"));
            try {
                bufferedReader = new BufferedReader(fileReader, 512);
                int i2 = 0;
                do {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        if (line.startsWith("Hardware")) {
                            strTrim = line.substring(line.indexOf(":") + 1).trim();
                        } else if (line.startsWith("Processor")) {
                            strTrim2 = line.substring(line.indexOf(":") + 1).trim();
                        }
                        i2++;
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            xs1.f.h(false, th);
                            xs1.f.f(fileReader);
                        } catch (Throwable th4) {
                            xs1.f.f(fileReader);
                            xs1.f.f(bufferedReader);
                            throw th4;
                        }
                    }
                } while (i2 < 2);
                xs1.f.f(fileReader);
            } catch (Throwable th5) {
                bufferedReader = null;
                th = th5;
            }
        } catch (Throwable th6) {
            bufferedReader = null;
            th = th6;
            fileReader = null;
        }
        xs1.f.f(bufferedReader);
        k = strTrim;
        l = strTrim2;
    }

    public static void f0(a aVar) {
        String strT0;
        try {
            aVar.write("recent status:\n".getBytes("UTF-8"));
        } catch (Throwable th) {
            v(th, aVar);
        }
        try {
            if (g0) {
                strT0 = t0("LASTVER");
            } else {
                if (!ws1.a.F) {
                    if (ws1.b.m == null) {
                        ws1.b.m = g.e() + "ver";
                    }
                    String strA = xs1.a.a(ws1.b.m);
                    ws1.a.e = strA;
                    ws1.a.F = true;
                    if (strA == null) {
                        ws1.a.e = "";
                    }
                }
                strT0 = ws1.a.e;
            }
            Locale locale = Locale.US;
            aVar.write(("last version: '" + strT0 + "'\n").getBytes("UTF-8"));
        } catch (Throwable th2) {
            v(th2, aVar);
        }
        try {
            ArrayList<String> arrayList = s;
            synchronized (arrayList) {
                try {
                    if (u != null) {
                        Locale locale2 = Locale.US;
                        aVar.write(("generating log: " + u + "\n").getBytes("UTF-8"));
                    }
                    if (t > 0 || arrayList.size() > 0) {
                        Locale locale3 = Locale.US;
                        aVar.write(("generated " + t + " logs, recent are:\n").getBytes("UTF-8"));
                        for (String str : arrayList) {
                            Locale locale4 = Locale.US;
                            aVar.write(("* " + str + "\n").getBytes("UTF-8"));
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            Locale locale5 = Locale.US;
            aVar.write(("dumping all threads: " + v + "\n").getBytes("UTF-8"));
            String str2 = w;
            if (str2 != null) {
                aVar.write(("dumping threads: " + str2 + "\n").getBytes("UTF-8"));
            }
        } catch (Throwable th4) {
            v(th4, aVar);
        }
        q(aVar);
    }

    public static StringBuilder g() {
        String str;
        String str2;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("level: ");
            sb.append(C);
            sb.append("\nscale: ");
            sb.append(D);
            sb.append("\nhealth: ");
            int i2 = F;
            String str3 = " (Unknown)";
            switch (i2) {
                case 1:
                    str = " (Unknown)";
                    break;
                case 2:
                    str = " (Good)";
                    break;
                case 3:
                    str = " (Overheat)";
                    break;
                case 4:
                    str = " (Dead)";
                    break;
                case 5:
                    str = " (Over voltage)";
                    break;
                case 6:
                    str = " (Unspecified failure)";
                    break;
                case 7:
                    str = " (Cold)";
                    break;
                default:
                    str = " (?)";
                    break;
            }
            sb.append(i2);
            sb.append(str);
            sb.append("\npluged: ");
            int i3 = G;
            if (i3 == 0) {
                str2 = " (None)";
            } else if (i3 == 1) {
                str2 = " (AC charger)";
            } else if (i3 != 2) {
                str2 = i3 != 4 ? " (?)" : " (Wireless)";
            } else {
                str2 = " (USB port)";
            }
            sb.append(i3);
            sb.append(str2);
            sb.append("\nstatus: ");
            int i4 = H;
            if (i4 != 1) {
                if (i4 == 2) {
                    str3 = " (Charging)";
                } else if (i4 == 3) {
                    str3 = " (Discharging)";
                } else if (i4 != 4) {
                    str3 = i4 != 5 ? " (?)" : " (Full)";
                } else {
                    str3 = " (Not charging)";
                }
            }
            sb.append(i4);
            sb.append(str3);
            sb.append("\nvoltage: ");
            sb.append(E);
            sb.append("\ntemperature: ");
            sb.append(I);
            sb.append("\ntechnology: ");
            sb.append(J);
            sb.append("\nbattery low: ");
            sb.append(K);
            sb.append("\n");
            return sb;
        } catch (Throwable th) {
            xs1.f.h(false, th);
            return null;
        }
    }

    public static long g0(String str) {
        try {
            Method declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod("getLong", String.class, Long.TYPE);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                return ((Long) declaredMethod.invoke(null, str, 0L)).longValue();
            }
        } catch (Throwable th) {
            xs1.f.h(false, th);
        }
        return 0L;
    }

    public static void h() {
        if (ws1.b.r && L && ws1.a.D) {
            L = false;
            xs1.d dVar = P;
            if (xs1.e.h(dVar)) {
                return;
            }
            xs1.e.f(0, dVar, 2000L);
        }
    }

    public static String h0() {
        String str = m;
        if (str != null) {
            return str;
        }
        String strK = k(Process.myPid());
        m = strK;
        return strK;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004d A[Catch: all -> 0x0044, TRY_LEAVE, TryCatch #1 {all -> 0x0044, blocks: (B:18:0x0033, B:21:0x0047, B:23:0x004d), top: B:30:0x0033 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:23:0x004d, please report this as an issue */
    public static int i(a aVar, String str, int i2) {
        int i3 = 0;
        if (str == null) {
            q(aVar);
            return 0;
        }
        try {
            String strA = xs1.a.a(str);
            if (strA == null) {
                strA = "file: '" + str + "' not found or decode failed!";
            }
            int length = strA.length();
            if (length <= i2 + 32) {
                i2 = length;
            }
            if (i2 > 0) {
                try {
                    aVar.write(strA.getBytes("UTF-8"), 0, i2);
                    aVar.write("\n".getBytes("UTF-8"));
                    if (i2 < strA.length()) {
                        Locale locale = Locale.US;
                        aVar.write(("(truncated " + (strA.length() - i2) + " bytes)\n").getBytes("UTF-8"));
                    }
                } catch (Throwable th) {
                    th = th;
                    i3 = i2;
                    v(th, aVar);
                    i2 = i3;
                }
            } else if (i2 < strA.length()) {
                Locale locale2 = Locale.US;
                aVar.write(("(truncated " + (strA.length() - i2) + " bytes)\n").getBytes("UTF-8"));
            }
        } catch (Throwable th2) {
            th = th2;
        }
        q(aVar);
        return i2;
    }

    public static String i0(String str) {
        String strReplaceAll;
        String strReplaceAll2 = "unknown";
        if (str == null) {
            StringBuilder sbA = m0.b.a(String.valueOf(System.currentTimeMillis()));
            sbA.append(new Random().nextInt(ZCacheGlobal.ZCacheFeatureDisableIncrement));
            str = sbA.toString();
        }
        Locale locale = Locale.US;
        String strB = a0.b(new StringBuilder(), g.a.mAppId, "_");
        String strB2 = g.b();
        String strD = g.d();
        try {
            strReplaceAll = Build.MODEL.replaceAll("[^0-9a-zA-Z-.]", "-");
        } catch (Throwable unused) {
            strReplaceAll = "unknown";
        }
        try {
            strReplaceAll2 = Build.VERSION.RELEASE.replaceAll("[^0-9a-zA-Z-.]", "-");
        } catch (Throwable unused2) {
        }
        StringBuilder sb = new StringBuilder();
        sb.append(strB);
        sb.append(strB2);
        sb.append("_");
        sb.append(strD);
        sb.append("_");
        i.b(sb, strReplaceAll, "_", strReplaceAll2, "_");
        return a0.b(sb, str, "_");
    }

    public static long j(StatFs statFs, String str, String str2) {
        Method declaredMethod = StatFs.class.getDeclaredMethod(str, new Class[0]);
        declaredMethod.setAccessible(true);
        Object objInvoke = declaredMethod.invoke(statFs, new Object[0]);
        if (objInvoke != null && (objInvoke instanceof Long)) {
            return ((Long) objInvoke).longValue();
        }
        try {
            Method declaredMethod2 = StatFs.class.getDeclaredMethod(str2, new Class[0]);
            declaredMethod2.setAccessible(true);
            Object objInvoke2 = declaredMethod2.invoke(statFs, new Object[0]);
            if (objInvoke2 == null || !(objInvoke2 instanceof Integer)) {
                return 0L;
            }
            return ((Integer) objInvoke2).intValue();
        } catch (Throwable th) {
            xs1.f.h(false, th);
            return 0L;
        }
    }

    public static void j0() {
        try {
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(StrictMode.getThreadPolicy()).permitNetwork().build());
        } catch (Throwable th) {
            xs1.f.h(false, th);
        }
    }

    public static String k(int i2) {
        try {
            Locale locale = Locale.US;
            String strA = xs1.f.a(new File("/proc/" + i2 + "/cmdline"), 128, false);
            if (!xs1.f.m(strA)) {
                return "unknown";
            }
            if (!xs1.f.m(strA)) {
                return "";
            }
            int iIndexOf = strA.indexOf(0);
            if (iIndexOf >= 0) {
                strA = strA.substring(0, iIndexOf);
            }
            return strA.trim();
        } catch (Throwable th) {
            xs1.f.h(false, th);
            return "unknown";
        }
    }

    public static String k0() {
        String str;
        String strB;
        String str2 = x;
        if (!xs1.f.l(str2)) {
            return str2;
        }
        synchronized (y) {
            try {
                if (ws1.b.i == null) {
                    ws1.b.i = g.e() + "up";
                }
                String str3 = ws1.b.i;
                CustomInfo customInfo = g.a;
                if (customInfo.mProductHardcode == 1) {
                    str = "https://px.wpk.quark.cn/upload";
                } else {
                    str = customInfo.mIsInternational ? "https://up4-intl.ucweb.com/upload" : "https://up4.ucweb.com/upload";
                }
                strB = xs1.f.b(str3, str, true);
                x = strB;
            } catch (Throwable th) {
                throw th;
            }
        }
        return strB;
    }

    public static String l(File file) {
        String canonicalPath;
        try {
            canonicalPath = file.getCanonicalPath();
        } catch (Throwable unused) {
            canonicalPath = null;
        }
        return xs1.f.l(canonicalPath) ? file.getPath() : canonicalPath;
    }

    public static String l0(String str) {
        Locale locale = Locale.US;
        String strI0 = i;
        if (strI0 == null) {
            strI0 = i0(null);
            i = strI0;
        }
        String strO0 = o0();
        String str2 = ws1.b.a() ? "fg" : "bg";
        StringBuilder sb = new StringBuilder();
        sb.append(strI0);
        sb.append(strO0);
        sb.append("_");
        sb.append(str2);
        sb.append("_");
        return a0.b(sb, str, ".log");
    }

    public static String m(String str) {
        int iLastIndexOf;
        int iIndexOf;
        int i2;
        int iIndexOf2;
        File file;
        byte[] bArrQ;
        byte[] bArrE;
        if (g.a.mEncryptLog && (iLastIndexOf = str.lastIndexOf(47)) > 0 && (iIndexOf = str.indexOf(95, iLastIndexOf)) > iLastIndexOf && (iIndexOf2 = str.indexOf(95, (i2 = iIndexOf + 1))) > iIndexOf) {
            String strP = xs1.f.p("CrashSDK" + str.substring(iLastIndexOf + 1, iIndexOf) + str.substring(i2, iIndexOf2));
            if (strP != null && (bArrQ = xs1.f.q((file = new File(str)))) != null && bArrQ.length > 0) {
                try {
                    bArrE = xs1.b.e(bArrQ, strP.substring(0, 16).getBytes(), true, true);
                } catch (Throwable th) {
                    xs1.f.h(false, th);
                    bArrE = null;
                }
                if (bArrE != null) {
                    String strConcat = str.concat(".ec");
                    File file2 = new File(android.taobao.windvane.jsbridge.api.d.b(strConcat, ".tmp"));
                    if (xs1.f.k(file2, bArrE)) {
                        if (file2.renameTo(new File(strConcat))) {
                            file.delete();
                            return strConcat;
                        }
                        file2.delete();
                        return str;
                    }
                }
            }
        }
        return str;
    }

    public static void m0() {
        synchronized (y) {
            x = null;
        }
    }

    public static String n(Date date) {
        return String.format(Locale.US, "%d%02d%02d%02d%02d%02d", Integer.valueOf(date.getYear() + 1900), Integer.valueOf(date.getMonth() + 1), Integer.valueOf(date.getDate()), Integer.valueOf(date.getHours()), Integer.valueOf(date.getMinutes()), Integer.valueOf(date.getSeconds()));
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00ad  */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
    
        r3 = xs1.f.q(r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String n0(java.lang.String r9) {
        /*
            com.uc.crashsdk.export.CustomInfo r0 = ws1.g.a
            java.lang.String r1 = r0.mZippedLogExtension
            boolean r0 = r0.mZipLog
            if (r0 != 0) goto La
            goto Lad
        La:
            boolean r2 = xs1.f.l(r9)
            if (r2 == 0) goto L12
            goto Lad
        L12:
            java.io.File r2 = new java.io.File
            r2.<init>(r9)
            boolean r3 = r2.exists()
            if (r3 == 0) goto Lad
            long r3 = r2.length()
            r5 = 3145728(0x300000, double:1.554196E-317)
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 <= 0) goto L2a
            goto Lad
        L2a:
            byte[] r3 = xs1.f.q(r2)
            if (r3 == 0) goto Lad
            int r4 = r3.length
            if (r4 > 0) goto L35
            goto Lad
        L35:
            r4 = 1
            r5 = 0
            if (r0 == 0) goto L81
            r0 = 0
            java.io.ByteArrayOutputStream r6 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L58
            r6.<init>()     // Catch: java.lang.Throwable -> L58
            java.util.zip.GZIPOutputStream r7 = new java.util.zip.GZIPOutputStream     // Catch: java.lang.Throwable -> L53
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L53
            r7.write(r3)     // Catch: java.lang.Throwable -> L51
            r6.flush()     // Catch: java.lang.Throwable -> L51
        L4a:
            xs1.f.f(r6)
            xs1.f.f(r7)
            goto L60
        L51:
            r0 = move-exception
            goto L5c
        L53:
            r7 = move-exception
            r8 = r7
            r7 = r0
            r0 = r8
            goto L5c
        L58:
            r6 = move-exception
            r7 = r0
            r0 = r6
            r6 = r7
        L5c:
            xs1.f.h(r5, r0)     // Catch: java.lang.Throwable -> L79
            goto L4a
        L60:
            byte[] r3 = r6.toByteArray()     // Catch: java.lang.Throwable -> L66
            r0 = 1
            goto L6b
        L66:
            r0 = move-exception
            xs1.f.h(r5, r0)
            r0 = 0
        L6b:
            if (r0 == 0) goto Lad
            if (r3 == 0) goto Lad
            int r0 = r3.length
            if (r0 > 0) goto L73
            goto Lad
        L73:
            java.lang.String r0 = android.taobao.windvane.jsbridge.api.d.b(r9, r1)
            r1 = 1
            goto L83
        L79:
            r9 = move-exception
            xs1.f.f(r6)
            xs1.f.f(r7)
            throw r9
        L81:
            r0 = r9
            r1 = 0
        L83:
            if (r1 == 0) goto Lad
            java.lang.String r1 = r2.getName()
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L96
            java.lang.String r1 = ".tmp"
            java.lang.String r1 = r0.concat(r1)
            goto L98
        L96:
            r1 = r0
            r4 = 0
        L98:
            java.io.File r5 = new java.io.File
            r5.<init>(r1)
            boolean r1 = xs1.f.k(r5, r3)
            if (r1 != 0) goto La4
            goto Lad
        La4:
            if (r4 == 0) goto Lae
            r2.delete()
            r5.renameTo(r2)
            goto Lae
        Lad:
            r0 = r9
        Lae:
            boolean r1 = r9.equals(r0)
            if (r1 != 0) goto Lc2
            java.io.File r1 = new java.io.File
            r1.<init>(r9)
            boolean r9 = r1.exists()
            if (r9 == 0) goto Lc2
            r1.delete()
        Lc2:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ws1.e.n0(java.lang.String):java.lang.String");
    }

    public static StringBuilder o(StackTraceElement[] stackTraceElementArr, String str) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        if (stackTraceElementArr != null && stackTraceElementArr.length > 0) {
            boolean z2 = str == null;
            int i3 = 0;
            for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                i3++;
                sb.append("  at ");
                sb.append(stackTraceElement.toString());
                sb.append("\n");
                if (!z2 && stackTraceElement.getMethodName().contains(str)) {
                    sb.delete(0, sb.length());
                    z2 = true;
                    i3 = 0;
                }
            }
            i2 = i3;
        }
        if (i2 == 0) {
            sb.append("  (no java stack)\n");
        }
        return sb;
    }

    public static String o0() {
        return n(new Date());
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    public static void p(int i2, Object[] objArr) {
        int i3;
        switch (i2) {
            case 401:
                JNIBridge.nativeCmd(10, ws1.b.c() == 5 ? 1L : 0L, null, null);
                ws1.a.D = true;
                ws1.a.m(false);
                L = true;
                h();
                if (ws1.b.r && ws1.a.D) {
                    xs1.d dVar = a0;
                    if (xs1.e.h(dVar)) {
                        return;
                    }
                    xs1.e.f(0, dVar, 1000L);
                    return;
                }
                return;
            case 402:
                Object obj = Y;
                synchronized (obj) {
                    try {
                        if (X == null) {
                            return;
                        }
                        W = true;
                        if (ws1.b.y) {
                            return;
                        }
                        if (!xs1.c.d()) {
                            l7.a.g("DEBUG", "invalid crashsdk");
                            return;
                        }
                        if (!Z(LogType.UNEXP_TYPE)) {
                            l7.a.h("DEBUG", "unexp sample miss");
                            return;
                        }
                        CustomInfo customInfo = g.a;
                        int iNativeGenerateUnexpLog = JNIBridge.nativeGenerateUnexpLog(customInfo.mUnexpDelayMillSeconds, customInfo.mUnexpSubTypes);
                        f.e(11, 1);
                        if (iNativeGenerateUnexpLog != 0) {
                            if ((iNativeGenerateUnexpLog & LogType.UNEXP_KILL_PROCESS) != 0) {
                                Z = 105;
                                i3 = 30;
                            } else if ((iNativeGenerateUnexpLog & 8448) != 0) {
                                Z = 104;
                                i3 = 31;
                            } else if ((iNativeGenerateUnexpLog & LogType.UNEXP_RESTART) != 0) {
                                Z = 106;
                                i3 = 32;
                            } else {
                                if ((iNativeGenerateUnexpLog & LogType.UNEXP_ANR) != 0) {
                                    Z = 103;
                                    f.e(10, 1);
                                } else if ((iNativeGenerateUnexpLog & LogType.UNEXP_LOW_MEMORY) != 0) {
                                    Z = 107;
                                    f.e(29, 1);
                                } else if ((33024 & iNativeGenerateUnexpLog) != 0) {
                                    Z = ExitType.UNEXP_REASON_CRASH_JAVA;
                                    i3 = 46;
                                } else if ((65792 & iNativeGenerateUnexpLog) != 0) {
                                    Z = ExitType.UNEXP_REASON_CRASH_NATIVE;
                                    i3 = 47;
                                } else if ((131328 & iNativeGenerateUnexpLog) != 0) {
                                    Z = 110;
                                    i3 = 48;
                                } else if ((262400 & iNativeGenerateUnexpLog) != 0) {
                                    Z = 111;
                                    i3 = 49;
                                } else if ((524544 & iNativeGenerateUnexpLog) != 0) {
                                    Z = ExitType.UNEXP_REASON_FREEZER;
                                    i3 = 50;
                                } else if ((2097408 & iNativeGenerateUnexpLog) != 0) {
                                    Z = ExitType.UNEXP_REASON_INITIALIZATION_FAILURE;
                                    i3 = 51;
                                } else if ((4194560 & iNativeGenerateUnexpLog) != 0) {
                                    Z = ExitType.UNEXP_REASON_OTHER_KILLED_BY_SYSTEM;
                                    i3 = 52;
                                } else if ((8388864 & iNativeGenerateUnexpLog) != 0) {
                                    Z = ExitType.UNEXP_REASON_PACKAGE_STATE_CHANGE;
                                    i3 = 53;
                                } else if ((16777472 & iNativeGenerateUnexpLog) != 0) {
                                    Z = ExitType.UNEXP_REASON_PACKAGE_UPDATED;
                                    i3 = 54;
                                } else if ((33554688 & iNativeGenerateUnexpLog) != 0) {
                                    Z = ExitType.UNEXP_REASON_PERMISSION_CHANGE;
                                    i3 = 55;
                                } else if ((67109120 & iNativeGenerateUnexpLog) != 0) {
                                    Z = ExitType.UNEXP_REASON_USER_REQUESTED;
                                    i3 = 56;
                                } else if ((iNativeGenerateUnexpLog & LogType.UNEXP_USER_STOPPED) != 0) {
                                    Z = ExitType.UNEXP_REASON_REASON_USER_STOPPED;
                                    i3 = 57;
                                } else {
                                    Z = 102;
                                }
                                D(true);
                            }
                            f.e(i3, 1);
                            D(true);
                        }
                        synchronized (obj) {
                            X = null;
                            break;
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 403:
                K();
                return;
            case 404:
            default:
                return;
            case MsgSubType.reqMsg /* 405 */:
                L = false;
                StringBuilder sbG = g();
                if (ws1.b.n == null) {
                    ws1.b.n = ws1.b.w("bati");
                }
                String str = ws1.b.n;
                if (sbG != null) {
                    xs1.f.j(new File(str), sbG.toString());
                    return;
                }
                return;
            case 406:
                s((String) objArr[0], ((Boolean) objArr[1]).booleanValue(), ((Boolean) objArr[2]).booleanValue());
                return;
            case 407:
                try {
                    ws1.a.u();
                    return;
                } catch (Throwable th2) {
                    xs1.f.h(false, th2);
                    return;
                }
            case 408:
                synchronized (b0) {
                    try {
                        if (!c0 && g.a.mEnableStatReport) {
                            if (ws1.b.Y || !ws1.b.s()) {
                                ws1.b.i();
                                xs1.g.l(1, 2000L);
                                Object obj2 = f.a;
                                xs1.e.f(1, new xs1.d(ScrollFrameCollector.FROZEN_FRAME_TIME), 3000L);
                                if (ws1.b.b()) {
                                    xs1.e.f(1, new xs1.d(409), 7000L);
                                }
                                if (g.a.mEnableStatReport) {
                                    x(Calendar.getInstance());
                                }
                                c0 = true;
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                    break;
                }
                return;
            case 409:
                X(false);
                return;
            case 410:
                E(false, true);
                return;
            case 411:
                if (ws1.b.s) {
                    JNIBridge.set(28, Z(LogType.NATIVE_TYPE));
                    JNIBridge.set(29, Z(LogType.ANR_TYPE));
                    return;
                }
                return;
            case 412:
                if (!R && ws1.b.a() && g.a.mMonitorBattery) {
                    M(xs1.f.a);
                    return;
                }
                if (R) {
                    if (ws1.b.a() && g.a.mMonitorBattery) {
                        return;
                    }
                    try {
                        xs1.f.a.unregisterReceiver(Q);
                        R = false;
                        return;
                    } catch (Throwable th4) {
                        xs1.f.h(false, th4);
                        return;
                    }
                }
                return;
            case 413:
                JNIBridge.cmd(8);
                return;
            case 414:
                try {
                    if (Y(xs1.f.a)) {
                        return;
                    }
                    int i4 = N + 1;
                    N = i4;
                    if (i4 < 22) {
                        xs1.e.f(3, new xs1.d(414), 1000L);
                        return;
                    } else {
                        if (ws1.b.s) {
                            JNIBridge.set(130, "(get failed)");
                            return;
                        }
                        return;
                    }
                } catch (Throwable th5) {
                    xs1.f.h(false, th5);
                    return;
                }
            case 415:
                long jLongValue = ((Long) objArr[0]).longValue();
                Calendar calendar = Calendar.getInstance();
                if (calendar.getTimeInMillis() >= jLongValue) {
                    xs1.g.l(3, 0L);
                    f.e(100, 1);
                    X(true);
                    f.b(true);
                    xs1.g.d(2, 0L);
                } else {
                    xs1.g.l(4, 0L);
                    xs1.g.q();
                    xs1.g.d(3, 0L);
                }
                x(calendar);
                break;
            case 416:
                break;
        }
        if (O) {
            return;
        }
        JNIBridge.cmd(18);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    public static boolean[] p0(String str) {
        CustomInfo customInfo = g.a;
        boolean z2 = customInfo.mZipLog;
        boolean z3 = customInfo.mEncryptLog;
        if (z2 || z3) {
            if (str.endsWith(".tmp") || str.contains(".ec")) {
                z3 = false;
                z2 = false;
            } else {
                int iLastIndexOf = str.lastIndexOf(File.separatorChar);
                if (iLastIndexOf < 0) {
                    iLastIndexOf = 0;
                }
                int i2 = 0;
                do {
                    iLastIndexOf = str.indexOf(95, iLastIndexOf);
                    if (iLastIndexOf >= 0) {
                        i2++;
                        iLastIndexOf++;
                    }
                } while (iLastIndexOf >= 0);
                if (i2 != 8) {
                    z3 = false;
                    z2 = false;
                } else {
                    String str2 = g.a.mZippedLogExtension;
                    if (str.endsWith(".log")) {
                        if (xs1.f.l(str2) || str.indexOf(".log", str.lastIndexOf(95)) != str.lastIndexOf(".log")) {
                        }
                    } else if (xs1.f.l(str2) || !str.endsWith(str2)) {
                        z3 = false;
                    }
                    z2 = false;
                }
            }
        }
        return new boolean[]{z2, z3};
    }

    public static void q(OutputStream outputStream) {
        try {
            outputStream.write("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n".getBytes("UTF-8"));
        } catch (Throwable th) {
            v(th, outputStream);
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00cb A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:4:0x0003, B:6:0x0008, B:8:0x000c, B:9:0x0023, B:12:0x0035, B:14:0x0040, B:15:0x004a, B:43:0x00cb, B:55:0x00f1, B:62:0x010a, B:58:0x00fa, B:69:0x0117, B:72:0x0121, B:16:0x0050, B:18:0x0058, B:19:0x0061, B:21:0x0069, B:23:0x0071, B:25:0x0079, B:31:0x0087, B:33:0x0091, B:35:0x009e, B:37:0x00a8, B:38:0x00b3, B:40:0x00bd), top: B:76:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00da  */
    /* JADX WARN: Code duplicated, block: B:48:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00fa A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:4:0x0003, B:6:0x0008, B:8:0x000c, B:9:0x0023, B:12:0x0035, B:14:0x0040, B:15:0x004a, B:43:0x00cb, B:55:0x00f1, B:62:0x010a, B:58:0x00fa, B:69:0x0117, B:72:0x0121, B:16:0x0050, B:18:0x0058, B:19:0x0061, B:21:0x0069, B:23:0x0071, B:25:0x0079, B:31:0x0087, B:33:0x0091, B:35:0x009e, B:37:0x00a8, B:38:0x00b3, B:40:0x00bd), top: B:76:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0108  */
    /* JADX WARN: Code duplicated, block: B:62:0x010a A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:4:0x0003, B:6:0x0008, B:8:0x000c, B:9:0x0023, B:12:0x0035, B:14:0x0040, B:15:0x004a, B:43:0x00cb, B:55:0x00f1, B:62:0x010a, B:58:0x00fa, B:69:0x0117, B:72:0x0121, B:16:0x0050, B:18:0x0058, B:19:0x0061, B:21:0x0069, B:23:0x0071, B:25:0x0079, B:31:0x0087, B:33:0x0091, B:35:0x009e, B:37:0x00a8, B:38:0x00b3, B:40:0x00bd), top: B:76:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0110  */
    public static boolean q0(String str) {
        boolean z2;
        int iIntValue;
        Integer num;
        long j2;
        long j3;
        long j4;
        long jCurrentTimeMillis;
        synchronized (z) {
            try {
                z2 = false;
                if (A == null) {
                    if (ws1.b.l == null) {
                        ws1.b.l = g.e() + "poli";
                    }
                    A = r0(xs1.f.b(ws1.b.l, "all:1", false));
                }
                if (A.containsKey(MessageSettingAction.ALL_SWITCH_TYPE)) {
                    num = (Integer) A.get(MessageSettingAction.ALL_SWITCH_TYPE);
                } else if (A.containsKey(str)) {
                    num = (Integer) A.get(str);
                } else {
                    boolean z3 = LogType.JAVA_TYPE.equals(str) || LogType.NATIVE_TYPE.equals(str) || LogType.ANR_TYPE.equals(str) || LogType.UNEXP_TYPE.equals(str);
                    if (z3 && A.containsKey("crash")) {
                        num = (Integer) A.get("crash");
                    } else if (z3 || !A.containsKey("nocrash")) {
                        if (A.containsKey("other")) {
                            num = (Integer) A.get("other");
                        } else {
                            iIntValue = 1;
                        }
                        if (iIntValue != 0) {
                            j2 = iIntValue;
                            if (j2 < 0) {
                                if (j2 == -2) {
                                    j3 = 7;
                                } else if (j2 == -3) {
                                    j3 = 15;
                                } else if (j2 == -4) {
                                    j3 = 60;
                                } else {
                                    j3 = 30;
                                }
                                j4 = ws1.a.h;
                                if (j4 == 0) {
                                    jCurrentTimeMillis = -1;
                                } else {
                                    jCurrentTimeMillis = (System.currentTimeMillis() - j4) / 86400000;
                                }
                                if (jCurrentTimeMillis <= j3) {
                                    j2 = 1;
                                } else {
                                    j2 = jCurrentTimeMillis - j3;
                                }
                            }
                            if (j2 != 1 || j2 <= 0 || System.currentTimeMillis() % j2 == 0) {
                                z2 = true;
                            }
                        }
                    } else {
                        num = (Integer) A.get("nocrash");
                    }
                }
                iIntValue = num.intValue();
                if (iIntValue != 0) {
                    j2 = iIntValue;
                    if (j2 < 0) {
                        if (j2 == -2) {
                            j3 = 7;
                        } else if (j2 == -3) {
                            j3 = 15;
                        } else if (j2 == -4) {
                            j3 = 60;
                        } else {
                            j3 = 30;
                        }
                        j4 = ws1.a.h;
                        if (j4 == 0) {
                            jCurrentTimeMillis = -1;
                        } else {
                            jCurrentTimeMillis = (System.currentTimeMillis() - j4) / 86400000;
                        }
                        if (jCurrentTimeMillis <= j3) {
                            j2 = 1;
                        } else {
                            j2 = jCurrentTimeMillis - j3;
                        }
                    }
                    if (j2 != 1) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v7 */
    public static void r(String str, xs1.d dVar) {
        FileChannel channel;
        Exception e2;
        synchronized (p) {
            File file = new File(str);
            if (!file.exists()) {
                try {
                    file.createNewFile();
                } catch (Exception e3) {
                    xs1.f.h(false, e3);
                }
            }
            ?? r5 = 0;
            fileLockLock = null;
            FileLock fileLockLock = null;
            try {
                try {
                    try {
                        channel = new RandomAccessFile(file, "rw").getChannel();
                    } catch (Throwable th) {
                        th = th;
                        r5 = file;
                        xs1.f.f(r5);
                        throw th;
                    }
                } catch (Exception e4) {
                    try {
                        xs1.f.h(false, e4);
                        channel = null;
                    } catch (Exception e5) {
                        channel = null;
                        e2 = e5;
                        xs1.f.h(false, e2);
                        xs1.f.f(channel);
                    }
                }
                if (channel != null) {
                    try {
                        fileLockLock = channel.lock();
                    } catch (Exception e6) {
                        try {
                            xs1.f.h(false, e6);
                        } catch (Exception e7) {
                            e2 = e7;
                            xs1.f.h(false, e2);
                        }
                    }
                }
                try {
                    dVar.a();
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                        } catch (Exception e8) {
                            xs1.f.h(false, e8);
                        }
                    }
                    xs1.f.f(channel);
                } catch (Throwable th2) {
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                        } catch (Exception e9) {
                            xs1.f.h(false, e9);
                        }
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public static HashMap r0(String str) {
        HashMap map = new HashMap();
        for (String str2 : str.split("\\|", 30)) {
            String[] strArrSplit = str2.split(":", 3);
            if (strArrSplit.length == 2) {
                String strTrim = strArrSplit[0].trim();
                if (!xs1.f.l(strTrim)) {
                    int i2 = 1;
                    try {
                        i2 = Integer.parseInt(strArrSplit[1].trim(), 10);
                    } catch (Throwable th) {
                        xs1.f.h(false, th);
                    }
                    map.put(strTrim, Integer.valueOf(i2));
                }
            }
        }
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0233  */
    /* JADX WARN: Code duplicated, block: B:105:0x0236  */
    /* JADX WARN: Code duplicated, block: B:106:0x0238  */
    /* JADX WARN: Code duplicated, block: B:107:0x023a A[Catch: all -> 0x00c9, TryCatch #4 {all -> 0x00c9, blocks: (B:207:0x0481, B:35:0x00c5, B:39:0x00ce, B:50:0x00fa, B:72:0x01e3, B:89:0x0212, B:91:0x0218, B:92:0x021a, B:94:0x021e, B:95:0x0220, B:96:0x0225, B:114:0x0254, B:116:0x0270, B:118:0x0276, B:120:0x027f, B:121:0x0287, B:123:0x02b6, B:124:0x02cb, B:126:0x02d9, B:128:0x02e7, B:129:0x02f8, B:149:0x0355, B:153:0x0362, B:156:0x036c, B:159:0x0376, B:161:0x0395, B:163:0x03a2, B:166:0x03aa, B:170:0x03b7, B:174:0x03bf, B:176:0x03c5, B:180:0x03cd, B:193:0x03fe, B:195:0x0416, B:196:0x041c, B:198:0x042c, B:200:0x043d, B:206:0x047a, B:210:0x0490, B:212:0x0497, B:214:0x049e, B:216:0x04a5, B:219:0x04af, B:221:0x04b6, B:227:0x04c9, B:229:0x04d0, B:231:0x04d7, B:233:0x04de, B:225:0x04c1, B:199:0x0435, B:202:0x046d, B:204:0x0472, B:190:0x03e3, B:187:0x03db, B:131:0x02fe, B:139:0x031f, B:142:0x0327, B:144:0x032b, B:146:0x033f, B:148:0x0343, B:134:0x030a, B:137:0x0315, B:107:0x023a, B:109:0x0248, B:111:0x024e, B:102:0x0230, B:87:0x020d, B:71:0x01e0, B:46:0x00ec, B:234:0x04e4, B:55:0x0132, B:57:0x0138, B:59:0x014c, B:63:0x016f, B:83:0x0205, B:98:0x0229), top: B:258:0x000c, inners: #1, #6, #9 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0254 A[Catch: all -> 0x00c9, TryCatch #4 {all -> 0x00c9, blocks: (B:207:0x0481, B:35:0x00c5, B:39:0x00ce, B:50:0x00fa, B:72:0x01e3, B:89:0x0212, B:91:0x0218, B:92:0x021a, B:94:0x021e, B:95:0x0220, B:96:0x0225, B:114:0x0254, B:116:0x0270, B:118:0x0276, B:120:0x027f, B:121:0x0287, B:123:0x02b6, B:124:0x02cb, B:126:0x02d9, B:128:0x02e7, B:129:0x02f8, B:149:0x0355, B:153:0x0362, B:156:0x036c, B:159:0x0376, B:161:0x0395, B:163:0x03a2, B:166:0x03aa, B:170:0x03b7, B:174:0x03bf, B:176:0x03c5, B:180:0x03cd, B:193:0x03fe, B:195:0x0416, B:196:0x041c, B:198:0x042c, B:200:0x043d, B:206:0x047a, B:210:0x0490, B:212:0x0497, B:214:0x049e, B:216:0x04a5, B:219:0x04af, B:221:0x04b6, B:227:0x04c9, B:229:0x04d0, B:231:0x04d7, B:233:0x04de, B:225:0x04c1, B:199:0x0435, B:202:0x046d, B:204:0x0472, B:190:0x03e3, B:187:0x03db, B:131:0x02fe, B:139:0x031f, B:142:0x0327, B:144:0x032b, B:146:0x033f, B:148:0x0343, B:134:0x030a, B:137:0x0315, B:107:0x023a, B:109:0x0248, B:111:0x024e, B:102:0x0230, B:87:0x020d, B:71:0x01e0, B:46:0x00ec, B:234:0x04e4, B:55:0x0132, B:57:0x0138, B:59:0x014c, B:63:0x016f, B:83:0x0205, B:98:0x0229), top: B:258:0x000c, inners: #1, #6, #9 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x0270 A[Catch: all -> 0x00c9, TryCatch #4 {all -> 0x00c9, blocks: (B:207:0x0481, B:35:0x00c5, B:39:0x00ce, B:50:0x00fa, B:72:0x01e3, B:89:0x0212, B:91:0x0218, B:92:0x021a, B:94:0x021e, B:95:0x0220, B:96:0x0225, B:114:0x0254, B:116:0x0270, B:118:0x0276, B:120:0x027f, B:121:0x0287, B:123:0x02b6, B:124:0x02cb, B:126:0x02d9, B:128:0x02e7, B:129:0x02f8, B:149:0x0355, B:153:0x0362, B:156:0x036c, B:159:0x0376, B:161:0x0395, B:163:0x03a2, B:166:0x03aa, B:170:0x03b7, B:174:0x03bf, B:176:0x03c5, B:180:0x03cd, B:193:0x03fe, B:195:0x0416, B:196:0x041c, B:198:0x042c, B:200:0x043d, B:206:0x047a, B:210:0x0490, B:212:0x0497, B:214:0x049e, B:216:0x04a5, B:219:0x04af, B:221:0x04b6, B:227:0x04c9, B:229:0x04d0, B:231:0x04d7, B:233:0x04de, B:225:0x04c1, B:199:0x0435, B:202:0x046d, B:204:0x0472, B:190:0x03e3, B:187:0x03db, B:131:0x02fe, B:139:0x031f, B:142:0x0327, B:144:0x032b, B:146:0x033f, B:148:0x0343, B:134:0x030a, B:137:0x0315, B:107:0x023a, B:109:0x0248, B:111:0x024e, B:102:0x0230, B:87:0x020d, B:71:0x01e0, B:46:0x00ec, B:234:0x04e4, B:55:0x0132, B:57:0x0138, B:59:0x014c, B:63:0x016f, B:83:0x0205, B:98:0x0229), top: B:258:0x000c, inners: #1, #6, #9 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x0276 A[Catch: all -> 0x00c9, TryCatch #4 {all -> 0x00c9, blocks: (B:207:0x0481, B:35:0x00c5, B:39:0x00ce, B:50:0x00fa, B:72:0x01e3, B:89:0x0212, B:91:0x0218, B:92:0x021a, B:94:0x021e, B:95:0x0220, B:96:0x0225, B:114:0x0254, B:116:0x0270, B:118:0x0276, B:120:0x027f, B:121:0x0287, B:123:0x02b6, B:124:0x02cb, B:126:0x02d9, B:128:0x02e7, B:129:0x02f8, B:149:0x0355, B:153:0x0362, B:156:0x036c, B:159:0x0376, B:161:0x0395, B:163:0x03a2, B:166:0x03aa, B:170:0x03b7, B:174:0x03bf, B:176:0x03c5, B:180:0x03cd, B:193:0x03fe, B:195:0x0416, B:196:0x041c, B:198:0x042c, B:200:0x043d, B:206:0x047a, B:210:0x0490, B:212:0x0497, B:214:0x049e, B:216:0x04a5, B:219:0x04af, B:221:0x04b6, B:227:0x04c9, B:229:0x04d0, B:231:0x04d7, B:233:0x04de, B:225:0x04c1, B:199:0x0435, B:202:0x046d, B:204:0x0472, B:190:0x03e3, B:187:0x03db, B:131:0x02fe, B:139:0x031f, B:142:0x0327, B:144:0x032b, B:146:0x033f, B:148:0x0343, B:134:0x030a, B:137:0x0315, B:107:0x023a, B:109:0x0248, B:111:0x024e, B:102:0x0230, B:87:0x020d, B:71:0x01e0, B:46:0x00ec, B:234:0x04e4, B:55:0x0132, B:57:0x0138, B:59:0x014c, B:63:0x016f, B:83:0x0205, B:98:0x0229), top: B:258:0x000c, inners: #1, #6, #9 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x02b6 A[Catch: all -> 0x00c9, TryCatch #4 {all -> 0x00c9, blocks: (B:207:0x0481, B:35:0x00c5, B:39:0x00ce, B:50:0x00fa, B:72:0x01e3, B:89:0x0212, B:91:0x0218, B:92:0x021a, B:94:0x021e, B:95:0x0220, B:96:0x0225, B:114:0x0254, B:116:0x0270, B:118:0x0276, B:120:0x027f, B:121:0x0287, B:123:0x02b6, B:124:0x02cb, B:126:0x02d9, B:128:0x02e7, B:129:0x02f8, B:149:0x0355, B:153:0x0362, B:156:0x036c, B:159:0x0376, B:161:0x0395, B:163:0x03a2, B:166:0x03aa, B:170:0x03b7, B:174:0x03bf, B:176:0x03c5, B:180:0x03cd, B:193:0x03fe, B:195:0x0416, B:196:0x041c, B:198:0x042c, B:200:0x043d, B:206:0x047a, B:210:0x0490, B:212:0x0497, B:214:0x049e, B:216:0x04a5, B:219:0x04af, B:221:0x04b6, B:227:0x04c9, B:229:0x04d0, B:231:0x04d7, B:233:0x04de, B:225:0x04c1, B:199:0x0435, B:202:0x046d, B:204:0x0472, B:190:0x03e3, B:187:0x03db, B:131:0x02fe, B:139:0x031f, B:142:0x0327, B:144:0x032b, B:146:0x033f, B:148:0x0343, B:134:0x030a, B:137:0x0315, B:107:0x023a, B:109:0x0248, B:111:0x024e, B:102:0x0230, B:87:0x020d, B:71:0x01e0, B:46:0x00ec, B:234:0x04e4, B:55:0x0132, B:57:0x0138, B:59:0x014c, B:63:0x016f, B:83:0x0205, B:98:0x0229), top: B:258:0x000c, inners: #1, #6, #9 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x02d9 A[Catch: all -> 0x00c9, TryCatch #4 {all -> 0x00c9, blocks: (B:207:0x0481, B:35:0x00c5, B:39:0x00ce, B:50:0x00fa, B:72:0x01e3, B:89:0x0212, B:91:0x0218, B:92:0x021a, B:94:0x021e, B:95:0x0220, B:96:0x0225, B:114:0x0254, B:116:0x0270, B:118:0x0276, B:120:0x027f, B:121:0x0287, B:123:0x02b6, B:124:0x02cb, B:126:0x02d9, B:128:0x02e7, B:129:0x02f8, B:149:0x0355, B:153:0x0362, B:156:0x036c, B:159:0x0376, B:161:0x0395, B:163:0x03a2, B:166:0x03aa, B:170:0x03b7, B:174:0x03bf, B:176:0x03c5, B:180:0x03cd, B:193:0x03fe, B:195:0x0416, B:196:0x041c, B:198:0x042c, B:200:0x043d, B:206:0x047a, B:210:0x0490, B:212:0x0497, B:214:0x049e, B:216:0x04a5, B:219:0x04af, B:221:0x04b6, B:227:0x04c9, B:229:0x04d0, B:231:0x04d7, B:233:0x04de, B:225:0x04c1, B:199:0x0435, B:202:0x046d, B:204:0x0472, B:190:0x03e3, B:187:0x03db, B:131:0x02fe, B:139:0x031f, B:142:0x0327, B:144:0x032b, B:146:0x033f, B:148:0x0343, B:134:0x030a, B:137:0x0315, B:107:0x023a, B:109:0x0248, B:111:0x024e, B:102:0x0230, B:87:0x020d, B:71:0x01e0, B:46:0x00ec, B:234:0x04e4, B:55:0x0132, B:57:0x0138, B:59:0x014c, B:63:0x016f, B:83:0x0205, B:98:0x0229), top: B:258:0x000c, inners: #1, #6, #9 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x02e7 A[Catch: all -> 0x00c9, TryCatch #4 {all -> 0x00c9, blocks: (B:207:0x0481, B:35:0x00c5, B:39:0x00ce, B:50:0x00fa, B:72:0x01e3, B:89:0x0212, B:91:0x0218, B:92:0x021a, B:94:0x021e, B:95:0x0220, B:96:0x0225, B:114:0x0254, B:116:0x0270, B:118:0x0276, B:120:0x027f, B:121:0x0287, B:123:0x02b6, B:124:0x02cb, B:126:0x02d9, B:128:0x02e7, B:129:0x02f8, B:149:0x0355, B:153:0x0362, B:156:0x036c, B:159:0x0376, B:161:0x0395, B:163:0x03a2, B:166:0x03aa, B:170:0x03b7, B:174:0x03bf, B:176:0x03c5, B:180:0x03cd, B:193:0x03fe, B:195:0x0416, B:196:0x041c, B:198:0x042c, B:200:0x043d, B:206:0x047a, B:210:0x0490, B:212:0x0497, B:214:0x049e, B:216:0x04a5, B:219:0x04af, B:221:0x04b6, B:227:0x04c9, B:229:0x04d0, B:231:0x04d7, B:233:0x04de, B:225:0x04c1, B:199:0x0435, B:202:0x046d, B:204:0x0472, B:190:0x03e3, B:187:0x03db, B:131:0x02fe, B:139:0x031f, B:142:0x0327, B:144:0x032b, B:146:0x033f, B:148:0x0343, B:134:0x030a, B:137:0x0315, B:107:0x023a, B:109:0x0248, B:111:0x024e, B:102:0x0230, B:87:0x020d, B:71:0x01e0, B:46:0x00ec, B:234:0x04e4, B:55:0x0132, B:57:0x0138, B:59:0x014c, B:63:0x016f, B:83:0x0205, B:98:0x0229), top: B:258:0x000c, inners: #1, #6, #9 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:133:0x0308  */
    /* JADX WARN: Code duplicated, block: B:134:0x030a A[Catch: all -> 0x00c9, TryCatch #4 {all -> 0x00c9, blocks: (B:207:0x0481, B:35:0x00c5, B:39:0x00ce, B:50:0x00fa, B:72:0x01e3, B:89:0x0212, B:91:0x0218, B:92:0x021a, B:94:0x021e, B:95:0x0220, B:96:0x0225, B:114:0x0254, B:116:0x0270, B:118:0x0276, B:120:0x027f, B:121:0x0287, B:123:0x02b6, B:124:0x02cb, B:126:0x02d9, B:128:0x02e7, B:129:0x02f8, B:149:0x0355, B:153:0x0362, B:156:0x036c, B:159:0x0376, B:161:0x0395, B:163:0x03a2, B:166:0x03aa, B:170:0x03b7, B:174:0x03bf, B:176:0x03c5, B:180:0x03cd, B:193:0x03fe, B:195:0x0416, B:196:0x041c, B:198:0x042c, B:200:0x043d, B:206:0x047a, B:210:0x0490, B:212:0x0497, B:214:0x049e, B:216:0x04a5, B:219:0x04af, B:221:0x04b6, B:227:0x04c9, B:229:0x04d0, B:231:0x04d7, B:233:0x04de, B:225:0x04c1, B:199:0x0435, B:202:0x046d, B:204:0x0472, B:190:0x03e3, B:187:0x03db, B:131:0x02fe, B:139:0x031f, B:142:0x0327, B:144:0x032b, B:146:0x033f, B:148:0x0343, B:134:0x030a, B:137:0x0315, B:107:0x023a, B:109:0x0248, B:111:0x024e, B:102:0x0230, B:87:0x020d, B:71:0x01e0, B:46:0x00ec, B:234:0x04e4, B:55:0x0132, B:57:0x0138, B:59:0x014c, B:63:0x016f, B:83:0x0205, B:98:0x0229), top: B:258:0x000c, inners: #1, #6, #9 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x031f A[Catch: all -> 0x00c9, TryCatch #4 {all -> 0x00c9, blocks: (B:207:0x0481, B:35:0x00c5, B:39:0x00ce, B:50:0x00fa, B:72:0x01e3, B:89:0x0212, B:91:0x0218, B:92:0x021a, B:94:0x021e, B:95:0x0220, B:96:0x0225, B:114:0x0254, B:116:0x0270, B:118:0x0276, B:120:0x027f, B:121:0x0287, B:123:0x02b6, B:124:0x02cb, B:126:0x02d9, B:128:0x02e7, B:129:0x02f8, B:149:0x0355, B:153:0x0362, B:156:0x036c, B:159:0x0376, B:161:0x0395, B:163:0x03a2, B:166:0x03aa, B:170:0x03b7, B:174:0x03bf, B:176:0x03c5, B:180:0x03cd, B:193:0x03fe, B:195:0x0416, B:196:0x041c, B:198:0x042c, B:200:0x043d, B:206:0x047a, B:210:0x0490, B:212:0x0497, B:214:0x049e, B:216:0x04a5, B:219:0x04af, B:221:0x04b6, B:227:0x04c9, B:229:0x04d0, B:231:0x04d7, B:233:0x04de, B:225:0x04c1, B:199:0x0435, B:202:0x046d, B:204:0x0472, B:190:0x03e3, B:187:0x03db, B:131:0x02fe, B:139:0x031f, B:142:0x0327, B:144:0x032b, B:146:0x033f, B:148:0x0343, B:134:0x030a, B:137:0x0315, B:107:0x023a, B:109:0x0248, B:111:0x024e, B:102:0x0230, B:87:0x020d, B:71:0x01e0, B:46:0x00ec, B:234:0x04e4, B:55:0x0132, B:57:0x0138, B:59:0x014c, B:63:0x016f, B:83:0x0205, B:98:0x0229), top: B:258:0x000c, inners: #1, #6, #9 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x0325  */
    /* JADX WARN: Code duplicated, block: B:142:0x0327 A[Catch: all -> 0x00c9, TryCatch #4 {all -> 0x00c9, blocks: (B:207:0x0481, B:35:0x00c5, B:39:0x00ce, B:50:0x00fa, B:72:0x01e3, B:89:0x0212, B:91:0x0218, B:92:0x021a, B:94:0x021e, B:95:0x0220, B:96:0x0225, B:114:0x0254, B:116:0x0270, B:118:0x0276, B:120:0x027f, B:121:0x0287, B:123:0x02b6, B:124:0x02cb, B:126:0x02d9, B:128:0x02e7, B:129:0x02f8, B:149:0x0355, B:153:0x0362, B:156:0x036c, B:159:0x0376, B:161:0x0395, B:163:0x03a2, B:166:0x03aa, B:170:0x03b7, B:174:0x03bf, B:176:0x03c5, B:180:0x03cd, B:193:0x03fe, B:195:0x0416, B:196:0x041c, B:198:0x042c, B:200:0x043d, B:206:0x047a, B:210:0x0490, B:212:0x0497, B:214:0x049e, B:216:0x04a5, B:219:0x04af, B:221:0x04b6, B:227:0x04c9, B:229:0x04d0, B:231:0x04d7, B:233:0x04de, B:225:0x04c1, B:199:0x0435, B:202:0x046d, B:204:0x0472, B:190:0x03e3, B:187:0x03db, B:131:0x02fe, B:139:0x031f, B:142:0x0327, B:144:0x032b, B:146:0x033f, B:148:0x0343, B:134:0x030a, B:137:0x0315, B:107:0x023a, B:109:0x0248, B:111:0x024e, B:102:0x0230, B:87:0x020d, B:71:0x01e0, B:46:0x00ec, B:234:0x04e4, B:55:0x0132, B:57:0x0138, B:59:0x014c, B:63:0x016f, B:83:0x0205, B:98:0x0229), top: B:258:0x000c, inners: #1, #6, #9 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x033d  */
    /* JADX WARN: Code duplicated, block: B:146:0x033f A[Catch: all -> 0x00c9, TryCatch #4 {all -> 0x00c9, blocks: (B:207:0x0481, B:35:0x00c5, B:39:0x00ce, B:50:0x00fa, B:72:0x01e3, B:89:0x0212, B:91:0x0218, B:92:0x021a, B:94:0x021e, B:95:0x0220, B:96:0x0225, B:114:0x0254, B:116:0x0270, B:118:0x0276, B:120:0x027f, B:121:0x0287, B:123:0x02b6, B:124:0x02cb, B:126:0x02d9, B:128:0x02e7, B:129:0x02f8, B:149:0x0355, B:153:0x0362, B:156:0x036c, B:159:0x0376, B:161:0x0395, B:163:0x03a2, B:166:0x03aa, B:170:0x03b7, B:174:0x03bf, B:176:0x03c5, B:180:0x03cd, B:193:0x03fe, B:195:0x0416, B:196:0x041c, B:198:0x042c, B:200:0x043d, B:206:0x047a, B:210:0x0490, B:212:0x0497, B:214:0x049e, B:216:0x04a5, B:219:0x04af, B:221:0x04b6, B:227:0x04c9, B:229:0x04d0, B:231:0x04d7, B:233:0x04de, B:225:0x04c1, B:199:0x0435, B:202:0x046d, B:204:0x0472, B:190:0x03e3, B:187:0x03db, B:131:0x02fe, B:139:0x031f, B:142:0x0327, B:144:0x032b, B:146:0x033f, B:148:0x0343, B:134:0x030a, B:137:0x0315, B:107:0x023a, B:109:0x0248, B:111:0x024e, B:102:0x0230, B:87:0x020d, B:71:0x01e0, B:46:0x00ec, B:234:0x04e4, B:55:0x0132, B:57:0x0138, B:59:0x014c, B:63:0x016f, B:83:0x0205, B:98:0x0229), top: B:258:0x000c, inners: #1, #6, #9 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x0359  */
    /* JADX WARN: Code duplicated, block: B:153:0x0362 A[Catch: all -> 0x00c9, TryCatch #4 {all -> 0x00c9, blocks: (B:207:0x0481, B:35:0x00c5, B:39:0x00ce, B:50:0x00fa, B:72:0x01e3, B:89:0x0212, B:91:0x0218, B:92:0x021a, B:94:0x021e, B:95:0x0220, B:96:0x0225, B:114:0x0254, B:116:0x0270, B:118:0x0276, B:120:0x027f, B:121:0x0287, B:123:0x02b6, B:124:0x02cb, B:126:0x02d9, B:128:0x02e7, B:129:0x02f8, B:149:0x0355, B:153:0x0362, B:156:0x036c, B:159:0x0376, B:161:0x0395, B:163:0x03a2, B:166:0x03aa, B:170:0x03b7, B:174:0x03bf, B:176:0x03c5, B:180:0x03cd, B:193:0x03fe, B:195:0x0416, B:196:0x041c, B:198:0x042c, B:200:0x043d, B:206:0x047a, B:210:0x0490, B:212:0x0497, B:214:0x049e, B:216:0x04a5, B:219:0x04af, B:221:0x04b6, B:227:0x04c9, B:229:0x04d0, B:231:0x04d7, B:233:0x04de, B:225:0x04c1, B:199:0x0435, B:202:0x046d, B:204:0x0472, B:190:0x03e3, B:187:0x03db, B:131:0x02fe, B:139:0x031f, B:142:0x0327, B:144:0x032b, B:146:0x033f, B:148:0x0343, B:134:0x030a, B:137:0x0315, B:107:0x023a, B:109:0x0248, B:111:0x024e, B:102:0x0230, B:87:0x020d, B:71:0x01e0, B:46:0x00ec, B:234:0x04e4, B:55:0x0132, B:57:0x0138, B:59:0x014c, B:63:0x016f, B:83:0x0205, B:98:0x0229), top: B:258:0x000c, inners: #1, #6, #9 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x0366  */
    /* JADX WARN: Code duplicated, block: B:156:0x036c A[Catch: all -> 0x00c9, TryCatch #4 {all -> 0x00c9, blocks: (B:207:0x0481, B:35:0x00c5, B:39:0x00ce, B:50:0x00fa, B:72:0x01e3, B:89:0x0212, B:91:0x0218, B:92:0x021a, B:94:0x021e, B:95:0x0220, B:96:0x0225, B:114:0x0254, B:116:0x0270, B:118:0x0276, B:120:0x027f, B:121:0x0287, B:123:0x02b6, B:124:0x02cb, B:126:0x02d9, B:128:0x02e7, B:129:0x02f8, B:149:0x0355, B:153:0x0362, B:156:0x036c, B:159:0x0376, B:161:0x0395, B:163:0x03a2, B:166:0x03aa, B:170:0x03b7, B:174:0x03bf, B:176:0x03c5, B:180:0x03cd, B:193:0x03fe, B:195:0x0416, B:196:0x041c, B:198:0x042c, B:200:0x043d, B:206:0x047a, B:210:0x0490, B:212:0x0497, B:214:0x049e, B:216:0x04a5, B:219:0x04af, B:221:0x04b6, B:227:0x04c9, B:229:0x04d0, B:231:0x04d7, B:233:0x04de, B:225:0x04c1, B:199:0x0435, B:202:0x046d, B:204:0x0472, B:190:0x03e3, B:187:0x03db, B:131:0x02fe, B:139:0x031f, B:142:0x0327, B:144:0x032b, B:146:0x033f, B:148:0x0343, B:134:0x030a, B:137:0x0315, B:107:0x023a, B:109:0x0248, B:111:0x024e, B:102:0x0230, B:87:0x020d, B:71:0x01e0, B:46:0x00ec, B:234:0x04e4, B:55:0x0132, B:57:0x0138, B:59:0x014c, B:63:0x016f, B:83:0x0205, B:98:0x0229), top: B:258:0x000c, inners: #1, #6, #9 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x0370  */
    /* JADX WARN: Code duplicated, block: B:159:0x0376 A[Catch: all -> 0x00c9, TryCatch #4 {all -> 0x00c9, blocks: (B:207:0x0481, B:35:0x00c5, B:39:0x00ce, B:50:0x00fa, B:72:0x01e3, B:89:0x0212, B:91:0x0218, B:92:0x021a, B:94:0x021e, B:95:0x0220, B:96:0x0225, B:114:0x0254, B:116:0x0270, B:118:0x0276, B:120:0x027f, B:121:0x0287, B:123:0x02b6, B:124:0x02cb, B:126:0x02d9, B:128:0x02e7, B:129:0x02f8, B:149:0x0355, B:153:0x0362, B:156:0x036c, B:159:0x0376, B:161:0x0395, B:163:0x03a2, B:166:0x03aa, B:170:0x03b7, B:174:0x03bf, B:176:0x03c5, B:180:0x03cd, B:193:0x03fe, B:195:0x0416, B:196:0x041c, B:198:0x042c, B:200:0x043d, B:206:0x047a, B:210:0x0490, B:212:0x0497, B:214:0x049e, B:216:0x04a5, B:219:0x04af, B:221:0x04b6, B:227:0x04c9, B:229:0x04d0, B:231:0x04d7, B:233:0x04de, B:225:0x04c1, B:199:0x0435, B:202:0x046d, B:204:0x0472, B:190:0x03e3, B:187:0x03db, B:131:0x02fe, B:139:0x031f, B:142:0x0327, B:144:0x032b, B:146:0x033f, B:148:0x0343, B:134:0x030a, B:137:0x0315, B:107:0x023a, B:109:0x0248, B:111:0x024e, B:102:0x0230, B:87:0x020d, B:71:0x01e0, B:46:0x00ec, B:234:0x04e4, B:55:0x0132, B:57:0x0138, B:59:0x014c, B:63:0x016f, B:83:0x0205, B:98:0x0229), top: B:258:0x000c, inners: #1, #6, #9 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x0395 A[Catch: all -> 0x00c9, TryCatch #4 {all -> 0x00c9, blocks: (B:207:0x0481, B:35:0x00c5, B:39:0x00ce, B:50:0x00fa, B:72:0x01e3, B:89:0x0212, B:91:0x0218, B:92:0x021a, B:94:0x021e, B:95:0x0220, B:96:0x0225, B:114:0x0254, B:116:0x0270, B:118:0x0276, B:120:0x027f, B:121:0x0287, B:123:0x02b6, B:124:0x02cb, B:126:0x02d9, B:128:0x02e7, B:129:0x02f8, B:149:0x0355, B:153:0x0362, B:156:0x036c, B:159:0x0376, B:161:0x0395, B:163:0x03a2, B:166:0x03aa, B:170:0x03b7, B:174:0x03bf, B:176:0x03c5, B:180:0x03cd, B:193:0x03fe, B:195:0x0416, B:196:0x041c, B:198:0x042c, B:200:0x043d, B:206:0x047a, B:210:0x0490, B:212:0x0497, B:214:0x049e, B:216:0x04a5, B:219:0x04af, B:221:0x04b6, B:227:0x04c9, B:229:0x04d0, B:231:0x04d7, B:233:0x04de, B:225:0x04c1, B:199:0x0435, B:202:0x046d, B:204:0x0472, B:190:0x03e3, B:187:0x03db, B:131:0x02fe, B:139:0x031f, B:142:0x0327, B:144:0x032b, B:146:0x033f, B:148:0x0343, B:134:0x030a, B:137:0x0315, B:107:0x023a, B:109:0x0248, B:111:0x024e, B:102:0x0230, B:87:0x020d, B:71:0x01e0, B:46:0x00ec, B:234:0x04e4, B:55:0x0132, B:57:0x0138, B:59:0x014c, B:63:0x016f, B:83:0x0205, B:98:0x0229), top: B:258:0x000c, inners: #1, #6, #9 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x03a2 A[Catch: all -> 0x00c9, TryCatch #4 {all -> 0x00c9, blocks: (B:207:0x0481, B:35:0x00c5, B:39:0x00ce, B:50:0x00fa, B:72:0x01e3, B:89:0x0212, B:91:0x0218, B:92:0x021a, B:94:0x021e, B:95:0x0220, B:96:0x0225, B:114:0x0254, B:116:0x0270, B:118:0x0276, B:120:0x027f, B:121:0x0287, B:123:0x02b6, B:124:0x02cb, B:126:0x02d9, B:128:0x02e7, B:129:0x02f8, B:149:0x0355, B:153:0x0362, B:156:0x036c, B:159:0x0376, B:161:0x0395, B:163:0x03a2, B:166:0x03aa, B:170:0x03b7, B:174:0x03bf, B:176:0x03c5, B:180:0x03cd, B:193:0x03fe, B:195:0x0416, B:196:0x041c, B:198:0x042c, B:200:0x043d, B:206:0x047a, B:210:0x0490, B:212:0x0497, B:214:0x049e, B:216:0x04a5, B:219:0x04af, B:221:0x04b6, B:227:0x04c9, B:229:0x04d0, B:231:0x04d7, B:233:0x04de, B:225:0x04c1, B:199:0x0435, B:202:0x046d, B:204:0x0472, B:190:0x03e3, B:187:0x03db, B:131:0x02fe, B:139:0x031f, B:142:0x0327, B:144:0x032b, B:146:0x033f, B:148:0x0343, B:134:0x030a, B:137:0x0315, B:107:0x023a, B:109:0x0248, B:111:0x024e, B:102:0x0230, B:87:0x020d, B:71:0x01e0, B:46:0x00ec, B:234:0x04e4, B:55:0x0132, B:57:0x0138, B:59:0x014c, B:63:0x016f, B:83:0x0205, B:98:0x0229), top: B:258:0x000c, inners: #1, #6, #9 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:166:0x03aa A[Catch: all -> 0x00c9, TryCatch #4 {all -> 0x00c9, blocks: (B:207:0x0481, B:35:0x00c5, B:39:0x00ce, B:50:0x00fa, B:72:0x01e3, B:89:0x0212, B:91:0x0218, B:92:0x021a, B:94:0x021e, B:95:0x0220, B:96:0x0225, B:114:0x0254, B:116:0x0270, B:118:0x0276, B:120:0x027f, B:121:0x0287, B:123:0x02b6, B:124:0x02cb, B:126:0x02d9, B:128:0x02e7, B:129:0x02f8, B:149:0x0355, B:153:0x0362, B:156:0x036c, B:159:0x0376, B:161:0x0395, B:163:0x03a2, B:166:0x03aa, B:170:0x03b7, B:174:0x03bf, B:176:0x03c5, B:180:0x03cd, B:193:0x03fe, B:195:0x0416, B:196:0x041c, B:198:0x042c, B:200:0x043d, B:206:0x047a, B:210:0x0490, B:212:0x0497, B:214:0x049e, B:216:0x04a5, B:219:0x04af, B:221:0x04b6, B:227:0x04c9, B:229:0x04d0, B:231:0x04d7, B:233:0x04de, B:225:0x04c1, B:199:0x0435, B:202:0x046d, B:204:0x0472, B:190:0x03e3, B:187:0x03db, B:131:0x02fe, B:139:0x031f, B:142:0x0327, B:144:0x032b, B:146:0x033f, B:148:0x0343, B:134:0x030a, B:137:0x0315, B:107:0x023a, B:109:0x0248, B:111:0x024e, B:102:0x0230, B:87:0x020d, B:71:0x01e0, B:46:0x00ec, B:234:0x04e4, B:55:0x0132, B:57:0x0138, B:59:0x014c, B:63:0x016f, B:83:0x0205, B:98:0x0229), top: B:258:0x000c, inners: #1, #6, #9 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:176:0x03c5 A[Catch: all -> 0x00c9, Exception -> 0x03d5, TRY_LEAVE, TryCatch #4 {all -> 0x00c9, blocks: (B:207:0x0481, B:35:0x00c5, B:39:0x00ce, B:50:0x00fa, B:72:0x01e3, B:89:0x0212, B:91:0x0218, B:92:0x021a, B:94:0x021e, B:95:0x0220, B:96:0x0225, B:114:0x0254, B:116:0x0270, B:118:0x0276, B:120:0x027f, B:121:0x0287, B:123:0x02b6, B:124:0x02cb, B:126:0x02d9, B:128:0x02e7, B:129:0x02f8, B:149:0x0355, B:153:0x0362, B:156:0x036c, B:159:0x0376, B:161:0x0395, B:163:0x03a2, B:166:0x03aa, B:170:0x03b7, B:174:0x03bf, B:176:0x03c5, B:180:0x03cd, B:193:0x03fe, B:195:0x0416, B:196:0x041c, B:198:0x042c, B:200:0x043d, B:206:0x047a, B:210:0x0490, B:212:0x0497, B:214:0x049e, B:216:0x04a5, B:219:0x04af, B:221:0x04b6, B:227:0x04c9, B:229:0x04d0, B:231:0x04d7, B:233:0x04de, B:225:0x04c1, B:199:0x0435, B:202:0x046d, B:204:0x0472, B:190:0x03e3, B:187:0x03db, B:131:0x02fe, B:139:0x031f, B:142:0x0327, B:144:0x032b, B:146:0x033f, B:148:0x0343, B:134:0x030a, B:137:0x0315, B:107:0x023a, B:109:0x0248, B:111:0x024e, B:102:0x0230, B:87:0x020d, B:71:0x01e0, B:46:0x00ec, B:234:0x04e4, B:55:0x0132, B:57:0x0138, B:59:0x014c, B:63:0x016f, B:83:0x0205, B:98:0x0229), top: B:258:0x000c, inners: #1, #6, #9 }] */
    /* JADX WARN: Code duplicated, block: B:190:0x03e3 A[Catch: all -> 0x00c9, LOOP:1: B:172:0x03bc->B:190:0x03e3, LOOP_END, TryCatch #4 {all -> 0x00c9, blocks: (B:207:0x0481, B:35:0x00c5, B:39:0x00ce, B:50:0x00fa, B:72:0x01e3, B:89:0x0212, B:91:0x0218, B:92:0x021a, B:94:0x021e, B:95:0x0220, B:96:0x0225, B:114:0x0254, B:116:0x0270, B:118:0x0276, B:120:0x027f, B:121:0x0287, B:123:0x02b6, B:124:0x02cb, B:126:0x02d9, B:128:0x02e7, B:129:0x02f8, B:149:0x0355, B:153:0x0362, B:156:0x036c, B:159:0x0376, B:161:0x0395, B:163:0x03a2, B:166:0x03aa, B:170:0x03b7, B:174:0x03bf, B:176:0x03c5, B:180:0x03cd, B:193:0x03fe, B:195:0x0416, B:196:0x041c, B:198:0x042c, B:200:0x043d, B:206:0x047a, B:210:0x0490, B:212:0x0497, B:214:0x049e, B:216:0x04a5, B:219:0x04af, B:221:0x04b6, B:227:0x04c9, B:229:0x04d0, B:231:0x04d7, B:233:0x04de, B:225:0x04c1, B:199:0x0435, B:202:0x046d, B:204:0x0472, B:190:0x03e3, B:187:0x03db, B:131:0x02fe, B:139:0x031f, B:142:0x0327, B:144:0x032b, B:146:0x033f, B:148:0x0343, B:134:0x030a, B:137:0x0315, B:107:0x023a, B:109:0x0248, B:111:0x024e, B:102:0x0230, B:87:0x020d, B:71:0x01e0, B:46:0x00ec, B:234:0x04e4, B:55:0x0132, B:57:0x0138, B:59:0x014c, B:63:0x016f, B:83:0x0205, B:98:0x0229), top: B:258:0x000c, inners: #1, #6, #9 }] */
    /* JADX WARN: Code duplicated, block: B:193:0x03fe A[Catch: all -> 0x00c9, TryCatch #4 {all -> 0x00c9, blocks: (B:207:0x0481, B:35:0x00c5, B:39:0x00ce, B:50:0x00fa, B:72:0x01e3, B:89:0x0212, B:91:0x0218, B:92:0x021a, B:94:0x021e, B:95:0x0220, B:96:0x0225, B:114:0x0254, B:116:0x0270, B:118:0x0276, B:120:0x027f, B:121:0x0287, B:123:0x02b6, B:124:0x02cb, B:126:0x02d9, B:128:0x02e7, B:129:0x02f8, B:149:0x0355, B:153:0x0362, B:156:0x036c, B:159:0x0376, B:161:0x0395, B:163:0x03a2, B:166:0x03aa, B:170:0x03b7, B:174:0x03bf, B:176:0x03c5, B:180:0x03cd, B:193:0x03fe, B:195:0x0416, B:196:0x041c, B:198:0x042c, B:200:0x043d, B:206:0x047a, B:210:0x0490, B:212:0x0497, B:214:0x049e, B:216:0x04a5, B:219:0x04af, B:221:0x04b6, B:227:0x04c9, B:229:0x04d0, B:231:0x04d7, B:233:0x04de, B:225:0x04c1, B:199:0x0435, B:202:0x046d, B:204:0x0472, B:190:0x03e3, B:187:0x03db, B:131:0x02fe, B:139:0x031f, B:142:0x0327, B:144:0x032b, B:146:0x033f, B:148:0x0343, B:134:0x030a, B:137:0x0315, B:107:0x023a, B:109:0x0248, B:111:0x024e, B:102:0x0230, B:87:0x020d, B:71:0x01e0, B:46:0x00ec, B:234:0x04e4, B:55:0x0132, B:57:0x0138, B:59:0x014c, B:63:0x016f, B:83:0x0205, B:98:0x0229), top: B:258:0x000c, inners: #1, #6, #9 }] */
    /* JADX WARN: Code duplicated, block: B:195:0x0416 A[Catch: all -> 0x00c9, TryCatch #4 {all -> 0x00c9, blocks: (B:207:0x0481, B:35:0x00c5, B:39:0x00ce, B:50:0x00fa, B:72:0x01e3, B:89:0x0212, B:91:0x0218, B:92:0x021a, B:94:0x021e, B:95:0x0220, B:96:0x0225, B:114:0x0254, B:116:0x0270, B:118:0x0276, B:120:0x027f, B:121:0x0287, B:123:0x02b6, B:124:0x02cb, B:126:0x02d9, B:128:0x02e7, B:129:0x02f8, B:149:0x0355, B:153:0x0362, B:156:0x036c, B:159:0x0376, B:161:0x0395, B:163:0x03a2, B:166:0x03aa, B:170:0x03b7, B:174:0x03bf, B:176:0x03c5, B:180:0x03cd, B:193:0x03fe, B:195:0x0416, B:196:0x041c, B:198:0x042c, B:200:0x043d, B:206:0x047a, B:210:0x0490, B:212:0x0497, B:214:0x049e, B:216:0x04a5, B:219:0x04af, B:221:0x04b6, B:227:0x04c9, B:229:0x04d0, B:231:0x04d7, B:233:0x04de, B:225:0x04c1, B:199:0x0435, B:202:0x046d, B:204:0x0472, B:190:0x03e3, B:187:0x03db, B:131:0x02fe, B:139:0x031f, B:142:0x0327, B:144:0x032b, B:146:0x033f, B:148:0x0343, B:134:0x030a, B:137:0x0315, B:107:0x023a, B:109:0x0248, B:111:0x024e, B:102:0x0230, B:87:0x020d, B:71:0x01e0, B:46:0x00ec, B:234:0x04e4, B:55:0x0132, B:57:0x0138, B:59:0x014c, B:63:0x016f, B:83:0x0205, B:98:0x0229), top: B:258:0x000c, inners: #1, #6, #9 }] */
    /* JADX WARN: Code duplicated, block: B:198:0x042c A[Catch: all -> 0x00c9, TryCatch #4 {all -> 0x00c9, blocks: (B:207:0x0481, B:35:0x00c5, B:39:0x00ce, B:50:0x00fa, B:72:0x01e3, B:89:0x0212, B:91:0x0218, B:92:0x021a, B:94:0x021e, B:95:0x0220, B:96:0x0225, B:114:0x0254, B:116:0x0270, B:118:0x0276, B:120:0x027f, B:121:0x0287, B:123:0x02b6, B:124:0x02cb, B:126:0x02d9, B:128:0x02e7, B:129:0x02f8, B:149:0x0355, B:153:0x0362, B:156:0x036c, B:159:0x0376, B:161:0x0395, B:163:0x03a2, B:166:0x03aa, B:170:0x03b7, B:174:0x03bf, B:176:0x03c5, B:180:0x03cd, B:193:0x03fe, B:195:0x0416, B:196:0x041c, B:198:0x042c, B:200:0x043d, B:206:0x047a, B:210:0x0490, B:212:0x0497, B:214:0x049e, B:216:0x04a5, B:219:0x04af, B:221:0x04b6, B:227:0x04c9, B:229:0x04d0, B:231:0x04d7, B:233:0x04de, B:225:0x04c1, B:199:0x0435, B:202:0x046d, B:204:0x0472, B:190:0x03e3, B:187:0x03db, B:131:0x02fe, B:139:0x031f, B:142:0x0327, B:144:0x032b, B:146:0x033f, B:148:0x0343, B:134:0x030a, B:137:0x0315, B:107:0x023a, B:109:0x0248, B:111:0x024e, B:102:0x0230, B:87:0x020d, B:71:0x01e0, B:46:0x00ec, B:234:0x04e4, B:55:0x0132, B:57:0x0138, B:59:0x014c, B:63:0x016f, B:83:0x0205, B:98:0x0229), top: B:258:0x000c, inners: #1, #6, #9 }] */
    /* JADX WARN: Code duplicated, block: B:199:0x0435 A[Catch: all -> 0x00c9, TryCatch #4 {all -> 0x00c9, blocks: (B:207:0x0481, B:35:0x00c5, B:39:0x00ce, B:50:0x00fa, B:72:0x01e3, B:89:0x0212, B:91:0x0218, B:92:0x021a, B:94:0x021e, B:95:0x0220, B:96:0x0225, B:114:0x0254, B:116:0x0270, B:118:0x0276, B:120:0x027f, B:121:0x0287, B:123:0x02b6, B:124:0x02cb, B:126:0x02d9, B:128:0x02e7, B:129:0x02f8, B:149:0x0355, B:153:0x0362, B:156:0x036c, B:159:0x0376, B:161:0x0395, B:163:0x03a2, B:166:0x03aa, B:170:0x03b7, B:174:0x03bf, B:176:0x03c5, B:180:0x03cd, B:193:0x03fe, B:195:0x0416, B:196:0x041c, B:198:0x042c, B:200:0x043d, B:206:0x047a, B:210:0x0490, B:212:0x0497, B:214:0x049e, B:216:0x04a5, B:219:0x04af, B:221:0x04b6, B:227:0x04c9, B:229:0x04d0, B:231:0x04d7, B:233:0x04de, B:225:0x04c1, B:199:0x0435, B:202:0x046d, B:204:0x0472, B:190:0x03e3, B:187:0x03db, B:131:0x02fe, B:139:0x031f, B:142:0x0327, B:144:0x032b, B:146:0x033f, B:148:0x0343, B:134:0x030a, B:137:0x0315, B:107:0x023a, B:109:0x0248, B:111:0x024e, B:102:0x0230, B:87:0x020d, B:71:0x01e0, B:46:0x00ec, B:234:0x04e4, B:55:0x0132, B:57:0x0138, B:59:0x014c, B:63:0x016f, B:83:0x0205, B:98:0x0229), top: B:258:0x000c, inners: #1, #6, #9 }] */
    /* JADX WARN: Code duplicated, block: B:202:0x046d A[Catch: all -> 0x00c9, TryCatch #4 {all -> 0x00c9, blocks: (B:207:0x0481, B:35:0x00c5, B:39:0x00ce, B:50:0x00fa, B:72:0x01e3, B:89:0x0212, B:91:0x0218, B:92:0x021a, B:94:0x021e, B:95:0x0220, B:96:0x0225, B:114:0x0254, B:116:0x0270, B:118:0x0276, B:120:0x027f, B:121:0x0287, B:123:0x02b6, B:124:0x02cb, B:126:0x02d9, B:128:0x02e7, B:129:0x02f8, B:149:0x0355, B:153:0x0362, B:156:0x036c, B:159:0x0376, B:161:0x0395, B:163:0x03a2, B:166:0x03aa, B:170:0x03b7, B:174:0x03bf, B:176:0x03c5, B:180:0x03cd, B:193:0x03fe, B:195:0x0416, B:196:0x041c, B:198:0x042c, B:200:0x043d, B:206:0x047a, B:210:0x0490, B:212:0x0497, B:214:0x049e, B:216:0x04a5, B:219:0x04af, B:221:0x04b6, B:227:0x04c9, B:229:0x04d0, B:231:0x04d7, B:233:0x04de, B:225:0x04c1, B:199:0x0435, B:202:0x046d, B:204:0x0472, B:190:0x03e3, B:187:0x03db, B:131:0x02fe, B:139:0x031f, B:142:0x0327, B:144:0x032b, B:146:0x033f, B:148:0x0343, B:134:0x030a, B:137:0x0315, B:107:0x023a, B:109:0x0248, B:111:0x024e, B:102:0x0230, B:87:0x020d, B:71:0x01e0, B:46:0x00ec, B:234:0x04e4, B:55:0x0132, B:57:0x0138, B:59:0x014c, B:63:0x016f, B:83:0x0205, B:98:0x0229), top: B:258:0x000c, inners: #1, #6, #9 }] */
    /* JADX WARN: Code duplicated, block: B:204:0x0472 A[Catch: all -> 0x00c9, TryCatch #4 {all -> 0x00c9, blocks: (B:207:0x0481, B:35:0x00c5, B:39:0x00ce, B:50:0x00fa, B:72:0x01e3, B:89:0x0212, B:91:0x0218, B:92:0x021a, B:94:0x021e, B:95:0x0220, B:96:0x0225, B:114:0x0254, B:116:0x0270, B:118:0x0276, B:120:0x027f, B:121:0x0287, B:123:0x02b6, B:124:0x02cb, B:126:0x02d9, B:128:0x02e7, B:129:0x02f8, B:149:0x0355, B:153:0x0362, B:156:0x036c, B:159:0x0376, B:161:0x0395, B:163:0x03a2, B:166:0x03aa, B:170:0x03b7, B:174:0x03bf, B:176:0x03c5, B:180:0x03cd, B:193:0x03fe, B:195:0x0416, B:196:0x041c, B:198:0x042c, B:200:0x043d, B:206:0x047a, B:210:0x0490, B:212:0x0497, B:214:0x049e, B:216:0x04a5, B:219:0x04af, B:221:0x04b6, B:227:0x04c9, B:229:0x04d0, B:231:0x04d7, B:233:0x04de, B:225:0x04c1, B:199:0x0435, B:202:0x046d, B:204:0x0472, B:190:0x03e3, B:187:0x03db, B:131:0x02fe, B:139:0x031f, B:142:0x0327, B:144:0x032b, B:146:0x033f, B:148:0x0343, B:134:0x030a, B:137:0x0315, B:107:0x023a, B:109:0x0248, B:111:0x024e, B:102:0x0230, B:87:0x020d, B:71:0x01e0, B:46:0x00ec, B:234:0x04e4, B:55:0x0132, B:57:0x0138, B:59:0x014c, B:63:0x016f, B:83:0x0205, B:98:0x0229), top: B:258:0x000c, inners: #1, #6, #9 }] */
    /* JADX WARN: Code duplicated, block: B:243:0x04fa A[Catch: all -> 0x04f3, TRY_ENTER, TryCatch #2 {, blocks: (B:236:0x04ed, B:237:0x04ef, B:244:0x04fd, B:243:0x04fa, B:248:0x0502, B:249:0x0507, B:241:0x04f5), top: B:255:0x0008, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:256:0x01f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:0x03bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x0205 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x0229 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:0x047a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:0x03f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x03e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:81:0x0202  */
    /* JADX WARN: Code duplicated, block: B:84:0x0209 A[PHI: r1
      0x0209: PHI (r1v19 java.lang.String) = (r1v8 java.lang.String), (r1v10 java.lang.String) binds: [B:82:0x0203, B:83:0x0205] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:89:0x0212 A[Catch: all -> 0x00c9, TryCatch #4 {all -> 0x00c9, blocks: (B:207:0x0481, B:35:0x00c5, B:39:0x00ce, B:50:0x00fa, B:72:0x01e3, B:89:0x0212, B:91:0x0218, B:92:0x021a, B:94:0x021e, B:95:0x0220, B:96:0x0225, B:114:0x0254, B:116:0x0270, B:118:0x0276, B:120:0x027f, B:121:0x0287, B:123:0x02b6, B:124:0x02cb, B:126:0x02d9, B:128:0x02e7, B:129:0x02f8, B:149:0x0355, B:153:0x0362, B:156:0x036c, B:159:0x0376, B:161:0x0395, B:163:0x03a2, B:166:0x03aa, B:170:0x03b7, B:174:0x03bf, B:176:0x03c5, B:180:0x03cd, B:193:0x03fe, B:195:0x0416, B:196:0x041c, B:198:0x042c, B:200:0x043d, B:206:0x047a, B:210:0x0490, B:212:0x0497, B:214:0x049e, B:216:0x04a5, B:219:0x04af, B:221:0x04b6, B:227:0x04c9, B:229:0x04d0, B:231:0x04d7, B:233:0x04de, B:225:0x04c1, B:199:0x0435, B:202:0x046d, B:204:0x0472, B:190:0x03e3, B:187:0x03db, B:131:0x02fe, B:139:0x031f, B:142:0x0327, B:144:0x032b, B:146:0x033f, B:148:0x0343, B:134:0x030a, B:137:0x0315, B:107:0x023a, B:109:0x0248, B:111:0x024e, B:102:0x0230, B:87:0x020d, B:71:0x01e0, B:46:0x00ec, B:234:0x04e4, B:55:0x0132, B:57:0x0138, B:59:0x014c, B:63:0x016f, B:83:0x0205, B:98:0x0229), top: B:258:0x000c, inners: #1, #6, #9 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0218 A[Catch: all -> 0x00c9, TryCatch #4 {all -> 0x00c9, blocks: (B:207:0x0481, B:35:0x00c5, B:39:0x00ce, B:50:0x00fa, B:72:0x01e3, B:89:0x0212, B:91:0x0218, B:92:0x021a, B:94:0x021e, B:95:0x0220, B:96:0x0225, B:114:0x0254, B:116:0x0270, B:118:0x0276, B:120:0x027f, B:121:0x0287, B:123:0x02b6, B:124:0x02cb, B:126:0x02d9, B:128:0x02e7, B:129:0x02f8, B:149:0x0355, B:153:0x0362, B:156:0x036c, B:159:0x0376, B:161:0x0395, B:163:0x03a2, B:166:0x03aa, B:170:0x03b7, B:174:0x03bf, B:176:0x03c5, B:180:0x03cd, B:193:0x03fe, B:195:0x0416, B:196:0x041c, B:198:0x042c, B:200:0x043d, B:206:0x047a, B:210:0x0490, B:212:0x0497, B:214:0x049e, B:216:0x04a5, B:219:0x04af, B:221:0x04b6, B:227:0x04c9, B:229:0x04d0, B:231:0x04d7, B:233:0x04de, B:225:0x04c1, B:199:0x0435, B:202:0x046d, B:204:0x0472, B:190:0x03e3, B:187:0x03db, B:131:0x02fe, B:139:0x031f, B:142:0x0327, B:144:0x032b, B:146:0x033f, B:148:0x0343, B:134:0x030a, B:137:0x0315, B:107:0x023a, B:109:0x0248, B:111:0x024e, B:102:0x0230, B:87:0x020d, B:71:0x01e0, B:46:0x00ec, B:234:0x04e4, B:55:0x0132, B:57:0x0138, B:59:0x014c, B:63:0x016f, B:83:0x0205, B:98:0x0229), top: B:258:0x000c, inners: #1, #6, #9 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x021e A[Catch: all -> 0x00c9, TryCatch #4 {all -> 0x00c9, blocks: (B:207:0x0481, B:35:0x00c5, B:39:0x00ce, B:50:0x00fa, B:72:0x01e3, B:89:0x0212, B:91:0x0218, B:92:0x021a, B:94:0x021e, B:95:0x0220, B:96:0x0225, B:114:0x0254, B:116:0x0270, B:118:0x0276, B:120:0x027f, B:121:0x0287, B:123:0x02b6, B:124:0x02cb, B:126:0x02d9, B:128:0x02e7, B:129:0x02f8, B:149:0x0355, B:153:0x0362, B:156:0x036c, B:159:0x0376, B:161:0x0395, B:163:0x03a2, B:166:0x03aa, B:170:0x03b7, B:174:0x03bf, B:176:0x03c5, B:180:0x03cd, B:193:0x03fe, B:195:0x0416, B:196:0x041c, B:198:0x042c, B:200:0x043d, B:206:0x047a, B:210:0x0490, B:212:0x0497, B:214:0x049e, B:216:0x04a5, B:219:0x04af, B:221:0x04b6, B:227:0x04c9, B:229:0x04d0, B:231:0x04d7, B:233:0x04de, B:225:0x04c1, B:199:0x0435, B:202:0x046d, B:204:0x0472, B:190:0x03e3, B:187:0x03db, B:131:0x02fe, B:139:0x031f, B:142:0x0327, B:144:0x032b, B:146:0x033f, B:148:0x0343, B:134:0x030a, B:137:0x0315, B:107:0x023a, B:109:0x0248, B:111:0x024e, B:102:0x0230, B:87:0x020d, B:71:0x01e0, B:46:0x00ec, B:234:0x04e4, B:55:0x0132, B:57:0x0138, B:59:0x014c, B:63:0x016f, B:83:0x0205, B:98:0x0229), top: B:258:0x000c, inners: #1, #6, #9 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:114:0x0254, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:128:0x02e7, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:159:0x0376, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:190:0x03e3, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:193:0x03fe, please report this as an issue */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean] */
    public static void s(String str, boolean z2, boolean z3) {
        Object obj;
        ConditionVariable conditionVariable;
        int i2;
        File[] fileArr;
        int i3;
        ?? r1;
        String path;
        boolean[] zArrP0;
        boolean z4;
        boolean z5;
        String strN0;
        char c2;
        ICrashClient iCrashClient;
        File fileOnBeforeUploadLog;
        File file;
        int i4;
        d dVar;
        String str2;
        long j2;
        int i5;
        int i6;
        boolean zM;
        String str3;
        String name;
        String str4;
        boolean z6;
        String name2;
        int i7;
        boolean z7;
        boolean zB;
        byte[] bArrC;
        String[] strArrSplit;
        File file2;
        l7.a.d("crashsdk uploading logs");
        Object obj2 = n;
        synchronized (obj2) {
            try {
                try {
                    if (xs1.f.m(str)) {
                        String strF = g.f();
                        File file3 = new File(strF);
                        if (file3.exists()) {
                            File[] fileArrListFiles = file3.listFiles();
                            if (fileArrListFiles == null) {
                                l7.a.e("List folder failed: " + strF);
                            } else {
                                int length = fileArrListFiles.length;
                                int i8 = 0;
                                int i9 = 0;
                                int i10 = 0;
                                int i11 = 0;
                                int i12 = 0;
                                int i13 = 0;
                                int i14 = 0;
                                int i15 = 0;
                                int i16 = 0;
                                boolean z8 = false;
                                boolean z9 = false;
                                boolean z10 = false;
                                while (true) {
                                    if (i8 >= length) {
                                        obj = obj2;
                                        break;
                                    }
                                    File file4 = fileArrListFiles[i8];
                                    if (file4.isFile()) {
                                        String name3 = file4.getName();
                                        if (name3.endsWith(".tmp")) {
                                            if ((System.currentTimeMillis() - file4.lastModified()) / 1000 > 30) {
                                                l7.a.e("delete legacy tmp file: " + name3);
                                                i10++;
                                                xs1.f.i(file4);
                                            }
                                            obj = obj2;
                                            fileArr = fileArrListFiles;
                                            i3 = length;
                                        } else {
                                            obj = obj2;
                                            if (file4.length() != 0) {
                                                try {
                                                    if (z2) {
                                                        long jCurrentTimeMillis = (System.currentTimeMillis() - file4.lastModified()) / 1000;
                                                        boolean z11 = jCurrentTimeMillis < 0 || (jCurrentTimeMillis >= 2 && (jCurrentTimeMillis >= 5 || !file4.getName().endsWith(".log")));
                                                        Locale locale = Locale.US;
                                                        String name4 = file4.getName();
                                                        fileArr = fileArrListFiles;
                                                        StringBuilder sb = new StringBuilder();
                                                        i3 = length;
                                                        sb.append("file: ");
                                                        sb.append(name4);
                                                        sb.append(", modify interval: ");
                                                        sb.append(jCurrentTimeMillis);
                                                        sb.append(" s, safe upload: ");
                                                        sb.append(z11);
                                                        l7.a.b(sb.toString());
                                                        if (!z11) {
                                                            i11++;
                                                        }
                                                    } else {
                                                        fileArr = fileArrListFiles;
                                                        i3 = length;
                                                    }
                                                    if (!g.a.mRenameFileToDefaultName) {
                                                        file2 = file4;
                                                        if (file2 != file4) {
                                                            i15++;
                                                        }
                                                        file4 = file2;
                                                        r1 = 0;
                                                        path = file4.getPath();
                                                        zArrP0 = p0(path);
                                                        z4 = zArrP0[r1];
                                                        z5 = zArrP0[1];
                                                        if (z4) {
                                                            strN0 = n0(path);
                                                        } else {
                                                            strN0 = path;
                                                        }
                                                        if (z5) {
                                                            c2 = 0;
                                                            if (path != strN0) {
                                                                if (zArrP0[c2]) {
                                                                    i14++;
                                                                }
                                                                if (zArrP0[1]) {
                                                                    i12++;
                                                                }
                                                                file4 = new File(strN0);
                                                            }
                                                            iCrashClient = ws1.d.a;
                                                            if (iCrashClient != null) {
                                                                fileOnBeforeUploadLog = iCrashClient.onBeforeUploadLog(file4);
                                                            } else {
                                                                fileOnBeforeUploadLog = file4;
                                                            }
                                                            if (fileOnBeforeUploadLog == null) {
                                                                file = null;
                                                            } else {
                                                                if (file4 != fileOnBeforeUploadLog) {
                                                                    file4.delete();
                                                                }
                                                                file = fileOnBeforeUploadLog;
                                                            }
                                                            if (file != null) {
                                                                i4 = g.a.mLogMaxUploadBytesLimit;
                                                                if (i4 > 0) {
                                                                }
                                                                dVar = new d();
                                                                dVar.b = 0L;
                                                                dVar.a = System.currentTimeMillis();
                                                                str2 = g.e() + "bytes";
                                                                if (new File(str2).exists()) {
                                                                    r(str2, new xs1.d(451, new Object[]{str2, dVar}));
                                                                }
                                                                CustomInfo customInfo = g.a;
                                                                j2 = customInfo.mMaxUploadBytesPerDay;
                                                                i5 = customInfo.mMaxUploadBuiltinLogCountPerDay;
                                                                i6 = customInfo.mMaxUploadCustomLogCountPerDay;
                                                                if (j2 >= 0) {
                                                                    i8 = i8;
                                                                    if (dVar.b + file.length() > j2) {
                                                                        dVar.e = true;
                                                                        str3 = "Reach max upload bytes: " + j2;
                                                                    }
                                                                    l7.a.e(str3);
                                                                    if (dVar.e) {
                                                                        if (dVar.g) {
                                                                            if (dVar.f) {
                                                                                name = file.getName();
                                                                                if (name.startsWith(g.a.mAppId + "_")) {
                                                                                    strArrSplit = name.split("_", 10);
                                                                                    if (strArrSplit.length == 9) {
                                                                                        str4 = strArrSplit[1];
                                                                                    } else {
                                                                                        str4 = null;
                                                                                    }
                                                                                } else {
                                                                                    str4 = null;
                                                                                }
                                                                                if (str4 == null) {
                                                                                    z6 = false;
                                                                                } else {
                                                                                    z6 = false;
                                                                                }
                                                                                name2 = file.getName();
                                                                                i7 = 0;
                                                                                while (true) {
                                                                                    if (i7 < 2) {
                                                                                        z7 = false;
                                                                                        break;
                                                                                    }
                                                                                    bArrC = xs1.b.c(file);
                                                                                    if (bArrC != null) {
                                                                                    }
                                                                                    zB = false;
                                                                                    if (zB) {
                                                                                        z7 = true;
                                                                                        break;
                                                                                    }
                                                                                    l7.a.d("upload try again: " + name2);
                                                                                    i7++;
                                                                                }
                                                                                if (z7) {
                                                                                    l7.a.c("Uploaded log: " + file.getName(), (Exception) null);
                                                                                    if (z6) {
                                                                                        f.e(13, 1);
                                                                                    }
                                                                                    dVar.b += file.length();
                                                                                    if (R(file)) {
                                                                                        dVar.c++;
                                                                                    } else {
                                                                                        dVar.d++;
                                                                                    }
                                                                                    String str5 = g.e() + "bytes";
                                                                                    r(str5, new xs1.d(452, new Object[]{str5, dVar}));
                                                                                    file.delete();
                                                                                    i16 = 0;
                                                                                } else {
                                                                                    i16++;
                                                                                    if (z6) {
                                                                                        f.e(14, 1);
                                                                                    }
                                                                                }
                                                                                if (i16 >= 3) {
                                                                                    l7.a.c("Upload failed 3 times continuously, abort upload!", (Exception) null);
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                z10 = true;
                                                                            }
                                                                        } else {
                                                                            z9 = true;
                                                                        }
                                                                    } else {
                                                                        z8 = true;
                                                                    }
                                                                } else {
                                                                    i8 = i8;
                                                                }
                                                                if (xs1.f.m(g.a.mJavaCrashLogFileName)) {
                                                                    zM = true;
                                                                } else {
                                                                    zM = xs1.f.m(g.a.mUnexpCrashLogFileName);
                                                                }
                                                                if (!zM) {
                                                                    if (R(file)) {
                                                                        if (i5 >= 0) {
                                                                            dVar.g = true;
                                                                            str3 = "Reach max upload builtin log count: " + i5;
                                                                            l7.a.e(str3);
                                                                        }
                                                                    } else if (i6 >= 0) {
                                                                        dVar.f = true;
                                                                        str3 = "Reach max upload custom log count: " + i6;
                                                                        l7.a.e(str3);
                                                                    }
                                                                }
                                                                if (dVar.e) {
                                                                    if (dVar.g) {
                                                                        if (dVar.f) {
                                                                            name = file.getName();
                                                                            if (name.startsWith(g.a.mAppId + "_")) {
                                                                                strArrSplit = name.split("_", 10);
                                                                                if (strArrSplit.length == 9) {
                                                                                    str4 = strArrSplit[1];
                                                                                } else {
                                                                                    str4 = null;
                                                                                }
                                                                            } else {
                                                                                str4 = null;
                                                                            }
                                                                            if (str4 == null) {
                                                                                z6 = false;
                                                                            } else {
                                                                                z6 = false;
                                                                            }
                                                                            name2 = file.getName();
                                                                            i7 = 0;
                                                                            while (true) {
                                                                                if (i7 < 2) {
                                                                                    z7 = false;
                                                                                    break;
                                                                                }
                                                                                bArrC = xs1.b.c(file);
                                                                                if (bArrC != null) {
                                                                                }
                                                                                zB = false;
                                                                                if (zB) {
                                                                                    z7 = true;
                                                                                    break;
                                                                                }
                                                                                l7.a.d("upload try again: " + name2);
                                                                                i7++;
                                                                            }
                                                                            if (z7) {
                                                                                l7.a.c("Uploaded log: " + file.getName(), (Exception) null);
                                                                                if (z6) {
                                                                                    f.e(13, 1);
                                                                                }
                                                                                dVar.b += file.length();
                                                                                if (R(file)) {
                                                                                    dVar.c++;
                                                                                } else {
                                                                                    dVar.d++;
                                                                                }
                                                                                String str6 = g.e() + "bytes";
                                                                                r(str6, new xs1.d(452, new Object[]{str6, dVar}));
                                                                                file.delete();
                                                                                i16 = 0;
                                                                            } else {
                                                                                i16++;
                                                                                if (z6) {
                                                                                    f.e(14, 1);
                                                                                }
                                                                            }
                                                                            if (i16 >= 3) {
                                                                                l7.a.c("Upload failed 3 times continuously, abort upload!", (Exception) null);
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            z10 = true;
                                                                        }
                                                                    } else {
                                                                        z9 = true;
                                                                    }
                                                                } else {
                                                                    z8 = true;
                                                                }
                                                            } else {
                                                                l7.a.e("onBeforeUploadLog return null, skip upload: " + file4.getAbsolutePath());
                                                            }
                                                        } else {
                                                            strN0 = m(strN0);
                                                            c2 = 0;
                                                            if (path != strN0) {
                                                                if (zArrP0[c2]) {
                                                                    i14++;
                                                                }
                                                                if (zArrP0[1]) {
                                                                    i12++;
                                                                }
                                                                file4 = new File(strN0);
                                                            }
                                                            iCrashClient = ws1.d.a;
                                                            if (iCrashClient != null) {
                                                                fileOnBeforeUploadLog = iCrashClient.onBeforeUploadLog(file4);
                                                            } else {
                                                                fileOnBeforeUploadLog = file4;
                                                            }
                                                            if (fileOnBeforeUploadLog == null) {
                                                                file = null;
                                                            } else {
                                                                if (file4 != fileOnBeforeUploadLog) {
                                                                    file4.delete();
                                                                }
                                                                file = fileOnBeforeUploadLog;
                                                            }
                                                            if (file != null) {
                                                                i4 = g.a.mLogMaxUploadBytesLimit;
                                                                if (i4 > 0) {
                                                                }
                                                                dVar = new d();
                                                                dVar.b = 0L;
                                                                dVar.a = System.currentTimeMillis();
                                                                str2 = g.e() + "bytes";
                                                                if (new File(str2).exists()) {
                                                                    r(str2, new xs1.d(451, new Object[]{str2, dVar}));
                                                                }
                                                                CustomInfo customInfo2 = g.a;
                                                                j2 = customInfo2.mMaxUploadBytesPerDay;
                                                                i5 = customInfo2.mMaxUploadBuiltinLogCountPerDay;
                                                                i6 = customInfo2.mMaxUploadCustomLogCountPerDay;
                                                                if (j2 >= 0) {
                                                                    i8 = i8;
                                                                    if (dVar.b + file.length() > j2) {
                                                                        dVar.e = true;
                                                                        str3 = "Reach max upload bytes: " + j2;
                                                                    }
                                                                    l7.a.e(str3);
                                                                    if (dVar.e) {
                                                                        if (dVar.g) {
                                                                            if (dVar.f) {
                                                                                name = file.getName();
                                                                                if (name.startsWith(g.a.mAppId + "_")) {
                                                                                    strArrSplit = name.split("_", 10);
                                                                                    if (strArrSplit.length == 9) {
                                                                                        str4 = strArrSplit[1];
                                                                                    } else {
                                                                                        str4 = null;
                                                                                    }
                                                                                } else {
                                                                                    str4 = null;
                                                                                }
                                                                                if (str4 == null) {
                                                                                    z6 = false;
                                                                                } else {
                                                                                    z6 = false;
                                                                                }
                                                                                name2 = file.getName();
                                                                                i7 = 0;
                                                                                while (true) {
                                                                                    if (i7 < 2) {
                                                                                        z7 = false;
                                                                                        break;
                                                                                    }
                                                                                    bArrC = xs1.b.c(file);
                                                                                    if (bArrC != null) {
                                                                                    }
                                                                                    zB = false;
                                                                                    if (zB) {
                                                                                        z7 = true;
                                                                                        break;
                                                                                    }
                                                                                    l7.a.d("upload try again: " + name2);
                                                                                    i7++;
                                                                                }
                                                                                if (z7) {
                                                                                    l7.a.c("Uploaded log: " + file.getName(), (Exception) null);
                                                                                    if (z6) {
                                                                                        f.e(13, 1);
                                                                                    }
                                                                                    dVar.b += file.length();
                                                                                    if (R(file)) {
                                                                                        dVar.c++;
                                                                                    } else {
                                                                                        dVar.d++;
                                                                                    }
                                                                                    String str7 = g.e() + "bytes";
                                                                                    r(str7, new xs1.d(452, new Object[]{str7, dVar}));
                                                                                    file.delete();
                                                                                    i16 = 0;
                                                                                } else {
                                                                                    i16++;
                                                                                    if (z6) {
                                                                                        f.e(14, 1);
                                                                                    }
                                                                                }
                                                                                if (i16 >= 3) {
                                                                                    l7.a.c("Upload failed 3 times continuously, abort upload!", (Exception) null);
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                z10 = true;
                                                                            }
                                                                        } else {
                                                                            z9 = true;
                                                                        }
                                                                    } else {
                                                                        z8 = true;
                                                                    }
                                                                } else {
                                                                    i8 = i8;
                                                                }
                                                                if (xs1.f.m(g.a.mJavaCrashLogFileName)) {
                                                                    zM = true;
                                                                } else {
                                                                    zM = xs1.f.m(g.a.mUnexpCrashLogFileName);
                                                                }
                                                                if (!zM) {
                                                                    if (R(file)) {
                                                                        if (i5 >= 0) {
                                                                            dVar.g = true;
                                                                            str3 = "Reach max upload builtin log count: " + i5;
                                                                            l7.a.e(str3);
                                                                        }
                                                                    } else if (i6 >= 0) {
                                                                        dVar.f = true;
                                                                        str3 = "Reach max upload custom log count: " + i6;
                                                                        l7.a.e(str3);
                                                                    }
                                                                }
                                                                if (dVar.e) {
                                                                    if (dVar.g) {
                                                                        if (dVar.f) {
                                                                            name = file.getName();
                                                                            if (name.startsWith(g.a.mAppId + "_")) {
                                                                                strArrSplit = name.split("_", 10);
                                                                                if (strArrSplit.length == 9) {
                                                                                    str4 = strArrSplit[1];
                                                                                } else {
                                                                                    str4 = null;
                                                                                }
                                                                            } else {
                                                                                str4 = null;
                                                                            }
                                                                            if (str4 == null) {
                                                                                z6 = false;
                                                                            } else {
                                                                                z6 = false;
                                                                            }
                                                                            name2 = file.getName();
                                                                            i7 = 0;
                                                                            while (true) {
                                                                                if (i7 < 2) {
                                                                                    z7 = false;
                                                                                    break;
                                                                                }
                                                                                bArrC = xs1.b.c(file);
                                                                                if (bArrC != null) {
                                                                                }
                                                                                zB = false;
                                                                                if (zB) {
                                                                                    z7 = true;
                                                                                    break;
                                                                                }
                                                                                l7.a.d("upload try again: " + name2);
                                                                                i7++;
                                                                            }
                                                                            if (z7) {
                                                                                l7.a.c("Uploaded log: " + file.getName(), (Exception) null);
                                                                                if (z6) {
                                                                                    f.e(13, 1);
                                                                                }
                                                                                dVar.b += file.length();
                                                                                if (R(file)) {
                                                                                    dVar.c++;
                                                                                } else {
                                                                                    dVar.d++;
                                                                                }
                                                                                String str8 = g.e() + "bytes";
                                                                                r(str8, new xs1.d(452, new Object[]{str8, dVar}));
                                                                                file.delete();
                                                                                i16 = 0;
                                                                            } else {
                                                                                i16++;
                                                                                if (z6) {
                                                                                    f.e(14, 1);
                                                                                }
                                                                            }
                                                                            if (i16 >= 3) {
                                                                                l7.a.c("Upload failed 3 times continuously, abort upload!", (Exception) null);
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            z10 = true;
                                                                        }
                                                                    } else {
                                                                        z9 = true;
                                                                    }
                                                                } else {
                                                                    z8 = true;
                                                                }
                                                            } else {
                                                                l7.a.e("onBeforeUploadLog return null, skip upload: " + file4.getAbsolutePath());
                                                            }
                                                        }
                                                    } else {
                                                        Matcher matcher = Pattern.compile("([^_]+)_([^_]+)_([^_]+)\\.crashsdk").matcher(file4.getName());
                                                        if (matcher.matches()) {
                                                            String strGroup = matcher.group(1);
                                                            String strGroup2 = matcher.group(2);
                                                            String strGroup3 = matcher.group(3);
                                                            Locale locale2 = Locale.US;
                                                            file2 = new File(g.f() + (i0(strGroup2) + o0() + "_" + (ws1.b.a() ? "fg" : "bg") + "_" + strGroup + "." + strGroup3));
                                                            l7.a.d("File " + file4.getPath() + " matches, rename to " + file2.getPath());
                                                            file4.renameTo(file2);
                                                        } else {
                                                            file2 = file4;
                                                        }
                                                        if (file2 != file4) {
                                                            i15++;
                                                        }
                                                        file4 = file2;
                                                        r1 = 0;
                                                        path = file4.getPath();
                                                        zArrP0 = p0(path);
                                                        z4 = zArrP0[r1];
                                                        z5 = zArrP0[1];
                                                        if (z4) {
                                                            try {
                                                                strN0 = n0(path);
                                                            } catch (Throwable th) {
                                                                try {
                                                                    xs1.f.h(r1, th);
                                                                    strN0 = path;
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    try {
                                                                        xs1.f.h(false, th);
                                                                        if (z3) {
                                                                            conditionVariable = o;
                                                                        }
                                                                    } catch (Throwable th3) {
                                                                        if (z3) {
                                                                            o.open();
                                                                        }
                                                                        throw th3;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            strN0 = path;
                                                        }
                                                        if (z5) {
                                                            c2 = 0;
                                                            if (path != strN0) {
                                                                if (zArrP0[c2]) {
                                                                    i14++;
                                                                }
                                                                if (zArrP0[1]) {
                                                                    i12++;
                                                                }
                                                                file4 = new File(strN0);
                                                            }
                                                            iCrashClient = ws1.d.a;
                                                            if (iCrashClient != null) {
                                                                fileOnBeforeUploadLog = iCrashClient.onBeforeUploadLog(file4);
                                                            } else {
                                                                fileOnBeforeUploadLog = file4;
                                                            }
                                                            if (fileOnBeforeUploadLog == null) {
                                                                file = null;
                                                            } else {
                                                                if (file4 != fileOnBeforeUploadLog) {
                                                                    file4.delete();
                                                                }
                                                                file = fileOnBeforeUploadLog;
                                                            }
                                                            if (file != null) {
                                                                i4 = g.a.mLogMaxUploadBytesLimit;
                                                                if (i4 > 0) {
                                                                }
                                                                dVar = new d();
                                                                dVar.b = 0L;
                                                                dVar.a = System.currentTimeMillis();
                                                                str2 = g.e() + "bytes";
                                                                if (new File(str2).exists()) {
                                                                    r(str2, new xs1.d(451, new Object[]{str2, dVar}));
                                                                }
                                                                CustomInfo customInfo3 = g.a;
                                                                j2 = customInfo3.mMaxUploadBytesPerDay;
                                                                i5 = customInfo3.mMaxUploadBuiltinLogCountPerDay;
                                                                i6 = customInfo3.mMaxUploadCustomLogCountPerDay;
                                                                if (j2 >= 0) {
                                                                    i8 = i8;
                                                                    if (dVar.b + file.length() > j2) {
                                                                        dVar.e = true;
                                                                        str3 = "Reach max upload bytes: " + j2;
                                                                    }
                                                                    l7.a.e(str3);
                                                                    if (dVar.e) {
                                                                        if (dVar.g) {
                                                                            if (dVar.f) {
                                                                                name = file.getName();
                                                                                if (name.startsWith(g.a.mAppId + "_")) {
                                                                                    strArrSplit = name.split("_", 10);
                                                                                    if (strArrSplit.length == 9) {
                                                                                        str4 = strArrSplit[1];
                                                                                    } else {
                                                                                        str4 = null;
                                                                                    }
                                                                                } else {
                                                                                    str4 = null;
                                                                                }
                                                                                if (str4 == null) {
                                                                                    z6 = false;
                                                                                } else {
                                                                                    z6 = false;
                                                                                }
                                                                                name2 = file.getName();
                                                                                i7 = 0;
                                                                                while (true) {
                                                                                    if (i7 < 2) {
                                                                                        z7 = false;
                                                                                        break;
                                                                                    }
                                                                                    bArrC = xs1.b.c(file);
                                                                                    if (bArrC != null) {
                                                                                    }
                                                                                    zB = false;
                                                                                    if (zB) {
                                                                                        z7 = true;
                                                                                        break;
                                                                                    }
                                                                                    l7.a.d("upload try again: " + name2);
                                                                                    i7++;
                                                                                }
                                                                                if (z7) {
                                                                                    l7.a.c("Uploaded log: " + file.getName(), (Exception) null);
                                                                                    if (z6) {
                                                                                        f.e(13, 1);
                                                                                    }
                                                                                    dVar.b += file.length();
                                                                                    if (R(file)) {
                                                                                        dVar.c++;
                                                                                    } else {
                                                                                        dVar.d++;
                                                                                    }
                                                                                    String str9 = g.e() + "bytes";
                                                                                    r(str9, new xs1.d(452, new Object[]{str9, dVar}));
                                                                                    file.delete();
                                                                                    i16 = 0;
                                                                                } else {
                                                                                    i16++;
                                                                                    if (z6) {
                                                                                        f.e(14, 1);
                                                                                    }
                                                                                }
                                                                                if (i16 >= 3) {
                                                                                    l7.a.c("Upload failed 3 times continuously, abort upload!", (Exception) null);
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                z10 = true;
                                                                            }
                                                                        } else {
                                                                            z9 = true;
                                                                        }
                                                                    } else {
                                                                        z8 = true;
                                                                    }
                                                                } else {
                                                                    i8 = i8;
                                                                }
                                                                if (xs1.f.m(g.a.mJavaCrashLogFileName)) {
                                                                    zM = true;
                                                                } else {
                                                                    zM = xs1.f.m(g.a.mUnexpCrashLogFileName);
                                                                }
                                                                if (!zM) {
                                                                    if (R(file)) {
                                                                        if (i5 >= 0) {
                                                                            dVar.g = true;
                                                                            str3 = "Reach max upload builtin log count: " + i5;
                                                                            l7.a.e(str3);
                                                                        }
                                                                    } else if (i6 >= 0) {
                                                                        dVar.f = true;
                                                                        str3 = "Reach max upload custom log count: " + i6;
                                                                        l7.a.e(str3);
                                                                    }
                                                                }
                                                                if (dVar.e) {
                                                                    if (dVar.g) {
                                                                        if (dVar.f) {
                                                                            name = file.getName();
                                                                            if (name.startsWith(g.a.mAppId + "_")) {
                                                                                strArrSplit = name.split("_", 10);
                                                                                if (strArrSplit.length == 9) {
                                                                                    str4 = strArrSplit[1];
                                                                                } else {
                                                                                    str4 = null;
                                                                                }
                                                                            } else {
                                                                                str4 = null;
                                                                            }
                                                                            if (str4 == null) {
                                                                                z6 = false;
                                                                            } else {
                                                                                z6 = false;
                                                                            }
                                                                            name2 = file.getName();
                                                                            i7 = 0;
                                                                            while (true) {
                                                                                if (i7 < 2) {
                                                                                    z7 = false;
                                                                                    break;
                                                                                }
                                                                                bArrC = xs1.b.c(file);
                                                                                if (bArrC != null) {
                                                                                }
                                                                                zB = false;
                                                                                if (zB) {
                                                                                    z7 = true;
                                                                                    break;
                                                                                }
                                                                                l7.a.d("upload try again: " + name2);
                                                                                i7++;
                                                                            }
                                                                            if (z7) {
                                                                                l7.a.c("Uploaded log: " + file.getName(), (Exception) null);
                                                                                if (z6) {
                                                                                    f.e(13, 1);
                                                                                }
                                                                                dVar.b += file.length();
                                                                                if (R(file)) {
                                                                                    dVar.c++;
                                                                                } else {
                                                                                    dVar.d++;
                                                                                }
                                                                                String str10 = g.e() + "bytes";
                                                                                r(str10, new xs1.d(452, new Object[]{str10, dVar}));
                                                                                file.delete();
                                                                                i16 = 0;
                                                                            } else {
                                                                                i16++;
                                                                                if (z6) {
                                                                                    f.e(14, 1);
                                                                                }
                                                                            }
                                                                            if (i16 >= 3) {
                                                                                l7.a.c("Upload failed 3 times continuously, abort upload!", (Exception) null);
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            z10 = true;
                                                                        }
                                                                    } else {
                                                                        z9 = true;
                                                                    }
                                                                } else {
                                                                    z8 = true;
                                                                }
                                                            } else {
                                                                l7.a.e("onBeforeUploadLog return null, skip upload: " + file4.getAbsolutePath());
                                                            }
                                                        } else {
                                                            try {
                                                                strN0 = m(strN0);
                                                                c2 = 0;
                                                            } catch (Throwable th4) {
                                                                c2 = 0;
                                                                xs1.f.h(false, th4);
                                                            }
                                                            if (path != strN0) {
                                                                if (zArrP0[c2]) {
                                                                    i14++;
                                                                }
                                                                if (zArrP0[1]) {
                                                                    i12++;
                                                                }
                                                                file4 = new File(strN0);
                                                            }
                                                            iCrashClient = ws1.d.a;
                                                            if (iCrashClient != null) {
                                                                try {
                                                                    fileOnBeforeUploadLog = iCrashClient.onBeforeUploadLog(file4);
                                                                } catch (Throwable th5) {
                                                                    xs1.f.h(false, th5);
                                                                    fileOnBeforeUploadLog = file4;
                                                                }
                                                            } else {
                                                                fileOnBeforeUploadLog = file4;
                                                            }
                                                            if (fileOnBeforeUploadLog == null) {
                                                                file = null;
                                                            } else {
                                                                if (file4 != fileOnBeforeUploadLog && !file4.getName().equals(fileOnBeforeUploadLog.getName()) && file4.exists()) {
                                                                    file4.delete();
                                                                }
                                                                file = fileOnBeforeUploadLog;
                                                            }
                                                            if (file != null) {
                                                                l7.a.e("onBeforeUploadLog return null, skip upload: " + file4.getAbsolutePath());
                                                            } else {
                                                                i4 = g.a.mLogMaxUploadBytesLimit;
                                                                if (i4 > 0 || file.length() < i4) {
                                                                    dVar = new d();
                                                                    dVar.b = 0L;
                                                                    dVar.a = System.currentTimeMillis();
                                                                    str2 = g.e() + "bytes";
                                                                    if (new File(str2).exists()) {
                                                                        r(str2, new xs1.d(451, new Object[]{str2, dVar}));
                                                                    }
                                                                    CustomInfo customInfo4 = g.a;
                                                                    j2 = customInfo4.mMaxUploadBytesPerDay;
                                                                    i5 = customInfo4.mMaxUploadBuiltinLogCountPerDay;
                                                                    i6 = customInfo4.mMaxUploadCustomLogCountPerDay;
                                                                    if (j2 >= 0) {
                                                                        i8 = i8;
                                                                        if (dVar.b + file.length() > j2) {
                                                                            dVar.e = true;
                                                                            str3 = "Reach max upload bytes: " + j2;
                                                                        }
                                                                        l7.a.e(str3);
                                                                        if (dVar.e) {
                                                                            if (dVar.g) {
                                                                                if (dVar.f) {
                                                                                    name = file.getName();
                                                                                    if (name.startsWith(g.a.mAppId + "_")) {
                                                                                        strArrSplit = name.split("_", 10);
                                                                                        if (strArrSplit.length == 9) {
                                                                                            str4 = strArrSplit[1];
                                                                                        } else {
                                                                                            str4 = null;
                                                                                        }
                                                                                    } else {
                                                                                        str4 = null;
                                                                                    }
                                                                                    if (str4 == null && str4.equals(g.b())) {
                                                                                        z6 = true;
                                                                                    } else {
                                                                                        z6 = false;
                                                                                    }
                                                                                    name2 = file.getName();
                                                                                    i7 = 0;
                                                                                    while (true) {
                                                                                        if (i7 < 2) {
                                                                                            z7 = false;
                                                                                            break;
                                                                                        }
                                                                                        try {
                                                                                            bArrC = xs1.b.c(file);
                                                                                            if (bArrC != null || bArrC.length == 0) {
                                                                                                zB = false;
                                                                                            } else {
                                                                                                try {
                                                                                                    zB = xs1.b.b(name2, str, bArrC);
                                                                                                } catch (Exception e2) {
                                                                                                    e = e2;
                                                                                                    xs1.f.h(false, e);
                                                                                                    zB = false;
                                                                                                }
                                                                                            }
                                                                                        } catch (Exception e3) {
                                                                                            e = e3;
                                                                                        }
                                                                                        if (zB) {
                                                                                            z7 = true;
                                                                                            break;
                                                                                        }
                                                                                        l7.a.d("upload try again: " + name2);
                                                                                        i7++;
                                                                                    }
                                                                                    if (z7) {
                                                                                        l7.a.c("Uploaded log: " + file.getName(), (Exception) null);
                                                                                        if (z6) {
                                                                                            f.e(13, 1);
                                                                                        }
                                                                                        dVar.b += file.length();
                                                                                        if (R(file)) {
                                                                                            dVar.c++;
                                                                                        } else {
                                                                                            dVar.d++;
                                                                                        }
                                                                                        String str11 = g.e() + "bytes";
                                                                                        r(str11, new xs1.d(452, new Object[]{str11, dVar}));
                                                                                        file.delete();
                                                                                        i16 = 0;
                                                                                    } else {
                                                                                        i16++;
                                                                                        if (z6) {
                                                                                            f.e(14, 1);
                                                                                        }
                                                                                    }
                                                                                    if (i16 >= 3) {
                                                                                        l7.a.c("Upload failed 3 times continuously, abort upload!", (Exception) null);
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    z10 = true;
                                                                                }
                                                                            } else {
                                                                                z9 = true;
                                                                            }
                                                                        } else {
                                                                            z8 = true;
                                                                        }
                                                                    } else {
                                                                        i8 = i8;
                                                                    }
                                                                    if (xs1.f.m(g.a.mJavaCrashLogFileName) && !xs1.f.m(g.a.mNativeCrashLogFileName)) {
                                                                        zM = xs1.f.m(g.a.mUnexpCrashLogFileName);
                                                                    } else {
                                                                        zM = true;
                                                                    }
                                                                    if (!zM) {
                                                                        if (R(file)) {
                                                                            if (i5 >= 0 && dVar.c >= i5) {
                                                                                dVar.g = true;
                                                                                str3 = "Reach max upload builtin log count: " + i5;
                                                                                l7.a.e(str3);
                                                                            }
                                                                        } else if (i6 >= 0 && dVar.d >= i6) {
                                                                            dVar.f = true;
                                                                            str3 = "Reach max upload custom log count: " + i6;
                                                                            l7.a.e(str3);
                                                                        }
                                                                    }
                                                                    if (dVar.e) {
                                                                        if (dVar.g) {
                                                                            if (dVar.f) {
                                                                                name = file.getName();
                                                                                if (name.startsWith(g.a.mAppId + "_")) {
                                                                                    strArrSplit = name.split("_", 10);
                                                                                    if (strArrSplit.length == 9) {
                                                                                        str4 = strArrSplit[1];
                                                                                    } else {
                                                                                        str4 = null;
                                                                                    }
                                                                                } else {
                                                                                    str4 = null;
                                                                                }
                                                                                if (str4 == null) {
                                                                                    z6 = false;
                                                                                } else {
                                                                                    z6 = false;
                                                                                }
                                                                                name2 = file.getName();
                                                                                i7 = 0;
                                                                                while (true) {
                                                                                    if (i7 < 2) {
                                                                                        z7 = false;
                                                                                        break;
                                                                                    }
                                                                                    bArrC = xs1.b.c(file);
                                                                                    if (bArrC != null) {
                                                                                    }
                                                                                    zB = false;
                                                                                    if (zB) {
                                                                                        z7 = true;
                                                                                        break;
                                                                                    }
                                                                                    l7.a.d("upload try again: " + name2);
                                                                                    i7++;
                                                                                }
                                                                                if (z7) {
                                                                                    l7.a.c("Uploaded log: " + file.getName(), (Exception) null);
                                                                                    if (z6) {
                                                                                        f.e(13, 1);
                                                                                    }
                                                                                    dVar.b += file.length();
                                                                                    if (R(file)) {
                                                                                        dVar.c++;
                                                                                    } else {
                                                                                        dVar.d++;
                                                                                    }
                                                                                    String str12 = g.e() + "bytes";
                                                                                    r(str12, new xs1.d(452, new Object[]{str12, dVar}));
                                                                                    file.delete();
                                                                                    i16 = 0;
                                                                                } else {
                                                                                    i16++;
                                                                                    if (z6) {
                                                                                        f.e(14, 1);
                                                                                    }
                                                                                }
                                                                                if (i16 >= 3) {
                                                                                    l7.a.c("Upload failed 3 times continuously, abort upload!", (Exception) null);
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                z10 = true;
                                                                            }
                                                                        } else {
                                                                            z9 = true;
                                                                        }
                                                                    } else {
                                                                        z8 = true;
                                                                    }
                                                                } else {
                                                                    i13++;
                                                                    xs1.f.i(file);
                                                                }
                                                            }
                                                        }
                                                    }
                                                } catch (Throwable th6) {
                                                    r1 = 0;
                                                    xs1.f.h(false, th6);
                                                }
                                            }
                                            i9++;
                                            xs1.f.i(file4);
                                            fileArr = fileArrListFiles;
                                            i3 = length;
                                        }
                                        i8++;
                                        obj2 = obj;
                                        fileArrListFiles = fileArr;
                                        length = i3;
                                    } else {
                                        xs1.f.i(file4);
                                    }
                                    obj = obj2;
                                    fileArr = fileArrListFiles;
                                    i3 = length;
                                    i8++;
                                    obj2 = obj;
                                    fileArrListFiles = fileArr;
                                    length = i3;
                                }
                                if (i10 > 0) {
                                    f.e(200, i10);
                                }
                                if (i9 > 0) {
                                    f.e(15, i9);
                                }
                                if (i13 > 0) {
                                    f.e(17, i13);
                                }
                                if (z8) {
                                    i2 = 1;
                                    f.e(19, 1);
                                } else {
                                    i2 = 1;
                                }
                                if (z9) {
                                    f.e(20, i2);
                                }
                                if (z10) {
                                    f.e(21, i2);
                                }
                                if (z8 || z9 || z10) {
                                    f.e(18, 1);
                                }
                                if (i14 > 0) {
                                    f.e(24, i14);
                                }
                                if (i12 > 0) {
                                    f.e(201, i12);
                                }
                                if (i15 > 0) {
                                    f.e(25, i15);
                                }
                                if (i11 > 0) {
                                    f.e(26, i11);
                                }
                            }
                        } else {
                            l7.a.d("Folder not exist: " + strF);
                        }
                        obj = obj2;
                    } else {
                        obj = obj2;
                        l7.a.d("upload url is empty!");
                    }
                    if (z3) {
                        conditionVariable = o;
                        conditionVariable.open();
                    }
                } catch (Throwable th7) {
                    th = th7;
                    xs1.f.h(false, th);
                    if (z3) {
                        conditionVariable = o;
                        conditionVariable.open();
                    }
                }
            } catch (Throwable th8) {
                th = th8;
                obj = obj2;
            }
        }
    }

    public static void s0(String str) {
        if (g.a.mBackupLogs) {
            try {
                K();
            } catch (Throwable th) {
                xs1.f.h(false, th);
            }
            if (str == null || "".equals(str)) {
                return;
            }
            try {
                File file = new File(g.g());
                if (!file.exists()) {
                    file.mkdirs();
                }
                l7.a.d("copy log to: " + file);
                xs1.f.g(new File(str), file);
            } catch (Throwable th2) {
                xs1.f.h(false, th2);
            }
        }
    }

    public static String t0(String str) {
        return android.taobao.windvane.extra.uc.i.b("$^", str, "^$");
    }

    public static void u(Throwable th) {
        try {
            l7.a.h("DEBUG", o(th.getStackTrace(), null).toString());
        } catch (Throwable unused) {
        }
    }

    public static boolean u0() {
        if (c.get()) {
            return true;
        }
        return ws1.b.s && JNIBridge.nativeIsCrashing();
    }

    public static void v(Throwable th, OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.write("[DEBUG] CrashHandler occurred new exception:\n".getBytes("UTF-8"));
                th.printStackTrace(new PrintStream(outputStream));
                outputStream.write("\n\n".getBytes("UTF-8"));
            } catch (Throwable th2) {
                xs1.f.h(false, th2);
            }
        }
        xs1.f.h(false, th);
    }

    public static boolean v0() {
        synchronized (Y) {
            try {
                xs1.d dVar = X;
                if (dVar == null || W) {
                    return false;
                }
                xs1.e.e(dVar);
                X = null;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:241:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:245:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:248:0x03ce A[Catch: all -> 0x03d7, TRY_LEAVE, TryCatch #30 {all -> 0x03d7, blocks: (B:246:0x03ca, B:248:0x03ce), top: B:328:0x03ca }] */
    /* JADX WARN: Code duplicated, block: B:252:0x03da  */
    public static void w(Throwable th, String str, long j2, boolean z2) {
        String str2;
        a aVar;
        FileOutputStream fileOutputStream;
        boolean z3;
        String strM;
        boolean z4;
        boolean z5;
        String str3;
        try {
            if (!ws1.b.e()) {
                try {
                    g.j();
                    D(true);
                } catch (Throwable th2) {
                    th = th2;
                    str2 = LogType.JAVA_TYPE;
                    aVar = null;
                    fileOutputStream = null;
                    try {
                        v(th, aVar);
                        if (j2 != 0) {
                            S(aVar);
                        }
                        xs1.f.f(aVar);
                        xs1.f.f(fileOutputStream);
                        if (!g0) {
                            s0(str);
                        }
                        if (g0) {
                            strM = str;
                        } else {
                            strM = m(n0(str));
                        }
                        try {
                            ws1.d.b(strM, h0(), str2);
                        } catch (Throwable th3) {
                            z3 = false;
                            try {
                                xs1.f.h(false, th3);
                                return;
                            } catch (Throwable th4) {
                                th = th4;
                                xs1.f.h(z3, th);
                                return;
                            }
                        }
                    } catch (Throwable th5) {
                        if (j2 != 0) {
                            S(aVar);
                        }
                        xs1.f.f(aVar);
                        xs1.f.f(fileOutputStream);
                        throw th5;
                    }
                }
            }
            FileOutputStream fileOutputStream2 = j2 == 0 ? new FileOutputStream(str) : null;
            str2 = LogType.JAVA_TYPE;
            try {
                a aVar2 = new a(j2, fileOutputStream2);
                try {
                    try {
                        if (ws1.b.s) {
                            JNIBridge.set(126, str);
                        }
                    } catch (Throwable th6) {
                        xs1.f.h(false, th6);
                    }
                    P(aVar2, str, (!ws1.b.b() || d) ? str2 : "ucebujava");
                    if (z2) {
                        try {
                            aVar2.flush();
                        } catch (Throwable th7) {
                            xs1.f.h(false, th7);
                        }
                    }
                    try {
                        aVar2.write(("Process Name: '" + h0() + "'\n").getBytes("UTF-8"));
                        aVar2.write(("Thread Name: '" + Thread.currentThread().getName() + "'\n").getBytes("UTF-8"));
                    } catch (Throwable th8) {
                        xs1.f.h(false, th8);
                    }
                    try {
                        aVar2.write("Back traces starts.\n".getBytes("UTF-8"));
                        try {
                            Field declaredField = Throwable.class.getDeclaredField("detailMessage");
                            declaredField.setAccessible(true);
                            Object obj = declaredField.get(th);
                            if (obj != null) {
                                declaredField.set(th, ((String) obj).replaceAll("\n\t", "\n->  "));
                            }
                        } catch (Throwable th9) {
                            xs1.f.h(false, th9);
                        }
                        String message = th.getMessage();
                        if (message != null && !message.equals(th.getLocalizedMessage())) {
                            aVar2.write(("Message: " + message + "\n").getBytes("UTF-8"));
                        }
                    } catch (Throwable th10) {
                        xs1.f.h(false, th10);
                    }
                    try {
                        th.printStackTrace(new PrintStream(aVar2));
                    } catch (Throwable th11) {
                        xs1.f.h(false, th11);
                    }
                    try {
                        aVar2.write("Back traces ends.\n".getBytes("UTF-8"));
                        z4 = false;
                    } catch (Throwable th12) {
                        z4 = false;
                        xs1.f.h(false, th12);
                    }
                    q(aVar2);
                    try {
                        aVar2.flush();
                    } catch (Throwable th13) {
                        xs1.f.h(z4, th13);
                    }
                    try {
                        ws1.a.n(aVar2);
                    } catch (Throwable th14) {
                        xs1.f.h(z4, th14);
                    }
                    if (z2) {
                        try {
                            aVar2.flush();
                        } catch (Throwable th15) {
                            xs1.f.h(z4, th15);
                        }
                    }
                    try {
                        aVar2.write("meminfo:\n".getBytes("UTF-8"));
                        L(aVar2, "/proc/meminfo", AccsConnection.DATA_PACKAGE_MAX);
                    } catch (Throwable th16) {
                        v(th16, aVar2);
                    }
                    try {
                        Locale locale = Locale.US;
                        String str4 = "/proc/" + Process.myPid() + "/status";
                        aVar2.write("status:\n".getBytes("UTF-8"));
                        L(aVar2, str4, AccsConnection.DATA_PACKAGE_MAX);
                    } catch (Throwable th17) {
                        v(th17, aVar2);
                    }
                    try {
                        aVar2.write(("memory info:\n" + e0()).getBytes("UTF-8"));
                    } catch (Throwable th18) {
                        v(th18, aVar2);
                    }
                    q(aVar2);
                    f0(aVar2);
                    try {
                        ws1.a.k(aVar2, null);
                    } catch (Throwable th19) {
                        v(th19, aVar2);
                    }
                    if (g0) {
                        h = false;
                        try {
                            aVar2.write(t0("JAVADUMPFILES").getBytes("UTF-8"));
                        } catch (Throwable th20) {
                            v(th20, aVar2);
                        }
                        h = true;
                    }
                    try {
                        aVar2.flush();
                        z5 = false;
                    } catch (Throwable th21) {
                        z5 = false;
                        xs1.f.h(false, th21);
                    }
                    O(aVar2);
                    try {
                        aVar2.flush();
                    } catch (Throwable th22) {
                        xs1.f.h(z5, th22);
                    }
                    try {
                        aVar2.write("battery info:\n".getBytes("UTF-8"));
                    } catch (Throwable th23) {
                        v(th23, aVar2);
                    }
                    try {
                        if (g0) {
                            h = false;
                            aVar2.write(t0("BATTERYINFO").getBytes("UTF-8"));
                            h = true;
                        } else {
                            StringBuilder sbG = g();
                            if (sbG != null) {
                                aVar2.write(sbG.toString().getBytes("UTF-8"));
                            }
                        }
                    } catch (Throwable th24) {
                        v(th24, aVar2);
                    }
                    q(aVar2);
                    U(aVar2);
                    try {
                        aVar2.write("device status:\n".getBytes("UTF-8"));
                    } catch (Throwable th25) {
                        v(th25, aVar2);
                    }
                    if (g0) {
                        try {
                            h = false;
                            aVar2.write(t0("DEVICESTATUS").getBytes("UTF-8"));
                            h = true;
                        } catch (Throwable th26) {
                            th = th26;
                            v(th, aVar2);
                        }
                    } else {
                        try {
                            Locale locale2 = Locale.US;
                            aVar2.write(("has root: " + (xs1.f.r() || ((str3 = Build.TAGS) != null && str3.contains("test-keys"))) + "\n").getBytes("UTF-8"));
                            String str5 = Build.TAGS;
                            String str6 = "";
                            String str7 = str5 != null ? str5 : "";
                            StringBuilder sb = new StringBuilder("build tags: ");
                            sb.append(str7);
                            if (str5 != null && str5.contains("test-keys")) {
                                sb.append(" (default root)");
                            }
                            sb.append("\n");
                            aVar2.write(sb.toString().getBytes("UTF-8"));
                            xs1.f.s();
                            String str8 = xs1.f.l(xs1.f.e) ? "" : xs1.f.e;
                            if (xs1.f.m(str8)) {
                                aVar2.write(("su binary: " + str8 + "\n").getBytes("UTF-8"));
                                StringBuilder sb2 = new StringBuilder("su permission: ");
                                sb2.append(xs1.f.r() ? "valid (" : "invalid (");
                                xs1.f.s();
                                if (!xs1.f.l(xs1.f.f)) {
                                    str6 = xs1.f.f;
                                }
                                sb2.append(str6);
                                sb2.append(")\n");
                                aVar2.write(sb2.toString().getBytes("UTF-8"));
                            }
                        } catch (Throwable th27) {
                            th = th27;
                            v(th, aVar2);
                        }
                    }
                    q(aVar2);
                    W(aVar2);
                    b0(aVar2);
                    try {
                        ws1.a.s(aVar2, null);
                    } catch (Throwable th28) {
                        v(th28, aVar2);
                    }
                    if (g0) {
                        h = false;
                        try {
                            aVar2.write(t0("JAVACACHEDINFOS").getBytes("UTF-8"));
                        } catch (Throwable th29) {
                            v(th29, aVar2);
                        }
                        h = true;
                    }
                    try {
                        aVar2.flush();
                    } catch (Throwable th30) {
                        xs1.f.h(false, th30);
                    }
                    try {
                        ws1.a.o(aVar2, null);
                    } catch (Throwable th31) {
                        v(th31, aVar2);
                    }
                    if (g0) {
                        h = false;
                        try {
                            aVar2.write(t0("JAVACALLBACKINFOS").getBytes("UTF-8"));
                        } catch (Throwable th32) {
                            v(th32, aVar2);
                        }
                        h = true;
                    }
                    aVar2.f();
                    y(aVar2);
                    try {
                        aVar2.flush();
                    } catch (Throwable th33) {
                        xs1.f.h(false, th33);
                    }
                    if (j2 != 0) {
                        S(aVar2);
                    }
                    xs1.f.f(aVar2);
                    xs1.f.f(fileOutputStream2);
                } catch (Throwable th34) {
                    th = th34;
                    fileOutputStream = fileOutputStream2;
                    aVar = aVar2;
                    v(th, aVar);
                    if (j2 != 0) {
                        S(aVar);
                    }
                    xs1.f.f(aVar);
                    xs1.f.f(fileOutputStream);
                }
            } catch (Throwable th35) {
                th = th35;
                fileOutputStream = fileOutputStream2;
                aVar = null;
            }
        } catch (Throwable th36) {
            th = th36;
            str2 = LogType.JAVA_TYPE;
            aVar = null;
            fileOutputStream = null;
        }
        if (!g0) {
            s0(str);
        }
        try {
            if (g0) {
                strM = m(n0(str));
            } else {
                strM = str;
            }
            ws1.d.b(strM, h0(), str2);
        } catch (Throwable th37) {
            th = th37;
            z3 = false;
        }
    }

    public static void x(Calendar calendar) {
        if (g.a.mAddPvForNewDay) {
            long timeInMillis = calendar.getTimeInMillis();
            calendar.add(5, 1);
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            long timeInMillis2 = calendar.getTimeInMillis();
            long j2 = timeInMillis2 - timeInMillis;
            xs1.e.f(0, new xs1.d(415, new Object[]{Long.valueOf(timeInMillis2)}), (j2 <= 3600000 ? 1000 + j2 : 3600000L) + ((long) (e.nextInt(3600) * 1000)));
        }
    }

    public static void y(a aVar) {
        try {
            Locale locale = Locale.US;
            aVar.i("log end: " + o0() + "\n");
        } catch (Throwable th) {
            v(th, aVar);
        }
    }

    public static void z(a aVar, String str, int i2, boolean z2, boolean z3) {
        h = false;
        try {
            Locale locale = Locale.US;
            aVar.write(("$^FILE`" + str + "`" + i2 + "`" + (z2 ? 1 : 0) + "," + (z3 ? 1 : 0) + "^$").getBytes("UTF-8"));
        } catch (Throwable th) {
            xs1.f.h(false, th);
        }
        h = true;
        q(aVar);
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0165 A[Catch: all -> 0x016f, LOOP:0: B:120:0x015f->B:122:0x0165, LOOP_END, TryCatch #32 {all -> 0x016f, blocks: (B:119:0x015b, B:120:0x015f, B:122:0x0165, B:125:0x0171), top: B:591:0x015b }] */
    /* JADX WARN: Code duplicated, block: B:138:0x018b A[Catch: all -> 0x0189, TryCatch #47 {all -> 0x0189, blocks: (B:131:0x017e, B:133:0x0182, B:145:0x019d, B:138:0x018b, B:140:0x0191, B:144:0x0199), top: B:622:0x017e }] */
    /* JADX WARN: Code duplicated, block: B:140:0x0191 A[Catch: all -> 0x0189, TryCatch #47 {all -> 0x0189, blocks: (B:131:0x017e, B:133:0x0182, B:145:0x019d, B:138:0x018b, B:140:0x0191, B:144:0x0199), top: B:622:0x017e }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0198  */
    /* JADX WARN: Code duplicated, block: B:159:0x01f0 A[Catch: all -> 0x01f9, TryCatch #37 {all -> 0x01f9, blocks: (B:157:0x01ea, B:159:0x01f0, B:160:0x01f5), top: B:602:0x01ea, outer: #42 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x01f5 A[Catch: all -> 0x01f9, TRY_LEAVE, TryCatch #37 {all -> 0x01f9, blocks: (B:157:0x01ea, B:159:0x01f0, B:160:0x01f5), top: B:602:0x01ea, outer: #42 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x0208 A[Catch: all -> 0x0219, TryCatch #52 {all -> 0x0219, blocks: (B:167:0x0202, B:169:0x0208, B:170:0x0210), top: B:631:0x0202, outer: #51 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x021f A[Catch: all -> 0x0292, TRY_LEAVE, TryCatch #51 {all -> 0x0292, blocks: (B:175:0x021f, B:216:0x0297, B:218:0x029d, B:173:0x021a, B:259:0x0311, B:260:0x0316, B:262:0x031a, B:166:0x01ff, B:156:0x01e7, B:163:0x01fa, B:157:0x01ea, B:159:0x01f0, B:160:0x01f5, B:167:0x0202, B:169:0x0208, B:170:0x0210), top: B:630:0x01e5, inners: #42, #52 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x022a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:187:0x023a  */
    /* JADX WARN: Code duplicated, block: B:189:0x023d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:197:0x0254  */
    /* JADX WARN: Code duplicated, block: B:200:0x0266 A[Catch: all -> 0x026e, TryCatch #31 {all -> 0x026e, blocks: (B:195:0x024a, B:198:0x0255, B:200:0x0266, B:202:0x026a, B:205:0x0270, B:208:0x0278), top: B:589:0x024a }] */
    /* JADX WARN: Code duplicated, block: B:207:0x0276 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:216:0x0297 A[Catch: all -> 0x0292, TRY_ENTER, TryCatch #51 {all -> 0x0292, blocks: (B:175:0x021f, B:216:0x0297, B:218:0x029d, B:173:0x021a, B:259:0x0311, B:260:0x0316, B:262:0x031a, B:166:0x01ff, B:156:0x01e7, B:163:0x01fa, B:157:0x01ea, B:159:0x01f0, B:160:0x01f5, B:167:0x0202, B:169:0x0208, B:170:0x0210), top: B:630:0x01e5, inners: #42, #52 }] */
    /* JADX WARN: Code duplicated, block: B:218:0x029d A[Catch: all -> 0x0292, TRY_LEAVE, TryCatch #51 {all -> 0x0292, blocks: (B:175:0x021f, B:216:0x0297, B:218:0x029d, B:173:0x021a, B:259:0x0311, B:260:0x0316, B:262:0x031a, B:166:0x01ff, B:156:0x01e7, B:163:0x01fa, B:157:0x01ea, B:159:0x01f0, B:160:0x01f5, B:167:0x0202, B:169:0x0208, B:170:0x0210), top: B:630:0x01e5, inners: #42, #52 }] */
    /* JADX WARN: Code duplicated, block: B:222:0x02aa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:230:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:232:0x02bd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:240:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:243:0x02e6 A[Catch: all -> 0x02ee, TryCatch #30 {all -> 0x02ee, blocks: (B:238:0x02ca, B:241:0x02d5, B:243:0x02e6, B:245:0x02ea, B:248:0x02f0, B:251:0x02f8), top: B:587:0x02ca }] */
    /* JADX WARN: Code duplicated, block: B:250:0x02f6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:257:0x030b  */
    /* JADX WARN: Code duplicated, block: B:258:0x030f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:259:0x0311 A[Catch: all -> 0x0292, TRY_ENTER, TryCatch #51 {all -> 0x0292, blocks: (B:175:0x021f, B:216:0x0297, B:218:0x029d, B:173:0x021a, B:259:0x0311, B:260:0x0316, B:262:0x031a, B:166:0x01ff, B:156:0x01e7, B:163:0x01fa, B:157:0x01ea, B:159:0x01f0, B:160:0x01f5, B:167:0x0202, B:169:0x0208, B:170:0x0210), top: B:630:0x01e5, inners: #42, #52 }] */
    /* JADX WARN: Code duplicated, block: B:262:0x031a A[Catch: all -> 0x0292, TRY_LEAVE, TryCatch #51 {all -> 0x0292, blocks: (B:175:0x021f, B:216:0x0297, B:218:0x029d, B:173:0x021a, B:259:0x0311, B:260:0x0316, B:262:0x031a, B:166:0x01ff, B:156:0x01e7, B:163:0x01fa, B:157:0x01ea, B:159:0x01f0, B:160:0x01f5, B:167:0x0202, B:169:0x0208, B:170:0x0210), top: B:630:0x01e5, inners: #42, #52 }] */
    /* JADX WARN: Code duplicated, block: B:264:0x0320  */
    /* JADX WARN: Code duplicated, block: B:269:0x0330  */
    /* JADX WARN: Code duplicated, block: B:275:0x033f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:283:0x034f  */
    /* JADX WARN: Code duplicated, block: B:285:0x0352 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:293:0x0369  */
    /* JADX WARN: Code duplicated, block: B:296:0x037b A[Catch: all -> 0x0383, TryCatch #46 {all -> 0x0383, blocks: (B:291:0x035f, B:294:0x036a, B:296:0x037b, B:298:0x037f, B:301:0x0385, B:304:0x038d), top: B:620:0x035f }] */
    /* JADX WARN: Code duplicated, block: B:303:0x038b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:312:0x03a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:313:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:314:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:320:0x03b6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:328:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:330:0x03c9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:338:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:341:0x03f2 A[Catch: all -> 0x03fa, TryCatch #38 {all -> 0x03fa, blocks: (B:336:0x03d6, B:339:0x03e1, B:341:0x03f2, B:343:0x03f6, B:346:0x03fc, B:349:0x0404), top: B:604:0x03d6 }] */
    /* JADX WARN: Code duplicated, block: B:348:0x0402 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:355:0x0417  */
    /* JADX WARN: Code duplicated, block: B:358:0x0429 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:363:0x0449 A[Catch: all -> 0x044d, TryCatch #23 {all -> 0x044d, blocks: (B:356:0x0419, B:359:0x042b, B:361:0x0431, B:363:0x0449, B:366:0x0452, B:371:0x0485, B:370:0x0482, B:367:0x047d), top: B:574:0x0419, inners: #44 }] */
    /* JADX WARN: Code duplicated, block: B:374:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:380:0x04b4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:387:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:394:0x04cf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:39:0x0076  */
    /* JADX WARN: Code duplicated, block: B:402:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:405:0x04f8 A[Catch: all -> 0x0500, TryCatch #43 {all -> 0x0500, blocks: (B:400:0x04dc, B:403:0x04e7, B:405:0x04f8, B:407:0x04fc, B:410:0x0503, B:413:0x050b), top: B:614:0x04dc }] */
    /* JADX WARN: Code duplicated, block: B:412:0x0509 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:428:0x0543 A[Catch: all -> 0x0556, TRY_LEAVE, TryCatch #26 {all -> 0x0556, blocks: (B:426:0x052d, B:428:0x0543), top: B:579:0x052d }] */
    /* JADX WARN: Code duplicated, block: B:434:0x055e A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:436:0x0562 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:440:0x056d A[ADDED_TO_REGION, DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:447:0x057b A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:454:0x0588 A[ADDED_TO_REGION, DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:462:0x059f A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:465:0x05b1 A[Catch: all -> 0x05b9, DONT_GENERATE, TryCatch #13 {all -> 0x05b9, blocks: (B:460:0x0595, B:463:0x05a0, B:465:0x05b1, B:467:0x05b5, B:470:0x05bc, B:473:0x05c4), top: B:554:0x0595 }] */
    /* JADX WARN: Code duplicated, block: B:472:0x05c2 A[ADDED_TO_REGION, DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:495:0x05fb A[FINALLY_INSNS] */
    /* JADX WARN: Code duplicated, block: B:510:0x061f A[FINALLY_INSNS] */
    /* JADX WARN: Code duplicated, block: B:526:0x0657 A[FINALLY_INSNS] */
    /* JADX WARN: Code duplicated, block: B:530:0x0326 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:542:0x02a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:544:0x0224 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:560:0x03b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:562:0x04ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:572:0x0339 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:610:0x0567 A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:612:0x01e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:637:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:639:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:640:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:641:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:642:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:643:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:644:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d3 A[Catch: all -> 0x0527, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0527, blocks: (B:10:0x001f, B:69:0x00d3, B:117:0x0152), top: B:534:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0101  */
    /* JADX WARN: Instruction removed from duplicated block: B:428:0x0543, please report this as an issue */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final void t(Thread thread, Throwable th, boolean z2) {
        long j2;
        long jNativeClientCreateConnection;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        boolean z8;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler2;
        boolean z9;
        boolean z10;
        String str;
        long j3;
        boolean z11;
        boolean z12;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler3;
        boolean z13;
        boolean z14;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler4;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler5;
        File file;
        boolean z19;
        boolean z20;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler6;
        boolean z21;
        boolean z22;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler7;
        String strL0;
        String str2;
        Iterator it;
        boolean z23;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler8;
        boolean z24 = (g0 && ws1.b.s) || ws1.b.e();
        try {
            if (c.getAndSet(true)) {
                try {
                    if (Process.myPid() > 0) {
                        l7.a.h("DEBUG", "another thread is generating java report!");
                        l7.a.h("DEBUG", "current thread exception is:");
                        u(th);
                        int i2 = 0;
                        while (!V) {
                            try {
                                Thread.sleep(1000L);
                            } catch (Throwable th2) {
                                xs1.f.h(false, th2);
                            }
                            i2++;
                            if (i2 >= 4) {
                                break;
                            }
                        }
                        Process.killProcess(Process.myPid());
                        if (z2) {
                            try {
                                if (!g.a.mSyncUploadSetupCrashLogs || z24) {
                                    z8 = false;
                                } else {
                                    try {
                                        E(true, false);
                                        z8 = true;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        z8 = true;
                                        xs1.f.h(false, th);
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                z8 = false;
                            }
                        } else {
                            z8 = false;
                        }
                        if (!z8 && !z24) {
                            Q(false);
                        }
                        try {
                            f.j(false);
                        } catch (Throwable th5) {
                            xs1.f.h(false, th5);
                        }
                        try {
                            boolean z25 = g.a.mCallJavaDefaultHandler;
                            if (!xs1.c.d()) {
                                z25 = true;
                            }
                            l7.a.d("Call java default handler: " + z25);
                            if (z25 && (uncaughtExceptionHandler2 = T) != null) {
                                uncaughtExceptionHandler2.uncaughtException(thread, th);
                            }
                            if (ws1.b.a() && !z24) {
                                ws1.b.t(xs1.f.a);
                            }
                        } catch (Throwable th6) {
                            xs1.f.h(false, th6);
                        }
                        V = true;
                        if (Process.myPid() > 0) {
                            Process.killProcess(Process.myPid());
                        }
                    } else {
                        U = th;
                        if (!z24 || xs1.c.d()) {
                            l7.a.h("DEBUG", "begin to generate java report");
                            ArrayList arrayList = this.a;
                            try {
                                it = arrayList.iterator();
                                while (it.hasNext()) {
                                    xs1.f.f((FileInputStream) it.next());
                                }
                                arrayList.clear();
                            } catch (Throwable th7) {
                                try {
                                    xs1.f.h(false, th7);
                                } catch (Throwable th8) {
                                    th = th8;
                                    j2 = 0;
                                }
                            }
                            try {
                                CustomInfo customInfo = g.a;
                                j2 = 0;
                                try {
                                    z9 = customInfo.mOmitJavaCrash;
                                    try {
                                        strL0 = customInfo.mJavaCrashLogFileName;
                                        if (strL0 != null || strL0.equals("")) {
                                            if (ws1.b.b() || d) {
                                                str2 = LogType.JAVA_TYPE;
                                            } else {
                                                str2 = "ucebujava";
                                            }
                                            strL0 = l0(str2);
                                        }
                                        z10 = z9;
                                        z3 = false;
                                        str = g.f() + strL0;
                                    } catch (Throwable th9) {
                                        th = th9;
                                        try {
                                            l7.a.h("DEBUG", "get java log name failed: " + th);
                                            u(th);
                                            l7.a.h("DEBUG", "original exception is: " + th);
                                            u(th);
                                            z10 = z9;
                                            str = null;
                                            z3 = true;
                                        } catch (Throwable th10) {
                                            th = th10;
                                            jNativeClientCreateConnection = j2;
                                            z3 = false;
                                        }
                                    }
                                } catch (Throwable th11) {
                                    th = th11;
                                    z9 = false;
                                    l7.a.h("DEBUG", "get java log name failed: " + th);
                                    u(th);
                                    l7.a.h("DEBUG", "original exception is: " + th);
                                    u(th);
                                    z10 = z9;
                                    str = null;
                                    z3 = true;
                                    if (z24) {
                                        if (z10) {
                                            str = "omit";
                                            l7.a.h("DEBUG", "omit java crash");
                                        }
                                        if (ws1.b.s) {
                                            jNativeClientCreateConnection = JNIBridge.nativeClientCreateConnection(str, LogType.JAVA_TYPE, null, 0);
                                        } else {
                                            jNativeClientCreateConnection = j2;
                                        }
                                        if (jNativeClientCreateConnection == j2) {
                                            try {
                                                l7.a.h("DEBUG", "skip java crash:");
                                                u(th);
                                                if (jNativeClientCreateConnection != j2) {
                                                    JNIBridge.nativeClientCloseConnection(jNativeClientCreateConnection);
                                                }
                                                if (z2) {
                                                    try {
                                                        if (g.a.mSyncUploadSetupCrashLogs) {
                                                            z19 = false;
                                                        } else {
                                                            z19 = false;
                                                        }
                                                    } catch (Throwable th12) {
                                                        th = th12;
                                                        z19 = false;
                                                    }
                                                } else {
                                                    z19 = false;
                                                }
                                                if (!z19) {
                                                    Q(false);
                                                }
                                                try {
                                                    f.j(false);
                                                } catch (Throwable th13) {
                                                    xs1.f.h(false, th13);
                                                }
                                                try {
                                                    z20 = g.a.mCallJavaDefaultHandler;
                                                    if (!xs1.c.d()) {
                                                        z20 = true;
                                                    }
                                                    l7.a.d("Call java default handler: " + z20);
                                                    if (z20) {
                                                        uncaughtExceptionHandler6.uncaughtException(thread, th);
                                                    }
                                                    if (ws1.b.a()) {
                                                        ws1.b.t(xs1.f.a);
                                                    }
                                                } catch (Throwable th14) {
                                                    xs1.f.h(false, th14);
                                                }
                                                V = true;
                                                if (Process.myPid() <= 0) {
                                                }
                                            } catch (Throwable th15) {
                                                th = th15;
                                                l7.a.h("DEBUG", "exception occurs while java log: " + th);
                                                u(th);
                                                if (!z3) {
                                                    l7.a.h("DEBUG", "original exception is: " + th);
                                                    u(th);
                                                }
                                            }
                                        } else if (z10) {
                                            if (jNativeClientCreateConnection != j2) {
                                                JNIBridge.nativeClientCloseConnection(jNativeClientCreateConnection);
                                            }
                                            if (z2) {
                                                try {
                                                    if (g.a.mSyncUploadSetupCrashLogs) {
                                                        z21 = false;
                                                    } else {
                                                        z21 = false;
                                                    }
                                                } catch (Throwable th16) {
                                                    th = th16;
                                                    z21 = false;
                                                }
                                            } else {
                                                z21 = false;
                                            }
                                            if (!z21) {
                                                Q(false);
                                            }
                                            try {
                                                f.j(false);
                                            } catch (Throwable th17) {
                                                xs1.f.h(false, th17);
                                            }
                                            try {
                                                z22 = g.a.mCallJavaDefaultHandler;
                                                if (!xs1.c.d()) {
                                                    z22 = true;
                                                }
                                                l7.a.d("Call java default handler: " + z22);
                                                if (z22) {
                                                    uncaughtExceptionHandler7.uncaughtException(thread, th);
                                                }
                                                if (ws1.b.a()) {
                                                    ws1.b.t(xs1.f.a);
                                                }
                                            } catch (Throwable th18) {
                                                xs1.f.h(false, th18);
                                            }
                                            V = true;
                                            if (Process.myPid() <= 0) {
                                            }
                                        } else {
                                            j3 = jNativeClientCreateConnection;
                                            boolean z26 = th instanceof OutOfMemoryError;
                                            w(th, str, j3, z26);
                                            l7.a.h("DEBUG", "generate java report finished");
                                            if (!ws1.b.e()) {
                                                String name = new File(str).getName();
                                                String strG = g.g();
                                                file = new File(strG);
                                                if (!file.exists()) {
                                                    file.mkdirs();
                                                }
                                                Locale locale = Locale.US;
                                                String str3 = strG + name + ".hprof";
                                                l7.a.h("DEBUG", "begin dump hprof: " + str3);
                                                long jCurrentTimeMillis = System.currentTimeMillis();
                                                Debug.dumpHprofData(str3);
                                                l7.a.h("DEBUG", "end dump hprof, use " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                                            }
                                            if (j3 != j2) {
                                                JNIBridge.nativeClientCloseConnection(j3);
                                            }
                                            if (!z2) {
                                                z16 = false;
                                                z17 = false;
                                            } else if (g.a.mSyncUploadSetupCrashLogs) {
                                                z16 = false;
                                                z17 = false;
                                            } else {
                                                z16 = false;
                                                z17 = false;
                                            }
                                            z15 = z17;
                                            if (!z15) {
                                                Q(z16);
                                            }
                                            f.j(z16);
                                            z18 = g.a.mCallJavaDefaultHandler;
                                            if (!xs1.c.d()) {
                                                z18 = true;
                                            }
                                            l7.a.d("Call java default handler: " + z18);
                                            if (z18) {
                                                uncaughtExceptionHandler5.uncaughtException(thread, th);
                                            }
                                            if (ws1.b.a()) {
                                                ws1.b.t(xs1.f.a);
                                            }
                                            V = true;
                                            if (Process.myPid() <= 0) {
                                            }
                                        }
                                    } else {
                                        try {
                                            g.j();
                                            try {
                                                if (ws1.b.a()) {
                                                    f.e(3, 1);
                                                } else {
                                                    f.e(4, 1);
                                                }
                                            } catch (Throwable th19) {
                                                xs1.f.h(false, th19);
                                            }
                                        } catch (Throwable th20) {
                                            xs1.f.h(false, th20);
                                        }
                                        try {
                                            if (ws1.b.b == null) {
                                                ws1.b.b = ws1.b.w("ctj");
                                            }
                                            new File(ws1.b.b).createNewFile();
                                        } catch (Throwable th21) {
                                            xs1.f.h(false, th21);
                                        }
                                        if (z10) {
                                            l7.a.h("DEBUG", "omit java crash");
                                            if (z2) {
                                                try {
                                                    if (g.a.mSyncUploadSetupCrashLogs) {
                                                        z13 = false;
                                                    } else {
                                                        z13 = false;
                                                    }
                                                } catch (Throwable th22) {
                                                    th = th22;
                                                    z13 = false;
                                                }
                                            } else {
                                                z13 = false;
                                            }
                                            if (!z13) {
                                                Q(false);
                                            }
                                            try {
                                                f.j(false);
                                            } catch (Throwable th23) {
                                                xs1.f.h(false, th23);
                                            }
                                            try {
                                                z14 = g.a.mCallJavaDefaultHandler;
                                                if (!xs1.c.d()) {
                                                    z14 = true;
                                                }
                                                l7.a.d("Call java default handler: " + z14);
                                                if (z14) {
                                                    uncaughtExceptionHandler4.uncaughtException(thread, th);
                                                }
                                                if (ws1.b.a()) {
                                                    ws1.b.t(xs1.f.a);
                                                }
                                            } catch (Throwable th24) {
                                                xs1.f.h(false, th24);
                                            }
                                            V = true;
                                            if (Process.myPid() <= 0) {
                                            }
                                        } else if (Z(LogType.JAVA_TYPE)) {
                                            j3 = j2;
                                            try {
                                                boolean z27 = th instanceof OutOfMemoryError;
                                                w(th, str, j3, z27);
                                                l7.a.h("DEBUG", "generate java report finished");
                                                if (!ws1.b.e()) {
                                                    String name2 = new File(str).getName();
                                                    String strG2 = g.g();
                                                    file = new File(strG2);
                                                    if (!file.exists()) {
                                                        file.mkdirs();
                                                    }
                                                    Locale locale2 = Locale.US;
                                                    String str4 = strG2 + name2 + ".hprof";
                                                    l7.a.h("DEBUG", "begin dump hprof: " + str4);
                                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                                    try {
                                                        Debug.dumpHprofData(str4);
                                                    } catch (Throwable th25) {
                                                        xs1.f.h(false, th25);
                                                    }
                                                    l7.a.h("DEBUG", "end dump hprof, use " + (System.currentTimeMillis() - jCurrentTimeMillis2) + " ms");
                                                }
                                                if (j3 != j2) {
                                                    JNIBridge.nativeClientCloseConnection(j3);
                                                }
                                                if (!z2) {
                                                    try {
                                                        if (g.a.mSyncUploadSetupCrashLogs) {
                                                            z16 = false;
                                                            z17 = false;
                                                        } else {
                                                            z16 = false;
                                                            z17 = false;
                                                        }
                                                    } catch (Throwable th26) {
                                                        th = th26;
                                                        z15 = false;
                                                    }
                                                } else {
                                                    z16 = false;
                                                    z17 = false;
                                                }
                                                z15 = z17;
                                                if (!z15) {
                                                    Q(z16);
                                                }
                                                try {
                                                    f.j(z16);
                                                } catch (Throwable th27) {
                                                    xs1.f.h(z16, th27);
                                                }
                                                try {
                                                    z18 = g.a.mCallJavaDefaultHandler;
                                                    if (!xs1.c.d()) {
                                                        z18 = true;
                                                    }
                                                    l7.a.d("Call java default handler: " + z18);
                                                    if (z18) {
                                                        uncaughtExceptionHandler5.uncaughtException(thread, th);
                                                    }
                                                    if (ws1.b.a()) {
                                                        ws1.b.t(xs1.f.a);
                                                    }
                                                } catch (Throwable th28) {
                                                    xs1.f.h(false, th28);
                                                }
                                                V = true;
                                                if (Process.myPid() <= 0) {
                                                }
                                            } catch (Throwable th29) {
                                                th = th29;
                                                jNativeClientCreateConnection = j3;
                                                l7.a.h("DEBUG", "exception occurs while java log: " + th);
                                                u(th);
                                                if (!z3) {
                                                    l7.a.h("DEBUG", "original exception is: " + th);
                                                    u(th);
                                                }
                                            }
                                        } else {
                                            l7.a.h("DEBUG", "java log sample miss");
                                            if (z2) {
                                                try {
                                                    if (g.a.mSyncUploadSetupCrashLogs) {
                                                        z11 = false;
                                                    } else {
                                                        z11 = false;
                                                    }
                                                } catch (Throwable th30) {
                                                    th = th30;
                                                    z11 = false;
                                                }
                                            } else {
                                                z11 = false;
                                            }
                                            if (!z11) {
                                                Q(false);
                                            }
                                            try {
                                                f.j(false);
                                            } catch (Throwable th31) {
                                                xs1.f.h(false, th31);
                                            }
                                            try {
                                                z12 = g.a.mCallJavaDefaultHandler;
                                                if (!xs1.c.d()) {
                                                    z12 = true;
                                                }
                                                l7.a.d("Call java default handler: " + z12);
                                                if (z12) {
                                                    uncaughtExceptionHandler3.uncaughtException(thread, th);
                                                }
                                                if (ws1.b.a()) {
                                                    ws1.b.t(xs1.f.a);
                                                }
                                            } catch (Throwable th32) {
                                                xs1.f.h(false, th32);
                                            }
                                            V = true;
                                            if (Process.myPid() <= 0) {
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable th33) {
                                th = th33;
                                j2 = 0;
                            }
                            try {
                                if (z24) {
                                    g.j();
                                    if (ws1.b.a()) {
                                        f.e(3, 1);
                                    } else {
                                        f.e(4, 1);
                                    }
                                    if (ws1.b.b == null) {
                                        ws1.b.b = ws1.b.w("ctj");
                                    }
                                    new File(ws1.b.b).createNewFile();
                                    if (z10) {
                                        l7.a.h("DEBUG", "omit java crash");
                                        if (z2) {
                                            z13 = false;
                                        } else if (g.a.mSyncUploadSetupCrashLogs || z24) {
                                            z13 = false;
                                        } else {
                                            try {
                                                E(true, false);
                                                z13 = true;
                                            } catch (Throwable th34) {
                                                th = th34;
                                                z13 = true;
                                                xs1.f.h(false, th);
                                            }
                                        }
                                        if (!z13 && !z24) {
                                            Q(false);
                                        }
                                        f.j(false);
                                        z14 = g.a.mCallJavaDefaultHandler;
                                        if (!xs1.c.d()) {
                                            z14 = true;
                                        }
                                        l7.a.d("Call java default handler: " + z14);
                                        if (z14 && (uncaughtExceptionHandler4 = T) != null) {
                                            uncaughtExceptionHandler4.uncaughtException(thread, th);
                                        }
                                        if (ws1.b.a() && !z24) {
                                            ws1.b.t(xs1.f.a);
                                        }
                                        V = true;
                                        if (Process.myPid() <= 0) {
                                        }
                                    } else if (Z(LogType.JAVA_TYPE)) {
                                        l7.a.h("DEBUG", "java log sample miss");
                                        if (z2) {
                                            z11 = false;
                                        } else if (g.a.mSyncUploadSetupCrashLogs || z24) {
                                            z11 = false;
                                        } else {
                                            try {
                                                E(true, false);
                                                z11 = true;
                                            } catch (Throwable th35) {
                                                th = th35;
                                                z11 = true;
                                                xs1.f.h(false, th);
                                            }
                                        }
                                        if (!z11 && !z24) {
                                            Q(false);
                                        }
                                        f.j(false);
                                        z12 = g.a.mCallJavaDefaultHandler;
                                        if (!xs1.c.d()) {
                                            z12 = true;
                                        }
                                        l7.a.d("Call java default handler: " + z12);
                                        if (z12 && (uncaughtExceptionHandler3 = T) != null) {
                                            uncaughtExceptionHandler3.uncaughtException(thread, th);
                                        }
                                        if (ws1.b.a() && !z24) {
                                            ws1.b.t(xs1.f.a);
                                        }
                                        V = true;
                                        if (Process.myPid() <= 0) {
                                        }
                                    } else {
                                        j3 = j2;
                                        boolean z28 = th instanceof OutOfMemoryError;
                                        w(th, str, j3, z28);
                                        l7.a.h("DEBUG", "generate java report finished");
                                        if (!ws1.b.e() && z28 && g.a.mDumpHprofDataForJavaOOM) {
                                            String name3 = new File(str).getName();
                                            String strG3 = g.g();
                                            file = new File(strG3);
                                            if (!file.exists()) {
                                                file.mkdirs();
                                            }
                                            Locale locale3 = Locale.US;
                                            String str5 = strG3 + name3 + ".hprof";
                                            l7.a.h("DEBUG", "begin dump hprof: " + str5);
                                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                                            Debug.dumpHprofData(str5);
                                            l7.a.h("DEBUG", "end dump hprof, use " + (System.currentTimeMillis() - jCurrentTimeMillis3) + " ms");
                                        }
                                        if (j3 != j2 && ws1.b.s) {
                                            JNIBridge.nativeClientCloseConnection(j3);
                                        }
                                        if (!z2) {
                                            z16 = false;
                                            z17 = false;
                                        } else if (g.a.mSyncUploadSetupCrashLogs || z24) {
                                            z16 = false;
                                            z17 = false;
                                        } else {
                                            try {
                                                E(true, false);
                                                z17 = true;
                                                z16 = false;
                                            } catch (Throwable th36) {
                                                th = th36;
                                                z15 = true;
                                                z16 = false;
                                                xs1.f.h(false, th);
                                            }
                                        }
                                        z15 = z17;
                                        if (!z15 && !z24) {
                                            Q(z16);
                                        }
                                        f.j(z16);
                                        z18 = g.a.mCallJavaDefaultHandler;
                                        if (!xs1.c.d()) {
                                            z18 = true;
                                        }
                                        l7.a.d("Call java default handler: " + z18);
                                        if (z18 && (uncaughtExceptionHandler5 = T) != null) {
                                            uncaughtExceptionHandler5.uncaughtException(thread, th);
                                        }
                                        if (ws1.b.a() && !z24) {
                                            ws1.b.t(xs1.f.a);
                                        }
                                        V = true;
                                        if (Process.myPid() <= 0) {
                                        }
                                    }
                                } else {
                                    if (z10) {
                                        str = "omit";
                                        l7.a.h("DEBUG", "omit java crash");
                                    }
                                    if (ws1.b.s) {
                                        jNativeClientCreateConnection = JNIBridge.nativeClientCreateConnection(str, LogType.JAVA_TYPE, null, 0);
                                    } else {
                                        jNativeClientCreateConnection = j2;
                                    }
                                    if (jNativeClientCreateConnection == j2) {
                                        l7.a.h("DEBUG", "skip java crash:");
                                        u(th);
                                        if (jNativeClientCreateConnection != j2 && ws1.b.s) {
                                            JNIBridge.nativeClientCloseConnection(jNativeClientCreateConnection);
                                        }
                                        if (z2) {
                                            z19 = false;
                                        } else if (g.a.mSyncUploadSetupCrashLogs || z24) {
                                            z19 = false;
                                        } else {
                                            try {
                                                E(true, false);
                                                z19 = true;
                                            } catch (Throwable th37) {
                                                th = th37;
                                                z19 = true;
                                                xs1.f.h(false, th);
                                            }
                                        }
                                        if (!z19 && !z24) {
                                            Q(false);
                                        }
                                        f.j(false);
                                        z20 = g.a.mCallJavaDefaultHandler;
                                        if (!xs1.c.d()) {
                                            z20 = true;
                                        }
                                        l7.a.d("Call java default handler: " + z20);
                                        if (z20 && (uncaughtExceptionHandler6 = T) != null) {
                                            uncaughtExceptionHandler6.uncaughtException(thread, th);
                                        }
                                        if (ws1.b.a() && !z24) {
                                            ws1.b.t(xs1.f.a);
                                        }
                                        V = true;
                                        if (Process.myPid() <= 0) {
                                        }
                                    } else if (z10) {
                                        if (jNativeClientCreateConnection != j2 && ws1.b.s) {
                                            JNIBridge.nativeClientCloseConnection(jNativeClientCreateConnection);
                                        }
                                        if (z2) {
                                            z21 = false;
                                        } else if (g.a.mSyncUploadSetupCrashLogs || z24) {
                                            z21 = false;
                                        } else {
                                            try {
                                                E(true, false);
                                                z21 = true;
                                            } catch (Throwable th38) {
                                                th = th38;
                                                z21 = true;
                                                xs1.f.h(false, th);
                                            }
                                        }
                                        if (!z21 && !z24) {
                                            Q(false);
                                        }
                                        f.j(false);
                                        z22 = g.a.mCallJavaDefaultHandler;
                                        if (!xs1.c.d()) {
                                            z22 = true;
                                        }
                                        l7.a.d("Call java default handler: " + z22);
                                        if (z22 && (uncaughtExceptionHandler7 = T) != null) {
                                            uncaughtExceptionHandler7.uncaughtException(thread, th);
                                        }
                                        if (ws1.b.a() && !z24) {
                                            ws1.b.t(xs1.f.a);
                                        }
                                        V = true;
                                        if (Process.myPid() <= 0) {
                                        }
                                    } else {
                                        j3 = jNativeClientCreateConnection;
                                        boolean z29 = th instanceof OutOfMemoryError;
                                        w(th, str, j3, z29);
                                        l7.a.h("DEBUG", "generate java report finished");
                                        if (!ws1.b.e()) {
                                            String name4 = new File(str).getName();
                                            String strG4 = g.g();
                                            file = new File(strG4);
                                            if (!file.exists()) {
                                                file.mkdirs();
                                            }
                                            Locale locale4 = Locale.US;
                                            String str6 = strG4 + name4 + ".hprof";
                                            l7.a.h("DEBUG", "begin dump hprof: " + str6);
                                            long jCurrentTimeMillis4 = System.currentTimeMillis();
                                            Debug.dumpHprofData(str6);
                                            l7.a.h("DEBUG", "end dump hprof, use " + (System.currentTimeMillis() - jCurrentTimeMillis4) + " ms");
                                        }
                                        if (j3 != j2) {
                                            JNIBridge.nativeClientCloseConnection(j3);
                                        }
                                        if (!z2) {
                                            z16 = false;
                                            z17 = false;
                                        } else if (g.a.mSyncUploadSetupCrashLogs) {
                                            z16 = false;
                                            z17 = false;
                                        } else {
                                            z16 = false;
                                            z17 = false;
                                        }
                                        z15 = z17;
                                        if (!z15) {
                                            Q(z16);
                                        }
                                        f.j(z16);
                                        z18 = g.a.mCallJavaDefaultHandler;
                                        if (!xs1.c.d()) {
                                            z18 = true;
                                        }
                                        l7.a.d("Call java default handler: " + z18);
                                        if (z18) {
                                            uncaughtExceptionHandler5.uncaughtException(thread, th);
                                        }
                                        if (ws1.b.a()) {
                                            ws1.b.t(xs1.f.a);
                                        }
                                        V = true;
                                        if (Process.myPid() <= 0) {
                                        }
                                    }
                                }
                            } catch (Throwable th39) {
                                th = th39;
                                jNativeClientCreateConnection = j2;
                            }
                        } else {
                            l7.a.g("DEBUG", "invalid crashsdk");
                            if (z2) {
                                try {
                                    if (!g.a.mSyncUploadSetupCrashLogs || z24) {
                                        z23 = false;
                                    } else {
                                        try {
                                            E(true, false);
                                            z23 = true;
                                        } catch (Throwable th40) {
                                            th = th40;
                                            z23 = true;
                                            xs1.f.h(false, th);
                                        }
                                    }
                                } catch (Throwable th41) {
                                    th = th41;
                                    z23 = false;
                                }
                            } else {
                                z23 = false;
                            }
                            if (!z23 && !z24) {
                                Q(false);
                            }
                            try {
                                f.j(false);
                            } catch (Throwable th42) {
                                xs1.f.h(false, th42);
                            }
                            try {
                                boolean z30 = g.a.mCallJavaDefaultHandler;
                                if (!xs1.c.d()) {
                                    z30 = true;
                                }
                                l7.a.d("Call java default handler: " + z30);
                                if (z30 && (uncaughtExceptionHandler8 = T) != null) {
                                    uncaughtExceptionHandler8.uncaughtException(thread, th);
                                }
                                if (ws1.b.a() && !z24) {
                                    ws1.b.t(xs1.f.a);
                                }
                            } catch (Throwable th43) {
                                xs1.f.h(false, th43);
                            }
                            V = true;
                            if (Process.myPid() > 0) {
                                Process.killProcess(Process.myPid());
                            }
                        }
                        j2 = 0;
                        jNativeClientCreateConnection = j2;
                        z3 = false;
                        try {
                            l7.a.h("DEBUG", "exception occurs while java log: " + th);
                            u(th);
                            if (!z3) {
                                l7.a.h("DEBUG", "original exception is: " + th);
                                u(th);
                            }
                        } finally {
                            if (jNativeClientCreateConnection != j2 && ws1.b.s) {
                                JNIBridge.nativeClientCloseConnection(jNativeClientCreateConnection);
                            }
                            if (z2) {
                                try {
                                    if (!g.a.mSyncUploadSetupCrashLogs || z24) {
                                        z5 = false;
                                        z6 = false;
                                    } else {
                                        try {
                                            E(true, false);
                                            z6 = true;
                                            z5 = false;
                                        } catch (Throwable th44) {
                                            th = th44;
                                            z4 = true;
                                            z5 = false;
                                            xs1.f.h(false, th);
                                            if (!z4) {
                                                Q(z5);
                                            }
                                            f.j(z5);
                                            z7 = g.a.mCallJavaDefaultHandler;
                                            if (!xs1.c.d()) {
                                                z7 = true;
                                            }
                                            l7.a.d("Call java default handler: " + z7);
                                            if (z7) {
                                                uncaughtExceptionHandler.uncaughtException(thread, th);
                                            }
                                            if (ws1.b.a()) {
                                                ws1.b.t(xs1.f.a);
                                            }
                                            V = true;
                                            if (Process.myPid() > 0) {
                                                Process.killProcess(Process.myPid());
                                            }
                                        }
                                    }
                                } catch (Throwable th45) {
                                    th = th45;
                                    z4 = false;
                                }
                            } else {
                                z5 = false;
                                z6 = false;
                            }
                            z4 = z6;
                            if (!z4 && !z24) {
                                Q(z5);
                            }
                            try {
                                f.j(z5);
                            } catch (Throwable th46) {
                                xs1.f.h(z5, th46);
                            }
                            try {
                                z7 = g.a.mCallJavaDefaultHandler;
                                if (!xs1.c.d()) {
                                    z7 = true;
                                }
                                l7.a.d("Call java default handler: " + z7);
                                if (z7 && (uncaughtExceptionHandler = T) != null) {
                                    uncaughtExceptionHandler.uncaughtException(thread, th);
                                }
                                if (ws1.b.a() && !z24) {
                                    ws1.b.t(xs1.f.a);
                                }
                            } catch (Throwable th47) {
                                xs1.f.h(false, th47);
                            }
                            V = true;
                            if (Process.myPid() > 0) {
                                Process.killProcess(Process.myPid());
                            }
                        }
                    }
                } catch (Throwable th48) {
                    th = th48;
                    z3 = false;
                    jNativeClientCreateConnection = 0;
                    j2 = 0;
                }
            } else {
                U = th;
                if (z24) {
                }
                l7.a.h("DEBUG", "begin to generate java report");
                ArrayList arrayList2 = this.a;
                it = arrayList2.iterator();
                while (it.hasNext()) {
                    xs1.f.f((FileInputStream) it.next());
                }
                arrayList2.clear();
                CustomInfo customInfo2 = g.a;
                j2 = 0;
                z9 = customInfo2.mOmitJavaCrash;
                strL0 = customInfo2.mJavaCrashLogFileName;
                if (strL0 != null) {
                    if (ws1.b.b()) {
                        str2 = LogType.JAVA_TYPE;
                    } else {
                        str2 = LogType.JAVA_TYPE;
                    }
                    strL0 = l0(str2);
                } else {
                    if (ws1.b.b()) {
                        str2 = LogType.JAVA_TYPE;
                    } else {
                        str2 = LogType.JAVA_TYPE;
                    }
                    strL0 = l0(str2);
                }
                z10 = z9;
                z3 = false;
                str = g.f() + strL0;
                if (z24) {
                    g.j();
                    if (ws1.b.a()) {
                        f.e(3, 1);
                    } else {
                        f.e(4, 1);
                    }
                    if (ws1.b.b == null) {
                        ws1.b.b = ws1.b.w("ctj");
                    }
                    new File(ws1.b.b).createNewFile();
                    if (z10) {
                        l7.a.h("DEBUG", "omit java crash");
                        if (z2) {
                            z13 = false;
                        } else if (g.a.mSyncUploadSetupCrashLogs) {
                            z13 = false;
                        } else {
                            z13 = false;
                        }
                        if (!z13) {
                            Q(false);
                        }
                        f.j(false);
                        z14 = g.a.mCallJavaDefaultHandler;
                        if (!xs1.c.d()) {
                            z14 = true;
                        }
                        l7.a.d("Call java default handler: " + z14);
                        if (z14) {
                            uncaughtExceptionHandler4.uncaughtException(thread, th);
                        }
                        if (ws1.b.a()) {
                            ws1.b.t(xs1.f.a);
                        }
                        V = true;
                        if (Process.myPid() <= 0) {
                        }
                    } else if (Z(LogType.JAVA_TYPE)) {
                        l7.a.h("DEBUG", "java log sample miss");
                        if (z2) {
                            z11 = false;
                        } else if (g.a.mSyncUploadSetupCrashLogs) {
                            z11 = false;
                        } else {
                            z11 = false;
                        }
                        if (!z11) {
                            Q(false);
                        }
                        f.j(false);
                        z12 = g.a.mCallJavaDefaultHandler;
                        if (!xs1.c.d()) {
                            z12 = true;
                        }
                        l7.a.d("Call java default handler: " + z12);
                        if (z12) {
                            uncaughtExceptionHandler3.uncaughtException(thread, th);
                        }
                        if (ws1.b.a()) {
                            ws1.b.t(xs1.f.a);
                        }
                        V = true;
                        if (Process.myPid() <= 0) {
                        }
                    } else {
                        j3 = j2;
                        boolean z210 = th instanceof OutOfMemoryError;
                        w(th, str, j3, z210);
                        l7.a.h("DEBUG", "generate java report finished");
                        if (!ws1.b.e()) {
                            String name5 = new File(str).getName();
                            String strG5 = g.g();
                            file = new File(strG5);
                            if (!file.exists()) {
                                file.mkdirs();
                            }
                            Locale locale5 = Locale.US;
                            String str7 = strG5 + name5 + ".hprof";
                            l7.a.h("DEBUG", "begin dump hprof: " + str7);
                            long jCurrentTimeMillis5 = System.currentTimeMillis();
                            Debug.dumpHprofData(str7);
                            l7.a.h("DEBUG", "end dump hprof, use " + (System.currentTimeMillis() - jCurrentTimeMillis5) + " ms");
                        }
                        if (j3 != j2) {
                            JNIBridge.nativeClientCloseConnection(j3);
                        }
                        if (!z2) {
                            z16 = false;
                            z17 = false;
                        } else if (g.a.mSyncUploadSetupCrashLogs) {
                            z16 = false;
                            z17 = false;
                        } else {
                            z16 = false;
                            z17 = false;
                        }
                        z15 = z17;
                        if (!z15) {
                            Q(z16);
                        }
                        f.j(z16);
                        z18 = g.a.mCallJavaDefaultHandler;
                        if (!xs1.c.d()) {
                            z18 = true;
                        }
                        l7.a.d("Call java default handler: " + z18);
                        if (z18) {
                            uncaughtExceptionHandler5.uncaughtException(thread, th);
                        }
                        if (ws1.b.a()) {
                            ws1.b.t(xs1.f.a);
                        }
                        V = true;
                        if (Process.myPid() <= 0) {
                        }
                    }
                } else {
                    if (z10) {
                        str = "omit";
                        l7.a.h("DEBUG", "omit java crash");
                    }
                    if (ws1.b.s) {
                        jNativeClientCreateConnection = JNIBridge.nativeClientCreateConnection(str, LogType.JAVA_TYPE, null, 0);
                    } else {
                        jNativeClientCreateConnection = j2;
                    }
                    if (jNativeClientCreateConnection == j2) {
                        l7.a.h("DEBUG", "skip java crash:");
                        u(th);
                        if (jNativeClientCreateConnection != j2) {
                            JNIBridge.nativeClientCloseConnection(jNativeClientCreateConnection);
                        }
                        if (z2) {
                            z19 = false;
                        } else if (g.a.mSyncUploadSetupCrashLogs) {
                            z19 = false;
                        } else {
                            z19 = false;
                        }
                        if (!z19) {
                            Q(false);
                        }
                        f.j(false);
                        z20 = g.a.mCallJavaDefaultHandler;
                        if (!xs1.c.d()) {
                            z20 = true;
                        }
                        l7.a.d("Call java default handler: " + z20);
                        if (z20) {
                            uncaughtExceptionHandler6.uncaughtException(thread, th);
                        }
                        if (ws1.b.a()) {
                            ws1.b.t(xs1.f.a);
                        }
                        V = true;
                        if (Process.myPid() <= 0) {
                        }
                    } else if (z10) {
                        if (jNativeClientCreateConnection != j2) {
                            JNIBridge.nativeClientCloseConnection(jNativeClientCreateConnection);
                        }
                        if (z2) {
                            z21 = false;
                        } else if (g.a.mSyncUploadSetupCrashLogs) {
                            z21 = false;
                        } else {
                            z21 = false;
                        }
                        if (!z21) {
                            Q(false);
                        }
                        f.j(false);
                        z22 = g.a.mCallJavaDefaultHandler;
                        if (!xs1.c.d()) {
                            z22 = true;
                        }
                        l7.a.d("Call java default handler: " + z22);
                        if (z22) {
                            uncaughtExceptionHandler7.uncaughtException(thread, th);
                        }
                        if (ws1.b.a()) {
                            ws1.b.t(xs1.f.a);
                        }
                        V = true;
                        if (Process.myPid() <= 0) {
                        }
                    } else {
                        j3 = jNativeClientCreateConnection;
                        boolean z211 = th instanceof OutOfMemoryError;
                        w(th, str, j3, z211);
                        l7.a.h("DEBUG", "generate java report finished");
                        if (!ws1.b.e()) {
                            String name6 = new File(str).getName();
                            String strG6 = g.g();
                            file = new File(strG6);
                            if (!file.exists()) {
                                file.mkdirs();
                            }
                            Locale locale6 = Locale.US;
                            String str8 = strG6 + name6 + ".hprof";
                            l7.a.h("DEBUG", "begin dump hprof: " + str8);
                            long jCurrentTimeMillis6 = System.currentTimeMillis();
                            Debug.dumpHprofData(str8);
                            l7.a.h("DEBUG", "end dump hprof, use " + (System.currentTimeMillis() - jCurrentTimeMillis6) + " ms");
                        }
                        if (j3 != j2) {
                            JNIBridge.nativeClientCloseConnection(j3);
                        }
                        if (!z2) {
                            z16 = false;
                            z17 = false;
                        } else if (g.a.mSyncUploadSetupCrashLogs) {
                            z16 = false;
                            z17 = false;
                        } else {
                            z16 = false;
                            z17 = false;
                        }
                        z15 = z17;
                        if (!z15) {
                            Q(z16);
                        }
                        f.j(z16);
                        z18 = g.a.mCallJavaDefaultHandler;
                        if (!xs1.c.d()) {
                            z18 = true;
                        }
                        l7.a.d("Call java default handler: " + z18);
                        if (z18) {
                            uncaughtExceptionHandler5.uncaughtException(thread, th);
                        }
                        if (ws1.b.a()) {
                            ws1.b.t(xs1.f.a);
                        }
                        V = true;
                        if (Process.myPid() <= 0) {
                        }
                    }
                }
            }
        } catch (Throwable th49) {
            th = th49;
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        t(thread, th, false);
    }

    public static class a extends OutputStream {
        public final long a;
        public final FileOutputStream b;
        public int c = 0;
        public int d = 0;
        public boolean e = false;

        public a(long j, FileOutputStream fileOutputStream) {
            this.a = j;
            this.b = fileOutputStream;
        }

        public final void f() {
            try {
                if (this.d - this.c > 0) {
                    i("\n");
                    i("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
                }
                int i = g.a.mLogMaxBytesLimit;
                Locale locale = Locale.US;
                i("Full: " + this.d + " bytes, write: " + this.c + " bytes, limit: " + i + " bytes, reject: " + (this.d - this.c) + " bytes.\n");
            } catch (Throwable th) {
                xs1.f.h(false, th);
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0018  */
        public final void h(int i, int i2, byte[] bArr) throws IOException {
            int i3;
            this.d += i2;
            if (this.e) {
                return;
            }
            int i4 = g.a.mLogMaxBytesLimit;
            if (i4 > 0) {
                int i5 = this.c;
                if (i5 + i2 > i4) {
                    i3 = i4 - i5;
                } else {
                    i3 = i2;
                }
            } else {
                i3 = i2;
            }
            this.c += i3;
            long j = this.a;
            if (j != 0) {
                String str = new String(bArr, i, i3);
                if (ws1.b.s) {
                    JNIBridge.nativeClientWriteData(j, str);
                }
            } else {
                this.b.write(bArr, i, i3);
            }
            if (i3 < i2) {
                this.e = true;
            }
        }

        public final void i(String str) throws IOException {
            if (e.h && e.e()) {
                l7.a.h("DEBUG", str);
            }
            long j = this.a;
            if (j == 0) {
                this.b.write(str.getBytes("UTF-8"));
            } else if (ws1.b.s) {
                JNIBridge.nativeClientWriteData(j, str);
            }
        }

        @Override // java.io.OutputStream
        public final void write(int i) throws IOException {
            if (e.h && e.e()) {
                l7.a.h("DEBUG", String.format(Locale.US, "%c", Integer.valueOf(i)));
            }
            long j = this.a;
            if (j != 0) {
                String str = String.format(Locale.US, "%c", Integer.valueOf(i));
                if (ws1.b.s) {
                    JNIBridge.nativeClientWriteData(j, str);
                }
            } else {
                this.b.write(i);
            }
            this.c++;
            this.d++;
        }

        @Override // java.io.OutputStream
        public final void write(byte[] bArr) throws IOException {
            if (e.h && e.e() && (bArr.length != 1 || bArr[0] != 10)) {
                try {
                    l7.a.h("DEBUG", new String(bArr));
                } catch (Throwable unused) {
                }
            }
            h(0, bArr.length, bArr);
        }

        @Override // java.io.OutputStream
        public final void write(byte[] bArr, int i, int i2) throws IOException {
            if (e.h && e.e()) {
                byte[] bArr2 = new byte[i2];
                System.arraycopy(bArr, i, bArr2, 0, i2);
                if (i2 != 1 || bArr2[0] != 10) {
                    try {
                        l7.a.h("DEBUG", new String(bArr2));
                    } catch (Throwable unused) {
                    }
                }
            }
            h(i, i2, bArr);
        }
    }
}
