package com.aliexpress.android.moduleaidetail.ui.headerimage;

import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class f implements h1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21615a;

    public /* synthetic */ f(int i12) {
        this.f21615a = i12;
    }

    @Override // h1.a
    public final Object apply(Object obj) {
        switch (this.f21615a) {
            case 0:
                return HeaderImageProvider.HeaderImageHolder.n0((c60.c) obj);
            default:
                return AISkuPanelViewModel.S0((List) obj);
        }
    }
}
