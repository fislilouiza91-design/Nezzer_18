package com.aliexpress.android.aeaicart.ui.island;

import androidx.lifecycle.f0;
import com.aliexpress.android.aeaicart.types.island.IslandBean;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                c.b((c) this.b, (IslandBean) obj);
                break;
            case 1:
                ((com.aliexpress.android.moduleaidetail.ui.toolbar.c) this.b).v(((Boolean) obj).booleanValue());
                break;
            default:
                KRHomeFragmentV5.N2((KRHomeFragmentV5) this.b, (Boolean) obj);
                break;
        }
    }
}
