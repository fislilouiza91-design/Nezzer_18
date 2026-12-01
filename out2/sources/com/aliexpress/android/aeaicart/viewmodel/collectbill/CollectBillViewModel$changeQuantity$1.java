package com.aliexpress.android.aeaicart.viewmodel.collectbill;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.collectbill.CollectBillItem;
import com.aliexpress.android.aeaicart.types.collectbill.CollectBillState;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Collection;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.y;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/alibaba/fastjson/JSONObject;", "result", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "<anonymous parameter 1>", "Lkotlin/l;", "invoke", "(Lcom/alibaba/fastjson/JSONObject;Ljava/util/Map;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class CollectBillViewModel$changeQuantity$1 extends Lambda implements p<JSONObject, Map<String, ? extends Object>, l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ long $cartId;
    final /* synthetic */ CollectBillViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectBillViewModel$changeQuantity$1(CollectBillViewModel collectBillViewModel, long j) {
        super(2);
        this.this$0 = collectBillViewModel;
        this.$cartId = j;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((JSONObject) obj, (Map<String, ? extends Object>) obj2);
        return l.a;
    }

    public final void invoke(@NotNull JSONObject jSONObject, @NotNull Map<String, ? extends Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2135035939")) {
            iSurgeon.surgeon$dispatch("2135035939", new Object[]{this, jSONObject, map});
            return;
        }
        i.f(jSONObject, "result");
        i.f(map, "<anonymous parameter 1>");
        CollectBillItem collectBillItem = this.this$0.d.get(Long.valueOf(this.$cartId));
        if (collectBillItem != null && collectBillItem.getQuantity() > 0) {
            this.this$0.d.put(Long.valueOf(this.$cartId), CollectBillItem.copy$default(collectBillItem, 0L, null, null, null, collectBillItem.getQuantity() - 1, 15, null));
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("result");
        JSONObject jSONObject3 = jSONObject2 != null ? jSONObject2.getJSONObject("cartResult") : null;
        String strD = InitSecurityBridge.BLANK_STRING;
        String strG = jSONObject3 != null ? this.this$0.g(jSONObject3) : InitSecurityBridge.BLANK_STRING;
        String strE = jSONObject3 != null ? this.this$0.e(jSONObject3) : InitSecurityBridge.BLANK_STRING;
        if (jSONObject3 != null) {
            this.this$0.f(jSONObject3);
        }
        if (jSONObject3 != null) {
            strD = this.this$0.d(jSONObject3);
        }
        String str = strD;
        CollectBillViewModel collectBillViewModel = this.this$0;
        kv1.l<CollectBillState, l> lVar = collectBillViewModel.b;
        Collection<CollectBillItem> collectionValues = collectBillViewModel.d.values();
        i.e(collectionValues, "cartIdAndItemMap.values");
        lVar.invoke(new CollectBillState.Success(y.i0(collectionValues), strG, strE, this.this$0.g, str));
    }
}
