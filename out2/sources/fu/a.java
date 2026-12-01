package fu;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.cards.d;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.tracking.types.tracking.model.CarrierInfoItem;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.taobao.orange.OrangeConfig;
import dh0.v;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public static final Object b = i0.i(new Pair[]{new Pair("low", 200L), new Pair("mid", 100L), new Pair("high", 50L)});

    @NotNull
    public static final Object c = i0.i(new Pair[]{new Pair(CarrierInfoItem.ACTION_NAV, 220L), new Pair("3", 160L), new Pair("2", 100L), new Pair("1", 60L), new Pair("0", 20L)});

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-385708401") ? ((Boolean) iSurgeon.surgeon$dispatch("-385708401", new Object[]{this})).booleanValue() : d.c("ae_android_cart_config_2023", "usePreloadImg", "true");
    }

    public final boolean b() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "568499351")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("568499351", new Object[]{this})).booleanValue();
        }
        try {
            int iB = v.a.b();
            String config = OrangeConfig.getInstance().getConfig("ae_android_cart_config_2023", "useSimpleCartScore", "100");
            i.e(config, "getInstance()\n          …eSimpleCartScore\", \"100\")");
            obj = Result.constructor-impl(Boolean.valueOf(iB <= Integer.parseInt(config)));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            obj = Boolean.FALSE;
        }
        return ((Boolean) obj).booleanValue();
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Object, java.util.Map] */
    public final long c() {
        Object obj;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1879160939")) {
            return ((Long) iSurgeon.surgeon$dispatch("1879160939", new Object[]{this})).longValue();
        }
        int iA = v.a.a();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-813645344")) {
            jSONObject = (JSONObject) iSurgeon2.surgeon$dispatch("-813645344", new Object[]{this});
        } else {
            try {
                obj = Result.constructor-impl(JSON.parseObject(OrangeConfig.getInstance().getConfig("ae_android_cart_config_2023", "simpleNewConfigV2", InitSecurityBridge.BLANK_STRING)));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            jSONObject = (JSONObject) obj;
        }
        if (jSONObject != null && (jSONObject2 = jSONObject.getJSONObject(String.valueOf(iA))) != null) {
            return jSONObject2.getLongValue("timeout");
        }
        Long l = (Long) c.get(String.valueOf(iA));
        if (l != null) {
            return l.longValue();
        }
        return 100L;
    }
}
