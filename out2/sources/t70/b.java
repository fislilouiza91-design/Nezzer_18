package t70;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import kotlin.g;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    @Nullable
    public final String a(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1958250322") ? (String) iSurgeon.surgeon$dispatch("1958250322", new Object[]{this, jSONObject}) : e(jSONObject, "Find_Similar");
    }

    @Nullable
    public final String b(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-963352703") ? (String) iSurgeon.surgeon$dispatch("-963352703", new Object[]{this, jSONObject}) : e(jSONObject, "unreachableToastText");
    }

    @Nullable
    public final String c(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "671211816") ? (String) iSurgeon.surgeon$dispatch("671211816", new Object[]{this, jSONObject}) : e(jSONObject, "unreachableHeaderIcon");
    }

    @Nullable
    public final String d(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1795262017") ? (String) iSurgeon.surgeon$dispatch("-1795262017", new Object[]{this, jSONObject}) : e(jSONObject, "Find_Similar");
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0036  */
    public final String e(JSONObject jSONObject, String str) {
        String string;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1945309881")) {
            return (String) iSurgeon.surgeon$dispatch("1945309881", new Object[]{this, jSONObject, str});
        }
        if (jSONObject != null) {
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject("i18n");
                if (jSONObject2 == null || (string = jSONObject2.getString(str)) == null || w.E(string)) {
                    string = null;
                }
                obj = Result.constructor-impl(string);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
        } else {
            string = null;
            obj = Result.constructor-impl(string);
        }
        return (String) (Result.isFailure-impl(obj) ? null : obj);
    }
}
