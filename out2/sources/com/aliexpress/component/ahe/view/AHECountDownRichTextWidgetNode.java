package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHETextViewWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.view.widgets.CountDownRichText;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHECountDownRichTextWidgetNode extends AHETextViewWidgetNode implements mh0.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHECOUNTDOWNRICHTEXT_PLACEHOLDER = 5907043929791318382L;
    public static final long AHECOUNTDOWNRICHTEXT_TARGETTIME = -3419842855798861792L;
    public static final long AHECOUNTDOWNRICHTEXT_TIMEPATTERN = 3759489384822918808L;
    public static final long AHE_WIDGET_COUNTDOWN_RICH_TEXT = -5714441697189058851L;
    private String htmlText = InitSecurityBridge.BLANK_STRING;
    private String timePattern = InitSecurityBridge.BLANK_STRING;
    private String placeHolder = null;
    private long targetTime = 0;

    @WidgetNode(id = AHECountDownRichTextWidgetNode.AHE_WIDGET_COUNTDOWN_RICH_TEXT)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1734952396") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1734952396", new Object[]{this, obj}) : new AHECountDownRichTextWidgetNode();
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1262859829") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1262859829", new Object[]{this, obj}) : new AHECountDownRichTextWidgetNode();
    }

    public long getDefaultValueForLongAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1355842079")) {
            return ((Long) iSurgeon.surgeon$dispatch("1355842079", new Object[]{this, Long.valueOf(j)})).longValue();
        }
        if (j == AHECOUNTDOWNRICHTEXT_TARGETTIME) {
            return 0L;
        }
        return super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.getDefaultValueForLongAttr(j);
    }

    public String getDefaultValueForStringAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "342453664")) {
            return (String) iSurgeon.surgeon$dispatch("342453664", new Object[]{this, Long.valueOf(j)});
        }
        return (j == AHECOUNTDOWNRICHTEXT_PLACEHOLDER || j == AHECOUNTDOWNRICHTEXT_TIMEPATTERN) ? InitSecurityBridge.BLANK_STRING : super.getDefaultValueForStringAttr(j);
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "59984791")) {
            iSurgeon.surgeon$dispatch("59984791", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onBindEvent(context, view, j);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1194914945")) {
            iSurgeon.surgeon$dispatch("1194914945", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHECountDownRichTextWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z);
        AHECountDownRichTextWidgetNode aHECountDownRichTextWidgetNode = (AHECountDownRichTextWidgetNode) aHEWidgetNode;
        this.timePattern = aHECountDownRichTextWidgetNode.timePattern;
        this.placeHolder = aHECountDownRichTextWidgetNode.placeHolder;
        this.targetTime = aHECountDownRichTextWidgetNode.targetTime;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View, com.aliexpress.component.ahe.view.widgets.CountDownRichText] */
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-691199423")) {
            return (View) iSurgeon.surgeon$dispatch("-691199423", new Object[]{this, context});
        }
        ?? countDownRichText = new CountDownRichText(context);
        countDownRichText.setImageChangeCallback(this);
        return countDownRichText;
    }

    public void onImageSizeChange(@Nullable Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-360378024")) {
            iSurgeon.surgeon$dispatch("-360378024", new Object[]{this, drawable});
        }
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "96577346")) {
            iSurgeon.surgeon$dispatch("96577346", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super.onMeasure(i, i2);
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
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2030349273")) {
            iSurgeon.surgeon$dispatch("2030349273", new Object[]{this, context, view});
        } else {
            super.onRenderView(context, view);
            ((CountDownRichText) view).buildCountDownRichText(this.htmlText, this.targetTime, this.timePattern, this.placeHolder);
        }
    }

    public void onSetLongAttribute(long j, long j2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1864776628")) {
            iSurgeon.surgeon$dispatch("-1864776628", new Object[]{this, Long.valueOf(j), Long.valueOf(j2)});
        } else if (j == AHECOUNTDOWNRICHTEXT_TARGETTIME) {
            this.targetTime = j2;
        } else {
            super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onSetLongAttribute(j, j2);
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1346388685")) {
            iSurgeon.surgeon$dispatch("1346388685", new Object[]{this, Long.valueOf(j), str});
            return;
        }
        if (j == AHECOUNTDOWNRICHTEXT_PLACEHOLDER) {
            this.placeHolder = str;
        } else {
            if (j == AHECOUNTDOWNRICHTEXT_TIMEPATTERN) {
                this.timePattern = str;
                return;
            }
            if (j == 38178040921L) {
                this.htmlText = str;
            }
            super.onSetStringAttribute(j, str);
        }
    }

    public void setNativeText(TextView textView, CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-509373011")) {
            iSurgeon.surgeon$dispatch("-509373011", new Object[]{this, textView, charSequence});
            return;
        }
        if (this.htmlText.isEmpty()) {
            super.setNativeText(textView, charSequence);
            return;
        }
        Object tag = textView.getTag();
        String str = this.htmlText;
        if (tag == str) {
            return;
        }
        CharSequence charSequenceA = com.aliexpress.component.ahe.view.widgets.b.a(this.targetTime, textView, this, str, this.timePattern, this.placeHolder);
        textView.setTag(this.htmlText);
        textView.setText(charSequenceA);
    }
}
