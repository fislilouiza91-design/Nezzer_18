package com.uc.webview.internal.setup.verify;

import com.uc.webview.base.Log;
import com.uc.webview.base.io.PathUtils;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class k {
    public final File a;
    public final boolean b;

    public k(File file, boolean z) {
        if (file.exists()) {
            this.a = new File(file.isDirectory() ? file : new File(file.getParent()), ".qf" + PathUtils.generateName(file));
            this.b = z;
        } else {
            this.a = null;
            this.b = true;
        }
        StringBuilder sb = new StringBuilder("file:");
        sb.append(file.getPath());
        sb.append(", flag:");
        File file2 = this.a;
        sb.append(file2 != null ? file2.getPath() : "null");
        sb.append(", exists:");
        File file3 = this.a;
        sb.append(file3 != null ? Boolean.valueOf(file3.exists()) : "null");
        sb.append(", ignore:");
        sb.append(this.b);
        Log.i("Qchk", sb.toString());
    }
}
