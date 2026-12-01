package com.aliexpress.android.aeaicart.viewmodel.ahe;

import android.content.Context;
import android.view.View;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.widget.AddonNodeProgressBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001f B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0014\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/aliexpress/android/aeaicart/viewmodel/ahe/AHEAddOnProgressBarWidgetNode;", "Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "object", "build", "(Ljava/lang/Object;)Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "widgetNode", InitSecurityBridge.BLANK_STRING, "deepClone", "Lkotlin/l;", "onClone", "(Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;Z)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "onCreateView", "(Landroid/content/Context;)Landroid/view/View;", "weakView", "onRenderView", "(Landroid/content/Context;Landroid/view/View;)V", InitSecurityBridge.BLANK_STRING, "key", "Lcom/alibaba/fastjson/JSONObject;", "value", "setMapAttribute", "(JLcom/alibaba/fastjson/JSONObject;)V", "progressInfo", "Lcom/alibaba/fastjson/JSONObject;", "Companion", "Builder", "a", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AHEAddOnProgressBarWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long AHE_ADDON_ATTRIBUTE_PROGRESS = 2080087803356343309L;
    public static final long AHE_ADDON_WIDGET_NODE_ID = 9157160100303214542L;

    @Nullable
    private JSONObject progressInfo;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/aliexpress/android/aeaicart/viewmodel/ahe/AHEAddOnProgressBarWidgetNode$Builder;", "Lcom/ahe/android/hybridengine/widget/u;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "object", "Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "build", "(Ljava/lang/Object;)Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public AHEWidgetNode build(@Nullable Object object) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1912594451") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1912594451", new Object[]{this, object}) : new AHEAddOnProgressBarWidgetNode();
        }
    }

    @Nullable
    public AHEWidgetNode build(@Nullable Object object) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "465912150") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("465912150", new Object[]{this, object}) : new AHEAddOnProgressBarWidgetNode();
    }

    public void onClone(@Nullable AHEWidgetNode widgetNode, boolean deepClone) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1073341086")) {
            iSurgeon.surgeon$dispatch("-1073341086", new Object[]{this, widgetNode, Boolean.valueOf(deepClone)});
        } else {
            if (widgetNode == null || !(widgetNode instanceof AHEAddOnProgressBarWidgetNode)) {
                return;
            }
            super.onClone(widgetNode, deepClone);
            this.progressInfo = ((AHEAddOnProgressBarWidgetNode) widgetNode).progressInfo;
        }
    }

    @Nullable
    public View onCreateView(@Nullable Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "965469090")) {
            return (View) iSurgeon.surgeon$dispatch("965469090", new Object[]{this, context});
        }
        if (context != null) {
            return new AddonNodeProgressBar(context, null, 0, 6, null);
        }
        return null;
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
    public void onRenderView(@Nullable Context context, @Nullable View weakView) {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1847465624")) {
            iSurgeon.surgeon$dispatch("1847465624", new Object[]{this, context, weakView});
            return;
        }
        if (!(weakView instanceof AddonNodeProgressBar) || (jSONObject = this.progressInfo) == null) {
            return;
        }
        Boolean bool = jSONObject.getBoolean("needAnimation");
        boolean zBooleanValue = bool == null ? false : bool.booleanValue();
        String string = jSONObject.getString("style");
        if (string == null) {
            string = "compact";
        }
        AddonNodeProgressBar.updateData$default((AddonNodeProgressBar) weakView, jSONObject.getJSONArray("progressAtmosList"), string, zBooleanValue, null, 8, null);
    }

    public void setMapAttribute(long key, @Nullable JSONObject value) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1182648044")) {
            iSurgeon.surgeon$dispatch("1182648044", new Object[]{this, Long.valueOf(key), value});
        } else if (key != AHE_ADDON_ATTRIBUTE_PROGRESS || value == null) {
            super.setMapAttribute(key, value);
        } else {
            this.progressInfo = value;
        }
    }
}
