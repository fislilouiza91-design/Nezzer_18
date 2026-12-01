package com.aliexpress.android.order.viewmodel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.order.viewmodel.OrderDetailViewModel$loadOrderDetail$1", f = "OrderDetailViewModel.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, s = {})
public final class OrderDetailViewModel$loadOrderDetail$1 extends SuspendLambda implements kv1.p<kotlinx.coroutines.e0, kotlin.coroutines.e<? super kotlin.l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ String $tradeOrderId;
    int label;
    final /* synthetic */ o this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderDetailViewModel$loadOrderDetail$1(o oVar, String str, kotlin.coroutines.e<? super OrderDetailViewModel$loadOrderDetail$1> eVar) {
        super(2, eVar);
        this.this$0 = oVar;
        this.$tradeOrderId = str;
    }

    @NotNull
    public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "772745425") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("772745425", new Object[]{this, obj, eVar}) : new OrderDetailViewModel$loadOrderDetail$1(this.this$0, this.$tradeOrderId, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1897754571")) {
            return iSurgeon.surgeon$dispatch("-1897754571", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            kotlin.g.b(obj);
            this.this$0.getClass();
            throw null;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.g.b(obj);
        x70.i iVar = (x70.i) obj;
        if (iVar instanceof x70.i.b) {
            this.this$0.getClass();
            kotlin.jvm.internal.i.f((JSONObject) ((x70.i.b) iVar).a(), AHEWrapperView.DATA);
            throw null;
        }
        if (!(iVar instanceof x70.i.a)) {
            return kotlin.l.a;
        }
        this.this$0.getClass();
        ((x70.i.a) iVar).a().getMessage();
        throw null;
    }

    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.e0 e0Var, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "576516484") ? iSurgeon.surgeon$dispatch("576516484", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(kotlin.l.a);
    }
}
