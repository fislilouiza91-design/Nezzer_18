package com.aliexpress.adc.prefetch.html;

import android.net.Uri;
import com.alibaba.sky.auth.user.pojo.CheckIfAccountExistResult;
import com.aliexpress.app.init.tasks.InitPainterListener;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;
import com.aliexpress.sky.user.ui.newloginandregister.view.d0;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                CdnHtmlCache.a((Uri) this.b, (CdnHtmlCache) this.c);
                break;
            case 1:
                InitPainterListener.b.d((HashMap) this.b, (HashMap) this.c);
                break;
            default:
                d0.a((SkyLoginOrRegisterFragment) this.b, (CheckIfAccountExistResult) this.c);
                break;
        }
    }
}
