package com.alibaba.aliexpresshd.home.ui;

import android.view.View;
import com.alibaba.global.payment.ui.widgets.VerifyPasswordView;
import com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView;
import com.aliexpress.android.globalhouyi.track.module.OnePopModule;
import com.aliexpress.android.moduleaidetail.ui.bottombar.BottomBarView;
import com.aliexpress.module.cart.manage.CartManageDialog;
import com.aliexpress.module.placeorder.biz.ui.code_popup.CouponCodeDialogV3Fragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class p0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8543b;

    public /* synthetic */ p0(Object obj, int i10) {
        this.f8542a = i10;
        this.f8543b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f8543b;
        switch (this.f8542a) {
            case 0:
                MiddlePageActivity.n((MiddlePageActivity) obj, view);
                break;
            case 1:
                VerifyPasswordView.b((VerifyPasswordView) obj, view);
                break;
            case 2:
                String str = PopLayerBaseView.POPLAYER_VIEW_TAG;
                PopLayerBaseView popLayerBaseView = (PopLayerBaseView) obj;
                popLayerBaseView.getClass();
                popLayerBaseView.close(OnePopModule.OnePopLoseReasonCode.OnViewJSClose, "poplayerCloseBtn", (String) null, (String) null);
                break;
            case 3:
                BottomBarView.d(view, (BottomBarView) obj);
                break;
            case 4:
                CartManageDialog.F2((CartManageDialog) obj, view);
                break;
            default:
                CouponCodeDialogV3Fragment.J2((CouponCodeDialogV3Fragment) obj, view);
                break;
        }
    }
}
