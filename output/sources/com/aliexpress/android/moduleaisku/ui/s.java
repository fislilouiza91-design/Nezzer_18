package com.aliexpress.android.moduleaisku.ui;

import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.w.library.page.setting.fragment.WalletSettingFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class s implements androidx.p004lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22908b;

    public /* synthetic */ s(Object obj, int i12) {
        this.f22907a = i12;
        this.f22908b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f22907a) {
            case 0:
                AISkuNPANCBottomBarVHV2.X((AISkuNPANCBottomBarVHV2) this.f22908b, (GalaxySKUPropertyValue[]) obj);
                break;
            default:
                WalletSettingFragment.I2((WalletSettingFragment) this.f22908b, (com.alibaba.arch.i) obj);
                break;
        }
    }
}
