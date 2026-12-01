package ga;

import android.util.Log;
import com.alibaba.aliexpress.android.search.core.net.bean.error.ResultError;
import com.alibaba.aliexpress.android.search.core.net.datasource.ListStyle;
import com.alibaba.aliexpress.android.search.core.net.parse.NetResultParse$parseCommonSingleResult$1$1;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.s;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import w9.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nNetResultParse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetResultParse.kt\ncom/alibaba/aliexpress/android/search/core/net/parse/NetResultParse\n+ 2 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,173:1\n23#2,5:174\n23#2,5:179\n23#2,5:184\n23#2,5:189\n23#2,5:194\n23#2,5:199\n23#2,5:204\n*S KotlinDebug\n*F\n+ 1 NetResultParse.kt\ncom/alibaba/aliexpress/android/search/core/net/parse/NetResultParse\n*L\n60#1:174,5\n62#1:179,5\n71#1:184,5\n78#1:189,5\n108#1:194,5\n118#1:199,5\n130#1:204,5\n*E\n"})
public abstract class a<T extends w9.b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final b f13590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final AtomicReference<T> f13591b = new AtomicReference<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final AtomicReference<T> f13592c = new AtomicReference<>();

    public a(@NotNull b bVar) {
        this.f13590a = bVar;
    }

    public void a(@NotNull Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2019638357")) {
            iSurgeon.surgeon$dispatch("2019638357", new Object[]{this, exc});
        } else if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
            exc.getMessage();
        }
    }

    @Nullable
    public final T b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-840967578") ? (T) iSurgeon.surgeon$dispatch("-840967578", new Object[]{this}) : this.f13592c.get();
    }

    @NotNull
    public final b c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-338468022") ? (b) iSurgeon.surgeon$dispatch("-338468022", new Object[]{this}) : this.f13590a;
    }

    @Nullable
    public final T d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-229284772")) {
            return (T) iSurgeon.surgeon$dispatch("-229284772", new Object[]{this});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1552734814")) {
            return (T) iSurgeon2.surgeon$dispatch("1552734814", new Object[]{this});
        }
        T t7 = this.f13591b.get();
        if (t7 == null) {
            synchronized (this) {
                try {
                    t7 = this.f13591b.get();
                    if (t7 == null) {
                        t7 = (T) e();
                        this.f13591b.set(t7);
                    }
                    l lVar = l.a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return t7;
    }

    @NotNull
    public abstract T e();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v24, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r13v25, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r13v28, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r13v38 */
    /* JADX WARN: Type inference failed for: r13v39 */
    /* JADX WARN: Type inference failed for: r3v8, types: [w9.b] */
    @Nullable
    public final T f(@Nullable JSONObject jSONObject) {
        w9.b bVarD;
        w9.b bVarD2;
        String finished;
        JSONObject jSONObject2;
        JSONArray jSONArray;
        Integer numH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "666707354")) {
            return (T) iSurgeon.surgeon$dispatch("666707354", new Object[]{this, jSONObject});
        }
        k();
        tb.a aVar = tb.a.f16105a;
        if (!aVar.a()) {
            Log.isLoggable("SearchFlowLog", 2);
        }
        w9.b bVarD3 = d();
        if (bVarD3 != null) {
            bVarD3.setParseStartTime(System.currentTimeMillis());
        }
        if (g(jSONObject)) {
            return (T) d();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2009868226")) {
            return (T) iSurgeon2.surgeon$dispatch("2009868226", new Object[]{this, jSONObject});
        }
        if (jSONObject != null) {
            JSONObject jSONObject3 = jSONObject.getJSONObject("mods");
            JSONObject jSONObject4 = jSONObject.getJSONObject("pageInfo");
            JSONObject jSONObject5 = jSONObject.getJSONObject("modsStyle");
            this.f13590a.e(d(), jSONObject);
            NetResultParse$parseCommonSingleResult$1$1 netResultParse$parseCommonSingleResult$1$1 = new p<JSONObject, JSONObject, Object>() { // from class: com.alibaba.aliexpress.android.search.core.net.parse.NetResultParse$parseCommonSingleResult$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Nullable
                public final Object invoke(@NotNull JSONObject jSONObject6, @NotNull JSONObject jSONObject7) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "609100841")) {
                        return iSurgeon3.surgeon$dispatch("609100841", new Object[]{this, jSONObject6, jSONObject7});
                    }
                    i.f(jSONObject6, "info");
                    i.f(jSONObject7, "style");
                    return jSONObject6.put("modsStyle", (Object) jSONObject7);
                }
            };
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-199753709")) {
                iSurgeon3.surgeon$dispatch("-199753709", new Object[]{this, jSONObject4, jSONObject5, netResultParse$parseCommonSingleResult$1$1});
            } else if (jSONObject4 != null && jSONObject5 != null) {
                netResultParse$parseCommonSingleResult$1$1.invoke(jSONObject4, jSONObject5);
            }
            map = 0;
            ?? map = 0;
            if (jSONObject3 == null || jSONObject4 == null) {
                w9.b bVarD4 = d();
                if ((bVarD4 != null ? bVarD4.getResultError() : null) == null) {
                    String str = "data null exception";
                    if (jSONObject3 != null && jSONObject4 == null) {
                        str = "pageInfo null exception";
                    }
                    ResultError resultError = new ResultError(5, str);
                    w9.b bVarD5 = d();
                    if (bVarD5 != null) {
                        bVarD5.setResultError(resultError);
                    }
                }
                return (T) d();
            }
            w9.b bVarD6 = d();
            if (bVarD6 != null) {
                bVarD6.setSuccess(!jSONObject3.isEmpty());
            }
            if ((aVar.a() || Log.isLoggable("SearchFlowLog", 2)) && (bVarD = d()) != null) {
                bVarD.getFinished();
            }
            w9.b bVarD7 = d();
            if (bVarD7 != null) {
                ListStyle listStyleStringToStyle = ListStyle.stringToStyle(jSONObject4.getString("displayStyle"));
                i.e(listStyleStringToStyle, "stringToStyle(newPageInf…etString(\"displayStyle\"))");
                bVarD7.setListStyle(listStyleStringToStyle);
            }
            w9.b bVarD8 = d();
            if (bVarD8 != null) {
                bVarD8.setResearched(jSONObject4.getString("researched"));
            }
            w9.b bVarD9 = d();
            if (bVarD9 != null) {
                bVarD9.setColumn(jSONObject4.containsKey("column") ? jSONObject4.getIntValue("column") : 2);
            }
            w9.b bVarD10 = d();
            if (bVarD10 != null) {
                String string = jSONObject4.getString("page");
                bVarD10.setPage((string == null || (numH = s.h(string)) == null) ? 1 : numH.intValue());
            }
            ?? D = d();
            if (D != 0) {
                JSONArray jSONArray2 = jSONObject4.getJSONArray("pageTraceArgs");
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "1304207048")) {
                    map = (Map) iSurgeon4.surgeon$dispatch("1304207048", new Object[]{this, jSONArray2});
                } else if (jSONArray2 != null && jSONArray2.size() != 0) {
                    map = new HashMap();
                    int size = jSONArray2.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        JSONObject jSONObject6 = jSONArray2.getJSONObject(i10);
                        if (jSONObject6 != null) {
                            String string2 = jSONObject6.getString("key");
                            String string3 = jSONObject6.getString("value");
                            i.e(string2, "key");
                            i.e(string3, "value");
                            map.put(string2, string3);
                        }
                    }
                }
                D.setPageTraceArgs(map);
            }
            if ((tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) && (bVarD2 = d()) != null) {
                bVarD2.getFinished();
            }
            w9.b bVarD11 = d();
            if (bVarD11 != null && (finished = bVarD11.getFinished()) != null && finished.equals("false") && (jSONObject2 = jSONObject3.getJSONObject("itemList")) != null && (jSONArray = jSONObject2.getJSONArray("content")) != null && jSONArray.size() == 0) {
                w9.b bVarD12 = d();
                if (bVarD12 != null) {
                    bVarD12.setResultError(new ResultError(9, "itemList empty exception"));
                }
                return (T) d();
            }
        }
        if (!tb.a.f16105a.a()) {
            Log.isLoggable("SearchFlowLog", 2);
        }
        return (T) d();
    }

    public final boolean g(@Nullable JSONObject jSONObject) {
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1277343934")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1277343934", new Object[]{this, jSONObject})).booleanValue();
        }
        String string = jSONObject != null ? jSONObject.getString("requestErrorMsg") : null;
        if (jSONObject != null && jSONObject.size() != 0 && (string == null || string.length() == 0)) {
            return false;
        }
        if (string != null) {
            w9.b bVarD = d();
            if (bVarD != null) {
                bVarD.setResultError(new ResultError(1, string));
            }
        } else {
            w9.b bVarD2 = d();
            if (bVarD2 != null) {
                bVarD2.setResultError(new ResultError(5, "null"));
            }
        }
        if (jSONObject != null && (jSONObject2 = jSONObject.getJSONObject("extraError")) != null) {
            w9.b bVarD3 = d();
            ResultError resultError = bVarD3 != null ? bVarD3.getResultError() : null;
            if (resultError != null) {
                resultError.setExtraError(jSONObject2);
            }
        }
        return true;
    }

    @Nullable
    public T h(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1582334095")) {
            return (T) iSurgeon.surgeon$dispatch("1582334095", new Object[]{this, jSONObject});
        }
        try {
            tb.a aVar = tb.a.f16105a;
            if (!aVar.a()) {
                Log.isLoggable("SearchFlowLog", 2);
            }
            T t7 = (T) i(jSONObject);
            aVar.a();
            return t7;
        } catch (Exception e10) {
            a(e10);
            return null;
        }
    }

    @Nullable
    public abstract T i(@Nullable JSONObject jSONObject);

    public final void j(@Nullable T t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-118180972")) {
            iSurgeon.surgeon$dispatch("-118180972", new Object[]{this, t7});
        } else {
            this.f13592c.set(t7);
        }
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2037370462")) {
            iSurgeon.surgeon$dispatch("2037370462", new Object[]{this, null});
        } else {
            this.f13591b.set(null);
        }
    }
}
