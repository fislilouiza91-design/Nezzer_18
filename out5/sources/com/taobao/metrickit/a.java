package com.taobao.metrickit;

import android.app.Application;
import android.os.Handler;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.aliexpress.module.windvane.plugin.AEPagePlugin;
import java.io.Serializable;
import java.util.HashMap;
import java.util.logging.Logger;
import nh1.h;
import nh1.j;
import oh1.k;
import rh1.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ a(int i, Serializable serializable, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = serializable;
        this.d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                MetricLauncher.lambda$init$17((Application) this.b, (HashMap) this.c, (Handler) this.d);
                break;
            case 1:
                AEPagePlugin.d((AEPagePlugin) this.b, (String) this.c, (WVCallBackContext) this.d);
                break;
            default:
                j jVar = (j) this.c;
                String str = jVar.a;
                h hVar = (h) this.d;
                b bVar = (b) this.b;
                bVar.getClass();
                Logger logger = b.f;
                try {
                    k kVar = bVar.c.get(str);
                    if (kVar == null) {
                        String str2 = "Transport backend '" + str + "' is not registered";
                        logger.warning(str2);
                        new IllegalArgumentException(str2);
                    } else {
                        bVar.e.f(new rh1.a(bVar, jVar, kVar.b(hVar)));
                    }
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    return;
                }
                break;
        }
    }

    public /* synthetic */ a(b bVar, j jVar, jc.a aVar, h hVar) {
        this.a = 2;
        this.b = bVar;
        this.c = jVar;
        this.d = hVar;
    }
}
