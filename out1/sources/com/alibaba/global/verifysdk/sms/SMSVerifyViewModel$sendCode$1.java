package com.alibaba.global.verifysdk.sms;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.base.SubmitResp;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lcom/alibaba/global/verifysdk/base/SubmitResp;", "kotlin.jvm.PlatformType", "it", "Lcom/alibaba/fastjson/JSONObject;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
public final class SMSVerifyViewModel$sendCode$1 extends Lambda implements kv1.l<JSONObject, SubmitResp> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final SMSVerifyViewModel$sendCode$1 INSTANCE = new SMSVerifyViewModel$sendCode$1();

    public SMSVerifyViewModel$sendCode$1() {
        super(1);
    }

    public final SubmitResp invoke(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1886746226")) {
            return (SubmitResp) iSurgeon.surgeon$dispatch("-1886746226", new Object[]{this, jSONObject});
        }
        kotlin.jvm.internal.i.f(jSONObject, "it");
        return (SubmitResp) jSONObject.toJavaObject(SubmitResp.class);
    }
}
