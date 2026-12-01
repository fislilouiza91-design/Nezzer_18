package com.aliexpress.adc.cache;

import android.app.Application;
import android.content.Context;
import com.alibaba.fastjson.JSONArray;
import com.aliexpress.app.init.tasks.InitDaiTask;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class k implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ k(int i, Object obj, Object obj2, Object obj3) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                l.a((h) this.b, (String) this.c, (byte[]) this.d);
                break;
            case 1:
                com.aliexpress.android.aehome.page.l.P0((com.aliexpress.android.aehome.page.l) this.b, (sw.b) this.c, (JSONArray) this.d);
                break;
            default:
                InitDaiTask.initAIModuleAsync$lambda$3((InitDaiTask) this.b, (Application) this.c, (Context) this.d);
                break;
        }
    }
}
