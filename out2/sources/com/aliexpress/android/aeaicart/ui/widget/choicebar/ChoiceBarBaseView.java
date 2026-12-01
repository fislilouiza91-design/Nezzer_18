package com.aliexpress.android.aeaicart.ui.widget.choicebar;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import c1.c;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.beans.CssStyle;
import com.aliexpress.android.aeaicart.types.choicebar.ChoiceBarBean;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import ke.f;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.a;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006H&¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0018\u001a\u00020\b2\u0018\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\b0\u0015H&¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001aH&¢\u0006\u0004\b\u001c\u0010\u001dJC\u0010%\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\"\u001a\u00020\u00062\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00062\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0\u0011H&¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020'H&¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\bH&¢\u0006\u0004\b+\u0010,JA\u00106\u001a\u00020\b2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\u00162\u0006\u00101\u001a\u0002002\b\u00103\u001a\u0004\u0018\u0001022\u0006\u00104\u001a\u0002002\b\b\u0002\u00105\u001a\u000200¢\u0006\u0004\b6\u00107J'\u00109\u001a\u0002002\u0006\u00101\u001a\u0002002\b\u00103\u001a\u0004\u0018\u0001022\u0006\u00108\u001a\u00020\u0016¢\u0006\u0004\b9\u0010:J-\u0010?\u001a\u00020\b2\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u0002002\u0006\u0010>\u001a\u0002002\u0006\u0010/\u001a\u00020\u0016¢\u0006\u0004\b?\u0010@R\u001c\u0010D\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\bA\u0010B\"\u0004\bC\u0010\nR\u001e\u0010I\u001a\u0004\u0018\u00010\u001e8&@&X¦\u000e¢\u0006\f\u001a\u0004\bE\u0010F\"\u0004\bG\u0010H¨\u0006J"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/widget/choicebar/ChoiceBarBaseView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", InitSecurityBridge.BLANK_STRING, "b", "Lkotlin/l;", "changeWhiteViewBg", "(Z)V", "isDismiss", "notifyPopUpWindowDismiss", "Lke/f;", "spmPageTrack", "setPageTrack", "(Lke/f;)V", "Lkotlin/Function0;", "function", "setOnDetachWindow", "(Lkv1/a;)V", "Lkotlin/Function2;", InitSecurityBridge.BLANK_STRING, "clickAction", "setCheckOutAction", "(Lkv1/p;)V", "Landroid/view/View$OnClickListener;", "onClickListener", "setAddToCartAction", "(Landroid/view/View$OnClickListener;)V", "Lcom/aliexpress/android/aeaicart/types/choicebar/ChoiceBarBean;", "choiceBar", "Lcom/alibaba/fastjson/JSONObject;", "sourceData", "noBreath", "fromCache", "autoPopup", "setData", "(Lcom/aliexpress/android/aeaicart/types/choicebar/ChoiceBarBean;Lcom/alibaba/fastjson/JSONObject;ZLjava/lang/Boolean;Lkv1/a;)V", "Ltu/l;", "popupListener", "setOnPopupListener", "(Ltu/l;)V", "activeIconAnimation", "()V", "Landroid/text/SpannableString;", "content", "str", InitSecurityBridge.BLANK_STRING, "textSize", "Lcom/aliexpress/android/aeaicart/types/beans/CssStyle;", "cssStyle", "start", "end", "setStyleSpan", "(Landroid/text/SpannableString;Ljava/lang/String;ILcom/aliexpress/android/aeaicart/types/beans/CssStyle;II)V", "s", "measureWidthByCssStyle", "(ILcom/aliexpress/android/aeaicart/types/beans/CssStyle;Ljava/lang/String;)I", "Landroid/widget/TextView;", "tv", "min", "max", "measureAndAdjustTextSize", "(Landroid/widget/TextView;IILjava/lang/String;)V", "getMIsPopupWindowDismiss", "()Z", "setMIsPopupWindowDismiss", "mIsPopupWindowDismiss", "getCurData", "()Lcom/aliexpress/android/aeaicart/types/choicebar/ChoiceBarBean;", "setCurData", "(Lcom/aliexpress/android/aeaicart/types/choicebar/ChoiceBarBean;)V", "curData", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class ChoiceBarBaseView extends ConstraintLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChoiceBarBaseView(@NotNull Context context) {
        super(context);
        i.f(context, "context");
        setVisibility(8);
    }

    public static /* synthetic */ void setData$default(ChoiceBarBaseView choiceBarBaseView, ChoiceBarBean choiceBarBean, JSONObject jSONObject, boolean z, Boolean bool, a aVar, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setData");
        }
        if ((i & 8) != 0) {
            bool = Boolean.FALSE;
        }
        choiceBarBaseView.setData(choiceBarBean, jSONObject, z, bool, aVar);
    }

    public static /* synthetic */ void setStyleSpan$default(ChoiceBarBaseView choiceBarBaseView, SpannableString spannableString, String str, int i, CssStyle cssStyle, int i2, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setStyleSpan");
        }
        if ((i4 & 32) != 0) {
            i3 = str.length();
        }
        choiceBarBaseView.setStyleSpan(spannableString, str, i, cssStyle, i2, i3);
    }

    public abstract void activeIconAnimation();

    public abstract void changeWhiteViewBg(boolean b);

    @Nullable
    public abstract ChoiceBarBean getCurData();

    public abstract boolean getMIsPopupWindowDismiss();

    public final void measureAndAdjustTextSize(@NotNull TextView tv2, int min, int max, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "990071656")) {
            iSurgeon.surgeon$dispatch("990071656", new Object[]{this, tv2, Integer.valueOf(min), Integer.valueOf(max), str});
            return;
        }
        i.f(tv2, "tv");
        i.f(str, "str");
        int maxWidth = (tv2.getMaxWidth() - tv2.getPaddingStart()) - tv2.getPaddingEnd();
        TextPaint paint = tv2.getPaint();
        if (paint == null) {
            paint = new TextPaint();
        }
        float f = max;
        paint.setTextSize(f);
        if (paint.measureText(str) > maxWidth) {
            tv2.setTextSize(0, min);
        } else {
            tv2.setTextSize(0, f);
        }
        tv2.setText(str);
    }

    public final int measureWidthByCssStyle(int textSize, @Nullable CssStyle cssStyle, @NotNull String s) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-53153828")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-53153828", new Object[]{this, Integer.valueOf(textSize), cssStyle, s})).intValue();
        }
        i.f(s, "s");
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(c.a(textSize));
        textPaint.setTypeface((cssStyle == null || !cssStyle.bold) ? Typeface.DEFAULT : Typeface.DEFAULT_BOLD);
        return (int) textPaint.measureText(s);
    }

    public abstract void notifyPopUpWindowDismiss(boolean isDismiss);

    public abstract void setAddToCartAction(@NotNull View.OnClickListener onClickListener);

    public abstract void setCheckOutAction(@NotNull p<? super Boolean, ? super String, l> clickAction);

    public abstract void setCurData(@Nullable ChoiceBarBean choiceBarBean);

    public abstract void setData(@NotNull ChoiceBarBean choiceBar, @Nullable JSONObject sourceData, boolean noBreath, @Nullable Boolean fromCache, @NotNull a<l> autoPopup);

    public abstract void setMIsPopupWindowDismiss(boolean z);

    public abstract void setOnDetachWindow(@NotNull a<l> function);

    public abstract void setOnPopupListener(@NotNull tu.l popupListener);

    public abstract void setPageTrack(@NotNull f spmPageTrack);

    public final void setStyleSpan(@NotNull SpannableString content, @NotNull String str, int textSize, @Nullable CssStyle cssStyle, int start, int end) {
        String str2;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-618084609")) {
            iSurgeon.surgeon$dispatch("-618084609", new Object[]{this, content, str, Integer.valueOf(textSize), cssStyle, Integer.valueOf(start), Integer.valueOf(end)});
            return;
        }
        i.f(content, "content");
        i.f(str, "str");
        content.setSpan(new AbsoluteSizeSpan(textSize, true), start, end, 33);
        content.setSpan(new StyleSpan((cssStyle == null || !cssStyle.bold) ? 0 : 1), start, end, 33);
        if (cssStyle != null) {
            try {
                str2 = cssStyle.color;
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
        } else {
            str2 = null;
        }
        obj = Result.constructor-impl(Integer.valueOf(Color.parseColor(String.valueOf(str2))));
        if (Result.isFailure-impl(obj)) {
            obj = -1;
        }
        content.setSpan(new ForegroundColorSpan(((Number) obj).intValue()), start, end, 33);
    }
}
