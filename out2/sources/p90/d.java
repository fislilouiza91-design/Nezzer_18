package p90;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.taobao.android.ultron.common.model.IDMComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a(@Nullable IDMComponent iDMComponent) {
        JSONObject fields;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1975423044")) {
            return (String) iSurgeon.surgeon$dispatch("1975423044", new Object[]{this, iDMComponent});
        }
        JSONObject jSONObject = (iDMComponent == null || (fields = iDMComponent.getFields()) == null) ? null : fields.getJSONObject("recommendMap");
        if (jSONObject == null) {
            return InitSecurityBridge.BLANK_STRING;
        }
        Object obj = jSONObject.get("scenario");
        String str = obj instanceof String ? (String) obj : null;
        return str == null ? InitSecurityBridge.BLANK_STRING : str;
    }
}
