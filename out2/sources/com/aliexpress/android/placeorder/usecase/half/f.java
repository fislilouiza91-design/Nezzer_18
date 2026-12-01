package com.aliexpress.android.placeorder.usecase.half;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.half.SemiSummaryData;
import com.aliexpress.android.placeorder.types.ordertotal.CssStyle;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.text.Regex;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final f a = new f();

    @NotNull
    public static final Regex b = new Regex("^#([0-9a-fA-F]{3}|[0-9a-fA-F]{6}|[0-9a-fA-F]{8})$");

    @NotNull
    public final SummaryArrowDirection a(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1702354685")) {
            return (SummaryArrowDirection) iSurgeon.surgeon$dispatch("1702354685", new Object[]{this, Boolean.valueOf(z)});
        }
        return z ? SummaryArrowDirection.UP : SummaryArrowDirection.DOWN;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002e  */
    @NotNull
    public final String b(@Nullable SemiSummaryData.LineBlock lineBlock) {
        String str;
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-492560834")) {
            return (String) iSurgeon.surgeon$dispatch("-492560834", new Object[]{this, lineBlock});
        }
        String str3 = null;
        if (lineBlock != null && (str2 = lineBlock.title) != null) {
            if (str2.length() <= 0) {
                str2 = null;
            }
            if (str2 != null) {
                str3 = str2;
            } else if (lineBlock != null) {
                str3 = str;
            }
        } else if (lineBlock != null && (str = lineBlock.content) != null && str.length() > 0) {
            str3 = str;
        }
        return str3 == null ? InitSecurityBridge.BLANK_STRING : str3;
    }

    public final boolean c(@Nullable SemiSummaryData.FoldItems foldItems) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "934237472")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("934237472", new Object[]{this, foldItems})).booleanValue();
        }
        return foldItems != null;
    }

    public final boolean d(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1616909800") ? ((Boolean) iSurgeon.surgeon$dispatch("1616909800", new Object[]{this, str})).booleanValue() : kotlin.jvm.internal.i.a(str, "https://m.aliexpress.com/app/placeorder/app/summary_page.html");
    }

    public final boolean e(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1848828820") ? ((Boolean) iSurgeon.surgeon$dispatch("-1848828820", new Object[]{this, bool})).booleanValue() : kotlin.jvm.internal.i.a(bool, Boolean.TRUE);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    @Nullable
    public final SemiSummaryData f(@Nullable String str) {
        SemiSummaryData semiSummaryData;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1924612670")) {
            return (SemiSummaryData) iSurgeon.surgeon$dispatch("-1924612670", new Object[]{this, str});
        }
        if (str != null) {
            try {
                if (w.E(str)) {
                    str = null;
                }
                if (str != null) {
                    semiSummaryData = (SemiSummaryData) JSON.parseObject(str, SemiSummaryData.class);
                } else {
                    semiSummaryData = null;
                }
                obj = Result.constructor-impl(semiSummaryData);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
        } else {
            semiSummaryData = null;
            obj = Result.constructor-impl(semiSummaryData);
        }
        return (SemiSummaryData) (Result.isFailure-impl(obj) ? null : obj);
    }

    @Nullable
    public final j g(@Nullable SemiSummaryData semiSummaryData) {
        SemiSummaryData.PromoCodeDTO promoCodeDTO;
        SemiSummaryData.PromoCodeApplyRetVO promoCodeApplyRetVO;
        List<SemiSummaryData.SummaryLine> list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "659167261")) {
            return (j) iSurgeon.surgeon$dispatch("659167261", new Object[]{this, semiSummaryData});
        }
        EmptyList emptyList = semiSummaryData.summaryLines;
        if (emptyList == null) {
            emptyList = EmptyList.INSTANCE;
        }
        List<SemiSummaryData.SummaryLine> list2 = (Iterable) emptyList;
        Iterator<T> it = list2.iterator();
        do {
            if (!it.hasNext()) {
                promoCodeDTO = null;
                break;
            }
            SemiSummaryData.FoldItems foldItems = ((SemiSummaryData.SummaryLine) it.next()).foldItems;
            promoCodeDTO = foldItems != null ? foldItems.promoCodeDTO : null;
        } while (promoCodeDTO == null);
        j jVar = promoCodeDTO != null ? new j(promoCodeDTO.usePromoCodeStatus, promoCodeDTO.resultTip) : null;
        Iterator<T> it2 = list2.iterator();
        do {
            if (!it2.hasNext()) {
                promoCodeApplyRetVO = null;
                break;
            }
            SemiSummaryData.FoldItems foldItems2 = ((SemiSummaryData.SummaryLine) it2.next()).foldItems;
            if (foldItems2 != null && (list = foldItems2.lines) != null) {
                Iterator<T> it3 = list.iterator();
                do {
                    if (!it3.hasNext()) {
                        promoCodeApplyRetVO = null;
                        break;
                        break;
                    }
                    promoCodeApplyRetVO = ((SemiSummaryData.SummaryLine) it3.next()).promoCodeApplyRetVO;
                } while (promoCodeApplyRetVO == null);
            } else {
                promoCodeApplyRetVO = null;
                break;
            }
        } while (promoCodeApplyRetVO == null);
        return jVar == null ? promoCodeApplyRetVO != null ? new j(promoCodeApplyRetVO.usePromoCodeStatus, promoCodeApplyRetVO.promoTip) : null : jVar;
    }

    @NotNull
    public final PromoApplyResult h(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1632306593")) {
            return (PromoApplyResult) iSurgeon.surgeon$dispatch("1632306593", new Object[]{this, str, Boolean.TRUE});
        }
        if ("success".equalsIgnoreCase(str)) {
            return PromoApplyResult.SUCCESS;
        }
        return "failed".equalsIgnoreCase(str) ? PromoApplyResult.FAIL_WITH_TIP : PromoApplyResult.IGNORED;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0030  */
    /* JADX WARN: Code duplicated, block: B:25:0x0042  */
    @NotNull
    public final k i(@Nullable SemiSummaryData.SummaryStyle summaryStyle) {
        String str;
        Integer num;
        Integer num2;
        Boolean boolValueOf;
        Boolean bool;
        Boolean bool2;
        Integer num3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1283936863")) {
            return (k) iSurgeon.surgeon$dispatch("-1283936863", new Object[]{this, summaryStyle});
        }
        if (summaryStyle == null || (str = summaryStyle.color) == null) {
            str = CssStyle.DEFAULT_TEXT_COLOR;
        } else {
            if (!b.matches(str)) {
                str = null;
            }
            if (str == null) {
                str = CssStyle.DEFAULT_TEXT_COLOR;
            }
        }
        String str2 = str;
        if (summaryStyle == null || (num3 = summaryStyle.fontSize) == null) {
            num = 12;
        } else {
            num = num3.intValue() > 0 ? num3 : null;
            if (num == null) {
                num = 12;
            }
        }
        int iIntValue = num.intValue();
        if (summaryStyle == null || (boolValueOf = summaryStyle.bold) == null) {
            if (summaryStyle == null || (num2 = summaryStyle.fontWeight) == null) {
                num2 = 0;
            }
            boolValueOf = Boolean.valueOf(num2.intValue() >= 700);
        }
        boolean zBooleanValue = boolValueOf.booleanValue();
        if (summaryStyle == null || (bool = summaryStyle.strikethrough) == null) {
            bool = Boolean.FALSE;
        }
        boolean zBooleanValue2 = bool.booleanValue();
        if (summaryStyle == null || (bool2 = summaryStyle.useRichText) == null) {
            bool2 = Boolean.FALSE;
        }
        return new k(str2, iIntValue, zBooleanValue, zBooleanValue2, bool2.booleanValue());
    }
}
