package com.aliexpress.android.aesearch.recommend.module.jarvis.usecase;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.recommend.module.jarvis.repo.RemoteJarvisDataSource;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import kv1.l;
import kv1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sy.b;
import sy.d;
import sy.e;
import sy.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class JarvisRequestUseCase {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ry.a a;

    @NotNull
    public final kv1.a<String> b;

    @NotNull
    public final kv1.a<Map<String, String>> c;

    @NotNull
    public final kv1.a<String> d;
    public boolean e;

    @NotNull
    public final LinkedHashSet f;

    @NotNull
    public sy.a g;

    @Nullable
    public JSONObject h;

    public JarvisRequestUseCase(int i, kv1.a aVar, kv1.a aVar2) {
        RemoteJarvisDataSource remoteJarvisDataSource = new RemoteJarvisDataSource();
        AnonymousClass1 anonymousClass1 = new kv1.a<String>() { // from class: com.aliexpress.android.aesearch.recommend.module.jarvis.usecase.JarvisRequestUseCase.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final String invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-99579534") ? (String) iSurgeon.surgeon$dispatch("-99579534", new Object[]{this}) : InitSecurityBridge.BLANK_STRING;
            }
        };
        aVar = (i & 4) != 0 ? new kv1.a<Map<String, ? extends String>>() { // from class: com.aliexpress.android.aesearch.recommend.module.jarvis.usecase.JarvisRequestUseCase.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final Map<String, String> invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "2001686978") ? (Map) iSurgeon.surgeon$dispatch("2001686978", new Object[]{this}) : i0.e();
            }
        } : aVar;
        aVar2 = (i & 8) != 0 ? new kv1.a<String>() { // from class: com.aliexpress.android.aesearch.recommend.module.jarvis.usecase.JarvisRequestUseCase.3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final String invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1286623860") ? (String) iSurgeon.surgeon$dispatch("1286623860", new Object[]{this}) : "{}";
            }
        } : aVar2;
        i.f(anonymousClass1, "exposedProductsProvider");
        i.f(aVar, "commonParamsProvider");
        i.f(aVar2, "baseExtraConfigProvider");
        this.a = remoteJarvisDataSource;
        this.b = anonymousClass1;
        this.c = aVar;
        this.d = aVar2;
        this.f = new LinkedHashSet();
        this.g = new sy.a(0, 0);
    }

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "805231433")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("805231433", new Object[]{this});
        }
        JSONObject jSONObject = this.h;
        this.h = null;
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v35, types: [com.aliexpress.android.aesearch.recommend.module.jarvis.usecase.JarvisRequestUseCase$executeRequest$1] */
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
    public final void b(@NotNull final b bVar, @NotNull final l<? super e, kotlin.l> lVar) {
        JSONObject jSONObject;
        d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1736410056")) {
            iSurgeon.surgeon$dispatch("1736410056", new Object[]{this, bVar, lVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "275397190")) {
            dVar = (d) iSurgeon2.surgeon$dispatch("275397190", new Object[]{this, bVar});
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll((Map) this.c.invoke());
            linkedHashMap.put("itemId", bVar.c());
            linkedHashMap.put("scenario", bVar.e());
            linkedHashMap.put("currentPosition", String.valueOf(bVar.b()));
            for (Map.Entry<String, String> entry : bVar.a().entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            JSONObject jSONObject2 = bVar.d().getJSONObject("jarvisItemInfo");
            String jSONString = jSONObject2 != null ? jSONObject2.toJSONString() : "{\"abParam\":\"query\",\"page\":\"\"}";
            i.e(jSONString, "if (jarvisItemInfo != nu…ARVIS_ITEM_INFO\n        }");
            linkedHashMap.put("jarvisItemInfo", jSONString);
            Object obj = bVar.d().get("jarvisMap");
            String jSONString2 = obj != null ? JSON.toJSONString(obj) : InitSecurityBridge.BLANK_STRING;
            i.e(jSONString2, "if (jarvisMap != null) {…\n            \"\"\n        }");
            linkedHashMap.put("currentProduct", jSONString2);
            JSONObject jSONObject3 = this.h;
            if (jSONObject3 != null) {
                String jSONString3 = jSONObject3.toJSONString();
                i.e(jSONString3, "expInfo.toJSONString()");
                linkedHashMap.put("jarvisExpInfo", jSONString3);
            }
            JSONObject jSONObject4 = new JSONObject();
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("times", Integer.valueOf(this.g.b()));
            jSONObject5.put("lastPosition", Integer.valueOf(this.g.a()));
            jSONObject4.put("queryInfo", jSONObject5);
            String jSONString4 = jSONObject4.toJSONString();
            i.e(jSONString4, "historyJson.toJSONString()");
            linkedHashMap.put("insertHistory", jSONString4);
            try {
                jSONObject = JSON.parseObject((String) this.d.invoke());
            } catch (Throwable unused) {
                jSONObject = new JSONObject();
            }
            String str = (String) this.b.invoke();
            if (str.length() > 0) {
                i.e(jSONObject, "extraConfigBase");
                jSONObject.put("prePageExposureProducts", str);
            }
            String jSONString5 = jSONObject.toJSONString();
            i.e(jSONString5, "extraConfigBase.toJSONString()");
            linkedHashMap.put("extraConfig", jSONString5);
            linkedHashMap.put("currentItemList", InitSecurityBridge.BLANK_STRING);
            linkedHashMap.put("recommendInfo", InitSecurityBridge.BLANK_STRING);
            dVar = new d(linkedHashMap, 15);
        }
        this.a.a(dVar, new q<JSONObject, Integer, String, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.jarvis.usecase.JarvisRequestUseCase$executeRequest$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(3);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                invoke((JSONObject) obj2, ((Number) obj3).intValue(), (String) obj4);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable JSONObject jSONObject6, int i, @NotNull String str2) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "418416399")) {
                    iSurgeon3.surgeon$dispatch("418416399", new Object[]{this, jSONObject6, Integer.valueOf(i), str2});
                    return;
                }
                i.f(str2, "<anonymous parameter 2>");
                if (jSONObject6 == null || i != 0) {
                    this.this$0.d();
                    lVar.invoke((Object) null);
                    return;
                }
                e eVarF = this.this$0.f(jSONObject6);
                if (eVarF == null) {
                    this.this$0.d();
                    lVar.invoke((Object) null);
                } else {
                    this.this$0.e(eVarF, bVar.b());
                    lVar.invoke(eVarF);
                }
            }
        });
    }

    public final void c(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1117666530")) {
            iSurgeon.surgeon$dispatch("-1117666530", new Object[]{this, str});
            return;
        }
        i.f(str, "productId");
        this.e = true;
        this.f.add(str);
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1420014759")) {
            iSurgeon.surgeon$dispatch("-1420014759", new Object[]{this});
        } else {
            this.e = false;
        }
    }

    public final void e(@NotNull e eVar, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "657090110")) {
            iSurgeon.surgeon$dispatch("657090110", new Object[]{this, eVar, Integer.valueOf(i)});
            return;
        }
        this.e = false;
        this.g = new sy.a(this.g.b() + 1, i);
        this.h = eVar.b();
    }

    @Nullable
    public final e f(@Nullable JSONObject jSONObject) {
        JSONArray jSONArray;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        String string;
        JSONArray jSONArray2;
        String str;
        f fVar;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1211885006")) {
            return (e) iSurgeon.surgeon$dispatch("1211885006", new Object[]{this, jSONObject});
        }
        JSONObject jSONObject4 = jSONObject.getJSONObject("body");
        if (jSONObject4 != null && (jSONArray = jSONObject4.getJSONArray("result")) != null && !jSONArray.isEmpty() && (jSONObject2 = jSONArray.getJSONObject(0)) != null && (jSONObject3 = jSONObject2.getJSONObject("info")) != null && (string = jSONObject3.getString("tItemType")) != null && string.length() != 0 && (jSONArray2 = jSONObject2.getJSONArray("templates")) != null) {
            int size = jSONArray2.size();
            while (true) {
                str = InitSecurityBridge.BLANK_STRING;
                if (i >= size) {
                    fVar = null;
                    break;
                }
                JSONObject jSONObject5 = jSONArray2.getJSONObject(i);
                if (jSONObject5 != null && i.a(jSONObject5.getString("templateName"), string)) {
                    String string2 = jSONObject5.getString("templateName");
                    if (string2 == null) {
                        string2 = InitSecurityBridge.BLANK_STRING;
                    }
                    String string3 = jSONObject5.getString("version");
                    if (string3 == null) {
                        string3 = InitSecurityBridge.BLANK_STRING;
                    }
                    String string4 = jSONObject5.getString(DialogData.ActionBtn.ACTION_URL);
                    if (string4 == null) {
                        string4 = InitSecurityBridge.BLANK_STRING;
                    }
                    fVar = new f(string2, string3, string4);
                    break;
                }
                i++;
            }
            if (fVar != null) {
                String string5 = jSONObject2.getString("position");
                if (string5 != null) {
                    str = string5;
                }
                return new e(jSONObject3, fVar, str, jSONObject2.getJSONObject("jarvisExpInfo"));
            }
        }
        return null;
    }

    public final boolean g(int i, @Nullable String str, @Nullable String str2, @NotNull Map map) {
        String str3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1654399960")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1654399960", new Object[]{this, str, Integer.valueOf(i), str2, map})).booleanValue();
        }
        i.f(map, "extInfo");
        return (str == null || str.length() == 0 || i < 0 || str2 == null || str2.length() == 0 || (str3 = (String) map.get("streamId")) == null || str3.length() == 0 || this.f.contains(str) || this.e) ? false : true;
    }
}
