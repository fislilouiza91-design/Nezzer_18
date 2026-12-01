package com.aliexpress.android.aesearch.recommend.module.jarvis.usecase;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.recommend.module.jarvis.repo.RemoteJarvisDataSource;
import com.taobao.accs.common.Constants;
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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ry.a f19054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final kv1.a<String> f19055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final kv1.a<Map<String, String>> f19056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final kv1.a<String> f19057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f19058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final LinkedHashSet f19059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public sy.a f19060g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public JSONObject f19061h;

    public JarvisRequestUseCase(int i12, kv1.a commonParamsProvider, kv1.a baseExtraConfigProvider) {
        RemoteJarvisDataSource remoteJarvisDataSource = new RemoteJarvisDataSource();
        AnonymousClass1 exposedProductsProvider = new kv1.a<String>() { // from class: com.aliexpress.android.aesearch.recommend.module.jarvis.usecase.JarvisRequestUseCase.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // kv1.a
            @NotNull
            public final String invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-99579534") ? (String) iSurgeon.surgeon$dispatch("-99579534", new Object[]{this}) : "";
            }
        };
        commonParamsProvider = (i12 & 4) != 0 ? new kv1.a<Map<String, ? extends String>>() { // from class: com.aliexpress.android.aesearch.recommend.module.jarvis.usecase.JarvisRequestUseCase.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // kv1.a
            @NotNull
            public final Map<String, ? extends String> invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "2001686978") ? (Map) iSurgeon.surgeon$dispatch("2001686978", new Object[]{this}) : i0.e();
            }
        } : commonParamsProvider;
        baseExtraConfigProvider = (i12 & 8) != 0 ? new kv1.a<String>() { // from class: com.aliexpress.android.aesearch.recommend.module.jarvis.usecase.JarvisRequestUseCase.3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // kv1.a
            @NotNull
            public final String invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1286623860") ? (String) iSurgeon.surgeon$dispatch("1286623860", new Object[]{this}) : "{}";
            }
        } : baseExtraConfigProvider;
        i.f(exposedProductsProvider, "exposedProductsProvider");
        i.f(commonParamsProvider, "commonParamsProvider");
        i.f(baseExtraConfigProvider, "baseExtraConfigProvider");
        this.f19054a = remoteJarvisDataSource;
        this.f19055b = exposedProductsProvider;
        this.f19056c = commonParamsProvider;
        this.f19057d = baseExtraConfigProvider;
        this.f19059f = new LinkedHashSet();
        this.f19060g = new sy.a(0, 0);
    }

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "805231433")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("805231433", new Object[]{this});
        }
        JSONObject jSONObject = this.f19061h;
        this.f19061h = null;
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
        JSONObject extraConfigBase;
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
            linkedHashMap.putAll(this.f19056c.invoke());
            linkedHashMap.put("itemId", bVar.c());
            linkedHashMap.put("scenario", bVar.e());
            linkedHashMap.put("currentPosition", String.valueOf(bVar.b()));
            for (Map.Entry<String, String> entry : bVar.a().entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            JSONObject jSONObject = bVar.d().getJSONObject("jarvisItemInfo");
            String jSONString = jSONObject != null ? jSONObject.toJSONString() : "{\"abParam\":\"query\",\"page\":\"\"}";
            i.e(jSONString, "if (jarvisItemInfo != nu…ARVIS_ITEM_INFO\n        }");
            linkedHashMap.put("jarvisItemInfo", jSONString);
            Object obj = bVar.d().get("jarvisMap");
            String jSONString2 = obj != null ? JSON.toJSONString(obj) : "";
            i.e(jSONString2, "if (jarvisMap != null) {…\n            \"\"\n        }");
            linkedHashMap.put("currentProduct", jSONString2);
            JSONObject jSONObject2 = this.f19061h;
            if (jSONObject2 != null) {
                String jSONString3 = jSONObject2.toJSONString();
                i.e(jSONString3, "expInfo.toJSONString()");
                linkedHashMap.put("jarvisExpInfo", jSONString3);
            }
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(Constants.KEY_TIMES, Integer.valueOf(this.f19060g.b()));
            jSONObject4.put("lastPosition", Integer.valueOf(this.f19060g.a()));
            jSONObject3.put("queryInfo", jSONObject4);
            String jSONString4 = jSONObject3.toJSONString();
            i.e(jSONString4, "historyJson.toJSONString()");
            linkedHashMap.put("insertHistory", jSONString4);
            try {
                extraConfigBase = JSON.parseObject(this.f19057d.invoke());
            } catch (Throwable unused) {
                extraConfigBase = new JSONObject();
            }
            String strInvoke = this.f19055b.invoke();
            if (strInvoke.length() > 0) {
                i.e(extraConfigBase, "extraConfigBase");
                extraConfigBase.put("prePageExposureProducts", strInvoke);
            }
            String jSONString5 = extraConfigBase.toJSONString();
            i.e(jSONString5, "extraConfigBase.toJSONString()");
            linkedHashMap.put("extraConfig", jSONString5);
            linkedHashMap.put("currentItemList", "");
            linkedHashMap.put("recommendInfo", "");
            dVar = new d(linkedHashMap, 15);
        }
        this.f19054a.a(dVar, new q<JSONObject, Integer, String, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.jarvis.usecase.JarvisRequestUseCase$executeRequest$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(3);
            }

            @Override // kv1.q
            public /* bridge */ /* synthetic */ kotlin.l invoke(JSONObject jSONObject5, Integer num, String str) {
                invoke(jSONObject5, num.intValue(), str);
                return kotlin.l.f58020a;
            }

            public final void invoke(@Nullable JSONObject jSONObject5, int i12, @NotNull String str) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "418416399")) {
                    iSurgeon3.surgeon$dispatch("418416399", new Object[]{this, jSONObject5, Integer.valueOf(i12), str});
                    return;
                }
                i.f(str, "<anonymous parameter 2>");
                if (jSONObject5 == null || i12 != 0) {
                    this.this$0.d();
                    lVar.invoke(null);
                    return;
                }
                e eVarF = this.this$0.f(jSONObject5);
                if (eVarF == null) {
                    this.this$0.d();
                    lVar.invoke(null);
                } else {
                    this.this$0.e(eVarF, bVar.b());
                    lVar.invoke(eVarF);
                }
            }
        });
    }

    public final void c(@NotNull String productId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1117666530")) {
            iSurgeon.surgeon$dispatch("-1117666530", new Object[]{this, productId});
            return;
        }
        i.f(productId, "productId");
        this.f19058e = true;
        this.f19059f.add(productId);
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1420014759")) {
            iSurgeon.surgeon$dispatch("-1420014759", new Object[]{this});
        } else {
            this.f19058e = false;
        }
    }

    public final void e(@NotNull e eVar, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "657090110")) {
            iSurgeon.surgeon$dispatch("657090110", new Object[]{this, eVar, Integer.valueOf(i12)});
            return;
        }
        this.f19058e = false;
        this.f19060g = new sy.a(this.f19060g.b() + 1, i12);
        this.f19061h = eVar.b();
    }

    @Nullable
    public final e f(@Nullable JSONObject jSONObject) {
        JSONArray jSONArray;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        String string;
        JSONArray jSONArray2;
        f fVar;
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1211885006")) {
            return (e) iSurgeon.surgeon$dispatch("1211885006", new Object[]{this, jSONObject});
        }
        JSONObject jSONObject4 = jSONObject.getJSONObject("body");
        if (jSONObject4 != null && (jSONArray = jSONObject4.getJSONArray("result")) != null && !jSONArray.isEmpty() && (jSONObject2 = jSONArray.getJSONObject(0)) != null && (jSONObject3 = jSONObject2.getJSONObject("info")) != null && (string = jSONObject3.getString("tItemType")) != null && string.length() != 0 && (jSONArray2 = jSONObject2.getJSONArray("templates")) != null) {
            int size = jSONArray2.size();
            while (true) {
                if (i12 >= size) {
                    fVar = null;
                    break;
                }
                JSONObject jSONObject5 = jSONArray2.getJSONObject(i12);
                if (jSONObject5 != null && i.a(jSONObject5.getString("templateName"), string)) {
                    String string2 = jSONObject5.getString("templateName");
                    if (string2 == null) {
                        string2 = "";
                    }
                    String string3 = jSONObject5.getString("version");
                    if (string3 == null) {
                        string3 = "";
                    }
                    String string4 = jSONObject5.getString("url");
                    if (string4 == null) {
                        string4 = "";
                    }
                    fVar = new f(string2, string3, string4);
                    break;
                }
                i12++;
            }
            if (fVar != null) {
                String string5 = jSONObject2.getString("position");
                return new e(jSONObject3, fVar, string5 != null ? string5 : "", jSONObject2.getJSONObject("jarvisExpInfo"));
            }
        }
        return null;
    }

    public final boolean g(int i12, @Nullable String str, @Nullable String str2, @NotNull Map extInfo) {
        String str3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1654399960")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1654399960", new Object[]{this, str, Integer.valueOf(i12), str2, extInfo})).booleanValue();
        }
        i.f(extInfo, "extInfo");
        return (str == null || str.length() == 0 || i12 < 0 || str2 == null || str2.length() == 0 || (str3 = (String) extInfo.get("streamId")) == null || str3.length() == 0 || this.f19059f.contains(str) || this.f19058e) ? false : true;
    }
}
