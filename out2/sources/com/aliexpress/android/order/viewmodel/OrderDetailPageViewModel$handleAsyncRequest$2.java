package com.aliexpress.android.order.viewmodel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.flow.StateFlowImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.order.viewmodel.OrderDetailPageViewModel$handleAsyncRequest$2", f = "OrderDetailPageViewModel.kt", i = {}, l = {408}, m = "invokeSuspend", n = {}, s = {})
public final class OrderDetailPageViewModel$handleAsyncRequest$2 extends SuspendLambda implements kv1.p<kotlinx.coroutines.e0, kotlin.coroutines.e<? super kotlin.l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ IGalaxyComponent $component;
    final /* synthetic */ String $compressedParams;
    final /* synthetic */ com.aliexpress.android.order.usecase.f $useCase;
    int label;
    final /* synthetic */ OrderDetailPageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderDetailPageViewModel$handleAsyncRequest$2(OrderDetailPageViewModel orderDetailPageViewModel, com.aliexpress.android.order.usecase.f fVar, String str, IGalaxyComponent iGalaxyComponent, kotlin.coroutines.e<? super OrderDetailPageViewModel$handleAsyncRequest$2> eVar) {
        super(2, eVar);
        this.this$0 = orderDetailPageViewModel;
        this.$useCase = fVar;
        this.$compressedParams = str;
        this.$component = iGalaxyComponent;
    }

    @NotNull
    public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "122173169") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("122173169", new Object[]{this, obj, eVar}) : new OrderDetailPageViewModel$handleAsyncRequest$2(this.this$0, this.$useCase, this.$compressedParams, this.$component, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1726044651")) {
            return iSurgeon.surgeon$dispatch("-1726044651", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            kotlin.g.b(obj);
            this.this$0.g.setValue(n.b.a);
            com.aliexpress.android.order.usecase.f fVar = this.$useCase;
            String str = this.$compressedParams;
            this.label = 1;
            obj = fVar.a("mtop.aliexpress.trade.buyer.order.detail", str, this);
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
            x70.i.b bVar = (x70.i.b) iVar;
            OrderDetailPageViewModel.S0(this.this$0, (JSONObject) bVar.a());
            if (OrderDetailPageViewModel.P0(this.this$0, (JSONObject) bVar.a())) {
                OrderDetailPageViewModel.O0(this.this$0, (JSONObject) bVar.a());
            } else {
                OrderDetailPageViewModel.N0(this.this$0, (JSONObject) bVar.a());
            }
            this.this$0.g.setValue(new n.c((JSONObject) bVar.a()));
        } else if (iVar instanceof x70.i.a) {
            this.$component.rollBack();
            StateFlowImpl stateFlowImpl = this.this$0.g;
            String message = ((x70.i.a) iVar).a().getMessage();
            if (message == null) {
                message = InitSecurityBridge.BLANK_STRING;
            }
            stateFlowImpl.setValue(new n.a(message));
        }
        return kotlin.l.a;
    }

    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.e0 e0Var, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1729122460") ? iSurgeon.surgeon$dispatch("-1729122460", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(kotlin.l.a);
    }
}
