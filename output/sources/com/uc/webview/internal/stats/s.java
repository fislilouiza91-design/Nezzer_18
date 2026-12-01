package com.uc.webview.internal.stats;

import android.text.TextUtils;
import com.taobao.orange.OConstant;
import com.uc.webview.stats.f1;
import java.net.URI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f49857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f49858c;

    public s(int i12, String str, boolean z12) {
        this.f49856a = i12;
        this.f49857b = str;
        this.f49858c = z12;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0032  */
    @Override // java.lang.Runnable
    public final void run() {
        String host;
        f1 f1Var = new f1();
        f1Var.f49973b = this.f49856a;
        String str = this.f49857b;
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
        f1Var.f49974c = host;
        boolean z12 = this.f49858c;
        f1Var.f49975d = z12 ? 0L : 1L;
        f1Var.f49976e = z12 ? 1L : 0L;
        f1Var.f49977f = TextUtils.isEmpty(host) ? 0L : 1L;
        f1Var.a();
    }
}
