package com.alibaba.aliexpress.android.search.recommend;

import android.view.View;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class f implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9581b;

    public /* synthetic */ f(Object obj, int i12) {
        this.f9580a = i12;
        this.f9581b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f9580a) {
            case 0:
                RcmdController.c((RcmdController) this.f9581b, view);
                break;
            case 1:
                com.aliexpress.android.order.ui.widget.h.c((com.aliexpress.android.order.ui.widget.h) this.f9581b, view);
                break;
            case 2:
                SkyLoginOrRegisterFragment.a3((SkyLoginOrRegisterFragment) this.f9581b, view);
                break;
            default:
                fx0.e.b((fx0.e) this.f9581b, view);
                break;
        }
    }
}
