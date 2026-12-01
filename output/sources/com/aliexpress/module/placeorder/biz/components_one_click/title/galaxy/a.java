package com.aliexpress.module.placeorder.biz.components_one_click.title.galaxy;

import androidx.p004lifecycle.f0;
import com.alibaba.arch.i;
import com.aliexpress.w.library.page.open.fragment.OpenVerifyEmailFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f33725b;

    public /* synthetic */ a(Object obj, int i12) {
        this.f33724a = i12;
        this.f33725b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f33724a) {
            case 0:
                OneClickTitleVH$create$1.W((OneClickTitleVH$create$1$onBind$1) this.f33725b, obj);
                break;
            default:
                OpenVerifyEmailFragment.p3((OpenVerifyEmailFragment) this.f33725b, (i) obj);
                break;
        }
    }
}
