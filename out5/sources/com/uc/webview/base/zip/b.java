package com.uc.webview.base.zip;

import android.content.Context;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import androidx.core.app.q;
import com.uc.webview.base.ErrorCode;
import com.uc.webview.base.GlobalSettings;
import com.uc.webview.base.Log;
import com.uc.webview.base.UCKnownException;
import com.uc.webview.base.io.PathUtils;
import com.uc.webview.base.io.e;
import com.uc.webview.base.io.g;
import com.uc.webview.base.io.h;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {
    public static final Set g = Collections.synchronizedSet(new HashSet());
    public final Context a;
    public final File b;
    public final File c;
    public final g d;
    public final e e;
    public final boolean f;

    public b(Context context, File file, File file2) {
        this.a = context;
        this.b = file;
        this.c = file2;
        HashMap map = PathUtils.a;
        this.d = new g(file2, ".unz");
        this.e = new e(new File(h.a(new File(PathUtils.getDirRoot(context), ".inner")), "lckdlb"), false, "UnZipper");
        this.f = GlobalSettings.getBoolValue(107);
    }

    public final File a() {
        File file = this.c;
        if (this.f) {
            file = new File(h.a(new File(PathUtils.getDirCache(this.a), "unz")), PathUtils.generateName(this.b));
            Log.d("UnZipper", "zipFile:" + this.b.getAbsolutePath());
            Log.d("UnZipper", "tempOutDir:" + file.getAbsolutePath());
        }
        h.a(file);
        return file;
    }

    public final void b() {
        try {
            try {
                try {
                    this.e.a();
                    if (this.d.b()) {
                        Log.d("UnZipper", "unzip finished");
                        this.d.c();
                        if (!TextUtils.isEmpty(null)) {
                            g.remove(null);
                        }
                        this.e.b();
                        return;
                    }
                    h.a(this.c);
                    g gVar = this.d;
                    h.b(gVar.b, "FlagMarker-ms");
                    h.a(gVar.a, "FlagMarker-ms");
                    File fileA = a();
                    String absolutePath = fileA.getAbsolutePath();
                    Set set = g;
                    set.add(absolutePath);
                    File file = this.b;
                    if (file.exists()) {
                        try {
                            try {
                                new ZipFile(file).close();
                            } catch (Exception unused) {
                            }
                            Log.d("UnZipper", "start un gzip");
                            new a(this.b, fileA).a();
                        } catch (Exception unused2) {
                            Log.d("UnZipper", "start un sevenzip");
                            b(this.b, fileA);
                        }
                    } else {
                        Log.d("UnZipper", "start un sevenzip");
                        b(this.b, fileA);
                    }
                    Log.d("UnZipper", "unzip result: true");
                    if (this.f) {
                        a(fileA, this.c);
                    }
                    this.d.c();
                    if (!TextUtils.isEmpty(absolutePath)) {
                        set.remove(absolutePath);
                    }
                    this.e.b();
                } catch (UCKnownException e) {
                    throw e;
                }
            } catch (Throwable th) {
                if ((th.getCause() instanceof ErrnoException) && ((ErrnoException) th.getCause()).errno == OsConstants.ENOSPC) {
                    ErrorCode.STORAGE_SPACE_NOT_ENOUGH.report();
                }
                throw new UCKnownException(th);
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                this.d.c();
            }
            if (!TextUtils.isEmpty(null)) {
                g.remove(null);
            }
            this.e.b();
            throw th2;
        }
    }

    public static void a(File file, File file2) {
        if (file.equals(file2)) {
            return;
        }
        try {
            if (file.listFiles() == null) {
                ErrorCode.DECOMPRESS_FINISH_BUT_NO_FILES.report();
            }
            if (file2.exists()) {
                h.a("UnZipper", file2, false, (ArrayList) null);
            }
            if (file2.exists()) {
                File file3 = new File(file2.getAbsolutePath() + "-td");
                File file4 = file3;
                int i = 0;
                while (file4.exists() && (i = i + 1) < 5) {
                    file4 = new File(file3 + String.valueOf(i));
                }
                boolean zRenameTo = file2.renameTo(file4);
                StringBuilder sb = new StringBuilder();
                h.a(sb, file4, "  ", false);
                Log.d("UnZipper", "moveFiles target exception " + zRenameTo + " {" + sb.toString() + "\n}");
            }
            String str = "moveFiles [" + file.getAbsolutePath() + "] to [" + file2.getAbsolutePath() + "]";
            if (file.renameTo(file2)) {
                Log.i("UnZipper", str);
            } else {
                Log.e("UnZipper", "failed " + str);
                ErrorCode.DECOMPRESS_RENAME_FAILED.report();
            }
        } finally {
            h.a("UnZipper", file, false, (ArrayList) null);
        }
    }

    public final void b(File file, File file2) {
        int iDeccompress = new MultiThreadSevenZip().deccompress(this.a, file.getAbsolutePath(), file2.getAbsolutePath());
        if (iDeccompress != 0) {
            StringBuilder sbA = q.a(iDeccompress, "7z decode failed:", ", length:");
            sbA.append(file.length() / 1024);
            sbA.append("KB, freeSize:");
            sbA.append(h.c(file2));
            sbA.append(", zipFile:");
            sbA.append(file.getAbsolutePath());
            sbA.append(", outDir:");
            sbA.append(file2.getAbsolutePath());
            Log.rInfo("UnZipper", sbA.toString());
            if (28 == iDeccompress) {
                ErrorCode.DECOMPRESS_SEVENZIP_ERROR_NOSPC.report();
            }
            ErrorCode.DECOMPRESS_SEVENZIP_ERROR.report("7zError=" + String.valueOf(iDeccompress));
        }
    }
}
