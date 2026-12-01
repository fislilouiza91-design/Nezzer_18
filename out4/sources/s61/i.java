package s61;

import android.widget.RelativeLayout;
import com.ahe.android.hybridengine.AHERootView;
import com.alibaba.sky.auth.user.pojo.LoginConfigs;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.SkyLoginRegisterGuideFragmentV3;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i implements n61.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyLoginRegisterGuideFragmentV3 a;
    public final /* synthetic */ LoginConfigs b;

    public i(SkyLoginRegisterGuideFragmentV3 skyLoginRegisterGuideFragmentV3, LoginConfigs loginConfigs) {
        this.a = skyLoginRegisterGuideFragmentV3;
        this.b = loginConfigs;
    }

    public static void d(AHERootView aHERootView, SkyLoginRegisterGuideFragmentV3 skyLoginRegisterGuideFragmentV3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1838221071")) {
            iSurgeon.surgeon$dispatch("-1838221071", new Object[]{aHERootView, skyLoginRegisterGuideFragmentV3});
            return;
        }
        kotlin.jvm.internal.i.f(skyLoginRegisterGuideFragmentV3, "this$0");
        if (aHERootView != null) {
            RelativeLayout relativeLayout = skyLoginRegisterGuideFragmentV3.K;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            RelativeLayout relativeLayout2 = skyLoginRegisterGuideFragmentV3.K;
            if (relativeLayout2 != null) {
                relativeLayout2.addView(aHERootView);
            }
            com.aliexpress.sky.user.manager.i.a.c().F(aHERootView);
        }
    }

    @Override // n61.c
    public final void a(@Nullable AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2106059861")) {
            iSurgeon.surgeon$dispatch("-2106059861", new Object[]{this, aHERootView});
            return;
        }
        SkyLoginRegisterGuideFragmentV3 skyLoginRegisterGuideFragmentV3 = this.a;
        if (skyLoginRegisterGuideFragmentV3.isAdded() && skyLoginRegisterGuideFragmentV3.isAlive()) {
            skyLoginRegisterGuideFragmentV3.a.post(new com.alibaba.aliexpresshd.home.manager.q(aHERootView, skyLoginRegisterGuideFragmentV3, 4));
        }
    }

    @Override // n61.c
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "927203642")) {
            iSurgeon.surgeon$dispatch("927203642", new Object[]{this});
        } else {
            this.a.i3(this.b);
        }
    }

    @Override // n61.c
    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-437965219")) {
            iSurgeon.surgeon$dispatch("-437965219", new Object[]{this});
        } else {
            this.a.i3(this.b);
        }
    }
}
