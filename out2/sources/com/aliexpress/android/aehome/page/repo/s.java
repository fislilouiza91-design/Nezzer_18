package com.aliexpress.android.aehome.page.repo;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.service.recommend.IRecommendModuleService;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class s {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final s a = new s();

    @Nullable
    public static volatile String b;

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
    @NotNull
    public final Pair<String, String> a(boolean z) {
        Object obj;
        Object obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-161608674")) {
            return (Pair) iSurgeon.surgeon$dispatch("-161608674", new Object[]{this, Boolean.valueOf(z)});
        }
        IRecommendModuleService iRecommendModuleService = (IRecommendModuleService) com.alibaba.droid.ripper.c.getServiceInstance(IRecommendModuleService.class);
        if (iRecommendModuleService == null) {
            return new Pair<>((Object) null, (Object) null);
        }
        Map<String, JSONObject> mapBuildInitialRequestParams = iRecommendModuleService.buildInitialRequestParams("appJustForYouNew", "a1z65.home.0.0");
        JSONObject jSONObject = mapBuildInitialRequestParams.get("tppParams");
        String jSONString = jSONObject != null ? jSONObject.toJSONString() : null;
        JSONObject jSONObject2 = mapBuildInitialRequestParams.get("categoryNavTppParams");
        String jSONString2 = jSONObject2 != null ? jSONObject2.toJSONString() : null;
        if (z) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "605007428")) {
                jSONString = (String) iSurgeon2.surgeon$dispatch("605007428", new Object[]{this, jSONString});
            } else {
                String str = b;
                if (str == null) {
                    o40.h hVar = o40.h.a;
                    if (hVar.c()) {
                        System.out.println((Object) "FloorMotion_AESplash: [GYL 2/5] tpp inject: skip, no bootScreenRecall");
                        if (hVar.d()) {
                            hVar.a().add("[GYL 2/5] tpp inject: skip, no bootScreenRecall");
                        }
                    }
                } else if (jSONString == null || jSONString.length() == 0) {
                    o40.h hVar2 = o40.h.a;
                    if (hVar2.c()) {
                        System.out.println((Object) "FloorMotion_AESplash: [GYL 2/5] tpp inject: skip, tpp empty (recommend service unavailable?)");
                        if (hVar2.d()) {
                            hVar2.a().add("[GYL 2/5] tpp inject: skip, tpp empty (recommend service unavailable?)");
                        }
                    }
                } else {
                    try {
                        JSONObject object = JSON.parseObject(jSONString);
                        kotlin.jvm.internal.i.e(object, "it");
                        object.put("bootScreenRecall", str);
                        String jSONString3 = object.toJSONString();
                        o40.h hVar3 = o40.h.a;
                        if (hVar3.c()) {
                            StringBuilder sb = new StringBuilder("FloorMotion_AESplash: ");
                            sb.append("[GYL 2/5] tpp inject: bootScreenRecall attached (len=" + str.length() + ')');
                            System.out.println((Object) sb.toString());
                            if (hVar3.d()) {
                                hVar3.a().add("[GYL 2/5] tpp inject: bootScreenRecall attached (len=" + str.length() + ')');
                            }
                        }
                        obj = Result.constructor-impl(jSONString3);
                    } catch (Throwable th) {
                        obj = Result.constructor-impl(kotlin.g.a(th));
                    }
                    if (Result.exceptionOrNull-impl(obj) == null) {
                        obj2 = obj;
                    } else {
                        o40.h hVar4 = o40.h.a;
                        if (hVar4.c()) {
                            System.out.println((Object) "FloorMotion_AESplash: [GYL 2/5] tpp inject: parse failed, tpp untouched");
                            if (hVar4.d()) {
                                obj2 = jSONString;
                                obj2 = jSONString;
                                hVar4.a().add("[GYL 2/5] tpp inject: parse failed, tpp untouched");
                                obj2 = jSONString;
                            }
                        }
                    }
                    obj2 = jSONString;
                    obj2 = jSONString;
                    obj2 = jSONString;
                    jSONString = (String) obj2;
                }
            }
        }
        return new Pair<>(jSONString, jSONString2);
    }

    public final void b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "179474147")) {
            iSurgeon.surgeon$dispatch("179474147", new Object[]{this, str});
        } else {
            b = str;
        }
    }
}
