package com.aliexpress.android.placeorder.repo;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/placeorder/repo/f;", "Lva0/c;", "Lcom/alibaba/fastjson/JSONObject;", "<init>", "()V", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class f extends va0.c<JSONObject> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public f() {
        super("mtop.aliexpress.checkout.renderOrder", "mtop.aliexpress.checkout.renderOrder", "1.0", NetType.POST);
        b80.e eVar = b80.e.a;
        setStreamModeSocketTimeout(eVar.c(), eVar.f());
        setEnableThreadSwitchOpt(eVar.d());
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1632915127")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1632915127", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean isNeedAddMteeHeader() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1436751963")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1436751963", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @NotNull
    public final GdmOceanNetScene.MtopStreamCallbackThreadType mtopStreamCallbackThreadType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-137301770") ? (GdmOceanNetScene.MtopStreamCallbackThreadType) iSurgeon.surgeon$dispatch("-137301770", new Object[]{this}) : GdmOceanNetScene.MtopStreamCallbackThreadType.MAIN_THREAD;
    }
}
