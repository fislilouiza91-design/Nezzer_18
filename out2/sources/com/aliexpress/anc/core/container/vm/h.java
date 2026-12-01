package com.aliexpress.anc.core.container.vm;

import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.module.placeorder.biz.ui.one_click.PlaceOrderOneClickActivity;
import com.aliexpress.module.placeorder.engine.data.PODialogData;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class h implements f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                j.f1((j) this.b, (List) obj);
                break;
            case 1:
                AISkuPanelViewModel.g1((d0) this.b, (Integer) obj);
                break;
            default:
                PlaceOrderOneClickActivity.s((PlaceOrderOneClickActivity) this.b, (PODialogData) obj);
                break;
        }
    }
}
