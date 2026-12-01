package na0;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.module.service.IAdcService;
import com.aliexpress.channel.hybrid.model.HybridPageData;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.module.base.BaseChannelGopPresenter;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends ma0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public Fragment d;
    public ViewGroup e;
    public oa0.a f;

    public static final class a<T> implements f0<HybridPageData> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void onChanged(Object obj) {
            HybridPageData hybridPageData = (HybridPageData) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "463531978")) {
                iSurgeon.surgeon$dispatch("463531978", new Object[]{this, hybridPageData});
                return;
            }
            try {
                c.this.k(hybridPageData);
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
    }

    @Override // ma0.a
    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1207895366") ? (String) iSurgeon.surgeon$dispatch("-1207895366", new Object[]{this}) : "hybridPage";
    }

    @Override // ma0.a
    public final void f(@NotNull ViewGroup viewGroup) {
        Object obj;
        e0<HybridPageData> e0VarW;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-939243897")) {
            iSurgeon.surgeon$dispatch("-939243897", new Object[]{this, viewGroup});
            return;
        }
        super.f(viewGroup);
        BaseChannelGopPresenter baseChannelGopPresenterC = c();
        l lVar = null;
        if (!(baseChannelGopPresenterC instanceof oa0.a)) {
            baseChannelGopPresenterC = null;
        }
        this.f = (oa0.a) baseChannelGopPresenterC;
        AEBasicFragment aEBasicFragmentA = a();
        try {
            oa0.a aVar = this.f;
            if (aVar != null && (e0VarW = aVar.w()) != null) {
                e0VarW.f(aEBasicFragmentA, new a());
                lVar = l.a;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        Bundle arguments = a().getArguments();
        if (arguments != null) {
            try {
                String string = arguments.getString("adcUrl");
                boolean zA = i.a(arguments.getString("isFromCache"), "true");
                if (string != null && !TextUtils.isEmpty(string)) {
                    k(new HybridPageData(string, zA));
                }
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th2) {
                obj = Result.constructor-impl(g.a(th2));
            }
            Result.box-impl(obj);
        }
    }

    @Override // ma0.a
    public final void g(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1193829154")) {
            iSurgeon.surgeon$dispatch("1193829154", new Object[]{this, viewGroup});
        } else {
            super.g(viewGroup);
            this.e = (ViewGroup) viewGroup.findViewById(2131363831);
        }
    }

    @Override // ma0.a
    public final void i(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-499854088")) {
            iSurgeon.surgeon$dispatch("-499854088", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        super.i(z);
        Fragment fragment = this.d;
        if (fragment != null) {
            fragment.onHiddenChanged(z);
        }
    }

    @Override // ma0.a
    public final void j(@NotNull x0 x0Var, @NotNull lj0.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1702059601")) {
            iSurgeon.surgeon$dispatch("1702059601", new Object[]{this, x0Var, cVar});
        } else {
            i.f(x0Var, "router");
            i.f(cVar, "context");
        }
    }

    @SuppressLint({"CommitTransaction"})
    public final void k(HybridPageData hybridPageData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "364221398")) {
            iSurgeon.surgeon$dispatch("364221398", new Object[]{this, hybridPageData});
            return;
        }
        ViewGroup viewGroup = this.e;
        if (hybridPageData == null || viewGroup == null) {
            return;
        }
        FragmentManager childFragmentManager = a().getChildFragmentManager();
        i.e(childFragmentManager, "fragment.childFragmentManager");
        Fragment fragmentB = this.d;
        if (fragmentB == null) {
            fragmentB = childFragmentManager.B("hybridPage");
        }
        if (fragmentB == null) {
            Fragment fragmentL = l(hybridPageData);
            androidx.fragment.app.b bVar = new androidx.fragment.app.b(childFragmentManager);
            bVar.j(viewGroup.getId(), fragmentL, "hybridPage");
            bVar.q();
            this.d = fragmentL;
            return;
        }
        if (hybridPageData.isSameUrl(((IAdcService) com.alibaba.droid.ripper.c.getServiceInstance(IAdcService.class)).getCurrentUrl(fragmentB))) {
            ((IAdcService) com.alibaba.droid.ripper.c.getServiceInstance(IAdcService.class)).reload(a());
            return;
        }
        Fragment fragmentL2 = l(hybridPageData);
        androidx.fragment.app.b bVar2 = new androidx.fragment.app.b(childFragmentManager);
        bVar2.i(fragmentB);
        bVar2.j(viewGroup.getId(), fragmentL2, "hybridPage");
        bVar2.q();
        this.d = fragmentL2;
    }

    public final Fragment l(HybridPageData hybridPageData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "251243867")) {
            return (Fragment) iSurgeon.surgeon$dispatch("251243867", new Object[]{this, hybridPageData});
        }
        Fragment fragment = ((IAdcService) com.alibaba.droid.ripper.c.getServiceInstance(IAdcService.class)).getFragment(hybridPageData.getUrl(), android.taobao.windvane.jsbridge.api.b.b("tabName", "tab", "sceneType", "embed"));
        fragment.setUserVisibleHint(true);
        return fragment;
    }
}
