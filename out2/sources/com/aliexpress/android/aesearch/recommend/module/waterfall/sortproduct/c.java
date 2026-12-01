package com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct;

import android.app.Application;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.aesearch.common.addcartoverlay.repo.RemoteAddCartOverlayDataSource;
import com.aliexpress.android.aesearch.common.addcartoverlay.usecase.AddCartOverlayRequestUseCase$trigger$1;
import com.aliexpress.module.launcher.biz.task.InitDaiTask;
import com.aliexpress.module.navigation.ahe.RcmdController;
import java.util.List;
import kotlin.Triple;
import o61.g0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                SortProductModule.k((SortProductModule) this.b, (List) this.c);
                break;
            case 1:
                InitDaiTask.a((InitDaiTask) this.b, (Application) this.c);
                break;
            case 2:
                RcmdController.d((RcmdController) this.b, (JSONObject) this.c);
                break;
            case 3:
                ((e30.c) this.b).e((String) this.c);
                break;
            case 4:
                RemoteAddCartOverlayDataSource.e((AddCartOverlayRequestUseCase$trigger$1) this.b, (Triple) this.c);
                break;
            default:
                g0.g((m61.c) this.b, (Exception) this.c);
                break;
        }
    }
}
