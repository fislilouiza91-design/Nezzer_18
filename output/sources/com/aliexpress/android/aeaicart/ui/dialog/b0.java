package com.aliexpress.android.aeaicart.ui.dialog;

import android.view.View;
import com.aliexpress.android.aehome.modules.topBar.ui.PigEntryView;
import com.aliexpress.android.aesearch.recommend.module.waterfall.compliance.ComplianceFloorHolder;
import com.aliexpress.module.placeorder.biz.components_one_click.title.galaxy.OneClickTitleVH$create$1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16616b;

    public /* synthetic */ b0(Object obj, int i12) {
        this.f16615a = i12;
        this.f16616b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f16615a) {
            case 0:
                DXCartOutOfLimitDialogFragment.E2((DXCartOutOfLimitDialogFragment) this.f16616b, view);
                break;
            case 1:
                PigEntryView.a((PigEntryView) this.f16616b, view);
                break;
            case 2:
                OneClickTitleVH$create$1.X((com.aliexpress.module.placeorder.biz.components_one_click.title.galaxy.c) this.f16616b, view);
                break;
            default:
                ComplianceFloorHolder.S((ComplianceFloorHolder) this.f16616b, view);
                break;
        }
    }
}
