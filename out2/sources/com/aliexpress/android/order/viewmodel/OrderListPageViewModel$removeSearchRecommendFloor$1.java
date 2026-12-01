package com.aliexpress.android.order.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.order.viewmodel.OrderListPageViewModel$removeSearchRecommendFloor$1", f = "OrderListPageViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class OrderListPageViewModel$removeSearchRecommendFloor$1 extends SuspendLambda implements kv1.p<kotlinx.coroutines.e0, kotlin.coroutines.e<? super kotlin.l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    int label;
    final /* synthetic */ OrderListPageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderListPageViewModel$removeSearchRecommendFloor$1(OrderListPageViewModel orderListPageViewModel, kotlin.coroutines.e<? super OrderListPageViewModel$removeSearchRecommendFloor$1> eVar) {
        super(2, eVar);
        this.this$0 = orderListPageViewModel;
    }

    @NotNull
    public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "338780446") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("338780446", new Object[]{this, obj, eVar}) : new OrderListPageViewModel$removeSearchRecommendFloor$1(this.this$0, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2105110664")) {
            return iSurgeon.surgeon$dispatch("2105110664", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.g.b(obj);
        try {
            List list = (List) this.this$0.L().d();
            if (list == null) {
                return kotlin.l.a;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (!(((IAncItemModel) obj2) instanceof h0)) {
                    arrayList.add(obj2);
                }
            }
            if (arrayList.size() != list.size()) {
                this.this$0.L().m(arrayList);
            }
            return kotlin.l.a;
        } catch (Exception e) {
            com.aliexpress.service.utils.l.b("OrderListPageVM", "removeSearchRecommendFloor failed", e, new Object[0]);
        }
    }

    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.e0 e0Var, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "177388055") ? iSurgeon.surgeon$dispatch("177388055", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(kotlin.l.a);
    }
}
