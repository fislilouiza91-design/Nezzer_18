package com.aliexpress.android.placeorder.ui.floors.semitotal;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.ordertotal.CssStyle;
import kotlin.Result;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final LinearLayout.LayoutParams a(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1139872973")) {
            return (LinearLayout.LayoutParams) iSurgeon.surgeon$dispatch("1139872973", new Object[]{context});
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginStart(c(4, context));
        return layoutParams;
    }

    public static final void b(@NotNull TextView textView, @NotNull CssStyle cssStyle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1517201263")) {
            iSurgeon.surgeon$dispatch("1517201263", new Object[]{textView, cssStyle});
            return;
        }
        kotlin.jvm.internal.i.f(cssStyle, "style");
        try {
            String str = cssStyle.color;
            if (str == null) {
                str = CssStyle.DEFAULT_TEXT_COLOR;
            }
            textView.setTextColor(Color.parseColor(str));
            textView.setTypeface(Typeface.create(textView.getTypeface(), cssStyle.bold ? 1 : 0));
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        textView.setTextSize(1, cssStyle.fontSize);
        if (cssStyle.isStrikethrough()) {
            textView.getPaint().setFlags(textView.getPaint().getFlags() | 16);
        } else {
            textView.getPaint().setFlags(textView.getPaint().getFlags() & (-17));
        }
    }

    public static final int c(int i, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1905591681") ? ((Integer) iSurgeon.surgeon$dispatch("-1905591681", new Object[]{context, Integer.valueOf(i)})).intValue() : (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
