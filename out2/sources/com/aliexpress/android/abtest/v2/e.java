package com.aliexpress.android.abtest.v2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.abtest.UTABTest;
import com.aliexpress.android.abtest.VariationSet;
import com.aliexpress.android.abtest.internal.bucketing.DefaultVariation;
import com.aliexpress.android.abtest.internal.bucketing.DefaultVariationSet;
import com.aliexpress.android.abtest.v2.model.ExperimentServerTrackPO;
import com.aliexpress.android.abtest.v2.model.NewExperimentItem;
import com.aliexpress.android.abtest.v2.model.NewExperimentResult;
import com.aliexpress.android.abtest.v2.track.NewAbTrackManager;
import com.aliexpress.android.abtest.v2.track.NewExperimentTrack;
import com.aliexpress.android.abtest.v2.track.NewTrackPlugin;
import com.aliexpress.app.AEApp;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SuppressLint({"StaticFieldLeak"})
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static b b;

    @Nullable
    public static Context c;

    @NotNull
    public static final e a = new e();

    @NotNull
    public static final ConcurrentHashMap<String, NewExperimentItem> d = new ConcurrentHashMap<>();

    @NotNull
    public static final ConcurrentHashMap<String, JSONObject> e = new ConcurrentHashMap<>();

    public static void a(String str) {
        String strOptString;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2100861423")) {
            iSurgeon.surgeon$dispatch("-2100861423", new Object[]{str});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1790326380")) {
            ((Boolean) iSurgeon2.surgeon$dispatch("1790326380", new Object[]{str})).getClass();
            return;
        }
        if (str == null || w.E(str)) {
            return;
        }
        if (t.t(str, "{", false) || t.l(str, "}", false)) {
            try {
                strOptString = new org.json.JSONObject(str).optString("dataTrack");
            } catch (Throwable th) {
                bu.b.h("SingleExperimentSDK", i.l(str, "服务端实验配置格式不合法！内容="), th);
                strOptString = str;
            }
        } else {
            strOptString = str;
        }
        List<ExperimentServerTrackPO> list = (List) bu.a.a(strOptString, new TypeReference<List<? extends ExperimentServerTrackPO>>() { // from class: com.aliexpress.android.abtest.v2.SingleExperimentSDK$addActiveTrackFromMtop$experimentServerTrackPOs$1
        }.getType());
        if (list == null || list.isEmpty()) {
            i.l(str, "服务端实验埋点规则格式非法！内容=");
            return;
        }
        for (ExperimentServerTrackPO experimentServerTrackPO : list) {
            NewExperimentItem newExperimentItem = new NewExperimentItem();
            NewExperimentResult newExperimentResult = new NewExperimentResult();
            newExperimentItem.component = experimentServerTrackPO.component;
            newExperimentItem.module = experimentServerTrackPO.module;
            newExperimentResult.releaseId = experimentServerTrackPO.releaseId;
            newExperimentResult.bucketId = experimentServerTrackPO.bucketId;
            try {
                JSONArray array = JSON.parseArray(experimentServerTrackPO.trackConfigs);
                if (array != null && !array.isEmpty()) {
                    Object obj2 = array.get(0);
                    String string = null;
                    JSONObject jSONObject = obj2 instanceof JSONObject ? (JSONObject) obj2 : null;
                    NewExperimentTrack newExperimentTrack = new NewExperimentTrack();
                    if (jSONObject != null) {
                        string = jSONObject.getString("pageNames");
                    }
                    newExperimentTrack.pageNames = JSON.parseArray(string, String.class);
                    l lVar = l.a;
                    newExperimentResult.track = newExperimentTrack;
                }
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th2) {
                obj = Result.constructor-impl(g.a(th2));
            }
            if (Result.exceptionOrNull-impl(obj) != null) {
                return;
            }
            newExperimentItem.id = experimentServerTrackPO.experimentId;
            newExperimentItem.result = newExperimentResult;
            NewAbTrackManager.a.a(newExperimentItem);
        }
    }

    public static void b(NewExperimentItem newExperimentItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "130527678")) {
            iSurgeon.surgeon$dispatch("130527678", new Object[]{newExperimentItem, null});
        } else {
            NewAbTrackManager.a.a(newExperimentItem);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bb  */
    @JvmStatic
    @Nullable
    public static final VariationSet c(@Nullable String str, @Nullable String str2, @Nullable Map map) {
        NewExperimentItem newExperimentItem;
        boolean zBooleanValue;
        JSONObject jSONObject;
        Object obj;
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1898409437")) {
            return (VariationSet) iSurgeon.surgeon$dispatch("1898409437", new Object[]{str, str2, map, null});
        }
        e eVar = a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2020870687")) {
            newExperimentItem = (NewExperimentItem) iSurgeon2.surgeon$dispatch("-2020870687", new Object[]{eVar, str, str2, map});
        } else {
            String strG = eVar.g(str, str2);
            ConcurrentHashMap<String, NewExperimentItem> concurrentHashMap = d;
            newExperimentItem = concurrentHashMap.get(strG);
            if (newExperimentItem == null && (jSONObject = e.get(strG)) != null) {
                try {
                    obj = Result.constructor-impl((NewExperimentItem) JSON.parseObject(jSONObject.toJSONString(), NewExperimentItem.class));
                } catch (Throwable th) {
                    obj = Result.constructor-impl(g.a(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                newExperimentItem = (NewExperimentItem) obj;
                if (newExperimentItem != null) {
                    concurrentHashMap.put(strG, newExperimentItem);
                }
            }
            if (newExperimentItem != null) {
                NewExperimentResult newExperimentResult = newExperimentItem.result;
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1082485662")) {
                    zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("1082485662", new Object[]{eVar, newExperimentResult})).booleanValue();
                } else if (newExperimentResult == null) {
                    zBooleanValue = false;
                } else {
                    long jA = bu.c.a();
                    if (jA < newExperimentResult.beginTime || jA > newExperimentResult.endTime) {
                        zBooleanValue = false;
                    } else {
                        zBooleanValue = true;
                    }
                }
                if (!zBooleanValue) {
                    newExperimentItem = null;
                } else if (!c.a.a(newExperimentItem, map)) {
                    i.l(newExperimentItem, "experiment is not meet condition ");
                    newExperimentItem = null;
                }
            } else {
                newExperimentItem = null;
            }
        }
        if (newExperimentItem != null) {
            NewExperimentResult newExperimentResult2 = newExperimentItem.result;
            Long lValueOf = newExperimentResult2 == null ? null : Long.valueOf(newExperimentResult2.releaseId);
            NewExperimentResult newExperimentResult3 = newExperimentItem.result;
            Long lValueOf2 = newExperimentResult3 == null ? null : Long.valueOf(newExperimentResult3.bucketId);
            if (lValueOf != null && lValueOf2 != null) {
                bu.e.a(new d(newExperimentItem, 0));
                long jLongValue = lValueOf.longValue();
                long jLongValue2 = lValueOf2.longValue();
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-1446699730")) {
                    return (DefaultVariationSet) iSurgeon4.surgeon$dispatch("-1446699730", new Object[]{eVar, newExperimentItem, lValueOf, lValueOf2});
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                NewExperimentResult newExperimentResult4 = newExperimentItem.result;
                if (newExperimentResult4 != null && (jSONObject2 = newExperimentResult4.variations) != null) {
                    for (Map.Entry entry : jSONObject2.entrySet()) {
                        String str3 = (String) entry.getKey();
                        Object value = entry.getValue();
                        i.e(str3, "key");
                        linkedHashMap.put(str3, new DefaultVariation(str3, value.toString()));
                    }
                }
                return new DefaultVariationSet(newExperimentItem.id, jLongValue, jLongValue2, linkedHashMap);
            }
        }
        return null;
    }

    @JvmStatic
    public static final void d(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1488242266")) {
            iSurgeon.surgeon$dispatch("1488242266", new Object[]{str});
        } else {
            bu.e.a(new at0.b(str, 1));
        }
    }

    @Nullable
    public final String e() {
        Object obj;
        Object obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "714894303")) {
            return (String) iSurgeon.surgeon$dispatch("714894303", new Object[]{this});
        }
        b bVar = b;
        if (bVar == null) {
            i.o("repo");
            throw null;
        }
        try {
            obj = Result.constructor-impl(JSON.parseObject(bVar.a()));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject == null) {
            obj2 = Result.constructor-impl(string);
        } else {
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject("single");
                String string = jSONObject2 == null ? null : jSONObject2.getString("sign");
                obj2 = Result.constructor-impl(string);
            } catch (Throwable th2) {
                obj2 = Result.constructor-impl(g.a(th2));
            }
        }
        return (String) (Result.isFailure-impl(obj2) ? null : obj2);
    }

    @Nullable
    public final Context f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-185586829") ? (Context) iSurgeon.surgeon$dispatch("-185586829", new Object[]{this}) : c;
    }

    public final String g(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1432008505")) {
            return (String) iSurgeon.surgeon$dispatch("-1432008505", new Object[]{this, str, str2});
        }
        return ((Object) str) + "##" + ((Object) str2);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void h(@NotNull AEApp aEApp) {
        Object obj;
        Object obj2;
        Object obj3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-871043452")) {
            iSurgeon.surgeon$dispatch("-871043452", new Object[]{this, aEApp});
            return;
        }
        i.f(aEApp, "context");
        c = aEApp.getApplicationContext();
        b = new b(aEApp);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-733155352")) {
            iSurgeon2.surgeon$dispatch("-733155352", new Object[0]);
        } else {
            b bVar = b;
            if (bVar == null) {
                i.o("repo");
                throw null;
            }
            try {
                obj = Result.constructor-impl(JSON.parseObject(bVar.a()));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject != null) {
                try {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("single");
                    JSONArray jSONArray = jSONObject2 == null ? null : jSONObject2.getJSONArray(PhotoPickerActivity.PHOTO_PICKER_LIST);
                    Integer numValueOf = jSONObject2 == null ? null : Integer.valueOf(jSONObject2.getIntValue("code"));
                    if (jSONArray != null) {
                        if (numValueOf == null || numValueOf.intValue() != 20002) {
                            a.j(jSONArray);
                            obj2 = Result.constructor-impl(l.a);
                            if (Result.exceptionOrNull-impl(obj2) != null) {
                                b bVar2 = b;
                                if (bVar2 == null) {
                                    i.o("repo");
                                    throw null;
                                }
                                bVar2.b(null);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    obj2 = Result.constructor-impl(g.a(th2));
                }
            }
        }
        try {
            a aVar = new a();
            zx1.c.a aVar2 = zx1.c.a;
            zx1.c.a = new zx1.c.a(aVar);
            obj3 = Result.constructor-impl(l.a);
        } catch (Throwable th3) {
            obj3 = Result.constructor-impl(g.a(th3));
        }
        Result.exceptionOrNull-impl(obj3);
        NewTrackPlugin.a.a();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-2025632762")) {
            iSurgeon3.surgeon$dispatch("-2025632762", new Object[]{this, aEApp});
        } else {
            try {
                l2.a.b(aEApp).d(new Intent(UTABTest.ACTION_INITIALIZE_COMPLETE));
            } catch (Throwable unused) {
            }
        }
    }

    public final void i(@Nullable JSONObject jSONObject) {
        Object obj;
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1014972142")) {
            iSurgeon.surgeon$dispatch("1014972142", new Object[]{this, jSONObject});
            return;
        }
        if (jSONObject == null) {
            jSONObject2 = null;
        } else {
            try {
                jSONObject2 = jSONObject.getJSONObject(AHEWrapperView.DATA);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
        }
        JSONObject jSONObject3 = jSONObject2 == null ? null : jSONObject2.getJSONObject("single");
        JSONArray jSONArray = jSONObject3 == null ? null : jSONObject3.getJSONArray(PhotoPickerActivity.PHOTO_PICKER_LIST);
        Integer numValueOf = jSONObject3 == null ? null : Integer.valueOf(jSONObject3.getIntValue("code"));
        if (jSONArray != null) {
            if (numValueOf != null && numValueOf.intValue() == 20002) {
                return;
            }
            a.j(jSONArray);
            b bVar = b;
            if (bVar == null) {
                i.o("repo");
                throw null;
            }
            bVar.b(jSONObject2.toJSONString());
            obj = Result.constructor-impl(l.a);
            Result.exceptionOrNull-impl(obj);
        }
    }

    public final void j(JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1173874047")) {
            iSurgeon.surgeon$dispatch("1173874047", new Object[]{this, jSONArray});
            return;
        }
        d.clear();
        ConcurrentHashMap<String, JSONObject> concurrentHashMap = e;
        concurrentHashMap.clear();
        for (Object obj : jSONArray) {
            e eVar = a;
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
            }
            JSONObject jSONObject = (JSONObject) obj;
            ISurgeon iSurgeon2 = $surgeonFlag;
            concurrentHashMap.put(InstrumentAPI.support(iSurgeon2, "106353839") ? (String) iSurgeon2.surgeon$dispatch("106353839", new Object[]{eVar, jSONObject}) : eVar.g(jSONObject.getString("c"), jSONObject.getString("m")), (JSONObject) obj);
        }
    }
}
