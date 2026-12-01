package com.aliexpress.android.order.viewmodel;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.order.ui.OrderListActivity;
import com.aliexpress.android.order.usecase.OrderCheckBoxContext;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.flow.StateFlowImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.order.viewmodel.OrderListPageViewModel$loadOrderList$1", f = "OrderListPageViewModel.kt", i = {0}, l = {536}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
public final class OrderListPageViewModel$loadOrderList$1 extends SuspendLambda implements kv1.p<kotlinx.coroutines.e0, kotlin.coroutines.e<? super kotlin.l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ x70.g $params;
    final /* synthetic */ String $previousStatusTabCode;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OrderListPageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderListPageViewModel$loadOrderList$1(OrderListPageViewModel orderListPageViewModel, x70.g gVar, String str, kotlin.coroutines.e<? super OrderListPageViewModel$loadOrderList$1> eVar) {
        super(2, eVar);
        this.this$0 = orderListPageViewModel;
        this.$params = gVar;
        this.$previousStatusTabCode = str;
    }

    @NotNull
    public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-196805726")) {
            return (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("-196805726", new Object[]{this, obj, eVar});
        }
        OrderListPageViewModel$loadOrderList$1 orderListPageViewModel$loadOrderList$1 = new OrderListPageViewModel$loadOrderList$1(this.this$0, this.$params, this.$previousStatusTabCode, eVar);
        orderListPageViewModel$loadOrderList$1.L$0 = obj;
        return orderListPageViewModel$loadOrderList$1;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        String string;
        OrderCheckBoxContext orderCheckBoxContextC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1276915068")) {
            return iSurgeon.surgeon$dispatch("-1276915068", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            kotlin.g.b(obj);
            kotlinx.coroutines.e0 e0Var = (kotlinx.coroutines.e0) this.L$0;
            this.this$0.g.setValue(w.b.a);
            this.this$0.getState().j(com.alibaba.arch.h.e);
            com.aliexpress.android.order.usecase.d dVar = this.this$0.a;
            x70.g gVar = this.$params;
            this.L$0 = e0Var;
            this.label = 1;
            obj = dVar.a(gVar, this);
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
        boolean z = iVar instanceof x70.i.b;
        String str = InitSecurityBridge.BLANK_STRING;
        if (z) {
            try {
                this.this$0.d1().c();
                this.this$0.b.l();
                g gVarI1 = this.this$0.i1();
                if (gVarI1 != null && (orderCheckBoxContextC = gVarI1.c()) != null) {
                    orderCheckBoxContextC.a();
                }
                this.this$0.p1().f(true);
                this.this$0.b.j((JSONObject) ((x70.i.b) iVar).a());
                this.this$0.z1((JSONObject) ((x70.i.b) iVar).a());
                this.this$0.u1((JSONObject) ((x70.i.b) iVar).a());
                List<AHETemplateItem> listC = this.this$0.b.c();
                if (listC != null) {
                    this.this$0.r.setValue(listC);
                }
                OrderListPageViewModel orderListPageViewModel = this.this$0;
                orderListPageViewModel.m.setValue(OrderListPageViewModel.W0(orderListPageViewModel, (JSONObject) ((x70.i.b) iVar).a()));
                boolean zF = this.this$0.b.f();
                this.this$0.b().j(Boolean.valueOf(zF));
                OrderListPageViewModel orderListPageViewModel2 = this.this$0;
                orderListPageViewModel2.o.setValue(orderListPageViewModel2.b.g());
                OrderListPageViewModel orderListPageViewModel3 = this.this$0;
                orderListPageViewModel3.p.setValue(orderListPageViewModel3.b.d());
                OrderListPageViewModel orderListPageViewModel4 = this.this$0;
                orderListPageViewModel4.q.setValue(orderListPageViewModel4.b.e());
                OrderListPageViewModel orderListPageViewModel5 = this.this$0;
                orderListPageViewModel5.t1(orderListPageViewModel5.b.g());
                OrderListPageViewModel orderListPageViewModel6 = this.this$0;
                orderListPageViewModel6.t1(orderListPageViewModel6.b.d());
                OrderListPageViewModel orderListPageViewModel7 = this.this$0;
                orderListPageViewModel7.t1(orderListPageViewModel7.b.e());
                this.this$0.D1();
                this.this$0.A1();
                List<jt.b> listD = this.this$0.b.d();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listD) {
                    if (obj2 instanceof IAncItemModel) {
                        arrayList.add(obj2);
                    }
                }
                List listA = OrderListPageViewModel.I.a(arrayList, zF, this.this$0.s1());
                androidx.lifecycle.e0<List<IAncItemModel>> e0VarR1 = this.this$0.n();
                List<jt.b> listG = this.this$0.b.g();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : listG) {
                    if (obj3 instanceof IAncItemModel) {
                        arrayList2.add(obj3);
                    }
                }
                e0VarR1.j(arrayList2);
                this.this$0.L().j(listA);
                androidx.lifecycle.e0<List<IAncItemModel>> e0VarC1 = this.this$0.H();
                OrderListPageViewModel orderListPageViewModel8 = this.this$0;
                List<jt.b> listE = orderListPageViewModel8.b.e();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj4 : listE) {
                    if (obj4 instanceof IAncItemModel) {
                        arrayList3.add(obj4);
                    }
                }
                e0VarC1.j(orderListPageViewModel8.Y0(arrayList3));
                try {
                    gd0.e.a.a().q(OrderListActivity.PAGE_NAME);
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
                this.this$0.getState().j(com.alibaba.arch.h.d);
                this.this$0.g.setValue(new w.c((JSONObject) ((x70.i.b) iVar).a()));
                JSONObject jSONObject = ((JSONObject) ((x70.i.b) iVar).a()).getJSONObject("global");
                if (jSONObject == null || (string = jSONObject.getString("pageTitle")) == null) {
                    string = ((JSONObject) ((x70.i.b) iVar).a()).getString("pageTitle");
                }
                if (string != null) {
                    if (string.length() <= 0) {
                        string = null;
                    }
                    if (string != null) {
                        this.this$0.k.setValue(string);
                    }
                }
            } catch (Exception e) {
                com.aliexpress.service.utils.l.c("OrderListPageVM", ah1.d.a(e, new StringBuilder("loadOrderList parse failed: ")), new Object[0]);
                this.this$0.g.setValue(new w.a(InitSecurityBridge.BLANK_STRING));
                androidx.lifecycle.e0<com.alibaba.arch.h> e0VarQ1 = this.this$0.getState();
                com.alibaba.arch.h hVar = com.alibaba.arch.h.d;
                e0VarQ1.j(com.alibaba.arch.h.a.a(e.getMessage(), e));
            }
        } else if (iVar instanceof x70.i.a) {
            androidx.lifecycle.e0<com.alibaba.arch.h> e0VarQ2 = this.this$0.getState();
            com.alibaba.arch.h hVar2 = com.alibaba.arch.h.d;
            x70.i.a aVar = (x70.i.a) iVar;
            e0VarQ2.j(com.alibaba.arch.h.a.a(aVar.a().getMessage(), aVar.a()));
            StateFlowImpl stateFlowImpl = this.this$0.g;
            String message = aVar.a().getMessage();
            if (message != null) {
                str = message;
            }
            stateFlowImpl.setValue(new w.a(str));
            String str2 = this.$previousStatusTabCode;
            if (str2 != null) {
                this.this$0.d1().a(new x70.f.c(str2));
            }
        }
        return kotlin.l.a;
    }

    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.e0 e0Var, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "333242643") ? iSurgeon.surgeon$dispatch("333242643", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(kotlin.l.a);
    }
}
