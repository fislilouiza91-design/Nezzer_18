package com.uc.webview.base.loader;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import com.uc.webview.export.multiprocess.n;
import dalvik.system.DexFile;
import java.io.File;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e {
    public static final int m = Build.VERSION.SDK_INT;
    public final ClassLoader a = e.class.getClassLoader();
    public boolean b = false;
    public boolean c = true;
    public b d;
    public c e;
    public File f;
    public File g;
    public File h;
    public String i;
    public DexFile j;
    public n k;
    public ParcelFileDescriptor l;

    /* JADX WARN: Code duplicated, block: B:22:0x004f A[Catch: all -> 0x0032, TRY_LEAVE, TryCatch #0 {all -> 0x0032, blocks: (B:15:0x0028, B:17:0x002e, B:20:0x0034, B:22:0x004f), top: B:57:0x0028 }] */
    public final void a() {
        int i;
        File file;
        String str;
        b bVar;
        if (m == 21) {
            this.e = new c(this);
        }
        c cVar = this.e;
        if (cVar != null && (file = cVar.c) != null) {
            if (file.exists()) {
                cVar.a(cVar.b);
            } else {
                File file2 = cVar.c;
                if (file2 != null) {
                    try {
                        if (!file2.exists()) {
                            file2.createNewFile();
                        }
                        e eVar = cVar.a;
                        str = "!!createFile [" + file2.getAbsolutePath() + "]";
                        bVar = eVar.d;
                        if (bVar != null) {
                            bVar.a(str);
                        }
                    } catch (Throwable th) {
                        e eVar2 = cVar.a;
                        String strC = android.taobao.windvane.embed.a.c("createFile failed:", file2.getAbsolutePath());
                        b bVar2 = eVar2.d;
                        if (bVar2 != null) {
                            bVar2.a(strC, th);
                        }
                    }
                } else {
                    e eVar3 = cVar.a;
                    str = "!!createFile [" + file2.getAbsolutePath() + "]";
                    bVar = eVar3.d;
                    if (bVar != null) {
                        bVar.a(str);
                    }
                }
            }
        }
        File file3 = this.f;
        if (file3 != null && this.l == null && (((i = m) == 30 || i == 31 || i == 32) && this.c)) {
            a aVar = new a(this, file3, this.g);
            File fileA = aVar.a();
            String str2 = "create symbolic for dex file: " + file3.getAbsolutePath() + ", has jar or dex suffix: " + ("jar".equals(aVar.c) || "dex".equals(aVar.c)) + ", return: " + fileA;
            b bVar3 = this.d;
            if (bVar3 != null) {
                bVar3.a(str2);
            }
            if (fileA != null) {
                file3 = fileA;
            }
        }
        this.f = file3;
        if (m >= 34) {
            try {
                file3.setReadOnly();
            } catch (Throwable unused) {
            }
        }
    }

    public final ClassLoader b() throws Throwable {
        e eVar;
        File file;
        synchronized (e.class) {
            try {
                try {
                    if (this.f == null) {
                        return this.a;
                    }
                    a();
                    ClassLoader classLoaderC = c();
                    if (classLoaderC == null) {
                        eVar = this;
                        classLoaderC = new d(eVar, this.f.getAbsolutePath(), this.g, this.h.getAbsolutePath(), this.a, this.l, this.i, this.j);
                    } else {
                        eVar = this;
                    }
                    c cVar = eVar.e;
                    if (cVar != null && (file = cVar.c) != null) {
                        cVar.a(file);
                    }
                    String str = "create: " + classLoaderC.toString();
                    b bVar = eVar.d;
                    if (bVar != null) {
                        bVar.a(str);
                    }
                    return classLoaderC;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }

    public final ClassLoader c() {
        if (m < 27 || !this.b) {
            return null;
        }
        try {
            Constructor<?> constructor = Class.forName("dalvik.system.DelegateLastClassLoader", true, this.a).getConstructor(String.class, String.class, ClassLoader.class);
            constructor.setAccessible(true);
            return (ClassLoader) constructor.newInstance(this.f.getAbsolutePath(), this.h.getAbsolutePath(), this.a);
        } catch (Throwable th) {
            b bVar = this.d;
            if (bVar != null) {
                bVar.a("failed", th);
            }
            return null;
        }
    }
}
