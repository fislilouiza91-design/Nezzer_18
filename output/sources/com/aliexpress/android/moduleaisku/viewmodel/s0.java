package com.aliexpress.android.moduleaisku.viewmodel;

import com.aliexpress.w.library.page.home.vm2.BaseFloorContainerViewModel;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class s0 implements h1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23517a;

    public /* synthetic */ s0(int i12) {
        this.f23517a = i12;
    }

    @Override // h1.a
    public final Object apply(Object obj) {
        List list = (List) obj;
        switch (this.f23517a) {
            case 0:
                return AISkuPanelViewModel.d1(list);
            default:
                return BaseFloorContainerViewModel.T0(list);
        }
    }
}
