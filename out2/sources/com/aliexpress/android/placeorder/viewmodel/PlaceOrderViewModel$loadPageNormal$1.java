package com.aliexpress.android.placeorder.viewmodel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Lambda;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlin/Result;", "Lcom/aliexpress/android/placeorder/repo/j;", "Lcom/alibaba/fastjson/JSONObject;", "result", "Lkotlin/l;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class PlaceOrderViewModel$loadPageNormal$1 extends Lambda implements l<Result<? extends com.aliexpress.android.placeorder.repo.j<JSONObject>>, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ PlaceOrderViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaceOrderViewModel$loadPageNormal$1(PlaceOrderViewModel placeOrderViewModel) {
        super(1);
        this.this$0 = placeOrderViewModel;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m942invoke(((Result) obj).unbox-impl());
        return kotlin.l.a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m942invoke(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1768302261")) {
            iSurgeon.surgeon$dispatch("1768302261", new Object[]{this, obj});
            return;
        }
        PlaceOrderViewModel placeOrderViewModel = this.this$0;
        if (Result.isSuccess-impl(obj)) {
            com.aliexpress.android.placeorder.repo.j jVar = (com.aliexpress.android.placeorder.repo.j) obj;
            PlaceOrderViewModel.X0(placeOrderViewModel, "renderTraceId", jVar.b());
            JSONObject jSONObject = (JSONObject) jVar.a();
            placeOrderViewModel.u1().i0();
            PlaceOrderViewModel.S0(placeOrderViewModel, jSONObject);
            placeOrderViewModel.I1(jSONObject);
            placeOrderViewModel.W1(jSONObject);
            placeOrderViewModel.S1();
            com.aliexpress.android.placeorder.usecase.f fVarY1 = placeOrderViewModel.y1();
            if (fVarY1 != null) {
                fVarY1.g();
            }
            com.aliexpress.android.placeorder.usecase.f fVarY2 = placeOrderViewModel.y1();
            if (fVarY2 != null) {
                fVarY2.h(false);
            }
            PlaceOrderViewModel.P0(placeOrderViewModel, jSONObject);
            placeOrderViewModel.B.d();
        }
        PlaceOrderViewModel placeOrderViewModel2 = this.this$0;
        Throwable th = Result.exceptionOrNull-impl(obj);
        if (th != null) {
            placeOrderViewModel2.Q1(th);
            com.aliexpress.android.placeorder.usecase.f fVarY3 = placeOrderViewModel2.y1();
            if (fVarY3 != null) {
                fVarY3.e(placeOrderViewModel2.F1(th));
            }
            placeOrderViewModel2.A1(th);
        }
    }
}
