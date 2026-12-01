package com.alibaba.aliexpresshd.home.splash;

import android.content.Context;
import android.view.View;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.aliexpress.module.addon.anc.biz.components.header.ANCHeaderVH;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class u implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10551c;

    public /* synthetic */ u(Object obj, Object obj2, int i12) {
        this.f10549a = i12;
        this.f10550b = obj;
        this.f10551c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f10549a) {
            case 0:
                a0.x((a0) this.f10550b, (SplashScreen.Screen) this.f10551c, view);
                break;
            default:
                ANCHeaderVH.VH.U((ANCHeaderVH) this.f10550b, (Context) this.f10551c, view);
                break;
        }
    }
}
