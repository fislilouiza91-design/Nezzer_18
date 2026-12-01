package com.alibaba.global.payment.ui.viewmodel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class s implements UltronParser.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
    @Nullable
    public final hk.a b(@NotNull IDMComponent iDMComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2008202638")) {
            return (hk.a) iSurgeon.surgeon$dispatch("-2008202638", new Object[]{this, iDMComponent});
        }
        kotlin.jvm.internal.i.f(iDMComponent, "component");
        if (!com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "sdkTokenCollect")) {
            return null;
        }
        o0 o0Var = new o0(iDMComponent);
        JSONObject fields = iDMComponent.getFields();
        Boolean bool = fields != null ? fields.getBoolean("needPasswordChallenge") : null;
        o0Var.b1(bool != null ? bool.booleanValue() : true);
        return o0Var;
    }
}
