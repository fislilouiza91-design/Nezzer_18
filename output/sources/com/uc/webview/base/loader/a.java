package com.uc.webview.base.loader;

import android.text.TextUtils;
import com.taobao.ju.track.impl.TrackImpl;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f49212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f49213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f49214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f49215d;

    public a(e eVar, File file, File file2) {
        String strSubstring;
        String strSubstring2;
        int iLastIndexOf;
        this.f49215d = eVar;
        this.f49212a = file;
        String name = file.getName();
        if (TextUtils.isEmpty(name) || (iLastIndexOf = name.lastIndexOf(TrackImpl.PARAM_INTERNAL_SPM_SPLIT)) <= 0) {
            strSubstring = null;
            strSubstring2 = null;
        } else {
            strSubstring = name.substring(0, iLastIndexOf);
            strSubstring2 = name.substring(iLastIndexOf + 1, name.length());
        }
        this.f49213b = strSubstring;
        this.f49214c = strSubstring2;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0067  */
    /* JADX WARN: Code duplicated, block: B:27:0x0077  */
    public final File a() {
        String strC;
        b bVar;
        if (e.f49221m >= 26 && this.f49212a != null && ("jar".equals(this.f49214c) || "dex".equals(this.f49214c))) {
            File file = new File(this.f49212a.getParent(), com.uc.webview.base.io.f.a(this.f49213b, this.f49214c));
            if (!file.exists()) {
                try {
                    Files.createSymbolicLink(Paths.get(file.getAbsolutePath(), new String[0]), Paths.get(this.f49212a.getAbsolutePath(), new String[0]), new FileAttribute[0]);
                } catch (IOException e12) {
                    e = e12;
                    try {
                        if (h.a(e)) {
                        }
                    } catch (Exception unused) {
                    }
                    if (e != null) {
                        e eVar = this.f49215d;
                        strC = android.taobao.windvane.embed.a.c("failed to create: ", file.getAbsolutePath());
                        bVar = eVar.f49225d;
                        if (bVar != null) {
                            bVar.a(strC, e);
                        }
                        return null;
                    }
                    return file;
                } catch (Throwable th2) {
                    e = th2;
                }
                e = null;
                if (e != null) {
                    e eVar2 = this.f49215d;
                    strC = android.taobao.windvane.embed.a.c("failed to create: ", file.getAbsolutePath());
                    bVar = eVar2.f49225d;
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
