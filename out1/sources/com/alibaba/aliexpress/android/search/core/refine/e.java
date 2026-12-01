package com.alibaba.aliexpress.android.search.core.refine;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/refine/e;", "Lva0/a;", CodeInputView.EMPTY_TEXT, "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class e extends va0.a<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final Object parseResponse(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-559303477")) {
            return (String) iSurgeon.surgeon$dispatch("-559303477", new Object[]{this, str});
        }
        i.f(str, "response");
        return str;
    }
}
