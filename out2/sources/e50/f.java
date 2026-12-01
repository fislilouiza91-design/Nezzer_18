package e50;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;
import kotlin.Result;
import kotlin.text.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final f a = new f();

    @Nullable
    public final Integer a(@Nullable JSONObject jSONObject) {
        Object obj;
        boolean zBooleanValue;
        Integer numH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "325435776")) {
            return (Integer) iSurgeon.surgeon$dispatch("325435776", new Object[]{this, jSONObject});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1837732512")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1837732512", new Object[]{this})).booleanValue();
        } else {
            try {
                obj = Result.constructor-impl(Boolean.valueOf(!"false".equalsIgnoreCase(OrangeConfig.getInstance().getConfig("ae_detail_switches", "bizContextCurrentCountEnable", "true"))));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Boolean bool = Boolean.TRUE;
            if (Result.isFailure-impl(obj)) {
                obj = bool;
            }
            zBooleanValue = ((Boolean) obj).booleanValue();
        }
        if (!zBooleanValue || jSONObject == null) {
            return null;
        }
        Object obj2 = jSONObject.get("currentCount");
        if (obj2 instanceof Number) {
            int iIntValue = ((Number) obj2).intValue();
            Integer numValueOf = Integer.valueOf(iIntValue);
            if (iIntValue > 0) {
                return numValueOf;
            }
            return null;
        }
        if (!(obj2 instanceof String) || (numH = s.h((String) obj2)) == null || numH.intValue() <= 0) {
            return null;
        }
        return numH;
    }
}
