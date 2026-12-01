package com.aliexpress.w.library.page.home.component.action;

import androidx.lifecycle.d0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.AbilitySpanImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kv1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\n\u001a\u00020\u0007\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000\"\u0006\b\u0001\u0010\u0002\u0018\u0001\"\u0006\b\u0002\u0010\u0003\u0018\u00012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00028\u0001 \u0005*\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00040\u0004H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lcom/aliexpress/w/library/page/home/component/action/a;", "A", "IN", "OUT", "Lcom/alibaba/arch/lifecycle/b;", "kotlin.jvm.PlatformType", "event", "Lkotlin/l;", AbilitySpanImpl.INVOKE, "(Lcom/alibaba/arch/lifecycle/b;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nActions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Actions.kt\ncom/aliexpress/w/library/page/home/component/action/ActionsKt$mergeEvent$4$1$1$1\n*L\n1#1,97:1\n*E\n"})
public final class ActionsKt$mergeEvent$4$1$1$1 extends Lambda implements l<com.alibaba.arch.lifecycle.b<Object>, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ d0<com.alibaba.arch.lifecycle.b<Object>> $this_apply;
    final /* synthetic */ l<Object, Object> $transformer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionsKt$mergeEvent$4$1$1$1(d0<com.alibaba.arch.lifecycle.b<Object>> d0Var, l<Object, Object> lVar) {
        super(1);
        this.$this_apply = d0Var;
        this.$transformer = lVar;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((com.alibaba.arch.lifecycle.b<Object>) obj);
        return kotlin.l.a;
    }

    public final void invoke(com.alibaba.arch.lifecycle.b<Object> bVar) {
        Object objA;
        Object objInvoke;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1367395863")) {
            iSurgeon.surgeon$dispatch("-1367395863", new Object[]{this, bVar});
            return;
        }
        d0<com.alibaba.arch.lifecycle.b<Object>> d0Var = this.$this_apply;
        com.alibaba.arch.lifecycle.b bVar2 = null;
        if (bVar != null && (objA = bVar.a()) != null && (objInvoke = this.$transformer.invoke(objA)) != null) {
            bVar2 = new com.alibaba.arch.lifecycle.b(objInvoke);
        }
        d0Var.m(bVar2);
    }
}
