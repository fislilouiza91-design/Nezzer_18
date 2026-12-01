package com.alibaba.global.verifysdk.card;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.base.SubmitResp;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lcom/alibaba/global/verifysdk/base/SubmitResp;", "kotlin.jvm.PlatformType", "it", "Lcom/alibaba/fastjson/JSONObject;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardViewModel.kt\ncom/alibaba/global/verifysdk/card/CardViewModel$handleConfirm$4\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1#2:101\n*E\n"})
public final class CardViewModel$handleConfirm$4 extends Lambda implements kv1.l<JSONObject, SubmitResp> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final CardViewModel$handleConfirm$4 INSTANCE = new CardViewModel$handleConfirm$4();

    public CardViewModel$handleConfirm$4() {
        super(1);
    }

    public final SubmitResp invoke(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "662098049")) {
            return (SubmitResp) iSurgeon.surgeon$dispatch("662098049", new Object[]{this, jSONObject});
        }
        kotlin.jvm.internal.i.f(jSONObject, "it");
        SubmitResp submitResp = (SubmitResp) jSONObject.toJavaObject(SubmitResp.class);
        submitResp.setOriginalObj(jSONObject);
        return submitResp;
    }
}
