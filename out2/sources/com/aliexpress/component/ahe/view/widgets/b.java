package com.aliexpress.component.ahe.view.widgets;

import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.component.ahe.view.AHECountDownRichTextWidgetNode;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Result;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final CharSequence a(long j, @NotNull TextView textView, @Nullable AHECountDownRichTextWidgetNode aHECountDownRichTextWidgetNode, @NotNull String str, @NotNull String str2, @Nullable String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1512828093")) {
            return (CharSequence) iSurgeon.surgeon$dispatch("1512828093", new Object[]{textView, str, Long.valueOf(j), str2, str3, aHECountDownRichTextWidgetNode});
        }
        kotlin.jvm.internal.i.f(str, AEDetailRichTextBannerItem.TYPE_TEXT);
        kotlin.jvm.internal.i.f(str2, "timePattern");
        long jC = j - pm0.b.c();
        if (jC <= 0 || !str2.equals("COUNTDOWN")) {
            return c(j, textView, aHECountDownRichTextWidgetNode, str, str2, str3);
        }
        return com.aliexpress.htmlspannable.a.b(t.p(str, "$" + ((Object) str3) + '$', b(jC)), textView, aHECountDownRichTextWidgetNode);
    }

    @NotNull
    public static final String b(long j) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "184686214")) {
            return (String) iSurgeon.surgeon$dispatch("184686214", new Object[]{Long.valueOf(j)});
        }
        if (j <= 0) {
            return "0d 00:00:00";
        }
        long j2 = j / ((long) SecExceptionCode.SEC_ERROR_ATLAS_ENC);
        long j3 = 86400;
        long j4 = j2 / j3;
        long j5 = j2 % j3;
        long j6 = 3600;
        long j7 = j5 / j6;
        long j8 = j5 % j6;
        long j9 = 60;
        long j11 = j8 / j9;
        long j12 = j8 % j9;
        try {
            obj = Result.constructor-impl(j4 <= 0 ? String.format(Locale.ENGLISH, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j7), Long.valueOf(j11), Long.valueOf(j12)}, 3)) : String.format(Locale.ENGLISH, "%s %02d:%02d:%02d", Arrays.copyOf(new Object[]{String.format(j4 + "%s", Arrays.copyOf(new Object[]{com.aidc.immortal.a.a.getString(2131891184)}, 1)), Long.valueOf(j7), Long.valueOf(j11), Long.valueOf(j12)}, 4)));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        String str = (String) obj;
        return str == null ? InitSecurityBridge.BLANK_STRING : str;
    }

    @NotNull
    public static final CharSequence c(long j, @Nullable TextView textView, @Nullable AHECountDownRichTextWidgetNode aHECountDownRichTextWidgetNode, @Nullable String str, @NotNull String str2, @Nullable String str3) {
        CharSequence charSequenceB;
        String strP;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1890065160")) {
            return (CharSequence) iSurgeon.surgeon$dispatch("1890065160", new Object[]{str, textView, Long.valueOf(j), str2, str3, aHECountDownRichTextWidgetNode});
        }
        kotlin.jvm.internal.i.f(str2, "timePattern");
        if (j != 0) {
            if (str == null) {
                strP = null;
            } else {
                String strB = pm0.b.b(textView.getContext(), j, str2);
                kotlin.jvm.internal.i.e(strB, "formatTimestamp(textView… targetTime, timePattern)");
                strP = t.p(str, "$" + ((Object) str3) + '$', strB);
            }
            str = strP;
        }
        return (str == null || (charSequenceB = com.aliexpress.htmlspannable.a.b(str, textView, aHECountDownRichTextWidgetNode)) == null) ? InitSecurityBridge.BLANK_STRING : charSequenceB;
    }
}
