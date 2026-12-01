package com.aliexpress.android.placeorder.usecase.half;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.ordertotal.ContentData;
import com.aliexpress.android.placeorder.types.ordertotal.CssStyle;
import com.aliexpress.android.placeorder.types.ordertotal.DialogData;
import com.aliexpress.android.placeorder.types.ordertotal.DialogRow;
import com.aliexpress.android.placeorder.types.ordertotal.TitleData;
import com.aliexpress.android.placeorder.types.ordertotal.UtParams;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import java.util.Map;
import kotlin.collections.i0;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final AnchorDecision a(int i, int i2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-140168153")) {
            return (AnchorDecision) iSurgeon.surgeon$dispatch("-140168153", new Object[]{Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2)});
        }
        return (!z || i - i2 <= 0) ? AnchorDecision.SKIP : AnchorDecision.SHOW;
    }

    @NotNull
    public static final Map<String, String> b(@Nullable DialogData dialogData) {
        Map<String, String> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-327225525")) {
            return (Map) iSurgeon.surgeon$dispatch("-327225525", new Object[]{dialogData});
        }
        UtParams utParams = dialogData.utParams;
        Map<String, String> map2 = null;
        if (utParams != null && (map = utParams.args) != null && !map.isEmpty()) {
            map2 = map;
        }
        return map2 == null ? i0.e() : map2;
    }

    @Nullable
    public static final String c(@Nullable DialogData dialogData) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1876438180")) {
            return (String) iSurgeon.surgeon$dispatch("-1876438180", new Object[]{dialogData});
        }
        UtParams utParams = dialogData.utParams;
        if (utParams == null || (str = utParams.expName) == null || w.E(str)) {
            return null;
        }
        return str;
    }

    @NotNull
    public static final String d(@Nullable DialogRow dialogRow) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-260137243")) {
            return (String) iSurgeon.surgeon$dispatch("-260137243", new Object[]{dialogRow});
        }
        ContentData contentData = dialogRow.content;
        String str = contentData != null ? contentData.content : null;
        return str == null ? InitSecurityBridge.BLANK_STRING : str;
    }

    @NotNull
    public static final String e(@Nullable DialogRow dialogRow) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2124337916")) {
            return (String) iSurgeon.surgeon$dispatch("-2124337916", new Object[]{dialogRow});
        }
        TitleData titleData = dialogRow.title;
        String str = titleData != null ? titleData.title : null;
        return str == null ? InitSecurityBridge.BLANK_STRING : str;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002d  */
    @NotNull
    public static final CssStyle f(@Nullable CssStyle cssStyle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1862359068")) {
            return (CssStyle) iSurgeon.surgeon$dispatch("1862359068", new Object[]{cssStyle});
        }
        CssStyle cssStyle2 = new CssStyle();
        if (cssStyle == null) {
            return cssStyle2;
        }
        String str = cssStyle.color;
        if (str == null) {
            str = CssStyle.DEFAULT_TEXT_COLOR;
        } else {
            if (w.E(str)) {
                str = null;
            }
            if (str == null) {
                str = CssStyle.DEFAULT_TEXT_COLOR;
            }
        }
        cssStyle2.color = str;
        int i = cssStyle.fontSize;
        if (i <= 0) {
            i = 14;
        }
        cssStyle2.fontSize = i;
        cssStyle2.bold = cssStyle.bold;
        cssStyle2.strikeThru = cssStyle.isStrikethrough();
        return cssStyle2;
    }

    public static final boolean g(boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2024594450")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2024594450", new Object[]{Boolean.valueOf(z), Boolean.valueOf(z2)})).booleanValue();
        }
        return z && z2;
    }

    public static final boolean h(boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2011468713")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2011468713", new Object[]{Boolean.valueOf(z), Boolean.valueOf(z2)})).booleanValue();
        }
        return !z || z2;
    }

    public static final boolean i(@Nullable DialogData dialogData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2076226898")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2076226898", new Object[]{dialogData})).booleanValue();
        }
        String str = dialogData.title;
        boolean z = str == null || w.E(str);
        String str2 = dialogData.tip;
        boolean z2 = str2 == null || w.E(str2);
        List<DialogRow> list = dialogData.content;
        return (z && z2 && !(list != null && (list.isEmpty() ^ true))) ? false : true;
    }
}
