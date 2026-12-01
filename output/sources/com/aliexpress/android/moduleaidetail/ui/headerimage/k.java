package com.aliexpress.android.moduleaidetail.ui.headerimage;

import androidx.p004lifecycle.f0;
import com.aliexpress.w.library.page.open.fragment.OpenInputEmailFragment;
import com.aliexpress.w.library.page.open.fragment.OpenInputEmailFragment$initObserver$1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class k implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21628b;

    public /* synthetic */ k(Object obj, int i12) {
        this.f21627a = i12;
        this.f21628b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f21627a) {
            case 0:
                HeaderImageProvider.HeaderImageHolder.h0((HeaderImageProvider.HeaderImageHolder) this.f21628b, (a60.g) obj);
                break;
            default:
                OpenInputEmailFragment.n3((OpenInputEmailFragment$initObserver$1) this.f21628b, obj);
                break;
        }
    }
}
