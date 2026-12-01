package com.uc.webview.internal.setup;

import android.text.TextUtils;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.Log;
import java.util.Arrays;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements Callable {
    public final /* synthetic */ h a;

    public e(h hVar) {
        this.a = hVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String string;
        ClassLoader classLoader;
        String[][] strArrA;
        h hVar = this.a;
        hVar.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        s0 s0VarB = hVar.a.b();
        if (s0VarB == null || (classLoader = s0VarB.x) == null || (strArrA = EnvInfo.a(classLoader)) == null) {
            string = null;
        } else {
            StringBuilder sb2 = new StringBuilder("[name, length, md5, sha1, sha256]\n");
            for (String[] strArr : strArrA) {
                sb2.append(Arrays.toString(strArr));
                sb2.append("\n");
            }
            string = sb2.toString();
        }
        sb.append("!!runningCore:\n");
        sb.append(s0VarB != null ? s0VarB.toString() : "null");
        sb.append("\n!!nativeLibsInfo:\n");
        if (TextUtils.isEmpty(string)) {
            string = "null";
        }
        sb.append(string);
        sb.append("\n!!rootDirFiles:\n");
        sb.append(com.uc.webview.base.io.h.a(EnvInfo.getContext()));
        sb.append("\n\ninit logs start:\n");
        Log.a(sb);
        sb.append("\n !!total time:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        return sb.toString();
    }
}
