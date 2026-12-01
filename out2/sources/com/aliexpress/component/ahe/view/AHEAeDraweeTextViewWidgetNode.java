package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.optional.draweetext.DraweeSpan;
import com.alibaba.felin.optional.draweetext.DraweeTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAeDraweeTextViewWidgetNode extends AHEAeTextViewWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static int DEFAULT_TAG_HEIGHT = 16;
    public static final long DX_DRAWEETEXTVIEW = 4634512703120451238L;
    public static final long DX_DRAWEETEXTVIEW_IMAGETAG = 3520785955303428135L;
    public static final long DX_DRAWEETEXTVIEW_REALTAGHEIGHT = -4897479725103197914L;
    public static final String IMAGE_TAG_HEIGHT = "tagImgHeight";
    public static final String IMAGE_TAG_URL = "tagImgUrl";
    public static final String IMAGE_TAG_WIDTH = "tagImgWidth";
    private JSONObject imageTag;
    private int realTagHeight;

    @WidgetNode(id = AHEAeDraweeTextViewWidgetNode.DX_DRAWEETEXTVIEW)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1964482410") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1964482410", new Object[]{this, obj}) : new AHEAeDraweeTextViewWidgetNode();
        }
    }

    private int calculateWidthByScale(int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1474185346") ? ((Integer) iSurgeon.surgeon$dispatch("-1474185346", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)})).intValue() : (int) (((double) i) * (((double) i2) / ((double) i3)));
    }

    @Override // com.aliexpress.component.ahe.view.AHEAeTextViewWidgetNode
    public AHEWidgetNode build(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "445201151") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("445201151", new Object[]{this, obj}) : new AHEAeDraweeTextViewWidgetNode();
    }

    @Override // com.aliexpress.component.ahe.view.AHEAeTextViewWidgetNode
    public boolean changed(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "740520099")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("740520099", new Object[]{this, aHEWidgetNode})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.component.ahe.view.AHEAeTextViewWidgetNode
    public int getDefaultValueForIntAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "956589769")) {
            return ((Integer) iSurgeon.surgeon$dispatch("956589769", new Object[]{this, Long.valueOf(j)})).intValue();
        }
        return j == DX_DRAWEETEXTVIEW_REALTAGHEIGHT ? DEFAULT_TAG_HEIGHT : super.getDefaultValueForIntAttr(j);
    }

    @Override // com.aliexpress.component.ahe.view.AHEAeTextViewWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1896856885")) {
            iSurgeon.surgeon$dispatch("-1896856885", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        super.onClone(aHEWidgetNode, z);
        if (aHEWidgetNode instanceof AHEAeDraweeTextViewWidgetNode) {
            AHEAeDraweeTextViewWidgetNode aHEAeDraweeTextViewWidgetNode = (AHEAeDraweeTextViewWidgetNode) aHEWidgetNode;
            this.imageTag = aHEAeDraweeTextViewWidgetNode.imageTag;
            this.realTagHeight = aHEAeDraweeTextViewWidgetNode.realTagHeight;
        }
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1328227723") ? (View) iSurgeon.surgeon$dispatch("1328227723", new Object[]{this, context}) : new DraweeTextView(context);
    }

    @Override // com.aliexpress.component.ahe.view.AHEAeTextViewWidgetNode
    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-943784966")) {
            iSurgeon.surgeon$dispatch("-943784966", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
        } else if (j == DX_DRAWEETEXTVIEW_REALTAGHEIGHT) {
            this.realTagHeight = i;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public void onSetMapAttribute(long j, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-26820972")) {
            iSurgeon.surgeon$dispatch("-26820972", new Object[]{this, Long.valueOf(j), jSONObject});
        } else if (j == DX_DRAWEETEXTVIEW_IMAGETAG) {
            this.imageTag = jSONObject;
        } else {
            super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onSetMapAttribute(j, jSONObject);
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
    @Override // com.aliexpress.component.ahe.view.AHEAeTextViewWidgetNode
    public void setNativeText(TextView textView, CharSequence charSequence) {
        String string;
        int intValue;
        int intValue2;
        int i = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1910297821")) {
            iSurgeon.surgeon$dispatch("-1910297821", new Object[]{this, textView, charSequence});
            return;
        }
        super.setNativeText(textView, charSequence);
        JSONObject jSONObject = this.imageTag;
        if (jSONObject != null) {
            string = jSONObject.getString(IMAGE_TAG_URL);
            intValue = this.imageTag.getIntValue(IMAGE_TAG_HEIGHT);
            intValue2 = this.imageTag.getIntValue(IMAGE_TAG_WIDTH);
        } else {
            string = null;
            intValue = 0;
            intValue2 = 0;
        }
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(charSequence)) {
            super.setNativeText(textView, charSequence);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.insert(0, (CharSequence) "<img> ");
        if (intValue == 0 || intValue2 == 0) {
            intValue = 1;
        } else {
            i = intValue2;
        }
        int iA = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.a, this.realTagHeight);
        spannableStringBuilder.setSpan(new DraweeSpan(string, calculateWidthByScale(iA, i, intValue), iA), 0, 5, 33);
        if (spannableStringBuilder.length() > 0) {
            textView.setText(spannableStringBuilder);
        }
    }
}
