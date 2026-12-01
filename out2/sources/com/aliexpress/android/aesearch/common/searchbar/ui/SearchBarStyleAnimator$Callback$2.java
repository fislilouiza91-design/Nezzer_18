package com.aliexpress.android.aesearch.common.searchbar.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kv1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {InitSecurityBridge.BLANK_STRING, "it", "Lkotlin/l;", "invoke", "(I)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class SearchBarStyleAnimator$Callback$2 extends Lambda implements l<Integer, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final SearchBarStyleAnimator$Callback$2 INSTANCE = new SearchBarStyleAnimator$Callback$2();

    public SearchBarStyleAnimator$Callback$2() {
        super(1);
    }

    public final void invoke(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1367876455")) {
            iSurgeon.surgeon$dispatch("-1367876455", new Object[]{this, Integer.valueOf(i)});
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).intValue());
        return kotlin.l.a;
    }
}
