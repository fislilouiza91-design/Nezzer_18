package com.aliexpress.component.ahe;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.TextView;
import bc0.j;
import com.ahe.android.hybridengine.widget.AHEOptimizeTextWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.htmlspannable.a;
import com.aliexpress.htmlspannable.parser.href.HRefTagHandler;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import mh0.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u0000 /2\u00020\u0001:\u0003012B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0014\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0018\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020 H\u0014¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\u0016H\u0016¢\u0006\u0004\b$\u0010%J!\u0010)\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010\u000e2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*R\u0018\u0010+\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010-\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00063"}, d2 = {"Lcom/aliexpress/component/ahe/AHEOptimizeAddOnRichTextWidgetNode;", "Lcom/ahe/android/hybridengine/widget/AHEOptimizeTextWidgetNode;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/widget/TextView;", "tv", "Landroid/text/SpannableStringBuilder;", "result", "Lkotlin/l;", "addAnchorClick", "(Landroid/widget/TextView;Landroid/text/SpannableStringBuilder;)V", InitSecurityBridge.BLANK_STRING, "Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "build", "(Ljava/lang/Object;)Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "textView", InitSecurityBridge.BLANK_STRING, AEDetailRichTextBannerItem.TYPE_TEXT, "setNativeText", "(Landroid/widget/TextView;Ljava/lang/CharSequence;)V", InitSecurityBridge.BLANK_STRING, "textStyle", "setNativeTextStyle", "(Landroid/widget/TextView;I)V", InitSecurityBridge.BLANK_STRING, "key", InitSecurityBridge.BLANK_STRING, "attr", "onSetStringAttribute", "(JLjava/lang/String;)V", InitSecurityBridge.BLANK_STRING, "value", "onSetDoubleAttribute", "(JD)V", "onSetIntAttribute", "(JI)V", "widgetNode", InitSecurityBridge.BLANK_STRING, "deepClone", "onClone", "(Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;Z)V", "htmlText", "Ljava/lang/String;", "supportAnchorClick", "Z", "Companion", "Builder", "ClickSpan", "a", "component_ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AHEOptimizeAddOnRichTextWidgetNode extends AHEOptimizeTextWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHEADDONRICHTEXT_ADDONRICHTEXT = 6089962812297733630L;
    public static final long AHEADDONRICHTEXT_SUPPORTANCHORCLICK = 648161106548397680L;
    public static final long DXADDONRICHTEXT_HTMLTEXT = 3234380036921181282L;
    public static final long DXADDONRICHTEXT_TEXTSIZE = 6751005219504497256L;

    @Nullable
    private String htmlText;
    private boolean supportAnchorClick;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/aliexpress/component/ahe/AHEOptimizeAddOnRichTextWidgetNode$Builder;", "Lcom/ahe/android/hybridengine/widget/u;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "context", "Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "build", "(Ljava/lang/Object;)Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "component_ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public AHEWidgetNode build(@Nullable Object context) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1359672565") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1359672565", new Object[]{this, context}) : new AHEOptimizeAddOnRichTextWidgetNode((Context) context);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/aliexpress/component/ahe/AHEOptimizeAddOnRichTextWidgetNode$ClickSpan;", "Landroid/text/style/URLSpan;", InitSecurityBridge.BLANK_STRING, DialogData.ActionBtn.ACTION_URL, InitSecurityBridge.BLANK_STRING, "color", "<init>", "(Ljava/lang/String;I)V", "Landroid/text/TextPaint;", "ds", "Lkotlin/l;", "updateDrawState", "(Landroid/text/TextPaint;)V", "Landroid/view/View;", "widget", "onClick", "(Landroid/view/View;)V", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "I", "getColor", "()I", "component_ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class ClickSpan extends URLSpan {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private final int color;

        @NotNull
        private final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ClickSpan(@NotNull String str, int i) {
            super(str);
            i.f(str, DialogData.ActionBtn.ACTION_URL);
            this.url = str;
            this.color = i;
        }

        public final int getColor() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "717630360") ? ((Integer) iSurgeon.surgeon$dispatch("717630360", new Object[]{this})).intValue() : this.color;
        }

        @NotNull
        public final String getUrl() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-460089625") ? (String) iSurgeon.surgeon$dispatch("-460089625", new Object[]{this}) : this.url;
        }

        @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
        public void onClick(@NotNull View widget) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "496257315")) {
                iSurgeon.surgeon$dispatch("496257315", new Object[]{this, widget});
                return;
            }
            i.f(widget, "widget");
            Context context = widget.getContext();
            if (context != null) {
                Nav.d(context).z(this.url);
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NotNull TextPaint ds2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1170665100")) {
                iSurgeon.surgeon$dispatch("-1170665100", new Object[]{this, ds2});
                return;
            }
            i.f(ds2, "ds");
            ds2.setUnderlineText(false);
            ds2.setColor(this.color);
        }
    }

    public static final class b implements d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final void onImageSizeChange(@Nullable Drawable drawable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1967635323")) {
                iSurgeon.surgeon$dispatch("-1967635323", new Object[]{this, drawable});
                return;
            }
            AHEWidgetNode aHEWidgetNodeB0 = AHEOptimizeAddOnRichTextWidgetNode.this.getAHERuntimeContext().b0();
            if (aHEWidgetNodeB0 == null) {
                return;
            }
            aHEWidgetNodeB0.setNeedLayout();
        }
    }

    public AHEOptimizeAddOnRichTextWidgetNode(@Nullable Context context) {
        super(context);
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
    private final void addAnchorClick(TextView tv2, SpannableStringBuilder result) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "137416541")) {
            iSurgeon.surgeon$dispatch("137416541", new Object[]{this, tv2, result});
            return;
        }
        URLSpan[] uRLSpanArr = (HRefTagHandler.NoUnderlineSpan[]) result.getSpans(0, result.length(), HRefTagHandler.NoUnderlineSpan.class);
        if (uRLSpanArr != null) {
            if (tv2 != null) {
                tv2.setMovementMethod(LinkMovementMethod.getInstance());
            }
            for (URLSpan uRLSpan : uRLSpanArr) {
                try {
                    int spanStart = result.getSpanStart(uRLSpan);
                    int spanEnd = result.getSpanEnd(uRLSpan);
                    int spanFlags = result.getSpanFlags(uRLSpan);
                    ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) result.getSpans(spanStart, spanEnd, ForegroundColorSpan.class);
                    i.e(foregroundColorSpanArr, "colorSpans");
                    int foregroundColor = foregroundColorSpanArr.length == 0 ? -16776961 : foregroundColorSpanArr[0].getForegroundColor();
                    String url = uRLSpan.getURL();
                    i.e(url, "noUnderlineSpan.url");
                    ClickSpan clickSpan = new ClickSpan(url, foregroundColor);
                    result.removeSpan(uRLSpan);
                    result.setSpan(clickSpan, spanStart, spanEnd, spanFlags);
                    Result.constructor-impl(l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                }
            }
        }
    }

    @NotNull
    public AHEWidgetNode build(@Nullable Object context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "878288478") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("878288478", new Object[]{this, context}) : new AHEOptimizeAddOnRichTextWidgetNode((Context) context);
    }

    public void onClone(@Nullable AHEWidgetNode widgetNode, boolean deepClone) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-341940118")) {
            iSurgeon.surgeon$dispatch("-341940118", new Object[]{this, widgetNode, Boolean.valueOf(deepClone)});
            return;
        }
        super/*com.ahe.android.hybridengine.widget.AHETextViewWidgetNode*/.onClone(widgetNode, deepClone);
        if (widgetNode instanceof AHEOptimizeAddOnRichTextWidgetNode) {
            this.supportAnchorClick = ((AHEOptimizeAddOnRichTextWidgetNode) widgetNode).supportAnchorClick;
        }
    }

    public void onSetDoubleAttribute(long key, double value) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1094214894")) {
            iSurgeon.surgeon$dispatch("-1094214894", new Object[]{this, Long.valueOf(key), Double.valueOf(value)});
            return;
        }
        super/*com.ahe.android.hybridengine.widget.AHETextViewWidgetNode*/.onSetDoubleAttribute(key, value);
        Context contextQ = getAHERuntimeContext().q();
        if (key != 6751005219504497256L || contextQ == null) {
            return;
        }
        setTextSize(o6.d.b((float) value, contextQ));
    }

    public void onSetIntAttribute(long key, int value) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "421686425")) {
            iSurgeon.surgeon$dispatch("421686425", new Object[]{this, Long.valueOf(key), Integer.valueOf(value)});
            return;
        }
        super.onSetIntAttribute(key, value);
        if (key == 648161106548397680L) {
            this.supportAnchorClick = value == 1;
        }
    }

    public void onSetStringAttribute(long key, @NotNull String attr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "274597174")) {
            iSurgeon.surgeon$dispatch("274597174", new Object[]{this, Long.valueOf(key), attr});
            return;
        }
        i.f(attr, "attr");
        if (key == 3234380036921181282L) {
            this.htmlText = attr;
        } else {
            super/*com.ahe.android.hybridengine.widget.AHETextViewWidgetNode*/.onSetStringAttribute(key, attr);
        }
    }

    public void setNativeText(@Nullable TextView textView, @Nullable CharSequence text) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-607179484")) {
            iSurgeon.surgeon$dispatch("-607179484", new Object[]{this, textView, text});
            return;
        }
        if (TextUtils.isEmpty(this.htmlText)) {
            super/*com.ahe.android.hybridengine.widget.AHETextViewWidgetNode*/.setNativeText(textView, text);
            return;
        }
        try {
            String str = this.htmlText;
            CharSequence charSequenceB = str == null ? null : a.b(str, textView, new b());
            if (this.supportAnchorClick && (charSequenceB instanceof SpannableStringBuilder)) {
                addAnchorClick(textView, (SpannableStringBuilder) charSequenceB);
            }
            setText(charSequenceB);
            i.c(textView);
            textView.setText(charSequenceB);
        } catch (Exception e) {
            com.aliexpress.service.utils.l.d("AHEAddOnRichTextWidgetNode", e, new Object[0]);
            super/*com.ahe.android.hybridengine.widget.AHETextViewWidgetNode*/.setNativeText(textView, text);
        }
    }

    public void setNativeTextStyle(@Nullable TextView textView, int textStyle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "831918036")) {
            iSurgeon.surgeon$dispatch("831918036", new Object[]{this, textView, Integer.valueOf(textStyle)});
            return;
        }
        super/*com.ahe.android.hybridengine.widget.AHETextViewWidgetNode*/.setNativeTextStyle(textView, textStyle);
        if (textView == null) {
            return;
        }
        j jVar = j.a;
        Context context = textView.getContext();
        i.e(context, "textView.context");
        Typeface typefaceC = jVar.c(context, textStyle, "regular");
        if (typefaceC != null) {
            textView.setTypeface(typefaceC);
        }
    }
}
