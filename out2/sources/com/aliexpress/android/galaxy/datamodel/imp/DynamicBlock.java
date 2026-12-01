package com.aliexpress.android.galaxy.datamodel.imp;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.imp.DMContext;
import com.taobao.android.ultron.datamodel.imp.ExtendBlock;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class DynamicBlock extends ExtendBlock implements Cloneable, Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    Map<String, List<IGalaxyComponent>> dynamicComponents;
    Map<String, JSONObject> dynamicStructure;
    private IGalaxyComponent mDynamicComponent;

    public DynamicBlock(IGalaxyComponent iGalaxyComponent) {
        super(iGalaxyComponent);
        this.dynamicComponents = new LinkedHashMap();
        this.dynamicStructure = new HashMap();
        this.mDynamicComponent = iGalaxyComponent;
    }

    private void addStructureInternal(String str, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1208292448")) {
            iSurgeon.surgeon$dispatch("1208292448", new Object[]{this, str, jSONObject});
            return;
        }
        if (jSONObject == null || TextUtils.isEmpty(str)) {
            return;
        }
        JSONObject jSONObject2 = this.dynamicStructure.get(str);
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        if (!jSONObject.containsKey(str)) {
            this.dynamicStructure.remove(str);
            return;
        }
        JSONArray jSONArray = jSONObject.getJSONArray(str);
        jSONObject2.put(str, jSONArray);
        for (int i = 0; i < jSONArray.size(); i++) {
            Object obj = jSONArray.get(i);
            if (obj instanceof String) {
                handleSubKeyArray((String) obj, jSONObject, jSONObject2);
            }
        }
        this.dynamicStructure.put(str, jSONObject2);
    }

    private void handleSubKeyArray(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-377730099")) {
            iSurgeon.surgeon$dispatch("-377730099", new Object[]{this, str, jSONObject, jSONObject2});
            return;
        }
        if (str == null || !jSONObject.containsKey(str)) {
            return;
        }
        JSONArray jSONArray = jSONObject.getJSONArray(str);
        jSONObject2.put(str, jSONArray);
        for (int i = 0; i < jSONArray.size(); i++) {
            Object obj = jSONArray.get(i);
            if (obj instanceof String) {
                handleSubKeyArray((String) obj, jSONObject, jSONObject2);
            }
        }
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
    @Deprecated
    public void addBlock(String str, List<IDMComponent> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "315298276")) {
            iSurgeon.surgeon$dispatch("315298276", new Object[]{this, str, list});
            return;
        }
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (IDMComponent iDMComponent : list) {
            if (!(iDMComponent instanceof GalaxyComponent)) {
                arrayList.add((IGalaxyComponent) iDMComponent);
            }
        }
        addDynamicSubComponents(str, arrayList);
    }

    public void addDynamicSubComponents(String str, List<IGalaxyComponent> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-268200872")) {
            iSurgeon.surgeon$dispatch("-268200872", new Object[]{this, str, list});
        } else {
            this.dynamicComponents.put(str, list);
        }
    }

    @Deprecated
    public void addHierarchy(String str, DMContext dMContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-260894869")) {
            iSurgeon.surgeon$dispatch("-260894869", new Object[]{this, str, dMContext});
        } else {
            if (dMContext == null) {
                return;
            }
            addStructureInternal(str, dMContext.getStructure());
        }
    }

    public void addStructure(String str, a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "328636248")) {
            iSurgeon.surgeon$dispatch("328636248", new Object[]{this, str, aVar});
            return;
        }
        if (aVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        JSONObject jSONObject = this.dynamicStructure.get(str);
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObjectO = aVar.o();
        if (!jSONObjectO.containsKey(str)) {
            this.dynamicStructure.remove(str);
            return;
        }
        JSONArray jSONArray = jSONObjectO.getJSONArray(str);
        jSONObject.put(str, jSONArray);
        for (int i = 0; i < jSONArray.size(); i++) {
            Object obj = jSONArray.get(i);
            if (obj instanceof String) {
                handleSubKeyArray((String) obj, jSONObjectO, jSONObject);
            }
        }
        this.dynamicStructure.put(str, jSONObject);
    }

    @Deprecated
    public JSONObject getBlockHierarchy(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-530533151") ? (JSONObject) iSurgeon.surgeon$dispatch("-530533151", new Object[]{this, str}) : getDynamicStructure(str);
    }

    public IGalaxyComponent getDynamicComponent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2001622700") ? (IGalaxyComponent) iSurgeon.surgeon$dispatch("-2001622700", new Object[]{this}) : this.mDynamicComponent;
    }

    public List<IGalaxyComponent> getDynamicComponentList() {
        List<IGalaxyComponent> value;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-804929212")) {
            return (List) iSurgeon.surgeon$dispatch("-804929212", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, List<IGalaxyComponent>> entry : this.dynamicComponents.entrySet()) {
            if (entry != null && (value = entry.getValue()) != null && !value.isEmpty()) {
                arrayList.addAll(value);
            }
        }
        return arrayList;
    }

    @Nullable
    public JSONObject getDynamicStructure(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1699602965")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1699602965", new Object[]{this, str});
        }
        if (this.dynamicStructure.containsKey(str)) {
            return this.dynamicStructure.get(str);
        }
        return null;
    }

    @Deprecated
    public IDMComponent getExtendBlock() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-734065700") ? (IDMComponent) iSurgeon.surgeon$dispatch("-734065700", new Object[]{this}) : getDynamicComponent();
    }

    @Deprecated
    public List<IDMComponent> getblockComponentList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1832098966") ? (List) iSurgeon.surgeon$dispatch("1832098966", new Object[]{this}) : new ArrayList(getDynamicComponentList());
    }

    public void updateDynamicComponent(IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "372752501")) {
            iSurgeon.surgeon$dispatch("372752501", new Object[]{this, iGalaxyComponent});
        } else {
            this.mDynamicComponent = iGalaxyComponent;
        }
    }

    @Deprecated
    public void updateExtendBlock(IDMComponent iDMComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1685404695")) {
            iSurgeon.surgeon$dispatch("-1685404695", new Object[]{this, iDMComponent});
        } else if (iDMComponent instanceof IGalaxyComponent) {
            updateDynamicComponent((IGalaxyComponent) iDMComponent);
        }
    }
}
