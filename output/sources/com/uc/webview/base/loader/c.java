package com.uc.webview.base.loader;

import android.text.TextUtils;
import com.taobao.ju.track.impl.TrackImpl;
import com.taobao.ju.track.param.BaseParamBuilder;
import com.taobao.process.interaction.utils.MonitorContants;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f49216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f49217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f49218c;

    public c(e eVar) {
        int iLastIndexOf;
        this.f49216a = eVar;
        File file = eVar.f49227f;
        File file2 = eVar.f49228g;
        File file3 = null;
        String name = file != null ? file.getName() : null;
        if (!TextUtils.isEmpty(name) && (iLastIndexOf = name.lastIndexOf(TrackImpl.PARAM_INTERNAL_SPM_SPLIT)) > 0) {
            name.substring(0, iLastIndexOf);
            name.substring(iLastIndexOf + 1, name.length());
        }
        File file4 = (file == null || file2 == null || e.f49221m != 21) ? null : new File(file2.getParent(), file.getName());
        this.f49217b = file4;
        if (file4 != null) {
            file3 = new File(file4.getParent(), String.valueOf((file4.getAbsolutePath() + BaseParamBuilder.DIVIDER + file4.length() + BaseParamBuilder.DIVIDER + file4.lastModified()).hashCode()).replace('-', '_'));
        }
        this.f49218c = file3;
    }

    public final void a(File file) {
        if (file == null) {
            return;
        }
        try {
            file.delete();
            boolean zExists = file.exists();
            e eVar = this.f49216a;
            String str = "!!delete [" + file.getAbsolutePath() + "] " + (zExists ? MonitorContants.IpcPhaseFail : "ok");
            b bVar = eVar.f49225d;
            if (bVar != null) {
                bVar.a(str);
            }
        } catch (Throwable th2) {
            e eVar2 = this.f49216a;
            String strC = android.taobao.windvane.embed.a.c("delete failed:", file.getAbsolutePath());
            b bVar2 = eVar2.f49225d;
            if (bVar2 != null) {
                bVar2.a(strC, th2);
            }
        }
    }
}
