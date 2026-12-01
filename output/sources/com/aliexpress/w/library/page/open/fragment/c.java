package com.aliexpress.w.library.page.open.fragment;

import com.alibaba.aliexpress.android.search.activate.nav.view.bar.ActivateSearchBarLayoutV2;
import com.aliexpress.module.widget.widget.AECoin2x2NormalWidget;
import com.aliexpress.w.library.widget.CodeInputView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f40738b;

    public /* synthetic */ c(Object obj, int i12) {
        this.f40737a = i12;
        this.f40738b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f40737a) {
            case 0:
                OpenSetPasswordFragment.o3((CodeInputView) this.f40738b);
                break;
            case 1:
                ActivateSearchBarLayoutV2.c((ActivateSearchBarLayoutV2) this.f40738b);
                break;
            default:
                AECoin2x2NormalWidget.b((AECoin2x2NormalWidget) this.f40738b);
                break;
        }
    }
}
