package com.aliexpress.module.global.payment.wallet.widget;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.AbilitySpanImpl;
import java.text.SimpleDateFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/text/SimpleDateFormat;", AbilitySpanImpl.INVOKE}, k = 3, mv = {1, 8, 0}, xi = 48)
public final class Age18Validator$formatter$2 extends Lambda implements kv1.a<SimpleDateFormat> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ b this$0;

    public Age18Validator$formatter$2(b bVar) {
        super(0);
    }

    @Override // kv1.a
    @NotNull
    public final SimpleDateFormat invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "499497410")) {
            return (SimpleDateFormat) iSurgeon.surgeon$dispatch("499497410", new Object[]{this});
        }
        throw null;
    }
}
