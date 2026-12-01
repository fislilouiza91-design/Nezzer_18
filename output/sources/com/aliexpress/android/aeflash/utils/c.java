package com.aliexpress.android.aeflash.utils;

import android.app.Application;
import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.AESreFlash;
import java.io.File;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Code duplicated, block: B:25:0x0056 A[Catch: all -> 0x005b, TRY_LEAVE, TryCatch #0 {all -> 0x005b, blocks: (B:23:0x0050, B:25:0x0056), top: B:34:0x0050, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x005d A[RETURN] */
    public static final boolean a(ArrayList arrayList, File file) {
        boolean zDelete;
        String[] list;
        int length;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1642528907")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1642528907", new Object[]{file, arrayList})).booleanValue();
        }
        if (arrayList != null) {
            try {
                if (arrayList.contains(file.getName())) {
                    return true;
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
                return false;
            }
        }
        try {
            if (file.isDirectory() && (list = file.list()) != null && (length = list.length - 1) >= 0) {
                int i12 = 0;
                while (true) {
                    int i13 = i12 + 1;
                    a(arrayList, new File(file, list[i12]));
                    if (i13 > length) {
                        break;
                    }
                    i12 = i13;
                }
                zDelete = file.delete();
                if (zDelete) {
                    return zDelete;
                }
                return file.delete();
                th2.printStackTrace();
                return false;
            }
            zDelete = file.delete();
            if (zDelete) {
                return file.delete();
            }
            return zDelete;
        } catch (Throwable th3) {
            th3.printStackTrace();
            return false;
        }
        th2.printStackTrace();
        return false;
    }

    public static final void b(@Nullable ArrayList arrayList, @NotNull File file) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1485504091")) {
            ((Boolean) iSurgeon.surgeon$dispatch("1485504091", new Object[]{file, arrayList})).getClass();
        } else {
            kotlin.jvm.internal.i.f(file, "<this>");
            a(arrayList, file);
        }
    }

    @Nullable
    public static final File c() {
        Context applicationContext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-832065679")) {
            return (File) iSurgeon.surgeon$dispatch("-832065679", new Object[]{null});
        }
        try {
            Application applicationD = AESreFlash.f17346f.a().d();
            File cacheDir = (applicationD == null || (applicationContext = applicationD.getApplicationContext()) == null) ? null : applicationContext.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            try {
                if (cacheDir.exists()) {
                    return cacheDir;
                }
                cacheDir.mkdirs();
                return cacheDir;
            } catch (Throwable unused) {
                return cacheDir;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }
}
