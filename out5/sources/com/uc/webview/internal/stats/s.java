package com.uc.webview.internal.stats;

import android.text.TextUtils;
import com.taobao.orange.OConstant;
import com.uc.webview.stats.f1;
import java.net.URI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class s implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean c;

    public s(int i, String str, boolean z) {
        this.a = i;
        this.b = str;
        this.c = z;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0032  */
    @Override // java.lang.Runnable
    public final void run() {
        String host;
        f1 f1Var = new f1();
        f1Var.b = this.a;
        String str = this.b;
        if (TextUtils.isEmpty(str)) {
            host = "";
        } else {
            try {
                URI uri = new URI(str);
                String scheme = uri.getScheme();
                if ((!OConstant.HTTP.equalsIgnoreCase(scheme) && !OConstant.HTTPS.equalsIgnoreCase(scheme)) || (host = uri.getHost()) == null) {
                    host = "";
                }
            } catch (Throwable unused) {
            }
        }
        f1Var.c = host;
        boolean z = this.c;
        f1Var.d = z ? 0L : 1L;
        f1Var.e = z ? 1L : 0L;
        f1Var.f = TextUtils.isEmpty(host) ? 0L : 1L;
        f1Var.a();
    }
}
