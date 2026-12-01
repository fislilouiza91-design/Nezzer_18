package com.uc.webview.internal.setup;

import android.content.Context;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.io.PathUtils;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g0 {
    public static final AtomicInteger c = new AtomicInteger(0);
    public final File a;
    public int b = 0;

    public g0(Context context) {
        HashMap map = PathUtils.a;
        this.a = new File(com.uc.webview.base.io.h.a(new File(PathUtils.getDirRoot(context), ".inner")), EnvInfo.is64Bit() ? "lci64" : "lci");
    }
}
