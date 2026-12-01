package com.aliexpress.android.aehome.widget.ahenode;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import bc0.j;
import com.ahe.android.hybridengine.view.AHENativeTextView;
import com.ahe.android.hybridengine.widget.AHETextViewWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.htmlspannable.a;
import com.aliexpress.service.utils.l;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import o6.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x40.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 22\u00020\u0001:\u000234B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0018\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001a\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010!\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0014¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020#H\u0014¢\u0006\u0004\b%\u0010&R\u0018\u0010'\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010)\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00065"}, d2 = {"Lcom/aliexpress/android/aehome/ahe/ahenode/HomeAHEAddOnRichTextWidgetNode;", "Lcom/ahe/android/hybridengine/widget/AHETextViewWidgetNode;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "object", "Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "build", "(Ljava/lang/Object;)Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", InitSecurityBridge.BLANK_STRING, "widthMeasureSpec", "heightMeasureSpec", "Lkotlin/l;", "onMeasure", "(II)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "onCreateView", "(Landroid/content/Context;)Landroid/view/View;", "Landroid/widget/TextView;", "textView", InitSecurityBridge.BLANK_STRING, AEDetailRichTextBannerItem.TYPE_TEXT, "setNativeText", "(Landroid/widget/TextView;Ljava/lang/CharSequence;)V", "textStyle", "setNativeTextStyle", "(Landroid/widget/TextView;I)V", InitSecurityBridge.BLANK_STRING, "key", InitSecurityBridge.BLANK_STRING, "attr", "onSetStringAttribute", "(JLjava/lang/String;)V", InitSecurityBridge.BLANK_STRING, "value", "onSetDoubleAttribute", "(JD)V", "htmlText", "Ljava/lang/String;", "tempHtmlText", "tempResult", "Ljava/lang/CharSequence;", "Lcom/aliexpress/android/aehome/ahe/ahenode/AHENativeTextViewForMeasure;", "tempTextView", "Lcom/aliexpress/android/aehome/ahe/ahenode/AHENativeTextViewForMeasure;", InitSecurityBridge.BLANK_STRING, "enableFixAlreadyAdd", "Z", "Companion", "Builder", "a", "ae-home-harness_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HomeAHEAddOnRichTextWidgetNode extends AHETextViewWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DXADDONRICHTEXT_ADDONRICHTEXT = 6089962812297733630L;
    public static final long DXADDONRICHTEXT_HTMLTEXT = 3234380036921181282L;
    public static final long DXADDONRICHTEXT_TEXTSIZE = 6751005219504497256L;
    private boolean enableFixAlreadyAdd = c.a.i("enableFixTextAlreadyAdd", true);

    @Nullable
    private String htmlText;

    @Nullable
    private String tempHtmlText;

    @Nullable
    private CharSequence tempResult;

    @Nullable
    private AHENativeTextViewForMeasure tempTextView;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/aliexpress/android/aehome/ahe/ahenode/HomeAHEAddOnRichTextWidgetNode$Builder;", "Lcom/ahe/android/hybridengine/widget/u;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "object", "Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "build", "(Ljava/lang/Object;)Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "ae-home-harness_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public AHEWidgetNode build(@Nullable Object object) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-764689124") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-764689124", new Object[]{this, object}) : new HomeAHEAddOnRichTextWidgetNode();
        }
    }

    @NotNull
    public AHEWidgetNode build(@Nullable Object object) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-920353403") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-920353403", new Object[]{this, object}) : new HomeAHEAddOnRichTextWidgetNode();
    }

    @NotNull
    public View onCreateView(@Nullable Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "151528849")) {
            return (View) iSurgeon.surgeon$dispatch("151528849", new Object[]{this, context});
        }
        if (this.enableFixAlreadyAdd) {
            AHENativeTextView aHENativeTextView = this.tempTextView;
            if (aHENativeTextView != null) {
                ViewParent parent = aHENativeTextView != null ? aHENativeTextView.getParent() : null;
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(this.tempTextView);
                }
                AHENativeTextView aHENativeTextView2 = this.tempTextView;
                i.c(aHENativeTextView2);
                return aHENativeTextView2;
            }
        } else {
            AHENativeTextView aHENativeTextView3 = this.tempTextView;
            if (aHENativeTextView3 != null) {
                i.c(aHENativeTextView3);
                return aHENativeTextView3;
            }
        }
        View viewOnCreateView = super.onCreateView(context);
        i.e(viewOnCreateView, "super.onCreateView(context)");
        return viewOnCreateView;
    }

    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1364434286")) {
            iSurgeon.surgeon$dispatch("-1364434286", new Object[]{this, Integer.valueOf(widthMeasureSpec), Integer.valueOf(heightMeasureSpec)});
            return;
        }
        if (View.MeasureSpec.getMode(widthMeasureSpec) == 1073741824 && View.MeasureSpec.getMode(heightMeasureSpec) == 1073741824) {
            setMeasuredDimension(widthMeasureSpec, heightMeasureSpec);
            return;
        }
        if (this.tempTextView == null) {
            this.tempTextView = new AHENativeTextViewForMeasure(getAHERuntimeContext().q());
        }
        onBeforeMeasure(this.tempTextView);
        AHENativeTextViewForMeasure aHENativeTextViewForMeasure = this.tempTextView;
        if (aHENativeTextViewForMeasure != null) {
            aHENativeTextViewForMeasure.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
        if (TextUtils.isEmpty(getText()) && getLayoutHeight() == -2) {
            AHENativeTextView aHENativeTextView = this.tempTextView;
            setMeasuredDimension(aHENativeTextView != null ? aHENativeTextView.getMeasuredWidthAndState() : 0, 0);
        } else {
            AHENativeTextView aHENativeTextView2 = this.tempTextView;
            int measuredWidthAndState = aHENativeTextView2 != null ? aHENativeTextView2.getMeasuredWidthAndState() : 0;
            AHENativeTextView aHENativeTextView3 = this.tempTextView;
            setMeasuredDimension(measuredWidthAndState, aHENativeTextView3 != null ? aHENativeTextView3.getMeasuredHeightAndState() : 0);
        }
    }

    public void onSetDoubleAttribute(long key, double value) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1676405941")) {
            iSurgeon.surgeon$dispatch("-1676405941", new Object[]{this, Long.valueOf(key), Double.valueOf(value)});
            return;
        }
        super.onSetDoubleAttribute(key, value);
        Context contextQ = getAHERuntimeContext().q();
        if (key != 6751005219504497256L || contextQ == null) {
            return;
        }
        setTextSize(d.b((float) value, contextQ));
    }

    public void onSetStringAttribute(long key, @NotNull String attr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "453764637")) {
            iSurgeon.surgeon$dispatch("453764637", new Object[]{this, Long.valueOf(key), attr});
            return;
        }
        i.f(attr, "attr");
        if (key == 3234380036921181282L) {
            this.htmlText = attr;
        } else {
            super.onSetStringAttribute(key, attr);
        }
    }

    public void setNativeText(@Nullable TextView textView, @Nullable CharSequence text) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-521324451")) {
            iSurgeon.surgeon$dispatch("-521324451", new Object[]{this, textView, text});
            return;
        }
        if (TextUtils.isEmpty(this.htmlText)) {
            super.setNativeText(textView, text);
            return;
        }
        try {
            if (TextUtils.equals(this.htmlText, this.tempHtmlText)) {
                CharSequence charSequence = this.tempResult;
                if (charSequence != null && charSequence.length() != 0) {
                    setText(this.tempResult);
                    i.c(textView);
                    textView.setText(this.tempResult);
                    return;
                }
                return;
            }
            String str = this.htmlText;
            CharSequence charSequenceA = str != null ? a.a(textView, str) : null;
            setText(charSequenceA);
            i.c(textView);
            textView.setText(charSequenceA);
            this.tempResult = charSequenceA;
            this.tempHtmlText = this.htmlText;
        } catch (Exception e) {
            l.d("AHEAddOnRichTextWidgetNode", e, new Object[0]);
            super.setNativeText(textView, text);
        }
    }

    public void setNativeTextStyle(@Nullable TextView textView, int textStyle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1832671411")) {
            iSurgeon.surgeon$dispatch("-1832671411", new Object[]{this, textView, Integer.valueOf(textStyle)});
            return;
        }
        super.setNativeTextStyle(textView, textStyle);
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
