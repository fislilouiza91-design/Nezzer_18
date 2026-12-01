package w50;

import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamErrorResponse;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamFinishResponse;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamResponse;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$startRequest$1;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$startRequest$2;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$startRequest$3;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements nc.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ e a;
    public final /* synthetic */ AIProductDetailViewModel$startRequest$1 b;
    public final /* synthetic */ AIProductDetailViewModel$startRequest$2 c;
    public final /* synthetic */ AIProductDetailViewModel$startRequest$3 d;

    public d(e eVar, AIProductDetailViewModel$startRequest$1 aIProductDetailViewModel$startRequest$1, AIProductDetailViewModel$startRequest$2 aIProductDetailViewModel$startRequest$2, AIProductDetailViewModel$startRequest$3 aIProductDetailViewModel$startRequest$3) {
        this.a = eVar;
        this.b = aIProductDetailViewModel$startRequest$1;
        this.c = aIProductDetailViewModel$startRequest$2;
        this.d = aIProductDetailViewModel$startRequest$3;
    }

    public final void onError(@NotNull GdmMtopStreamErrorResponse gdmMtopStreamErrorResponse) {
        String message;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "873130065")) {
            iSurgeon.surgeon$dispatch("873130065", new Object[]{this, gdmMtopStreamErrorResponse});
            return;
        }
        kotlin.jvm.internal.i.f(gdmMtopStreamErrorResponse, "response");
        Objects.toString(gdmMtopStreamErrorResponse.exception);
        Exception exc = gdmMtopStreamErrorResponse.exception;
        if (exc == null || (message = exc.getMessage()) == null) {
            message = "Stream request failed";
        }
        invoke(new y50.j.b(message, gdmMtopStreamErrorResponse.exception));
    }

    public final void onFinish(@NotNull GdmMtopStreamFinishResponse gdmMtopStreamFinishResponse) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "822580759")) {
            iSurgeon.surgeon$dispatch("822580759", new Object[]{this, gdmMtopStreamFinishResponse});
        } else {
            invoke();
        }
    }

    public final void onReceiveData(@NotNull GdmMtopStreamResponse gdmMtopStreamResponse) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1166869552")) {
            iSurgeon.surgeon$dispatch("-1166869552", new Object[]{this, gdmMtopStreamResponse});
        } else {
            e.c(this.a, gdmMtopStreamResponse, this.b, this.c);
        }
    }
}
