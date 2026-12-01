package com.aliexpress.android.moduleaidetail.ui.headerimage;

import androidx.p004lifecycle.f0;
import com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment;
import com.aliexpress.w.library.page.open.fragment.OpenInputEmailFragment;
import com.aliexpress.w.library.page.open.fragment.OpenInputEmailFragment$initObserver$3;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class m implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21632b;

    public /* synthetic */ m(Object obj, int i12) {
        this.f21631a = i12;
        this.f21632b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f21631a) {
            case 0:
                HeaderImageProvider.HeaderImageHolder.m0((HeaderImageProvider.HeaderImageHolder) this.f21632b, (a60.d) obj);
                break;
            case 1:
                AISkuPanelFragment.L2((AISkuPanelFragment) this.f21632b, (Boolean) obj);
                break;
            default:
                OpenInputEmailFragment.q3((OpenInputEmailFragment$initObserver$3) this.f21632b, obj);
                break;
        }
    }
}
