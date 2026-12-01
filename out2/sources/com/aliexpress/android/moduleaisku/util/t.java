package com.aliexpress.android.moduleaisku.util;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.data.bottombar.AISkuBottomBarButtons;
import java.util.List;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class t {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final t a = new t();

    public final boolean a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-306582675") ? ((Boolean) iSurgeon.surgeon$dispatch("-306582675", new Object[]{this, str})).booleanValue() : kotlin.jvm.internal.i.a(str, "choice3_daily");
    }

    public final boolean b(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1653191985")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1653191985", new Object[]{this, jSONObject})).booleanValue();
        }
        Boolean bool = jSONObject != null ? jSONObject.getBoolean("hideShipFrom") : null;
        if (bool == null) {
            return true;
        }
        return bool.booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0030  */
    @Nullable
    public final List<String> c(@Nullable JSONObject jSONObject) {
        String string;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "948947701")) {
            return (List) iSurgeon.surgeon$dispatch("948947701", new Object[]{this, jSONObject});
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

    public final boolean d(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1430885548")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1430885548", new Object[]{this, jSONObject})).booleanValue();
        }
        return g(jSONObject) || e(jSONObject);
    }

    public final boolean e(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1958370964")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1958370964", new Object[]{this, jSONObject})).booleanValue();
        }
        return kotlin.jvm.internal.i.a(jSONObject != null ? jSONObject.getString("bottomBarType") : null, "choice2");
    }

    public final boolean f(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1618989429")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1618989429", new Object[]{this, jSONObject})).booleanValue();
        }
        return false;
    }

    public final boolean g(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-988789941")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-988789941", new Object[]{this, jSONObject})).booleanValue();
        }
        if (!kotlin.jvm.internal.i.a(jSONObject != null ? jSONObject.getString("bottomBarType") : null, "choice3")) {
            if (!kotlin.jvm.internal.i.a(jSONObject != null ? jSONObject.getString("bottomBarType") : null, "choice3_new_user")) {
                return false;
            }
        }
        return true;
    }

    public final boolean h(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "896971588")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("896971588", new Object[]{this, jSONObject})).booleanValue();
        }
        return kotlin.jvm.internal.i.a(jSONObject != null ? jSONObject.getString("bottomBarType") : null, "choice_tab");
    }

    public final boolean i(@Nullable AISkuBottomBarButtons aISkuBottomBarButtons) {
        JSONObject jSONObject;
        AISkuBottomBarButtons.ExtraMap extraMap;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1985307716")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1985307716", new Object[]{this, aISkuBottomBarButtons})).booleanValue();
        }
        if (((aISkuBottomBarButtons == null || (extraMap = aISkuBottomBarButtons.extraMap) == null) ? null : extraMap.followStoreInfo) != null) {
            AISkuBottomBarButtons.ExtraMap extraMap2 = aISkuBottomBarButtons.extraMap;
            if ((extraMap2 == null || (jSONObject = extraMap2.followStoreInfo) == null) ? false : kotlin.jvm.internal.i.a(jSONObject.getBoolean("needFollowStore"), Boolean.TRUE)) {
                return true;
            }
        }
        return false;
    }

    public final boolean j(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-474463284") ? ((Boolean) iSurgeon.surgeon$dispatch("-474463284", new Object[]{this, str})).booleanValue() : kotlin.jvm.internal.i.a(str, "choice3");
    }

    public final boolean k(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "285730455")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("285730455", new Object[]{this, jSONObject})).booleanValue();
        }
        return kotlin.jvm.internal.i.a(jSONObject != null ? jSONObject.getString("bottomBarType") : null, "choice3");
    }

    public final boolean l(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "926011866") ? ((Boolean) iSurgeon.surgeon$dispatch("926011866", new Object[]{this, str})).booleanValue() : kotlin.jvm.internal.i.a(str, "choice2");
    }

    public final boolean m(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1418655175")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1418655175", new Object[]{this, str})).booleanValue();
        }
        return kotlin.jvm.internal.i.a(str, "choice3") || kotlin.jvm.internal.i.a(str, "choice3_new_user");
    }
}
