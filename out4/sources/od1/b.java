package od1;

import androidx.viewpager.widget.ViewPager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.bonus.bean.BonusListDTO;
import com.aliexpress.w.library.page.bonus.bean.BonusType;
import com.aliexpress.w.library.page.bonus.fragment.BonusContainerFragment;
import kotlin.jvm.internal.i;
import sd1.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements ViewPager.h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ BonusContainerFragment a;
    public final /* synthetic */ BonusListDTO b;

    public b(BonusContainerFragment bonusContainerFragment, BonusListDTO bonusListDTO) {
        this.a = bonusContainerFragment;
        this.b = bonusListDTO;
    }

    public final void onPageScrollStateChanged(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-962417788")) {
            iSurgeon.surgeon$dispatch("-962417788", new Object[]{this, Integer.valueOf(i)});
        }
    }

    public final void onPageScrolled(int i, float f, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "179239971")) {
            iSurgeon.surgeon$dispatch("179239971", new Object[]{this, Integer.valueOf(i), Float.valueOf(f), Integer.valueOf(i2)});
        }
    }

    public final void onPageSelected(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "674652111")) {
            iSurgeon.surgeon$dispatch("674652111", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        BonusContainerFragment bonusContainerFragment = this.a;
        d dVar = bonusContainerFragment.e;
        if (dVar != null) {
            dVar.O0().j(new md1.a((BonusType) bonusContainerFragment.c.get(i), this.b));
        } else {
            i.o("mViewModel");
            throw null;
        }
    }
}
