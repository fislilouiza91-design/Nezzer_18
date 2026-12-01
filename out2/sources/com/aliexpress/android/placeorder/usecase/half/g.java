package com.aliexpress.android.placeorder.usecase.half;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.half.SemiSummaryData;
import kotlin.NoWhenBranchMatchedException;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SummaryArrowSlot.values().length];
            iArr[SummaryArrowSlot.VISIBLE.ordinal()] = 1;
            iArr[SummaryArrowSlot.PLACEHOLDER.ordinal()] = 2;
            int[] iArr2 = new int[PromoApplyResult.values().length];
            iArr2[PromoApplyResult.FAIL_WITH_TIP.ordinal()] = 1;
            iArr2[PromoApplyResult.SUCCESS.ordinal()] = 2;
            iArr2[PromoApplyResult.IGNORED.ordinal()] = 3;
            a = iArr2;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final SummaryRefreshScope a(@NotNull PromoApplyResult promoApplyResult) throws NoWhenBranchMatchedException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1983455794")) {
            return (SummaryRefreshScope) iSurgeon.surgeon$dispatch("1983455794", new Object[]{promoApplyResult});
        }
        int i = a.a[promoApplyResult.ordinal()];
        if (i == 1) {
            return SummaryRefreshScope.PROMO_ONLY;
        }
        if (i == 2 || i == 3) {
            return SummaryRefreshScope.FULL_RENDER;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final float b(@Nullable SemiSummaryData.EdgeInset edgeInset) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1540912682")) {
            return ((Float) iSurgeon.surgeon$dispatch("1540912682", new Object[]{edgeInset})).floatValue();
        }
        Float f = edgeInset != null ? edgeInset.bottom : null;
        if (f == null) {
            return 8.0f;
        }
        return f.floatValue();
    }

    public static final float c(@Nullable SemiSummaryData.EdgeInset edgeInset) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "917898308")) {
            return ((Float) iSurgeon.surgeon$dispatch("917898308", new Object[]{edgeInset})).floatValue();
        }
        Float f = edgeInset != null ? edgeInset.top : null;
        if (f == null) {
            return 8.0f;
        }
        return f.floatValue();
    }

    @NotNull
    public static final SummaryArrowSlot d(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-133785424")) {
            return (SummaryArrowSlot) iSurgeon.surgeon$dispatch("-133785424", new Object[]{Boolean.valueOf(z)});
        }
        return z ? SummaryArrowSlot.VISIBLE : SummaryArrowSlot.PLACEHOLDER;
    }

    @NotNull
    public static final SummaryClickRole e(@Nullable String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-814238665")) {
            return (SummaryClickRole) iSurgeon.surgeon$dispatch("-814238665", new Object[]{Boolean.valueOf(z), str});
        }
        if (z) {
            return SummaryClickRole.FOLD;
        }
        return (str == null || w.E(str)) ? SummaryClickRole.NONE : SummaryClickRole.JUMP;
    }

    @NotNull
    public static final SummaryClickRole f(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1791542348")) {
            return (SummaryClickRole) iSurgeon.surgeon$dispatch("1791542348", new Object[]{str});
        }
        return (str == null || w.E(str)) ? SummaryClickRole.NONE : SummaryClickRole.JUMP;
    }
}
