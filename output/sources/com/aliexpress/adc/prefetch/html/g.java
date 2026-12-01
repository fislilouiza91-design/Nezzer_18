package com.aliexpress.adc.prefetch.html;

import android.net.Uri;
import com.alibaba.sky.auth.user.pojo.PopularEmailSuffix;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15674c;

    public /* synthetic */ g(Object obj, Object obj2, int i12) {
        this.f15672a = i12;
        this.f15673b = obj;
        this.f15674c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15672a) {
            case 0:
                CsrHtmlCache.a((Uri) this.f15673b, (CsrHtmlCache) this.f15674c);
                break;
            default:
                SkyLoginOrRegisterFragment.b.a((SkyLoginOrRegisterFragment) this.f15673b, (PopularEmailSuffix) this.f15674c);
                break;
        }
    }
}
