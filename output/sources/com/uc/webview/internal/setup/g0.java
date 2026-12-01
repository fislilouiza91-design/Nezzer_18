package com.uc.webview.internal.setup;

import android.content.Context;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.io.PathUtils;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicInteger f49677c = new AtomicInteger(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f49678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f49679b = 0;

    public g0(Context context) {
        HashMap map = PathUtils.f49174a;
        this.f49678a = new File(com.uc.webview.base.io.h.a(new File(PathUtils.getDirRoot(context), ".inner")), EnvInfo.is64Bit() ? "lci64" : "lci");
    }
}
