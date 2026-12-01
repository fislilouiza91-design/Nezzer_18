package com.aliexpress.android.aeaicart.ui.island;

import androidx.p004lifecycle.f0;
import com.aliexpress.android.aeaicart.types.island.IslandBean;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16855b;

    public /* synthetic */ a(Object obj, int i12) {
        this.f16854a = i12;
        this.f16855b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f16854a) {
            case 0:
                c.b((c) this.f16855b, (IslandBean) obj);
                break;
            case 1:
                ((com.aliexpress.android.moduleaidetail.ui.toolbar.c) this.f16855b).v(((Boolean) obj).booleanValue());
                break;
            default:
                KRHomeFragmentV5.N2((KRHomeFragmentV5) this.f16855b, (Boolean) obj);
                break;
        }
    }
}
