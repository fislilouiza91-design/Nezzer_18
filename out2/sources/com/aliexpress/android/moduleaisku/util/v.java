package com.aliexpress.android.moduleaisku.util;

import android.app.Activity;
import android.graphics.Color;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class v {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final v a = new v();

    public static final class a extends ClickableSpan {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ URLSpan a;

        public a(URLSpan uRLSpan) {
            this.a = uRLSpan;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1323510757")) {
                iSurgeon.surgeon$dispatch("1323510757", new Object[]{this, view});
            } else {
                kotlin.jvm.internal.i.f(view, "widget");
                Nav.d(view.getContext()).z(this.a.getURL());
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public final void updateDrawState(@NotNull TextPaint textPaint) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1917044238")) {
                iSurgeon.surgeon$dispatch("-1917044238", new Object[]{this, textPaint});
                return;
            }
            kotlin.jvm.internal.i.f(textPaint, "ds");
            textPaint.setColor(Color.parseColor("#3598db"));
            textPaint.setUnderlineText(false);
        }
    }

    public static boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1636231446")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1636231446", new Object[]{a, null})).booleanValue();
        }
        try {
            Activity activityF = kb0.a.c().f();
            return activityF != null && ((double) com.aliexpress.service.utils.a.i(activityF)) / ((double) com.aliexpress.service.utils.a.h(activityF)) > z.a.U();
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Nullable
    public final CharSequence a(@Nullable SpannableStringBuilder spannableStringBuilder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1744862520")) {
            return (CharSequence) iSurgeon.surgeon$dispatch("1744862520", new Object[]{this, spannableStringBuilder});
        }
        URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
        kotlin.jvm.internal.i.e(uRLSpanArr, "urls");
        for (URLSpan uRLSpan : uRLSpanArr) {
            kotlin.jvm.internal.i.e(uRLSpan, "span");
            e(spannableStringBuilder, uRLSpan);
        }
        return spannableStringBuilder;
    }

    @Nullable
    public final CharSequence b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-429912129")) {
            return (CharSequence) iSurgeon.surgeon$dispatch("-429912129", new Object[]{this, str});
        }
        kotlin.jvm.internal.i.f(str, "html");
        Spanned spannedFromHtml = Html.fromHtml(str);
        if (spannedFromHtml == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannedFromHtml);
        URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannedFromHtml.length(), URLSpan.class);
        kotlin.jvm.internal.i.e(uRLSpanArr, "urls");
        for (URLSpan uRLSpan : uRLSpanArr) {
            kotlin.jvm.internal.i.e(uRLSpan, "span");
            e(spannableStringBuilder, uRLSpan);
        }
        return spannableStringBuilder;
    }

    public final int d(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-94469387")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-94469387", new Object[]{this, str})).intValue();
        }
        if (!kotlin.text.t.t(str, "#", false) || str.length() != 4) {
            return Color.parseColor(str);
        }
        return Color.parseColor("#" + kotlin.text.t.o(2, String.valueOf(str.charAt(1))) + kotlin.text.t.o(2, String.valueOf(str.charAt(2))) + kotlin.text.t.o(2, String.valueOf(str.charAt(3))));
    }

    public final void e(SpannableStringBuilder spannableStringBuilder, URLSpan uRLSpan) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1893893383")) {
            iSurgeon.surgeon$dispatch("1893893383", new Object[]{this, spannableStringBuilder, uRLSpan});
            return;
        }
        try {
            int spanStart = spannableStringBuilder.getSpanStart(uRLSpan);
            int spanEnd = spannableStringBuilder.getSpanEnd(uRLSpan);
            int spanFlags = spannableStringBuilder.getSpanFlags(uRLSpan);
            a aVar = new a(uRLSpan);
            spannableStringBuilder.removeSpan(uRLSpan);
            spannableStringBuilder.setSpan(aVar, spanStart, spanEnd, spanFlags);
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Result.exceptionOrNull-impl(obj);
    }
}
