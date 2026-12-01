package com.uc.webview.internal.setup.verify;

import com.uc.webview.base.Log;
import com.uc.webview.base.io.PathUtils;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f49804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f49805b;

    public k(File file, boolean z12) {
        if (file.exists()) {
            this.f49804a = new File(file.isDirectory() ? file : new File(file.getParent()), ".qf" + PathUtils.generateName(file));
            this.f49805b = z12;
        } else {
            this.f49804a = null;
            this.f49805b = true;
        }
        StringBuilder sb2 = new StringBuilder("file:");
        sb2.append(file.getPath());
        sb2.append(", flag:");
        File file2 = this.f49804a;
        sb2.append(file2 != null ? file2.getPath() : "null");
        sb2.append(", exists:");
        File file3 = this.f49804a;
        sb2.append(file3 != null ? Boolean.valueOf(file3.exists()) : "null");
        sb2.append(", ignore:");
        sb2.append(this.f49805b);
        Log.i("Qchk", sb2.toString());
    }
}
