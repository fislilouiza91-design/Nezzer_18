package com.alibaba.global.payment.sdk.viewmodel;

import androidx.p002lifecycle.d0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\n\u001a\u00020\u0007\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000\"\u0006\b\u0001\u0010\u0002\u0018\u0001\"\u0006\b\u0002\u0010\u0003\u0018\u00012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00028\u0001 \u0005*\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00040\u0004H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lcom/alibaba/global/payment/sdk/viewmodel/a;", "A", "IN", "OUT", "Lcom/alibaba/arch/lifecycle/b;", "kotlin.jvm.PlatformType", "event", "Lkotlin/l;", "invoke", "(Lcom/alibaba/arch/lifecycle/b;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nAction.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Action.kt\ncom/alibaba/global/payment/sdk/viewmodel/ActionKt$mergeEvent$6$1$1$1\n*L\n1#1,62:1\n*E\n"})
public final class ActionKt$mergeEvent$6$1$1$1 extends Lambda implements kv1.l<com.alibaba.arch.lifecycle.b<Object>, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ Object $outData;
    final /* synthetic */ d0<com.alibaba.arch.lifecycle.b<Object>> $this_apply;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionKt$mergeEvent$6$1$1$1(d0<com.alibaba.arch.lifecycle.b<Object>> d0Var, Object obj) {
        super(1);
        this.$this_apply = d0Var;
        this.$outData = obj;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((com.alibaba.arch.lifecycle.b<Object>) obj);
        return kotlin.l.a;
    }

    public final void invoke(com.alibaba.arch.lifecycle.b<Object> bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "265965104")) {
            iSurgeon.surgeon$dispatch("265965104", new Object[]{this, bVar});
        } else {
            this.$this_apply.m((bVar == null || bVar.a() == null) ? null : new com.alibaba.arch.lifecycle.b<>(this.$outData));
        }
    }
}
