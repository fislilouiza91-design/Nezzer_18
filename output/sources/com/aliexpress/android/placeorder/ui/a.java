package com.aliexpress.android.placeorder.ui;

import androidx.p004lifecycle.f0;
import com.aliexpress.module.myae.anc.ANCMyAEMixFragment;
import com.aliexpress.module.myae.anc.ANCMyAEMixFragment$initModel$2;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24275b;

    public /* synthetic */ a(Object obj, int i12) {
        this.f24274a = i12;
        this.f24275b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f24274a) {
            case 0:
                PlaceOrderActivity.y((PlaceOrderActivity) this.f24275b, (Map) obj);
                break;
            default:
                ANCMyAEMixFragment.O2((ANCMyAEMixFragment$initModel$2) this.f24275b, obj);
                break;
        }
    }
}
