package com.aliexpress.android.aehome.modules.topBar.ui;

import com.aliexpress.module.cart.anc.engine.ANCCartMainViewModel;
import com.aliexpress.module.widget.widget.AEDeals2x2NormalWidget;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17938b;

    public /* synthetic */ a(Object obj, int i12) {
        this.f17937a = i12;
        this.f17938b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17937a) {
            case 0:
                CoinEntryView.b((CoinEntryView) this.f17938b);
                break;
            case 1:
                ANCCartMainViewModel.V1((ANCCartMainViewModel) this.f17938b);
                break;
            default:
                AEDeals2x2NormalWidget.b((AEDeals2x2NormalWidget) this.f17938b);
                break;
        }
    }
}
