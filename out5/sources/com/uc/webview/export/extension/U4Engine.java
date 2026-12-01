package com.uc.webview.export.extension;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import com.uc.crashsdk.export.ExitType;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.ErrorCode;
import com.uc.webview.base.Log;
import com.uc.webview.base.UCKnownException;
import com.uc.webview.base.annotations.Api;
import com.uc.webview.base.cyclone.BSError;
import com.uc.webview.base.io.PathUtils;
import com.uc.webview.base.task.l;
import com.uc.webview.base.v;
import com.uc.webview.internal.setup.a0;
import com.uc.webview.internal.setup.component.a2;
import com.uc.webview.internal.setup.component.b2;
import com.uc.webview.internal.setup.component.n;
import com.uc.webview.internal.setup.component.n0;
import com.uc.webview.internal.setup.component.v1;
import com.uc.webview.internal.setup.component.w1;
import com.uc.webview.internal.setup.d1;
import com.uc.webview.internal.setup.e1;
import com.uc.webview.internal.setup.h0;
import com.uc.webview.internal.setup.i1;
import com.uc.webview.internal.setup.j1;
import com.uc.webview.internal.setup.k;
import com.uc.webview.internal.setup.q0;
import com.uc.webview.internal.setup.s;
import com.uc.webview.internal.setup.s0;
import com.uc.webview.internal.setup.t;
import com.uc.webview.internal.setup.v0;
import com.uc.webview.internal.setup.w;
import com.uc.webview.internal.setup.y;
import com.uc.webview.internal.setup.z;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public final class U4Engine {

    @Deprecated
    public static final int CORE_READY_READY_REASON_DOWNLOAD_FALLCK = 3;

    @Deprecated
    public static final int CORE_READY_READY_REASON_INIT_FAILED = 2;

    @Deprecated
    public static final int CORE_READY_READY_REASON_INIT_SUCCESS = 1;
    public static final int CORE_TYPE_READY_REASON_DOWNLOAD_FALLCK = 3;

    @Deprecated
    public static final int CORE_TYPE_READY_REASON_INIT_FAILED = 2;
    public static final int CORE_TYPE_READY_REASON_INIT_SUCCESS = 1;
    private static final String TAG = "U4Engine";

    @Api
    public interface Extractor {

        @Api
        public static class Client {
            public void onExists(File file, File file2) {
            }

            public void onFailed(UCKnownException uCKnownException) {
            }

            public boolean onStart(File file, File file2) {
                return true;
            }

            public void onSuccess(File file) {
            }

            public boolean onVerification(File file, File file2) {
                return false;
            }
        }

        Extractor setASync(boolean z);

        Extractor setClient(Client client);

        Extractor setCompressedFile(File file);

        Extractor setContext(Context context);

        Extractor setForceVerification(boolean z);

        Extractor setSpecifiedDir(File file);

        void start() throws UCKnownException;
    }

    @Api
    public interface IDownloadHandle {
        void cancel();

        void restart();
    }

    @Api
    public interface Initializer {
        Initializer setAuthKey(String str);

        Initializer setAuthKey(String[] strArr);

        Initializer setClient(InitializerClient initializerClient);

        Initializer setCompressedFile(File file);

        Initializer setContext(Context context);

        Initializer setDecompressedDir(File file);

        Initializer setDownloader(IUrlDownloader iUrlDownloader);

        Initializer setSpecifiedDir(File file);

        Initializer setUrl(String str);

        void start() throws UCKnownException;
    }

    @Api
    public static class InitializerClient {
        public void onCoreTypeReady(int i, int i2) {
        }

        public IRunningCoreInfo onDecideCore(IRunningCoreInfo iRunningCoreInfo, IRunningCoreInfo iRunningCoreInfo2) {
            return null;
        }

        public void onDexReady(ClassLoader classLoader) {
        }

        public void onDownloadFinish(String str, File file) {
        }

        public void onDownloadProgress(int i) {
        }

        public boolean onDownloadStart(String str, IDownloadHandle iDownloadHandle) {
            return true;
        }

        public void onExtractFinish(File file) {
        }

        public boolean onExtractStart(File file, File file2) {
            return true;
        }

        public void onFailed(IRunningCoreInfo iRunningCoreInfo) {
        }

        public void onInitStart(IRunningCoreInfo iRunningCoreInfo) {
        }

        public void onNativeReady(File file) {
        }

        public void onSuccess(IRunningCoreInfo iRunningCoreInfo) {
        }
    }

    @Api
    public interface UpgradingObserver {
        void onFailed(int i, Object obj);

        void onProgress(int i);

        void onStart();

        void onSuccess(ICoreVersion iCoreVersion);
    }

    public static void addInitProcessCallback(ValueCallback<Integer> valueCallback) {
        a0 a0Var = d1.a.b;
        if (valueCallback == null) {
            a0Var.getClass();
            return;
        }
        a0Var.b.set(true);
        y yVar = z.a;
        synchronized (yVar.a) {
            yVar.a.add(valueCallback);
        }
        if (a0Var.c.get() > 0) {
            for (int i = 0; i <= 14; i++) {
                int i2 = 1 << i;
                if (a0Var.a(i2)) {
                    z.a.getClass();
                    l.b("Setup.st", new w(valueCallback, Integer.valueOf(i2)));
                }
            }
        }
    }

    public static void cleanUnUsedFiles(Context context) {
        try {
            new com.uc.webview.internal.setup.c(context, null).a(3000L);
        } catch (Throwable th) {
            Log.w(TAG, "cleanUnUsedFiles failed", th);
        }
    }

    public static void clearSwitchedCore(int i) {
        Log.w("CoreSwitcher", "clearSwitchedCore ");
        h0.a(EnvInfo.getContext());
        com.uc.webview.base.GlobalSettings.set(ExitType.UNEXP_REASON_OTHER_KILLED_BY_SYSTEM, 4 == i);
    }

    public static Extractor createExtractor() {
        return new k();
    }

    public static Initializer createInitializer() {
        int i = t.i;
        return s.a;
    }

    public static void enableLog(boolean z) {
        com.uc.webview.base.klog.c.a = z;
        com.uc.webview.base.GlobalSettings.set(63, z);
    }

    public static void extractFile(Context context, File file, File file2, boolean z) {
        createExtractor().setContext(context).setASync(false).setCompressedFile(file).setSpecifiedDir(file2).start();
        if (z) {
            com.uc.webview.base.io.h.b(file, "ext");
        }
    }

    public static File getExtractDir(Context context, File file) {
        return com.uc.webview.base.io.h.a(new File(PathUtils.a(context), PathUtils.generateName(file)));
    }

    public static File getExtractDirByUrl(Context context, String str) {
        File file;
        e1 e1Var = d1.a;
        e1Var.getClass();
        File fileA = PathUtils.a(context);
        if (TextUtils.isEmpty(str)) {
            return fileA;
        }
        s0 s0VarB = e1Var.b();
        if (s0VarB == null || 4 != s0VarB.c || !str.equals(s0VarB.o) || (file = s0VarB.j) == null) {
            File[] fileArrListFiles = fileA.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                String strReplace = String.valueOf(str.hashCode()).replace('-', '_');
                File file2 = null;
                long jLastModified = 0;
                for (File file3 : fileArrListFiles) {
                    if (file3.isDirectory()) {
                        File file4 = new File(file3, strReplace);
                        if (file4.exists() && file4.lastModified() > jLastModified) {
                            jLastModified = file4.lastModified();
                            file2 = file3;
                        }
                    }
                }
                if (file2 != null) {
                    fileA = file2;
                }
            }
        } else {
            fileA = file;
        }
        StringBuilder sbA = androidx.appcompat.view.a.a("searchCoreDirByUpdateUrl url:", str, ", coreDir:");
        sbA.append(fileA.getAbsoluteFile());
        Log.d("Setup.ctrl", sbA.toString());
        return fileA;
    }

    public static File getInnerCompressedFilePath(Context context) {
        return PathUtils.b(context);
    }

    public static File getRunningDir(Context context, boolean z) {
        return d1.a.a(context, z);
    }

    public static boolean isExtractDirReady(File file) {
        if (file == null) {
            return false;
        }
        HashMap map = PathUtils.a;
        return !new File(file, com.uc.webview.base.io.f.a(".unz", "_s")).exists() && new File(file, com.uc.webview.base.io.f.a(".unz", "_f")).exists();
    }

    public static boolean isInited() {
        return com.uc.webview.internal.h.b();
    }

    public static boolean loadCoreDex(Context context, File file) throws UCKnownException {
        ClassLoader classLoaderA;
        i1 i1Var = d1.b;
        s0 s0VarB = i1Var.b(context, file);
        if (s0VarB == null) {
            classLoaderA = null;
        } else {
            HashMap map = com.uc.webview.internal.setup.verify.l.a;
            Object[] objArr = new Object[2];
            classLoaderA = i1Var.a(context, s0VarB, com.uc.webview.base.GlobalSettings.getIntValue(188), objArr);
            Log.i("Setup.prl", "loadCoreDex:" + classLoaderA + ", " + objArr[0] + ", " + objArr[1]);
        }
        return classLoaderA != null;
    }

    public static boolean loadCoreSo(Context context, File file) throws UCKnownException {
        return d1.b.a(context, file);
    }

    @Deprecated
    public static boolean loadJsiSo(Context context, ClassLoader classLoader, File file) throws UCKnownException {
        return loadJsiSo(context, classLoader, null, file, false, null);
    }

    @Deprecated
    public static void registerFirstCreateU4WebViewCallback(ValueCallback<Object> valueCallback) {
        if (valueCallback == null) {
            return;
        }
        addInitProcessCallback(new e(valueCallback));
    }

    public static void setCoreLibsDeleter(ValueCallback<File[]> valueCallback) {
        if (valueCallback == null) {
            return;
        }
        f fVar = new f(valueCallback);
        synchronized (com.uc.webview.internal.setup.c.class) {
            com.uc.webview.internal.setup.c.j = fVar;
        }
    }

    public static void swtichCoreTo(File file) {
        Log.w("CoreSwitcher", "clearSwitchedCore ");
        h0.a(EnvInfo.getContext());
        com.uc.webview.base.GlobalSettings.set(ExitType.UNEXP_REASON_OTHER_KILLED_BY_SYSTEM, true);
        if (file == null) {
            Log.w("CoreSwitcher", "switchSpecificCore ERROR compressedLib null.");
            return;
        }
        Context context = EnvInfo.getContext();
        v0 v0Var = new v0(1, EnvInfo.h());
        Context applicationContext = context.getApplicationContext();
        v0Var.c = applicationContext;
        v0Var.e = file;
        if (applicationContext == null) {
            ErrorCode.CONTEXT_IS_NULL.report();
        }
        v0Var.a();
        v0Var.b = 3;
        v0Var.a = false;
        Log.w("CoreSwitcher", "switchSpecificCore compressedLib:" + file.getAbsolutePath());
        try {
            q0 q0Var = new q0(v0Var);
            q0Var.l = 0;
            q0Var.start();
        } catch (Throwable th) {
            Log.w("CoreSwitcher", "postInit: failed", th);
        }
    }

    public static void upgradeToChromeExtensionCore(UpgradingObserver upgradingObserver) {
        upgradeToSpecificCore(upgradingObserver, 2);
    }

    public static void upgradeToFullCapacityCore(UpgradingObserver upgradingObserver) {
        upgradeToSpecificCore(upgradingObserver, 1);
    }

    public static void upgradeToSpecificCore(UpgradingObserver upgradingObserver, int i) {
        ICoreVersion iCoreVersion;
        a2.e = upgradingObserver;
        Looper looperMyLooper = Looper.myLooper();
        a2.f = looperMyLooper;
        if (looperMyLooper == null) {
            a2.f = Looper.getMainLooper();
        }
        synchronized (a2.class) {
            try {
                if (a2.e != null && (iCoreVersion = a2.g) != null && (iCoreVersion.getCoreFeature() & i) != 0) {
                    n0.a("U4Patch", "expectCoreFeature(%s) had patched", Integer.toBinaryString(i));
                    new Handler(a2.f).post(new v1());
                    return;
                }
                int i2 = j1.a;
                int i3 = i == 0 ? i2 : i;
                if (i3 != i2) {
                    j1.a = i3;
                    v vVarA = com.uc.webview.base.w.a();
                    if (vVarA != null) {
                        if (!TextUtils.isEmpty("uc.expect.feature")) {
                            vVarA.a.put("uc.expect.feature", Integer.valueOf(i3));
                        }
                        vVarA.a();
                    }
                }
                int iA = com.uc.webview.base.w.a("tryPatchCount") + 1;
                com.uc.webview.base.w.a(iA, "tryPatchCount");
                b2 b2Var = new b2(iA);
                n nVar = new n();
                String string = "";
                try {
                    SharedPreferences sharedPreferencesB = com.uc.webview.base.w.b();
                    if (sharedPreferencesB != null) {
                        string = sharedPreferencesB.getString("u4upgrade_events", "");
                    }
                } catch (Throwable unused) {
                }
                v vVarA2 = com.uc.webview.base.w.a();
                if (vVarA2 != null) {
                    try {
                        vVarA2.a("u4upgrade_events", "").a();
                    } catch (Throwable unused2) {
                    }
                }
                b2Var.a(BSError.BSDIFF_UNSUPPORT_CMD, new com.uc.webview.internal.setup.component.z(nVar, i, string));
                com.uc.webview.base.task.i.a("U4Patch", new w1(i, b2Var), null, 0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean verifyCoreFile(File file, Object[] objArr) throws UCKnownException {
        d1.a.getClass();
        return e1.a(file, true, objArr);
    }

    public static boolean verifyCoreFiles(File file, boolean z, Object[] objArr) throws UCKnownException {
        d1.a.getClass();
        return e1.a(file, z, objArr);
    }

    public static File getInnerCompressedFilePath(String str) {
        HashMap map = PathUtils.a;
        return new File(str, "libkernelu4_7z_uc.so");
    }

    @Deprecated
    public static boolean loadJsiSo(Context context, ClassLoader classLoader, File file, File file2, boolean z, Map<String, Object> map) throws UCKnownException {
        return JSILoader.load(context, classLoader, file, file2, z, map);
    }

    public static void enableLog(boolean z, boolean z2) {
        com.uc.webview.base.GlobalSettings.set(99, z2);
        com.uc.webview.base.klog.c.a = z;
        com.uc.webview.base.GlobalSettings.set(63, z);
    }

    public static boolean verifyCoreFile(File file) throws UCKnownException {
        return verifyCoreFile(file, null);
    }

    public static File getExtractDirByUrl(Context context, String str, long j, long j2) {
        return com.uc.webview.base.io.h.a(new File(PathUtils.a(context), PathUtils.generateName(str, j, j2)));
    }
}
