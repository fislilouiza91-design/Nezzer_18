package com.aliexpress.android.moduleaisku.ui.view;

import android.view.ViewGroup;
import com.aliexpress.module.cart.impl.ChoiceBarBean;
import com.aliexpress.module.cart.us_choicetab.UniCartChoiceBarView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f23068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f23069c;

    public /* synthetic */ f(ViewGroup viewGroup, int i12, Object obj) {
        this.f23067a = i12;
        this.f23068b = viewGroup;
        this.f23069c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f23067a) {
            case 0:
                AISkuFoldableTextViewUSReal.b((AISkuFoldableTextViewUSReal) this.f23068b, (CharSequence) this.f23069c);
                break;
            default:
                UniCartChoiceBarView.f((UniCartChoiceBarView) this.f23068b, (ChoiceBarBean) this.f23069c);
                break;
        }
    }
}
