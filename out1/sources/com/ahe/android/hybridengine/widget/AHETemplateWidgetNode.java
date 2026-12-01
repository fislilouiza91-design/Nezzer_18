package com.ahe.android.hybridengine.widget;

import android.content.Context;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.l0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.core.sticky.StickyScrollableLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.FalcoContainerSpan;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHETemplateWidgetNode extends AHELinearLayoutWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHETEMPLATE_BINDSLOT = 1454898352104842311L;
    public static final long AHETEMPLATE_CELLTYPE = 1744786664651967082L;
    public static final long AHETEMPLATE_COLSPAN = 4730601489860228727L;
    public static final long AHETEMPLATE_HASPARAMS = -1664973152736847703L;
    public static final long AHETEMPLATE_HASSLOT = 4914428794176997221L;
    public static final long AHETEMPLATE_IF = 795925;
    public static final int AHETEMPLATE_IF_FALSE = 0;
    public static final int AHETEMPLATE_IF_TRUE = 1;
    public static final long AHETEMPLATE_NAME = 36442092789L;
    public static final long AHETEMPLATE_ONSTICKYCHANGE = 2228800223520853672L;
    public static final long AHETEMPLATE_REUSEIDENTIFIER = 7681326167334452278L;
    public static final long AHETEMPLATE_SLOTID = 10150200245776565L;
    public static final long AHETEMPLATE_STICKY = 10152462037879005L;
    public static final long AHETEMPLATE_STICKYOFFSET = 2669229465858660874L;
    public static final int AHETEMPLATE_STICKY_FALSE = 0;
    public static final int AHETEMPLATE_STICKY_TRUE = 1;
    public static final long AHETEMPLATE_TEMPLATE = -2672413305820574652L;
    public static final long AHETEMPLATE_URL = 528128262;
    public static final long AHETEMPLATE_VERSION = 5435381891761953165L;
    public static final long AHETEMPLATE__SLOTINFOLIST = 7864077457524918358L;
    public static final long AHETEMPLATE__TEMPLATEDATA = 324196793780517186L;
    public static final long AHETEMPLATE___STORAGETYPE = -4416109363904538046L;
    public static final int STORAGE_TYPE_RESULT_TYPE_CONSTANT_DESCRIPTION = 2;
    public static final int STORAGE_TYPE_RESULT_TYPE_DYNAMIC_DESCRIPTION = 3;
    public static final int STORAGE_TYPE_RESULT_TYPE_INLINE = 1;
    private int __StorageType;
    private JSONArray _slotInfoList;
    private JSONObject _templateData;
    private int attrIf;
    private String bindSlot;
    private String celltype;
    private int colspan;
    int dataIndex;
    private int hasParams;
    private boolean hasProcessContainsSlotIdTemplate;
    private boolean hasSlot;
    private String name;
    private JSONObject parsedTemplateData;
    private String reuseIdentifier;
    private String slotId;
    private JSONObject slotInfoJObj;
    private FalcoContainerSpan span;
    private int sticky;
    private int stickyOffset;
    private String url;
    private String version;

    @WidgetNode(id = AHETemplateWidgetNode.AHETEMPLATE_TEMPLATE)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1824913767") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1824913767", new Object[]{this, obj}) : new AHETemplateWidgetNode();
        }
    }

    public AHETemplateWidgetNode() {
        this.disableFlatten = true;
    }

    private com.ahe.android.hybridengine.x getAHERemoteChildTemplateManager() {
        AHETemplateItem aHETemplateItem;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-724060251")) {
            return (com.ahe.android.hybridengine.x) iSurgeon.surgeon$dispatch("-724060251", new Object[]{this});
        }
        if (getAHERuntimeContext() == null || getAHERuntimeContext().v() == null || getAHERuntimeContext().v().e() == null) {
            return null;
        }
        AHEngine aHEngineE = getAHERuntimeContext().v().e();
        AHERootView aHERootViewT = getAHERuntimeContext().T();
        if (aHERootViewT == null || (aHETemplateItem = aHERootViewT.getAHETemplateItem()) == null) {
            return null;
        }
        com.ahe.android.hybridengine.x xVar = aHEngineE.t().get(aHETemplateItem.getIdentifier());
        if (xVar != null) {
            return xVar;
        }
        com.ahe.android.hybridengine.x xVar2 = new com.ahe.android.hybridengine.x();
        aHEngineE.t().put(aHETemplateItem.getIdentifier(), xVar2);
        return xVar2;
    }

    private JSONObject processSlotInfo(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-48043133")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-48043133", new Object[]{this, aHEWidgetNode});
        }
        if (aHEWidgetNode == null) {
            return null;
        }
        AHEWidgetNode aHEWidgetNodeQueryRootWidgetNode = aHEWidgetNode.queryRootWidgetNode();
        if (aHEWidgetNodeQueryRootWidgetNode != null) {
            AHEWidgetNode aHEWidgetNode2 = aHEWidgetNodeQueryRootWidgetNode.parentWidget;
            if (aHEWidgetNode2 instanceof AHETemplateWidgetNode) {
                AHETemplateWidgetNode aHETemplateWidgetNode = (AHETemplateWidgetNode) aHEWidgetNode2;
                JSONObject jSONObject = aHETemplateWidgetNode.slotInfoJObj;
                if (jSONObject == null) {
                    return processSlotInfo(aHETemplateWidgetNode);
                }
                String name = getAHERuntimeContext().k().getName();
                JSONObject jSONObject2 = jSONObject.getJSONObject(name);
                if (jSONObject2 == null) {
                    b5.b.a("对应的父节点 " + name + "找不到slot信息");
                    return null;
                }
                JSONObject jSONObject3 = jSONObject2.getJSONObject(this.slotId);
                if (jSONObject3 == null) {
                    b5.b.a("对应的slotId " + this.slotId + " 找不到slot信息");
                }
                b5.a.a("找到slot信息" + JSON.toJSONString(jSONObject3));
                return jSONObject3;
            }
        }
        b5.a.c("坑位 " + this.slotId + " 发生错误 找不到slot信息");
        return null;
    }

    private void processTemplateData(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1120299445")) {
            iSurgeon.surgeon$dispatch("1120299445", new Object[]{this, jSONObject});
            return;
        }
        this.parsedTemplateData = null;
        if (jSONObject == null) {
            return;
        }
        this._templateData = jSONObject;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void bindRuntimeContext(AHERuntimeContext aHERuntimeContext, boolean z10) {
        Object objX;
        int iY;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "73476896")) {
            iSurgeon.surgeon$dispatch("73476896", new Object[]{this, aHERuntimeContext, Boolean.valueOf(z10)});
            return;
        }
        if (aHERuntimeContext == null) {
            return;
        }
        if (z10) {
            objX = this.AHERuntimeContext.X();
            iY = this.AHERuntimeContext.Y();
        } else {
            objX = null;
            iY = 0;
        }
        AHERuntimeContext aHERuntimeContext2 = this.AHERuntimeContext;
        if (aHERuntimeContext2 != aHERuntimeContext) {
            Map<String, s4.d> mapW = aHERuntimeContext2.w();
            AHERuntimeContext aHERuntimeContextB = aHERuntimeContext.b(this);
            this.AHERuntimeContext = aHERuntimeContextB;
            aHERuntimeContextB.t0(mapW);
            if (z10) {
                this.AHERuntimeContext.C0(objX);
                this.AHERuntimeContext.D0(iY);
            }
        }
        AHEWidgetNode childAt = getChildAt(0);
        if (childAt == null || childAt.getAHERuntimeContext() == null) {
            b5.a.f("AEHybridX", "template deepCopyChildNode child or child runtimeContext is null!!!");
            return;
        }
        AHERuntimeContext aHERuntimeContextB2 = childAt.getAHERuntimeContext().b(childAt);
        if (objX instanceof JSONObject) {
            aHERuntimeContextB2.q0((JSONObject) objX);
        }
        AHETemplateItem aHETemplateItem = new AHETemplateItem();
        aHETemplateItem.name = this.name;
        aHETemplateItem.version = Long.parseLong(this.version);
        aHERuntimeContextB2.o0(aHETemplateItem);
        childAt.bindRuntimeContext(aHERuntimeContextB2, z10);
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-663317502") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-663317502", new Object[]{this, obj}) : new AHETemplateWidgetNode();
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public AHEWidgetNode deepClone(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-621516753")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("-621516753", new Object[]{this, aHERuntimeContext});
        }
        AHEWidgetNode aHEWidgetNode = (AHEWidgetNode) shallowClone(aHERuntimeContext, true);
        AHERuntimeContext aHERuntimeContextB = aHERuntimeContext.b(this);
        AHETemplateItem aHETemplateItem = new AHETemplateItem();
        aHETemplateItem.name = this.name;
        try {
            if (!TextUtils.isEmpty(this.version)) {
                aHETemplateItem.version = Long.valueOf(this.version).longValue();
            }
        } catch (NumberFormatException e10) {
            n4.a.b(e10);
        }
        aHETemplateItem.templateUrl = this.url;
        if (aHERuntimeContext.k() != null && aHERuntimeContext.k().packageInfo != null) {
            o5.h hVar = new o5.h();
            hVar.f15033a = aHERuntimeContext.k().packageInfo.f15033a;
            hVar.f15034b = aHERuntimeContext.k().packageInfo.f15034b;
            aHETemplateItem.packageInfo = hVar;
            b5.a.p("AHETemplateWidgetNode deepClone 写packageinfo信息");
        }
        aHERuntimeContextB.o0(aHETemplateItem);
        if (this.children != null) {
            aHEWidgetNode.children = new ArrayList();
            for (int i10 = 0; i10 < this.children.size(); i10++) {
                aHEWidgetNode.addChild(this.children.get(i10).deepClone(aHERuntimeContextB), false);
            }
        }
        return aHEWidgetNode;
    }

    public AHEWidgetNode deepCopyChildNode(AHERuntimeContext aHERuntimeContext) {
        AHEWidgetNode childAt;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2116486851")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("2116486851", new Object[]{this, aHERuntimeContext});
        }
        AHEWidgetNode aHEWidgetNode = (AHEWidgetNode) shallowClone(aHERuntimeContext, true);
        aHEWidgetNode.setSourceWidget(getSourceWidget());
        b.a(aHEWidgetNode);
        if (!isRemote() && (childAt = getChildAt(0)) != null && childAt.getAHERuntimeContext() != null) {
            AHERuntimeContext aHERuntimeContextB = childAt.getAHERuntimeContext().b(childAt);
            if (aHERuntimeContext.X() instanceof JSONObject) {
                aHERuntimeContextB.q0((JSONObject) aHERuntimeContext.X());
            }
            aHEWidgetNode.addChild(b.c(childAt, aHERuntimeContextB), false);
        }
        return aHEWidgetNode;
    }

    public String getCelltype() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "330357924") ? (String) iSurgeon.surgeon$dispatch("330357924", new Object[]{this}) : this.celltype;
    }

    public boolean getHasSlot() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "796339006") ? ((Boolean) iSurgeon.surgeon$dispatch("796339006", new Object[]{this})).booleanValue() : this.hasSlot;
    }

    public String getName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1084286829") ? (String) iSurgeon.surgeon$dispatch("-1084286829", new Object[]{this}) : this.name;
    }

    public JSONObject getParsedTemplateData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2129918435") ? (JSONObject) iSurgeon.surgeon$dispatch("2129918435", new Object[]{this}) : this.parsedTemplateData;
    }

    public String getReuseIdentifier() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "937572267") ? (String) iSurgeon.surgeon$dispatch("937572267", new Object[]{this}) : this.reuseIdentifier;
    }

    public String getSlotId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1805101953") ? (String) iSurgeon.surgeon$dispatch("1805101953", new Object[]{this}) : this.slotId;
    }

    public FalcoContainerSpan getSpan() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1977942431") ? (FalcoContainerSpan) iSurgeon.surgeon$dispatch("1977942431", new Object[]{this}) : this.span;
    }

    public int getStickyOffset() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-220187217") ? ((Integer) iSurgeon.surgeon$dispatch("-220187217", new Object[]{this})).intValue() : this.stickyOffset;
    }

    public String getTemplateInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "91105488")) {
            return (String) iSurgeon.surgeon$dispatch("91105488", new Object[]{this});
        }
        return this.name + "_" + this.version;
    }

    public String getUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-49734051") ? (String) iSurgeon.surgeon$dispatch("-49734051", new Object[]{this}) : this.url;
    }

    public String getVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "475438534") ? (String) iSurgeon.surgeon$dispatch("475438534", new Object[]{this}) : this.version;
    }

    public int get__StorageType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "718751632") ? ((Integer) iSurgeon.surgeon$dispatch("718751632", new Object[]{this})).intValue() : this.__StorageType;
    }

    public JSONObject get_templateData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-773173457") ? (JSONObject) iSurgeon.surgeon$dispatch("-773173457", new Object[]{this}) : this._templateData;
    }

    public boolean isFullSpan() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "903410013")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("903410013", new Object[]{this})).booleanValue();
        }
        return this.colspan > 1 || isSticky();
    }

    public boolean isRemote() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1276193872")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1276193872", new Object[]{this})).booleanValue();
        }
        return this.__StorageType == 3;
    }

    public boolean isSticky() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1977357101")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1977357101", new Object[]{this})).booleanValue();
        }
        return this.sticky == 1;
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBeforeBindChildData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1620774621")) {
            iSurgeon.surgeon$dispatch("-1620774621", new Object[]{this});
        } else {
            super.onBeforeBindChildData();
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBeginParser(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1141126321")) {
            iSurgeon.surgeon$dispatch("-1141126321", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.parsedTemplateData = null;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBindEvent(Context context, View view, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1463977514")) {
            iSurgeon.surgeon$dispatch("1463977514", new Object[]{this, context, view, Long.valueOf(j10)});
        } else {
            super.onBindEvent(context, view, j10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1144369906")) {
            iSurgeon.surgeon$dispatch("-1144369906", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHETemplateWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z10);
        AHETemplateWidgetNode aHETemplateWidgetNode = (AHETemplateWidgetNode) aHEWidgetNode;
        this.celltype = aHETemplateWidgetNode.celltype;
        this.colspan = aHETemplateWidgetNode.colspan;
        this.attrIf = aHETemplateWidgetNode.attrIf;
        this.name = aHETemplateWidgetNode.name;
        this.sticky = aHETemplateWidgetNode.sticky;
        this.stickyOffset = aHETemplateWidgetNode.stickyOffset;
        this.url = aHETemplateWidgetNode.url;
        this.version = aHETemplateWidgetNode.version;
        this.__StorageType = aHETemplateWidgetNode.__StorageType;
        this.span = aHETemplateWidgetNode.span;
        this._templateData = aHETemplateWidgetNode._templateData;
        this.parsedTemplateData = aHETemplateWidgetNode.parsedTemplateData;
        this.bindSlot = aHETemplateWidgetNode.bindSlot;
        this.hasParams = aHETemplateWidgetNode.hasParams;
        this.hasSlot = aHETemplateWidgetNode.hasSlot;
        this.slotId = aHETemplateWidgetNode.slotId;
        this._slotInfoList = aHETemplateWidgetNode._slotInfoList;
        this.slotInfoJObj = aHETemplateWidgetNode.slotInfoJObj;
        this.hasProcessContainsSlotIdTemplate = aHETemplateWidgetNode.hasProcessContainsSlotIdTemplate;
        this.reuseIdentifier = aHETemplateWidgetNode.reuseIdentifier;
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "601016654") ? (View) iSurgeon.surgeon$dispatch("601016654", new Object[]{this, context}) : super.onCreateView(context);
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1449846849")) {
            iSurgeon.surgeon$dispatch("1449846849", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            super.onLayout(z10, i10, i11, i12, i13);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-689099313")) {
            iSurgeon.surgeon$dispatch("-689099313", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else {
            super.onMeasure(i10, i11);
        }
    }

    public final void onProcessRemoteTemplate(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1268588293")) {
            iSurgeon.surgeon$dispatch("1268588293", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        try {
            if (isRemote() && getChildrenCount() <= 0) {
                if (!TextUtils.isEmpty(this.slotId)) {
                    processContainsSlotIdTemplate();
                }
                removeAllChild();
                AHETemplateItem aHETemplateItem = new AHETemplateItem();
                aHETemplateItem.name = getName();
                if (!TextUtils.isEmpty(getVersion())) {
                    aHETemplateItem.version = Long.parseLong(getVersion());
                }
                aHETemplateItem.templateUrl = getUrl();
                com.ahe.android.hybridengine.x aHERemoteChildTemplateManager = getAHERemoteChildTemplateManager();
                if (aHERemoteChildTemplateManager == null) {
                    return;
                }
                l0 l0VarG = aHERemoteChildTemplateManager.g(getAHERuntimeContext());
                if (l0VarG == null) {
                    b5.b.a("AHERemoteChildTemplateManager.getTemplateManger(getAHERuntimeContext()) == null");
                }
                AHETemplateItem aHETemplateItemF = aHERemoteChildTemplateManager.f(l0VarG, aHETemplateItem);
                if (aHERemoteChildTemplateManager.h(aHETemplateItemF, aHETemplateItem)) {
                    AHEWidgetNode aHEWidgetNodeD = aHERemoteChildTemplateManager.d(aHETemplateItemF, getAHERuntimeContext(), l0VarG, i10);
                    if (aHEWidgetNodeD != null) {
                        addChild(aHEWidgetNodeD, false);
                        return;
                    }
                    b5.b.a("同步获取模版失败" + aHETemplateItem.getIdentifier());
                    return;
                }
                if (aHETemplateItemF != null) {
                    AHEWidgetNode aHEWidgetNodeD2 = aHERemoteChildTemplateManager.d(aHETemplateItemF, getAHERuntimeContext(), l0VarG, i10);
                    if (aHEWidgetNodeD2 != null) {
                        addChild(aHEWidgetNodeD2, false);
                    } else {
                        b5.b.a("同步获取模版失败" + aHETemplateItem.getIdentifier());
                    }
                }
                if (getAHERuntimeContext().v().d().m() == 1) {
                    aHERemoteChildTemplateManager.e(aHETemplateItem, getAHERuntimeContext(), this, l0VarG);
                } else {
                    aHERemoteChildTemplateManager.i(i10, getAHERuntimeContext(), l0VarG, aHETemplateItem, this);
                }
            }
        } catch (Throwable th2) {
            n4.a.b(th2);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-860625300")) {
            iSurgeon.surgeon$dispatch("-860625300", new Object[]{this, context, view});
            return;
        }
        super.onRenderView(context, view);
        if (!isSticky() || getAHERuntimeContext().T().getAHENestedScrollerView() == null) {
            return;
        }
        getAHERuntimeContext().T().getAHENestedScrollerView().setStickyHeight(getMeasuredHeight());
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "736806205")) {
            iSurgeon.surgeon$dispatch("736806205", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
            return;
        }
        if (j10 == AHETEMPLATE___STORAGETYPE) {
            b5.a.a("onSetIntAttribute");
            this.__StorageType = i10;
            return;
        }
        if (j10 == 4730601489860228727L) {
            this.colspan = i10;
            return;
        }
        if (j10 == AHETEMPLATE_IF) {
            this.attrIf = i10;
            return;
        }
        if (j10 == AHETEMPLATE_STICKY) {
            this.sticky = i10;
            return;
        }
        if (j10 == AHETEMPLATE_STICKYOFFSET) {
            this.stickyOffset = i10;
            return;
        }
        if (j10 == AHETEMPLATE_HASPARAMS) {
            this.hasParams = i10;
        } else if (j10 == AHETEMPLATE_HASSLOT) {
            this.hasSlot = i10 == 1;
        } else {
            super.onSetIntAttribute(j10, i10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetListAttribute(long j10, JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1454847307")) {
            iSurgeon.surgeon$dispatch("1454847307", new Object[]{this, Long.valueOf(j10), jSONArray});
        } else if (j10 != AHETEMPLATE__SLOTINFOLIST) {
            super.onSetListAttribute(j10, jSONArray);
        } else {
            this._slotInfoList = jSONArray;
            this.slotInfoJObj = q5.e.b(jSONArray);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetMapAttribute(long j10, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1218755543")) {
            iSurgeon.surgeon$dispatch("1218755543", new Object[]{this, Long.valueOf(j10), jSONObject});
        } else if (j10 == AHETEMPLATE__TEMPLATEDATA) {
            processTemplateData(jSONObject);
        } else {
            super.onSetMapAttribute(j10, jSONObject);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetStringAttribute(long j10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1786272806")) {
            iSurgeon.surgeon$dispatch("-1786272806", new Object[]{this, Long.valueOf(j10), str});
            return;
        }
        if (j10 == AHETEMPLATE_CELLTYPE) {
            this.celltype = str;
            return;
        }
        if (j10 == AHETEMPLATE_NAME) {
            this.name = str;
            return;
        }
        if (j10 == AHETEMPLATE_URL) {
            this.url = str;
            return;
        }
        if (j10 == AHETEMPLATE_VERSION) {
            this.version = str;
            return;
        }
        if (j10 == AHETEMPLATE_BINDSLOT) {
            this.bindSlot = str;
            return;
        }
        if (j10 == AHETEMPLATE_SLOTID) {
            this.slotId = str;
        } else if (j10 == AHETEMPLATE_REUSEIDENTIFIER) {
            this.reuseIdentifier = str;
        } else {
            super.onSetStringAttribute(j10, str);
        }
    }

    public void processContainsSlotIdTemplate() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "129941837")) {
            iSurgeon.surgeon$dispatch("129941837", new Object[]{this});
            return;
        }
        if (this.hasProcessContainsSlotIdTemplate && AHEngine.y()) {
            b5.a.c("hasProcessContainsSlotIdTemplate: " + getTemplateInfo());
        }
        JSONObject jSONObjectProcessSlotInfo = processSlotInfo(this);
        if (jSONObjectProcessSlotInfo != null) {
            this.name = q5.e.a(getAHERuntimeContext(), jSONObjectProcessSlotInfo, WVPluginManager.KEY_NAME);
            this.version = q5.e.a(getAHERuntimeContext(), jSONObjectProcessSlotInfo, "version");
            this.url = q5.e.a(getAHERuntimeContext(), jSONObjectProcessSlotInfo, "url");
            this._templateData = jSONObjectProcessSlotInfo;
        }
        this.hasProcessContainsSlotIdTemplate = true;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void processUserId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "897041881")) {
            iSurgeon.surgeon$dispatch("897041881", new Object[]{this});
            return;
        }
        if (TextUtils.isEmpty(this.userId)) {
            return;
        }
        AHEWidgetNode aHEWidgetNodeQueryRootWidgetNode = queryRootWidgetNode();
        if (aHEWidgetNodeQueryRootWidgetNode instanceof AHELayout) {
            Map<String, WeakReference<AHEWidgetNode>> aHEUserIdMap = ((AHELayout) aHEWidgetNodeQueryRootWidgetNode).getAHEUserIdMap();
            WeakReference<AHEWidgetNode> weakReference = aHEUserIdMap.get(this.userId);
            if (weakReference == null) {
                aHEUserIdMap.put(this.userId, new WeakReference<>(this));
                return;
            }
            AHEWidgetNode aHEWidgetNode = weakReference.get();
            if (aHEWidgetNode == null || !(getParentWidget() instanceof AHEAbsContainerBaseLayout)) {
                return;
            }
            ArrayList<AHEWidgetNode> arrayList = ((AHEAbsContainerBaseLayout) getParentWidget()).itemWidgetNodes;
            if (arrayList == null || arrayList.indexOf(aHEWidgetNode) == -1) {
                aHEUserIdMap.put(this.userId, new WeakReference<>(this));
            }
        }
    }

    public void setParsedTemplateData(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2121060199")) {
            iSurgeon.surgeon$dispatch("-2121060199", new Object[]{this, jSONObject});
        } else {
            this.parsedTemplateData = jSONObject;
        }
    }

    public void setSpan(FalcoContainerSpan falcoContainerSpan) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1360315167")) {
            iSurgeon.surgeon$dispatch("1360315167", new Object[]{this, falcoContainerSpan});
        } else {
            this.span = falcoContainerSpan;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public Object shallowClone(@NonNull AHERuntimeContext aHERuntimeContext, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1110340835")) {
            return iSurgeon.surgeon$dispatch("-1110340835", new Object[]{this, aHERuntimeContext, Boolean.valueOf(z10)});
        }
        AHEWidgetNode aHEWidgetNodeBuild = build(null);
        if (aHEWidgetNodeBuild == null) {
            return null;
        }
        if (aHERuntimeContext != null) {
            aHEWidgetNodeBuild.AHERuntimeContext = aHERuntimeContext.b(aHEWidgetNodeBuild);
        }
        aHEWidgetNodeBuild.onClone(this, z10);
        return aHEWidgetNodeBuild;
    }

    public void triggerOnStickyChange(int i10, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1847236881")) {
            iSurgeon.surgeon$dispatch("-1847236881", new Object[]{this, Integer.valueOf(i10), Boolean.valueOf(z10)});
            return;
        }
        p4.c cVar = new p4.c(2228800223520853672L);
        HashMap map = new HashMap();
        map.put("index", s4.d.G(i10));
        map.put(StickyScrollableLayout.STICKY_TAG, s4.d.C(z10));
        cVar.d(map);
        postEvent(cVar);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void updateRefreshType(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-398592031")) {
            iSurgeon.surgeon$dispatch("-398592031", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        AHERuntimeContext aHERuntimeContext = this.AHERuntimeContext;
        if (aHERuntimeContext != null) {
            aHERuntimeContext.B0(i10);
        }
        if (getChildrenCount() > 0) {
            Iterator<AHEWidgetNode> it = this.children.iterator();
            while (it.hasNext()) {
                it.next().updateRefreshType(i10);
            }
        }
    }
}
