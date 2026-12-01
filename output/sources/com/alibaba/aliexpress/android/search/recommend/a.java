package com.alibaba.aliexpress.android.search.recommend;

import android.view.View;
import com.aliexpress.android.aesearch.srp.module.feedback.FeedbackButtonView;
import com.aliexpress.android.moduleaisku.ui.component.bottombar.AISkuSKUBottomBarView;
import com.aliexpress.module.addon.anc.biz.ui.AddOnPopupActivity;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9519b;

    public /* synthetic */ a(Object obj, int i12) {
        this.f9518a = i12;
        this.f9519b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f9518a) {
            case 0:
                CommonRcmdController.c((CommonRcmdController) this.f9519b, view);
                break;
            case 1:
                FeedbackButtonView.f((FeedbackButtonView) this.f9519b, view);
                break;
            case 2:
                AISkuSKUBottomBarView.l((AISkuSKUBottomBarView) this.f9519b, view);
                break;
            case 3:
                AddOnPopupActivity.n((AddOnPopupActivity) this.f9519b, view);
                break;
            default:
                SkyLoginOrRegisterFragment.R2((SkyLoginOrRegisterFragment) this.f9519b, view);
                break;
        }
    }
}
