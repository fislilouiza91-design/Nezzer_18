package ol0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import com.alibaba.felin.core.button.TouchDelegateCheckBox;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.cart.widget.CountDownRichText;
import com.aliexpress.module.feedback.service.R;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@SourceDebugExtension({"SMAP\nTextViewHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextViewHelper.kt\ncom/aliexpress/module/cart/biz/utils/TextViewHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,105:1\n1#2:106\n*E\n"})
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final o f64910a = new o();

    @SuppressLint({"UseCompatLoadingForDrawables"})
    public final void a(@NotNull TouchDelegateCheckBox checkbox, @Nullable String str) {
        Drawable drawable;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-865047507")) {
            iSurgeon.surgeon$dispatch("-865047507", new Object[]{this, checkbox, str});
            return;
        }
        kotlin.jvm.internal.i.f(checkbox, "checkbox");
        Context context = checkbox.getContext();
        if (context == null) {
            return;
        }
        if (kotlin.jvm.internal.i.a(str, "jp")) {
            drawable = context.getDrawable(2131233456);
        } else {
            drawable = kotlin.jvm.internal.i.a(str, "us") ? context.getDrawable(2131233462) : context.getDrawable(2131233437);
        }
        checkbox.setBackground(drawable);
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    public final void b(@NotNull TouchDelegateCheckBox checkbox, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "847104628")) {
            iSurgeon.surgeon$dispatch("847104628", new Object[]{this, checkbox, str});
            return;
        }
        kotlin.jvm.internal.i.f(checkbox, "checkbox");
        Context context = checkbox.getContext();
        if (context == null) {
            return;
        }
        if (kotlin.jvm.internal.i.a(str, "jp")) {
            checkbox.setBackground(context.getDrawable(2131233456));
            checkbox.getLayoutParams().width = checkbox.getContext().getResources().getDimensionPixelOffset(2131165418);
            checkbox.getLayoutParams().height = checkbox.getContext().getResources().getDimensionPixelOffset(2131165418);
        } else if (kotlin.jvm.internal.i.a(str, "us")) {
            checkbox.setBackground(context.getDrawable(2131233462));
            checkbox.getLayoutParams().width = checkbox.getContext().getResources().getDimensionPixelOffset(2131165427);
            checkbox.getLayoutParams().height = checkbox.getContext().getResources().getDimensionPixelOffset(2131165427);
        } else {
            checkbox.setBackground(context.getDrawable(2131233437));
            checkbox.getLayoutParams().width = checkbox.getContext().getResources().getDimensionPixelOffset(2131165418);
            checkbox.getLayoutParams().height = checkbox.getContext().getResources().getDimensionPixelOffset(2131165418);
        }
    }

    @NotNull
    public final String c(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1220384030")) {
            return (String) iSurgeon.surgeon$dispatch("1220384030", new Object[]{this, Long.valueOf(j12)});
        }
        if (j12 <= 0) {
            return "0d 00:00:00";
        }
        long j13 = j12 / ((long) 1000);
        long j14 = RemoteMessageConst.DEFAULT_TTL;
        long j15 = j13 / j14;
        long j16 = j13 % j14;
        long j17 = 3600;
        long j18 = j16 / j17;
        long j19 = j16 % j17;
        long j22 = 60;
        long j23 = j19 / j22;
        long j24 = j19 % j22;
        return j15 <= 0 ? String.format(Locale.ENGLISH, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j18), Long.valueOf(j23), Long.valueOf(j24)}, 3)) : String.format(Locale.ENGLISH, "%s %02d:%02d:%02d", Arrays.copyOf(new Object[]{String.format(j15 + "%s", Arrays.copyOf(new Object[]{com.aidc.immortal.a.f8351a.getString(R.string.str_d)}, 1)), Long.valueOf(j18), Long.valueOf(j23), Long.valueOf(j24)}, 4));
    }

    @Nullable
    public final CharSequence d(long j12, @NotNull String str, @Nullable String str2, @Nullable TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1110109848")) {
            return (CharSequence) iSurgeon.surgeon$dispatch("1110109848", new Object[]{this, Long.valueOf(j12), str, str2, textView});
        }
        return com.aliexpress.htmlspannable.a.a(textView, t.p(str + "<br>" + str2, "[countdown]", c(j12 - pm0.b.c())));
    }

    @NotNull
    public final CharSequence e(@Nullable String str, @Nullable CountDownRichText countDownRichText, @Nullable Long l12, @Nullable String str2) {
        CharSequence charSequenceA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1002705104")) {
            return (CharSequence) iSurgeon.surgeon$dispatch("1002705104", new Object[]{this, str, countDownRichText, l12, str2});
        }
        if (l12 != null) {
            if (str != null) {
                String strB = pm0.b.b(countDownRichText.getContext(), l12.longValue(), str2);
                kotlin.jvm.internal.i.e(strB, "formatTimestamp(textView… targetTime, timePattern)");
                str = t.p(str, "$ATM-TIME$", strB);
            } else {
                str = null;
            }
        }
        return (str == null || (charSequenceA = com.aliexpress.htmlspannable.a.a(countDownRichText, str)) == null) ? "" : charSequenceA;
    }

    @NotNull
    public final CharSequence f(@Nullable TextView textView, @Nullable String str) {
        CharSequence charSequenceA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-338058682")) {
            return (CharSequence) iSurgeon.surgeon$dispatch("-338058682", new Object[]{this, str, textView});
        }
        return (str == null || (charSequenceA = com.aliexpress.htmlspannable.a.a(textView, str)) == null) ? "" : charSequenceA;
    }

    public final int g(@Nullable String str, @Nullable String str2) {
        Object objM197constructorimpl;
        Object objM197constructorimpl2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-134570475")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-134570475", new Object[]{this, str, str2})).intValue();
        }
        try {
            objM197constructorimpl = Result.m197constructorimpl(Integer.valueOf(Color.parseColor(str)));
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
        }
        try {
            objM197constructorimpl2 = Result.m197constructorimpl(Integer.valueOf(Color.parseColor(str2)));
        } catch (Throwable th3) {
            objM197constructorimpl2 = Result.m197constructorimpl(kotlin.g.a(th3));
        }
        Integer numValueOf = Integer.valueOf(Color.parseColor("#ffffff"));
        if (Result.m203isFailureimpl(objM197constructorimpl2)) {
            objM197constructorimpl2 = numValueOf;
        }
        if (Result.m203isFailureimpl(objM197constructorimpl)) {
            objM197constructorimpl = objM197constructorimpl2;
        }
        return ((Number) objM197constructorimpl).intValue();
    }
}
