package com.uc.webview.base.loader;

import android.text.TextUtils;
import com.taobao.process.interaction.utils.MonitorContants;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c {
    public final e a;
    public final File b;
    public final File c;

    public c(e eVar) {
        int iLastIndexOf;
        this.a = eVar;
        File file = eVar.f;
        File file2 = eVar.g;
        File file3 = null;
        String name = file != null ? file.getName() : null;
        if (!TextUtils.isEmpty(name) && (iLastIndexOf = name.lastIndexOf(".")) > 0) {
            name.substring(0, iLastIndexOf);
            name.substring(iLastIndexOf + 1, name.length());
        }
        File file4 = (file == null || file2 == null || e.m != 21) ? null : new File(file2.getParent(), file.getName());
        this.b = file4;
        if (file4 != null) {
            file3 = new File(file4.getParent(), String.valueOf((file4.getAbsolutePath() + "_" + file4.length() + "_" + file4.lastModified()).hashCode()).replace('-', '_'));
        }
        this.c = file3;
    }

    public final void a(File file) {
        if (file == null) {
            return;
        }
        try {
            file.delete();
            boolean zExists = file.exists();
            e eVar = this.a;
            String str = "!!delete [" + file.getAbsolutePath() + "] " + (zExists ? MonitorContants.IpcPhaseFail : "ok");
            b bVar = eVar.d;
            if (bVar != null) {
                bVar.a(str);
            }
        } catch (Throwable th) {
            e eVar2 = this.a;
            String strC = android.taobao.windvane.embed.a.c("delete failed:", file.getAbsolutePath());
            b bVar2 = eVar2.d;
            if (bVar2 != null) {
                bVar2.a(strC, th);
            }
        }
    }
}
