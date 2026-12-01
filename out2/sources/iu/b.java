package iu;

import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamErrorResponse;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamFinishResponse;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamResponse;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.repo.requestqueue.CartRequestQueueManager$asyncWithItem$10;
import com.aliexpress.android.aeaicart.repo.requestqueue.CartRequestQueueManager$asyncWithItem$8;
import com.aliexpress.android.aeaicart.repo.requestqueue.CartRequestQueueManager$asyncWithItem$9;
import com.taobao.tao.stream.MtopBaseStreamEvent;
import com.taobao.tao.stream.MtopStreamErrorEvent;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements nc.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ CartRequestQueueManager$asyncWithItem$8 a;
    public final /* synthetic */ CartRequestQueueManager$asyncWithItem$9 b;
    public final /* synthetic */ CartRequestQueueManager$asyncWithItem$10 c;

    public b(CartRequestQueueManager$asyncWithItem$8 cartRequestQueueManager$asyncWithItem$8, CartRequestQueueManager$asyncWithItem$9 cartRequestQueueManager$asyncWithItem$9, CartRequestQueueManager$asyncWithItem$10 cartRequestQueueManager$asyncWithItem$10) {
        this.a = cartRequestQueueManager$asyncWithItem$8;
        this.b = cartRequestQueueManager$asyncWithItem$9;
        this.c = cartRequestQueueManager$asyncWithItem$10;
    }

    public final void onError(@NotNull GdmMtopStreamErrorResponse gdmMtopStreamErrorResponse) {
        String localizedMessage;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "864185741")) {
            iSurgeon.surgeon$dispatch("864185741", new Object[]{this, gdmMtopStreamErrorResponse});
            return;
        }
        kotlin.jvm.internal.i.f(gdmMtopStreamErrorResponse, "resp");
        MtopStreamErrorEvent mtopStreamErrorEvent = gdmMtopStreamErrorResponse.event;
        if (mtopStreamErrorEvent == null || (localizedMessage = ((MtopBaseStreamEvent) mtopStreamErrorEvent).retMsg) == null) {
            Exception exc = gdmMtopStreamErrorResponse.exception;
            localizedMessage = exc != null ? exc.getLocalizedMessage() : null;
            if (localizedMessage == null) {
                localizedMessage = "CartRequest stream error";
            }
        }
        invoke(new Exception(localizedMessage));
    }

    public final void onFinish(@NotNull GdmMtopStreamFinishResponse gdmMtopStreamFinishResponse) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "817019987")) {
            iSurgeon.surgeon$dispatch("817019987", new Object[]{this, gdmMtopStreamFinishResponse});
            return;
        }
        JSONObject jSONObject = new JSONObject();
        ec.l lVar = gdmMtopStreamFinishResponse.statisticData;
        invoke(jSONObject, d.a(lVar != null ? lVar.n : null));
    }

    public final void onReceiveData(@NotNull GdmMtopStreamResponse gdmMtopStreamResponse) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1444143596")) {
            iSurgeon.surgeon$dispatch("-1444143596", new Object[]{this, gdmMtopStreamResponse});
            return;
        }
        JSONObject jSONObject = gdmMtopStreamResponse.jsonObject;
        if (!gdmMtopStreamResponse.isSuccess || jSONObject == null) {
            return;
        }
        ec.l lVar = gdmMtopStreamResponse.statisticData;
        invoke(jSONObject, d.a(lVar != null ? lVar.n : null));
    }
}
