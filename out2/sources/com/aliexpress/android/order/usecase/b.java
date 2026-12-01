package com.aliexpress.android.order.usecase;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.AsacHolder;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.service.task.task.BusinessResult;
import ec.g;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/aliexpress/android/order/usecase/b$a", "Lva0/a;", "Lcom/alibaba/fastjson/JSONObject;", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class a extends va0.a<JSONObject> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super("mtop.ae.ump.display.strategy.assgin", "mtop.ae.ump.display.strategy.assgin", "1.0", NetType.POST);
            this.a = str;
        }

        @NotNull
        public final g getExtraHeaders() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-102701238")) {
                return (g) iSurgeon.surgeon$dispatch("-102701238", new Object[]{this});
            }
            String str = this.a;
            if (str == null || str.length() == 0) {
                g extraHeaders = super/*com.alibaba.aliexpress.gundam.ocean.netscene.e*/.getExtraHeaders();
                i.e(extraHeaders, "super.getExtraHeaders()");
                return extraHeaders;
            }
            g gVarC = new g.a().a(AsacHolder.ASAC, str).c();
            i.e(gVarC, "Builder().add(\"asac\", asac).build()");
            return gVarC;
        }
    }

    public static void a(p pVar, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-484206472")) {
            iSurgeon.surgeon$dispatch("-484206472", new Object[]{pVar, businessResult});
            return;
        }
        Object data = businessResult != null ? businessResult.getData() : null;
        JSONObject jSONObject = data instanceof JSONObject ? (JSONObject) data : null;
        if (businessResult == null || !businessResult.isSuccessful() || jSONObject == null) {
            pVar.invoke(Boolean.FALSE, (Object) null);
            return;
        }
        Boolean bool = jSONObject.getBoolean("resultFlag");
        Boolean bool2 = Boolean.TRUE;
        if (i.a(bool, bool2)) {
            pVar.invoke(bool2, (Object) null);
        } else {
            pVar.invoke(Boolean.FALSE, jSONObject.getString("resultMSG"));
        }
    }

    public final void b(@Nullable JSONObject jSONObject, @NotNull p<? super Boolean, ? super String, l> pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1104325768")) {
            iSurgeon.surgeon$dispatch("-1104325768", new Object[]{this, jSONObject, pVar});
            return;
        }
        String string = jSONObject != null ? jSONObject.getString("bizExtension") : null;
        if (string == null || string.length() == 0) {
            return;
        }
        String string2 = jSONObject.getString(AsacHolder.ASAC);
        a aVar = new a(string2);
        aVar.putRequest("bizExtension", string);
        if (string2 != null && string2.length() != 0) {
            aVar.putRequest(AsacHolder.ASAC, string2);
        }
        hc.f.e(600001).k(aVar).h(new com.aliexpress.android.order.usecase.a(pVar), true).f().u();
    }
}
