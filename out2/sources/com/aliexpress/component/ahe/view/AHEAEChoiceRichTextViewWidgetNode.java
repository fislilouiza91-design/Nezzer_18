package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.optional.draweetext.DraweeSpan;
import com.alibaba.felin.optional.draweetext.DraweeTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.widget.choicebar.CartChoiceBarView;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAEChoiceRichTextViewWidgetNode extends AHEAeTextViewWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DXAECHOICERICHTEXTVIEW_AECHOICERICHTEXTVIEW = 584370387980951467L;
    public static final long DXAECHOICERICHTEXTVIEW_IMAGESPAN = 8842287452473846430L;
    private static final String LOG_TAG = "DXAEChoiceRichTextViewWidgetNode";
    private JSONObject imageSpan;
    private int mImageHeight;
    private int mImageWidth;

    @WidgetNode(id = AHEAEChoiceRichTextViewWidgetNode.DXAECHOICERICHTEXTVIEW_AECHOICERICHTEXTVIEW)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1854300207") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1854300207", new Object[]{this, obj}) : new AHEAEChoiceRichTextViewWidgetNode();
        }
    }

    private void initImageWH() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "618894376")) {
            iSurgeon.surgeon$dispatch("618894376", new Object[]{this});
            return;
        }
        try {
            JSONObject jSONObject = this.imageSpan;
            if (jSONObject == null) {
                return;
            }
            float fFloatValue = jSONObject.getFloat("width").floatValue();
            float fFloatValue2 = this.imageSpan.getFloat("height").floatValue();
            if (fFloatValue2 == CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                return;
            }
            int iA = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.a, fFloatValue2);
            this.mImageHeight = iA;
            this.mImageWidth = (int) ((iA / fFloatValue2) * fFloatValue);
        } catch (Exception e) {
            com.aliexpress.service.utils.l.d(LOG_TAG, e, new Object[0]);
        }
    }

    @Override // com.aliexpress.component.ahe.view.AHEAeTextViewWidgetNode
    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-949427304") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-949427304", new Object[]{this, obj}) : new AHEAEChoiceRichTextViewWidgetNode();
    }

    @Override // com.aliexpress.component.ahe.view.AHEAeTextViewWidgetNode
    public boolean changed(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1353397974")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1353397974", new Object[]{this, aHEWidgetNode})).booleanValue();
        }
        return true;
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "635535316")) {
            iSurgeon.surgeon$dispatch("635535316", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onBindEvent(context, view, j);
        }
    }

    @Override // com.aliexpress.component.ahe.view.AHEAeTextViewWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1911159588")) {
            iSurgeon.surgeon$dispatch("1911159588", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
        } else {
            if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEAEChoiceRichTextViewWidgetNode)) {
                return;
            }
            super.onClone(aHEWidgetNode, z);
            this.imageSpan = ((AHEAEChoiceRichTextViewWidgetNode) aHEWidgetNode).imageSpan;
        }
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "435745380") ? (View) iSurgeon.surgeon$dispatch("435745380", new Object[]{this, context}) : new DraweeTextView(context);
    }

    public void onSetMapAttribute(long j, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1665589229")) {
            iSurgeon.surgeon$dispatch("1665589229", new Object[]{this, Long.valueOf(j), jSONObject});
        } else if (j == DXAECHOICERICHTEXTVIEW_IMAGESPAN) {
            this.imageSpan = jSONObject;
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
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-262739926")) {
            iSurgeon.surgeon$dispatch("-262739926", new Object[]{this, textView, charSequence});
            return;
        }
        JSONObject jSONObject = this.imageSpan;
        String string = jSONObject != null ? jSONObject.getString("image") : null;
        if (TextUtils.isEmpty(charSequence) || TextUtils.isEmpty(string)) {
            super.setNativeText(textView, charSequence);
            return;
        }
        try {
            initImageWH();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.insert(0, (CharSequence) CartChoiceBarView.spaceAfterAmount);
            spannableStringBuilder.setSpan(new DraweeSpan(string, this.mImageWidth, this.mImageHeight), 0, 1, 33);
            if (spannableStringBuilder.length() > 0) {
                textView.setText(spannableStringBuilder);
            }
        } catch (Exception e) {
            com.aliexpress.service.utils.l.d(LOG_TAG, e, new Object[0]);
        }
    }
}
