package com.aliexpress.android.moduleaidetail.ui;

import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class q0 implements androidx.p004lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21805b;

    public /* synthetic */ q0(Object obj, int i12) {
        this.f21804a = i12;
        this.f21805b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f21804a) {
            case 0:
                AIProductDetailFragment.O2((AIProductDetailFragment) this.f21805b, (String) obj);
                break;
            case 1:
                ((com.aliexpress.android.moduleaidetail.ui.toolbar.c) this.f21805b).u(((Boolean) obj).booleanValue());
                break;
            default:
                KRHomeFragmentV5.Y2((KRHomeFragmentV5) this.f21805b, (List) obj);
                break;
        }
    }
}
