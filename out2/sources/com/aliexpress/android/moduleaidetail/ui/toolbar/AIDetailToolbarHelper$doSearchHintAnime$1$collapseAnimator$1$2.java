package com.aliexpress.android.moduleaidetail.ui.toolbar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/l;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class AIDetailToolbarHelper$doSearchHintAnime$1$collapseAnimator$1$2 extends Lambda implements kv1.a<l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ kv1.a<l> $resetView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIDetailToolbarHelper$doSearchHintAnime$1$collapseAnimator$1$2(kv1.a<l> aVar) {
        super(0);
        this.$resetView = aVar;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m764invoke();
        return l.a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m764invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1906733722")) {
            iSurgeon.surgeon$dispatch("1906733722", new Object[]{this});
        } else {
            this.$resetView.invoke();
        }
    }
}
