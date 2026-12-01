package com.google.android.gms.cloudmessaging;

import android.app.Application;
import android.content.IntentFilter;
import android.os.Build;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import com.taobao.ju.track.param.BaseParamBuilder;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f43179b;

    public /* synthetic */ h(Object obj, int i12) {
        this.f43178a = i12;
        this.f43179b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f43178a) {
            case 0:
                ((m) this.f43179b).a(2, "Service disconnected");
                return;
            default:
                Application application = (Application) this.f43179b;
                if (ol.i.f64881f == null && application != null) {
                    synchronized (ol.i.class) {
                        try {
                            if (ol.i.f64881f == null) {
                                ol.i.f64881f = new ol.i(application);
                            }
                            ol.i iVar = ol.i.f64881f;
                            iVar.getClass();
                            try {
                                iVar.f64884c.listen(iVar.f64885d, 64);
                                iVar.f64882a.registerReceiver(iVar.f64883b, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                            } catch (Throwable th2) {
                                th2.toString();
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                        break;
                    }
                }
                Application application2 = (Application) this.f43179b;
                if (com.alibaba.sdk.android.media.utils.a.f14869a.compareAndSet(false, true)) {
                    try {
                        String str = Build.MODEL;
                        String strReplace = str == null ? "" : str.replace(" ", BaseParamBuilder.DIVIDER);
                        com.alibaba.sdk.android.media.utils.a.f14870b = "ALIMEDIASDK_Android_TAE/4.2.0 (Android " + Build.VERSION.RELEASE + "; Model " + strReplace + FixedSizeBlockingDeque.SEPERATOR_1;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(com.alibaba.sdk.android.media.utils.a.f14870b);
                        sb2.append(" Net %s)");
                        com.alibaba.sdk.android.media.utils.a.f14870b = sb2.toString();
                    } catch (Exception e12) {
                        ol.g.b(e12);
                    }
                    try {
                        Class.forName("android.net.http.HttpResponseCache").getMethod("install", File.class, Long.TYPE).invoke(null, new File(application2.getApplicationContext().getCacheDir(), "mediahttp"), 10485760);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
        }
    }
}
