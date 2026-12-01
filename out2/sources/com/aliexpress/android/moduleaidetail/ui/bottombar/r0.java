package com.aliexpress.android.moduleaidetail.ui.bottombar;

import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.viewmodel.bottombar.BuyNowExecutor;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.service.config.IAppConfig;
import com.aliexpress.service.nav.Nav;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class r0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final FragmentActivity a;

    @NotNull
    public final BuyNowExecutor b;

    public r0(@Nullable FragmentActivity fragmentActivity, @NotNull BuyNowExecutor buyNowExecutor) {
        kotlin.jvm.internal.i.f(buyNowExecutor, "buyNowExecutor");
        this.a = fragmentActivity;
        this.b = buyNowExecutor;
    }

    public static void a(r0 r0Var, String str) {
        FragmentActivity fragmentActivity;
        IAppConfig iAppConfigA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1477765366")) {
            iSurgeon.surgeon$dispatch("1477765366", new Object[]{r0Var, str});
            return;
        }
        kotlin.jvm.internal.i.f(r0Var, "this$0");
        if (str == null || (fragmentActivity = r0Var.a) == null) {
            return;
        }
        y51.c cVarB = y51.c.b();
        if (cVarB != null && (iAppConfigA = cVarB.a()) != null) {
            iAppConfigA.isDebug();
        }
        Nav.d(fragmentActivity).z(str);
    }

    public final void b(@NotNull String str, @NotNull String str2) {
        IAppConfig iAppConfigA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "27052488")) {
            iSurgeon.surgeon$dispatch("27052488", new Object[]{this, str, str2});
            return;
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        kotlin.jvm.internal.i.f(str2, "fragmentHashCode");
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity != null && kotlin.text.w.u(str, "aliexpress://order/orderConfirm?", false)) {
            y51.c cVarB = y51.c.b();
            if (cVarB != null && (iAppConfigA = cVarB.a()) != null) {
                iAppConfigA.isDebug();
            }
            Nav.d(fragmentActivity).z(kotlin.text.t.p(str, "aliexpress://order/orderConfirm?", "aecmd://placeorder/semi-display/preload?RANDOM_CODE=" + str2 + '&'));
        }
    }

    public final void c(@NotNull androidx.lifecycle.x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1703273436")) {
            iSurgeon.surgeon$dispatch("-1703273436", new Object[]{this, xVar});
        } else {
            this.b.i().f(xVar, new com.alibaba.global.verifysdk.card.f(this, 2));
        }
    }
}
