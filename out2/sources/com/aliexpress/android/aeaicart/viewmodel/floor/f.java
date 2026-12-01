package com.aliexpress.android.aeaicart.viewmodel.floor;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f extends com.aliexpress.android.aeaicart.viewmodel.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String f;
    public boolean g;
    public boolean h;

    @Override // com.aliexpress.android.aeaicart.viewmodel.a
    public final void Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1490471444")) {
            iSurgeon.surgeon$dispatch("-1490471444", new Object[]{this});
        } else {
            super.Y0();
            this.g = true;
        }
    }

    public final boolean b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1931323902") ? ((Boolean) iSurgeon.surgeon$dispatch("1931323902", new Object[]{this})).booleanValue() : this.h;
    }

    public final boolean c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "197979640") ? ((Boolean) iSurgeon.surgeon$dispatch("197979640", new Object[]{this})).booleanValue() : this.g;
    }

    @Nullable
    public final String d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "766816324") ? (String) iSurgeon.surgeon$dispatch("766816324", new Object[]{this}) : this.f;
    }

    public final void e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "979673230")) {
            iSurgeon.surgeon$dispatch("979673230", new Object[]{this, Boolean.TRUE});
        } else {
            this.h = true;
        }
    }

    public final void f1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "298719340")) {
            iSurgeon.surgeon$dispatch("298719340", new Object[]{this, Boolean.FALSE});
        } else {
            this.g = false;
        }
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    public final boolean isScrollable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "368560547")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("368560547", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.a, jt.b, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameItem(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "796650745")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("796650745", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        return (aVar instanceof IAncItemModel) && sameFloor((IAncItemModel) aVar);
    }
}
