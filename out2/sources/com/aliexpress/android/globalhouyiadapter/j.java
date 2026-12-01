package com.aliexpress.android.globalhouyiadapter;

import com.aliexpress.component.ahe.view.AHEAEDetailImageTextBannerWidgetNode;
import com.facebook.AccessToken;
import com.facebook.internal.p0;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class j implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j(int i, String str, Object obj) {
        this.a = i;
        this.c = obj;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.c;
        String str = this.b;
        switch (this.a) {
            case 0:
                AEHouyiProcessor.a((AEHouyiProcessor) obj, str);
                break;
            case 1:
                AHEAEDetailImageTextBannerWidgetNode.lambda$buildBlockList$3((ArrayList) obj, str);
                break;
            case 2:
                com.aliexpress.sky.user.manager.r.k((m61.j) obj, str);
                break;
            default:
                pg1.h hVar = (pg1.h) obj;
                if (!dh1.a.b(pg1.h.class)) {
                    try {
                        kotlin.jvm.internal.i.f(hVar, "this$0");
                        p0.a.getClass();
                        byte[] bytes = str.getBytes(kotlin.text.d.b);
                        kotlin.jvm.internal.i.e(bytes, "(this as java.lang.String).getBytes(charset)");
                        String strU = p0.u("MD5", bytes);
                        AccessToken.Companion.getClass();
                        AccessToken accessTokenD = AccessToken.d.d();
                        if (strU == null || !strU.equals(hVar.d)) {
                            String str2 = pg1.h.e;
                            hVar.b(pg1.h.a.a(str, accessTokenD, com.facebook.p.b()), strU);
                        }
                    } catch (Throwable th) {
                        dh1.a.a(pg1.h.class, th);
                    }
                    break;
                }
                break;
        }
    }

    public /* synthetic */ j(String str, pg1.h hVar) {
        this.a = 3;
        this.b = str;
        this.c = hVar;
    }
}
