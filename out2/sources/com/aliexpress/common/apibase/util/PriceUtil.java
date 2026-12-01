package com.aliexpress.common.apibase.util;

import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.exception.AeBusinessException;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PriceUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String cent2Currency(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1119843517")) {
            return (String) iSurgeon.surgeon$dispatch("1119843517", new Object[]{Long.valueOf(j)});
        }
        double dDiv = div(j, 100L, 2);
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        numberFormat.setMinimumFractionDigits(2);
        numberFormat.setMaximumFractionDigits(2);
        numberFormat.setGroupingUsed(true);
        return numberFormat.format(dDiv);
    }

    private static double div(long j, long j2, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "418398150") ? ((Double) iSurgeon.surgeon$dispatch("418398150", new Object[]{Long.valueOf(j), Long.valueOf(j2), Integer.valueOf(i)})).doubleValue() : new BigDecimal(j).divide(new BigDecimal(j2), i, 4).doubleValue();
    }

    public static String xform2Currency(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "189949607")) {
            return (String) iSurgeon.surgeon$dispatch("189949607", new Object[]{Float.valueOf(f)});
        }
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        numberFormat.setMinimumFractionDigits(2);
        numberFormat.setMaximumFractionDigits(2);
        numberFormat.setGroupingUsed(true);
        return numberFormat.format(f);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [com.aliexpress.common.apibase.exception.AeBusinessException] */
    public static float xform2Float(String str) throws GdmBaseException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1503374608")) {
            return ((Float) iSurgeon.surgeon$dispatch("-1503374608", new Object[]{str})).floatValue();
        }
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        numberFormat.setGroupingUsed(true);
        try {
            return numberFormat.parse(str).floatValue();
        } catch (Exception e) {
            throw new AeBusinessException("Currency priceHtml cannot parsed to number.", e);
        }
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [com.aliexpress.common.apibase.exception.AeBusinessException] */
    public static String xform2Currency(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "826858799") ? (String) iSurgeon.surgeon$dispatch("826858799", new Object[]{str}) : xform2Currency(xform2Float(str));
    }
}
