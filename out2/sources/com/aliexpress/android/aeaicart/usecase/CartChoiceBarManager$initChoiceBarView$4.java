package com.aliexpress.android.aeaicart.usecase;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/l;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class CartChoiceBarManager$initChoiceBarView$4 extends Lambda implements kv1.a<kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ CartChoiceBarManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartChoiceBarManager$initChoiceBarView$4(CartChoiceBarManager cartChoiceBarManager) {
        super(0);
        this.this$0 = cartChoiceBarManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
    public static final void m133invoke$lambda0(CartChoiceBarManager cartChoiceBarManager) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "271179985")) {
            iSurgeon.surgeon$dispatch("271179985", new Object[]{cartChoiceBarManager});
            return;
        }
        kotlin.jvm.internal.i.f(cartChoiceBarManager, "this$0");
        CartChoiceBarManager.a aVar = CartChoiceBarManager.v;
        cartChoiceBarManager.m();
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m134invoke();
        return kotlin.l.a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m134invoke() {
        ConstraintLayout constraintLayout;
        int i = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-509208557")) {
            iSurgeon.surgeon$dispatch("-509208557", new Object[]{this});
            return;
        }
        CartChoiceBarManager cartChoiceBarManager = this.this$0;
        if (cartChoiceBarManager.q || (constraintLayout = cartChoiceBarManager.d) == null) {
            return;
        }
        constraintLayout.postDelayed(new com.aliexpress.adc.utils.t(cartChoiceBarManager, i), 100L);
    }
}
