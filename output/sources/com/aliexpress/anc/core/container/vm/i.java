package com.aliexpress.anc.core.container.vm;

import androidx.p004lifecycle.d0;
import androidx.p004lifecycle.f0;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.module.placeorder.biz.ui.one_click.PlaceOrderOneClickActivity;
import com.aliexpress.module.placeorder.engine.data.PODialogData;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class i implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16283b;

    public /* synthetic */ i(Object obj, int i12) {
        this.f16282a = i12;
        this.f16283b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f16282a) {
            case 0:
                j.e1((j) this.f16283b, (List) obj);
                break;
            case 1:
                AISkuPanelViewModel.W0((d0) this.f16283b, (Boolean) obj);
                break;
            default:
                PlaceOrderOneClickActivity.n((PlaceOrderOneClickActivity) this.f16283b, (PODialogData) obj);
                break;
        }
    }
}
