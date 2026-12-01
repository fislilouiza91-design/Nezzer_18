package com.aliexpress.android.order.ui;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.viewmodel.OrderMergePaymentFloorViewModel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.order.ui.OrderDetailFragment$handleAsyncOperationEvent$1", f = "OrderDetailFragment.kt", i = {}, l = {272}, m = "invokeSuspend", n = {}, s = {})
public final class OrderDetailFragment$handleAsyncOperationEvent$1 extends SuspendLambda implements kv1.p<kotlinx.coroutines.e0, kotlin.coroutines.e<? super kotlin.l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ com.aliexpress.android.order.viewmodel.q.a $event;
    int label;
    final /* synthetic */ OrderDetailFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderDetailFragment$handleAsyncOperationEvent$1(com.aliexpress.android.order.viewmodel.q.a aVar, OrderDetailFragment orderDetailFragment, kotlin.coroutines.e<? super OrderDetailFragment$handleAsyncOperationEvent$1> eVar) {
        super(2, eVar);
        this.$event = aVar;
        this.this$0 = orderDetailFragment;
    }

    @NotNull
    public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1272005275") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("-1272005275", new Object[]{this, obj, eVar}) : new OrderDetailFragment$handleAsyncOperationEvent$1(this.$event, this.this$0, eVar);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws NoWhenBranchMatchedException {
        OrderMergePaymentFloorViewModel.b cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "303753761")) {
            return iSurgeon.surgeon$dispatch("303753761", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            kotlin.g.b(obj);
            com.aliexpress.android.order.usecase.e eVar = new com.aliexpress.android.order.usecase.e(new com.aliexpress.android.order.repo.d(null));
            String strA = this.$event.a();
            if (strA.length() == 0) {
                strA = "MERGE_PAY";
            }
            x70.h hVar = new x70.h(strA, this.$event.b());
            this.label = 1;
            obj = eVar.a(hVar, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.g.b(obj);
        }
        x70.i iVar = (x70.i) obj;
        if (iVar instanceof x70.i.b) {
            cVar = OrderMergePaymentFloorViewModel.j.a((JSONObject) ((x70.i.b) iVar).a());
        } else {
            if (!(iVar instanceof x70.i.a)) {
                throw new NoWhenBranchMatchedException();
            }
            cVar = new OrderMergePaymentFloorViewModel.b.c(null);
        }
        OrderDetailFragment.H2(this.this$0, cVar);
        return kotlin.l.a;
    }

    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.e0 e0Var, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "929571952") ? iSurgeon.surgeon$dispatch("929571952", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(kotlin.l.a);
    }
}
