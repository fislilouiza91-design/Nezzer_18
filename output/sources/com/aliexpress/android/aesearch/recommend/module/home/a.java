package com.aliexpress.android.aesearch.recommend.module.home;

import android.view.View;
import com.aliexpress.module.account.MemberBirthdayEditActivity;
import com.aliexpress.module.myae.view.WaterfallFrameLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19007b;

    public /* synthetic */ a(Object obj, int i12) {
        this.f19006a = i12;
        this.f19007b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f19006a) {
            case 0:
                b.a.S((b.a) this.f19007b, view);
                break;
            case 1:
                WaterfallFrameLayout.a((WaterfallFrameLayout) this.f19007b, view);
                break;
            case 2:
                ym1.a.g((ym1.a) this.f19007b, view);
                break;
            default:
                MemberBirthdayEditActivity.n((MemberBirthdayEditActivity) this.f19007b);
                break;
        }
    }
}
