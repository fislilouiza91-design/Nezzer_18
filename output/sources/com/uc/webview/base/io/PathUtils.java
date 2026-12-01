package com.uc.webview.base.io;

import android.content.Context;
import com.taobao.ju.track.param.BaseParamBuilder;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.annotations.Reflection;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class PathUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f49174a = new HashMap();

    public static File a(Context context) {
        return h.a(new File(getDirRoot(context), "dlibs"));
    }

    public static File b(Context context) {
        return new File(context.getApplicationInfo().nativeLibraryDir, "libkernelu4_7z_uc.so");
    }

    @Reflection
    public static String generateName(File file) {
        return generateName(file.getAbsolutePath(), file.length(), file.lastModified());
    }

    @Reflection
    public static File getDirCache(Context context) {
        return h.a(new File(getDirRoot(context), ".cache"));
    }

    @Reflection
    public static File getDirCacheUpdate(Context context) {
        return h.a(new File(getDirCache(context), "upd"));
    }

    @Reflection
    public static File getDirCoreLib(File file) {
        return new File(new File(file, "lib"), EnvInfo.is64Bit() ? "arm64-v8a" : "armeabi-v7a");
    }

    @Reflection
    public static File getDirRoot(Context context) {
        return h.a(context.getDir("u4sdk", 0));
    }

    @Reflection
    public static File getFileCoreDex(File file) {
        return new File(file, "core.jar");
    }

    @Reflection
    public static File getFileCoreLib(File file) {
        return new File(file, "libwebviewuc.so");
    }

    @Reflection
    public static File getFileCoreRawDex(File file) {
        return new File(file, "core.dex");
    }

    @Reflection
    public static File getFileJsiLib(File file) {
        return new File(file, "libjsi.so");
    }

    @Reflection
    public static String generateName(String str, long j12, long j13) {
        String strReplace = String.valueOf((str.hashCode() + BaseParamBuilder.DIVIDER + j12 + BaseParamBuilder.DIVIDER + j13).hashCode()).replace('-', '_');
        HashMap map = f49174a;
        if (!map.containsKey(strReplace)) {
            map.put(strReplace, str + "`" + j12 + "`" + j13);
        }
        return strReplace;
    }
}
