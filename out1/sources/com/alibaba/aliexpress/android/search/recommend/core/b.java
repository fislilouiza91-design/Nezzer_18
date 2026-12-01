package com.alibaba.aliexpress.android.search.recommend.core;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.aliexpress.android.search.recommend.net.RcmdRequester$hasComplianceCell$1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.android.aesearch.srp.module.shoppingcartfloating.ShoppingCartFloatingButtonView;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.module.placeorder.biz.ui.AHEPageDialogFragment;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends ia.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final RcmdRequester$hasComplianceCell$1 N;

    @Nullable
    public final RecommendDAICacheHelper O;

    @NotNull
    public final Handler P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull String str, @NotNull RcmdRequester$hasComplianceCell$1 rcmdRequester$hasComplianceCell$1, @NotNull l8.a aVar) {
        super(str);
        kotlin.jvm.internal.i.f(aVar, "searchAdapter");
        this.N = rcmdRequester$hasComplianceCell$1;
        this.P = new Handler(Looper.getMainLooper());
        this.O = new RecommendDAICacheHelper(str, aVar);
    }

    public static void q0(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-37799487")) {
            iSurgeon.surgeon$dispatch("-37799487", new Object[]{bVar});
            return;
        }
        kotlin.jvm.internal.i.f(bVar, "this$0");
        boolean z10 = bVar.f17253d;
        RecommendDAICacheHelper recommendDAICacheHelper = bVar.O;
        if (z10) {
            if (recommendDAICacheHelper != null) {
                recommendDAICacheHelper.clear();
            }
        } else {
            if (recommendDAICacheHelper == null || bVar.o() == null) {
                return;
            }
            ia.d dVarY = bVar.o();
            recommendDAICacheHelper.reset(dVarY != null ? dVarY.getCells() : null);
        }
    }

    @Override // ia.c
    public final void T(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1864993531")) {
            iSurgeon.surgeon$dispatch("1864993531", new Object[]{this, "originalUrl", str2});
            return;
        }
        super.T("originalUrl", str2);
        RecommendDAICacheHelper recommendDAICacheHelper = this.O;
        if (recommendDAICacheHelper == null || str2 == null || str2.length() == 0) {
            return;
        }
        recommendDAICacheHelper.addExtraParam("originalUrl", str2);
    }

    @Override // ia.c
    public final void U(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-684662241")) {
            iSurgeon.surgeon$dispatch("-684662241", new Object[]{this, str, str2});
            return;
        }
        super.U(str, str2);
        RecommendDAICacheHelper recommendDAICacheHelper = this.O;
        if (recommendDAICacheHelper == null || str == null || str.length() == 0 || str2 == null || str2.length() == 0 || recommendDAICacheHelper == null) {
            return;
        }
        recommendDAICacheHelper.addTppParam(str, str2);
    }

    @Override // ia.c, y9.b
    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "685876980")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("685876980", new Object[]{this})).booleanValue();
        }
        if (kotlin.jvm.internal.i.a(invoke(), Boolean.TRUE)) {
            return false;
        }
        return super.f();
    }

    @Nullable
    public final Collection<w9.a> r0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1674945453")) {
            return (Collection) iSurgeon.surgeon$dispatch("1674945453", new Object[]{this});
        }
        RecommendDAICacheHelper recommendDAICacheHelper = this.O;
        if (recommendDAICacheHelper == null || recommendDAICacheHelper == null) {
            return null;
        }
        return recommendDAICacheHelper.getCacheCells();
    }

    public final void s0(@NotNull LinkedList linkedList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "418058931")) {
            iSurgeon.surgeon$dispatch("418058931", new Object[]{this, linkedList});
            return;
        }
        RecommendDAICacheHelper recommendDAICacheHelper = this.O;
        if (recommendDAICacheHelper != null) {
            recommendDAICacheHelper.mergeCell(linkedList);
        }
    }

    public final void t0(@NotNull w9.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "641049967")) {
            iSurgeon.surgeon$dispatch("641049967", new Object[]{this, aVar});
            return;
        }
        RecommendDAICacheHelper recommendDAICacheHelper = this.O;
        if (recommendDAICacheHelper != null) {
            recommendDAICacheHelper.removeCell(aVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0080  */
    public final void u0(@Nullable ANCContainerView aNCContainerView) {
        du.b bVarA;
        HashMap<String, String> mapB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "14846047")) {
            iSurgeon.surgeon$dispatch("14846047", new Object[]{this, aNCContainerView});
            return;
        }
        RecommendDAICacheHelper recommendDAICacheHelper = this.O;
        if (recommendDAICacheHelper == null || d0() == null || o() == null || (bVarA = du.c.b.a()) == null || !bVarA.isMNNEnable() || !bVarA.isDaiEnable()) {
            return;
        }
        if (o().j()) {
            mapB = null;
        } else if (o().b().size() > 0) {
            mapB = o().b();
        } else if (d0() == null || d0().b().size() <= 0) {
            mapB = null;
        } else {
            mapB = d0().b();
        }
        HashMap<String, String> map = mapB;
        if (recommendDAICacheHelper != null) {
            recommendDAICacheHelper.start(map, t().getCurrentPage(), this.f14016w, this.f14017x, aNCContainerView, d0().getCells());
        }
    }

    @Override // y9.b
    public final void z() {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "329104881")) {
            iSurgeon.surgeon$dispatch("329104881", new Object[]{this});
        } else {
            super.z();
            this.P.post(new Runnable() { // from class: com.alibaba.aliexpress.android.search.recommend.core.a
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i10) {
                        case 0:
                            b.q0((b) this);
                            break;
                        case 1:
                            com.aliexpress.adc.monitor.i.a((String) this);
                            break;
                        case 2:
                            ShoppingCartFloatingButtonView.a((ShoppingCartFloatingButtonView) this);
                            break;
                        case 3:
                            KRHomeFragmentV5.H2((KRHomeFragmentV5) this);
                            break;
                        default:
                            AHEPageDialogFragment.F2((AHEPageDialogFragment) this);
                            break;
                    }
                }
            });
        }
    }
}
