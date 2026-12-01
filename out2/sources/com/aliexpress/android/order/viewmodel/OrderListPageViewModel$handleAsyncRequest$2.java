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
@DebugMetadata(c = "com.aliexpress.android.order.viewmodel.OrderListPageViewModel$handleAsyncRequest$2", f = "OrderListPageViewModel.kt", i = {}, l = {673}, m = "invokeSuspend", n = {}, s = {})
public final class OrderListPageViewModel$handleAsyncRequest$2 extends SuspendLambda implements kv1.p<kotlinx.coroutines.e0, kotlin.coroutines.e<? super kotlin.l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ IGalaxyComponent $component;
    final /* synthetic */ String $compressedParams;
    final /* synthetic */ com.aliexpress.android.order.usecase.f $useCase;
    int label;
    final /* synthetic */ OrderListPageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderListPageViewModel$handleAsyncRequest$2(OrderListPageViewModel orderListPageViewModel, com.aliexpress.android.order.usecase.f fVar, String str, IGalaxyComponent iGalaxyComponent, kotlin.coroutines.e<? super OrderListPageViewModel$handleAsyncRequest$2> eVar) {
        super(2, eVar);
        this.this$0 = orderListPageViewModel;
        this.$useCase = fVar;
        this.$compressedParams = str;
        this.$component = iGalaxyComponent;
    }

    @NotNull
    public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "343481342") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("343481342", new Object[]{this, obj, eVar}) : new OrderListPageViewModel$handleAsyncRequest$2(this.this$0, this.$useCase, this.$compressedParams, this.$component, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "842576296")) {
            return iSurgeon.surgeon$dispatch("842576296", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            kotlin.g.b(obj);
            this.this$0.g.setValue(w.b.a);
            String strB = com.aliexpress.android.order.repo.d.c.b(this.this$0.F.c());
            com.aliexpress.android.order.usecase.f fVar = this.$useCase;
            String str = this.$compressedParams;
            this.label = 1;
            obj = fVar.a(strB, str, this);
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
            OrderListPageViewModel.S0(this.this$0, (JSONObject) bVar.a());
            if (this.this$0.X0((JSONObject) bVar.a())) {
                OrderListPageViewModel.O0(this.this$0, (JSONObject) bVar.a());
            } else {
                OrderListPageViewModel.N0(this.this$0, (JSONObject) bVar.a());
            }
            this.this$0.g.setValue(new w.c((JSONObject) bVar.a()));
        } else if (iVar instanceof x70.i.a) {
            this.$component.rollBack();
            StateFlowImpl stateFlowImpl = this.this$0.g;
            String message = ((x70.i.a) iVar).a().getMessage();
            if (message == null) {
                message = InitSecurityBridge.BLANK_STRING;
            }
            stateFlowImpl.setValue(new w.a(message));
        }
        return kotlin.l.a;
    }

    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.e0 e0Var, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1512139977") ? iSurgeon.surgeon$dispatch("-1512139977", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(kotlin.l.a);
    }
}
