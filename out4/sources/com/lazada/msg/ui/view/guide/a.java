package com.lazada.msg.ui.view.guide;

import com.alibaba.sky.auth.user.pojo.PasskeyDeleteResult;
import o61.g0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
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
                GuideLayout.a((GuideLayout) this.b, (c) this.c);
                break;
            default:
                g0.t((z61.a.C0149a.C0150a) this.b, (PasskeyDeleteResult) this.c);
                break;
        }
    }
}
