package com.aliexpress.android.placeorder.ui.half;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.half.SemiSummaryData;
import com.aliexpress.service.nav.Nav;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(SemiSummaryData.SummaryLine summaryLine, kv1.q qVar, int i, SemiSummaryData.LineBlock lineBlock, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1683284035")) {
            iSurgeon.surgeon$dispatch("1683284035", new Object[]{summaryLine, qVar, Integer.valueOf(i), lineBlock, view});
            return;
        }
        kotlin.jvm.internal.i.f(qVar, "$onJump");
        kotlin.jvm.internal.i.f(lineBlock, "$block");
        f(summaryLine);
        ISurgeon iSurgeon2 = $surgeonFlag;
        qVar.invoke(Integer.valueOf(InstrumentAPI.support(iSurgeon2, "712701222") ? ((Integer) iSurgeon2.surgeon$dispatch("712701222", new Object[]{Integer.valueOf(i)})).intValue() : i + 130000), summaryLine, lineBlock);
    }

    public static void b(SemiSummaryData.SummaryLine summaryLine, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1812568132")) {
            iSurgeon.surgeon$dispatch("1812568132", new Object[]{summaryLine, view});
        } else {
            f(summaryLine);
        }
    }

    public static final void c(@NotNull LinearLayout linearLayout, @NotNull final SemiSummaryData.LineBlock lineBlock, @NotNull final SemiSummaryData.SummaryLine summaryLine, final int i, @NotNull final kv1.q<? super Integer, ? super SemiSummaryData.SummaryLine, ? super SemiSummaryData.LineBlock, kotlin.l> qVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1075822146")) {
            iSurgeon.surgeon$dispatch("-1075822146", new Object[]{linearLayout, lineBlock, summaryLine, Integer.valueOf(i), qVar});
            return;
        }
        kotlin.jvm.internal.i.f(linearLayout, "blockView");
        kotlin.jvm.internal.i.f(lineBlock, "block");
        kotlin.jvm.internal.i.f(qVar, "onJump");
        String str = lineBlock.schema;
        if (str == null || w.E(str)) {
            return;
        }
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.aliexpress.android.placeorder.ui.half.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h.a(summaryLine, qVar, i, lineBlock, view);
            }
        };
        int childCount = linearLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            linearLayout.getChildAt(i2).setOnClickListener(onClickListener);
        }
    }

    public static final void d(@NotNull LinearLayout linearLayout, @NotNull SemiSummaryData.SummaryLine summaryLine) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1203700423")) {
            iSurgeon.surgeon$dispatch("-1203700423", new Object[]{linearLayout, summaryLine});
            return;
        }
        SemiSummaryData.SummaryUtParams summaryUtParams = summaryLine.utParams;
        if (summaryUtParams == null || (str = summaryUtParams.clickName) == null || !(!w.E(str))) {
            return;
        }
        linearLayout.setOnClickListener(new av0.c(summaryLine, 4));
    }

    public static final void e(@NotNull Context context, @NotNull SemiSummaryData.SummaryLine summaryLine, @NotNull SemiSummaryData.LineBlock lineBlock, int i, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "360655654")) {
            iSurgeon.surgeon$dispatch("360655654", new Object[]{context, summaryLine, lineBlock, Integer.valueOf(i), Boolean.valueOf(z)});
            return;
        }
        String str = lineBlock.schema;
        if (str != null) {
            if (w.E(str)) {
                str = null;
            }
            if (str == null) {
                return;
            }
            Bundle bundleA = androidx.recyclerview.widget.c.a("schema", str);
            bundleA.putString("floatFragType", summaryLine.type);
            bundleA.putString("floatFragDataKey", lineBlock.data);
            bundleA.putSerializable("floatFragJson", lineBlock.selectedPromotionInfo);
            bundleA.putInt("poRequestCodeKey", i);
            bundleA.putBoolean("tax_user_agree", z);
            try {
                Result.constructor-impl(Boolean.valueOf(Nav.d(context).C(bundleA).c(i).z(str)));
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }

    public static final void f(@NotNull SemiSummaryData.SummaryLine summaryLine) {
        String str;
        Map map;
        Map<String, String> map2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1888833992")) {
            iSurgeon.surgeon$dispatch("-1888833992", new Object[]{summaryLine});
            return;
        }
        SemiSummaryData.SummaryUtParams summaryUtParams = summaryLine.utParams;
        if (summaryUtParams == null || (str = summaryUtParams.clickName) == null) {
            return;
        }
        if (w.E(str)) {
            str = null;
        }
        if (str == null) {
            return;
        }
        try {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1053164439")) {
                map = (Map) iSurgeon2.surgeon$dispatch("1053164439", new Object[]{summaryLine});
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                SemiSummaryData.SummaryUtParams summaryUtParams2 = summaryLine.utParams;
                if (summaryUtParams2 != null && (map2 = summaryUtParams2.args) != null) {
                    linkedHashMap.putAll(map2);
                }
                linkedHashMap.put("displayMode", "semi");
                map = linkedHashMap;
            }
            ke.i.H("PlaceOrder", str, "PlaceOrder", map);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
