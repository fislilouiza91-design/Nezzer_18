package com.alibaba.global.verifysdk;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.base.InitData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lcom/alibaba/global/verifysdk/base/InitData;", "kotlin.jvm.PlatformType", "it", "Lcom/alibaba/fastjson/JSONObject;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
public final class VerifyEntryViewModel$refresh$2 extends Lambda implements l<JSONObject, InitData> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final VerifyEntryViewModel$refresh$2 INSTANCE = new VerifyEntryViewModel$refresh$2();

    public VerifyEntryViewModel$refresh$2() {
        super(1);
    }

    public final InitData invoke(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1032313351")) {
            return (InitData) iSurgeon.surgeon$dispatch("-1032313351", new Object[]{this, jSONObject});
        }
        i.f(jSONObject, "it");
        return (InitData) jSONObject.toJavaObject(InitData.class);
    }
}
