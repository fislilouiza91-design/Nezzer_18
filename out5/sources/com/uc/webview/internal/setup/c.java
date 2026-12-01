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
    public static volatile b j;
    public final Context f;
    public final v0 g;
    public final com.uc.webview.base.io.e h;
    public final ArrayList i = new ArrayList();

    public c(Context context, v0 v0Var) {
        this.f = context;
        this.g = v0Var;
        HashMap map = PathUtils.a;
        this.h = new com.uc.webview.base.io.e(new File(com.uc.webview.base.io.h.a(new File(PathUtils.getDirRoot(context), ".inner")), "lckdlb"), false, "Cleaner");
    }

    public static void a(c cVar) {
        cVar.getClass();
        synchronized (c.class) {
            try {
                String[] strArr = {"ucwa/wa_upload_new.wa", "shared_prefs/UC_WA_STAT.xml"};
                for (int i = 0; i < 2; i++) {
                    com.uc.webview.base.io.h.b(new File(cVar.f.getApplicationInfo().dataDir, strArr[i]), "Cleaner-ab");
                }
                String[] strArr2 = {"app_cyclone", "app_ucmsdk"};
                for (int i2 = 0; i2 < 2; i2++) {
                    com.uc.webview.base.io.h.a("Cleaner-af", new File(cVar.f.getApplicationInfo().dataDir, strArr2[i2]), false, (ArrayList) null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.uc.webview.base.task.i
    public final void b() {
        HashMap map = PathUtils.a;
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
            this.h.a();
            f();
            g();
            v0 v0Var = this.g;
            if (v0Var != null && (iDownloadHandle = v0Var.i) != null) {
                iDownloadHandle.delete();
            }
            com.uc.webview.base.task.l.a(new com.uc.webview.base.task.k("cleanAbf", new a(this)), 15000L);
        } catch (Throwable th) {
            try {
                Log.w("Cleaner", "failed", th);
            } finally {
                this.h.b();
            }
        }
    }

    public final void f() {
        File file;
        s0 s0VarB = d1.a.b();
        if (s0VarB != null && !com.uc.webview.internal.h.c() && (file = s0VarB.j) != null && !this.i.contains(file)) {
            this.i.add(file);
        }
        File usingDir = JSILoader.getUsingDir();
        if (usingDir != null && !this.i.contains(usingDir)) {
            this.i.add(usingDir);
        }
        File fileA = PathUtils.a(this.f);
        synchronized (c.class) {
            try {
                if (j != null) {
                    File[] fileArrA = a(fileA);
                    if (fileArrA != null && fileArrA.length != 0) {
                        Log.i("Cleaner", "use deleter to delete " + Arrays.toString(fileArrA));
                        ((com.uc.webview.export.extension.f) j).a(fileArrA);
                        return;
                    }
                }
                com.uc.webview.base.io.h.a("Cleaner-ud", fileA, true, this.i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        try {
            File[] fileArrListFiles = PathUtils.getDirCache(this.f).listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    if (file != null && file.isDirectory() && file.getName().startsWith(".tmp_unz_")) {
                        com.uc.webview.base.io.h.a("tmpunz-o", file, false, (ArrayList) null);
                    }
                }
            }
            File[] fileArrListFiles2 = com.uc.webview.base.io.h.a(new File(PathUtils.getDirCache(this.f), "unz")).listFiles();
            if (fileArrListFiles2 != null) {
                for (File file2 : fileArrListFiles2) {
                    if (file2 != null && file2.isDirectory()) {
                        Set set = com.uc.webview.base.zip.b.g;
                        if (!file2.isDirectory() || !com.uc.webview.base.zip.b.g.contains(file2.getAbsolutePath())) {
                            com.uc.webview.base.io.h.a("tmpunz", file2, false, (ArrayList) null);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            Log.w("Cleaner", "cleanTmpUnz failed", th);
        }
    }

    public final File[] a(File file) {
        File[] fileArrListFiles;
        try {
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
                ArrayList arrayList = new ArrayList();
                for (File file2 : fileArrListFiles) {
                    if (file2.isDirectory() && !com.uc.webview.base.io.h.a(this.i, file2)) {
                        arrayList.add(file2);
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return (File[]) arrayList.toArray(new File[arrayList.size()]);
            }
            return null;
        } catch (Throwable th) {
            Log.w("Cleaner", "findDelDirs failed", th);
            return null;
        }
    }
}
