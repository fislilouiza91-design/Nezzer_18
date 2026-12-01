package sj;

import com.alibaba.global.payment.sdk.pojo.AliPayResultInfo;
import com.alibaba.global.payment.sdk.pojo.AlipayCardBinQueryResult;
import com.alibaba.global.payment.sdk.util.m;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.utils.UnifyLog;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements ek.b<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f15908a;

    public e(d dVar) {
        this.f15908a = dVar;
    }

    @Override // ek.b
    public final void a(@Nullable ek.a<String> aVar) {
        AlipayCardBinQueryResult.ResponsePart responsePart;
        AlipayCardBinQueryResult.BodyPart bodyPart;
        AliPayResultInfo aliPayResultInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2102678286")) {
            iSurgeon.surgeon$dispatch("2102678286", new Object[]{this, aVar});
            return;
        }
        String str = aVar.get();
        d dVar = this.f15908a;
        AlipayCardBinQueryResult alipayCardBinQueryResult = null;
        if (str == null || aVar.get() == null) {
            UnifyLog.e("PaymentHelper", new String[]{"queryCardBinInfoFromAlipay failed: result is null or not string"});
            dVar.a(null);
            return;
        }
        String str2 = aVar.get();
        try {
            alipayCardBinQueryResult = (AlipayCardBinQueryResult) m.a(AlipayCardBinQueryResult.class, str2);
        } catch (Throwable th2) {
            th2.printStackTrace();
            UnifyLog.e("PaymentHelper", new String[]{i.a.a(th2, new StringBuilder("queryCardBinInfoFromAlipay json2pojo resultStr exception, errMsg:"))});
        }
        if (alipayCardBinQueryResult != null && (responsePart = alipayCardBinQueryResult.response) != null && (bodyPart = responsePart.body) != null && (aliPayResultInfo = bodyPart.resultInfo) != null && aliPayResultInfo.isSuccess()) {
            dVar.b(alipayCardBinQueryResult);
        } else {
            UnifyLog.e("PaymentHelper", new String[]{android.taobao.windvane.embed.a.c("queryCardBinInfoFromAlipay logic not success resultStr:", str2)});
            dVar.a(alipayCardBinQueryResult);
        }
    }

    @Override // ek.b
    public final void b(@Nullable ek.a<String> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2052988335")) {
            iSurgeon.surgeon$dispatch("-2052988335", new Object[]{this, aVar});
        }
    }
}
