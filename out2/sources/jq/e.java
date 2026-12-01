package jq;

import androidx.fragment.app.Fragment;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.model.PageModel;
import com.aliexpress.adc.ui.base.BaseAdcAppFragment;
import com.aliexpress.adc.ui.model.mvvm.AdcPageViewModel;
import com.aliexpress.adc.utils.y;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public BaseAdcAppFragment a;

    @Nullable
    public PageModel b;

    @Nullable
    public rr.b c;

    @Nullable
    public final Fragment a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-204337091") ? (Fragment) iSurgeon.surgeon$dispatch("-204337091", new Object[]{this}) : this.a;
    }

    @Nullable
    public final PageModel b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-882854721") ? (PageModel) iSurgeon.surgeon$dispatch("-882854721", new Object[]{this}) : this.b;
    }

    @Nullable
    public final rr.b c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "421938808") ? (rr.b) iSurgeon.surgeon$dispatch("421938808", new Object[]{this}) : this.c;
    }

    @Nullable
    public final AdcPageViewModel d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1599302187")) {
            return (AdcPageViewModel) iSurgeon.surgeon$dispatch("-1599302187", new Object[]{this});
        }
        BaseAdcAppFragment baseAdcAppFragment = this.a;
        if (baseAdcAppFragment != null) {
            return (AdcPageViewModel) y.a(baseAdcAppFragment, AdcPageViewModel.class);
        }
        return null;
    }

    public final void e(@Nullable BaseAdcAppFragment baseAdcAppFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-729166307")) {
            iSurgeon.surgeon$dispatch("-729166307", new Object[]{this, baseAdcAppFragment});
        } else {
            this.a = baseAdcAppFragment;
        }
    }

    public final void f(@Nullable PageModel pageModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-479298685")) {
            iSurgeon.surgeon$dispatch("-479298685", new Object[]{this, pageModel});
        } else {
            this.b = pageModel;
        }
    }

    public final void g(@Nullable rr.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1660071474")) {
            iSurgeon.surgeon$dispatch("-1660071474", new Object[]{this, bVar});
        } else {
            this.c = bVar;
        }
    }
}
