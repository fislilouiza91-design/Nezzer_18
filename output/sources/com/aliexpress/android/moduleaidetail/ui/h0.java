package com.aliexpress.android.moduleaidetail.ui;

import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class h0 implements androidx.p004lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21492b;

    public /* synthetic */ h0(Object obj, int i12) {
        this.f21491a = i12;
        this.f21492b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f21491a) {
            case 0:
                AIProductDetailFragment.P2((AIProductDetailFragment) this.f21492b, (HashMap) obj);
                break;
            default:
                com.aliexpress.module.home.homev3.view.manager.o.e((com.aliexpress.module.home.homev3.view.manager.o) this.f21492b, (String) obj);
                break;
        }
    }
}
