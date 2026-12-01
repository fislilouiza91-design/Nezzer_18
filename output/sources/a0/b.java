package a0;

import android.taobao.windvane.webview.h;
import android.text.TextUtils;
import z0.d;
import z0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f8a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f9b;

    public static class a extends e {
        @Override // z0.e
        public final void a(h hVar) {
            if (!b.f8a || TextUtils.isEmpty(b.f9b) || hVar == null) {
                return;
            }
            hVar.evaluateJavascript(b.f9b);
        }
    }

    static {
        d.c().b(new a(), -1);
    }
}
