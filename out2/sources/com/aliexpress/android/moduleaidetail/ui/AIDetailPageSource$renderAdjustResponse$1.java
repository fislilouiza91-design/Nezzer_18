package com.aliexpress.android.moduleaidetail.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class AIDetailPageSource$renderAdjustResponse$1 extends FunctionReferenceImpl implements kv1.l<List<? extends jt.b>, List<? extends jt.b>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public AIDetailPageSource$renderAdjustResponse$1(Object obj) {
        super(1, obj, AIDetailPageSource.class, "interceptAdjustBodyList", "interceptAdjustBodyList(Ljava/util/List;)Ljava/util/List;", 0);
    }

    @NotNull
    public final List<jt.b> invoke(@NotNull List<? extends jt.b> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1935384255")) {
            return (List) iSurgeon.surgeon$dispatch("1935384255", new Object[]{this, list});
        }
        kotlin.jvm.internal.i.f(list, "p0");
        return AIDetailPageSource.M((AIDetailPageSource) ((CallableReference) this).receiver, list);
    }
}
