package bw;

import androidx.p004lifecycle.Lifecycle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.base.BaseHomeModule;
import com.aliexpress.android.aehome.modules.base.c;
import com.aliexpress.android.aehome.modules.gdpr.viewmodel.GdprViewModel;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.module.push.service.IEdmService;
import com.aliexpress.service.utils.l;
import com.taobao.android.abilitykit.ability.LoadingAbility;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import vg0.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends BaseHomeModule {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public GdprViewModel f6159c;

    public static void q(Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1006410880")) {
            iSurgeon.surgeon$dispatch("1006410880", new Object[]{bool});
        } else {
            i.a(bool, Boolean.TRUE);
        }
    }

    @Override // com.aliexpress.android.aehome.modules.base.BaseHomeModule
    public final void g(@NotNull c context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1320981396")) {
            iSurgeon.surgeon$dispatch("1320981396", new Object[]{this, context});
            return;
        }
        i.f(context, "context");
        Map<String, String> mapB = zg0.a.b("show_gdpr_dlg");
        if (mapB != null) {
            l.a("linlangTest OrangeConfigMap = ", mapB.toString(), new Object[0]);
            String str = mapB.get(LoadingAbility.API_SHOW);
            if (str != null && i.a(str.toString(), "false")) {
                return;
            }
        }
        AEBasicFragment aEBasicFragmentD = context.d();
        this.f6159c = new GdprViewModel(new aw.a());
        Lifecycle lifecycle = aEBasicFragmentD.getLifecycle();
        GdprViewModel gdprViewModel = this.f6159c;
        if (gdprViewModel == null) {
            i.o("gdprViewModel");
            throw null;
        }
        lifecycle.a(gdprViewModel);
        GdprViewModel gdprViewModel2 = this.f6159c;
        if (gdprViewModel2 == null) {
            i.o("gdprViewModel");
            throw null;
        }
        gdprViewModel2.a().f(aEBasicFragmentD, new a());
        IEdmService iEdmService = (IEdmService) com.alibaba.droid.ripper.c.getServiceInstance(IEdmService.class);
        if (iEdmService != null) {
            if (j61.a.b().k()) {
                iEdmService.isNeedShowHomePageEdmDialog(aEBasicFragmentD.getFragmentManager());
            } else {
                iEdmService.getEdmRegisterText();
            }
        }
    }

    @Override // com.aliexpress.android.aehome.modules.base.BaseHomeModule
    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-357280507")) {
            iSurgeon.surgeon$dispatch("-357280507", new Object[]{this});
        } else {
            d.i().a();
        }
    }
}
