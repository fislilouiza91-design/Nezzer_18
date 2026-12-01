package ex0;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static JSONObject f52463b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d f52462a = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f52464c = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(OrangeConfig.getInstance().getConfig("place_order", "isOpenLocalPrice", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES));

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1553030790") ? (JSONObject) iSurgeon.surgeon$dispatch("1553030790", new Object[]{this}) : f52463b;
    }

    @NotNull
    public final JSONObject b(@NotNull JSONObject... jSONObjectArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1526671909")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1526671909", new Object[]{this, jSONObjectArr});
        }
        if (!f52464c) {
            return new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        for (JSONObject jSONObject2 : jSONObjectArr) {
            if (jSONObject2 != null) {
                for (String str : jSONObject2.keySet()) {
                    jSONObject.put(str, jSONObject2.get(str));
                }
            }
        }
        return jSONObject;
    }

    public final void c(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-589333314")) {
            iSurgeon.surgeon$dispatch("-589333314", new Object[]{this, jSONObject});
        } else {
            f52463b = jSONObject;
        }
    }
}
