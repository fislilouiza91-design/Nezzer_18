package e50;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;
import kotlin.Result;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    public final boolean a() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-112554374")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-112554374", new Object[]{this})).booleanValue();
        }
        try {
            obj = Result.constructor-impl(Boolean.valueOf(true ^ "false".equalsIgnoreCase(OrangeConfig.getInstance().getConfig("ae_detail_switches", "dsaPopupEnable", "true"))));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Boolean bool = Boolean.TRUE;
        if (Result.isFailure-impl(obj)) {
            obj = bool;
        }
        return ((Boolean) obj).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0043  */
    public final boolean b(@Nullable JSONObject jSONObject) {
        Object obj;
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "327787974")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("327787974", new Object[]{this, jSONObject})).booleanValue();
        }
        try {
            if (a()) {
                if (!(jSONObject != null ? i.a(jSONObject.getBoolean("showDSAPopup"), Boolean.TRUE) : false) || jSONObject.getJSONObject("popupExtension") == null) {
                    z = false;
                }
            } else {
                z = false;
            }
            obj = Result.constructor-impl(Boolean.valueOf(z));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.isFailure-impl(obj)) {
            obj = bool;
        }
        return ((Boolean) obj).booleanValue();
    }

    @Nullable
    public final JSONObject c(@Nullable JSONObject jSONObject) {
        JSONObject jSONObject2;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2098399174")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("2098399174", new Object[]{this, jSONObject});
        }
        if (jSONObject != null) {
            try {
                jSONObject2 = jSONObject.getJSONObject("popupExtension");
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
        } else {
            jSONObject2 = null;
        }
        obj = Result.constructor-impl(jSONObject2);
        return (JSONObject) (Result.isFailure-impl(obj) ? null : obj);
    }
}
