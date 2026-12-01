package com.aliexpress.android.aehome.parse;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.photopicker.m;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.taobao.android.ultron.common.model.IDMComponent;
import ht.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.t;
import kv1.a;
import lt.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sw.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class HomeCacheParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final HomeCacheParser a = new HomeCacheParser();

    @NotNull
    public static final e b = f.b(new a<b>() { // from class: com.aliexpress.android.aehome.parse.HomeCacheParser$protocolParser$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final b m300invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1938462867")) {
                return (b) iSurgeon.surgeon$dispatch("-1938462867", new Object[]{this});
            }
            BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
            i.e(baseInitApplication, "getContext()");
            b bVar = new b(baseInitApplication, new b.c[0]);
            bVar.h("homepage");
            return bVar;
        }
    });

    public final sw.b a(List list, List list2, ArrayList arrayList, LinkedHashMap linkedHashMap, vv.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-388968456")) {
            return (sw.b) iSurgeon.surgeon$dispatch("-388968456", new Object[]{this, list, list2, arrayList, linkedHashMap, aVar});
        }
        EmptyList emptyList = EmptyList.INSTANCE;
        xv.a aVar2 = new xv.a(InitSecurityBridge.BLANK_STRING, list, list2, emptyList);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("home.floorList", aVar2);
        linkedHashMap2.put("home.searchBar", new iw.a(2, arrayList));
        linkedHashMap2.put("home.appBar", aVar);
        return new sw.b(new d(InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, i0.e()), emptyList, linkedHashMap, linkedHashMap2, list2, 64);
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
    public final IAncItemModel b(lt.d dVar, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2) {
        IDMComponent data;
        String strB;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2085670077")) {
            return (IAncItemModel) iSurgeon.surgeon$dispatch("-2085670077", new Object[]{this, dVar, linkedHashMap, linkedHashMap2});
        }
        if (dVar == null || (data = dVar.getData()) == null || (strB = lt.f.b(data)) == null || strB.length() == 0 || (str = (String) linkedHashMap2.get(strB)) == null || str.length() == 0) {
            return null;
        }
        JSONObject fields = data.getFields();
        if (fields == null) {
            fields = new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject data2 = data.getData();
        if (data2 != null) {
            jSONObject.putAll(data2);
        }
        jSONObject.putAll(fields);
        String id = data.getId();
        if (id == null) {
            id = strB;
        }
        jSONObject.put("id", id);
        String str2 = (String) linkedHashMap.get(strB);
        if (str2 == null) {
            str2 = "1";
        }
        jSONObject.put("floor_version", str2);
        if (!jSONObject.containsKey("cellId")) {
            String id2 = data.getId();
            if (id2 == null) {
                id2 = strB;
            }
            jSONObject.put("cellId", id2);
        }
        JSONObject jSONObjectB = com.aliexpress.android.aehome.page.f.b(jSONObject, fields, AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
        String containerType = data.getContainerType();
        if (containerType == null) {
            containerType = IGlobalHouyiService.Constant.TYPE_AHE;
        }
        jSONObjectB.put("engineType", containerType);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("name", strB);
        String str3 = (String) linkedHashMap.get(strB);
        jSONObject2.put("version", str3 != null ? str3 : "1");
        String str4 = (String) linkedHashMap2.get(strB);
        if (str4 == null) {
            str4 = InitSecurityBridge.BLANK_STRING;
        }
        jSONObject2.put(DialogData.ActionBtn.ACTION_URL, str4);
        l lVar = l.a;
        jSONObjectB.put(AHEWrapperView.TEMPLATE, jSONObject2);
        jSONObjectB.put(AHEWrapperView.DATA, jSONObject);
        zv.b bVar = new zv.b();
        bVar.C(jSONObjectB);
        bVar.W0(data);
        return bVar;
    }

    public final LinkedHashMap<String, com.aliexpress.android.aehome.modules.base.a> c(List<? extends lt.d> list) {
        Object objB;
        IDMComponent data;
        IDMComponent data2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "957783363")) {
            return (LinkedHashMap) iSurgeon.surgeon$dispatch("957783363", new Object[]{this, list});
        }
        LinkedHashMap<String, com.aliexpress.android.aehome.modules.base.a> linkedHashMap = new LinkedHashMap<>();
        Iterator<T> it = list.iterator();
        while (true) {
            objB = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            lt.d dVar = (lt.d) next;
            if (dVar != null && (data2 = dVar.getData()) != null) {
                objB = lt.f.b(data2);
            }
            if (i.a(objB, "ae_home_kr_topBar")) {
                objB = next;
                break;
            }
        }
        lt.d dVar2 = (lt.d) objB;
        if (dVar2 == null || (data = dVar2.getData()) == null) {
            return linkedHashMap;
        }
        JSONObject jSONObject = new JSONObject();
        String strB = lt.f.b(data);
        if (strB == null) {
            strB = "ae_home_kr_topBar";
        }
        jSONObject.put("name", strB);
        JSONObject fields = data.getFields();
        if (fields == null) {
            fields = new JSONObject();
        }
        jSONObject.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, fields);
        com.aliexpress.android.aehome.modules.topBar.viewmodel.a aVar = new com.aliexpress.android.aehome.modules.topBar.viewmodel.a();
        aVar.b(jSONObject);
        linkedHashMap.put("ae_home_kr_topBar", aVar);
        return linkedHashMap;
    }

    public final Map<String, Object> d(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1428614287")) {
            return (Map) iSurgeon.surgeon$dispatch("-1428614287", new Object[]{this, jSONObject});
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(AHEWrapperView.DATA);
            if (jSONObject2 == null) {
                return i0.e();
            }
            JSONObject jSONObject3 = jSONObject2.getJSONObject("global");
            if (jSONObject3 == null) {
                return i0.e();
            }
            JSONObject jSONObject4 = jSONObject3.getJSONObject("extension");
            if (jSONObject4 == null) {
                return i0.e();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(jSONObject4.size());
            for (Map.Entry entry : jSONObject4.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    i.e(str, "k");
                    linkedHashMap.put(str, value);
                }
            }
            return linkedHashMap;
        } catch (Exception unused) {
            return i0.e();
        }
    }

    @Nullable
    public final sw.b e(@NotNull JSONObject jSONObject) {
        sw.b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-756327284")) {
            return (sw.b) iSurgeon.surgeon$dispatch("-756327284", new Object[]{this, jSONObject});
        }
        i.f(jSONObject, AHEWrapperView.DATA);
        try {
            c cVarF = f(jSONObject);
            if (cVarF != null) {
                List<lt.d> listC = cVarF.c();
                List<lt.d> list = listC;
                if (list != null && !list.isEmpty()) {
                    sw.a aVar = sw.a.a;
                    aVar.b(aVar.c(jSONObject, listC), listC);
                    EmptyList emptyListA = cVarF.a();
                    if (emptyListA == null) {
                        emptyListA = EmptyList.INSTANCE;
                    }
                    List<AHETemplateItem> list2 = (Iterable) emptyListA;
                    int iA = h0.a(s.m(list2));
                    int i = 16;
                    if (iA < 16) {
                        iA = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                    for (AHETemplateItem aHETemplateItem : list2) {
                        EmptyList emptyList = emptyListA;
                        bVar = null;
                        try {
                            Pair pair = new Pair(aHETemplateItem.name, String.valueOf(aHETemplateItem.version));
                            linkedHashMap.put(pair.getFirst(), pair.getSecond());
                            emptyListA = emptyList;
                        } catch (Exception e) {
                            e = e;
                            if (vw.e.a.f()) {
                                System.out.println((Object) m.a(e, new StringBuilder("[CacheParser] parse error: "), new StringBuilder("HomeFlowLog_New: ")));
                            }
                            q40.b.a.a("dataFlow", "cacheParserParse", e.getMessage());
                            return bVar;
                        }
                    }
                    EmptyList emptyList2 = emptyListA;
                    bVar = null;
                    List<AHETemplateItem> list3 = (Iterable) emptyList2;
                    int iA2 = h0.a(s.m(list3));
                    if (iA2 >= 16) {
                        i = iA2;
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(i);
                    Iterator<T> it = list3.iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        String str = InitSecurityBridge.BLANK_STRING;
                        if (!zHasNext) {
                            break;
                        }
                        AHETemplateItem aHETemplateItem2 = (AHETemplateItem) it.next();
                        String str2 = aHETemplateItem2.name;
                        String str3 = aHETemplateItem2.templateUrl;
                        if (str3 != null) {
                            str = str3;
                        }
                        Pair pair2 = new Pair(str2, str);
                        linkedHashMap2.put(pair2.getFirst(), pair2.getSecond());
                    }
                    ArrayList<IAncItemModel> arrayList = new ArrayList();
                    Iterator<T> it2 = listC.iterator();
                    while (it2.hasNext()) {
                        IAncItemModel iAncItemModelB = a.b((lt.d) it2.next(), linkedHashMap, linkedHashMap2);
                        if (iAncItemModelB != null) {
                            arrayList.add(iAncItemModelB);
                        }
                    }
                    for (IAncItemModel iAncItemModel : arrayList) {
                        zv.b bVar2 = iAncItemModel instanceof zv.b ? (zv.b) iAncItemModel : null;
                        if (bVar2 != null) {
                            JSONObject jSONObjectY0 = bVar2.y0();
                            JSONObject jSONObject2 = jSONObjectY0 != null ? jSONObjectY0.getJSONObject(AHEWrapperView.DATA) : null;
                            if (jSONObject2 != null) {
                                JSONObject jSONObject3 = jSONObject2.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
                                if (jSONObject3 == null) {
                                    jSONObject3 = new JSONObject();
                                }
                                jSONObject3.put("isFromCache", Boolean.TRUE);
                                jSONObject2.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObject3);
                            }
                        }
                    }
                    vw.e eVar = vw.e.a;
                    if (eVar.f()) {
                        String str4 = "[CacheParser] parse body=" + listC.size() + " converted=" + arrayList.size();
                        StringBuilder sb = new StringBuilder();
                        sb.append("HomeFlowLog_New");
                        sb.append(": ");
                        sb.append("[CacheParser] parse body=" + listC.size() + " converted=" + arrayList.size());
                        System.out.println((Object) sb.toString());
                        if (eVar.g()) {
                            eVar.a().add(str4);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : arrayList) {
                        IAncItemModel iAncItemModel2 = (IAncItemModel) obj;
                        zv.b bVar3 = iAncItemModel2 instanceof zv.b ? (zv.b) iAncItemModel2 : null;
                        String strS0 = bVar3 != null ? bVar3.S0() : null;
                        if (strS0 == null) {
                            strS0 = InitSecurityBridge.BLANK_STRING;
                        }
                        if (t.t(strS0, "ae_home_searchbar", false)) {
                            arrayList2.add(obj);
                        } else {
                            arrayList3.add(obj);
                        }
                    }
                    Pair pair3 = new Pair(arrayList2, arrayList3);
                    List list4 = (List) pair3.component1();
                    List list5 = (List) pair3.component2();
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj2 : list4) {
                        if (obj2 instanceof zv.b) {
                            arrayList4.add(obj2);
                        }
                    }
                    return a(list5, emptyList2, arrayList4, c(listC), new vv.a(d(jSONObject)));
                }
            }
            return null;
        } catch (Exception e2) {
            e = e2;
            bVar = null;
        }
    }

    public final c f(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "8676831")) {
            return (c) iSurgeon.surgeon$dispatch("8676831", new Object[]{this, jSONObject});
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ISurgeon iSurgeon2 = $surgeonFlag;
            c cVarF = (InstrumentAPI.support(iSurgeon2, "-1141838089") ? (b) iSurgeon2.surgeon$dispatch("-1141838089", new Object[]{this}) : (b) b.getValue()).f(jSONObject);
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                StringBuilder sb = new StringBuilder("[CacheParser] tryParse cost=");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb.append("ms body=");
                List<lt.d> listC = cVarF.c();
                sb.append(listC != null ? listC.size() : 0);
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
                StringBuilder sb3 = new StringBuilder("[CacheParser] tryParse cost=");
                sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb3.append("ms body=");
                List<lt.d> listC2 = cVarF.c();
                sb3.append(listC2 != null ? listC2.size() : 0);
                sb2.append(sb3.toString());
                System.out.println((Object) sb2.toString());
                if (eVar.g()) {
                    eVar.a().add(string);
                }
            }
            return cVarF;
        } catch (Exception e) {
            if (vw.e.a.f()) {
                System.out.println((Object) m.a(e, new StringBuilder("[CacheParser] tryParse threw: "), new StringBuilder("HomeFlowLog_New: ")));
            }
            q40.b.a.a("dataFlow", "cacheParserTryParse", e.getMessage());
            return null;
        }
    }
}
