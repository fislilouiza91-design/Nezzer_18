package com.aliexpress.anc.core.container.vm;

import androidx.p004lifecycle.d0;
import androidx.p004lifecycle.f0;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.module.placeorder.biz.ui.one_click.PlaceOrderOneClickActivity;
import com.aliexpress.module.placeorder.engine.data.PODialogData;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class h implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16281b;

    public /* synthetic */ h(Object obj, int i12) {
        this.f16280a = i12;
        this.f16281b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f16280a) {
            case 0:
                j.f1((j) this.f16281b, (List) obj);
                break;
            case 1:
                AISkuPanelViewModel.g1((d0) this.f16281b, (Integer) obj);
                break;
            default:
                PlaceOrderOneClickActivity.s((PlaceOrderOneClickActivity) this.f16281b, (PODialogData) obj);
                break;
        }
    }
}
