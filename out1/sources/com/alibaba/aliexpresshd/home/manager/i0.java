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
public class i0 extends f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public k Z;

    @Nullable
    public LottieMenuManager C0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-34489973")) {
            return (LottieMenuManager) iSurgeon.surgeon$dispatch("-34489973", new Object[]{this});
        }
        if (w() == null) {
            return null;
        }
        BottomNavigationView bottomNavigationViewW = w();
        kotlin.jvm.internal.i.c(bottomNavigationViewW);
        com.alibaba.aliexpresshd.home.manager.lottie.f fVar = new com.alibaba.aliexpresshd.home.manager.lottie.f();
        com.alibaba.aliexpresshd.home.manager.lottie.d dVar = new com.alibaba.aliexpresshd.home.manager.lottie.d();
        dVar.f8253a = fVar;
        LottieMenuManager lottieMenuManager = new LottieMenuManager(bottomNavigationViewW, dVar);
        if (lottieMenuManager.c()) {
            return lottieMenuManager;
        }
        return null;
    }

    @Nullable
    public final k D0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "710958018") ? (k) iSurgeon.surgeon$dispatch("710958018", new Object[]{this}) : this.Z;
    }

    @Override // com.alibaba.aliexpresshd.home.manager.f, com.alibaba.aliexpresshd.home.manager.d0
    public void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2011885446")) {
            iSurgeon.surgeon$dispatch("-2011885446", new Object[]{this});
        } else {
            super.d();
        }
    }

    @Override // com.alibaba.aliexpresshd.home.manager.f, com.alibaba.aliexpresshd.home.manager.DefaultBottomBarDecorator, com.alibaba.aliexpresshd.home.manager.d0
    public void e(int i10, @NotNull MenuItem menuItem) {
        k kVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1544041669")) {
            iSurgeon.surgeon$dispatch("1544041669", new Object[]{this, menuItem, Integer.valueOf(i10)});
            return;
        }
        kotlin.jvm.internal.i.f(menuItem, "item");
        if (dq0.g.a.r() && i10 != -1 && (kVar = this.Z) != null) {
            kVar.a();
        }
        M();
        if (!(menuItem.getIcon() instanceof LottieDrawable)) {
            t0(menuItem.getItemId(), i10);
            return;
        }
        LottieMenuManager lottieMenuManagerU = u();
        if (lottieMenuManagerU == null) {
            return;
        }
        lottieMenuManagerU.a(menuItem);
    }

    @Override // com.alibaba.aliexpresshd.home.manager.DefaultBottomBarDecorator, com.alibaba.aliexpresshd.home.manager.d0
    public void g() {
        BottomNavigationView bottomNavigationViewW;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1749006009")) {
            iSurgeon.surgeon$dispatch("-1749006009", new Object[]{this});
            return;
        }
        if (TabBarDecoratorDelegate.f8187n.b()) {
            d0(C0());
        }
        if (u() != null || (bottomNavigationViewW = w()) == null) {
            return;
        }
        bottomNavigationViewW.reCreateMenu(2131623953);
    }
}
