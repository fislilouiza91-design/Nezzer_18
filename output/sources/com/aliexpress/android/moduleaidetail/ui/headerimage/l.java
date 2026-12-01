package com.aliexpress.android.moduleaidetail.ui.headerimage;

import androidx.p004lifecycle.f0;
import com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment;
import com.aliexpress.w.library.page.open.fragment.OpenInputEmailFragment;
import com.aliexpress.w.library.page.open.fragment.OpenInputEmailFragment$initObserver$2;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class l implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21630b;

    public /* synthetic */ l(Object obj, int i12) {
        this.f21629a = i12;
        this.f21630b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f21629a) {
            case 0:
                HeaderImageProvider.HeaderImageHolder.f0((HeaderImageProvider.HeaderImageHolder) this.f21630b, (Long) obj);
                break;
            case 1:
                AISkuPanelFragment.W2((AISkuPanelFragment) this.f21630b, (com.alibaba.arch.i) obj);
                break;
            default:
                OpenInputEmailFragment.o3((OpenInputEmailFragment$initObserver$2) this.f21630b, obj);
                break;
        }
    }
}
