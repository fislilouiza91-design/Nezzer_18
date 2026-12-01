package com.aliexpress.android.aeaicart.ui.dialog;

import android.view.View;
import com.aliexpress.android.aehome.modules.topBar.ui.PigEntryView;
import com.aliexpress.android.aesearch.recommend.module.waterfall.compliance.ComplianceFloorHolder;
import com.aliexpress.module.placeorder.biz.components_one_click.title.galaxy.OneClickTitleVH;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b0 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                DXCartOutOfLimitDialogFragment.E2((DXCartOutOfLimitDialogFragment) this.b, view);
                break;
            case 1:
                PigEntryView.a((PigEntryView) this.b, view);
                break;
            case 2:
                OneClickTitleVH.create.1.X((com.aliexpress.module.placeorder.biz.components_one_click.title.galaxy.c) this.b, view);
                break;
            default:
                ComplianceFloorHolder.S((ComplianceFloorHolder) this.b, view);
                break;
        }
    }
}
