package com.uc.webview.export.extension;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.uc.webview.base.ErrorCode;
import com.uc.webview.base.Log;
import com.uc.webview.base.UCKnownException;
import com.uc.webview.base.annotations.Api;
import com.uc.webview.base.io.PathUtils;
import com.uc.webview.base.t;
import java.io.File;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public final class JSILoader {
    public static final String EXTRA_PARAM_SPECIFIED_DIR = "specifiedDir";
    private static final String TAG = "jsi";
    private static boolean sLoaded = false;
    private static File sUsingDir;

    private static File extractCore(Context context, File file) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        if (file == null) {
            file = PathUtils.b(context);
        }
        if (!file.exists()) {
            ErrorCode.JSI_JSENGINE_INVALID_COMPRESSED_FILE.report();
        }
        File[] fileArr = {null};
        U4Engine.createExtractor().setContext(context).setCompressedFile(file).setForceVerification(true).setASync(false).setClient(new d(fileArr)).start();
        Log.i(TAG, "extract.finish, ".concat(String.format("milis: %d/%d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Long.valueOf(SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis))));
        return fileArr[0];
    }

    private static ClassLoader getClassLoader() {
        return JSILoader.class.getClassLoader();
    }

    private static Class<?> getJSEngineClass(ClassLoader classLoader) {
        if (classLoader == null) {
            try {
                classLoader = JSILoader.class.getClassLoader();
            } catch (Throwable th) {
                Log.e(TAG, "reflect JSEngine failed", th);
                return null;
            }
        }
        return Class.forName("com.alibaba.jsi.standard.JSEngine", false, classLoader);
    }

    public static synchronized File getUsingDir() {
        return sUsingDir;
    }

    public static boolean load(Context context, File file, boolean z) throws UCKnownException {
        return load(context, file, null, z);
    }

    private static synchronized boolean loadImpl(Context context, ClassLoader classLoader, File file, File file2, File file3, boolean z, Map<String, Object> map) throws UCKnownException {
        File runningDir;
        try {
            boolean z2 = sLoaded;
            if (z2) {
                return z2;
            }
            Class<?> jSEngineClass = getJSEngineClass(classLoader);
            if (jSEngineClass == null) {
                ErrorCode.JSI_JSENGINE_NOT_FOUND.report();
            }
            if (file3 != null) {
                Log.i(TAG, "loadJsiBySpecifiedDir:" + file3.getPath());
                boolean zLoadJsi = loadJsi(context, jSEngineClass, file, file3);
                sLoaded = zLoadJsi;
                sUsingDir = file3;
                return zLoadJsi;
            }
            if (!z && (runningDir = U4Engine.getRunningDir(context, false)) != null) {
                try {
                    Log.i(TAG, "loadJsiByRunningDir:" + runningDir.getPath());
                    boolean zLoadJsi2 = loadJsi(context, jSEngineClass, file, runningDir);
                    sLoaded = zLoadJsi2;
                    sUsingDir = runningDir;
                    return zLoadJsi2;
                } catch (UCKnownException e) {
                    if (!ErrorCode.JSI_JSENGINE_INCOMPATIBLE_CORE.equals(e)) {
                        sLoaded = false;
                        throw e;
                    }
                }
            }
            File fileExtractCore = extractCore(context, file2);
            if (fileExtractCore == null) {
                ErrorCode.JSI_U4ENGINE_EXTRACT_FAILED.report();
            }
            Log.i(TAG, "loadJsiByCompressedFile:" + fileExtractCore.getPath());
            boolean zLoadJsi3 = loadJsi(context, jSEngineClass, file, fileExtractCore);
            sLoaded = zLoadJsi3;
            sUsingDir = fileExtractCore;
            return zLoadJsi3;
        } catch (Throwable th) {
            throw th;
        }
    }

    private static boolean loadJsi(Context context, Class cls, File file, File file2) {
        char c;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            File dirCoreLib = PathUtils.getDirCoreLib(file2);
            File fileJsiLib = file != null ? file : PathUtils.getFileJsiLib(dirCoreLib);
            if (fileJsiLib == null || !fileJsiLib.exists()) {
                fileJsiLib = PathUtils.getFileJsiLib(new File(context.getApplicationInfo().nativeLibraryDir));
            }
            if (fileJsiLib == null || !fileJsiLib.exists()) {
                StringBuilder sb = new StringBuilder("JSEngine.loadSo invalid jsi so:");
                c = 1;
                sb.append(fileJsiLib != null ? fileJsiLib.getPath() : "null");
                Log.i(TAG, sb.toString());
                ErrorCode.JSI_JSENGINE_INVALID_JSI_SO_FILE.report();
            } else {
                c = 1;
            }
            File fileCoreLib = PathUtils.getFileCoreLib(dirCoreLib);
            if (fileCoreLib == null || !fileCoreLib.exists()) {
                StringBuilder sb2 = new StringBuilder("JSEngine.loadSo invalid jsi so:");
                sb2.append(fileCoreLib != null ? fileCoreLib.getPath() : "null");
                Log.i(TAG, sb2.toString());
                ErrorCode.JSI_JSENGINE_INVALID_CORE_SO_FILE.report();
            }
            Bundle bundle = new Bundle();
            bundle.putString("jsiSoPath", fileJsiLib.getPath());
            bundle.putString("jsEngineSoPath", fileCoreLib.getPath());
            Log.i(TAG, "JSEngine.loadSo args: " + bundle);
            Class[] clsArr = new Class[2];
            clsArr[0] = Context.class;
            clsArr[c] = Bundle.class;
            Object[] objArr = new Object[2];
            objArr[0] = context;
            objArr[c] = bundle;
            boolean zBooleanValue = ((Boolean) t.a(null, cls, "loadSo", clsArr, objArr)).booleanValue();
            StringBuilder sb3 = new StringBuilder("JSEngine.loadSo ");
            sb3.append(zBooleanValue);
            sb3.append(", ");
            Long lValueOf = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
            Long lValueOf2 = Long.valueOf(SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis);
            Object[] objArr2 = new Object[2];
            objArr2[0] = lValueOf;
            objArr2[c] = lValueOf2;
            sb3.append(String.format("milis: %d/%d", objArr2));
            Log.i(TAG, sb3.toString());
            return zBooleanValue;
        } catch (UCKnownException e) {
            Log.e(TAG, "JSEngine.loadSo failed:", e);
            throw e;
        } catch (Throwable th) {
            Log.e(TAG, "JSEngine.loadSo failed:", th);
            ErrorCode.JSI_JSENGINE_INCOMPATIBLE_CORE.report(th);
            ErrorCode.JSI_JSENGINE_LOADSO_FAILED.report(th);
            return false;
        }
    }

    public static boolean load(Context context, File file, File file2, boolean z) throws UCKnownException {
        return loadImpl(context, getClassLoader(), file2, file, null, z, null);
    }

    public static boolean load(Context context, File file) throws UCKnownException {
        return load(context, file, (File) null);
    }

    public static boolean load(Context context, File file, File file2) throws UCKnownException {
        return loadImpl(context, getClassLoader(), file2, null, file, true, null);
    }

    public static boolean load(Context context, ClassLoader classLoader, File file, File file2, boolean z, Map<String, Object> map) throws UCKnownException {
        String str = map != null ? (String) map.get(EXTRA_PARAM_SPECIFIED_DIR) : null;
        return loadImpl(context, classLoader, file, file2, TextUtils.isEmpty(str) ? null : new File(str), z, map);
    }
}
