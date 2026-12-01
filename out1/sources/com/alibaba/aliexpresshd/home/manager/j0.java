package com.alibaba.aliexpresshd.home.manager;

import android.annotation.SuppressLint;
import android.view.MenuItem;
import com.airbnb.lottie.LottieDrawable;
import com.alibaba.aliexpresshd.home.manager.lottie.LottieMenuManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.global.arch.material.enhanced.bottomnavigation.BottomNavigationView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"RestrictedApi"})
public final class j0 extends h0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public com.alibaba.aliexpresshd.home.manager.lottie.d T;

    @Override // com.alibaba.aliexpresshd.home.manager.h0, com.alibaba.aliexpresshd.home.manager.d0
    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1891497890")) {
            iSurgeon.surgeon$dispatch("-1891497890", new Object[]{this});
            return;
        }
        BottomNavigationView bottomNavigationViewW = w();
        if (bottomNavigationViewW != null) {
            bottomNavigationViewW.setLabelVisibilityMode(1);
        }
        if (L()) {
            return;
        }
        DefaultBottomBarDecorator.I.b(2131623936, w());
        S(2131623936);
    }

    @Override // com.alibaba.aliexpresshd.home.manager.h0, com.alibaba.aliexpresshd.home.manager.DefaultBottomBarDecorator, com.alibaba.aliexpresshd.home.manager.d0
    public final void e(int i10, @NotNull MenuItem menuItem) {
        LottieMenuManager lottieMenuManagerU;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "164900521")) {
            iSurgeon.surgeon$dispatch("164900521", new Object[]{this, menuItem, Integer.valueOf(i10)});
            return;
        }
        kotlin.jvm.internal.i.f(menuItem, "item");
        M();
        if (u() == null) {
            t0(menuItem.getItemId(), i10);
            return;
        }
        if (menuItem.getIcon() instanceof LottieDrawable) {
            LottieMenuManager lottieMenuManagerU2 = u();
            if (lottieMenuManagerU2 == null) {
                return;
            }
            lottieMenuManagerU2.a(menuItem);
            return;
        }
        if (menuItem.getItemId() != 2131365183 || (lottieMenuManagerU = u()) == null) {
            return;
        }
        lottieMenuManagerU.e(menuItem);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x008b  */
    @Override // com.alibaba.aliexpresshd.home.manager.DefaultBottomBarDecorator, com.alibaba.aliexpresshd.home.manager.d0
    public final void g() {
        BottomNavigationView bottomNavigationViewW;
        LottieMenuManager lottieMenuManager;
        LottieMenuManager lottieMenuManagerU;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-836325589")) {
            iSurgeon.surgeon$dispatch("-836325589", new Object[]{this});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TabBarDecoratorDelegate.f8187n.b()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-852033681")) {
                lottieMenuManagerU = (LottieMenuManager) iSurgeon2.surgeon$dispatch("-852033681", new Object[]{this});
            } else {
                com.alibaba.aliexpresshd.home.manager.lottie.d.b eVar = com.aliexpress.service.utils.a.p(com.aidc.immortal.a.f6247a) ? new com.alibaba.aliexpresshd.home.manager.lottie.e() : new com.alibaba.aliexpresshd.home.manager.lottie.f();
                com.alibaba.aliexpresshd.home.manager.lottie.d dVar = new com.alibaba.aliexpresshd.home.manager.lottie.d();
                dVar.f8253a = eVar;
                this.T = dVar;
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-683284321")) {
                    lottieMenuManager = (LottieMenuManager) iSurgeon3.surgeon$dispatch("-683284321", new Object[]{this, dVar});
                } else if (w() == null || this.T == null) {
                    lottieMenuManager = null;
                } else {
                    BottomNavigationView bottomNavigationViewW2 = w();
                    kotlin.jvm.internal.i.c(bottomNavigationViewW2);
                    com.alibaba.aliexpresshd.home.manager.lottie.d dVar2 = this.T;
                    kotlin.jvm.internal.i.c(dVar2);
                    lottieMenuManager = new LottieMenuManager(bottomNavigationViewW2, dVar2);
                    if (!lottieMenuManager.c()) {
                        lottieMenuManager = null;
                    }
                }
                d0(lottieMenuManager);
                lottieMenuManagerU = u();
            }
            d0(lottieMenuManagerU);
        }
        o40.h hVar = o40.h.a;
        String strC0 = o40.j.a.c0();
        if (hVar.c()) {
            StringBuilder sbB = android.taobao.windvane.extra.uc.v.b(strC0, ": ");
            sbB.append(kotlin.jvm.internal.i.l(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), "lifecycle--AsyncInflater initLottieMenu cost "));
            System.out.println((Object) sbB.toString());
            if (hVar.d()) {
                hVar.a().add(kotlin.jvm.internal.i.l(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), "lifecycle--AsyncInflater initLottieMenu cost "));
            }
        }
        if (u() != null || (bottomNavigationViewW = w()) == null) {
            return;
        }
        bottomNavigationViewW.reCreateMenu(2131623936);
    }
}
