package com.aliexpress.android.galaxy.datamodel.imp;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.android.umbrella.trace.UmbrellaTracker;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.galaxy.common.model.GalaxyTemplate;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.galaxy.common.model.IGalaxyEvent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public IGalaxyComponent a;

    @Nullable
    public static String c(IGalaxyComponent iGalaxyComponent) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1957557037")) {
            return (String) iSurgeon.surgeon$dispatch("-1957557037", new Object[]{iGalaxyComponent});
        }
        if (iGalaxyComponent.getExtMap() == null || (obj = iGalaxyComponent.getExtMap().get("PositionTag")) == null) {
            return null;
        }
        return String.valueOf(obj);
    }

    @Nullable
    @SuppressLint({"NewApi"})
    public final GalaxyComponent a(a aVar, JSONObject jSONObject, String str) {
        String string;
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1358892849")) {
            return (GalaxyComponent) iSurgeon.surgeon$dispatch("-1358892849", new Object[]{this, aVar, jSONObject, str});
        }
        JSONObject jSONObject3 = null;
        if (jSONObject == null) {
            return null;
        }
        w20.a.a(jSONObject, str);
        String string2 = jSONObject.getString("compName");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-931630126")) {
            string = (String) iSurgeon2.surgeon$dispatch("-931630126", new Object[]{this, aVar, string2});
        } else {
            string = "native";
            if (string2 != null && (jSONObject2 = aVar.f().get(string2)) != null) {
                string = jSONObject2.getString("engineType");
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "951218449")) {
            jSONObject3 = (JSONObject) iSurgeon3.surgeon$dispatch("951218449", new Object[]{this, aVar, string2});
        } else if (string2 != null) {
            jSONObject3 = aVar.f().get(string2);
        }
        GalaxyComponent galaxyComponent = new GalaxyComponent(jSONObject, string, jSONObject3, k(aVar, jSONObject.getJSONObject("events")));
        galaxyComponent.setComponentKey(str);
        return galaxyComponent;
    }

    public final void b(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1399199659")) {
            iSurgeon.surgeon$dispatch("1399199659", new Object[]{this, aVar});
            return;
        }
        Map<String, GalaxyComponent> mapG = aVar.g();
        JSONArray jSONArrayP = aVar.p();
        if (jSONArrayP == null) {
            jSONArrayP = new JSONArray();
            aVar.e().put("triggers", jSONArrayP);
        }
        Iterator it = jSONArrayP.iterator();
        while (it.hasNext()) {
            GalaxyComponent galaxyComponent = mapG.get((String) it.next());
            if (galaxyComponent != null) {
                galaxyComponent.setAsyncTypeTrigger();
            }
        }
    }

    @Nullable
    public final List d(String str, a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1187496169")) {
            return (List) iSurgeon.surgeon$dispatch("-1187496169", new Object[]{this, aVar, str});
        }
        try {
            List<IGalaxyComponent> listN = n(aVar, str, null);
            if (listN != null && !listN.isEmpty()) {
                b(aVar);
            }
            return listN;
        } catch (Throwable th) {
            q20.b.b("ParseModule", "getComponentsByRoot.resolve", th);
            return null;
        }
    }

    @Nullable
    public final String e(GalaxyComponent galaxyComponent, GalaxyComponent galaxyComponent2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2056525307")) {
            return (String) iSurgeon.surgeon$dispatch("2056525307", new Object[]{this, galaxyComponent, galaxyComponent2});
        }
        String position = (galaxyComponent == null || galaxyComponent.getFields() == null || galaxyComponent.getPosition() == null) ? null : galaxyComponent.getPosition();
        return (galaxyComponent2 == null || galaxyComponent2.getExtMap() == null || galaxyComponent2.getExtMap().get("PositionTag") == null || TextUtils.isEmpty(String.valueOf(galaxyComponent2.getExtMap().get("PositionTag")))) ? position : (String) galaxyComponent2.getExtMap().get("PositionTag");
    }

    @Nullable
    public final IGalaxyComponent f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1440565556") ? (IGalaxyComponent) iSurgeon.surgeon$dispatch("1440565556", new Object[]{this}) : this.a;
    }

    public final void g(a aVar, String str, String str2, String str3, String str4, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "598621555")) {
            iSurgeon.surgeon$dispatch("598621555", new Object[]{this, aVar, str, str2, str3, str4, Boolean.valueOf(z)});
            return;
        }
        List<IGalaxyComponent> listC = aVar.c();
        ConcurrentHashMap concurrentHashMap = aVar.k;
        GalaxyComponent galaxyComponent = str4 != null ? (GalaxyComponent) concurrentHashMap.get(str4) : null;
        JSONObject jSONObject = aVar.i().getJSONObject(str2);
        if (jSONObject == null) {
            return;
        }
        GalaxyComponent galaxyComponentA = a(aVar, jSONObject, str2);
        GalaxyComponent galaxyComponent2 = (GalaxyComponent) concurrentHashMap.get(str3);
        if (galaxyComponent2 == null) {
            return;
        }
        galaxyComponent2.getChildren().add((galaxyComponent != null ? galaxyComponent2.getChildren().indexOf(galaxyComponent) : -1) + 1, galaxyComponentA);
        galaxyComponentA.setParent(galaxyComponent2);
        o(galaxyComponentA, e(galaxyComponentA, galaxyComponent2));
        if (galaxyComponent != null) {
            IGalaxyComponent iGalaxyComponentE = w20.a.e(galaxyComponent, listC);
            if (iGalaxyComponentE == null || listC.indexOf(iGalaxyComponentE) < 0) {
                StringBuilder sb = new StringBuilder("insertPosition isnot null, lastRender is not in renderComponent, lastRender : ");
                sb.append(iGalaxyComponentE != null ? iGalaxyComponentE.getKey() : "null");
                q20.b.c("ParseModule", sb.toString());
            } else {
                listC.add(listC.indexOf(iGalaxyComponentE) + 1, galaxyComponentA);
            }
        } else {
            IGalaxyComponent iGalaxyComponentD = w20.a.d(galaxyComponent2, listC);
            if (iGalaxyComponentD == null || listC.indexOf(iGalaxyComponentD) < 0) {
                String strC = w20.a.c(galaxyComponent2.getKey(), aVar);
                IGalaxyComponent iGalaxyComponentF = w20.a.f(strC, aVar);
                if (iGalaxyComponentF == null || listC.indexOf(iGalaxyComponentF) < 0) {
                    StringBuilder sb2 = new StringBuilder("firstRender is not in renderComponent, firstRender : ");
                    sb2.append(iGalaxyComponentF != null ? iGalaxyComponentF.getKey() : "null");
                    q20.b.c("ParseModule", sb2.toString());
                } else {
                    listC.add(listC.indexOf(iGalaxyComponentF) + 1, galaxyComponentA);
                    q20.b.f("ParseModule", "firstRender is not in renderComponent, and find it through parent, finally it's: " + strC);
                }
            } else {
                listC.add(listC.indexOf(iGalaxyComponentD), galaxyComponentA);
            }
        }
        if (z && listC.contains(galaxyComponent2)) {
            listC.remove(galaxyComponent2);
        }
        concurrentHashMap.put(str2, galaxyComponentA);
        if (aVar.o() == null || !aVar.o().containsKey(str2)) {
            return;
        }
        String str5 = null;
        for (Object obj : aVar.o().getJSONArray(str2)) {
            if (obj instanceof String) {
                String str6 = (String) obj;
                g(aVar, str, str6, str2, str5, true);
                str5 = str6;
            }
        }
    }

    public final boolean h(a aVar, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1322866848")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1322866848", new Object[]{this, aVar, jSONObject})).booleanValue();
        }
        if (jSONObject == null) {
            return false;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("global");
            List<IGalaxyComponent> listL = (jSONObject2 == null || !jSONObject2.containsKey("needReload")) ? true : jSONObject2.getBooleanValue("needReload") ? l(aVar, jSONObject, jSONObject2) : i(aVar, jSONObject);
            if (listL == null) {
                q20.b.c("ParseModule", "parseComponents", "parse failed");
                return false;
            }
            aVar.z(listL);
            q20.b.e("ParseModule", "parseComponents", "parse success");
            return true;
        } catch (Throwable th) {
            q20.b.b("ParseModule", "parseComponents", th);
            return false;
        }
    }

    public final List<IGalaxyComponent> i(a aVar, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1635219779")) {
            return (List) iSurgeon.surgeon$dispatch("1635219779", new Object[]{this, aVar, jSONObject});
        }
        List<IGalaxyComponent> listC = aVar.c();
        Map<String, GalaxyComponent> mapN = aVar.n();
        if (jSONObject == null || mapN == null || mapN.size() == 0) {
            return null;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject(AHEWrapperView.DATA);
        if (jSONObject2 == null) {
            return listC;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1263148097")) {
            iSurgeon2.surgeon$dispatch("-1263148097", new Object[]{this, aVar, jSONObject2});
        } else {
            JSONObject jSONObjectI = aVar.i();
            if (jSONObjectI != null) {
                jSONObjectI.putAll(jSONObject2);
            }
        }
        for (Map.Entry entry : jSONObject2.entrySet()) {
            String str = (String) entry.getKey();
            JSONObject jSONObject3 = (JSONObject) entry.getValue();
            GalaxyComponent galaxyComponent = mapN.get(str);
            if (galaxyComponent != null) {
                try {
                    w20.a.a(jSONObject3, str);
                    galaxyComponent.onReload(jSONObject3);
                    galaxyComponent.onReloadEvent(k(aVar, jSONObject3.getJSONObject("events")));
                } catch (Throwable th) {
                    q20.b.b("ParseModule", "parseAdjustResponseJson", th);
                }
            }
        }
        JSONObject jSONObject4 = jSONObject.getJSONObject("asyncHandler");
        if (jSONObject4 != null) {
            for (Map.Entry entry2 : jSONObject4.entrySet()) {
                if ("handlerParams".equals((String) entry2.getKey())) {
                    JSONObject jSONObject5 = (JSONObject) entry2.getValue();
                    if (jSONObject5 != null) {
                        JSONObject jSONObjectE = aVar.e();
                        JSONObject jSONObject6 = jSONObjectE.getJSONObject("handlerParams");
                        if (jSONObject6 != null) {
                            for (Map.Entry entry3 : jSONObject5.entrySet()) {
                                jSONObject6.put((String) entry3.getKey(), entry3.getValue());
                            }
                        } else {
                            jSONObjectE.put("handlerParams", jSONObject5);
                        }
                    }
                } else {
                    aVar.e().put((String) entry2.getKey(), entry2.getValue());
                }
            }
        }
        b(aVar);
        return listC;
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
    public final void j(a aVar, JSONObject jSONObject) {
        JSONArray jSONArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-300802138")) {
            iSurgeon.surgeon$dispatch("-300802138", new Object[]{this, aVar, jSONObject});
            return;
        }
        if (jSONObject == null || aVar == null || (jSONArray = jSONObject.getJSONArray("components")) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = jSONArray.size();
        for (int i = 0; i < size; i++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            if (jSONObject2 != null) {
                GalaxyTemplate galaxyTemplate = new GalaxyTemplate(jSONObject2);
                arrayList.add(galaxyTemplate);
                String str = galaxyTemplate.compName;
                if (str != null && !TextUtils.isEmpty(str)) {
                    aVar.f().put(str, jSONObject2);
                }
            }
        }
        if (aVar.b() == null) {
            aVar.I(arrayList);
        } else {
            aVar.b().addAll(arrayList);
        }
    }

    @Nullable
    public final Map<String, List<IGalaxyEvent>> k(a aVar, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1321817969")) {
            return (Map) iSurgeon.surgeon$dispatch("-1321817969", new Object[]{this, aVar, jSONObject});
        }
        if (jSONObject == null || jSONObject.isEmpty()) {
            return null;
        }
        HashMap map = new HashMap(jSONObject.size());
        for (Map.Entry entry : jSONObject.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (!TextUtils.isEmpty(str) && (value instanceof JSONArray)) {
                JSONArray jSONArray = (JSONArray) value;
                ArrayList arrayList = new ArrayList(jSONArray.size());
                for (Object obj : jSONArray) {
                    if (obj instanceof JSONObject) {
                        JSONObject jSONObject2 = (JSONObject) obj;
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        IGalaxyEvent galaxyEvent = InstrumentAPI.support(iSurgeon2, "-1160957472") ? (IGalaxyEvent) iSurgeon2.surgeon$dispatch("-1160957472", new Object[]{this, aVar, jSONObject2}) : (jSONObject2 == null || jSONObject2.isEmpty()) ? null : new GalaxyEvent(jSONObject2.getString("type"), jSONObject2.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS));
                        if (galaxyEvent != null) {
                            arrayList.add(galaxyEvent);
                        }
                    }
                }
                map.put(str, arrayList);
            }
        }
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:40:0x0105  */
    /* JADX WARN: Code duplicated, block: B:54:0x012d  */
    @Nullable
    public final List<IGalaxyComponent> l(a aVar, JSONObject jSONObject, JSONObject jSONObject2) {
        androidx.collection.a<String, Object> extMap;
        int i = 6;
        char c = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "9811419")) {
            return (List) iSurgeon.surgeon$dispatch("9811419", new Object[]{this, aVar, jSONObject, jSONObject2});
        }
        if (jSONObject != null && aVar != null) {
            String str = AHEWrapperView.DATA;
            JSONObject jSONObject3 = jSONObject.getJSONObject(AHEWrapperView.DATA);
            String str2 = "page";
            JSONObject jSONObject4 = jSONObject.getJSONObject("page");
            JSONObject jSONObject5 = jSONObject.getJSONObject("asyncHandler");
            JSONObject jSONObject6 = jSONObject2 == null ? jSONObject.getJSONObject("global") : jSONObject2;
            JSONObject jSONObject7 = jSONObject.getJSONObject(ManifestProperty.FetchType.CONFIG);
            JSONObject jSONObject8 = jSONObject4 != null ? jSONObject4.getJSONObject("structure") : null;
            if (jSONObject3 == null || jSONObject4 == null) {
                if (jSONObject3 == null) {
                    str2 = str;
                } else if (jSONObject4 != null) {
                    str = ManifestProperty.FetchType.DEFAULT;
                    str2 = str;
                }
                UmbrellaTracker.commitFailureStability("protocolError", str2, "1.0", InitSecurityBridge.BLANK_STRING, (String) null, (Map) null, "errorcode", str2.concat(" is empty"));
                return null;
            }
            if (jSONObject4.containsKey("delta") && jSONObject4.get("delta") != null) {
                aVar.s(jSONObject3);
                aVar.t(jSONObject8);
                aVar.v(jSONObject4);
                aVar.u(jSONObject6);
                aVar.q(jSONObject5);
                aVar.r(jSONObject7);
                j(aVar, jSONObject);
                if (jSONObject7 != null) {
                    aVar.G(jSONObject7.getString("protocolVersion"));
                }
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1845618141")) {
                    return (List) iSurgeon2.surgeon$dispatch("-1845618141", new Object[]{this, aVar});
                }
                for (Object obj : aVar.l().getJSONArray("delta")) {
                    if (obj instanceof JSONObject) {
                        JSONObject jSONObject9 = (JSONObject) obj;
                        String string = jSONObject9.getString("opType");
                        String string2 = jSONObject9.getString("target");
                        String string3 = jSONObject9.getString("parent");
                        String string4 = jSONObject9.getString("position");
                        string.getClass();
                        ConcurrentHashMap concurrentHashMap = aVar.k;
                        switch (string) {
                            case "delete":
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (!InstrumentAPI.support(iSurgeon3, "-914704781")) {
                                    List<IGalaxyComponent> listC = aVar.c();
                                    GalaxyComponent galaxyComponent = (GalaxyComponent) concurrentHashMap.get(string2);
                                    if (galaxyComponent == null) {
                                        q20.b.c("ParseModule", "delete target is null");
                                    } else {
                                        GalaxyComponent galaxyComponent2 = (GalaxyComponent) galaxyComponent.mo604getParent();
                                        if (galaxyComponent2 != null) {
                                            galaxyComponent2.getChildren().remove(galaxyComponent2.getChildren().indexOf(galaxyComponent));
                                            galaxyComponent.setParent(null);
                                            listC.remove(galaxyComponent);
                                            concurrentHashMap.remove(string2);
                                            continue;
                                        }
                                    }
                                    break;
                                } else {
                                    iSurgeon3.surgeon$dispatch("-914704781", new Object[]{this, aVar, string, string2, string3, string4});
                                    break;
                                }
                                break;
                            case "insert":
                                g(aVar, string, string2, string3, string4, false);
                                break;
                            case "replace":
                                ISurgeon iSurgeon4 = $surgeonFlag;
                                if (!InstrumentAPI.support(iSurgeon4, "-403938306")) {
                                    List<IGalaxyComponent> listC2 = aVar.c();
                                    GalaxyComponent galaxyComponent3 = (GalaxyComponent) concurrentHashMap.get(string2);
                                    if (galaxyComponent3 != null) {
                                        GalaxyComponent galaxyComponentA = a(aVar, aVar.i().getJSONObject(string2), string2);
                                        GalaxyComponent galaxyComponent4 = (GalaxyComponent) galaxyComponent3.mo604getParent();
                                        if (galaxyComponent4 != null) {
                                            int iIndexOf = galaxyComponent4.getChildren().indexOf(galaxyComponent3);
                                            if (iIndexOf == -1) {
                                                q20.b.c("ParseModule", "target component index is -1");
                                            }
                                            galaxyComponent4.getChildren().remove(iIndexOf);
                                            galaxyComponent4.getChildren().add(iIndexOf, galaxyComponentA);
                                            galaxyComponentA.setParent(galaxyComponent4);
                                            androidx.collection.a<String, Object> extMap2 = galaxyComponent3.getExtMap();
                                            if (extMap2 != null && (extMap = galaxyComponentA.getExtMap()) != null) {
                                                for (Map.Entry entry : extMap2.entrySet()) {
                                                    extMap.put((String) entry.getKey(), entry.getValue());
                                                }
                                            }
                                            o(galaxyComponentA, e(galaxyComponentA, galaxyComponent4));
                                            int iIndexOf2 = listC2.indexOf(galaxyComponent3);
                                            if (iIndexOf2 == -1) {
                                                q20.b.c("ParseModule", "target component index is -1");
                                            }
                                            listC2.remove(iIndexOf2);
                                            listC2.add(iIndexOf2, galaxyComponentA);
                                            concurrentHashMap.put(string2, galaxyComponentA);
                                            break;
                                        }
                                    } else {
                                        q20.b.c("ParseModule", "replace target is null");
                                    }
                                } else {
                                    Object[] objArr = new Object[i];
                                    objArr[0] = this;
                                    objArr[1] = aVar;
                                    objArr[c] = string;
                                    objArr[3] = string2;
                                    objArr[4] = string3;
                                    objArr[5] = string4;
                                    iSurgeon4.surgeon$dispatch("-403938306", objArr);
                                }
                                break;
                            default:
                                continue;
                                break;
                        }
                    } else {
                        continue;
                    }
                    i = 6;
                    c = 2;
                }
                return aVar.c();
            }
            if (aVar.i() == null) {
                aVar.x();
                aVar.B(jSONObject3);
                aVar.H(jSONObject8);
            } else {
                aVar.n().clear();
                aVar.s(jSONObject3);
                jSONObject4.put("structure", aVar.w(jSONObject8));
            }
            aVar.F(jSONObject4);
            aVar.E(jSONObject6);
            if (jSONObject5 == null) {
                jSONObject5 = new JSONObject();
            }
            aVar.y(jSONObject5);
            aVar.A(jSONObject7);
            if (jSONObject7 != null) {
                aVar.G(jSONObject7.getString("protocolVersion"));
            }
            j(aVar, jSONObject);
            String string5 = jSONObject4.getString("root");
            if (!TextUtils.isEmpty(string5)) {
                List<IGalaxyComponent> listD = d(string5, aVar);
                this.a = aVar.n().get(string5);
                return listD;
            }
        }
        return null;
    }

    public final boolean m(a aVar, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1903418334")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1903418334", new Object[]{this, aVar, jSONObject})).booleanValue();
        }
        if (jSONObject == null) {
            return false;
        }
        try {
            List<IGalaxyComponent> listL = l(aVar, jSONObject, null);
            if (listL == null) {
                q20.b.c("ParseModule", "parseQueryAndUpdateData", "parse failed");
                return false;
            }
            aVar.z(listL);
            q20.b.e("ParseModule", "parseQueryAndUpdateData", "parse success");
            return true;
        } catch (Throwable th) {
            q20.b.b("ParseModule", "parseQueryAndUpdateData", th);
            return false;
        }
    }

    @Nullable
    public final List<IGalaxyComponent> n(a aVar, String str, GalaxyComponent galaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "307252679")) {
            return (List) iSurgeon.surgeon$dispatch("307252679", new Object[]{this, aVar, str, galaxyComponent});
        }
        DynamicBlock dynamicBlock = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObjectI = aVar.i();
        JSONObject jSONObjectO = aVar.o();
        JSONObject jSONObject = jSONObjectI != null ? jSONObjectI.getJSONObject(str) : null;
        Map<String, GalaxyComponent> mapG = aVar.g();
        Map<String, GalaxyComponent> mapN = aVar.n();
        GalaxyComponent galaxyComponentA = jSONObject == null ? mapG.get(str) : null;
        if (galaxyComponentA == null) {
            try {
                galaxyComponentA = a(aVar, jSONObject, str);
            } catch (Throwable th) {
                q20.b.b("ParseModule", "resolve", th);
            }
        } else {
            galaxyComponentA.getChildren().clear();
        }
        if (galaxyComponentA != null) {
            galaxyComponentA.setParent(galaxyComponent);
            mapG.put(str, galaxyComponentA);
            mapN.put(str, galaxyComponentA);
        }
        String strE = e(galaxyComponentA, galaxyComponent);
        if (galaxyComponentA != null && galaxyComponentA.supportDynamic()) {
            dynamicBlock = aVar.j().get(str);
            if (dynamicBlock == null) {
                dynamicBlock = new DynamicBlock(galaxyComponentA);
                aVar.j().put(str, dynamicBlock);
            } else {
                dynamicBlock.updateDynamicComponent(galaxyComponentA);
            }
        }
        JSONArray<String> jSONArray = jSONObjectO.getJSONArray(str);
        if (jSONArray != null) {
            for (String str2 : jSONArray) {
                o(galaxyComponentA, strE);
                List<IGalaxyComponent> listN = n(aVar, str2, galaxyComponentA);
                if (dynamicBlock != null) {
                    dynamicBlock.addDynamicSubComponents(str2, listN);
                    dynamicBlock.addStructure(str2, aVar);
                }
                if (listN != null) {
                    if (dynamicBlock == null) {
                        arrayList.addAll(listN);
                    }
                    if (mapG != null) {
                        GalaxyComponent galaxyComponent2 = mapG.get(str2);
                        if (galaxyComponentA != null && galaxyComponent2 != null) {
                            galaxyComponentA.addChild(galaxyComponent2);
                        }
                    }
                }
            }
            if (dynamicBlock != null) {
                arrayList.addAll(dynamicBlock.getDynamicComponentList());
            }
        } else if (galaxyComponentA != null && galaxyComponentA.getFields() != null) {
            arrayList.add(galaxyComponentA);
            o(galaxyComponentA, strE);
        }
        return arrayList;
    }

    public final void o(GalaxyComponent galaxyComponent, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-400961685")) {
            iSurgeon.surgeon$dispatch("-400961685", new Object[]{this, galaxyComponent, str});
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            galaxyComponent.getExtMap().put("PositionTag", str);
        }
    }
}
