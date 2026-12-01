package com.uc.webview.base.loader;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import com.uc.webview.export.multiprocess.n;
import dalvik.system.DexFile;
import java.io.File;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f49221m = Build.VERSION.SDK_INT;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClassLoader f49222a = e.class.getClassLoader();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f49223b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f49224c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f49225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f49226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public File f49227f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public File f49228g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public File f49229h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f49230i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public DexFile f49231j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public n f49232k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ParcelFileDescriptor f49233l;

    /* JADX WARN: Code duplicated, block: B:22:0x004f A[Catch: all -> 0x0032, TRY_LEAVE, TryCatch #0 {all -> 0x0032, blocks: (B:15:0x0028, B:17:0x002e, B:20:0x0034, B:22:0x004f), top: B:57:0x0028 }] */
    public final void a() {
        int i12;
        File file;
        String str;
        b bVar;
        if (f49221m == 21) {
            this.f49226e = new c(this);
        }
        c cVar = this.f49226e;
        if (cVar != null && (file = cVar.f49218c) != null) {
            if (file.exists()) {
                cVar.a(cVar.f49217b);
            } else {
                File file2 = cVar.f49218c;
                if (file2 != null) {
                    try {
                        if (!file2.exists()) {
                            file2.createNewFile();
                        }
                        e eVar = cVar.f49216a;
                        str = "!!createFile [" + file2.getAbsolutePath() + "]";
                        bVar = eVar.f49225d;
                        if (bVar != null) {
                            bVar.a(str);
                        }
                    } catch (Throwable th2) {
                        e eVar2 = cVar.f49216a;
                        String strC = android.taobao.windvane.embed.a.c("createFile failed:", file2.getAbsolutePath());
                        b bVar2 = eVar2.f49225d;
                        if (bVar2 != null) {
                            bVar2.a(strC, th2);
                        }
                    }
                } else {
                    e eVar3 = cVar.f49216a;
                    str = "!!createFile [" + file2.getAbsolutePath() + "]";
                    bVar = eVar3.f49225d;
                    if (bVar != null) {
                        bVar.a(str);
                    }
                }
            }
        }
        File file3 = this.f49227f;
        if (file3 != null && this.f49233l == null && (((i12 = f49221m) == 30 || i12 == 31 || i12 == 32) && this.f49224c)) {
            a aVar = new a(this, file3, this.f49228g);
            File fileA = aVar.a();
            String str2 = "create symbolic for dex file: " + file3.getAbsolutePath() + ", has jar or dex suffix: " + ("jar".equals(aVar.f49214c) || "dex".equals(aVar.f49214c)) + ", return: " + fileA;
            b bVar3 = this.f49225d;
            if (bVar3 != null) {
                bVar3.a(str2);
            }
            if (fileA != null) {
                file3 = fileA;
            }
        }
        this.f49227f = file3;
        if (f49221m >= 34) {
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
                    if (this.f49227f == null) {
                        return this.f49222a;
                    }
                    a();
                    ClassLoader classLoaderC = c();
                    if (classLoaderC == null) {
                        eVar = this;
                        classLoaderC = new d(eVar, this.f49227f.getAbsolutePath(), this.f49228g, this.f49229h.getAbsolutePath(), this.f49222a, this.f49233l, this.f49230i, this.f49231j);
                    } else {
                        eVar = this;
                    }
                    c cVar = eVar.f49226e;
                    if (cVar != null && (file = cVar.f49218c) != null) {
                        cVar.a(file);
                    }
                    String str = "create: " + classLoaderC.toString();
                    b bVar = eVar.f49225d;
                    if (bVar != null) {
                        bVar.a(str);
                    }
                    return classLoaderC;
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        }
    }

    public final ClassLoader c() {
        if (f49221m < 27 || !this.f49223b) {
            return null;
        }
        try {
            Constructor<?> constructor = Class.forName("dalvik.system.DelegateLastClassLoader", true, this.f49222a).getConstructor(String.class, String.class, ClassLoader.class);
            constructor.setAccessible(true);
            return (ClassLoader) constructor.newInstance(this.f49227f.getAbsolutePath(), this.f49229h.getAbsolutePath(), this.f49222a);
        } catch (Throwable th2) {
            b bVar = this.f49225d;
            if (bVar != null) {
                bVar.a("failed", th2);
            }
            return null;
        }
    }
}
