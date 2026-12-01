package s70;

import android.os.Bundle;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import kotlin.Result;
import kotlin.g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends me0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final EventStatus c(@Nullable me0.c cVar) {
        int iIntValue = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-471098124")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("-471098124", new Object[]{this, cVar});
        }
        try {
            JSONObject jSONObjectA = a();
            JSONObject jSONObject = null;
            JSONObject jSONObject2 = jSONObjectA != null ? jSONObjectA.getJSONObject("params") : null;
            if (jSONObject2 != null) {
                Integer integer = jSONObject2.getInteger("position");
                if (integer != null) {
                    iIntValue = integer.intValue();
                }
                d(iIntValue, cVar, jSONObject2.getString("productId"), jSONObject2.getString("sellerAdminSeq"));
                jSONObject = jSONObject2;
            }
            Result.constructor-impl(jSONObject);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        return EventStatus.SUCCESS;
    }

    public final void d(int i, me0.c cVar, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-587493292")) {
            iSurgeon.surgeon$dispatch("-587493292", new Object[]{this, Integer.valueOf(i), cVar, str, str2});
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("originModule", 257);
        bundle.putString("productId", str);
        bundle.putString("sellerAdminSeq", str2);
        bundle.putString("filterValue", "all");
        bundle.putInt("index", i);
        bundle.putBoolean("needTrack", false);
        bundle.putString("page", "ProductFullImg");
        a9.f.a(cVar != null ? cVar.b() : null, bundle, "https://m.aliexpress.com/app/pic_view.html");
    }
}
