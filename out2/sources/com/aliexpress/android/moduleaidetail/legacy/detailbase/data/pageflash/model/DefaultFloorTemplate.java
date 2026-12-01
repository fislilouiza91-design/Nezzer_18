package com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model;

import android.content.Context;
import android.content.res.AssetManager;
import com.aidc.immortal.a;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.collections.r;
import kotlin.g;
import kotlin.io.b;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010 \n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\u0003J\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0015\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R)\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00180\u00178\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR \u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001a¨\u0006 "}, d2 = {"Lcom/aliexpress/android/moduleaidetail/legacy/detailbase/data/pageflash/model/DefaultFloorTemplate;", InitSecurityBridge.BLANK_STRING, "<init>", "()V", "Landroid/content/Context;", "context", InitSecurityBridge.BLANK_STRING, "fileName", "readAssets", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/l;", "initAll", "scene", "Lcom/aliexpress/android/moduleaidetail/legacy/detailbase/data/pageflash/model/DefaultFloorTemplate$TemplateObject;", "getFloorTemplate", "(Ljava/lang/String;)Lcom/aliexpress/android/moduleaidetail/legacy/detailbase/data/pageflash/model/DefaultFloorTemplate$TemplateObject;", InitSecurityBridge.BLANK_STRING, "isGalaxy", "Lcom/alibaba/fastjson/JSONObject;", "getUiToken", "(Ljava/lang/String;Z)Lcom/alibaba/fastjson/JSONObject;", "hasInit", "Z", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "sceneMap", "Ljava/util/Map;", "getSceneMap", "()Ljava/util/Map;", "defaultFloorTemplateMap", "defaultUiTokenMap", "TemplateObject", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultFloorTemplate {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private static volatile boolean hasInit;

    @NotNull
    public static final DefaultFloorTemplate INSTANCE = new DefaultFloorTemplate();

    @NotNull
    private static final Map<String, List<String>> sceneMap = i0.k(new Pair[]{new Pair("GLOBAL", r.g(new String[]{"GLOBAL_SkuPic_Others", "GLOBAL_SkuPic_Cloth", "GLOBAL_SkuTxt_Others", "Galaxy_GLOBAL_SkuPic_Others", "Galaxy_GLOBAL_SkuPic_Cloth", "Galaxy_GLOBAL_SkuTxt_Others"})), new Pair("KR", r.g(new String[]{"KR_SkuPic_Others", "KR_SkuPic_Cloth", "KR_SkuTxt_Others", "Galaxy_KR_SkuPic_Others", "Galaxy_KR_SkuPic_Cloth", "Galaxy_KR_SkuTxt_Others"})), new Pair("SA", r.g(new String[]{"SA_SkuPic_Others", "SA_SkuPic_Cloth", "SA_SkuTxt_Others", "Galaxy_SA_SkuPic_Others", "Galaxy_SA_SkuPic_Cloth", "Galaxy_SA_SkuTxt_Others"}))});

    @NotNull
    private static final Map<String, TemplateObject> defaultFloorTemplateMap = new LinkedHashMap();

    @NotNull
    private static final Map<String, JSONObject> defaultUiTokenMap = new LinkedHashMap();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\u0002\u0010\bR\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/legacy/detailbase/data/pageflash/model/DefaultFloorTemplate$TemplateObject;", InitSecurityBridge.BLANK_STRING, "templateList", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "containerInfoMap", InitSecurityBridge.BLANK_STRING, "Lcom/alibaba/fastjson/JSONObject;", "(Ljava/util/List;Ljava/util/Map;)V", "getContainerInfoMap", "()Ljava/util/Map;", "getTemplateList", "()Ljava/util/List;", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class TemplateObject {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        private final Map<String, JSONObject> containerInfoMap;

        @NotNull
        private final List<String> templateList;

        public TemplateObject(@NotNull List<String> list, @NotNull Map<String, JSONObject> map) {
            i.f(list, "templateList");
            i.f(map, "containerInfoMap");
            this.templateList = list;
            this.containerInfoMap = map;
        }

        @NotNull
        public final Map<String, JSONObject> getContainerInfoMap() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "771636220") ? (Map) iSurgeon.surgeon$dispatch("771636220", new Object[]{this}) : this.containerInfoMap;
        }

        @NotNull
        public final List<String> getTemplateList() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1992327349") ? (List) iSurgeon.surgeon$dispatch("-1992327349", new Object[]{this}) : this.templateList;
        }
    }

    private DefaultFloorTemplate() {
    }

    private final String readAssets(Context context, String fileName) {
        AssetManager assets;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1364303040")) {
            return (String) iSurgeon.surgeon$dispatch("1364303040", new Object[]{this, context, fileName});
        }
        if (context != null) {
            try {
                assets = context.getAssets();
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
        } else {
            assets = null;
        }
        InputStream inputStreamOpen = assets != null ? assets.open(fileName) : null;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen));
            try {
                String strB = kotlin.io.g.b(bufferedReader);
                bufferedReader.close();
                b.a(inputStreamOpen, (Throwable) null);
                obj = Result.constructor-impl(strB);
                return (String) (Result.isFailure-impl(obj) ? null : obj);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    b.a(bufferedReader, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                b.a(inputStreamOpen, th4);
                throw th5;
            }
        }
    }

    @Nullable
    public final TemplateObject getFloorTemplate(@Nullable String scene) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1091944095")) {
            return (TemplateObject) iSurgeon.surgeon$dispatch("1091944095", new Object[]{this, scene});
        }
        if (hasInit) {
            return defaultFloorTemplateMap.get(scene);
        }
        return null;
    }

    @NotNull
    public final Map<String, List<String>> getSceneMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1878472722") ? (Map) iSurgeon.surgeon$dispatch("-1878472722", new Object[]{this}) : sceneMap;
    }

    @Nullable
    public final JSONObject getUiToken(@Nullable String scene, boolean isGalaxy) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-458826226")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-458826226", new Object[]{this, scene, Boolean.valueOf(isGalaxy)});
        }
        if (!hasInit) {
            return null;
        }
        if (i.a(scene, "KR")) {
            Map<String, JSONObject> map = defaultUiTokenMap;
            return isGalaxy ? map.get("Galaxy_KR") : map.get("KR");
        }
        if (!i.a(scene, "GLOBAL")) {
            return null;
        }
        Map<String, JSONObject> map2 = defaultUiTokenMap;
        return isGalaxy ? map2.get("Galaxy_GLOBAL") : map2.get("GLOBAL");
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
    public final void initAll() {
        JSONObject jSONObject;
        JSONArray jSONArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1561682226")) {
            iSurgeon.surgeon$dispatch("-1561682226", new Object[]{this});
            return;
        }
        String strL = com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.b.a.l();
        List<String> list = sceneMap.get(strL);
        if (list != null) {
            for (String str : list) {
                try {
                    JSONObject object = JSON.parseObject(INSTANCE.readAssets(a.a, "pageFlashFloorTemplate/floor/" + strL + '/' + str));
                    List list2 = (List) JSON.parseObject((object == null || (jSONArray = object.getJSONArray("fSFloorList")) == null) ? null : jSONArray.toJSONString(), new TypeReference<List<? extends String>>() { // from class: com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model.DefaultFloorTemplate$initAll$1$1$parsedFSL$1
                    }, new Feature[0]);
                    ArrayList arrayList = new ArrayList();
                    List list3 = list2;
                    if (list3 != null && !list3.isEmpty()) {
                        i.e(list2, "parsedFSL");
                        arrayList.addAll(list2);
                    }
                    Map innerMap = (object == null || (jSONObject = object.getJSONObject("fSFloorContainerInfoMap")) == null) ? null : jSONObject.getInnerMap();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (innerMap != null && !innerMap.isEmpty()) {
                        for (Map.Entry entry : innerMap.entrySet()) {
                            String str2 = (String) entry.getKey();
                            if (str2 != null) {
                                Object value = entry.getValue();
                                JSONObject jSONObject2 = value instanceof JSONObject ? (JSONObject) value : null;
                                if (jSONObject2 == null) {
                                    jSONObject2 = new JSONObject();
                                }
                                linkedHashMap.put(str2, jSONObject2);
                            }
                        }
                    }
                    defaultFloorTemplateMap.put(str, new TemplateObject(arrayList, linkedHashMap));
                    Result.constructor-impl(l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                }
            }
        }
        try {
            if (i.a(strL, "KR")) {
                Map<String, JSONObject> map = defaultUiTokenMap;
                DefaultFloorTemplate defaultFloorTemplate = INSTANCE;
                JSONObject object2 = JSON.parseObject(defaultFloorTemplate.readAssets(a.a, "pageFlashFloorTemplate/uiToken/KR_UI_TOKEN"));
                i.e(object2, "parseObject(readAssets(A…ir/uiToken/KR_UI_TOKEN\"))");
                map.put("KR", object2);
                JSONObject object3 = JSON.parseObject(defaultFloorTemplate.readAssets(a.a, "pageFlashFloorTemplate/uiToken/Galaxy_KR_UI_TOKEN"));
                i.e(object3, "parseObject(readAssets(A…ken/Galaxy_KR_UI_TOKEN\"))");
                map.put("Galaxy_KR", object3);
            } else {
                Map<String, JSONObject> map2 = defaultUiTokenMap;
                DefaultFloorTemplate defaultFloorTemplate2 = INSTANCE;
                JSONObject object4 = JSON.parseObject(defaultFloorTemplate2.readAssets(a.a, "pageFlashFloorTemplate/uiToken/GLOBAL_UI_TOKEN"));
                i.e(object4, "parseObject(readAssets(A…iToken/GLOBAL_UI_TOKEN\"))");
                map2.put("GLOBAL", object4);
                JSONObject object5 = JSON.parseObject(defaultFloorTemplate2.readAssets(a.a, "pageFlashFloorTemplate/uiToken/Galaxy_GLOBAL_UI_TOKEN"));
                i.e(object5, "parseObject(readAssets(A…Galaxy_GLOBAL_UI_TOKEN\"))");
                map2.put("Galaxy_GLOBAL", object5);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
        hasInit = true;
    }
}
