package z61;

import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.cardview.widget.CardView;
import com.ahe.android.hybridengine.AHERootView;
import com.alibaba.sky.auth.user.pojo.LoginConfigs;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeyCreateAccountFragment;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h implements n61.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyPasskeyCreateAccountFragment a;
    public final /* synthetic */ LoginConfigs b;

    public h(SkyPasskeyCreateAccountFragment skyPasskeyCreateAccountFragment, LoginConfigs loginConfigs) {
        this.a = skyPasskeyCreateAccountFragment;
        this.b = loginConfigs;
    }

    public static void d(AHERootView aHERootView, SkyPasskeyCreateAccountFragment skyPasskeyCreateAccountFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "211943791")) {
            iSurgeon.surgeon$dispatch("211943791", new Object[]{aHERootView, skyPasskeyCreateAccountFragment});
            return;
        }
        kotlin.jvm.internal.i.f(skyPasskeyCreateAccountFragment, "this$0");
        if (aHERootView != null) {
            RelativeLayout relativeLayout = skyPasskeyCreateAccountFragment.w;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            RelativeLayout relativeLayout2 = skyPasskeyCreateAccountFragment.w;
            if (relativeLayout2 != null) {
                relativeLayout2.addView(aHERootView);
            }
            CardView cardView = skyPasskeyCreateAccountFragment.O;
            ViewGroup.LayoutParams layoutParams = cardView != null ? cardView.getLayoutParams() : null;
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                try {
                    if (skyPasskeyCreateAccountFragment.isAdded() && skyPasskeyCreateAccountFragment.isAlive()) {
                        marginLayoutParams.topMargin = -ug0.m.c(com.aidc.immortal.a.a, 20.0f);
                        CardView cardView2 = skyPasskeyCreateAccountFragment.O;
                        if (cardView2 != null) {
                            cardView2.requestLayout();
                        }
                    }
                    return;
                } catch (Exception e) {
                    dm.j.a("initAHEUI", e);
                }
            }
            com.aliexpress.sky.user.manager.i.a.c().F(aHERootView);
        }
    }

    @Override // n61.c
    public final void a(@Nullable final AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1950747988")) {
            iSurgeon.surgeon$dispatch("-1950747988", new Object[]{this, aHERootView});
            return;
        }
        final SkyPasskeyCreateAccountFragment skyPasskeyCreateAccountFragment = this.a;
        if (skyPasskeyCreateAccountFragment.isAdded() && skyPasskeyCreateAccountFragment.isAlive()) {
            skyPasskeyCreateAccountFragment.a.post(new Runnable() { // from class: z61.g
                @Override // java.lang.Runnable
                public final void run() {
                    h.d(aHERootView, skyPasskeyCreateAccountFragment);
                }
            });
        }
    }

    @Override // n61.c
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "731005337")) {
            iSurgeon.surgeon$dispatch("731005337", new Object[]{this});
        } else {
            this.a.h3(this.b);
        }
    }

    @Override // n61.c
    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1968314850")) {
            iSurgeon.surgeon$dispatch("-1968314850", new Object[]{this});
        } else {
            this.a.h3(this.b);
        }
    }
}
