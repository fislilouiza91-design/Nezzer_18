package com.aliexpress.android.moduleaisku.ui;

import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.fragment.OpenSetPasswordFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a2 implements androidx.p004lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22444b;

    public /* synthetic */ a2(Object obj, int i12) {
        this.f22443a = i12;
        this.f22444b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f22443a) {
            case 0:
                AISkuPanelFragment.R2((AISkuPanelFragment) this.f22444b, (String) obj);
                break;
            case 1:
                com.aliexpress.module.home.homev3.view.manager.c.b((com.aliexpress.module.home.homev3.view.manager.c) this.f22444b, (com.aliexpress.module.home.homev3.dx.d) obj);
                break;
            default:
                OpenSetPasswordFragment.p3((OpenSetPasswordFragment) this.f22444b, (OpenWalletData) obj);
                break;
        }
    }
}
