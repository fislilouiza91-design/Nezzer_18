package com.aliexpress.android.aeaicart.usecase;

import android.app.Activity;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.manage.CapacityLimitDialogData;
import com.aliexpress.service.nav.Nav;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements ou.f.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ LinkedHashMap a;
    public final /* synthetic */ CapacityLimitDialogData b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ ou.f d;

    public d(LinkedHashMap linkedHashMap, CapacityLimitDialogData capacityLimitDialogData, Activity activity, ou.f fVar) {
        this.a = linkedHashMap;
        this.b = capacityLimitDialogData;
        this.c = activity;
        this.d = fVar;
    }

    @Override // ou.f.b
    public final void a(int i, @NotNull ou.f.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1666481663")) {
            iSurgeon.surgeon$dispatch("1666481663", new Object[]{this, Integer.valueOf(i), aVar});
            return;
        }
        wu.d.a.i("capacityExceeded_Enter", "Page_Cart", "a1z65.cart.Page_Cart_capacityExceeded_Enter", this.a);
        CapacityLimitDialogData capacityLimitDialogData = this.b;
        if (!TextUtils.isEmpty(capacityLimitDialogData.actionUrl)) {
            Nav.d(this.c).z(capacityLimitDialogData.actionUrl);
        }
        this.d.c();
    }
}
