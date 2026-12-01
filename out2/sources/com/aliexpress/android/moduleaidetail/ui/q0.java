package com.aliexpress.android.moduleaidetail.ui;

import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class q0 implements androidx.lifecycle.f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                AIProductDetailFragment.O2((AIProductDetailFragment) this.b, (String) obj);
                break;
            case 1:
                ((com.aliexpress.android.moduleaidetail.ui.toolbar.c) this.b).u(((Boolean) obj).booleanValue());
                break;
            default:
                KRHomeFragmentV5.Y2((KRHomeFragmentV5) this.b, (List) obj);
                break;
        }
    }
}
