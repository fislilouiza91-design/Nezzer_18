package com.alibaba.global.payment.ui.viewmodel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g0 implements UltronParser.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
    @Nullable
    public final hk.a b(@NotNull IDMComponent iDMComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-799737167")) {
            return (hk.a) iSurgeon.surgeon$dispatch("-799737167", new Object[]{this, iDMComponent});
        }
        kotlin.jvm.internal.i.f(iDMComponent, "component");
        if (!com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$radioItem")) {
            return null;
        }
        JSONObject fields = iDMComponent.getFields();
        kotlin.jvm.internal.i.e(fields, "jsonObject");
        return new PaymentRadioItemViewModel(fields, iDMComponent);
    }
}
