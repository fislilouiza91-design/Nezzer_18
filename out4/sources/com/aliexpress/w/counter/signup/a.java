package com.aliexpress.w.counter.signup;

import com.alibaba.global.payment.sdk.floorcontainer.UltronParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements UltronParser.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ zd1.b a;

    public a(zd1.b bVar) {
        this.a = bVar;
    }

    @Nullable
    public final hk.a b(@NotNull IDMComponent iDMComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1247047335")) {
            return (hk.a) iSurgeon.surgeon$dispatch("-1247047335", new Object[]{this, iDMComponent});
        }
        i.f(iDMComponent, "component");
        zd1.a aVarB = this.a.b(iDMComponent);
        if ((aVarB == null ? null : aVarB) != null) {
            aVarB.P0();
        }
        return aVarB;
    }
}
