package w50;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.usecase.sku.SkuAdjustUseCase$executeAdjust$1;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$fireAdjust$2;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l implements g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AtomicInteger a = new AtomicInteger(0);

    public static void c(l lVar, SkuAdjustUseCase$executeAdjust$1 skuAdjustUseCase$executeAdjust$1, AIProductDetailViewModel$fireAdjust$2 aIProductDetailViewModel$fireAdjust$2, BusinessResult businessResult) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "91922534")) {
            iSurgeon.surgeon$dispatch("91922534", new Object[]{lVar, skuAdjustUseCase$executeAdjust$1, aIProductDetailViewModel$fireAdjust$2, businessResult});
            return;
        }
        kotlin.jvm.internal.i.f(lVar, "this$0");
        if (!businessResult.isSuccessful() || businessResult.getData() == null) {
            aIProductDetailViewModel$fireAdjust$2.invoke("Adjust request failed");
            return;
        }
        Object data = businessResult.getData();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2098766993")) {
            iSurgeon2.surgeon$dispatch("-2098766993", new Object[]{lVar, data, skuAdjustUseCase$executeAdjust$1, aIProductDetailViewModel$fireAdjust$2});
            return;
        }
        try {
            if (data instanceof String) {
                string = (String) data;
            } else {
                string = data != null ? data.toString() : null;
            }
            if (string == null) {
                aIProductDetailViewModel$fireAdjust$2.invoke("Adjust response is null");
                return;
            }
            JSONObject object = JSON.parseObject(string);
            JSONObject jSONObject = object != null ? object.getJSONObject("result") : null;
            if (jSONObject != null) {
                skuAdjustUseCase$executeAdjust$1.invoke(jSONObject, string);
            } else {
                aIProductDetailViewModel$fireAdjust$2.invoke("Adjust response missing 'result' field");
            }
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "Response parse error";
            }
            aIProductDetailViewModel$fireAdjust$2.invoke(message);
        }
    }

    @Override // w50.g
    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "830353817") ? ((Integer) iSurgeon.surgeon$dispatch("830353817", new Object[]{this})).intValue() : this.a.getAndIncrement();
    }

    @Override // w50.g
    public final void b(@NotNull String str, @NotNull Map map, @NotNull final SkuAdjustUseCase$executeAdjust$1 skuAdjustUseCase$executeAdjust$1, @NotNull final AIProductDetailViewModel$fireAdjust$2 aIProductDetailViewModel$fireAdjust$2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "959379585")) {
            iSurgeon.surgeon$dispatch("959379585", new Object[]{this, str, map, skuAdjustUseCase$executeAdjust$1, aIProductDetailViewModel$fireAdjust$2});
            return;
        }
        kotlin.jvm.internal.i.f(str, "productId");
        kotlin.jvm.internal.i.f(map, "bizParams");
        try {
            hc.f.d().k(new j(str, map)).j(true).h(new b61.b() { // from class: w50.k
                public final void onBusinessResult(BusinessResult businessResult) {
                    l.c(this.a, skuAdjustUseCase$executeAdjust$1, aIProductDetailViewModel$fireAdjust$2, businessResult);
                }
            }, true).f().u();
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            aIProductDetailViewModel$fireAdjust$2.invoke(message);
        }
    }

    @Override // w50.g
    public final void cancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "203642285")) {
            iSurgeon.surgeon$dispatch("203642285", new Object[]{this});
        }
    }
}
