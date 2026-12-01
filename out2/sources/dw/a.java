package dw;

import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.p;
import com.alibaba.droid.ripper.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.base.BaseHomeModule;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiFacadeService;
import com.aliexpress.android.globalhouyiadapter.service.pojo.GlobalHouyiMainPageViewModel;
import com.aliexpress.android.moduleaidetail.ui.bottombar.g;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.service.utils.x;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends BaseHomeModule {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void q(AEBasicFragment aEBasicFragment, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-873788730")) {
            iSurgeon.surgeon$dispatch("-873788730", new Object[]{aEBasicFragment, str});
        } else if (x.a(str, "Home")) {
            ((IGlobalHouyiFacadeService) c.getServiceInstance(IGlobalHouyiFacadeService.class)).showPop(aEBasicFragment, null, aEBasicFragment.getFragmentName(), false);
        }
    }

    @Override // com.aliexpress.android.aehome.modules.base.BaseHomeModule
    public final void g(@NotNull com.aliexpress.android.aehome.modules.base.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "139668216")) {
            iSurgeon.surgeon$dispatch("139668216", new Object[]{this, cVar});
            return;
        }
        i.f(cVar, "context");
        AEBasicFragment aEBasicFragmentD = cVar.d();
        FragmentActivity activity = aEBasicFragmentD.getActivity();
        if (activity == null) {
            return;
        }
        ((GlobalHouyiMainPageViewModel) p.a(activity, GlobalHouyiMainPageViewModel.class)).getTabName().f(aEBasicFragmentD, new g(aEBasicFragmentD, 3));
    }
}
