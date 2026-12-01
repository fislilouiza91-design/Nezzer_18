package com.aliexpress.android.globalhouyiadapter.preloader;

import aj1.j;
import c40.l;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.x;
import okhttp3.y;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static b b;
    public final AEApp a;

    public b(AEApp aEApp) {
        this.a = aEApp;
    }

    public static b e(AEApp aEApp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1370979127")) {
            return (b) iSurgeon.surgeon$dispatch("1370979127", new Object[]{aEApp});
        }
        if (b == null) {
            b = new b(aEApp);
        }
        return b;
    }

    public final String a(File file) throws NoSuchAlgorithmException, IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2056697524")) {
            return (String) iSurgeon.surgeon$dispatch("2056697524", new Object[]{this, file});
        }
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, i);
            }
            fileInputStream.close();
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b2 : bArrDigest) {
                sb.append(String.format("%02x", Byte.valueOf(b2)));
            }
            return sb.toString();
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void b(String str, String str2, String str3, g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-316340427")) {
            iSurgeon.surgeon$dispatch("-316340427", new Object[]{this, str, str2, str3, gVar});
            return;
        }
        File file = new File(f(), str2);
        if (file.exists() && g(file, str3)) {
            gVar.b(0L, str2, file);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            x xVar = new x();
            y.a aVar = new y.a();
            aVar.g(str);
            d0 d0VarExecute = xVar.a(aVar.b()).execute();
            try {
                if (!d0VarExecute.h()) {
                    throw new IOException("Unexpected code " + d0VarExecute);
                }
                e0 e0Var = d0VarExecute.h;
                InputStream inputStreamI0 = e0Var != null ? e0Var.n().i0() : null;
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                byte[] bArr = new byte[4096];
                e0Var.h();
                if (inputStreamI0 != null) {
                    while (true) {
                        int i = inputStreamI0.read(bArr);
                        if (i == -1) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, i);
                        }
                    }
                }
                fileOutputStream.close();
                if (inputStreamI0 != null) {
                    inputStreamI0.close();
                }
                if (g(file, str3)) {
                    gVar.b(System.currentTimeMillis() - jCurrentTimeMillis, str2, file);
                } else {
                    file.delete();
                    gVar.a(str2, new IOException("MD5 check failed"));
                }
                d0VarExecute.close();
            } catch (Throwable th) {
                try {
                    d0VarExecute.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            l.a("downloadAndSaveFile", e);
            e.getMessage();
            gVar.a(str2, e);
        }
    }

    public final void c(String str, String str2, String str3, g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1024041853")) {
            iSurgeon.surgeon$dispatch("-1024041853", new Object[]{this, str, str2, str3, gVar});
        } else {
            d61.e.b().b(new a(this, str, str2, str3, gVar));
        }
    }

    public final File d(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "898378030")) {
            return (File) iSurgeon.surgeon$dispatch("898378030", new Object[]{this, str, str2});
        }
        if (com.aliexpress.service.utils.x.c(str) || com.aliexpress.service.utils.x.c(str2)) {
            return null;
        }
        System.currentTimeMillis();
        File file = new File(f(), str);
        HashMap map = new HashMap();
        map.put("popTrackTag", "true");
        j.d("HouyiFileManager", "houyiGetFile", map);
        if (!g(file, str2)) {
            HashMap map2 = new HashMap();
            map2.put("popTrackTag", "true");
            j.d("HouyiFileManager", "houyiGetFileFailed", map2);
            return null;
        }
        System.currentTimeMillis();
        HashMap map3 = new HashMap();
        map3.put("popTrackTag", "true");
        j.d("HouyiFileManager", "houyiGetFileSuccess", map3);
        return file;
    }

    public final File f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2031455887")) {
            return (File) iSurgeon.surgeon$dispatch("2031455887", new Object[]{this});
        }
        File file = new File(this.a.getFilesDir(), "HouyiPopPreRender");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public final boolean g(File file, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1775944756")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1775944756", new Object[]{this, file, str})).booleanValue();
        }
        if (!file.exists() || com.aliexpress.service.utils.x.c(str)) {
            return false;
        }
        try {
            return a(file).equals(str);
        } catch (IOException | NoSuchAlgorithmException e) {
            l.a("isFileValid", e);
            e.getMessage();
            return false;
        }
    }
}
