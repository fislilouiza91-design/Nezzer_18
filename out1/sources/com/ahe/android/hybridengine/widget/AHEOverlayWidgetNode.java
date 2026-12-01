package com.ahe.android.hybridengine.widget;

import android.app.Activity;
import android.content.Context;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.view.View;
import com.ahe.android.annotation.WidgetNode;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.abilitykit.AKAbilityEngine;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.AKIAbilityCallback;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEOverlayWidgetNode extends AHELayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHEOVERLAY_ANIMATION = -60331626368423735L;
    public static final long AHEOVERLAY_ANIMATIONTYPE = -7121038128194277777L;
    public static final long AHEOVERLAY_EXITANIMATION = -5767894532178812313L;
    public static final long AHEOVERLAY_MASK = 36153551024L;
    public static final long AHEOVERLAY_MASKANIMATION = 5065226854897227865L;
    public static final long AHEOVERLAY_MASKCOLOR = -2639343862509521740L;
    public static final long AHEOVERLAY_NODEREF = 5139463086743887818L;
    public static final long AHEOVERLAY_ONCLOSE = 5176469550471315930L;
    public static final long AHEOVERLAY_OVERLAY = 3988216987803710313L;
    public static final long AHEOVERLAY_POSITION = 5584520067254839933L;
    public static final long AHEOVERLAY_SHOW = 37892802069L;
    public static final long AHEOVERLAY_TYPE = 38200462374L;
    public static final long AHEOVERLAY_ZINDEX = 10650399930384760L;
    AKAbilityEngine abilityEngine;
    private boolean animation;
    private int animationType;
    private boolean exitAnimation;
    private JSONArray exportMethods;
    private boolean isShow = false;
    private boolean mask;
    private boolean maskAnimation;
    private int maskColor;
    private String nodeRef;
    private int position;
    private boolean show;
    private AHETemplateWidgetNode templateWidgetNode;
    private int type;
    private int zIndex;

    @WidgetNode(id = AHEOverlayWidgetNode.AHEOVERLAY_OVERLAY)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1402831457") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1402831457", new Object[]{this, obj}) : new AHEOverlayWidgetNode();
        }
    }

    public class a implements AKIAbilityCallback {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void callback(String str, AKAbilityExecuteResult aKAbilityExecuteResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "273391707")) {
                iSurgeon.surgeon$dispatch("273391707", new Object[]{this, str, aKAbilityExecuteResult});
            } else if ("onClose".equals(str)) {
                AHEOverlayWidgetNode.this.onClose();
            }
        }
    }

    public class b implements AKIAbilityCallback {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void callback(String str, AKAbilityExecuteResult aKAbilityExecuteResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1441587962")) {
                iSurgeon.surgeon$dispatch("1441587962", new Object[]{this, str, aKAbilityExecuteResult});
                return;
            }
            b5.a.p("dismiss pop " + str);
        }
    }

    private void dismissOverlay() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "221073680")) {
            iSurgeon.surgeon$dispatch("221073680", new Object[]{this});
            return;
        }
        if (this.abilityEngine == null) {
            if (getAHERuntimeContext() != null && getAHERuntimeContext().v() != null && getAHERuntimeContext().v().d() != null) {
                this.abilityEngine = getAHERuntimeContext().v().d().d();
            }
            if (this.abilityEngine == null) {
                this.abilityEngine = new AKAbilityEngine();
            }
        }
        AHETemplateWidgetNode aHETemplateWidgetNode = this.templateWidgetNode;
        if (aHETemplateWidgetNode != null) {
            String name = aHETemplateWidgetNode.getName();
            String version = CodeInputView.EMPTY_TEXT;
            String name2 = name != null ? this.templateWidgetNode.getName() : CodeInputView.EMPTY_TEXT;
            if (this.templateWidgetNode.getVersion() != null) {
                version = this.templateWidgetNode.getVersion();
            }
            String strA = com.aliexpress.framework.base.a.a(name2, "_", version);
            JSONObject jSONObjectA = com.aliexpress.android.aeaicart.ui.a.a("type", "dismissAHEPop");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("popId", (Object) strA);
            jSONObjectA.put("params", (Object) jSONObject);
            AKBaseAbilityData aKBaseAbilityData = new AKBaseAbilityData(jSONObjectA);
            com.ahe.android.hybridengine.eventchain.j jVar = new com.ahe.android.hybridengine.eventchain.j();
            jVar.setAbilityEngine(this.abilityEngine);
            jVar.a(getAHERuntimeContext().T());
            jVar.setContext(getAHERuntimeContext().q());
            jVar.setView(((Activity) getAHERuntimeContext().q()).getWindow().getDecorView());
            this.abilityEngine.executeAbility(aKBaseAbilityData, jVar, new b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onClose() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1277612763")) {
            iSurgeon.surgeon$dispatch("1277612763", new Object[]{this});
            return;
        }
        postEvent(new p4.c(AHEOVERLAY_ONCLOSE));
        this.isShow = false;
        if (getChildAt(0) == null || getChildAt(0).getAHERuntimeContext() == null || getAHERuntimeContext() == null || getAHERuntimeContext().v() == null || getAHERuntimeContext().v().e() == null || getAHERuntimeContext().v().e().n() == null) {
            return;
        }
        l5.a aVarN = getAHERuntimeContext().v().e().n();
        getChildAt(0).getAHERuntimeContext().D();
        aVarN.destroy();
    }

    private void showOverlay() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-24075807")) {
            iSurgeon.surgeon$dispatch("-24075807", new Object[]{this});
            return;
        }
        if (this.abilityEngine == null) {
            if (getAHERuntimeContext() != null && getAHERuntimeContext().v() != null && getAHERuntimeContext().v().d() != null) {
                this.abilityEngine = getAHERuntimeContext().v().d().d();
            }
            if (this.abilityEngine == null) {
                this.abilityEngine = new AKAbilityEngine();
                this.abilityEngine.setMegaEnvIfUnset(new p7.b(getAHERuntimeContext().m(), "AHE"));
            }
        }
        AHETemplateWidgetNode aHETemplateWidgetNode = this.templateWidgetNode;
        if (aHETemplateWidgetNode == null || this.isShow) {
            return;
        }
        String name = aHETemplateWidgetNode.getName();
        String version = CodeInputView.EMPTY_TEXT;
        String name2 = name != null ? this.templateWidgetNode.getName() : CodeInputView.EMPTY_TEXT;
        if (this.templateWidgetNode.getVersion() != null) {
            version = this.templateWidgetNode.getVersion();
        }
        String strA = com.aliexpress.framework.base.a.a(name2, "_", version);
        JSONObject jSONObjectA = com.aliexpress.android.aeaicart.ui.a.a("type", "showAHEPop");
        JSONObject jSONObjectA2 = com.aliexpress.android.aeaicart.ui.a.a("popId", strA);
        JSONObject jSONObjectA3 = com.aliexpress.android.aeaicart.ui.a.a("animation", "bottomInOut");
        jSONObjectA3.put("backgroundMode", (Object) Integer.valueOf(this.maskColor));
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectB = android.taobao.windvane.jsbridge.api.b.b(WVPluginManager.KEY_NAME, name2, "version", version);
        jSONObjectB.put("url", (Object) this.templateWidgetNode.getUrl());
        jSONObject.put("template", (Object) jSONObjectB);
        jSONObject.put(AHEScrollableLayout.MSG_PROPERTY_data, (Object) getAHERuntimeContext().t());
        jSONObject.put("popId", (Object) strA);
        jSONObjectA2.put("popConfig", (Object) jSONObjectA3);
        jSONObjectA2.put("animation", "bottomInOut");
        jSONObjectA2.put("content", (Object) jSONObject);
        jSONObjectA2.put("gravity", getLayoutGravity() == 4 ? "center" : "bottom");
        jSONObjectA.put("params", (Object) jSONObjectA2);
        AKBaseAbilityData aKBaseAbilityData = new AKBaseAbilityData(jSONObjectA);
        com.ahe.android.hybridengine.eventchain.j jVar = new com.ahe.android.hybridengine.eventchain.j();
        jVar.setAbilityEngine(this.abilityEngine);
        jVar.a(getAHERuntimeContext().T());
        jVar.setContext(getAHERuntimeContext().q());
        jVar.setView(((Activity) getAHERuntimeContext().q()).getWindow().getDecorView());
        this.abilityEngine.executeAbility(aKBaseAbilityData, jVar, new a());
        this.isShow = true;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1104056056") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1104056056", new Object[]{this, obj}) : new AHEOverlayWidgetNode();
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public JSONArray exportMethods() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "354050056")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("354050056", new Object[]{this});
        }
        if (this.exportMethods == null) {
            this.exportMethods = new JSONArray() { // from class: com.ahe.android.hybridengine.widget.AHEOverlayWidgetNode.3
                {
                    add("dismiss");
                }
            };
            this.exportMethods.addAll(super.exportMethods());
        }
        return this.exportMethods;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public JSONObject invokeRefMethod(String str, JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "17703594")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("17703594", new Object[]{this, str, jSONArray});
        }
        str.getClass();
        if (!str.equals("dismiss")) {
            return super.invokeRefMethod(str, jSONArray);
        }
        dismissOverlay();
        return null;
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBeforeBindChildData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1592894761")) {
            iSurgeon.surgeon$dispatch("1592894761", new Object[]{this});
            return;
        }
        if (getChildrenCount() > 0 && (getChildAt(0) instanceof AHETemplateWidgetNode)) {
            this.templateWidgetNode = (AHETemplateWidgetNode) getChildAt(0);
        }
        super.onBeforeBindChildData();
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBindEvent(Context context, View view, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "961848420")) {
            iSurgeon.surgeon$dispatch("961848420", new Object[]{this, context, view, Long.valueOf(j10)});
        } else {
            super.onBindEvent(context, view, j10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-701117292")) {
            iSurgeon.surgeon$dispatch("-701117292", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEOverlayWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z10);
        AHEOverlayWidgetNode aHEOverlayWidgetNode = (AHEOverlayWidgetNode) aHEWidgetNode;
        this.animation = aHEOverlayWidgetNode.animation;
        this.animationType = aHEOverlayWidgetNode.animationType;
        this.exitAnimation = aHEOverlayWidgetNode.exitAnimation;
        this.mask = aHEOverlayWidgetNode.mask;
        this.maskAnimation = aHEOverlayWidgetNode.maskAnimation;
        this.maskColor = aHEOverlayWidgetNode.maskColor;
        this.nodeRef = aHEOverlayWidgetNode.nodeRef;
        this.position = aHEOverlayWidgetNode.position;
        this.show = aHEOverlayWidgetNode.show;
        this.type = aHEOverlayWidgetNode.type;
        this.zIndex = aHEOverlayWidgetNode.zIndex;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-800654380")) {
            return (View) iSurgeon.surgeon$dispatch("-800654380", new Object[]{this, context});
        }
        this.layoutHeight = 0;
        this.layoutWidth = 0;
        return super.onCreateView(context);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "353829447")) {
            iSurgeon.surgeon$dispatch("353829447", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            super.onLayout(z10, i10, i11, i12, i13);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1875120469")) {
            iSurgeon.surgeon$dispatch("1875120469", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else {
            super.onMeasure(i10, i11);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1362754394")) {
            iSurgeon.surgeon$dispatch("-1362754394", new Object[]{this, context, view});
            return;
        }
        if (this.show) {
            showOverlay();
        }
        super.onRenderView(context, view);
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-654261565")) {
            iSurgeon.surgeon$dispatch("-654261565", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
            return;
        }
        if (j10 == AHEOVERLAY_ANIMATION) {
            this.animation = i10 != 0;
            return;
        }
        if (j10 == AHEOVERLAY_ANIMATIONTYPE) {
            this.animationType = i10;
            return;
        }
        if (j10 == AHEOVERLAY_EXITANIMATION) {
            this.exitAnimation = i10 != 0;
            return;
        }
        if (j10 == AHEOVERLAY_MASK) {
            this.mask = i10 != 0;
            return;
        }
        if (j10 == AHEOVERLAY_MASKANIMATION) {
            this.maskAnimation = i10 != 0;
            return;
        }
        if (j10 == AHEOVERLAY_MASKCOLOR) {
            this.maskColor = i10;
            return;
        }
        if (j10 == AHEOVERLAY_POSITION) {
            this.position = i10;
            return;
        }
        if (j10 == AHEOVERLAY_SHOW) {
            this.show = i10 != 0;
            return;
        }
        if (j10 == AHEOVERLAY_TYPE) {
            this.type = i10;
        } else if (j10 == AHEOVERLAY_ZINDEX) {
            this.zIndex = i10;
        } else {
            super.onSetIntAttribute(j10, i10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetStringAttribute(long j10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1462918560")) {
            iSurgeon.surgeon$dispatch("-1462918560", new Object[]{this, Long.valueOf(j10), str});
        } else if (j10 == AHEOVERLAY_NODEREF) {
            this.nodeRef = str;
        } else {
            super.onSetStringAttribute(j10, str);
        }
    }
}
