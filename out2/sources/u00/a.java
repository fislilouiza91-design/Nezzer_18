package u00;

import android.app.Activity;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.direct.DirectJumpModule$handleDirectJump$1;
import com.aliexpress.service.nav.Nav;
import com.ut.mini.UTAnalytics;
import com.ut.mini.UTTracker;
import java.util.Map;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a(@NotNull t00.a aVar, @NotNull String str, @NotNull DirectJumpModule$handleDirectJump$1 directJumpModule$handleDirectJump$1) {
        UTTracker defaultTracker;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1993297325")) {
            iSurgeon.surgeon$dispatch("1993297325", new Object[]{this, aVar, str, directJumpModule$handleDirectJump$1});
            return;
        }
        i.f(aVar, "directModel");
        i.f(str, "keyword");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "652040473")) {
            iSurgeon2.surgeon$dispatch("652040473", new Object[]{this, str, aVar});
        } else {
            MapBuilder mapBuilder = new MapBuilder();
            if (str.length() > 0) {
                mapBuilder.put("keyword", str);
            }
            mapBuilder.put("isDirectWord", "1");
            mapBuilder.put("action", aVar.P0());
            ke.i.F("Page_ProductList", "SearchForward", mapBuilder.build());
            MapBuilder mapBuilder2 = new MapBuilder();
            if (str.length() > 0) {
                mapBuilder2.put("query", str);
            }
            mapBuilder2.put("type", "total_landing");
            mapBuilder2.put("query_landing", aVar.P0());
            mapBuilder2.put("query_from", "onesearch");
            mapBuilder2.put("scene", "search_query_direct");
            for (Map.Entry<String, String> entry : aVar.S0().entrySet()) {
                mapBuilder2.put(entry.getKey(), entry.getValue());
            }
            ke.i.g("SearchDirectEvent", mapBuilder2.build());
        }
        Activity activityF = kb0.a.c().f();
        if (activityF == null) {
            directJumpModule$handleDirectJump$1.invoke();
            return;
        }
        if (!aVar.S0().isEmpty() && (defaultTracker = UTAnalytics.getInstance().getDefaultTracker()) != null) {
            defaultTracker.updateNextPageUtparam(JSON.toJSONString(aVar.S0()));
        }
        try {
            Nav.d(activityF).z(aVar.P0());
            activityF.finish();
        } catch (Exception unused) {
            directJumpModule$handleDirectJump$1.invoke();
        }
    }
}
