package com.alibaba.wireless.security.framework;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import android.taobao.windvane.extra.uc.v;
import android.text.TextUtils;
import aq0.a0;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alibaba.wireless.security.framework.utils.FLOG;
import com.alibaba.wireless.security.framework.utils.UserTrackMethodJniBridge;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import dalvik.system.DexClassLoader;
import dalvik.system.PathClassLoader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class d implements ISGPluginManager {
    private static Boolean t = null;
    private static Boolean u = null;
    private static String[] v = {"armeabi", "armeabi-v7a", "x86", "arm64-v8a", "x86_64"};
    private static String w = null;
    private static volatile boolean x = true;
    private List<Runnable> b;
    private Context c;
    private HandlerThread a = null;
    private final ConcurrentHashMap<String, com.alibaba.wireless.security.framework.c> d = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<Class, Object> e = new ConcurrentHashMap<>();
    private IRouterComponent f = null;
    com.alibaba.wireless.security.framework.utils.b g = null;
    private boolean h = true;
    private String i = null;
    private String j = null;
    private volatile com.alibaba.wireless.security.framework.b k = null;
    private boolean l = false;
    private boolean m = false;
    private boolean n = false;
    private boolean o = true;
    private boolean p = false;
    private File q = null;
    private File r = null;
    private File s = null;

    public class a implements Runnable {
        final /* synthetic */ File a;
        final /* synthetic */ String b;

        public a(File file, String str) {
            this.a = file;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            File filesDir;
            File[] fileArrListFiles;
            File[] fileArrListFiles2;
            try {
                File file = this.a;
                if (file != null && file.isDirectory() && (fileArrListFiles2 = this.a.listFiles()) != null && fileArrListFiles2.length > 0) {
                    for (File file2 : fileArrListFiles2) {
                        if (file2.isDirectory() && file2.getName().startsWith("app_") && !file2.getName().equals(this.b)) {
                            d.this.a(file2);
                        } else if (file2.getName().startsWith("libsg")) {
                            file2.delete();
                        }
                    }
                }
                if (d.this.c == null || (filesDir = d.this.c.getFilesDir()) == null || !filesDir.isDirectory() || (fileArrListFiles = filesDir.listFiles()) == null || fileArrListFiles.length <= 0) {
                    return;
                }
                for (File file3 : fileArrListFiles) {
                    if (file3.getName().startsWith("libsecuritysdk")) {
                        file3.delete();
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;

        public b(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                d.this.d(this.a, this.b, true);
            } catch (SecException e) {
                FLOG.w("load weak dependency notDelay", e);
            }
        }
    }

    public class c implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;

        public c(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                d.this.d(this.a, this.b, true);
            } catch (SecException e) {
                FLOG.w("load weak dependency", e);
            }
        }
    }

    /* JADX INFO: renamed from: com.alibaba.wireless.security.framework.d$d, reason: collision with other inner class name */
    public class RunnableC0016d implements Runnable {
        public RunnableC0016d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.h();
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (d.this.a != null) {
                FLOG.w("quitSafely");
                d.this.a.quitSafely();
            }
        }
    }

    public class f implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ int b;

        public f(String str, int i) {
            this.a = str;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.a(100048, SecExceptionCode.SEC_ERROR_INIT_DELAY_REPORT_ERROR, "Dynamic update rejected", "Arch=" + this.a, "DeployVersion=" + this.b, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING);
        }
    }

    public class g implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ File b;
        final /* synthetic */ File c;

        public g(String str, File file, File file2) {
            this.a = str;
            this.b = file;
            this.c = file2;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.a(100179, 4, "updInfo=" + this.a, this.b.getAbsolutePath(), this.c.getAbsolutePath(), InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING);
        }
    }

    public class h implements Runnable {
        final /* synthetic */ File a;

        public h(File file) {
            this.a = file;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.a(100179, 4, this.a.getAbsolutePath(), InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING);
        }
    }

    public class i implements Runnable {
        final /* synthetic */ File a;

        public i(File file) {
            this.a = file;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.a(100179, 2, this.a.getAbsolutePath(), InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING);
        }
    }

    public static class j {
        File a;
        File b;
        File c;
        boolean d;

        public j(File file, File file2, File file3, boolean z) {
            this.a = file;
            this.b = file2;
            this.c = file3;
            this.d = z;
        }
    }

    private int b(String str, String str2) {
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        int length = strArrSplit.length < strArrSplit2.length ? strArrSplit.length : strArrSplit2.length;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = Integer.parseInt(strArrSplit[i2]);
            int i4 = Integer.parseInt(strArrSplit2[i2]);
            if (i3 > i4) {
                return 1;
            }
            if (i3 < i4) {
                return -1;
            }
        }
        return 0;
    }

    private void f() throws SecException {
        File fileA = a(this.c);
        this.q = fileA;
        if (fileA != null) {
            Context context = this.c;
            StringBuilder sb = new StringBuilder();
            sb.append(this.q);
            this.g = new com.alibaba.wireless.security.framework.utils.b(context, a0.b(sb, File.separator, "lock.lock"));
            this.k = b();
            this.s = a(this.c, this.k);
        }
    }

    private boolean g() {
        if (t == null) {
            t = Boolean.valueOf(new File(e(), ".sgdynkp").isFile());
            u = Boolean.valueOf(new File(e(), ".sgcpuv").isFile());
        }
        return t.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        List<Runnable> list = this.b;
        if (list != null) {
            try {
                Iterator<Runnable> it = list.iterator();
                while (it.hasNext()) {
                    it.next().run();
                }
            } catch (Exception unused) {
            }
            this.b.clear();
        }
    }

    private String i() {
        StringBuilder sb = new StringBuilder();
        File file = this.q;
        if (file != null && file.exists() && file.isDirectory()) {
            try {
                sb.append("[");
                File[] fileArrListFiles = file.listFiles();
                for (int i2 = 0; fileArrListFiles != null && i2 < fileArrListFiles.length; i2++) {
                    File file2 = fileArrListFiles[i2];
                    if (file2.getName().startsWith("libsg") && (file2.getName().endsWith("zip") || file2.getName().endsWith(".so"))) {
                        sb.append(file2.getName());
                        sb.append("(");
                        sb.append(e(file2) + " , ");
                        sb.append(file2.length());
                        sb.append(") , ");
                    }
                }
                sb.append("]");
            } catch (Throwable unused) {
            }
        } else {
            sb.append("not exists!");
        }
        return sb.toString();
    }

    public File d() {
        return this.q;
    }

    public File e() {
        return this.r;
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginManager
    public <T> T getInterface(Class<T> cls) throws SecException {
        return (T) a(cls);
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginManager
    public String getMainPluginName() {
        return "main";
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginManager
    public ISGPluginInfo getPluginInfo(String str) throws SecException {
        FLOG.i("MockTaobaoChannel - getPluginInfo: " + str);
        return c(str, InitSecurityBridge.BLANK_STRING, true);
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginManager
    public IRouterComponent getRouter() {
        return this.f;
    }

    private PackageInfo a(String str, j jVar, String str2) throws SecException {
        PackageInfo packageArchiveInfo;
        String strD = InitSecurityBridge.BLANK_STRING;
        try {
            packageArchiveInfo = this.c.getPackageManager().getPackageArchiveInfo(jVar.a.getAbsolutePath(), SecExceptionCode.SEC_ERROR_INIT_PACKAGE_EXCEPTION_ERROR);
        } catch (Throwable th) {
            String strA = d8.b.a(InitSecurityBridge.BLANK_STRING, th);
            String strD2 = d(jVar.a.getAbsolutePath() + InitSecurityBridge.BLANK_STRING);
            File file = jVar.c;
            a(100043, SecExceptionCode.SEC_ERROR_INIT_PACKAGE_EXCEPTION_ERROR, "getPackageArchiveInfo failed", strA, strD2, file != null ? d(file.getAbsolutePath()) : InitSecurityBridge.BLANK_STRING, str2);
            if (jVar.a.exists() && !e(jVar.a)) {
                jVar.a.delete();
            }
            packageArchiveInfo = null;
        }
        if (packageArchiveInfo != null) {
            return packageArchiveInfo;
        }
        String str3 = str + "[" + str2 + "]";
        String strD3 = d(jVar.a.getAbsolutePath());
        File file2 = jVar.c;
        if (file2 != null) {
            strD = d(file2.getAbsolutePath());
        }
        a(100043, SecExceptionCode.SEC_ERROR_INIT_PACKAGE_NULL_ERROR, "packageInfo == null", str3, strD3, strD, i());
        throw new SecException(SecExceptionCode.SEC_ERROR_INIT_PACKAGE_NULL_ERROR);
    }

    private com.alibaba.wireless.security.framework.b b() throws Throwable {
        com.alibaba.wireless.security.framework.b bVarA;
        com.alibaba.wireless.security.framework.b bVarA2;
        String strA;
        File file = new File(this.q, "update.config");
        File file2 = new File(this.q, "init.config");
        if (this.l) {
            if (!file2.isFile() && g()) {
                a();
            }
            bVarA = com.alibaba.wireless.security.framework.b.a(file);
            if (bVarA != null) {
                try {
                    this.g.a();
                    file2.delete();
                    file.renameTo(file2);
                } catch (Throwable th) {
                    this.g.c();
                    throw th;
                }
            } else {
                bVarA2 = com.alibaba.wireless.security.framework.b.a(file2);
            }
            if (bVarA2 != null || (strA = com.alibaba.wireless.security.framework.utils.a.a(new File(this.q, "dyInit.config"))) == null || !strA.equals(Integer.toString(bVarA2.b()))) {
                return bVarA2;
            }
            this.b.add(new f(bVarA2.c(), bVarA2.b()));
            return null;
        }
        try {
            this.g.a();
            bVarA = com.alibaba.wireless.security.framework.b.a(file2);
        } catch (Throwable th2) {
            this.g.c();
            throw th2;
        }
        this.g.c();
        bVarA2 = bVarA;
        return bVarA2 != null ? bVarA2 : bVarA2;
    }

    private ISGPluginInfo c(String str, String str2, boolean z) throws SecException {
        File file;
        StringBuilder sb;
        String strD;
        if (this.o && this.m && this.d.get(getMainPluginName()) != null) {
            return this.d.get(str);
        }
        String str3 = FLOG.get_currentFuncName();
        long j2 = FLOG.get_currentTime();
        com.alibaba.wireless.security.framework.c cVar = this.d.get(str);
        if (cVar != null) {
            return cVar;
        }
        SGApmMonitorManager.getInstance().monitorStart(str);
        ApmMonitorAdapter.jstageStart(str, "2");
        synchronized (d.class) {
            try {
                com.alibaba.wireless.security.framework.c cVar2 = this.d.get(str);
                if (cVar2 != null) {
                    return cVar2;
                }
                File file2 = this.q;
                if (file2 == null || !file2.exists()) {
                    f();
                }
                ApmMonitorAdapter.jstageEnd(str, "2");
                ApmMonitorAdapter.jstageStart(str, "0");
                j jVarB = b(str, str2, z);
                ApmMonitorAdapter.jstageEnd(str, "0");
                if (jVarB != null && (file = jVarB.a) != null && file.exists()) {
                    FLOG.printTimeCost(str, str3, "getPluginFile", j2);
                    long j3 = FLOG.get_currentTime();
                    ApmMonitorAdapter.jstageStart(str, "1");
                    com.alibaba.wireless.security.framework.c cVarA = a(str, jVarB, this.c, str2);
                    ApmMonitorAdapter.jstageEnd(str, "1");
                    if (this.o && this.m && !getMainPluginName().equals(str)) {
                        cVarA = this.d.get(str);
                    } else {
                        if (cVarA == null) {
                            if (jVarB.c != null) {
                                sb = new StringBuilder();
                                sb.append("src:");
                                strD = d(jVarB.c.getAbsolutePath());
                            } else {
                                sb = new StringBuilder();
                                sb.append("zipfile:");
                                strD = d(jVarB.a.getAbsolutePath());
                            }
                            sb.append(strD);
                            a(100044, 110, InitSecurityBridge.BLANK_STRING, str, str2, sb.toString(), InitSecurityBridge.BLANK_STRING);
                            throw new SecException(str, 111);
                        }
                        FLOG.printTimeCost(str, str3, "loadApk", j3);
                        this.d.put(str, cVarA);
                        String str4 = str + "(" + cVarA.getVersion() + ")";
                        String strA = cVarA.a("weakdependencies");
                        String strA2 = com.alibaba.wireless.security.framework.utils.f.a(this.c, "android_sg_load_opt") ? cVarA.a("weakdependenciesNotDelay") : null;
                        if (str2.length() != 0) {
                            str4 = str2 + "->" + str4;
                        }
                        FLOG.w(str + " weakdependencies: " + strA);
                        FLOG.w(str + " weakdependenciesNotDelay: " + strA2);
                        Looper looperMyLooper = Looper.myLooper();
                        if (looperMyLooper == null || looperMyLooper == Looper.getMainLooper()) {
                            FLOG.w("looper of current thread is null, try to create a new thread with a looper");
                            if (this.a == null) {
                                HandlerThread handlerThread = new HandlerThread("SGBackgroud");
                                this.a = handlerThread;
                                handlerThread.setPriority(10);
                                this.a.start();
                            }
                            looperMyLooper = this.a.getLooper();
                        }
                        if (looperMyLooper != null) {
                            Handler handler = new Handler(looperMyLooper);
                            if (strA2 != null && strA2.trim().length() != 0) {
                                handler.post(new b(strA2, str4));
                            }
                            if (strA != null && strA.trim().length() != 0) {
                                handler.postDelayed(new c(strA, str4), 60000L);
                            }
                            handler.postDelayed(new RunnableC0016d(), 10000L);
                            handler.postDelayed(new e(), 60000L);
                            SGApmMonitorManager.getInstance().monitorEnd(str);
                            if (SGApmMonitorManager.getInstance().isAllPluginLoaded()) {
                                SGApmMonitorManager.getInstance().monitorEnd("plugin");
                            }
                            return cVarA;
                        }
                        FLOG.w("looper is still null");
                    }
                    return cVarA;
                }
                if (!z) {
                    return null;
                }
                String str5 = "plugin " + str + " not existed";
                if (str2.length() != 0) {
                    str5 = str5 + ", depended by " + str2;
                }
                a(100044, 110, InitSecurityBridge.BLANK_STRING, str, str2, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING);
                throw new SecException(str5, 110);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private String d(String str) {
        if (str == null || str.length() <= 0) {
            return InitSecurityBridge.BLANK_STRING;
        }
        File file = new File(str);
        StringBuilder sbA = m0.b.a(str);
        if (e(file)) {
            sbA.append("->");
            try {
                sbA.append(file.getCanonicalPath());
            } catch (Throwable unused) {
            }
        }
        sbA.append('[');
        sbA.append("exists:" + file.exists() + ",");
        sbA.append("size:" + file.length() + ",");
        sbA.append("canRead:" + file.canRead() + ",");
        sbA.append("canWrite:" + file.canWrite() + ",");
        sbA.append("totalSpace:" + file.getTotalSpace() + ",");
        sbA.append("freeSpace:" + file.getFreeSpace() + ",");
        sbA.append(']');
        return sbA.toString();
    }

    private boolean e(File file) {
        try {
            File canonicalFile = file.getCanonicalFile();
            if (canonicalFile == null) {
                return false;
            }
            File parentFile = file.getParentFile();
            File parentFile2 = canonicalFile.getParentFile();
            return ((parentFile == null || parentFile2 == null || parentFile.getCanonicalPath().equals(parentFile2.getCanonicalPath())) && file.getName().equals(canonicalFile.getName())) ? false : true;
        } catch (Throwable th) {
            FLOG.w(InitSecurityBridge.BLANK_STRING, th);
            a(100047, 0, th.toString(), file.getAbsolutePath(), InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0041  */
    /* JADX WARN: Multi-variable type inference failed */
    private j b(String str, String str2, boolean z) throws SecException {
        File fileB;
        File fileB2;
        boolean z2;
        j jVar;
        j jVar2;
        String absolutePath;
        int i2 = 0;
        if (this.s != null) {
            fileB = new File(this.s, android.taobao.windvane.extra.uc.i.b("libsg", str, ".so"));
            if (!fileB.exists() || (u.booleanValue() && !b(str, fileB))) {
                fileB = null;
                fileB2 = null;
            } else {
                fileB2 = b(this.s);
                z2 = fileB2 != this.s;
            }
        } else {
            fileB = null;
            fileB2 = null;
        }
        if (fileB2 == null) {
            fileB2 = b(this.q);
            z2 = fileB2 != this.q;
        }
        if (!z2) {
            this.g.a();
        }
        if (fileB == null) {
            try {
                fileB = b(str);
                if (!d(fileB)) {
                    fileB = null;
                }
            } finally {
                if (!z2) {
                    this.g.c();
                }
            }
        }
        if (fileB != null && (absolutePath = fileB.getAbsolutePath()) != null && absolutePath.contains("!/")) {
            String[] strArrSplit = absolutePath.split("!/", 2);
            String str3 = strArrSplit[0];
            String str4 = strArrSplit[1];
            String[] strArr = v;
            int length = strArr.length;
            while (true) {
                if (i2 >= length) {
                    jVar = null;
                    break;
                }
                String str5 = strArr[i2];
                StringBuilder sb = new StringBuilder();
                jVar = null;
                sb.append("lib");
                String str6 = File.separator;
                sb.append(str6);
                sb.append(str5);
                sb.append(str6);
                sb.append("libsg");
                sb.append(str);
                sb.append(".so");
                if (sb.toString().equals(str4)) {
                    w = str5;
                    fileB = a(str, fileB2, str3, str4);
                    break;
                }
                i2++;
            }
        } else {
            jVar = null;
            break;
        }
        if (fileB == null) {
            fileB = c(str);
        }
        if (fileB == null && z) {
            fileB = a(str, fileB2);
        }
        if (fileB == null) {
            return jVar;
        }
        if (fileB.getAbsolutePath().endsWith(".zip")) {
            jVar2 = new j(fileB, fileB2, jVar, z2);
        } else {
            j jVar3 = jVar;
            if (com.alibaba.wireless.security.framework.utils.e.b()) {
                jVar2 = new j(fileB, fileB2, fileB, z2);
            } else {
                File file = new File(fileB2, "libsg" + str + "_" + fileB.lastModified() + ".zip");
                if (file.exists() && e(file) && !c(file, fileB)) {
                    jVar2 = new j(file, fileB2, fileB, z2);
                } else {
                    file.delete();
                    if (b(fileB, file)) {
                        jVar2 = new j(file, fileB2, fileB, z2);
                    } else {
                        File file2 = new File(fileB2, "libsg" + str + "_cp" + fileB.lastModified() + ".zip");
                        jVar2 = ((file2.exists() && file2.length() == fileB.length()) || a(fileB, file2)) ? new j(file2, fileB2, fileB, z2) : jVar3;
                    }
                }
            }
        }
        return jVar2;
    }

    private File c(String str) {
        String str2 = this.i;
        if (str2 == null) {
            try {
                str2 = this.c.getApplicationInfo().nativeLibraryDir;
            } catch (Throwable unused) {
            }
        }
        if (str2 != null && str2.length() > 0) {
            File file = new File(android.taobao.windvane.jsbridge.a.a(m0.b.a(str2), File.separator, "libsg", str, ".so"));
            if (file.exists()) {
                return file;
            }
        }
        return null;
    }

    private boolean d(File file) {
        if (file == null) {
            return false;
        }
        try {
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null && absolutePath.length() > 0) {
                return com.alibaba.wireless.security.framework.utils.e.c(this.c) || !absolutePath.startsWith("/system/");
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x027f A[Catch: all -> 0x0165, TryCatch #27 {all -> 0x0165, blocks: (B:53:0x0153, B:55:0x015d, B:62:0x0180, B:64:0x018a, B:68:0x019b, B:70:0x019e, B:73:0x01ac, B:75:0x01b2, B:93:0x024c, B:97:0x0265, B:99:0x0269, B:100:0x027b, B:102:0x0292, B:103:0x02a9, B:101:0x027f, B:96:0x0253), top: B:359:0x0153 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:115:0x0317  */
    /* JADX WARN: Code duplicated, block: B:119:0x0321 A[Catch: all -> 0x034e, TryCatch #19 {all -> 0x034e, blocks: (B:112:0x0310, B:116:0x0319, B:120:0x0334, B:122:0x0338, B:123:0x034a, B:127:0x0367, B:128:0x037e, B:126:0x0354, B:119:0x0321, B:138:0x03a3, B:142:0x03be, B:144:0x03c2, B:145:0x03d4, B:147:0x03eb, B:148:0x0402, B:146:0x03d8, B:141:0x03ab, B:160:0x047f), top: B:356:0x0310 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x0338 A[Catch: all -> 0x034e, TryCatch #19 {all -> 0x034e, blocks: (B:112:0x0310, B:116:0x0319, B:120:0x0334, B:122:0x0338, B:123:0x034a, B:127:0x0367, B:128:0x037e, B:126:0x0354, B:119:0x0321, B:138:0x03a3, B:142:0x03be, B:144:0x03c2, B:145:0x03d4, B:147:0x03eb, B:148:0x0402, B:146:0x03d8, B:141:0x03ab, B:160:0x047f), top: B:356:0x0310 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x0354 A[Catch: all -> 0x034e, TryCatch #19 {all -> 0x034e, blocks: (B:112:0x0310, B:116:0x0319, B:120:0x0334, B:122:0x0338, B:123:0x034a, B:127:0x0367, B:128:0x037e, B:126:0x0354, B:119:0x0321, B:138:0x03a3, B:142:0x03be, B:144:0x03c2, B:145:0x03d4, B:147:0x03eb, B:148:0x0402, B:146:0x03d8, B:141:0x03ab, B:160:0x047f), top: B:356:0x0310 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x037f  */
    /* JADX WARN: Code duplicated, block: B:135:0x0389  */
    /* JADX WARN: Code duplicated, block: B:137:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:141:0x03ab A[Catch: all -> 0x034e, TryCatch #19 {all -> 0x034e, blocks: (B:112:0x0310, B:116:0x0319, B:120:0x0334, B:122:0x0338, B:123:0x034a, B:127:0x0367, B:128:0x037e, B:126:0x0354, B:119:0x0321, B:138:0x03a3, B:142:0x03be, B:144:0x03c2, B:145:0x03d4, B:147:0x03eb, B:148:0x0402, B:146:0x03d8, B:141:0x03ab, B:160:0x047f), top: B:356:0x0310 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x03c2 A[Catch: all -> 0x034e, TryCatch #19 {all -> 0x034e, blocks: (B:112:0x0310, B:116:0x0319, B:120:0x0334, B:122:0x0338, B:123:0x034a, B:127:0x0367, B:128:0x037e, B:126:0x0354, B:119:0x0321, B:138:0x03a3, B:142:0x03be, B:144:0x03c2, B:145:0x03d4, B:147:0x03eb, B:148:0x0402, B:146:0x03d8, B:141:0x03ab, B:160:0x047f), top: B:356:0x0310 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x03d8 A[Catch: all -> 0x034e, TryCatch #19 {all -> 0x034e, blocks: (B:112:0x0310, B:116:0x0319, B:120:0x0334, B:122:0x0338, B:123:0x034a, B:127:0x0367, B:128:0x037e, B:126:0x0354, B:119:0x0321, B:138:0x03a3, B:142:0x03be, B:144:0x03c2, B:145:0x03d4, B:147:0x03eb, B:148:0x0402, B:146:0x03d8, B:141:0x03ab, B:160:0x047f), top: B:356:0x0310 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x0403  */
    /* JADX WARN: Code duplicated, block: B:156:0x0463  */
    /* JADX WARN: Code duplicated, block: B:157:0x0466 A[Catch: all -> 0x04c1, TryCatch #6 {all -> 0x04c1, blocks: (B:152:0x043f, B:154:0x045d, B:158:0x047b, B:163:0x04ac, B:164:0x04c0, B:162:0x0495, B:157:0x0466), top: B:336:0x043f }] */
    /* JADX WARN: Code duplicated, block: B:160:0x047f A[Catch: all -> 0x034e, TRY_ENTER, TRY_LEAVE, TryCatch #19 {all -> 0x034e, blocks: (B:112:0x0310, B:116:0x0319, B:120:0x0334, B:122:0x0338, B:123:0x034a, B:127:0x0367, B:128:0x037e, B:126:0x0354, B:119:0x0321, B:138:0x03a3, B:142:0x03be, B:144:0x03c2, B:145:0x03d4, B:147:0x03eb, B:148:0x0402, B:146:0x03d8, B:141:0x03ab, B:160:0x047f), top: B:356:0x0310 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x0495 A[Catch: all -> 0x04c1, TRY_ENTER, TryCatch #6 {all -> 0x04c1, blocks: (B:152:0x043f, B:154:0x045d, B:158:0x047b, B:163:0x04ac, B:164:0x04c0, B:162:0x0495, B:157:0x0466), top: B:336:0x043f }] */
    /* JADX WARN: Code duplicated, block: B:174:0x04f2 A[Catch: SecException -> 0x051a, IllegalAccessException -> 0x0520, InstantiationException -> 0x0524, all -> 0x05c2, TryCatch #7 {all -> 0x05c2, blocks: (B:172:0x04ec, B:174:0x04f2, B:175:0x04f4, B:177:0x04fe, B:179:0x0502, B:180:0x0504, B:195:0x0526, B:197:0x052e, B:198:0x0530), top: B:338:0x04ec }] */
    /* JADX WARN: Code duplicated, block: B:177:0x04fe A[Catch: SecException -> 0x051a, IllegalAccessException -> 0x0520, InstantiationException -> 0x0524, all -> 0x05c2, TryCatch #7 {all -> 0x05c2, blocks: (B:172:0x04ec, B:174:0x04f2, B:175:0x04f4, B:177:0x04fe, B:179:0x0502, B:180:0x0504, B:195:0x0526, B:197:0x052e, B:198:0x0530), top: B:338:0x04ec }] */
    /* JADX WARN: Code duplicated, block: B:179:0x0502 A[Catch: SecException -> 0x051a, IllegalAccessException -> 0x0520, InstantiationException -> 0x0524, all -> 0x05c2, TryCatch #7 {all -> 0x05c2, blocks: (B:172:0x04ec, B:174:0x04f2, B:175:0x04f4, B:177:0x04fe, B:179:0x0502, B:180:0x0504, B:195:0x0526, B:197:0x052e, B:198:0x0530), top: B:338:0x04ec }] */
    /* JADX WARN: Code duplicated, block: B:184:0x050e  */
    /* JADX WARN: Code duplicated, block: B:197:0x052e A[Catch: SecException -> 0x051a, IllegalAccessException -> 0x0520, InstantiationException -> 0x0524, all -> 0x05c2, TryCatch #7 {all -> 0x05c2, blocks: (B:172:0x04ec, B:174:0x04f2, B:175:0x04f4, B:177:0x04fe, B:179:0x0502, B:180:0x0504, B:195:0x0526, B:197:0x052e, B:198:0x0530), top: B:338:0x04ec }] */
    /* JADX WARN: Code duplicated, block: B:200:0x0538  */
    /* JADX WARN: Code duplicated, block: B:203:0x053e A[Catch: all -> 0x0549, TRY_LEAVE, TryCatch #15 {all -> 0x0549, blocks: (B:201:0x053a, B:203:0x053e), top: B:350:0x053a }] */
    /* JADX WARN: Code duplicated, block: B:205:0x0549  */
    /* JADX WARN: Code duplicated, block: B:208:0x054f A[Catch: all -> 0x055e, SecException -> 0x0564, IllegalAccessException -> 0x056b, InstantiationException -> 0x0570, TryCatch #35 {SecException -> 0x0564, IllegalAccessException -> 0x056b, InstantiationException -> 0x0570, all -> 0x055e, blocks: (B:206:0x054b, B:208:0x054f, B:219:0x0574), top: B:393:0x054b }] */
    /* JADX WARN: Code duplicated, block: B:218:0x0572  */
    /* JADX WARN: Code duplicated, block: B:232:0x05c5 A[Catch: all -> 0x05b9, SecException -> 0x05bb, IllegalAccessException -> 0x05be, InstantiationException -> 0x05c0, TryCatch #4 {all -> 0x05b9, blocks: (B:221:0x05a8, B:233:0x05e6, B:235:0x05ef, B:237:0x05f5, B:257:0x065c, B:261:0x067f, B:265:0x068e, B:232:0x05c5), top: B:335:0x043d }] */
    /* JADX WARN: Code duplicated, block: B:235:0x05ef A[Catch: all -> 0x05b9, SecException -> 0x05bb, IllegalAccessException -> 0x05be, InstantiationException -> 0x05c0, TryCatch #4 {all -> 0x05b9, blocks: (B:221:0x05a8, B:233:0x05e6, B:235:0x05ef, B:237:0x05f5, B:257:0x065c, B:261:0x067f, B:265:0x068e, B:232:0x05c5), top: B:335:0x043d }] */
    /* JADX WARN: Code duplicated, block: B:336:0x043f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:348:0x00fe A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:359:0x0153 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:375:0x02ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:379:0x0508 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:381:0x04c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x014c  */
    /* JADX WARN: Code duplicated, block: B:55:0x015d A[Catch: all -> 0x0165, TRY_LEAVE, TryCatch #27 {all -> 0x0165, blocks: (B:53:0x0153, B:55:0x015d, B:62:0x0180, B:64:0x018a, B:68:0x019b, B:70:0x019e, B:73:0x01ac, B:75:0x01b2, B:93:0x024c, B:97:0x0265, B:99:0x0269, B:100:0x027b, B:102:0x0292, B:103:0x02a9, B:101:0x027f, B:96:0x0253), top: B:359:0x0153 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x017e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:78:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:82:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:86:0x0227  */
    /* JADX WARN: Code duplicated, block: B:88:0x022a A[Catch: all -> 0x0782, TRY_ENTER, TryCatch #40 {all -> 0x0782, blocks: (B:51:0x014e, B:59:0x0169, B:79:0x01bc, B:83:0x01e7, B:89:0x023d, B:105:0x02ac, B:107:0x02b1, B:88:0x022a), top: B:373:0x014e }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0249  */
    /* JADX WARN: Code duplicated, block: B:95:0x0252  */
    /* JADX WARN: Code duplicated, block: B:96:0x0253 A[Catch: all -> 0x0165, TryCatch #27 {all -> 0x0165, blocks: (B:53:0x0153, B:55:0x015d, B:62:0x0180, B:64:0x018a, B:68:0x019b, B:70:0x019e, B:73:0x01ac, B:75:0x01b2, B:93:0x024c, B:97:0x0265, B:99:0x0269, B:100:0x027b, B:102:0x0292, B:103:0x02a9, B:101:0x027f, B:96:0x0253), top: B:359:0x0153 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0269 A[Catch: all -> 0x0165, TryCatch #27 {all -> 0x0165, blocks: (B:53:0x0153, B:55:0x015d, B:62:0x0180, B:64:0x018a, B:68:0x019b, B:70:0x019e, B:73:0x01ac, B:75:0x01b2, B:93:0x024c, B:97:0x0265, B:99:0x0269, B:100:0x027b, B:102:0x0292, B:103:0x02a9, B:101:0x027f, B:96:0x0253), top: B:359:0x0153 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:119:0x0321, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:141:0x03ab, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:157:0x0466, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:88:0x022a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:96:0x0253, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v56, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r0v70, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v77, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.alibaba.wireless.security.framework.d$j] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v27, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v31 */
    /* JADX WARN: Type inference failed for: r10v33 */
    /* JADX WARN: Type inference failed for: r10v34 */
    /* JADX WARN: Type inference failed for: r10v35 */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r10v37 */
    /* JADX WARN: Type inference failed for: r10v38 */
    /* JADX WARN: Type inference failed for: r10v39 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v40 */
    /* JADX WARN: Type inference failed for: r10v41 */
    /* JADX WARN: Type inference failed for: r10v42 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v32, types: [com.alibaba.wireless.security.framework.d$j] */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r11v40 */
    /* JADX WARN: Type inference failed for: r11v42 */
    /* JADX WARN: Type inference failed for: r11v46 */
    /* JADX WARN: Type inference failed for: r11v47 */
    /* JADX WARN: Type inference failed for: r11v48 */
    /* JADX WARN: Type inference failed for: r11v49 */
    /* JADX WARN: Type inference failed for: r11v50 */
    /* JADX WARN: Type inference failed for: r11v51 */
    /* JADX WARN: Type inference failed for: r11v52 */
    /* JADX WARN: Type inference failed for: r11v53 */
    /* JADX WARN: Type inference failed for: r11v54 */
    /* JADX WARN: Type inference failed for: r11v55 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [com.alibaba.wireless.security.framework.d$j] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.alibaba.wireless.security.framework.d] */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.alibaba.wireless.security.framework.d] */
    /* JADX WARN: Type inference failed for: r1v11, types: [com.alibaba.wireless.security.framework.d] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [com.alibaba.wireless.security.framework.d] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v21, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v26, types: [com.alibaba.wireless.security.framework.d] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARN: Type inference failed for: r1v53 */
    /* JADX WARN: Type inference failed for: r1v54 */
    /* JADX WARN: Type inference failed for: r1v55 */
    /* JADX WARN: Type inference failed for: r1v56 */
    /* JADX WARN: Type inference failed for: r1v57 */
    /* JADX WARN: Type inference failed for: r1v58 */
    /* JADX WARN: Type inference failed for: r1v59 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v60 */
    /* JADX WARN: Type inference failed for: r1v61 */
    /* JADX WARN: Type inference failed for: r1v62 */
    /* JADX WARN: Type inference failed for: r1v63 */
    /* JADX WARN: Type inference failed for: r1v64 */
    /* JADX WARN: Type inference failed for: r1v65 */
    /* JADX WARN: Type inference failed for: r1v66 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r28v3 */
    /* JADX WARN: Type inference failed for: r28v4 */
    /* JADX WARN: Type inference failed for: r28v5 */
    /* JADX WARN: Type inference failed for: r28v6 */
    /* JADX WARN: Type inference failed for: r28v7 */
    /* JADX WARN: Type inference failed for: r28v8 */
    /* JADX WARN: Type inference failed for: r2v120 */
    /* JADX WARN: Type inference failed for: r2v126 */
    /* JADX WARN: Type inference failed for: r2v25, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r2v27, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v61, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v95, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v33, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v39, types: [com.alibaba.wireless.security.framework.IRouterComponent] */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v44, types: [int] */
    /* JADX WARN: Type inference failed for: r3v74 */
    /* JADX WARN: Type inference failed for: r3v75 */
    /* JADX WARN: Type inference failed for: r3v76 */
    /* JADX WARN: Type inference failed for: r3v77 */
    /* JADX WARN: Type inference failed for: r3v78 */
    /* JADX WARN: Type inference failed for: r3v79 */
    /* JADX WARN: Type inference failed for: r3v80 */
    /* JADX WARN: Type inference failed for: r3v81 */
    /* JADX WARN: Type inference failed for: r3v82 */
    /* JADX WARN: Type inference failed for: r3v83 */
    /* JADX WARN: Type inference failed for: r3v84 */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v42, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v44, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v45, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private com.alibaba.wireless.security.framework.c a(String str, j jVar, Context context, String str2) throws SecException {
        ?? r11;
        ?? r12;
        String str3;
        ?? r1;
        String str4;
        ?? r2;
        String string;
        String str5;
        long j2;
        String string2;
        String strOptString;
        boolean z;
        String str6;
        String str7;
        ?? r3;
        ?? r13;
        ?? r14;
        ?? r4;
        String str8;
        long j3;
        String str9;
        String str10;
        ?? r15;
        ?? r5;
        String str11;
        StringBuilder sb;
        String strD;
        String string3;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        long j4;
        String str18;
        String str19;
        ?? r16;
        StringBuilder sb2;
        String strD2;
        ?? r6;
        String strTrim;
        String str20;
        String str21;
        String str22;
        ClassLoader classLoaderA;
        Class<?> clsA;
        String str23;
        long j5;
        ?? r17;
        Object obj;
        ?? r18;
        ?? r19;
        Object obj2;
        String str24;
        String str25;
        ?? r28;
        ?? r110;
        String str26;
        d dVar;
        com.alibaba.wireless.security.framework.c cVar;
        com.alibaba.wireless.security.framework.c cVar2;
        ?? r7;
        StringBuilder sb3;
        String strD3;
        com.alibaba.wireless.security.framework.utils.b bVar;
        d dVar2;
        ISecurityGuardPlugin iSecurityGuardPlugin;
        d dVar3;
        boolean z2;
        ?? r8;
        String str27;
        ?? r9;
        String str28;
        ?? r21;
        ?? r22;
        ?? r23;
        String string4;
        ?? r24;
        StringBuilder sb4;
        ?? r111;
        StringBuilder sb5;
        String strD4;
        ?? r112;
        StringBuilder sb6;
        String strD5;
        ?? r25 = this;
        ?? r113 = jVar;
        String str29 = FLOG.get_currentFuncName();
        long j6 = FLOG.get_currentTime();
        ?? r114 = 4;
        String absolutePath = r113.a.getAbsolutePath();
        String absolutePath2 = r113.b.getAbsolutePath();
        Boolean boolValueOf = Boolean.FALSE;
        StringBuilder sbA = m0.b.a(absolutePath2);
        String str30 = absolutePath;
        ah0.a.a(File.separator, str, "_", sbA);
        sbA.append(r113.a.lastModified() / 1000);
        sbA.append(".pkgInfo");
        com.alibaba.wireless.security.framework.a aVar = new com.alibaba.wireless.security.framework.a(sbA.toString());
        ApmMonitorAdapter.jstageStart(str, "1_0");
        try {
            try {
                if (aVar.b()) {
                    str4 = str29;
                    try {
                        if (!com.alibaba.wireless.security.framework.utils.e.c(r25.c)) {
                            try {
                                JSONObject jSONObjectA = aVar.a();
                                if (jSONObjectA != null) {
                                    j2 = j6;
                                    try {
                                        String string5 = jSONObjectA.getString("version");
                                        try {
                                            string2 = jSONObjectA.getString("dependencies");
                                            str5 = string5;
                                            try {
                                                strOptString = jSONObjectA.optString("keepaliveprocs");
                                                try {
                                                    if (strOptString.equals(InitSecurityBridge.BLANK_STRING)) {
                                                        strOptString = null;
                                                    }
                                                    boolValueOf = Boolean.valueOf(Boolean.parseBoolean(jSONObjectA.getString("hasso")));
                                                    try {
                                                        string = jSONObjectA.getString("pluginclass");
                                                        try {
                                                            boolValueOf = Boolean.valueOf(jSONObjectA.getBoolean("thirdpartyso"));
                                                            z = true;
                                                        } catch (Throwable unused) {
                                                            z = false;
                                                        }
                                                    } catch (Throwable unused2) {
                                                        string = null;
                                                    }
                                                } catch (Throwable unused3) {
                                                    z = false;
                                                    string = null;
                                                }
                                            } catch (Throwable unused4) {
                                                strOptString = null;
                                            }
                                        } catch (Throwable unused5) {
                                            str5 = string5;
                                            strOptString = null;
                                            string2 = null;
                                        }
                                    } catch (JSONException unused6) {
                                        strOptString = null;
                                        string2 = null;
                                        str5 = null;
                                        z = false;
                                        string = null;
                                        if (z) {
                                            str7 = str5;
                                        } else {
                                            try {
                                                PackageInfo packageInfoA = r25.a(str, r113, str2);
                                                str6 = packageInfoA.versionName;
                                                try {
                                                    string2 = packageInfoA.applicationInfo.metaData.getString("dependencies");
                                                    String string6 = packageInfoA.applicationInfo.metaData.getString("keepaliveprocs");
                                                    boolValueOf = Boolean.valueOf(packageInfoA.applicationInfo.metaData.getBoolean("hasso", false));
                                                    string = packageInfoA.applicationInfo.metaData.getString("pluginclass");
                                                    Boolean boolValueOf2 = Boolean.valueOf(packageInfoA.applicationInfo.metaData.getBoolean("thirdpartyso", false));
                                                    aVar.c = packageInfoA;
                                                    aVar.a(packageInfoA, str);
                                                    str7 = str6;
                                                    strOptString = string6;
                                                    boolValueOf = boolValueOf2;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    str3 = str6;
                                                    r2 = r25;
                                                    r12 = str;
                                                    r1 = r2;
                                                    r11 = r113;
                                                    r1.a(r11, r12, str3);
                                                    throw th;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                str3 = str5;
                                                r2 = r25;
                                            }
                                        }
                                        ApmMonitorAdapter.jstageEnd(str, "1_0");
                                        if (str != null) {
                                            try {
                                                if (str.equalsIgnoreCase(r25.getMainPluginName())) {
                                                    SGApmMonitorManager.getInstance().setMainPluginVersion(str7);
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                str3 = str7;
                                                r2 = r25;
                                                r12 = str;
                                                r1 = r2;
                                                r11 = r113;
                                                r1.a(r11, r12, str3);
                                                throw th;
                                            }
                                        }
                                        ApmMonitorAdapter.jstageEnd(str, "1_0");
                                        str8 = str4;
                                        FLOG.printTimeCost(str, str8, "getPackageInfo", j2);
                                        j3 = FLOG.get_currentTime();
                                        if (r25.o) {
                                            str9 = InitSecurityBridge.BLANK_STRING;
                                        } else {
                                            str9 = InitSecurityBridge.BLANK_STRING;
                                        }
                                        FLOG.i("MockTaobaoChannel - keepAliveProcs: " + strOptString);
                                        StringBuilder sb7 = new StringBuilder();
                                        sb7.append("MockTaobaoChannel - isKeepAliveProcess: ");
                                        if (r25.m) {
                                            str10 = "yes";
                                        } else {
                                            str10 = "no";
                                        }
                                        sb7.append(str10);
                                        FLOG.i(sb7.toString());
                                        FLOG.i("MockTaobaoChannel - pluginName: " + str);
                                        r15 = str + "(" + str7 + ")";
                                        String str31 = "->";
                                        if (str2.length() == 0) {
                                            r5 = r15;
                                        } else {
                                            r5 = str2 + "->" + r15;
                                        }
                                        if (!r25.d(string2, r5, false)) {
                                            if (str2.length() == 0) {
                                                r112 = r15;
                                            } else {
                                                r112 = str2 + "->" + r15;
                                            }
                                            if (r113.c != null) {
                                                sb6 = new StringBuilder();
                                                sb6.append("src:");
                                                strD5 = r25.d(r113.c.getAbsolutePath());
                                            } else {
                                                sb6 = new StringBuilder();
                                                sb6.append("zipfile:");
                                                strD5 = r25.d(r113.a.getAbsolutePath());
                                            }
                                            sb6.append(strD5);
                                            r25.a(100043, SecExceptionCode.SEC_ERROR_INIT_LOAD_REQUIREMENT_ERROR, "loadRequirements failed", string2, r112, sb6.toString(), InitSecurityBridge.BLANK_STRING);
                                            throw new SecException(SecExceptionCode.SEC_ERROR_INIT_LOAD_REQUIREMENT_ERROR);
                                        }
                                        str11 = string2;
                                        try {
                                            try {
                                                r25.a(str, str7);
                                                ApmMonitorAdapter.jstageStart(str, "1_1");
                                                if (boolValueOf.booleanValue()) {
                                                    try {
                                                        StringBuilder sb8 = new StringBuilder();
                                                        try {
                                                            sb8.append("libsg");
                                                            sb8.append(str);
                                                            sb8.append("so-");
                                                            sb8.append(str7);
                                                            sb8.append(".so");
                                                            string3 = sb8.toString();
                                                            str12 = "sg" + str + "so-" + str7;
                                                            str13 = str30;
                                                            str14 = "zipfile:";
                                                            str30 = str7;
                                                            str15 = "1_1";
                                                            str16 = str8;
                                                            r25 = this;
                                                            str17 = "src:";
                                                            j4 = j3;
                                                            try {
                                                                str18 = absolutePath2;
                                                                if (!r25.a(str13, absolutePath2, r113.c, string3, r113.d)) {
                                                                    r16 = r15;
                                                                    if (str2.length() != 0) {
                                                                        r16 = str2 + "->" + r15;
                                                                    }
                                                                    ?? r26 = r16;
                                                                    if (r113.c != null) {
                                                                        sb2 = new StringBuilder();
                                                                        sb2.append(str17);
                                                                        strD2 = r25.d(r113.c.getAbsolutePath());
                                                                    } else {
                                                                        sb2 = new StringBuilder();
                                                                        sb2.append(str14);
                                                                        strD2 = r25.d(r113.a.getAbsolutePath());
                                                                    }
                                                                    sb2.append(strD2);
                                                                    r25.a(100043, SecExceptionCode.SEC_ERROR_INIT_DECODESO_FAIL, InitSecurityBridge.BLANK_STRING, str11, r26, sb2.toString(), InitSecurityBridge.BLANK_STRING);
                                                                    throw new SecException(SecExceptionCode.SEC_ERROR_INIT_DECODESO_FAIL);
                                                                }
                                                                str19 = string3;
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                                str3 = str30;
                                                                r2 = r25;
                                                                r12 = str;
                                                                r1 = r2;
                                                                r11 = r113;
                                                                r1.a(r11, r12, str3);
                                                                throw th;
                                                            }
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                            r25 = this;
                                                            str30 = str7;
                                                            str3 = str30;
                                                            r2 = r25;
                                                            r12 = str;
                                                            r1 = r2;
                                                            r11 = r113;
                                                            r1.a(r11, r12, str3);
                                                            throw th;
                                                        }
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                    }
                                                } else {
                                                    String str32 = str7;
                                                    str15 = "1_1";
                                                    str13 = str30;
                                                    str30 = str32;
                                                    j4 = j3;
                                                    str18 = absolutePath2;
                                                    str14 = "zipfile:";
                                                    str16 = str8;
                                                    str17 = "src:";
                                                    str19 = str9;
                                                    str12 = str19;
                                                }
                                                if (string == null) {
                                                    r6 = r25;
                                                    r6 = r25;
                                                    r111 = r15;
                                                    if (str2.length() != 0) {
                                                        r111 = str2 + "->" + r15;
                                                    }
                                                    ?? r27 = r111;
                                                    if (r113.c != null) {
                                                        sb5 = new StringBuilder();
                                                        sb5.append(str17);
                                                        strD4 = r6.d(r113.c.getAbsolutePath());
                                                    } else {
                                                        sb5 = new StringBuilder();
                                                        sb5.append(str14);
                                                        strD4 = r6.d(r113.a.getAbsolutePath());
                                                    }
                                                    sb5.append(strD4);
                                                    r6.a(100043, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_CLASS_ERROR, "miss pluginclass", str11, r27, sb5.toString(), InitSecurityBridge.BLANK_STRING);
                                                    throw new SecException(SecExceptionCode.SEC_ERROR_INIT_PLUGIN_CLASS_ERROR);
                                                }
                                                r6 = r25;
                                                r6 = r25;
                                                try {
                                                    ApmMonitorAdapter.jstageEnd(str, str15);
                                                    strTrim = string.trim();
                                                    str20 = str16;
                                                    long j7 = j4;
                                                    str21 = str14;
                                                    FLOG.printTimeCost(str, str20, "extractSoInPlugin", j7);
                                                    long j8 = FLOG.get_currentTime();
                                                    ApmMonitorAdapter.jstageStart(str, "1_2");
                                                    str22 = str19;
                                                    classLoaderA = r6.a(str13, str18, r113.d);
                                                    clsA = r6.a(classLoaderA, strTrim);
                                                    str23 = str13;
                                                    FLOG.printTimeCost(str, str20, "createClassLoader", j8);
                                                    j5 = FLOG.get_currentTime();
                                                    try {
                                                        if (clsA == null) {
                                                            try {
                                                                FLOG.i("load " + strTrim + " failed from plugin ");
                                                                if (str2.length() == 0) {
                                                                    r24 = r15;
                                                                } else {
                                                                    r24 = str2 + "->" + r15;
                                                                }
                                                                if (r113.c != null) {
                                                                    sb4 = new StringBuilder();
                                                                    sb4.append(str17);
                                                                    sb4.append(r6.d(r113.c.getAbsolutePath()));
                                                                } else {
                                                                    sb4 = new StringBuilder();
                                                                    sb4.append(str21);
                                                                    sb4.append(r6.d(r113.a.getAbsolutePath()));
                                                                }
                                                                r6.a(100043, SecExceptionCode.SEC_ERROR_INIT_CLAZZ_NULL_ERROR, "clazz == null", str11, r24, sb4.toString(), strTrim);
                                                                throw new SecException(SecExceptionCode.SEC_ERROR_INIT_CLAZZ_NULL_ERROR);
                                                            } catch (Throwable th7) {
                                                                th = th7;
                                                                r25 = this;
                                                                str3 = str30;
                                                                r2 = r25;
                                                                r12 = str;
                                                                r1 = r2;
                                                                r11 = r113;
                                                                r1.a(r11, r12, str3);
                                                                throw th;
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                try {
                                                                    iSecurityGuardPlugin = (ISecurityGuardPlugin) clsA.newInstance();
                                                                    str24 = str17;
                                                                    str25 = str22;
                                                                    ?? r29 = r15;
                                                                    r114 = "->";
                                                                    str26 = str21;
                                                                    try {
                                                                        cVar2 = new com.alibaba.wireless.security.framework.c(str23, this, str, classLoaderA, aVar, iSecurityGuardPlugin);
                                                                        dVar3 = this;
                                                                        try {
                                                                            try {
                                                                                z2 = dVar3.h;
                                                                                r8 = z2;
                                                                                if (dVar3.m) {
                                                                                    r8 = (z2 ? 1 : 0) | 32;
                                                                                }
                                                                                try {
                                                                                    if (dVar3.getMainPluginName().equalsIgnoreCase(str)) {
                                                                                        if (dVar3.l) {
                                                                                            r9 = r8;
                                                                                            r9 = (r8 == true ? 1 : 0) | 2;
                                                                                        }
                                                                                        r9 = r8;
                                                                                        str28 = dVar3.i;
                                                                                        r21 = r9;
                                                                                        if (str28 != null) {
                                                                                            try {
                                                                                                r21 = r9;
                                                                                                if (str28.length() > 0) {
                                                                                                    r21 = (r9 == true ? 1 : 0) | 4;
                                                                                                }
                                                                                            } catch (Throwable th8) {
                                                                                                th = th8;
                                                                                                r18 = jVar;
                                                                                                r19 = str;
                                                                                                obj2 = dVar3;
                                                                                                r4 = obj2;
                                                                                                r13 = r19;
                                                                                                r14 = r18;
                                                                                                str3 = str30;
                                                                                                r1 = r4;
                                                                                                r12 = r13;
                                                                                                r11 = r14;
                                                                                                r1.a(r11, r12, str3);
                                                                                                throw th;
                                                                                            }
                                                                                        }
                                                                                        r22 = r21;
                                                                                        if (com.alibaba.wireless.security.framework.utils.e.c(dVar3.c)) {
                                                                                            r22 = (r21 == true ? 1 : 0) | 8;
                                                                                        }
                                                                                        r23 = r22;
                                                                                        if (com.alibaba.wireless.security.framework.utils.e.d(dVar3.c)) {
                                                                                            r23 = (r22 == true ? 1 : 0) | 16;
                                                                                        }
                                                                                        try {
                                                                                            if (dVar3.k != null) {
                                                                                                string4 = dVar3.k.a().toString();
                                                                                            } else {
                                                                                                string4 = str9;
                                                                                            }
                                                                                        } catch (Throwable unused7) {
                                                                                        }
                                                                                        try {
                                                                                            if (dVar3.k == null) {
                                                                                                dVar3.k = new com.alibaba.wireless.security.framework.b(new JSONObject());
                                                                                            }
                                                                                            str27 = str12;
                                                                                            String str33 = str;
                                                                                            dVar3.f = iSecurityGuardPlugin.onPluginLoaded(context, null, cVar2, str27, Integer.valueOf((int) r23), string4, dVar3.r.getAbsolutePath(), dVar3.j, dVar3.k.a());
                                                                                            FLOG.printTimeCost(str33, str20, "onPluginLoaded", j5);
                                                                                            j5 = FLOG.get_currentTime();
                                                                                            r114 = str33;
                                                                                        } catch (SecException e2) {
                                                                                            e = e2;
                                                                                            r110 = r114;
                                                                                            r113 = str;
                                                                                            dVar = dVar3;
                                                                                            r28 = r29;
                                                                                            File file = new File(str18 + File.separator + str25);
                                                                                            if (e.getErrorCode() != 103) {
                                                                                                d dVar4 = dVar;
                                                                                                dVar4.a(100043, SecExceptionCode.SEC_ERROR_INIT_UNKNOWN_ERROR, "native exception occurred", e.toString(), "soName=" + str25 + ", authCode=" + dVar4.j + ", errorCode=" + e.getErrorCode(), dVar4.d(jVar.a.getAbsolutePath()), dVar4.d(file.getAbsolutePath()));
                                                                                                throw e;
                                                                                            }
                                                                                            String string7 = e.toString();
                                                                                            if (str2.length() == 0) {
                                                                                                r7 = r28;
                                                                                            } else {
                                                                                                r7 = str2 + r110 + r28;
                                                                                            }
                                                                                            r15 = jVar;
                                                                                            try {
                                                                                                if (r15.c != null) {
                                                                                                    sb3 = new StringBuilder();
                                                                                                    sb3.append(str24);
                                                                                                    strD3 = dVar.d(r15.c.getAbsolutePath());
                                                                                                } else {
                                                                                                    sb3 = new StringBuilder();
                                                                                                    sb3.append(str26);
                                                                                                    strD3 = dVar.d(r15.a.getAbsolutePath());
                                                                                                }
                                                                                                sb3.append(strD3);
                                                                                                String string8 = sb3.toString();
                                                                                                r25 = dVar;
                                                                                                r25.a(100043, 103, InitSecurityBridge.BLANK_STRING, string7, r7, string8, dVar.d(file.getAbsolutePath()));
                                                                                                try {
                                                                                                    if (!r15.d) {
                                                                                                        r25.g.a();
                                                                                                    }
                                                                                                    if (file.exists()) {
                                                                                                        file.delete();
                                                                                                    }
                                                                                                    if (r15.d) {
                                                                                                        throw e;
                                                                                                    }
                                                                                                    bVar = r25.g;
                                                                                                    bVar.c();
                                                                                                    throw e;
                                                                                                } catch (Throwable th9) {
                                                                                                    e = th9;
                                                                                                    if (r15.d) {
                                                                                                        throw e;
                                                                                                    }
                                                                                                    bVar = r25.g;
                                                                                                }
                                                                                            } catch (Throwable th10) {
                                                                                                th = th10;
                                                                                                obj2 = dVar;
                                                                                                r19 = r113;
                                                                                                r18 = r15;
                                                                                                r4 = obj2;
                                                                                                r13 = r19;
                                                                                                r14 = r18;
                                                                                                str3 = str30;
                                                                                                r1 = r4;
                                                                                                r12 = r13;
                                                                                                r11 = r14;
                                                                                                r1.a(r11, r12, str3);
                                                                                                throw th;
                                                                                            }
                                                                                        } catch (IllegalAccessException e3) {
                                                                                            e = e3;
                                                                                            cVar = cVar2;
                                                                                            FLOG.w(str9, e);
                                                                                            cVar2 = cVar;
                                                                                        } catch (InstantiationException e4) {
                                                                                            e = e4;
                                                                                            cVar = cVar2;
                                                                                            FLOG.w(str9, e);
                                                                                            cVar2 = cVar;
                                                                                        } catch (Throwable th11) {
                                                                                            th = th11;
                                                                                            r17 = str;
                                                                                            obj = dVar3;
                                                                                            r18 = jVar;
                                                                                            obj2 = obj;
                                                                                            r19 = r17;
                                                                                            r4 = obj2;
                                                                                            r13 = r19;
                                                                                            r14 = r18;
                                                                                            str3 = str30;
                                                                                            r1 = r4;
                                                                                            r12 = r13;
                                                                                            r11 = r14;
                                                                                            r1.a(r11, r12, str3);
                                                                                            throw th;
                                                                                        }
                                                                                    } else {
                                                                                        str27 = str12;
                                                                                        r114 = str;
                                                                                        SGPluginExtras.slot = 0L;
                                                                                        iSecurityGuardPlugin.onPluginLoaded(context, dVar3.f, cVar2, str27, Integer.valueOf(r8 == true ? 1 : 0 ? 1 : 0));
                                                                                    }
                                                                                    ApmMonitorAdapter.jstageEnd(r114, "1_2");
                                                                                    if (boolValueOf.booleanValue()) {
                                                                                        String strA = com.alibaba.wireless.security.framework.utils.e.a(classLoaderA, str27);
                                                                                        ApmMonitorAdapter.jstageStart(r114, "1_3");
                                                                                        dVar3.f.doCommand(10102, new Object[]{r114, str30, strA});
                                                                                        ApmMonitorAdapter.jstageEnd(r114, "1_3");
                                                                                        FLOG.printTimeCost(r114, str20, "10102", j5);
                                                                                    }
                                                                                } catch (SecException e5) {
                                                                                    e = e5;
                                                                                    dVar = dVar3;
                                                                                    r113 = r114;
                                                                                    r110 = r114;
                                                                                    r28 = r29;
                                                                                } catch (IllegalAccessException e6) {
                                                                                    e = e6;
                                                                                } catch (InstantiationException e7) {
                                                                                    e = e7;
                                                                                }
                                                                            } catch (Throwable th12) {
                                                                                th = th12;
                                                                                r17 = str;
                                                                                obj = dVar3;
                                                                            }
                                                                        } catch (SecException e8) {
                                                                            e = e8;
                                                                            r110 = r114;
                                                                            r113 = str;
                                                                            dVar = dVar3;
                                                                            r28 = r29;
                                                                        } catch (IllegalAccessException e9) {
                                                                            e = e9;
                                                                            cVar = cVar2;
                                                                            FLOG.w(str9, e);
                                                                            cVar2 = cVar;
                                                                            SGPluginExtras.slot = 0L;
                                                                            return cVar2;
                                                                        } catch (InstantiationException e11) {
                                                                            e = e11;
                                                                            cVar = cVar2;
                                                                            FLOG.w(str9, e);
                                                                            cVar2 = cVar;
                                                                            SGPluginExtras.slot = 0L;
                                                                            return cVar2;
                                                                        }
                                                                    } catch (SecException e12) {
                                                                        e = e12;
                                                                        dVar = this;
                                                                        r110 = r114;
                                                                        r113 = str;
                                                                        r28 = r29;
                                                                    } catch (IllegalAccessException e13) {
                                                                        e = e13;
                                                                        dVar2 = this;
                                                                        cVar = null;
                                                                        FLOG.w(str9, e);
                                                                        cVar2 = cVar;
                                                                        SGPluginExtras.slot = 0L;
                                                                        return cVar2;
                                                                    } catch (InstantiationException e14) {
                                                                        e = e14;
                                                                        dVar2 = this;
                                                                        cVar = null;
                                                                        FLOG.w(str9, e);
                                                                        cVar2 = cVar;
                                                                        SGPluginExtras.slot = 0L;
                                                                        return cVar2;
                                                                    } catch (Throwable th13) {
                                                                        th = th13;
                                                                        obj = this;
                                                                        r17 = str;
                                                                    }
                                                                } catch (IllegalAccessException e15) {
                                                                    e = e15;
                                                                    dVar2 = this;
                                                                } catch (InstantiationException e16) {
                                                                    e = e16;
                                                                    dVar2 = this;
                                                                }
                                                            } catch (SecException e17) {
                                                                e = e17;
                                                                str24 = str17;
                                                                str25 = str22;
                                                                r28 = r15;
                                                                r110 = "->";
                                                                r113 = str;
                                                                str26 = str21;
                                                                dVar = this;
                                                            } catch (Throwable th14) {
                                                                th = th14;
                                                                obj = this;
                                                                r17 = str;
                                                            }
                                                        } catch (IllegalAccessException e18) {
                                                            e = e18;
                                                            cVar = null;
                                                            FLOG.w(str9, e);
                                                            cVar2 = cVar;
                                                            SGPluginExtras.slot = 0L;
                                                            return cVar2;
                                                        } catch (InstantiationException e19) {
                                                            e = e19;
                                                            cVar = null;
                                                            FLOG.w(str9, e);
                                                            cVar2 = cVar;
                                                            SGPluginExtras.slot = 0L;
                                                            return cVar2;
                                                        }
                                                        SGPluginExtras.slot = 0L;
                                                        return cVar2;
                                                    } catch (Throwable th15) {
                                                        th = th15;
                                                        obj = str31;
                                                        r17 = r113;
                                                    }
                                                } catch (Throwable th16) {
                                                    th = th16;
                                                    r3 = r6;
                                                    r13 = str;
                                                    r4 = r3;
                                                    r14 = r113;
                                                }
                                            } catch (SecException e21) {
                                                ?? r31 = str2.length() == 0 ? r15 : str2 + "->" + r15;
                                                if (r113.c != null) {
                                                    sb = new StringBuilder();
                                                    sb.append("src:");
                                                    strD = r25.d(r113.c.getAbsolutePath());
                                                } else {
                                                    sb = new StringBuilder();
                                                    sb.append("zipfile:");
                                                    strD = r25.d(r113.a.getAbsolutePath());
                                                }
                                                sb.append(strD);
                                                r25.a(100043, SecExceptionCode.SEC_ERROR_INIT_MEET_REVERSE_ERROR, "isMeetReverseDependencies failed", str11, r31, sb.toString(), InitSecurityBridge.BLANK_STRING);
                                                throw e21;
                                            }
                                        } catch (Throwable th17) {
                                            th = th17;
                                            r4 = r25;
                                            r13 = r113;
                                            r14 = r15;
                                        }
                                        r13 = str;
                                        r4 = r3;
                                        r14 = r113;
                                        str3 = str30;
                                        r1 = r4;
                                        r12 = r13;
                                        r11 = r14;
                                        r1.a(r11, r12, str3);
                                        throw th;
                                    } catch (Throwable unused8) {
                                        strOptString = null;
                                        string2 = null;
                                        str5 = null;
                                        z = false;
                                        string = null;
                                        if (z) {
                                            PackageInfo packageInfoA2 = r25.a(str, r113, str2);
                                            str6 = packageInfoA2.versionName;
                                            string2 = packageInfoA2.applicationInfo.metaData.getString("dependencies");
                                            String string9 = packageInfoA2.applicationInfo.metaData.getString("keepaliveprocs");
                                            boolValueOf = Boolean.valueOf(packageInfoA2.applicationInfo.metaData.getBoolean("hasso", false));
                                            string = packageInfoA2.applicationInfo.metaData.getString("pluginclass");
                                            Boolean boolValueOf3 = Boolean.valueOf(packageInfoA2.applicationInfo.metaData.getBoolean("thirdpartyso", false));
                                            aVar.c = packageInfoA2;
                                            aVar.a(packageInfoA2, str);
                                            str7 = str6;
                                            strOptString = string9;
                                            boolValueOf = boolValueOf3;
                                        } else {
                                            str7 = str5;
                                        }
                                        ApmMonitorAdapter.jstageEnd(str, "1_0");
                                        if (str != null) {
                                            if (str.equalsIgnoreCase(r25.getMainPluginName())) {
                                                SGApmMonitorManager.getInstance().setMainPluginVersion(str7);
                                            }
                                        }
                                        ApmMonitorAdapter.jstageEnd(str, "1_0");
                                        str8 = str4;
                                        FLOG.printTimeCost(str, str8, "getPackageInfo", j2);
                                        j3 = FLOG.get_currentTime();
                                        if (r25.o) {
                                            str9 = InitSecurityBridge.BLANK_STRING;
                                        } else {
                                            str9 = InitSecurityBridge.BLANK_STRING;
                                        }
                                        FLOG.i("MockTaobaoChannel - keepAliveProcs: " + strOptString);
                                        StringBuilder sb9 = new StringBuilder();
                                        sb9.append("MockTaobaoChannel - isKeepAliveProcess: ");
                                        if (r25.m) {
                                            str10 = "yes";
                                        } else {
                                            str10 = "no";
                                        }
                                        sb9.append(str10);
                                        FLOG.i(sb9.toString());
                                        FLOG.i("MockTaobaoChannel - pluginName: " + str);
                                        r15 = str + "(" + str7 + ")";
                                        String str34 = "->";
                                        if (str2.length() == 0) {
                                            r5 = r15;
                                        } else {
                                            r5 = str2 + "->" + r15;
                                        }
                                        if (!r25.d(string2, r5, false)) {
                                            if (str2.length() == 0) {
                                                r112 = r15;
                                            } else {
                                                r112 = str2 + "->" + r15;
                                            }
                                            if (r113.c != null) {
                                                sb6 = new StringBuilder();
                                                sb6.append("src:");
                                                strD5 = r25.d(r113.c.getAbsolutePath());
                                            } else {
                                                sb6 = new StringBuilder();
                                                sb6.append("zipfile:");
                                                strD5 = r25.d(r113.a.getAbsolutePath());
                                            }
                                            sb6.append(strD5);
                                            r25.a(100043, SecExceptionCode.SEC_ERROR_INIT_LOAD_REQUIREMENT_ERROR, "loadRequirements failed", string2, r112, sb6.toString(), InitSecurityBridge.BLANK_STRING);
                                            throw new SecException(SecExceptionCode.SEC_ERROR_INIT_LOAD_REQUIREMENT_ERROR);
                                        }
                                        str11 = string2;
                                        r25.a(str, str7);
                                        ApmMonitorAdapter.jstageStart(str, "1_1");
                                        if (boolValueOf.booleanValue()) {
                                            StringBuilder sb10 = new StringBuilder();
                                            sb10.append("libsg");
                                            sb10.append(str);
                                            sb10.append("so-");
                                            sb10.append(str7);
                                            sb10.append(".so");
                                            string3 = sb10.toString();
                                            str12 = "sg" + str + "so-" + str7;
                                            str13 = str30;
                                            str14 = "zipfile:";
                                            str30 = str7;
                                            str15 = "1_1";
                                            str16 = str8;
                                            r25 = this;
                                            str17 = "src:";
                                            j4 = j3;
                                            str18 = absolutePath2;
                                            if (!r25.a(str13, absolutePath2, r113.c, string3, r113.d)) {
                                                r16 = r15;
                                                if (str2.length() != 0) {
                                                    r16 = str2 + "->" + r15;
                                                }
                                                ?? r210 = r16;
                                                if (r113.c != null) {
                                                    sb2 = new StringBuilder();
                                                    sb2.append(str17);
                                                    strD2 = r25.d(r113.c.getAbsolutePath());
                                                } else {
                                                    sb2 = new StringBuilder();
                                                    sb2.append(str14);
                                                    strD2 = r25.d(r113.a.getAbsolutePath());
                                                }
                                                sb2.append(strD2);
                                                r25.a(100043, SecExceptionCode.SEC_ERROR_INIT_DECODESO_FAIL, InitSecurityBridge.BLANK_STRING, str11, r210, sb2.toString(), InitSecurityBridge.BLANK_STRING);
                                                throw new SecException(SecExceptionCode.SEC_ERROR_INIT_DECODESO_FAIL);
                                            }
                                            str19 = string3;
                                        } else {
                                            String str35 = str7;
                                            str15 = "1_1";
                                            str13 = str30;
                                            str30 = str35;
                                            j4 = j3;
                                            str18 = absolutePath2;
                                            str14 = "zipfile:";
                                            str16 = str8;
                                            str17 = "src:";
                                            str19 = str9;
                                            str12 = str19;
                                        }
                                        if (string == null) {
                                            r6 = r25;
                                            r6 = r25;
                                            r111 = r15;
                                            if (str2.length() != 0) {
                                                r111 = str2 + "->" + r15;
                                            }
                                            ?? r211 = r111;
                                            if (r113.c != null) {
                                                sb5 = new StringBuilder();
                                                sb5.append(str17);
                                                strD4 = r6.d(r113.c.getAbsolutePath());
                                            } else {
                                                sb5 = new StringBuilder();
                                                sb5.append(str14);
                                                strD4 = r6.d(r113.a.getAbsolutePath());
                                            }
                                            sb5.append(strD4);
                                            r6.a(100043, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_CLASS_ERROR, "miss pluginclass", str11, r211, sb5.toString(), InitSecurityBridge.BLANK_STRING);
                                            throw new SecException(SecExceptionCode.SEC_ERROR_INIT_PLUGIN_CLASS_ERROR);
                                        }
                                        r6 = r25;
                                        r6 = r25;
                                        ApmMonitorAdapter.jstageEnd(str, str15);
                                        strTrim = string.trim();
                                        str20 = str16;
                                        long j9 = j4;
                                        str21 = str14;
                                        FLOG.printTimeCost(str, str20, "extractSoInPlugin", j9);
                                        long j11 = FLOG.get_currentTime();
                                        ApmMonitorAdapter.jstageStart(str, "1_2");
                                        str22 = str19;
                                        classLoaderA = r6.a(str13, str18, r113.d);
                                        clsA = r6.a(classLoaderA, strTrim);
                                        str23 = str13;
                                        FLOG.printTimeCost(str, str20, "createClassLoader", j11);
                                        j5 = FLOG.get_currentTime();
                                        if (clsA == null) {
                                            FLOG.i("load " + strTrim + " failed from plugin ");
                                            if (str2.length() == 0) {
                                                r24 = r15;
                                            } else {
                                                r24 = str2 + "->" + r15;
                                            }
                                            if (r113.c != null) {
                                                sb4 = new StringBuilder();
                                                sb4.append(str17);
                                                sb4.append(r6.d(r113.c.getAbsolutePath()));
                                            } else {
                                                sb4 = new StringBuilder();
                                                sb4.append(str21);
                                                sb4.append(r6.d(r113.a.getAbsolutePath()));
                                            }
                                            r6.a(100043, SecExceptionCode.SEC_ERROR_INIT_CLAZZ_NULL_ERROR, "clazz == null", str11, r24, sb4.toString(), strTrim);
                                            throw new SecException(SecExceptionCode.SEC_ERROR_INIT_CLAZZ_NULL_ERROR);
                                        }
                                        iSecurityGuardPlugin = (ISecurityGuardPlugin) clsA.newInstance();
                                        str24 = str17;
                                        str25 = str22;
                                        ?? r212 = r15;
                                        r114 = "->";
                                        str26 = str21;
                                        cVar2 = new com.alibaba.wireless.security.framework.c(str23, this, str, classLoaderA, aVar, iSecurityGuardPlugin);
                                        dVar3 = this;
                                        z2 = dVar3.h;
                                        r8 = z2;
                                        if (dVar3.m) {
                                            r8 = (z2 ? 1 : 0) | 32;
                                        }
                                        if (dVar3.getMainPluginName().equalsIgnoreCase(str)) {
                                            if (dVar3.l) {
                                                r9 = r8;
                                                r9 = (r8 == true ? 1 : 0) | 2;
                                            }
                                            r9 = r8;
                                            str28 = dVar3.i;
                                            r21 = r9;
                                            if (str28 != null) {
                                                r21 = r9;
                                                if (str28.length() > 0) {
                                                    r21 = (r9 == true ? 1 : 0) | 4;
                                                }
                                            }
                                            r22 = r21;
                                            if (com.alibaba.wireless.security.framework.utils.e.c(dVar3.c)) {
                                                r22 = (r21 == true ? 1 : 0) | 8;
                                            }
                                            r23 = r22;
                                            if (com.alibaba.wireless.security.framework.utils.e.d(dVar3.c)) {
                                                r23 = (r22 == true ? 1 : 0) | 16;
                                            }
                                            if (dVar3.k != null) {
                                                string4 = dVar3.k.a().toString();
                                            } else {
                                                string4 = str9;
                                            }
                                            if (dVar3.k == null) {
                                                dVar3.k = new com.alibaba.wireless.security.framework.b(new JSONObject());
                                            }
                                            str27 = str12;
                                            String str36 = str;
                                            dVar3.f = iSecurityGuardPlugin.onPluginLoaded(context, null, cVar2, str27, Integer.valueOf((int) r23), string4, dVar3.r.getAbsolutePath(), dVar3.j, dVar3.k.a());
                                            FLOG.printTimeCost(str36, str20, "onPluginLoaded", j5);
                                            j5 = FLOG.get_currentTime();
                                            r114 = str36;
                                        } else {
                                            str27 = str12;
                                            r114 = str;
                                            SGPluginExtras.slot = 0L;
                                            iSecurityGuardPlugin.onPluginLoaded(context, dVar3.f, cVar2, str27, Integer.valueOf(r8 == true ? 1 : 0 ? 1 : 0));
                                        }
                                        ApmMonitorAdapter.jstageEnd(r114, "1_2");
                                        if (boolValueOf.booleanValue()) {
                                            String strA2 = com.alibaba.wireless.security.framework.utils.e.a(classLoaderA, str27);
                                            ApmMonitorAdapter.jstageStart(r114, "1_3");
                                            dVar3.f.doCommand(10102, new Object[]{r114, str30, strA2});
                                            ApmMonitorAdapter.jstageEnd(r114, "1_3");
                                            FLOG.printTimeCost(r114, str20, "10102", j5);
                                        }
                                        SGPluginExtras.slot = 0L;
                                        return cVar2;
                                        r13 = str;
                                        r4 = r3;
                                        r14 = r113;
                                        str3 = str30;
                                        r1 = r4;
                                        r12 = r13;
                                        r11 = r14;
                                        r1.a(r11, r12, str3);
                                        throw th;
                                    }
                                }
                            } catch (JSONException unused9) {
                                j2 = j6;
                            } catch (Throwable unused10) {
                                j2 = j6;
                            }
                        }
                        if (z) {
                            PackageInfo packageInfoA3 = r25.a(str, r113, str2);
                            str6 = packageInfoA3.versionName;
                            string2 = packageInfoA3.applicationInfo.metaData.getString("dependencies");
                            String string10 = packageInfoA3.applicationInfo.metaData.getString("keepaliveprocs");
                            boolValueOf = Boolean.valueOf(packageInfoA3.applicationInfo.metaData.getBoolean("hasso", false));
                            string = packageInfoA3.applicationInfo.metaData.getString("pluginclass");
                            Boolean boolValueOf4 = Boolean.valueOf(packageInfoA3.applicationInfo.metaData.getBoolean("thirdpartyso", false));
                            aVar.c = packageInfoA3;
                            aVar.a(packageInfoA3, str);
                            str7 = str6;
                            strOptString = string10;
                            boolValueOf = boolValueOf4;
                        } else {
                            str7 = str5;
                        }
                        ApmMonitorAdapter.jstageEnd(str, "1_0");
                        if (str != null) {
                            if (str.equalsIgnoreCase(r25.getMainPluginName())) {
                                SGApmMonitorManager.getInstance().setMainPluginVersion(str7);
                            }
                        }
                        ApmMonitorAdapter.jstageEnd(str, "1_0");
                        str8 = str4;
                        FLOG.printTimeCost(str, str8, "getPackageInfo", j2);
                        j3 = FLOG.get_currentTime();
                        if (r25.o || strOptString == null || !r25.getMainPluginName().equals(str)) {
                            str9 = InitSecurityBridge.BLANK_STRING;
                        } else {
                            String[] strArrSplit = strOptString.split(";");
                            String strA3 = com.alibaba.wireless.security.framework.utils.e.a(context);
                            if (strA3 == null || strArrSplit == null) {
                                str9 = InitSecurityBridge.BLANK_STRING;
                            } else {
                                str9 = InitSecurityBridge.BLANK_STRING;
                                for (String str37 : strArrSplit) {
                                    String strTrim2 = str37.trim();
                                    if (strTrim2.length() != 0 && strA3.equals(strTrim2)) {
                                        r25.m = true;
                                        r25.n = true;
                                        break;
                                    }
                                }
                            }
                        }
                        FLOG.i("MockTaobaoChannel - keepAliveProcs: " + strOptString);
                        StringBuilder sb11 = new StringBuilder();
                        sb11.append("MockTaobaoChannel - isKeepAliveProcess: ");
                        if (r25.m) {
                            str10 = "yes";
                        } else {
                            str10 = "no";
                        }
                        sb11.append(str10);
                        FLOG.i(sb11.toString());
                        FLOG.i("MockTaobaoChannel - pluginName: " + str);
                        r15 = str + "(" + str7 + ")";
                        String str38 = "->";
                        if (str2.length() == 0) {
                            r5 = r15;
                        } else {
                            r5 = str2 + "->" + r15;
                        }
                        if (!r25.d(string2, r5, false)) {
                            if (str2.length() == 0) {
                                r112 = r15;
                            } else {
                                r112 = str2 + "->" + r15;
                            }
                            if (r113.c != null) {
                                sb6 = new StringBuilder();
                                sb6.append("src:");
                                strD5 = r25.d(r113.c.getAbsolutePath());
                            } else {
                                sb6 = new StringBuilder();
                                sb6.append("zipfile:");
                                strD5 = r25.d(r113.a.getAbsolutePath());
                            }
                            sb6.append(strD5);
                            r25.a(100043, SecExceptionCode.SEC_ERROR_INIT_LOAD_REQUIREMENT_ERROR, "loadRequirements failed", string2, r112, sb6.toString(), InitSecurityBridge.BLANK_STRING);
                            throw new SecException(SecExceptionCode.SEC_ERROR_INIT_LOAD_REQUIREMENT_ERROR);
                        }
                        str11 = string2;
                        r25.a(str, str7);
                        ApmMonitorAdapter.jstageStart(str, "1_1");
                        if (boolValueOf.booleanValue()) {
                            StringBuilder sb12 = new StringBuilder();
                            sb12.append("libsg");
                            sb12.append(str);
                            sb12.append("so-");
                            sb12.append(str7);
                            sb12.append(".so");
                            string3 = sb12.toString();
                            str12 = "sg" + str + "so-" + str7;
                            str13 = str30;
                            str14 = "zipfile:";
                            str30 = str7;
                            str15 = "1_1";
                            str16 = str8;
                            r25 = this;
                            str17 = "src:";
                            j4 = j3;
                            str18 = absolutePath2;
                            if (!r25.a(str13, absolutePath2, r113.c, string3, r113.d)) {
                                r16 = r15;
                                if (str2.length() != 0) {
                                    r16 = str2 + "->" + r15;
                                }
                                ?? r213 = r16;
                                if (r113.c != null) {
                                    sb2 = new StringBuilder();
                                    sb2.append(str17);
                                    strD2 = r25.d(r113.c.getAbsolutePath());
                                } else {
                                    sb2 = new StringBuilder();
                                    sb2.append(str14);
                                    strD2 = r25.d(r113.a.getAbsolutePath());
                                }
                                sb2.append(strD2);
                                r25.a(100043, SecExceptionCode.SEC_ERROR_INIT_DECODESO_FAIL, InitSecurityBridge.BLANK_STRING, str11, r213, sb2.toString(), InitSecurityBridge.BLANK_STRING);
                                throw new SecException(SecExceptionCode.SEC_ERROR_INIT_DECODESO_FAIL);
                            }
                            str19 = string3;
                        } else {
                            String str39 = str7;
                            str15 = "1_1";
                            str13 = str30;
                            str30 = str39;
                            j4 = j3;
                            str18 = absolutePath2;
                            str14 = "zipfile:";
                            str16 = str8;
                            str17 = "src:";
                            str19 = str9;
                            str12 = str19;
                        }
                        if (string == null) {
                            r6 = r25;
                            r6 = r25;
                            r111 = r15;
                            if (str2.length() != 0) {
                                r111 = str2 + "->" + r15;
                            }
                            ?? r214 = r111;
                            if (r113.c != null) {
                                sb5 = new StringBuilder();
                                sb5.append(str17);
                                strD4 = r6.d(r113.c.getAbsolutePath());
                            } else {
                                sb5 = new StringBuilder();
                                sb5.append(str14);
                                strD4 = r6.d(r113.a.getAbsolutePath());
                            }
                            sb5.append(strD4);
                            r6.a(100043, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_CLASS_ERROR, "miss pluginclass", str11, r214, sb5.toString(), InitSecurityBridge.BLANK_STRING);
                            throw new SecException(SecExceptionCode.SEC_ERROR_INIT_PLUGIN_CLASS_ERROR);
                        }
                        r6 = r25;
                        r6 = r25;
                        ApmMonitorAdapter.jstageEnd(str, str15);
                        strTrim = string.trim();
                        str20 = str16;
                        long j12 = j4;
                        str21 = str14;
                        FLOG.printTimeCost(str, str20, "extractSoInPlugin", j12);
                        long j13 = FLOG.get_currentTime();
                        ApmMonitorAdapter.jstageStart(str, "1_2");
                        str22 = str19;
                        classLoaderA = r6.a(str13, str18, r113.d);
                        clsA = r6.a(classLoaderA, strTrim);
                        str23 = str13;
                        FLOG.printTimeCost(str, str20, "createClassLoader", j13);
                        j5 = FLOG.get_currentTime();
                        if (clsA == null) {
                            FLOG.i("load " + strTrim + " failed from plugin ");
                            if (str2.length() == 0) {
                                r24 = r15;
                            } else {
                                r24 = str2 + "->" + r15;
                            }
                            if (r113.c != null) {
                                sb4 = new StringBuilder();
                                sb4.append(str17);
                                sb4.append(r6.d(r113.c.getAbsolutePath()));
                            } else {
                                sb4 = new StringBuilder();
                                sb4.append(str21);
                                sb4.append(r6.d(r113.a.getAbsolutePath()));
                            }
                            r6.a(100043, SecExceptionCode.SEC_ERROR_INIT_CLAZZ_NULL_ERROR, "clazz == null", str11, r24, sb4.toString(), strTrim);
                            throw new SecException(SecExceptionCode.SEC_ERROR_INIT_CLAZZ_NULL_ERROR);
                        }
                        iSecurityGuardPlugin = (ISecurityGuardPlugin) clsA.newInstance();
                        str24 = str17;
                        str25 = str22;
                        ?? r215 = r15;
                        r114 = "->";
                        str26 = str21;
                        cVar2 = new com.alibaba.wireless.security.framework.c(str23, this, str, classLoaderA, aVar, iSecurityGuardPlugin);
                        dVar3 = this;
                        z2 = dVar3.h;
                        r8 = z2;
                        if (dVar3.m) {
                            r8 = (z2 ? 1 : 0) | 32;
                        }
                        if (dVar3.getMainPluginName().equalsIgnoreCase(str)) {
                            if (dVar3.l) {
                                r9 = r8;
                                r9 = (r8 == true ? 1 : 0) | 2;
                            }
                            r9 = r8;
                            str28 = dVar3.i;
                            r21 = r9;
                            if (str28 != null) {
                                r21 = r9;
                                if (str28.length() > 0) {
                                    r21 = (r9 == true ? 1 : 0) | 4;
                                }
                            }
                            r22 = r21;
                            if (com.alibaba.wireless.security.framework.utils.e.c(dVar3.c)) {
                                r22 = (r21 == true ? 1 : 0) | 8;
                            }
                            r23 = r22;
                            if (com.alibaba.wireless.security.framework.utils.e.d(dVar3.c)) {
                                r23 = (r22 == true ? 1 : 0) | 16;
                            }
                            if (dVar3.k != null) {
                                string4 = dVar3.k.a().toString();
                            } else {
                                string4 = str9;
                            }
                            if (dVar3.k == null) {
                                dVar3.k = new com.alibaba.wireless.security.framework.b(new JSONObject());
                            }
                            str27 = str12;
                            String str310 = str;
                            dVar3.f = iSecurityGuardPlugin.onPluginLoaded(context, null, cVar2, str27, Integer.valueOf((int) r23), string4, dVar3.r.getAbsolutePath(), dVar3.j, dVar3.k.a());
                            FLOG.printTimeCost(str310, str20, "onPluginLoaded", j5);
                            j5 = FLOG.get_currentTime();
                            r114 = str310;
                        } else {
                            str27 = str12;
                            r114 = str;
                            SGPluginExtras.slot = 0L;
                            iSecurityGuardPlugin.onPluginLoaded(context, dVar3.f, cVar2, str27, Integer.valueOf(r8 == true ? 1 : 0 ? 1 : 0));
                        }
                        ApmMonitorAdapter.jstageEnd(r114, "1_2");
                        if (boolValueOf.booleanValue() && !boolValueOf.booleanValue()) {
                            String strA4 = com.alibaba.wireless.security.framework.utils.e.a(classLoaderA, str27);
                            ApmMonitorAdapter.jstageStart(r114, "1_3");
                            dVar3.f.doCommand(10102, new Object[]{r114, str30, strA4});
                            ApmMonitorAdapter.jstageEnd(r114, "1_3");
                            FLOG.printTimeCost(r114, str20, "10102", j5);
                        }
                        SGPluginExtras.slot = 0L;
                        return cVar2;
                    } catch (Throwable th18) {
                        th = th18;
                        str3 = null;
                        r2 = r25;
                        r12 = str;
                        r1 = r2;
                        r11 = r113;
                        r1.a(r11, r12, str3);
                        throw th;
                    }
                }
                str4 = str29;
                ApmMonitorAdapter.jstageEnd(str, "1_0");
                if (str != null) {
                    if (str.equalsIgnoreCase(r25.getMainPluginName())) {
                        SGApmMonitorManager.getInstance().setMainPluginVersion(str7);
                    }
                }
                ApmMonitorAdapter.jstageEnd(str, "1_0");
                str8 = str4;
                FLOG.printTimeCost(str, str8, "getPackageInfo", j2);
                j3 = FLOG.get_currentTime();
                if (r25.o) {
                    str9 = InitSecurityBridge.BLANK_STRING;
                } else {
                    str9 = InitSecurityBridge.BLANK_STRING;
                }
                FLOG.i("MockTaobaoChannel - keepAliveProcs: " + strOptString);
                StringBuilder sb13 = new StringBuilder();
                sb13.append("MockTaobaoChannel - isKeepAliveProcess: ");
                if (r25.m) {
                    str10 = "yes";
                } else {
                    str10 = "no";
                }
                sb13.append(str10);
                FLOG.i(sb13.toString());
                FLOG.i("MockTaobaoChannel - pluginName: " + str);
                r15 = str + "(" + str7 + ")";
                String str311 = "->";
                if (str2.length() == 0) {
                    r5 = r15;
                } else {
                    r5 = str2 + "->" + r15;
                }
                if (!r25.d(string2, r5, false)) {
                    if (str2.length() == 0) {
                        r112 = r15;
                    } else {
                        r112 = str2 + "->" + r15;
                    }
                    if (r113.c != null) {
                        sb6 = new StringBuilder();
                        sb6.append("src:");
                        strD5 = r25.d(r113.c.getAbsolutePath());
                    } else {
                        sb6 = new StringBuilder();
                        sb6.append("zipfile:");
                        strD5 = r25.d(r113.a.getAbsolutePath());
                    }
                    sb6.append(strD5);
                    r25.a(100043, SecExceptionCode.SEC_ERROR_INIT_LOAD_REQUIREMENT_ERROR, "loadRequirements failed", string2, r112, sb6.toString(), InitSecurityBridge.BLANK_STRING);
                    throw new SecException(SecExceptionCode.SEC_ERROR_INIT_LOAD_REQUIREMENT_ERROR);
                }
                str11 = string2;
                r25.a(str, str7);
                ApmMonitorAdapter.jstageStart(str, "1_1");
                if (boolValueOf.booleanValue()) {
                    StringBuilder sb14 = new StringBuilder();
                    sb14.append("libsg");
                    sb14.append(str);
                    sb14.append("so-");
                    sb14.append(str7);
                    sb14.append(".so");
                    string3 = sb14.toString();
                    str12 = "sg" + str + "so-" + str7;
                    str13 = str30;
                    str14 = "zipfile:";
                    str30 = str7;
                    str15 = "1_1";
                    str16 = str8;
                    r25 = this;
                    str17 = "src:";
                    j4 = j3;
                    str18 = absolutePath2;
                    if (!r25.a(str13, absolutePath2, r113.c, string3, r113.d)) {
                        r16 = r15;
                        if (str2.length() != 0) {
                            r16 = str2 + "->" + r15;
                        }
                        ?? r216 = r16;
                        if (r113.c != null) {
                            sb2 = new StringBuilder();
                            sb2.append(str17);
                            strD2 = r25.d(r113.c.getAbsolutePath());
                        } else {
                            sb2 = new StringBuilder();
                            sb2.append(str14);
                            strD2 = r25.d(r113.a.getAbsolutePath());
                        }
                        sb2.append(strD2);
                        r25.a(100043, SecExceptionCode.SEC_ERROR_INIT_DECODESO_FAIL, InitSecurityBridge.BLANK_STRING, str11, r216, sb2.toString(), InitSecurityBridge.BLANK_STRING);
                        throw new SecException(SecExceptionCode.SEC_ERROR_INIT_DECODESO_FAIL);
                    }
                    str19 = string3;
                } else {
                    String str312 = str7;
                    str15 = "1_1";
                    str13 = str30;
                    str30 = str312;
                    j4 = j3;
                    str18 = absolutePath2;
                    str14 = "zipfile:";
                    str16 = str8;
                    str17 = "src:";
                    str19 = str9;
                    str12 = str19;
                }
                if (string == null) {
                    r6 = r25;
                    r6 = r25;
                    r111 = r15;
                    if (str2.length() != 0) {
                        r111 = str2 + "->" + r15;
                    }
                    ?? r217 = r111;
                    if (r113.c != null) {
                        sb5 = new StringBuilder();
                        sb5.append(str17);
                        strD4 = r6.d(r113.c.getAbsolutePath());
                    } else {
                        sb5 = new StringBuilder();
                        sb5.append(str14);
                        strD4 = r6.d(r113.a.getAbsolutePath());
                    }
                    sb5.append(strD4);
                    r6.a(100043, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_CLASS_ERROR, "miss pluginclass", str11, r217, sb5.toString(), InitSecurityBridge.BLANK_STRING);
                    throw new SecException(SecExceptionCode.SEC_ERROR_INIT_PLUGIN_CLASS_ERROR);
                }
                r6 = r25;
                r6 = r25;
                ApmMonitorAdapter.jstageEnd(str, str15);
                strTrim = string.trim();
                str20 = str16;
                long j14 = j4;
                str21 = str14;
                FLOG.printTimeCost(str, str20, "extractSoInPlugin", j14);
                long j15 = FLOG.get_currentTime();
                ApmMonitorAdapter.jstageStart(str, "1_2");
                str22 = str19;
                classLoaderA = r6.a(str13, str18, r113.d);
                clsA = r6.a(classLoaderA, strTrim);
                str23 = str13;
                FLOG.printTimeCost(str, str20, "createClassLoader", j15);
                j5 = FLOG.get_currentTime();
                if (clsA == null) {
                    FLOG.i("load " + strTrim + " failed from plugin ");
                    if (str2.length() == 0) {
                        r24 = r15;
                    } else {
                        r24 = str2 + "->" + r15;
                    }
                    if (r113.c != null) {
                        sb4 = new StringBuilder();
                        sb4.append(str17);
                        sb4.append(r6.d(r113.c.getAbsolutePath()));
                    } else {
                        sb4 = new StringBuilder();
                        sb4.append(str21);
                        sb4.append(r6.d(r113.a.getAbsolutePath()));
                    }
                    r6.a(100043, SecExceptionCode.SEC_ERROR_INIT_CLAZZ_NULL_ERROR, "clazz == null", str11, r24, sb4.toString(), strTrim);
                    throw new SecException(SecExceptionCode.SEC_ERROR_INIT_CLAZZ_NULL_ERROR);
                }
                iSecurityGuardPlugin = (ISecurityGuardPlugin) clsA.newInstance();
                str24 = str17;
                str25 = str22;
                ?? r218 = r15;
                r114 = "->";
                str26 = str21;
                cVar2 = new com.alibaba.wireless.security.framework.c(str23, this, str, classLoaderA, aVar, iSecurityGuardPlugin);
                dVar3 = this;
                z2 = dVar3.h;
                r8 = z2;
                if (dVar3.m) {
                    r8 = (z2 ? 1 : 0) | 32;
                }
                if (dVar3.getMainPluginName().equalsIgnoreCase(str)) {
                    if (dVar3.l) {
                        r9 = r8;
                        r9 = (r8 == true ? 1 : 0) | 2;
                    }
                    r9 = r8;
                    str28 = dVar3.i;
                    r21 = r9;
                    if (str28 != null) {
                        r21 = r9;
                        if (str28.length() > 0) {
                            r21 = (r9 == true ? 1 : 0) | 4;
                        }
                    }
                    r22 = r21;
                    if (com.alibaba.wireless.security.framework.utils.e.c(dVar3.c)) {
                        r22 = (r21 == true ? 1 : 0) | 8;
                    }
                    r23 = r22;
                    if (com.alibaba.wireless.security.framework.utils.e.d(dVar3.c)) {
                        r23 = (r22 == true ? 1 : 0) | 16;
                    }
                    if (dVar3.k != null) {
                        string4 = dVar3.k.a().toString();
                    } else {
                        string4 = str9;
                    }
                    if (dVar3.k == null) {
                        dVar3.k = new com.alibaba.wireless.security.framework.b(new JSONObject());
                    }
                    str27 = str12;
                    String str313 = str;
                    dVar3.f = iSecurityGuardPlugin.onPluginLoaded(context, null, cVar2, str27, Integer.valueOf((int) r23), string4, dVar3.r.getAbsolutePath(), dVar3.j, dVar3.k.a());
                    FLOG.printTimeCost(str313, str20, "onPluginLoaded", j5);
                    j5 = FLOG.get_currentTime();
                    r114 = str313;
                } else {
                    str27 = str12;
                    r114 = str;
                    SGPluginExtras.slot = 0L;
                    iSecurityGuardPlugin.onPluginLoaded(context, dVar3.f, cVar2, str27, Integer.valueOf(r8 == true ? 1 : 0 ? 1 : 0));
                }
                ApmMonitorAdapter.jstageEnd(r114, "1_2");
                if (boolValueOf.booleanValue()) {
                    String strA5 = com.alibaba.wireless.security.framework.utils.e.a(classLoaderA, str27);
                    ApmMonitorAdapter.jstageStart(r114, "1_3");
                    dVar3.f.doCommand(10102, new Object[]{r114, str30, strA5});
                    ApmMonitorAdapter.jstageEnd(r114, "1_3");
                    FLOG.printTimeCost(r114, str20, "10102", j5);
                }
                SGPluginExtras.slot = 0L;
                return cVar2;
            } catch (Throwable th19) {
                th = th19;
                str30 = str7;
                r3 = r25;
            }
            j2 = j6;
            z = false;
            strOptString = null;
            string2 = null;
            str5 = null;
            string = null;
            if (z) {
                PackageInfo packageInfoA4 = r25.a(str, r113, str2);
                str6 = packageInfoA4.versionName;
                string2 = packageInfoA4.applicationInfo.metaData.getString("dependencies");
                String string11 = packageInfoA4.applicationInfo.metaData.getString("keepaliveprocs");
                boolValueOf = Boolean.valueOf(packageInfoA4.applicationInfo.metaData.getBoolean("hasso", false));
                string = packageInfoA4.applicationInfo.metaData.getString("pluginclass");
                Boolean boolValueOf5 = Boolean.valueOf(packageInfoA4.applicationInfo.metaData.getBoolean("thirdpartyso", false));
                aVar.c = packageInfoA4;
                aVar.a(packageInfoA4, str);
                str7 = str6;
                strOptString = string11;
                boolValueOf = boolValueOf5;
            } else {
                str7 = str5;
            }
            r13 = str;
            r4 = r3;
            r14 = r113;
            str3 = str30;
            r1 = r4;
            r12 = r13;
            r11 = r14;
        } catch (Throwable th20) {
            th = th20;
            r11 = r113;
            r12 = str;
            str3 = null;
            r1 = r25;
        }
        try {
            r1.a(r11, r12, str3);
            throw th;
        } catch (Throwable th21) {
            SGPluginExtras.slot = 0L;
            throw th21;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:46:0x0118 A[PHI: r3
      0x0118: PHI (r3v8 com.alibaba.wireless.security.framework.ISGPluginInfo) = (r3v3 com.alibaba.wireless.security.framework.c), (r3v5 com.alibaba.wireless.security.framework.ISGPluginInfo) binds: [B:33:0x00e4, B:37:0x00f1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x014a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0150  */
    /* JADX WARN: Code duplicated, block: B:69:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x016d A[SYNTHETIC] */
    public boolean d(String str, String str2, boolean z) throws SecException {
        String strA;
        String str3 = str;
        if (str3 == null || str3.trim().length() == 0) {
            return true;
        }
        String[] strArrSplit = str3.split(";");
        char c2 = 0;
        int i2 = 0;
        while (i2 < strArrSplit.length) {
            String strTrim = strArrSplit[i2].trim();
            if (strTrim.length() != 0) {
                String[] strArrSplit2 = strTrim.split(":");
                if (strArrSplit2.length != 2) {
                    a(100040, 128, "nameVersionPair.length != 2", strTrim, str2, androidx.work.impl.utils.d.a(InitSecurityBridge.BLANK_STRING, z), androidx.appcompat.view.menu.c.a(i2, InitSecurityBridge.BLANK_STRING));
                    throw new SecException(128);
                }
                int iIndexOf = str2.indexOf(strArrSplit2[c2]);
                if (iIndexOf >= 0) {
                    int iIndexOf2 = str2.indexOf("(", iIndexOf);
                    int iIndexOf3 = str2.indexOf(")", iIndexOf);
                    if (iIndexOf2 < 0 || iIndexOf3 < 0 || iIndexOf2 > iIndexOf3) {
                        a(100040, SecExceptionCode.SEC_ERROR_INIT_INDEX_ERROR, "indexLeftP < 0 || indexRightP < 0 || indexLeftP > indexRightP", androidx.appcompat.view.menu.c.a(iIndexOf2, InitSecurityBridge.BLANK_STRING), androidx.appcompat.view.menu.c.a(iIndexOf3, InitSecurityBridge.BLANK_STRING), InitSecurityBridge.BLANK_STRING, androidx.appcompat.view.menu.c.a(i2, InitSecurityBridge.BLANK_STRING));
                        throw new SecException(SecExceptionCode.SEC_ERROR_INIT_INDEX_ERROR);
                    }
                    String strSubstring = str2.substring(iIndexOf2 + 1, iIndexOf3);
                    if (b(strSubstring, strArrSplit2[1]) < 0) {
                        StringBuilder sbA = androidx.appcompat.view.a.a("version ", strSubstring, " of ");
                        sbA.append(strArrSplit2[0]);
                        sbA.append(" is not meet the requirement: ");
                        sbA.append(strArrSplit2[1]);
                        String string = sbA.toString();
                        if (str2.length() != 0) {
                            string = com.aliexpress.framework.base.a.a(string, ", depended by: ", str2);
                        }
                        if (!z) {
                            a(100040, 113, "versionCompare(parentPluginVersion, nameVersionPair[1]) < 0", strSubstring, strArrSplit2[0], strArrSplit2[1], androidx.appcompat.view.menu.c.a(i2, InitSecurityBridge.BLANK_STRING));
                        }
                        throw new SecException(string, 113);
                    }
                } else {
                    com.alibaba.wireless.security.framework.c cVarC = this.d.get(strArrSplit2[0]);
                    if (cVarC == null) {
                        try {
                            cVarC = c(strArrSplit2[0], str2, !z);
                            th = null;
                        } catch (Throwable th) {
                            th = th;
                        }
                        if (cVarC == null) {
                            if (!z) {
                                if (th instanceof SecException) {
                                    throw th;
                                }
                                a(100040, SecExceptionCode.SEC_ERROR_INIT_STRONG_DEPEND_ERROR, "throwable in loadPluginInner", d8.b.a(InitSecurityBridge.BLANK_STRING, th), str3, str2, androidx.appcompat.view.menu.c.a(i2, InitSecurityBridge.BLANK_STRING));
                                throw new SecException(str2, SecExceptionCode.SEC_ERROR_INIT_STRONG_DEPEND_ERROR);
                            }
                        } else if (b(cVarC.getVersion(), strArrSplit2[1]) < 0) {
                            strA = "version " + cVarC.getVersion() + " of " + strArrSplit2[0] + " is not meet the requirement: " + strArrSplit2[1];
                            if (str2.length() != 0) {
                                strA = com.aliexpress.framework.base.a.a(strA, ", depended by: ", str2);
                            }
                            if (!z) {
                                a(100040, 113, "versionCompare(dependPlugin.getVersion(), nameVersionPair[1]) < 0", cVarC.getVersion(), strArrSplit2[0], strArrSplit2[1], androidx.appcompat.view.menu.c.a(i2, InitSecurityBridge.BLANK_STRING));
                            }
                            throw new SecException(strA, 113);
                        }
                    } else if (b(cVarC.getVersion(), strArrSplit2[1]) < 0) {
                        strA = "version " + cVarC.getVersion() + " of " + strArrSplit2[0] + " is not meet the requirement: " + strArrSplit2[1];
                        if (str2.length() != 0) {
                            strA = com.aliexpress.framework.base.a.a(strA, ", depended by: ", str2);
                        }
                        if (!z) {
                            a(100040, 113, "versionCompare(dependPlugin.getVersion(), nameVersionPair[1]) < 0", cVarC.getVersion(), strArrSplit2[0], strArrSplit2[1], androidx.appcompat.view.menu.c.a(i2, InitSecurityBridge.BLANK_STRING));
                        }
                        throw new SecException(strA, 113);
                    }
                }
            }
            i2++;
            c2 = 0;
            str3 = str;
        }
        return true;
    }

    private File b(File file) {
        if (file.exists() && file.isDirectory() && this.l) {
            File file2 = new File(file, "main");
            if (!file2.exists()) {
                file2.mkdirs();
            }
            if (file2.exists()) {
                return file2;
            }
        }
        return file;
    }

    private File b(String str) {
        if (this.i != null) {
            return null;
        }
        String strA = com.alibaba.wireless.security.framework.utils.e.a(d.class.getClassLoader(), android.taobao.windvane.embed.a.c("sg", str));
        if (strA == null || strA.length() <= 0) {
            return null;
        }
        return new File(strA);
    }

    private HashMap<String, String> c() {
        String str;
        ApplicationInfo applicationInfo = this.c.getApplicationInfo();
        if (applicationInfo == null || (str = applicationInfo.nativeLibraryDir) == null) {
            return null;
        }
        String[] strArr = {"libsgmain", "libsgsecuritybody", "libsgmiddletier"};
        HashMap<String, String> map = new HashMap<>();
        for (int i2 = 0; i2 < 3; i2++) {
            String str2 = strArr[i2];
            File file = new File(str, android.taobao.windvane.jsbridge.api.d.b(str2, "so.version.so"));
            if (file.isFile()) {
                map.put(str2, com.alibaba.wireless.security.framework.utils.a.a(file));
            }
        }
        return map;
    }

    private String b(Class<?> cls) {
        InterfacePluginInfo interfacePluginInfo = (InterfacePluginInfo) cls.getAnnotation(InterfacePluginInfo.class);
        if (interfacePluginInfo == null) {
            return null;
        }
        return interfacePluginInfo.pluginName();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0033  */
    private File a(Context context) throws SecException {
        String str;
        if (context == null) {
            a(100038, SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING);
            throw new SecException(SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT);
        }
        try {
            String str2 = context.getApplicationInfo().sourceDir;
            if (str2 != null) {
                File file = new File(str2);
                if (file.exists()) {
                    str = (file.lastModified() / 1000) + InitSecurityBridge.BLANK_STRING;
                } else {
                    str = null;
                }
            } else {
                str = null;
            }
            if (str == null) {
                throw new SecException(SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED);
            }
            File dir = context.getDir("SGLib", 0);
            this.r = dir;
            if (dir == null || !dir.exists()) {
                a(100038, SecExceptionCode.SEC_ERROR_INIT_FAILED_GET_ROOTDIR, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING + this.r, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING);
                throw new SecException(SecExceptionCode.SEC_ERROR_INIT_FAILED_GET_ROOTDIR);
            }
            File file2 = new File(this.r.getAbsolutePath(), "app_".concat(str));
            if (!file2.exists()) {
                file2.mkdirs();
                if (!file2.exists()) {
                    file2.mkdirs();
                }
            }
            if (x && file2.exists()) {
                x = false;
                a(this.r, "app_".concat(str));
            }
            if (file2.exists()) {
                return file2;
            }
            a(100038, SecExceptionCode.SEC_ERROR_INIT_EXTRACT_DIR_NOT_EXISTED, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING);
            throw new SecException(SecExceptionCode.SEC_ERROR_INIT_EXTRACT_DIR_NOT_EXISTED);
        } catch (Throwable th) {
            a(100038, SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED, InitSecurityBridge.BLANK_STRING, d8.b.a(InitSecurityBridge.BLANK_STRING, th), InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING);
            throw new SecException(th, SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED);
        }
    }

    private boolean b(File file, File file2) {
        try {
            Class.forName("android.system.Os").getDeclaredMethod("symlink", String.class, String.class).invoke(null, file.getAbsolutePath(), file2.getAbsolutePath());
            return true;
        } catch (Throwable th) {
            FLOG.w("create symbolic link( " + file2.getAbsolutePath() + " -> " + file.getAbsolutePath() + " ) failed", th);
            a(100047, 1, th.toString(), file.getAbsolutePath(), file2.getAbsolutePath(), InitSecurityBridge.BLANK_STRING + Build.VERSION.SDK_INT, InitSecurityBridge.BLANK_STRING);
            return false;
        }
    }

    private boolean b(String str, File file) {
        try {
            String[] strArr = {"main", "middletier", "securitybody"};
            for (int i2 = 0; i2 < 3; i2++) {
                if (str.equals(strArr[i2])) {
                    for (int i3 = 0; i3 < 3; i3++) {
                        if (!str.equals(strArr[i3])) {
                            if (!new File(file.getParent() + "/libsg" + strArr[i3] + ".so").exists()) {
                                return false;
                            }
                        }
                    }
                    return true;
                }
            }
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }

    private boolean c(File file) {
        String canonicalPath;
        if (file == null || file.getParentFile() == null || this.s == null) {
            return false;
        }
        String canonicalPath2 = null;
        try {
            canonicalPath = file.getParentFile().getCanonicalPath();
            try {
                canonicalPath2 = this.s.getCanonicalPath();
            } catch (IOException e2) {
                e = e2;
                FLOG.w(InitSecurityBridge.BLANK_STRING, e);
            }
        } catch (IOException e3) {
            e = e3;
            canonicalPath = null;
        }
        return canonicalPath != null && TextUtils.equals(canonicalPath, canonicalPath2);
    }

    private boolean c(File file, File file2) {
        try {
            return file.getCanonicalPath().equals(file2.getCanonicalPath());
        } catch (Throwable th) {
            FLOG.w(InitSecurityBridge.BLANK_STRING, th);
            a(100046, 0, th.toString(), file.getAbsolutePath(), file2.getAbsolutePath(), InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0065  */
    private File a(Context context, com.alibaba.wireless.security.framework.b bVar) {
        File file;
        if (com.alibaba.wireless.security.framework.utils.e.c(context) || bVar == null || bVar.b() == 0 || bVar.c() == null || bVar.c().length() <= 0) {
            return null;
        }
        if (g()) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.r.getAbsolutePath());
            String str = File.separator;
            com.lazada.msg.ui.component.translationpanel.i.b(sb, str, "upds", str, "libs");
            sb.append(str);
            sb.append(bVar.b());
            sb.append(str);
            sb.append(bVar.c());
            file = new File(sb.toString());
            if (!a(file, bVar.b())) {
                file = null;
            }
        } else {
            file = null;
        }
        if (file == null || !file.isDirectory()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.q.getAbsolutePath());
            String str2 = File.separator;
            sb2.append(str2);
            sb2.append("libs");
            sb2.append(str2);
            sb2.append(bVar.b());
            sb2.append(str2);
            sb2.append(bVar.c());
            file = new File(sb2.toString());
            if (!a(file, bVar.b())) {
                file = null;
            }
        }
        if (file == null || file.exists()) {
            return file;
        }
        return null;
    }

    private File a(String str, File file) throws Throwable {
        String str2;
        Throwable th;
        IOException iOException;
        ZipFile zipFile;
        ZipFile zipFile2 = null;
        File fileA = null;
        try {
            str2 = this.c.getApplicationInfo().sourceDir;
        } catch (Throwable unused) {
            str2 = null;
        }
        if (str2 == null) {
            return null;
        }
        String strB = android.taobao.windvane.extra.uc.i.b("libsg", str, ".so");
        try {
            FLOG.i("Plugin not existed in the application library path, maybe installed in x86 phone, or the armeabi-v7a existed");
            zipFile = new ZipFile(str2);
            try {
                try {
                    for (String str3 : v) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("lib");
                        String str4 = File.separator;
                        sb.append(str4);
                        sb.append(str3);
                        sb.append(str4);
                        sb.append(strB);
                        String string = sb.toString();
                        if (zipFile.getEntry(string) != null) {
                            w = str3;
                            fileA = a(str, file, zipFile, string);
                            break;
                        }
                        th = th;
                        zipFile2 = zipFile;
                        if (zipFile2 == null) {
                            throw th;
                        }
                        try {
                            zipFile2.close();
                            throw th;
                        } catch (Throwable unused2) {
                            throw th;
                        }
                    }
                    try {
                        zipFile.close();
                    } catch (Throwable unused3) {
                    }
                    return fileA;
                } catch (IOException e2) {
                    iOException = e2;
                    FLOG.w("getPluginFile throws exception", iOException);
                    a(100047, 3, iOException.toString(), str, d(str2), InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING);
                    if (zipFile != null) {
                        try {
                            zipFile.close();
                        } catch (Throwable unused4) {
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                zipFile2 = zipFile;
            }
        } catch (IOException e3) {
            iOException = e3;
            zipFile = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private File a(String str, File file, String str2, String str3) throws Throwable {
        Throwable th;
        IOException iOException;
        ZipFile zipFile;
        ZipFile zipFile2 = null;
        if (str2 != null) {
            try {
                try {
                    if (str3 != null) {
                        try {
                            FLOG.i("Plugin not existed in the application library path, maybe installed in x86 phone, or the armeabi-v7a existed");
                            zipFile = new ZipFile(str2);
                            try {
                                File fileA = a(str, file, zipFile, str3);
                                zipFile.close();
                                return fileA;
                            } catch (IOException e2) {
                                iOException = e2;
                                FLOG.w("getPluginFile throws exception", iOException);
                                a(100047, 3, iOException.toString(), str, d(str2), InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING);
                                if (zipFile != null) {
                                    zipFile.close();
                                }
                                return null;
                            }
                        } catch (IOException e3) {
                            iOException = e3;
                            zipFile = null;
                        } catch (Throwable th2) {
                            th = th2;
                            if (zipFile2 == null) {
                                throw th;
                            }
                            try {
                                zipFile2.close();
                                throw th;
                            } catch (Throwable unused) {
                                throw th;
                            }
                        }
                    }
                } catch (Throwable unused2) {
                }
            } catch (Throwable th3) {
                th = th3;
                zipFile2 = zipFile;
            }
        }
        return null;
    }

    private File a(String str, File file, ZipFile zipFile, String str2) throws IOException {
        ZipEntry entry;
        if (zipFile != null && str2 != null && (entry = zipFile.getEntry(str2)) != null && com.alibaba.wireless.security.framework.utils.a.a(entry.getName())) {
            StringBuilder sbA = androidx.appcompat.view.a.a("libsg", str, "_inner");
            sbA.append(entry.getTime());
            sbA.append(".zip");
            File file2 = new File(file, sbA.toString());
            if ((file2.exists() && file2.length() == entry.getSize()) || com.alibaba.wireless.security.framework.utils.e.a(zipFile, entry, file2)) {
                FLOG.i("Extract success");
                return file2;
            }
            FLOG.i("Extract failed!!");
        }
        return null;
    }

    private Class<?> a(ClassLoader classLoader, String str) {
        String str2;
        Class<?> cls;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            cls = Class.forName(str, true, classLoader);
            str2 = str;
        } catch (Throwable th) {
            str2 = str;
            a(100042, SecExceptionCode.SEC_ERROR_INIT_LOAD_CLASS_ERROR, "Class.forName failed", d8.b.a(InitSecurityBridge.BLANK_STRING, th), str2, classLoader.toString(), InitSecurityBridge.BLANK_STRING);
            cls = null;
        }
        StringBuilder sbA = androidx.appcompat.view.a.a("    loadClassFromClassLoader( ", str2, " ) used time: ");
        sbA.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sbA.append(" ms");
        FLOG.i(sbA.toString());
        return cls;
    }

    private ClassLoader a(String str, String str2, boolean z) {
        if (!z) {
            try {
                this.g.a();
            } finally {
                if (!z) {
                    this.g.c();
                }
            }
        }
        ApplicationInfo applicationInfo = this.c.getApplicationInfo();
        StringBuilder sb = new StringBuilder();
        sb.append(applicationInfo.nativeLibraryDir);
        String str3 = File.pathSeparator;
        sb.append(str3);
        sb.append(str2);
        String string = sb.toString();
        if (this.i != null) {
            string = string + str3 + this.i;
            FLOG.i("add path to native classloader " + string);
        }
        if (w != null) {
            string = string + str3 + applicationInfo.sourceDir + "!/lib/" + w;
        }
        if (Build.VERSION.SDK_INT >= 34) {
            try {
                new File(str).setReadOnly();
            } catch (Exception unused) {
            }
        }
        return !"6.0.1".equalsIgnoreCase(Build.VERSION.RELEASE) ? new PathClassLoader(str, string, d.class.getClassLoader()) : new DexClassLoader(str, str2, string, d.class.getClassLoader());
    }

    public <T> T a(Class<T> cls) throws SecException {
        String strB;
        Object obj = this.e.get(cls);
        if (obj != null) {
            return cls.cast(obj);
        }
        if (this.k != null) {
            strB = this.k.e();
            if (strB == null || strB.length() == 0) {
                strB = this.k.a(cls.getName());
            }
        } else {
            strB = null;
        }
        if (strB == null || strB.length() == 0) {
            strB = b((Class<?>) cls);
        }
        if (strB == null || strB.length() == 0) {
            throw new SecException(SecExceptionCode.SEC_ERROR_INIT_NO_ANNOTATION);
        }
        ISGPluginInfo pluginInfo = getPluginInfo(strB);
        if (pluginInfo == null) {
            if (this.m && getMainPluginName().equals(strB)) {
                throw new SecException(110);
            }
            return null;
        }
        Object obj2 = pluginInfo.getSGPluginEntry().getInterface(cls);
        if (obj2 != null) {
            this.e.put(cls, obj2);
            return cls.cast(obj2);
        }
        String name = cls.getName();
        StringBuilder sbB = v.b(strB, "(");
        sbB.append(pluginInfo.getVersion());
        sbB.append(")");
        a(100045, SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED, InitSecurityBridge.BLANK_STRING, name, sbB.toString(), d(pluginInfo.getPluginPath()), InitSecurityBridge.BLANK_STRING);
        throw new SecException(SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, int i3, String str, String str2, String str3, String str4, String str5) {
        UserTrackMethodJniBridge.addUtRecord(androidx.appcompat.view.menu.c.a(i2, InitSecurityBridge.BLANK_STRING), i3, 0, com.alibaba.wireless.security.open.initialize.c.a(), 0L, str, str2, str3, str4, str5);
    }

    public void a(Context context, String str, String str2, boolean z, Object... objArr) {
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        this.c = context;
        this.j = str;
        this.l = com.alibaba.wireless.security.framework.utils.e.b(context);
        this.h = z;
        this.b = new ArrayList();
        UserTrackMethodJniBridge.init(this.c);
        if (str2 != null && !str2.isEmpty()) {
            this.i = str2;
        }
        try {
            f();
        } catch (SecException | Exception unused) {
        }
        this.p = this.o;
    }

    private void a(j jVar, String str, String str2) throws Throwable {
        if (c(jVar.c)) {
            int iB = this.k.b();
            a(100048, SecExceptionCode.SEC_ERROR_INIT_DYNAMIC_UPDATE_ERROR, "Write dyInit.config", android.taobao.windvane.embed.a.c("PluginName=", str), android.taobao.windvane.embed.a.c("PluginVersion=", str2), androidx.appcompat.view.menu.c.a(iB, "LibDeployVersion="), androidx.work.impl.utils.d.a("write success=", com.alibaba.wireless.security.framework.utils.a.a(new File(this.q, "dyInit.config"), Integer.toString(iB))));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(File file) {
        String[] list;
        if (file.isDirectory() && (list = file.list()) != null) {
            for (String str : list) {
                a(new File(file, str));
            }
        }
        file.delete();
    }

    private void a(File file, String str) {
        new Thread(new a(file, str), "SGCleanFile").start();
    }

    public void a(String str) {
        if (!g() || str == null) {
            return;
        }
        File file = new File(e(), "upds/libs/".concat(str));
        if (!file.isDirectory()) {
            this.b.add(new i(file));
            return;
        }
        File file2 = new File(file, "FBD");
        if (com.alibaba.wireless.security.framework.utils.a.a(file2, "1")) {
            return;
        }
        this.b.add(new h(file2));
    }

    public void a(boolean z) {
        boolean z2;
        if (z) {
            z2 = true;
            this.o = true;
        } else {
            this.o = this.p;
            z2 = this.n;
        }
        this.m = z2;
    }

    private boolean a() {
        com.alibaba.wireless.security.framework.b bVarA;
        File file = new File(e(), "upds");
        File file2 = new File(file, "update.config");
        File file3 = new File(d(), "update.config");
        if (!file2.isFile() || (bVarA = com.alibaba.wireless.security.framework.b.a(file2)) == null) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(file);
        String str = File.separator;
        sb.append(str);
        sb.append("libs");
        sb.append(str);
        sb.append(bVarA.b());
        File file4 = new File(sb.toString(), "FBD");
        HashMap<String, String> mapD = bVarA.d();
        HashMap<String, String> mapC = c();
        if (!file4.exists() && mapD != null && mapD.equals(mapC)) {
            try {
                this.g.a();
                file3.delete();
                String strA = com.alibaba.wireless.security.framework.utils.a.a(file2);
                if (strA != null && com.alibaba.wireless.security.framework.utils.a.a(file3, strA)) {
                    return true;
                }
                this.b.add(new g(strA, file3, file2));
            } finally {
                this.g.c();
            }
        }
        return false;
    }

    private boolean a(File file, int i2) {
        return new File(file, ".finish").isFile();
    }

    /* JADX WARN: Code duplicated, block: B:68:0x00c3 A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00b9 A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
    private boolean a(File file, File file2) {
        File file3;
        FileChannel channel;
        FileChannel channel2;
        File file4 = new File(file2.getAbsolutePath() + ".tmp." + Process.myPid());
        boolean zRenameTo = false;
        try {
            if (file4.exists()) {
                file4.delete();
            }
            file3 = file;
            try {
                channel2 = new FileInputStream(file3).getChannel();
                try {
                    channel = new FileOutputStream(file4).getChannel();
                    try {
                        channel.transferFrom(channel2, 0L, channel2.size());
                        channel2.close();
                        try {
                            channel.close();
                            if (file4.length() == file3.length()) {
                                if (!file2.exists()) {
                                    zRenameTo = file4.renameTo(file2);
                                } else if (file2.length() == file3.length()) {
                                    zRenameTo = true;
                                } else {
                                    file2.delete();
                                    zRenameTo = file4.renameTo(file2);
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            channel2 = null;
                            try {
                                FLOG.w(InitSecurityBridge.BLANK_STRING, th);
                                a(100047, 2, th.toString(), d(file3.getAbsolutePath()), d(file2.getAbsolutePath()), d(file4.getAbsolutePath()), InitSecurityBridge.BLANK_STRING);
                            } finally {
                                if (channel2 != null) {
                                    try {
                                        channel2.close();
                                    } catch (Throwable th2) {
                                        FLOG.w(InitSecurityBridge.BLANK_STRING, th2);
                                    }
                                }
                                if (channel != null) {
                                    try {
                                        channel.close();
                                    } catch (Throwable th3) {
                                        FLOG.w(InitSecurityBridge.BLANK_STRING, th3);
                                    }
                                }
                                file4.delete();
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    channel = null;
                }
            } catch (Throwable th6) {
                th = th6;
                channel = null;
                channel2 = null;
                FLOG.w(InitSecurityBridge.BLANK_STRING, th);
                a(100047, 2, th.toString(), d(file3.getAbsolutePath()), d(file2.getAbsolutePath()), d(file4.getAbsolutePath()), InitSecurityBridge.BLANK_STRING);
                return zRenameTo;
            }
        } catch (Throwable th7) {
            th = th7;
            file3 = file;
        }
        return zRenameTo;
    }

    private boolean a(String str, String str2) throws SecException {
        for (Map.Entry<String, com.alibaba.wireless.security.framework.c> entry : this.d.entrySet()) {
            String key = entry.getKey();
            com.alibaba.wireless.security.framework.c value = entry.getValue();
            String strA = value.a("reversedependencies");
            if (strA != null) {
                String[] strArrSplit = strA.split(";");
                for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                    String strTrim = strArrSplit[i2].trim();
                    if (strTrim.length() != 0) {
                        String[] strArrSplit2 = strTrim.split(":");
                        if (strArrSplit2.length != 2) {
                            String str3 = str + "(" + str2 + ")";
                            StringBuilder sbB = v.b(key, "(");
                            sbB.append(value.getVersion());
                            sbB.append(")");
                            a(100041, SecExceptionCode.SEC_ERROR_INIT_NAME_VERSION_REVERSE_ERROR, "nameVersionPair.length != 2", str3, sbB.toString(), d(value.getPluginPath()), strA);
                            throw new SecException(SecExceptionCode.SEC_ERROR_INIT_NAME_VERSION_REVERSE_ERROR);
                        }
                        if (strArrSplit2[0].equalsIgnoreCase(str) && b(str2, strArrSplit2[1]) < 0) {
                            StringBuilder sbC = ag0.i.c("plugin ", str, "(", str2, ") is not meet the reverse dependency of ");
                            sbC.append(key);
                            sbC.append("(");
                            sbC.append(value.getVersion());
                            sbC.append("): ");
                            sbC.append(strArrSplit2[0]);
                            sbC.append("(");
                            String strB = a0.b(sbC, strArrSplit2[1], ")");
                            a(100041, SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET, strB, d.class.getClassLoader().toString(), d(value.getPluginPath()), strA, androidx.appcompat.view.menu.c.a(i2, InitSecurityBridge.BLANK_STRING));
                            throw new SecException(strB, SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET);
                        }
                    }
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:93:0x0159 A[Catch: all -> 0x006c, TRY_ENTER, TRY_LEAVE, TryCatch #3 {, blocks: (B:4:0x0008, B:9:0x0013, B:14:0x001b, B:16:0x002a, B:18:0x0030, B:20:0x0034, B:24:0x0041, B:30:0x0071, B:33:0x007a, B:39:0x008d, B:54:0x00bf, B:60:0x00d6, B:69:0x010d, B:93:0x0159, B:97:0x0162, B:98:0x0167, B:77:0x011c, B:79:0x012a, B:86:0x013b, B:91:0x014f), top: B:106:0x0008, inners: #0 }] */
    private synchronized boolean a(String str, String str2, File file, String str3, boolean z) {
        String absolutePath;
        File file2;
        if (com.alibaba.wireless.security.framework.utils.e.c(this.c)) {
            return true;
        }
        if (this.i != null) {
            return true;
        }
        if (file != null) {
            if (new File(file.getParent(), str3).exists()) {
                if (!c(file)) {
                    return true;
                }
                if (this.l) {
                    File file3 = new File(str2, str3);
                    if (file3.exists()) {
                        return true;
                    }
                    a(100039, SecExceptionCode.SEC_ERROR_INIT_TARGET_FILE_ERROR, "return true without extraction", "apkPath=" + str + ",srcLibDir=" + file, file3.getAbsolutePath(), str3, com.alibaba.wireless.security.framework.utils.e.a(this.c));
                }
            }
            absolutePath = file.getAbsolutePath();
        } else {
            absolutePath = str;
        }
        if (!z) {
            this.g.a();
        }
        try {
            file2 = new File(str2, str3);
            try {
                if (file2.exists()) {
                    if (!z) {
                        this.g.c();
                    }
                    return true;
                }
                if (com.alibaba.wireless.security.framework.utils.e.a(absolutePath, str3, file2)) {
                    if (!this.l && c(file)) {
                        a(100039, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_UPDATED_ERROR, "so extracted in child process", absolutePath, file2.getAbsolutePath(), str3, com.alibaba.wireless.security.framework.utils.e.a(this.c));
                    }
                    if (!z) {
                        this.g.c();
                    }
                    return true;
                }
                ApplicationInfo applicationInfo = this.c.getApplicationInfo();
                if (com.alibaba.wireless.security.framework.utils.e.a(applicationInfo.sourceDir, str3, file2)) {
                    if (!z) {
                        this.g.c();
                    }
                    return true;
                }
                String[] strArr = applicationInfo.splitSourceDirs;
                for (int i2 = 0; i2 < strArr.length; i2++) {
                    FLOG.i("zipFilePath3[" + i2 + "] = " + strArr[i2]);
                    if (com.alibaba.wireless.security.framework.utils.e.a(strArr[i2], str3, file2)) {
                        if (!z) {
                            this.g.c();
                        }
                        return true;
                    }
                }
                if (!z) {
                    this.g.c();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                try {
                    a(100039, SecExceptionCode.SEC_ERROR_INIT_DECODESO_FAIL, th.toString(), i(), d(absolutePath), file2 != null ? d(file2.getAbsolutePath()) : InitSecurityBridge.BLANK_STRING, file != null ? d(file.getAbsolutePath()) : InitSecurityBridge.BLANK_STRING);
                    FLOG.w(InitSecurityBridge.BLANK_STRING, th);
                    if (!z) {
                        this.g.c();
                    }
                } catch (Throwable th2) {
                    if (!z) {
                        this.g.c();
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            file2 = null;
        }
    }
}
