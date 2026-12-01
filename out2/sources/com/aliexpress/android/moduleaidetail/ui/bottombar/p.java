package com.aliexpress.android.moduleaidetail.ui.bottombar;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;
import java.util.List;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class p {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final p a = new p();

    /* JADX WARN: Code duplicated, block: B:13:0x0030  */
    @Nullable
    public final List<String> a(@Nullable JSONObject jSONObject) {
        String string;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-355410721")) {
            return (List) iSurgeon.surgeon$dispatch("-355410721", new Object[]{this, jSONObject});
        }
        if (jSONObject != null) {
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject("bottomBarExtraInfo");
                if (jSONObject2 != null) {
                    string = jSONObject2.getString("floatingCartToolCodes");
                } else {
                    string = null;
                }
                obj = Result.constructor-impl(JSON.parseArray(string, String.class));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
        } else {
            string = null;
            obj = Result.constructor-impl(JSON.parseArray(string, String.class));
        }
        return (List) (Result.isFailure-impl(obj) ? null : obj);
    }

    public final boolean b(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "141184696")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("141184696", new Object[]{this, jSONObject})).booleanValue();
        }
        return kotlin.jvm.internal.i.a(jSONObject != null ? jSONObject.getString("bottomBarType") : null, "choice_tab");
    }

    public final boolean c(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1790936792")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1790936792", new Object[]{this, jSONObject})).booleanValue();
        }
        return kotlin.jvm.internal.i.a(jSONObject != null ? jSONObject.getString("customScene") : null, "prime");
    }

    public final boolean d(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "959373515")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("959373515", new Object[]{this, jSONObject})).booleanValue();
        }
        return kotlin.jvm.internal.i.a(jSONObject != null ? jSONObject.getString("customScene") : null, "nnChannel") && kotlin.jvm.internal.i.a(jSONObject != null ? jSONObject.getString("subScene") : null, "freeGiftProduct");
    }

    public final boolean e(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-389738583")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-389738583", new Object[]{this, jSONObject})).booleanValue();
        }
        String string = jSONObject != null ? jSONObject.getString("customScene") : null;
        return kotlin.jvm.internal.i.a(string, "nnChannel") || kotlin.jvm.internal.i.a(string, "fullDis") || kotlin.jvm.internal.i.a(string, "sendMsg");
    }

    public final boolean f(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "493370250")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("493370250", new Object[]{this, jSONObject})).booleanValue();
        }
        return kotlin.jvm.internal.i.a(jSONObject != null ? jSONObject.getString("isNNProductFromShare") : null, "true");
    }

    public final boolean g(@Nullable JSONObject jSONObject) {
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "670838718")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("670838718", new Object[]{this, jSONObject})).booleanValue();
        }
        Boolean bool = (jSONObject == null || (jSONObject2 = jSONObject.getJSONObject("appSwitchInfo")) == null) ? null : jSONObject2.getBoolean("newFusion");
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1512827600")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1512827600", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_config", "isOpenAddCartFixedHeight", "false");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return false;
    }

    public final boolean i(@Nullable JSONObject jSONObject) {
        JSONArray jSONArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-211070917")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-211070917", new Object[]{this, jSONObject})).booleanValue();
        }
        return (jSONObject == null || (jSONArray = jSONObject.getJSONArray("productSKUProperties")) == null || !jSONArray.isEmpty()) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0066  */
    public final boolean j(@Nullable JSONObject jSONObject, boolean z) {
        boolean z2;
        boolean zA;
        JSONObject jSONObject2;
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-341108909")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-341108909", new Object[]{this, jSONObject, Boolean.valueOf(z)})).booleanValue();
        }
        if (i(jSONObject)) {
            z2 = true;
        } else {
            com.aliexpress.android.moduleaisku.util.z zVar = com.aliexpress.android.moduleaisku.util.z.a;
            if (zVar.s1(jSONObject) && z) {
                z2 = true;
            } else {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-633377129")) {
                    zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-633377129", new Object[]{this, jSONObject, Boolean.valueOf(z)})).booleanValue();
                } else {
                    zBooleanValue = zVar.V0(jSONObject) && z;
                }
                if (zBooleanValue) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
        }
        if (z2) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1234386561")) {
                zA = ((Boolean) iSurgeon3.surgeon$dispatch("-1234386561", new Object[]{this, jSONObject})).booleanValue();
            } else {
                zA = kotlin.jvm.internal.i.a((jSONObject == null || (jSONObject2 = jSONObject.getJSONObject("bottomBarExtraInfo")) == null) ? null : jSONObject2.getString("prohibitQuickOrderAndAddToCart"), "true");
            }
            if (!zA) {
                return true;
            }
        }
        return false;
    }
}
