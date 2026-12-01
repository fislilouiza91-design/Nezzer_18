package com.aliexpress.android.aeflash.reach;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.utils.e;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.taobao.orange.GlobalOrange;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0002J\u0018\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u0018\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n¨\u0006\r"}, d2 = {"Lcom/aliexpress/android/aeflash/reach/TRRuleParser;", InitSecurityBridge.BLANK_STRING, "()V", "getTRRuleList", "Ljava/util/ArrayList;", "Lcom/aliexpress/android/aeflash/reach/TRRule;", "it", InitSecurityBridge.BLANK_STRING, "parsTRRulesFromApi", AHEWrapperView.DATA, InitSecurityBridge.BLANK_STRING, "parseTRRules", "Companion", "ae-sre-flash_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class TRRuleParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static Gson mGson = new GsonBuilder().registerTypeAdapter(JSONObject.class, new JsonDeserializer<JSONObject>() { // from class: com.aliexpress.android.aeflash.reach.TRRuleParser$Companion$mGson$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public JSONObject deserialize(@Nullable JsonElement json, @Nullable Type typeOfT, @Nullable JsonDeserializationContext context) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "617203773")) {
                return (JSONObject) iSurgeon.surgeon$dispatch("617203773", new Object[]{this, json, typeOfT, context});
            }
            return (json != null && json.isJsonObject()) ? new JSONObject(json.toString()) : new JSONObject();
        }
    }).create();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/aliexpress/android/aeflash/reach/TRRuleParser$Companion;", InitSecurityBridge.BLANK_STRING, "()V", "mGson", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "getMGson", "()Lcom/google/gson/Gson;", "setMGson", "(Lcom/google/gson/Gson;)V", "ae-sre-flash_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Gson getMGson() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-361699608") ? (Gson) iSurgeon.surgeon$dispatch("-361699608", new Object[]{this}) : TRRuleParser.mGson;
        }

        public final void setMGson(Gson gson) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-765380854")) {
                iSurgeon.surgeon$dispatch("-765380854", new Object[]{this, gson});
            } else {
                TRRuleParser.mGson = gson;
            }
        }

        private Companion() {
        }
    }

    private final ArrayList<TRRule> getTRRuleList(List<? extends TRRule> it) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-833491737")) {
            return (ArrayList) iSurgeon.surgeon$dispatch("-833491737", new Object[]{this, it});
        }
        ArrayList<TRRule> arrayList = new ArrayList<>(it.size());
        for (TRRule tRRule : it) {
            if (!TextUtils.isEmpty(tRRule.activityId) && !TextUtils.isEmpty(tRRule.scene) && tRRule.commandObj != null && tRRule.fatigueRule != null) {
                arrayList.add(tRRule);
            }
        }
        return arrayList;
    }

    @Nullable
    public final List<TRRule> parsTRRulesFromApi(@Nullable String data) {
        TRRuleResponse tRRuleResponse;
        TRRuleResponseBody tRRuleResponseBody;
        List<TRRule> list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-449986714")) {
            return (List) iSurgeon.surgeon$dispatch("-449986714", new Object[]{this, data});
        }
        if (data == null || (tRRuleResponse = (TRRuleResponse) mGson.fromJson(data, TRRuleResponse.class)) == null || (tRRuleResponseBody = tRRuleResponse.body) == null || (list = tRRuleResponseBody.activities) == null) {
            return null;
        }
        return getTRRuleList(list);
    }

    @Nullable
    public final List<TRRule> parseTRRules(@Nullable String data) {
        TRRuleResponseBody tRRuleResponseBody;
        List<String> list;
        List<TRRule> list2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1923016573")) {
            return (List) iSurgeon.surgeon$dispatch("-1923016573", new Object[]{this, data});
        }
        if (data == null) {
            return null;
        }
        try {
            tRRuleResponseBody = (TRRuleResponseBody) mGson.fromJson(data, TRRuleResponseBody.class);
        } catch (Exception e) {
            e.a.a("TRRuleParser", " on Parse Rule: ", e);
            tRRuleResponseBody = null;
        }
        if (tRRuleResponseBody == null || (list = tRRuleResponseBody.activeUser) == null || !list.contains(GlobalOrange.deviceId) || (list2 = tRRuleResponseBody.activities) == null) {
            return null;
        }
        return getTRRuleList(list2);
    }
}
