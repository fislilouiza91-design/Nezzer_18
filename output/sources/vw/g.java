package vw;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final boolean a(@Nullable JSONObject jSONObject, @NotNull String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "619935948")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("619935948", new Object[]{jSONObject, str, Boolean.FALSE})).booleanValue();
        }
        if (jSONObject != null && (obj = jSONObject.get(str)) != null) {
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue();
            }
            if (obj instanceof String) {
                String str2 = (String) obj;
                if (!str2.equalsIgnoreCase(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)) {
                    str2.equalsIgnoreCase("false");
                }
                return true;
            }
            if ((obj instanceof Number) && ((Number) obj).intValue() != 0) {
                return true;
            }
        }
        return false;
    }
}
