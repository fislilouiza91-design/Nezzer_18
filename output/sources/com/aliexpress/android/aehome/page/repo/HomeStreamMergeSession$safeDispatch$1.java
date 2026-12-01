package com.aliexpress.android.aehome.page.repo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.AbilitySpanImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", AbilitySpanImpl.INVOKE}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class HomeStreamMergeSession$safeDispatch$1 extends Lambda implements kv1.a<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ Throwable $t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeStreamMergeSession$safeDispatch$1(Throwable th2) {
        super(0);
        this.$t = th2;
    }

    @Override // kv1.a
    @NotNull
    public final String invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1944689067")) {
            return (String) iSurgeon.surgeon$dispatch("-1944689067", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("[StreamMerge] subscriber threw: ");
        sb2.append(this.$t.getClass().getSimpleName());
        sb2.append(": ");
        return i.a.a(this.$t, sb2);
    }
}
