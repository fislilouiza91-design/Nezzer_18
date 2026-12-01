package com.aliexpress.android.order.viewmodel;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.flow.StateFlowImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.order.viewmodel.OrderDetailPageViewModel$loadOrderDetail$1", f = "OrderDetailPageViewModel.kt", i = {}, l = {337}, m = "invokeSuspend", n = {}, s = {})
public final class OrderDetailPageViewModel$loadOrderDetail$1 extends SuspendLambda implements kv1.p<kotlinx.coroutines.e0, kotlin.coroutines.e<? super kotlin.l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ String $tradeOrderId;
    int label;
    final /* synthetic */ OrderDetailPageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderDetailPageViewModel$loadOrderDetail$1(OrderDetailPageViewModel orderDetailPageViewModel, String str, kotlin.coroutines.e<? super OrderDetailPageViewModel$loadOrderDetail$1> eVar) {
        super(2, eVar);
        this.this$0 = orderDetailPageViewModel;
        this.$tradeOrderId = str;
    }

    @NotNull
    public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2041402174") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("-2041402174", new Object[]{this, obj, eVar}) : new OrderDetailPageViewModel$loadOrderDetail$1(this.this$0, this.$tradeOrderId, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-534731420")) {
            return iSurgeon.surgeon$dispatch("-534731420", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            kotlin.g.b(obj);
            this.this$0.g.setValue(n.b.a);
            this.this$0.getState().j(com.alibaba.arch.h.e);
            x70.d dVar = new x70.d(this.$tradeOrderId);
            com.aliexpress.android.order.usecase.c cVar = this.this$0.a;
            this.label = 1;
            obj = cVar.a(dVar, this);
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
            this.this$0.a1().c();
            this.this$0.f1().f(true);
            x70.i.b bVar = (x70.i.b) iVar;
            this.this$0.b.j((JSONObject) bVar.a());
            this.this$0.o1((JSONObject) bVar.a());
            List<AHETemplateItem> listC = this.this$0.b.c();
            if (listC != null) {
                this.this$0.n.setValue(listC);
            }
            OrderDetailPageViewModel orderDetailPageViewModel = this.this$0;
            orderDetailPageViewModel.k.setValue(orderDetailPageViewModel.b.g());
            OrderDetailPageViewModel orderDetailPageViewModel2 = this.this$0;
            orderDetailPageViewModel2.l.setValue(orderDetailPageViewModel2.b.d());
            OrderDetailPageViewModel orderDetailPageViewModel3 = this.this$0;
            orderDetailPageViewModel3.m.setValue(orderDetailPageViewModel3.b.e());
            OrderDetailPageViewModel orderDetailPageViewModel4 = this.this$0;
            orderDetailPageViewModel4.i1(orderDetailPageViewModel4.b.g());
            OrderDetailPageViewModel orderDetailPageViewModel5 = this.this$0;
            orderDetailPageViewModel5.i1(orderDetailPageViewModel5.b.d());
            OrderDetailPageViewModel orderDetailPageViewModel6 = this.this$0;
            orderDetailPageViewModel6.i1(orderDetailPageViewModel6.b.e());
            this.this$0.q1();
            androidx.lifecycle.e0<List<IAncItemModel>> e0VarH1 = this.this$0.n();
            List<jt.b> listG = this.this$0.b.g();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listG) {
                if (obj2 instanceof IAncItemModel) {
                    arrayList.add(obj2);
                }
            }
            e0VarH1.j(arrayList);
            androidx.lifecycle.e0<List<IAncItemModel>> e0VarB1 = this.this$0.L();
            List<jt.b> listD = this.this$0.b.d();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : listD) {
                if (obj3 instanceof IAncItemModel) {
                    arrayList2.add(obj3);
                }
            }
            e0VarB1.j(arrayList2);
            androidx.lifecycle.e0<List<IAncItemModel>> e0VarZ0 = this.this$0.H();
            List<jt.b> listE = this.this$0.b.e();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj4 : listE) {
                if (obj4 instanceof IAncItemModel) {
                    arrayList3.add(obj4);
                }
            }
            e0VarZ0.j(arrayList3);
            this.this$0.getState().j(com.alibaba.arch.h.d);
            this.this$0.g.setValue(new n.c((JSONObject) bVar.a()));
            JSONObject jSONObject = ((JSONObject) bVar.a()).getJSONObject("global");
            if (jSONObject == null || (string = jSONObject.getString("pageTitle")) == null) {
                string = ((JSONObject) bVar.a()).getString("pageTitle");
            }
            if (string != null) {
                if (string.length() <= 0) {
                    string = null;
                }
                if (string != null) {
                    this.this$0.i.setValue(string);
                }
            }
        } else if (iVar instanceof x70.i.a) {
            androidx.lifecycle.e0<com.alibaba.arch.h> e0VarG1 = this.this$0.getState();
            com.alibaba.arch.h hVar = com.alibaba.arch.h.d;
            x70.i.a aVar = (x70.i.a) iVar;
            e0VarG1.j(com.alibaba.arch.h.a.a(aVar.a().getMessage(), aVar.a()));
            StateFlowImpl stateFlowImpl = this.this$0.g;
            String message = aVar.a().getMessage();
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
        return InstrumentAPI.support(iSurgeon, "2067012595") ? iSurgeon.surgeon$dispatch("2067012595", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(kotlin.l.a);
    }
}
