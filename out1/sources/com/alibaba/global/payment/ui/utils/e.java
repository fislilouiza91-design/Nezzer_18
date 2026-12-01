package com.alibaba.global.payment.ui.utils;

import android.content.Context;
import android.text.Html;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.text.style.URLSpan;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static CharSequence a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "406805048")) {
            return (CharSequence) iSurgeon.surgeon$dispatch("406805048", new Object[]{str});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-631818840")) {
            Boolean bool = Boolean.FALSE;
            return (CharSequence) iSurgeon2.surgeon$dispatch("-631818840", new Object[]{str, bool, bool, bool});
        }
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        Spanned spannedA = u1.b.a(str);
        if (spannedA instanceof Spannable) {
            n.a((Spannable) spannedA);
            return spannedA;
        }
        SpannableString spannableString = new SpannableString(spannedA);
        n.a(spannableString);
        return spannableString;
    }

    public static void b(TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-674417204")) {
            iSurgeon.surgeon$dispatch("-674417204", new Object[]{textView});
        } else {
            e(textView, false, null);
        }
    }

    public static void c(TextView textView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "190121110")) {
            iSurgeon.surgeon$dispatch("190121110", new Object[]{textView, str});
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            textView.setText(Html.fromHtml(str));
            e(textView, false, null);
        }
    }

    public static void d(TextView textView, ko0.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "662503879")) {
            iSurgeon.surgeon$dispatch("662503879", new Object[]{textView, bVar});
        } else {
            e(textView, false, bVar);
        }
    }

    public static void e(TextView textView, boolean z10, ko0.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1390353183")) {
            Boolean boolValueOf = Boolean.valueOf(z10);
            Boolean bool = Boolean.FALSE;
            iSurgeon.surgeon$dispatch("-1390353183", new Object[]{textView, boolValueOf, bVar, bool, bool});
            return;
        }
        if (textView != null) {
            try {
                Context context = textView.getContext();
                if (context != null) {
                    textView.setMovementMethod(LinkMovementMethod.getInstance());
                    CharSequence text = textView.getText();
                    if (text == null || !(text instanceof Spannable)) {
                        return;
                    }
                    int length = text.length();
                    Spannable spannable = (Spannable) text;
                    URLSpan[] uRLSpanArr = (URLSpan[]) spannable.getSpans(0, length, URLSpan.class);
                    ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) spannable.getSpans(0, length, ForegroundColorSpan.class);
                    StyleSpan[] styleSpanArr = (StyleSpan[]) spannable.getSpans(0, length, StyleSpan.class);
                    RelativeSizeSpan[] relativeSizeSpanArr = (RelativeSizeSpan[]) spannable.getSpans(0, length, RelativeSizeSpan.class);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
                    spannableStringBuilder.clearSpans();
                    for (ForegroundColorSpan foregroundColorSpan : foregroundColorSpanArr) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(foregroundColorSpan.getForegroundColor()), spannable.getSpanStart(foregroundColorSpan), spannable.getSpanEnd(foregroundColorSpan), 33);
                    }
                    for (StyleSpan styleSpan : styleSpanArr) {
                        spannableStringBuilder.setSpan(new StyleSpan(styleSpan.getStyle()), spannable.getSpanStart(styleSpan), spannable.getSpanEnd(styleSpan), 33);
                    }
                    for (RelativeSizeSpan relativeSizeSpan : relativeSizeSpanArr) {
                        spannableStringBuilder.setSpan(new RelativeSizeSpan(relativeSizeSpan.getSizeChange()), spannable.getSpanStart(relativeSizeSpan), spannable.getSpanEnd(relativeSizeSpan), 33);
                    }
                    for (URLSpan uRLSpan : uRLSpanArr) {
                        String url = uRLSpan.getURL();
                        b bVar2 = new b();
                        bVar2.f11347b = context;
                        bVar2.f11346a = url;
                        bVar2.f11348c = z10;
                        bVar2.f11349d = bVar;
                        spannableStringBuilder.setSpan(bVar2, spannable.getSpanStart(uRLSpan), spannable.getSpanEnd(uRLSpan), 33);
                    }
                    spannableStringBuilder.setSpan(new NoUnderlineSpan(), 0, length, 17);
                    textView.setText(spannableStringBuilder);
                }
            } catch (Exception unused) {
            }
        }
    }

    public static void f(TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-219259543")) {
            iSurgeon.surgeon$dispatch("-219259543", new Object[]{textView, Boolean.TRUE});
        } else {
            e(textView, true, null);
        }
    }
}
