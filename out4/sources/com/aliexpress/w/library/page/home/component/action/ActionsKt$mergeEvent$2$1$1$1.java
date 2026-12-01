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
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u0006\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000\"\u0006\b\u0001\u0010\u0002\u0018\u00012\u001a\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00028\u0001 \u0004*\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/aliexpress/w/library/page/home/component/action/a;", "A", "D", "Lcom/alibaba/arch/lifecycle/b;", "kotlin.jvm.PlatformType", "evt", "Lkotlin/l;", AbilitySpanImpl.INVOKE, "(Lcom/alibaba/arch/lifecycle/b;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nActions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Actions.kt\ncom/aliexpress/w/library/page/home/component/action/ActionsKt$mergeEvent$2$1$1$1\n*L\n1#1,97:1\n*E\n"})
public final class ActionsKt$mergeEvent$2$1$1$1 extends Lambda implements l<com.alibaba.arch.lifecycle.b<Object>, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ d0<com.alibaba.arch.lifecycle.b<Object>> $this_apply;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionsKt$mergeEvent$2$1$1$1(d0<com.alibaba.arch.lifecycle.b<Object>> d0Var) {
        super(1);
        this.$this_apply = d0Var;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((com.alibaba.arch.lifecycle.b<Object>) obj);
        return kotlin.l.a;
    }

    public final void invoke(com.alibaba.arch.lifecycle.b<Object> bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1389231403")) {
            iSurgeon.surgeon$dispatch("1389231403", new Object[]{this, bVar});
        } else {
            this.$this_apply.m(bVar);
        }
    }
}
