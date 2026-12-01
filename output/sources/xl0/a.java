package xl0;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static JSONObject f73222b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f73221a = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f73223c = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(OrangeConfig.getInstance().getConfig("shop_cart", "isOpenLocalPrice", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES));

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "733829165") ? (JSONObject) iSurgeon.surgeon$dispatch("733829165", new Object[]{this}) : f73222b;
    }

    @NotNull
    public final JSONObject b(@NotNull JSONObject... jSONObjectArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1097562452")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1097562452", new Object[]{this, jSONObjectArr});
        }
        if (!f73223c) {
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
        if (InstrumentAPI.support(iSurgeon, "-214779913")) {
            iSurgeon.surgeon$dispatch("-214779913", new Object[]{this, jSONObject});
        } else {
            f73222b = jSONObject;
        }
    }
}
