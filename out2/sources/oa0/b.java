package oa0;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qj0.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final String a;

    public static final class a implements b61.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ sb0.c a;

        public a(sb0.c cVar) {
            this.a = cVar;
        }

        public final void onBusinessResult(BusinessResult businessResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1494483001")) {
                iSurgeon.surgeon$dispatch("1494483001", new Object[]{this, businessResult});
                return;
            }
            sb0.c cVar = this.a;
            if (cVar != null) {
                i.e(businessResult, "result");
                Object data = businessResult.getData();
                if (!(data instanceof JSONObject)) {
                    data = null;
                }
                cVar.a((JSONObject) data);
            }
        }
    }

    public b() {
        String strB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-143084805")) {
            strB = (String) iSurgeon.surgeon$dispatch("-143084805", new Object[]{this});
        } else {
            strB = ne.a.b(com.aidc.immortal.a.a);
            i.e(strB, "WdmDeviceIdUtils.getUuid…tionContext.getContext())");
            this.a = strB;
        }
        this.a = strB;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-350761368") ? (String) iSurgeon.surgeon$dispatch("-350761368", new Object[]{this}) : "AppHybridPage";
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "115156871") ? (String) iSurgeon.surgeon$dispatch("115156871", new Object[]{this}) : this.a;
    }

    public final void c(@Nullable sb0.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1048039536")) {
            iSurgeon.surgeon$dispatch("-1048039536", new Object[]{this, cVar});
            return;
        }
        bk0.a aVar = new bk0.a(this.a);
        aVar.putRequest("sceneId", a());
        aVar.asyncRequest(new a(cVar));
    }
}
