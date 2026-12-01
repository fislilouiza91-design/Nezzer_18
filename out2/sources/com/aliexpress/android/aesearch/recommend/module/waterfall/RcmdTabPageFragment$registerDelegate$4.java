package com.aliexpress.android.aesearch.recommend.module.waterfall;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kv1.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class RcmdTabPageFragment$registerDelegate$4 extends FunctionReferenceImpl implements p<JSONObject, l<? super Boolean, ? extends kotlin.l>, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public RcmdTabPageFragment$registerDelegate$4(Object obj) {
        super(2, obj, RcmdTabPageFragment.class, "showCompliancePopup", "showCompliancePopup(Lcom/alibaba/fastjson/JSONObject;Lkotlin/jvm/functions/Function1;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((JSONObject) obj, (l<? super Boolean, kotlin.l>) obj2);
        return kotlin.l.a;
    }

    public final void invoke(@NotNull JSONObject jSONObject, @NotNull l<? super Boolean, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1128334642")) {
            iSurgeon.surgeon$dispatch("1128334642", new Object[]{this, jSONObject, lVar});
            return;
        }
        kotlin.jvm.internal.i.f(jSONObject, "p0");
        kotlin.jvm.internal.i.f(lVar, "p1");
        RcmdTabPageFragment.T2((RcmdTabPageFragment) ((CallableReference) this).receiver, jSONObject, lVar);
    }
}
