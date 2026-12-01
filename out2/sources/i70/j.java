package i70;

import android.content.Context;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.android.moduleaisku.viewmodel.a3;
import com.aliexpress.android.moduleaisku.viewmodel.b3;
import com.aliexpress.android.moduleaisku.viewmodel.q0;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.common.model.IDMEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.aliexpress.android.galaxy.datamodel.imp.a a;

    @NotNull
    public final com.aliexpress.android.galaxy.datamodel.imp.d b;

    @NotNull
    public final a3 c;

    public j(@NotNull Context context) {
        kotlin.jvm.internal.i.f(context, "ctx");
        com.aliexpress.android.galaxy.datamodel.imp.a aVar = new com.aliexpress.android.galaxy.datamodel.imp.a();
        this.a = aVar;
        this.b = new com.aliexpress.android.galaxy.datamodel.imp.d(aVar);
        this.c = new a3();
    }

    public final void a(String str, String str2, List list) {
        List<jt.b> listO0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "610391672")) {
            iSurgeon.surgeon$dispatch("610391672", new Object[]{this, list, str, str2});
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jt.b bVar = (jt.b) it.next();
            IGalaxyComponent data = bVar.getData();
            if (data != null) {
                androidx.collection.a<String, Object> extMap = data.getExtMap();
                kotlin.jvm.internal.i.e(extMap, "floorData.extMap");
                extMap.put("__layout_tracking_component_id", str);
                if (str2 != null) {
                    androidx.collection.a<String, Object> extMap2 = data.getExtMap();
                    kotlin.jvm.internal.i.e(extMap2, "floorData.extMap");
                    extMap2.put("__layout_tracking_component_type", str2);
                }
                u70.i.a aVar = bVar instanceof u70.i.a ? (u70.i.a) bVar : null;
                if (aVar != null && (listO0 = aVar.O0()) != null) {
                    a(str, str2, listO0);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x016b  */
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
    public final List<jt.b> b(@NotNull IDMComponent iDMComponent, @Nullable JSONObject jSONObject, @NotNull AISkuPanelViewModel aISkuPanelViewModel) {
        char c;
        GalaxyComponent galaxyComponent;
        Object obj;
        Object obj2;
        Object obj3;
        JSONObject fields;
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-883834553")) {
            return (List) iSurgeon.surgeon$dispatch("-883834553", new Object[]{this, iDMComponent, jSONObject, aISkuPanelViewModel});
        }
        kotlin.jvm.internal.i.f(iDMComponent, "component");
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "skuVM");
        ArrayList<jt.b> arrayList = new ArrayList();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "110208733")) {
            galaxyComponent = (GalaxyComponent) iSurgeon2.surgeon$dispatch("110208733", new Object[]{this, iDMComponent});
            c = 0;
        } else {
            Object objClone = iDMComponent.getData().clone();
            kotlin.jvm.internal.i.d(objClone, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
            JSONObject jSONObject2 = (JSONObject) objClone;
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObject4 = iDMComponent.getData().getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
            if (jSONObject4 != null) {
                for (Map.Entry entry : jSONObject4.entrySet()) {
                    Object value = entry.getValue();
                    if (value instanceof JSONObject) {
                        Object key = entry.getKey();
                        Object objClone2 = ((JSONObject) value).clone();
                        kotlin.jvm.internal.i.d(objClone2, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                        jSONObject3.put(key, (JSONObject) objClone2);
                    } else {
                        jSONObject3.put(entry.getKey(), value);
                    }
                }
            }
            c = 0;
            jSONObject2.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObject3);
            String containerType = iDMComponent.getContainerType();
            JSONObject containerInfo = iDMComponent.getContainerInfo();
            GalaxyComponent galaxyComponent2 = iDMComponent instanceof GalaxyComponent ? (GalaxyComponent) iDMComponent : null;
            Map<String, List<IDMEvent>> eventMap = galaxyComponent2 != null ? galaxyComponent2.getEventMap() : null;
            if (!(eventMap instanceof Map)) {
                eventMap = null;
            }
            GalaxyComponent galaxyComponent3 = new GalaxyComponent(jSONObject2, containerType, containerInfo, eventMap);
            galaxyComponent3.setComponentKey(iDMComponent.getKey());
            galaxyComponent = galaxyComponent3;
        }
        JSONObject fields2 = iDMComponent.getFields();
        if (kotlin.jvm.internal.i.a(fields2 != null ? fields2.getString("needParse") : null, "true")) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1354358293")) {
                Object[] objArr = new Object[3];
                objArr[c] = this;
                objArr[1] = galaxyComponent;
                objArr[2] = jSONObject;
                iSurgeon3.surgeon$dispatch("-1354358293", objArr);
            } else if (galaxyComponent != null && (fields = galaxyComponent.getFields()) != null && (!fields.isEmpty())) {
                for (Map.Entry entry2 : galaxyComponent.getFields().entrySet()) {
                    kotlin.jvm.internal.i.e(entry2, "entry");
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "1701155342")) {
                        Object[] objArr2 = new Object[2];
                        objArr2[c] = this;
                        objArr2[1] = entry2;
                        zBooleanValue = ((Boolean) iSurgeon4.surgeon$dispatch("1701155342", objArr2)).booleanValue();
                    } else {
                        Object value2 = entry2.getValue();
                        boolean z = value2 instanceof String;
                        if (z && !w.u((CharSequence) value2, "$", false)) {
                            zBooleanValue = false;
                        } else if (z) {
                            zBooleanValue = true;
                        } else {
                            zBooleanValue = false;
                        }
                    }
                    if (zBooleanValue) {
                        entry2.setValue(pe0.b.b(jSONObject, entry2.getValue()));
                    }
                    c = 0;
                }
            }
        }
        galaxyComponent.getClass();
        String strC = p20.a.c(galaxyComponent);
        if (strC != null) {
            int iHashCode = strC.hashCode();
            if (iHashCode != -1052618729) {
                if (iHashCode != 96542) {
                    if (iHashCode == 128119817 && strC.equals(IGlobalHouyiService.Constant.TYPE_DINAMICX)) {
                        try {
                            obj3 = Result.constructor-impl(Boolean.valueOf(arrayList.add(new com.aliexpress.android.moduleaisku.viewmodel.a(galaxyComponent, aISkuPanelViewModel))));
                        } catch (Throwable th) {
                            obj3 = Result.constructor-impl(kotlin.g.a(th));
                        }
                        Throwable th2 = Result.exceptionOrNull-impl(obj3);
                        if (th2 != null) {
                            th2.printStackTrace();
                        }
                    }
                } else if (strC.equals(IGlobalHouyiService.Constant.TYPE_AHE)) {
                    try {
                        obj2 = Result.constructor-impl(Boolean.valueOf(arrayList.add(new com.aliexpress.android.moduleaisku.viewmodel.a(galaxyComponent, aISkuPanelViewModel))));
                    } catch (Throwable th3) {
                        obj2 = Result.constructor-impl(kotlin.g.a(th3));
                    }
                    Throwable th4 = Result.exceptionOrNull-impl(obj2);
                    if (th4 != null) {
                        th4.printStackTrace();
                    }
                }
            } else if (strC.equals("native")) {
                try {
                    a3 a3Var = this.c;
                    String compName = galaxyComponent.getCompName();
                    if (compName == null) {
                        compName = InitSecurityBridge.BLANK_STRING;
                    }
                    obj = Result.constructor-impl(Boolean.valueOf(arrayList.addAll(a3Var.c(compName, aISkuPanelViewModel, galaxyComponent, jSONObject))));
                } catch (Throwable th5) {
                    obj = Result.constructor-impl(kotlin.g.a(th5));
                }
                Throwable th6 = Result.exceptionOrNull-impl(obj);
                if (th6 != null) {
                    th6.printStackTrace();
                }
            }
        }
        String key2 = galaxyComponent.getKey();
        kotlin.jvm.internal.i.e(key2, "componentCopy.key");
        a(key2, galaxyComponent.getCompName(), arrayList);
        for (jt.b bVar : arrayList) {
            if (bVar instanceof q0) {
                ((q0) bVar).setDataRoot(jSONObject);
            }
        }
        return arrayList;
    }

    @NotNull
    public final jt.a c(@Nullable JSONObject jSONObject, @Nullable ArrayList arrayList, @NotNull AISkuPanelViewModel aISkuPanelViewModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1802305875")) {
            return (jt.a) iSurgeon.surgeon$dispatch("1802305875", new Object[]{this, jSONObject, arrayList, aISkuPanelViewModel});
        }
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "skuVM");
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                IDMComponent iDMComponent = (IDMComponent) it.next();
                List<jt.b> listB = b(iDMComponent, jSONObject, aISkuPanelViewModel);
                String position = iDMComponent.getPosition();
                if (kotlin.jvm.internal.i.a(position, "footer")) {
                    arrayList4.addAll(listB);
                } else if (kotlin.jvm.internal.i.a(position, "header")) {
                    arrayList2.addAll(listB);
                } else {
                    arrayList3.addAll(listB);
                }
            }
        }
        return new jt.a(arrayList2, arrayList3, arrayList4, this.a.b());
    }

    @Nullable
    public final List<IDMComponent> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1559576845") ? (List) iSurgeon.surgeon$dispatch("1559576845", new Object[]{this}) : this.a.getComponents();
    }

    @NotNull
    public final jt.a e(@Nullable JSONObject jSONObject, @NotNull AISkuPanelViewModel aISkuPanelViewModel) {
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        JSONObject jSONObject3 = null;
        if (InstrumentAPI.support(iSurgeon, "-1118511462")) {
            return (jt.a) iSurgeon.surgeon$dispatch("-1118511462", new Object[]{this, jSONObject, aISkuPanelViewModel, null});
        }
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "skuVM");
        JSONObject jSONObject4 = jSONObject != null ? jSONObject.getJSONObject("result") : null;
        this.b.b(jSONObject4);
        if (jSONObject4 != null && (jSONObject2 = jSONObject4.getJSONObject("global")) != null) {
            jSONObject3 = jSONObject2.getJSONObject("bizContext");
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1791435364")) {
            return (jt.a) iSurgeon2.surgeon$dispatch("1791435364", new Object[]{this, jSONObject3, aISkuPanelViewModel});
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        com.aliexpress.android.galaxy.datamodel.imp.a aVar = this.a;
        List<IDMComponent> components = aVar.getComponents();
        if (components != null) {
            for (IDMComponent iDMComponent : components) {
                if (iDMComponent != null) {
                    List<jt.b> listB = b(iDMComponent, jSONObject3, aISkuPanelViewModel);
                    String position = iDMComponent.getPosition();
                    if (kotlin.jvm.internal.i.a(position, "footer")) {
                        arrayList3.addAll(listB);
                    } else if (kotlin.jvm.internal.i.a(position, "header")) {
                        arrayList.addAll(listB);
                    } else {
                        arrayList2.addAll(listB);
                    }
                }
            }
        }
        return new jt.a(arrayList, arrayList2, arrayList3, aVar.b());
    }

    public final void f(@NotNull b3 b3Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1346384900")) {
            iSurgeon.surgeon$dispatch("1346384900", new Object[]{this, b3Var});
        } else {
            this.c.d(b3Var);
        }
    }
}
