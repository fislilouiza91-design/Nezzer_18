package com.aliexpress.android.placeorder.ui.popup.compliance;

import android.graphics.Color;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class HtmlNavUtils {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final HtmlNavUtils a = new HtmlNavUtils();

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/popup/compliance/HtmlNavUtils$HtmlUrlSpan;", "Landroid/text/style/URLSpan;", InitSecurityBridge.BLANK_STRING, DialogData.ActionBtn.ACTION_URL, InitSecurityBridge.BLANK_STRING, "urlColor", "<init>", "(Ljava/lang/String;I)V", "Landroid/view/View;", "widget", "Lkotlin/l;", "onClick", "(Landroid/view/View;)V", "Landroid/text/TextPaint;", "ds", "updateDrawState", "(Landroid/text/TextPaint;)V", "Ljava/lang/String;", "I", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class HtmlUrlSpan extends URLSpan {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        private final String url;
        private final int urlColor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HtmlUrlSpan(@NotNull String str, int i) {
            super(str);
            i.f(str, DialogData.ActionBtn.ACTION_URL);
            this.url = str;
            this.urlColor = i;
        }

        @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
        public void onClick(@NotNull View widget) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1040790626")) {
                iSurgeon.surgeon$dispatch("1040790626", new Object[]{this, widget});
            } else {
                i.f(widget, "widget");
                Nav.d(widget.getContext()).z(this.url);
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NotNull TextPaint ds2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "602842261")) {
                iSurgeon.surgeon$dispatch("602842261", new Object[]{this, ds2});
                return;
            }
            i.f(ds2, "ds");
            ds2.setUnderlineText(false);
            ds2.setColor(this.urlColor);
        }
    }

    public static final class a extends ClickableSpan {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final l<String, kotlin.l> b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull String str, @NotNull l<? super String, kotlin.l> lVar) {
            i.f(lVar, "onLinkClick");
            this.a = str;
            this.b = lVar;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NotNull View view) {
            String str = this.a;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-475622404")) {
                iSurgeon.surgeon$dispatch("-475622404", new Object[]{this, view});
                return;
            }
            i.f(view, "widget");
            try {
                Result.constructor-impl(Boolean.valueOf(Nav.d(view.getContext()).z(str)));
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
            this.b.invoke(str);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public final void updateDrawState(@NotNull TextPaint textPaint) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1924067131")) {
                iSurgeon.surgeon$dispatch("1924067131", new Object[]{this, textPaint});
                return;
            }
            i.f(textPaint, "ds");
            textPaint.setColor(textPaint.linkColor);
            textPaint.setUnderlineText(false);
        }
    }

    public static SpannableStringBuilder a(HtmlNavUtils htmlNavUtils, CharSequence charSequence) {
        int color = Color.parseColor("#2490DF");
        htmlNavUtils.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2124418549")) {
            return (SpannableStringBuilder) iSurgeon.surgeon$dispatch("-2124418549", new Object[]{htmlNavUtils, charSequence, Integer.valueOf(color)});
        }
        if (charSequence == null) {
            return new SpannableStringBuilder();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        try {
            URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, charSequence.length(), URLSpan.class);
            i.e(uRLSpanArr, "urls");
            for (URLSpan uRLSpan : uRLSpanArr) {
                String url = uRLSpan.getURL();
                i.e(url, "url.url");
                spannableStringBuilder.setSpan(new HtmlUrlSpan(url, color), spannableStringBuilder.getSpanStart(uRLSpan), spannableStringBuilder.getSpanEnd(uRLSpan), spannableStringBuilder.getSpanFlags(uRLSpan));
                spannableStringBuilder.removeSpan(uRLSpan);
            }
            Result.constructor-impl(kotlin.l.a);
            return spannableStringBuilder;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return spannableStringBuilder;
        }
    }

    public final void b(@NotNull TextView textView, @NotNull l<? super String, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-968907360")) {
            iSurgeon.surgeon$dispatch("-968907360", new Object[]{this, textView, lVar});
            return;
        }
        i.f(textView, "textView");
        i.f(lVar, "onLinkClick");
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        CharSequence text = textView.getText();
        Spannable spannable = text instanceof Spannable ? (Spannable) text : null;
        if (spannable == null) {
            return;
        }
        URLSpan[] uRLSpanArr = (URLSpan[]) spannable.getSpans(0, spannable.length(), URLSpan.class);
        i.e(uRLSpanArr, "urlSpans");
        for (URLSpan uRLSpan : uRLSpanArr) {
            int spanStart = spannable.getSpanStart(uRLSpan);
            int spanEnd = spannable.getSpanEnd(uRLSpan);
            int spanFlags = spannable.getSpanFlags(uRLSpan);
            String url = uRLSpan.getURL();
            i.e(url, "span.url");
            spannable.setSpan(new a(url, lVar), spanStart, spanEnd, spanFlags);
            spannable.removeSpan(uRLSpan);
        }
    }
}
