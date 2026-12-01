package com.aliexpress.android.moduleaidetail.ui.headerimage;

import androidx.lifecycle.f0;
import com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment;
import com.aliexpress.w.library.page.open.fragment.OpenInputEmailFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class l implements f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                HeaderImageProvider.HeaderImageHolder.f0((HeaderImageProvider.HeaderImageHolder) this.b, (Long) obj);
                break;
            case 1:
                AISkuPanelFragment.W2((AISkuPanelFragment) this.b, (com.alibaba.arch.i) obj);
                break;
            default:
                OpenInputEmailFragment.o3((OpenInputEmailFragment.initObserver.2) this.b, obj);
                break;
        }
    }
}
