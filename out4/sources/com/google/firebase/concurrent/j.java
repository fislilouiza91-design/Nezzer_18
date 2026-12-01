package com.google.firebase.concurrent;

import com.ahe.android.hybridengine.AHERootView;
import com.alibaba.sky.auth.user.pojo.PasskeyLoginResult;
import com.aliexpress.android.aehome.modules.floorList.ui.ItemAHEDelegate;
import java.util.concurrent.Callable;
import o61.g0;
import o61.t;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class j implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                Callable callable = (Callable) this.b;
                l lVar = l.this;
                try {
                    lVar.set(callable.call());
                } catch (Exception e) {
                    lVar.setException(e);
                    return;
                }
                break;
            case 1:
                g0.y((t) this.b, (PasskeyLoginResult) this.c);
                break;
            default:
                ItemAHEDelegate.ItemAHEHolder.T((ItemAHEDelegate.ItemAHEHolder) this.b, (AHERootView) this.c);
                break;
        }
    }
}
