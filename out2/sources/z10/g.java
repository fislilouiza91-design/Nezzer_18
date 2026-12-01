package z10;

import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamErrorResponse;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamFinishResponse;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamResponse;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.taobao.tao.stream.MtopStreamResponse;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements nc.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ l.c a;

    public g(l.c cVar) {
        this.a = cVar;
    }

    public final void onError(@NotNull GdmMtopStreamErrorResponse gdmMtopStreamErrorResponse) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "265618027")) {
            iSurgeon.surgeon$dispatch("265618027", new Object[]{this, gdmMtopStreamErrorResponse});
        } else {
            kotlin.jvm.internal.i.f(gdmMtopStreamErrorResponse, "response");
            this.a.b(e.a.d(gdmMtopStreamErrorResponse));
        }
    }

    public final void onFinish(@NotNull GdmMtopStreamFinishResponse gdmMtopStreamFinishResponse) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1119064497")) {
            iSurgeon.surgeon$dispatch("1119064497", new Object[]{this, gdmMtopStreamFinishResponse});
        } else {
            this.a.onCompleted();
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0068  */
    public final void onReceiveData(@NotNull GdmMtopStreamResponse gdmMtopStreamResponse) {
        ec.l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1475093750")) {
            iSurgeon.surgeon$dispatch("1475093750", new Object[]{this, gdmMtopStreamResponse});
            return;
        }
        boolean z = gdmMtopStreamResponse.isSuccess;
        l.c cVar = this.a;
        String str = null;
        if (!z) {
            cVar.b(new b(-1, "stream response not success", null, null));
            return;
        }
        JSONObject object = gdmMtopStreamResponse.jsonObject;
        if (object == null) {
            MtopStreamResponse mtopStreamResponse = gdmMtopStreamResponse.response;
            if ((mtopStreamResponse != null ? mtopStreamResponse.bytedata : null) != null) {
                byte[] bArr = mtopStreamResponse.bytedata;
                kotlin.jvm.internal.i.e(bArr, "response.response.bytedata");
                object = JSON.parseObject(new String(bArr, kotlin.text.d.b));
            } else {
                object = null;
            }
        }
        MtopStreamResponse mtopStreamResponse2 = gdmMtopStreamResponse.response;
        String str2 = mtopStreamResponse2 != null ? mtopStreamResponse2.currentId : null;
        try {
            lVar = gdmMtopStreamResponse.statisticData;
        } catch (Exception unused) {
            lVar = null;
        }
        String str3 = InitSecurityBridge.BLANK_STRING;
        if (lVar != null) {
            try {
                str = lVar.n;
                if (str != null) {
                    str3 = str;
                }
            } catch (Exception unused2) {
            }
        } else if (str != null) {
            str3 = str;
        }
        if (object != null) {
            cVar.a(str2, object, str3, lVar);
        }
    }
}
