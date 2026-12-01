package com.uc.webview.internal.setup;

import android.content.Context;
import com.uc.webview.base.io.PathUtils;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class p implements Runnable {
    public final /* synthetic */ Context a;

    public p(Context context) {
        this.a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Context context = this.a;
            HashMap map = PathUtils.a;
            com.uc.webview.base.io.h.a(new File(PathUtils.getDirRoot(context), ".inner"));
            PathUtils.a(this.a);
        } catch (Throwable unused) {
        }
        h0.b(this.a);
    }
}
