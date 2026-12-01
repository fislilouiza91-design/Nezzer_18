package com.uc.webview.internal.setup;

import android.content.Context;
import com.uc.webview.base.Log;
import com.uc.webview.base.io.PathUtils;
import com.uc.webview.base.timing.StartupTimingKeys;
import com.uc.webview.export.extension.JSILoader;
import com.uc.webview.internal.setup.download.IDownloadHandle;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c extends com.uc.webview.base.task.i {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile b f49436j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f49437f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final v0 f49438g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.uc.webview.base.io.e f49439h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f49440i = new ArrayList();

    public c(Context context, v0 v0Var) {
        this.f49437f = context;
        this.f49438g = v0Var;
        HashMap map = PathUtils.f49174a;
        this.f49439h = new com.uc.webview.base.io.e(new File(com.uc.webview.base.io.h.a(new File(PathUtils.getDirRoot(context), ".inner")), "lckdlb"), false, "Cleaner");
    }

    public static void a(c cVar) {
        cVar.getClass();
        synchronized (c.class) {
            try {
                String[] strArr = {"ucwa/wa_upload_new.wa", "shared_prefs/UC_WA_STAT.xml"};
                for (int i12 = 0; i12 < 2; i12++) {
                    com.uc.webview.base.io.h.b(new File(cVar.f49437f.getApplicationInfo().dataDir, strArr[i12]), "Cleaner-ab");
                }
                String[] strArr2 = {"app_cyclone", "app_ucmsdk"};
                for (int i13 = 0; i13 < 2; i13++) {
                    com.uc.webview.base.io.h.a("Cleaner-af", new File(cVar.f49437f.getApplicationInfo().dataDir, strArr2[i13]), false, (ArrayList) null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.uc.webview.base.task.i
    public final void b() {
        HashMap map = PathUtils.f49174a;
        synchronized ("lckdlb") {
            e();
        }
    }

    @Override // com.uc.webview.base.task.i
    public final String c() {
        return "Cleaner";
    }

    @Override // com.uc.webview.base.task.i, java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        return call();
    }

    @Override // com.uc.webview.base.task.i
    public final int d() {
        return StartupTimingKeys.CLEANER;
    }

    public final void e() {
        IDownloadHandle iDownloadHandle;
        try {
            this.f49439h.a();
            f();
            g();
            v0 v0Var = this.f49438g;
            if (v0Var != null && (iDownloadHandle = v0Var.f49795i) != null) {
                iDownloadHandle.delete();
            }
            com.uc.webview.base.task.l.a(new com.uc.webview.base.task.k("cleanAbf", new a(this)), 15000L);
        } catch (Throwable th2) {
            try {
                Log.w("Cleaner", "failed", th2);
            } finally {
                this.f49439h.b();
            }
        }
    }

    public final void f() {
        File file;
        s0 s0VarB = d1.f49647a.b();
        if (s0VarB != null && !com.uc.webview.internal.h.c() && (file = s0VarB.f49750j) != null && !this.f49440i.contains(file)) {
            this.f49440i.add(file);
        }
        File usingDir = JSILoader.getUsingDir();
        if (usingDir != null && !this.f49440i.contains(usingDir)) {
            this.f49440i.add(usingDir);
        }
        File fileA = PathUtils.a(this.f49437f);
        synchronized (c.class) {
            try {
                if (f49436j != null) {
                    File[] fileArrA = a(fileA);
                    if (fileArrA != null && fileArrA.length != 0) {
                        Log.i("Cleaner", "use deleter to delete " + Arrays.toString(fileArrA));
                        ((com.uc.webview.export.extension.f) f49436j).a(fileArrA);
                        return;
                    }
                }
                com.uc.webview.base.io.h.a("Cleaner-ud", fileA, true, this.f49440i);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void g() {
        try {
            File[] fileArrListFiles = PathUtils.getDirCache(this.f49437f).listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    if (file != null && file.isDirectory() && file.getName().startsWith(".tmp_unz_")) {
                        com.uc.webview.base.io.h.a("tmpunz-o", file, false, (ArrayList) null);
                    }
                }
            }
            File[] fileArrListFiles2 = com.uc.webview.base.io.h.a(new File(PathUtils.getDirCache(this.f49437f), "unz")).listFiles();
            if (fileArrListFiles2 != null) {
                for (File file2 : fileArrListFiles2) {
                    if (file2 != null && file2.isDirectory()) {
                        Set set = com.uc.webview.base.zip.b.f49279g;
                        if (!file2.isDirectory() || !com.uc.webview.base.zip.b.f49279g.contains(file2.getAbsolutePath())) {
                            com.uc.webview.base.io.h.a("tmpunz", file2, false, (ArrayList) null);
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            Log.w("Cleaner", "cleanTmpUnz failed", th2);
        }
    }

    public final File[] a(File file) {
        File[] fileArrListFiles;
        try {
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
                ArrayList arrayList = new ArrayList();
                for (File file2 : fileArrListFiles) {
                    if (file2.isDirectory() && !com.uc.webview.base.io.h.a(this.f49440i, file2)) {
                        arrayList.add(file2);
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return (File[]) arrayList.toArray(new File[arrayList.size()]);
            }
            return null;
        } catch (Throwable th2) {
            Log.w("Cleaner", "findDelDirs failed", th2);
            return null;
        }
    }
}
