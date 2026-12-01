package com.aliexpress.android.moduleaidetail.ui.headerimage;

import androidx.lifecycle.f0;
import com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment;
import com.aliexpress.w.library.page.open.fragment.OpenInputEmailFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class m implements f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                HeaderImageProvider.HeaderImageHolder.m0((HeaderImageProvider.HeaderImageHolder) this.b, (a60.d) obj);
                break;
            case 1:
                AISkuPanelFragment.L2((AISkuPanelFragment) this.b, (Boolean) obj);
                break;
            default:
                OpenInputEmailFragment.q3((OpenInputEmailFragment.initObserver.3) this.b, obj);
                break;
        }
    }
}
