package com.alibaba.global.payment.sdk.util;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements ek.b<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ sj.c.C0191c f11160a;

    public d(sj.c.C0191c c0191c) {
        this.f11160a = c0191c;
    }

    @Override // ek.b
    public final void a(ek.a<String> aVar) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1835522512")) {
            iSurgeon.surgeon$dispatch("1835522512", new Object[]{this, aVar});
            return;
        }
        String str = aVar.get();
        sj.c.C0191c c0191c = this.f11160a;
        if (str == null || !(aVar.get() instanceof String)) {
            ph.e.i("AlipayRequestUtils", "exchangeAghCardToken onFutureDone future.get is null or not string, exception");
            c0191c.a("exchangeAghCardToken onFutureDone future.get is null or not string, exception");
            return;
        }
        String str2 = aVar.get();
        try {
            string = JSON.parseObject(str2).getJSONObject("paymentMethodDetail").getJSONObject("card").getString("cardToken");
        } catch (Exception e10) {
            ph.e.i("AlipayRequestUtils", ah1.d.a(e10, jc.a.a("exchangeAghCardToken json2pojo exception:", e10)));
            string = null;
        }
        if (string != null) {
            c0191c.b(string);
            return;
        }
        ph.e.i("AlipayRequestUtils", android.taobao.windvane.embed.a.c("exchangeAghCardToken logic failed resultStr:", str2));
        c0191c.a("exchangeAghCardToken logic failed resultStr:" + str2);
    }

    @Override // ek.b
    public final void b(ek.a<String> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1744882737")) {
            iSurgeon.surgeon$dispatch("-1744882737", new Object[]{this, aVar});
        }
    }
}
