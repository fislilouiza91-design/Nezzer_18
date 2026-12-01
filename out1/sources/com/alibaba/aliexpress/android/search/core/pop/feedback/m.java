package com.alibaba.aliexpress.android.search.core.pop.feedback;

import android.view.View;
import com.alibaba.global.payment.ui.widgets.BottomSectionView;
import com.aliexpress.android.aesearch.srp.module.appbar.sortbar.SortBarItemAdapter;
import com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment;
import com.aliexpress.android.order.ui.OrderSearchActivity;
import com.aliexpress.component.searchframework.rcmd.detail.combine.DetailStoreCombineRcmdActivity;
import com.aliexpress.sky.user.ui.fragments.relogin.SkyReloginFrameFragment;
import com.aliexpress.sky.user.util.c0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class m implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7143b;

    public /* synthetic */ m(Object obj, int i10) {
        this.f7142a = i10;
        this.f7143b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f7143b;
        switch (this.f7142a) {
            case 0:
                FeedbackContainer.a((FeedbackContainer) obj, view);
                break;
            case 1:
                BottomSectionView.f((BottomSectionView) obj, view);
                break;
            case 2:
                com.aliexpress.android.aesearch.srp.module.appbar.sortbar.c.a.S((SortBarItemAdapter.onBindViewHolder.1) obj, view);
                break;
            case 3:
                AISkuPanelFragment.O2((AISkuPanelFragment) obj, view);
                break;
            case 4:
                OrderSearchActivity.o((OrderSearchActivity) obj, view);
                break;
            case 5:
                String str = DetailStoreCombineRcmdActivity.KEY_TPP_PARAMS;
                ((DetailStoreCombineRcmdActivity) obj).n();
                break;
            case 6:
                ft0.a.T((ft0.a) obj, view);
                break;
            default:
                SkyReloginFrameFragment skyReloginFrameFragment = (SkyReloginFrameFragment) obj;
                skyReloginFrameFragment.V2(2);
                c0.m(skyReloginFrameFragment.getPage(), "Relogin_Sign_In_Via_Sms_Suggestion_Click");
                break;
        }
    }
}
