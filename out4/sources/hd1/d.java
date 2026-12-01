package hd1;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.widget.AliExpressWalletActionBar;
import com.aliexpress.w.library.widget.BonusAndCardTooBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final AliExpressWalletActionBar b;

    @NonNull
    public final BonusAndCardTooBar c;

    @NonNull
    public final ViewPager d;

    public d(@NonNull ConstraintLayout constraintLayout, @NonNull AliExpressWalletActionBar aliExpressWalletActionBar, @NonNull BonusAndCardTooBar bonusAndCardTooBar, @NonNull ViewPager viewPager) {
        this.a = constraintLayout;
        this.b = aliExpressWalletActionBar;
        this.c = bonusAndCardTooBar;
        this.d = viewPager;
    }

    @NonNull
    public static d b(@NonNull LayoutInflater layoutInflater) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "90081411")) {
            return (d) iSurgeon.surgeon$dispatch("90081411", new Object[]{layoutInflater});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "904849888")) {
            return (d) iSurgeon2.surgeon$dispatch("904849888", new Object[]{layoutInflater, null, Boolean.FALSE});
        }
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(2131560030, (ViewGroup) null, false);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "439507705")) {
            return (d) iSurgeon3.surgeon$dispatch("439507705", new Object[]{constraintLayoutInflate});
        }
        int i = 2131361908;
        AliExpressWalletActionBar aliExpressWalletActionBar = (AliExpressWalletActionBar) constraintLayoutInflate.findViewById(2131361908);
        if (aliExpressWalletActionBar != null) {
            ConstraintLayout constraintLayout = constraintLayoutInflate;
            BonusAndCardTooBar bonusAndCardTooBar = (BonusAndCardTooBar) constraintLayoutInflate.findViewById(2131368294);
            if (bonusAndCardTooBar != null) {
                ViewPager viewPagerFindViewById = constraintLayoutInflate.findViewById(2131368404);
                if (viewPagerFindViewById != null) {
                    return new d(constraintLayout, aliExpressWalletActionBar, bonusAndCardTooBar, viewPagerFindViewById);
                }
                i = 2131368404;
            } else {
                i = 2131368294;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @NonNull
    public final ConstraintLayout a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-310092858") ? (ConstraintLayout) iSurgeon.surgeon$dispatch("-310092858", new Object[]{this}) : this.a;
    }
}
