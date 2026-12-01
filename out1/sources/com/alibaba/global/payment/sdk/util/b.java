package com.alibaba.global.payment.sdk.util;

import android.text.TextUtils;
import com.alibaba.global.payment.sdk.pojo.AliPayResultInfo;
import com.alibaba.global.payment.sdk.pojo.AlipayCacheCardTokenResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.utils.UnifyLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements ek.b<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ sj.c.b f11156a;

    public b(sj.c.b bVar) {
        this.f11156a = bVar;
    }

    @Override // ek.b
    public final void a(ek.a<String> aVar) {
        AlipayCacheCardTokenResult alipayCacheCardTokenResult;
        AlipayCacheCardTokenResult.ResponsePart responsePart;
        AlipayCacheCardTokenResult.BodyPart bodyPart;
        AliPayResultInfo aliPayResultInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1889915410")) {
            iSurgeon.surgeon$dispatch("1889915410", new Object[]{this, aVar});
            return;
        }
        String str = aVar.get();
        sj.c.b bVar = this.f11156a;
        if (str == null || !(aVar.get() instanceof String)) {
            UnifyLog.e("AlipayRequestUtils", new String[]{"exchangeCardToken onFutureDone future.get is null or not string, exception"});
            bVar.a("exchangeCardToken onFutureDone future.get is null or not string, exception");
            return;
        }
        String str2 = aVar.get();
        try {
            alipayCacheCardTokenResult = (AlipayCacheCardTokenResult) m.a(AlipayCacheCardTokenResult.class, str2);
        } catch (Exception e10) {
            UnifyLog.e("AlipayRequestUtils", new String[]{ah1.d.a(e10, jc.a.a("exchangeCardToken json2pojo exception:", e10))});
            bVar.a("exchangeCardToken json2pojo exception");
            alipayCacheCardTokenResult = null;
        }
        if (alipayCacheCardTokenResult != null && (responsePart = alipayCacheCardTokenResult.response) != null && (bodyPart = responsePart.body) != null && !TextUtils.isEmpty(bodyPart.temporaryCardToken) && (aliPayResultInfo = alipayCacheCardTokenResult.response.body.resultInfo) != null && aliPayResultInfo.isSuccess()) {
            bVar.b(alipayCacheCardTokenResult.response.body.temporaryCardToken);
            return;
        }
        UnifyLog.e("AlipayRequestUtils", new String[]{android.taobao.windvane.embed.a.c("exchangeCardToken logic failed resultStr:", str2)});
        bVar.a("exchangeCardToken logic failed resultStr:" + str2);
    }

    @Override // ek.b
    public final void b(ek.a<String> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-58702899")) {
            iSurgeon.surgeon$dispatch("-58702899", new Object[]{this, aVar});
        }
    }
}
