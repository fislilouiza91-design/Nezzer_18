package com.alibaba.global.payment.ui.widgets;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.facebook.login.LoginClient;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class n0 implements SimpleTextInputLayout.c, dh0.h.a, LoginClient.d, uu1.n, SwipeRefreshLayout.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f12408a;

    public /* synthetic */ n0(Object obj) {
        this.f12408a = obj;
    }

    @Override // com.alibaba.global.payment.ui.widgets.SimpleTextInputLayout.c
    public void a(String str) {
        KlarnaView.d((KlarnaView) this.f12408a, str);
    }

    public void c() {
        com.aliexpress.android.moduleaidetail.ui.toolbar.c.e((com.aliexpress.android.moduleaidetail.ui.toolbar.c) this.f12408a);
    }

    public void subscribe(uu1.m mVar) {
        i90.d.b((l90.b) this.f12408a, mVar);
    }
}
