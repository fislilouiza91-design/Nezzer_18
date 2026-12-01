package com.uc.webview.base.loader;

import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {
    public final File a;
    public final String b;
    public final String c;
    public final /* synthetic */ e d;

    public a(e eVar, File file, File file2) {
        String strSubstring;
        String strSubstring2;
        int iLastIndexOf;
        this.d = eVar;
        this.a = file;
        String name = file.getName();
        if (TextUtils.isEmpty(name) || (iLastIndexOf = name.lastIndexOf(".")) <= 0) {
            strSubstring = null;
            strSubstring2 = null;
        } else {
            strSubstring = name.substring(0, iLastIndexOf);
            strSubstring2 = name.substring(iLastIndexOf + 1, name.length());
        }
        this.b = strSubstring;
        this.c = strSubstring2;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0067  */
    /* JADX WARN: Code duplicated, block: B:27:0x0077  */
    public final File a() {
        String strC;
        b bVar;
        if (e.m >= 26 && this.a != null && ("jar".equals(this.c) || "dex".equals(this.c))) {
            File file = new File(this.a.getParent(), com.uc.webview.base.io.f.a(this.b, this.c));
            if (!file.exists()) {
                try {
                    Files.createSymbolicLink(Paths.get(file.getAbsolutePath(), new String[0]), Paths.get(this.a.getAbsolutePath(), new String[0]), new FileAttribute[0]);
                } catch (IOException e) {
                    e = e;
                    try {
                        if (h.a(e)) {
                        }
                    } catch (Exception unused) {
                    }
                    if (e != null) {
                        e eVar = this.d;
                        strC = android.taobao.windvane.embed.a.c("failed to create: ", file.getAbsolutePath());
                        bVar = eVar.d;
                        if (bVar != null) {
                            bVar.a(strC, e);
                        }
                        return null;
                    }
                    return file;
                } catch (Throwable th) {
                    e = th;
                }
                e = null;
                if (e != null) {
                    e eVar2 = this.d;
                    strC = android.taobao.windvane.embed.a.c("failed to create: ", file.getAbsolutePath());
                    bVar = eVar2.d;
                    if (bVar != null) {
                        bVar.a(strC, e);
                    }
                }
            }
            return file;
        }
        return null;
    }
}
