package ma0;

import android.view.ViewGroup;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.module.base.BaseChannelGopPresenter;
import kotlin.jvm.internal.i;
import lj0.c;
import org.jetbrains.annotations.NotNull;
import qj0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public b a;
    public BaseChannelGopPresenter b;
    public AEBasicFragment c;

    @NotNull
    public final AEBasicFragment a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1125406872")) {
            return (AEBasicFragment) iSurgeon.surgeon$dispatch("-1125406872", new Object[]{this});
        }
        AEBasicFragment aEBasicFragment = this.c;
        if (aEBasicFragment != null) {
            return aEBasicFragment;
        }
        i.o("fragment");
        throw null;
    }

    @NotNull
    public abstract String b();

    @NotNull
    public final BaseChannelGopPresenter c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-493879234")) {
            return (BaseChannelGopPresenter) iSurgeon.surgeon$dispatch("-493879234", new Object[]{this});
        }
        BaseChannelGopPresenter baseChannelGopPresenter = this.b;
        if (baseChannelGopPresenter != null) {
            return baseChannelGopPresenter;
        }
        i.o("presenter");
        throw null;
    }

    @NotNull
    public final b d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-428143944")) {
            return (b) iSurgeon.surgeon$dispatch("-428143944", new Object[]{this});
        }
        b bVar = this.a;
        if (bVar != null) {
            return bVar;
        }
        i.o("viewModel");
        throw null;
    }

    public final void e(@NotNull BaseChannelGopPresenter baseChannelGopPresenter, @NotNull AEBasicFragment aEBasicFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1726455875")) {
            iSurgeon.surgeon$dispatch("-1726455875", new Object[]{this, baseChannelGopPresenter, aEBasicFragment});
            return;
        }
        i.f(baseChannelGopPresenter, "presenter");
        i.f(aEBasicFragment, "fragment");
        this.a = baseChannelGopPresenter.g();
        this.b = baseChannelGopPresenter;
        this.c = aEBasicFragment;
    }

    public void f(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1159987339")) {
            iSurgeon.surgeon$dispatch("-1159987339", new Object[]{this, viewGroup});
        } else {
            g(viewGroup);
        }
    }

    public void g(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "612234512")) {
            iSurgeon.surgeon$dispatch("612234512", new Object[]{this, viewGroup});
        }
    }

    public void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1660370078")) {
            iSurgeon.surgeon$dispatch("1660370078", new Object[]{this});
        }
    }

    public void i(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1605883418")) {
            iSurgeon.surgeon$dispatch("-1605883418", new Object[]{this, Boolean.valueOf(z)});
        }
    }

    public abstract void j(@NotNull x0 x0Var, @NotNull c cVar);
}
