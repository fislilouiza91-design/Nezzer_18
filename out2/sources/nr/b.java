package nr;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final String a(@Nullable Object obj) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "539075076")) {
            return (String) iSurgeon.surgeon$dispatch("539075076", new Object[]{obj});
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof Boolean) {
            return b(((Boolean) obj).booleanValue());
        }
        if (obj instanceof Number) {
            return obj.toString();
        }
        if (obj instanceof JSONObject) {
            String jSONString = JSON.toJSONString(obj);
            i.e(jSONString, "toJSONString(this)");
            return jSONString;
        }
        if (!(obj instanceof List)) {
            return (obj == null || (string = obj.toString()) == null) ? InitSecurityBridge.BLANK_STRING : string;
        }
        String jSONString2 = JSON.toJSONString(obj);
        i.e(jSONString2, "toJSONString(this)");
        return jSONString2;
    }

    @NotNull
    public static final String b(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-985554292")) {
            return (String) iSurgeon.surgeon$dispatch("-985554292", new Object[]{Boolean.valueOf(z)});
        }
        return z ? "1" : "0";
    }
}
