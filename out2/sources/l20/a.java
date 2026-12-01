package l20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.downgrade.rule.BusinessRule;
import com.aliexpress.android.downgrade.rule.DefaultRule;
import com.aliexpress.android.downgrade.strategy.DowngradeStrategy;
import com.aliexpress.android.downgrade.util.AppStatesUtils;
import com.aliexpress.android.downgrade.util.FilterHelper;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final a a = new a();

    @NotNull
    public final DowngradeStrategy a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2110425898")) {
            return (DowngradeStrategy) iSurgeon.surgeon$dispatch("2110425898", new Object[]{this});
        }
        int iG = AppStatesUtils.f.a().g();
        DowngradeStrategy.a aVar = new DowngradeStrategy.a();
        aVar.g(CyPrCtPickerV2ResultParams.TYPE_NORMAL);
        if (iG == 0) {
            aVar.h(CyPrCtPickerV2ResultParams.TYPE_NORMAL);
        } else if (iG == 1) {
            aVar.h("partDegrade");
        } else if (iG != 2) {
            aVar.h(CyPrCtPickerV2ResultParams.TYPE_NORMAL);
        } else {
            aVar.h("degrade");
        }
        return aVar.a();
    }

    @Nullable
    public final DowngradeStrategy b(@Nullable DefaultRule defaultRule, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1455394569") ? (DowngradeStrategy) iSurgeon.surgeon$dispatch("-1455394569", new Object[]{this, defaultRule, str}) : FilterHelper.a.e(defaultRule, str);
    }

    @NotNull
    public final DowngradeStrategy c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1853832853") ? (DowngradeStrategy) iSurgeon.surgeon$dispatch("1853832853", new Object[]{this}) : new DowngradeStrategy.a().g(CyPrCtPickerV2ResultParams.TYPE_NORMAL).h(CyPrCtPickerV2ResultParams.TYPE_NORMAL).a();
    }

    @Nullable
    public final DowngradeStrategy d(@Nullable BusinessRule businessRule, @Nullable DefaultRule defaultRule) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1262894825") ? (DowngradeStrategy) iSurgeon.surgeon$dispatch("-1262894825", new Object[]{this, businessRule, defaultRule}) : FilterHelper.a.h(businessRule, defaultRule);
    }
}
