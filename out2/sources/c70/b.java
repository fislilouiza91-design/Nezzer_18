package c70;

import com.alibaba.aliexpress.android.search.recommend.service.CommonRecommendService;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final CommonRecommendService a;
    public boolean b;
    public boolean c;

    public b(@NotNull CommonRecommendService commonRecommendService) {
        this.a = commonRecommendService;
    }

    public final boolean a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-520518041")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-520518041", new Object[]{this, str})).booleanValue();
        }
        return !this.b;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "171882399")) {
            iSurgeon.surgeon$dispatch("171882399", new Object[]{this});
        } else {
            this.a.g();
        }
    }

    @NotNull
    public final com.alibaba.aliexpress.android.search.recommend.service.b c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1151064865") ? (com.alibaba.aliexpress.android.search.recommend.service.b) iSurgeon.surgeon$dispatch("1151064865", new Object[]{this}) : this.a;
    }

    public final void d(@Nullable JSONObject jSONObject, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "743479959")) {
            iSurgeon.surgeon$dispatch("743479959", new Object[]{this, jSONObject, str});
            return;
        }
        if (this.c) {
            return;
        }
        if (c.a.a() && jSONObject == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2065758466")) {
            iSurgeon2.surgeon$dispatch("2065758466", new Object[]{this, jSONObject, str});
            return;
        }
        CommonRecommendService commonRecommendService = this.a;
        if (jSONObject != null) {
            try {
                for (String str2 : jSONObject.keySet()) {
                    i.e(str2, "key");
                    String string = jSONObject.getString(str2);
                    if (string == null) {
                        string = InitSecurityBridge.BLANK_STRING;
                    }
                    commonRecommendService.q(str2, string);
                }
            } catch (Throwable th) {
                HashMap map = new HashMap();
                String message = th.getMessage();
                if (message == null) {
                    message = "no error message";
                }
                map.put("errorMsg", message);
                ke.i.v("detail_recommend_error", "Detail", map);
                return;
            }
        }
        if (str != null && str.length() != 0) {
            commonRecommendService.q("originalUrl", str);
        }
        commonRecommendService.b(true);
        this.c = true;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-189608270")) {
            iSurgeon.surgeon$dispatch("-189608270", new Object[]{this});
        } else {
            this.b = true;
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "687338061")) {
            iSurgeon.surgeon$dispatch("687338061", new Object[]{this});
        } else {
            this.a.a();
        }
    }
}
