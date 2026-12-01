package com.aliexpress.android.moduleaidetail.ui;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.moduleaidetail.types.RenderDataType;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b0 extends jt.c.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AIProductDetailViewModel a;

    @NotNull
    public final LinkedHashMap b;

    @Nullable
    public a0 c;

    @Nullable
    public List<? extends IGalaxyComponent> d;

    @NotNull
    public final LinkedHashMap e;

    public b0(@NotNull AIProductDetailViewModel aIProductDetailViewModel) {
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailVm");
        this.a = aIProductDetailViewModel;
        this.b = new LinkedHashMap();
        this.e = new LinkedHashMap();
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
    @Override // jt.c.b
    @Nullable
    public final List<jt.b> b(@NotNull IGalaxyComponent iGalaxyComponent) {
        GalaxyComponent galaxyComponent;
        JSONObject jSONObject;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "242458378")) {
            return (List) iSurgeon.surgeon$dispatch("242458378", new Object[]{this, iGalaxyComponent});
        }
        kotlin.jvm.internal.i.f(iGalaxyComponent, "component");
        kv1.l lVar = (kv1.l) this.e.get(iGalaxyComponent.getCompName());
        List listB = null;
        if (lVar != null && !((Boolean) lVar.invoke(iGalaxyComponent)).booleanValue()) {
            return null;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "654212902")) {
            galaxyComponent = (GalaxyComponent) iSurgeon2.surgeon$dispatch("654212902", new Object[]{this, iGalaxyComponent});
        } else {
            JSONObject data = iGalaxyComponent.getData();
            Object objClone = data != null ? data.clone() : null;
            JSONObject jSONObject2 = objClone instanceof JSONObject ? (JSONObject) objClone : null;
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            JSONObject jSONObject3 = new JSONObject();
            JSONObject data2 = iGalaxyComponent.getData();
            if (data2 != null && (jSONObject = data2.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS)) != null) {
                for (Map.Entry entry : jSONObject.entrySet()) {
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
            jSONObject2.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObject3);
            GalaxyComponent galaxyComponent2 = new GalaxyComponent(jSONObject2, iGalaxyComponent.getEngineType(), iGalaxyComponent.getEngineInfo(), iGalaxyComponent.getEventMapGalaxy());
            galaxyComponent2.setComponentKey(iGalaxyComponent.getKey());
            galaxyComponent = galaxyComponent2;
        }
        j1 j1Var = (j1) this.b.get(galaxyComponent.getCompName());
        AIProductDetailViewModel aIProductDetailViewModel = this.a;
        if (j1Var == null) {
            String engineType = galaxyComponent.getEngineType();
            if (kotlin.jvm.internal.i.a(engineType, IGlobalHouyiService.Constant.TYPE_AHE)) {
                RenderDataType renderDataTypeF = f();
                kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailVM");
                kotlin.jvm.internal.i.f(renderDataTypeF, "renderDataType");
                String engineType2 = galaxyComponent.getEngineType();
                String tag = InitSecurityBridge.BLANK_STRING;
                String str2 = engineType2 == null ? InitSecurityBridge.BLANK_STRING : engineType2;
                JSONObject engineInfo = galaxyComponent.getEngineInfo();
                String string = engineInfo != null ? engineInfo.getString("compName") : null;
                if (string == null) {
                    if (kotlin.jvm.internal.i.a(galaxyComponent.getCompName(), "biz")) {
                        tag = galaxyComponent.getTag();
                    } else {
                        String compName = galaxyComponent.getCompName();
                        if (compName != null) {
                            tag = compName;
                        }
                    }
                    kotlin.jvm.internal.i.e(tag, "if (data.compName == \"bi… else data.compName ?: \"\"");
                    str = tag;
                } else {
                    str = string;
                }
                listB = kotlin.collections.q.b(new a(aIProductDetailViewModel, galaxyComponent, str2, str, renderDataTypeF));
            } else if (kotlin.jvm.internal.i.a(engineType, "native")) {
                listB = kotlin.collections.q.b(new c0(aIProductDetailViewModel, galaxyComponent, f()));
            }
        } else if (j1Var instanceof i1) {
            a0 a0Var = this.c;
            if (a0Var == null) {
                return EmptyList.INSTANCE;
            }
            listB = ((i1) j1Var).b(aIProductDetailViewModel, galaxyComponent, a0Var, f());
        } else {
            listB = kotlin.collections.q.b(j1Var.a(aIProductDetailViewModel, galaxyComponent, f()));
        }
        if (listB != null) {
            String key2 = galaxyComponent.getKey();
            kotlin.jvm.internal.i.e(key2, "componentCopy.key");
            c(key2, galaxyComponent.getCompName(), listB);
        }
        return listB;
    }

    public final void c(String str, String str2, List list) {
        List<jt.b> listT0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1597586082")) {
            iSurgeon.surgeon$dispatch("-1597586082", new Object[]{this, list, str, str2});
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
                com.aliexpress.android.moduleaidetail.ui.description.j jVar = bVar instanceof com.aliexpress.android.moduleaidetail.ui.description.j ? (com.aliexpress.android.moduleaidetail.ui.description.j) bVar : null;
                if (jVar != null && (listT0 = jVar.T0()) != null) {
                    c(str, str2, listT0);
                }
            }
        }
    }

    public final void d(@NotNull com.aliexpress.android.galaxy.datamodel.imp.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1957687458")) {
            iSurgeon.surgeon$dispatch("-1957687458", new Object[]{this, aVar});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "galaxyContext");
        List<IGalaxyComponent> listC = aVar.c();
        this.d = listC != null ? kotlin.collections.y.i0(listC) : null;
    }

    @NotNull
    public final List<IGalaxyComponent> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1202831682")) {
            return (List) iSurgeon.surgeon$dispatch("-1202831682", new Object[]{this});
        }
        List list = this.d;
        return list == null ? EmptyList.INSTANCE : list;
    }

    public final RenderDataType f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1816958500")) {
            return (RenderDataType) iSurgeon.surgeon$dispatch("1816958500", new Object[]{this});
        }
        RenderDataType renderDataTypeB = this.a.h2().b();
        return renderDataTypeB == null ? RenderDataType.REAL_DATA : renderDataTypeB;
    }

    @NotNull
    public final List<jt.b> g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1980914530")) {
            return (List) iSurgeon.surgeon$dispatch("1980914530", new Object[]{this});
        }
        List<? extends IGalaxyComponent> list = this.d;
        if (list == null) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            EmptyList emptyListB = b((IGalaxyComponent) it.next());
            if (emptyListB == null) {
                emptyListB = EmptyList.INSTANCE;
            }
            kotlin.collections.v.q(arrayList, (Iterable) emptyListB);
        }
        return arrayList;
    }

    public final void h(@NotNull String str, @NotNull j1 j1Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1828417899")) {
            iSurgeon.surgeon$dispatch("-1828417899", new Object[]{this, str, j1Var});
            return;
        }
        kotlin.jvm.internal.i.f(str, "compName");
        kotlin.jvm.internal.i.f(j1Var, "factory");
        this.b.put(str, j1Var);
    }

    public final void i(@NotNull a0 a0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1780025914")) {
            iSurgeon.surgeon$dispatch("-1780025914", new Object[]{this, a0Var});
        } else {
            kotlin.jvm.internal.i.f(a0Var, "registry");
            this.c = a0Var;
        }
    }
}
