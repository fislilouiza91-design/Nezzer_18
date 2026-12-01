package hd1;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.felin.core.common.ContentLoadingFrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.widget.AliExpressWalletActionBar;
import com.aliexpress.w.library.widget.CommonError;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final AliExpressWalletActionBar b;

    @NonNull
    public final ContentLoadingFrameLayout c;

    @NonNull
    public final CommonError d;

    @NonNull
    public final TabLayout e;

    @NonNull
    public final ViewPager f;

    public o(@NonNull ConstraintLayout constraintLayout, @NonNull AliExpressWalletActionBar aliExpressWalletActionBar, @NonNull ContentLoadingFrameLayout contentLoadingFrameLayout, @NonNull CommonError commonError, @NonNull TabLayout tabLayout, @NonNull ViewPager viewPager) {
        this.a = constraintLayout;
        this.b = aliExpressWalletActionBar;
        this.c = contentLoadingFrameLayout;
        this.d = commonError;
        this.e = tabLayout;
        this.f = viewPager;
    }

    @NonNull
    public static o a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "584452825")) {
            return (o) iSurgeon.surgeon$dispatch("584452825", new Object[]{view});
        }
        int i = 2131361908;
        AliExpressWalletActionBar aliExpressWalletActionBar = (AliExpressWalletActionBar) view.findViewById(2131361908);
        if (aliExpressWalletActionBar != null) {
            i = 2131364734;
            ContentLoadingFrameLayout contentLoadingFrameLayoutFindViewById = view.findViewById(2131364734);
            if (contentLoadingFrameLayoutFindViewById != null) {
                i = 2131364768;
                CommonError commonError = (CommonError) view.findViewById(2131364768);
                if (commonError != null) {
                    i = 2131366665;
                    TabLayout tabLayout = (TabLayout) view.findViewById(2131366665);
                    if (tabLayout != null) {
                        i = 2131368405;
                        ViewPager viewPagerFindViewById = view.findViewById(2131368405);
                        if (viewPagerFindViewById != null) {
                            return new o((ConstraintLayout) view, aliExpressWalletActionBar, contentLoadingFrameLayoutFindViewById, commonError, tabLayout, viewPagerFindViewById);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public final ConstraintLayout b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2100191259") ? (ConstraintLayout) iSurgeon.surgeon$dispatch("-2100191259", new Object[]{this}) : this.a;
    }
}
