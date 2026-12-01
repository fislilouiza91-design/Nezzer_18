package g60;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.android.placeorder.ui.PlaceOrderActivity;
import com.aliexpress.service.nav.Nav;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends me0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final class a implements bg0.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ me0.c b;

        public a(me0.c cVar) {
            this.b = cVar;
        }

        public final void onLoginCancel() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1525187775")) {
                iSurgeon.surgeon$dispatch("1525187775", new Object[]{this});
            }
        }

        public final void onLoginSuccess() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1710200590")) {
                iSurgeon.surgeon$dispatch("1710200590", new Object[]{this});
            } else {
                b.this.d(this.b);
            }
        }
    }

    @NotNull
    public final EventStatus c(@Nullable me0.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "877739182")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("877739182", new Object[]{this, cVar});
        }
        if (cVar == null) {
            return EventStatus.FAIL;
        }
        if (j61.a.b().k()) {
            d(cVar);
            return EventStatus.SUCCESS;
        }
        if (!(cVar.b() instanceof Activity)) {
            return EventStatus.FAIL;
        }
        Context contextB = cVar.b();
        kotlin.jvm.internal.i.d(contextB, "null cannot be cast to non-null type android.app.Activity");
        bg0.a.b((Activity) contextB, new a(cVar));
        return EventStatus.SUCCESS;
    }

    public final void d(me0.c cVar) {
        JSONObject fields;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1660583954")) {
            iSurgeon.surgeon$dispatch("-1660583954", new Object[]{this, cVar});
            return;
        }
        IDMComponent iDMComponentA = cVar.a();
        Object obj = (iDMComponentA == null || (fields = iDMComponentA.getFields()) == null) ? null : fields.get("collectCard");
        JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
        if (kotlin.jvm.internal.i.a(jSONObject != null ? jSONObject.get("checkoutEnable") : null, "false")) {
            return;
        }
        Object obj2 = jSONObject != null ? jSONObject.get("splitOrderCartIdAndSkus") : null;
        Serializable serializable = obj2 instanceof Serializable ? (Serializable) obj2 : null;
        if (serializable != null) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("splitOrderCartIdAndSkus", serializable);
            bundle.putString("pageFrom", "pdpBuyTogether");
            Nav.d(cVar.b()).C(bundle).z(PlaceOrderActivity.GLOBAL_URL);
            ke.i.E("Page_ProductDetail", "Choice_Buy_More_Placeorder_Click", "a1z65.detail.choicebuymore.placeorder", i0.k(new Pair[]{new Pair("items", serializable.toString())}));
        }
    }
}
