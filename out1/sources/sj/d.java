package sj;

import com.alibaba.global.payment.sdk.pojo.AliPayResultInfo;
import com.alibaba.global.payment.sdk.pojo.AlipayCardBinQueryResult;
import com.alibaba.global.payment.ui.viewmodel.PaymentAddCardViewModel$queryCardBin$1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.utils.UnifyLog;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PaymentAddCardViewModel$queryCardBin$1 f15907a;

    public d(PaymentAddCardViewModel$queryCardBin$1 paymentAddCardViewModel$queryCardBin$1) {
        this.f15907a = paymentAddCardViewModel$queryCardBin$1;
    }

    public final void a(@Nullable AlipayCardBinQueryResult alipayCardBinQueryResult) {
        AlipayCardBinQueryResult.ResponsePart responsePart;
        AlipayCardBinQueryResult.BodyPart bodyPart;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "26945620")) {
            iSurgeon.surgeon$dispatch("26945620", new Object[]{this, alipayCardBinQueryResult});
            return;
        }
        UnifyLog.e("PaymentHelper", new String[]{"executeImpl: onQueryFail: "});
        AliPayResultInfo aliPayResultInfo = (alipayCardBinQueryResult == null || (responsePart = alipayCardBinQueryResult.response) == null || (bodyPart = responsePart.body) == null) ? null : bodyPart.resultInfo;
        PaymentAddCardViewModel$queryCardBin$1 paymentAddCardViewModel$queryCardBin$1 = this.f15907a;
        if (aliPayResultInfo != null) {
            paymentAddCardViewModel$queryCardBin$1.invoke(Boolean.FALSE, alipayCardBinQueryResult.response.body, "executeImpl: onQueryFail: result");
        } else {
            c.f15901a.c(paymentAddCardViewModel$queryCardBin$1, "executeImpl: onQueryFail: null");
        }
    }

    public final void b(@Nullable AlipayCardBinQueryResult alipayCardBinQueryResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-936730113")) {
            iSurgeon.surgeon$dispatch("-936730113", new Object[]{this, alipayCardBinQueryResult});
            return;
        }
        UnifyLog.e("PaymentHelper", new String[]{"executeImpl: onQuerySuccess: "});
        AlipayCardBinQueryResult.ResponsePart responsePart = alipayCardBinQueryResult != null ? alipayCardBinQueryResult.response : null;
        PaymentAddCardViewModel$queryCardBin$1 paymentAddCardViewModel$queryCardBin$1 = this.f15907a;
        if (responsePart == null || alipayCardBinQueryResult.response.body == null) {
            c.f15901a.c(paymentAddCardViewModel$queryCardBin$1, "executeImpl: onQuerySuccess, but logic failed use local result");
        } else {
            UnifyLog.e("PaymentHelper", new String[]{"executeImpl: onQuerySuccess: use ALiPay Response"});
            paymentAddCardViewModel$queryCardBin$1.invoke(Boolean.TRUE, alipayCardBinQueryResult.response.body, (Object) null);
        }
    }
}
