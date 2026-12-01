package com.aliexpress.android.moduleaidetail.ui.toolbar;

import androidx.p004lifecycle.f0;
import com.alibaba.arch.i;
import com.aliexpress.android.moduleaidetail.types.toolbar.ToolbarState;
import com.aliexpress.module.home.homev3.dx.g;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.w.library.page.open.fragment.OpenWalletValueFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22006b;

    public /* synthetic */ b(Object obj, int i12) {
        this.f22005a = i12;
        this.f22006b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f22005a) {
            case 0:
                ((c) this.f22006b).j((ToolbarState) obj);
                break;
            case 1:
                KRHomeFragmentV5.S2((KRHomeFragmentV5) this.f22006b, (g) obj);
                break;
            default:
                OpenWalletValueFragment.o3((OpenWalletValueFragment) this.f22006b, (i) obj);
                break;
        }
    }
}
