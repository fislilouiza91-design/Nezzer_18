package com.alibaba.aliexpresshd.home.manager;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.airbnb.lottie.LottieDrawable;
import com.alibaba.aliexpresshd.home.manager.lottie.LottieMenuManager;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.global.arch.material.enhanced.bottomnavigation.BottomNavigationView;
import com.aliexpress.global.arch.material.enhanced.navigation.NavigationBarItemView;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"RestrictedApi"})
public class t0 extends i0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public com.alibaba.aliexpresshd.home.manager.lottie.d C0;

    @Nullable
    public String R0;
    public int S0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    @Nullable
    public LottieDrawable f8311c0;

    @Override // com.alibaba.aliexpresshd.home.manager.f
    public final void B0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-952033360")) {
            iSurgeon.surgeon$dispatch("-952033360", new Object[]{this});
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005f  */
    @Override // com.alibaba.aliexpresshd.home.manager.i0
    @Nullable
    public LottieMenuManager C0() {
        LottieMenuManager lottieMenuManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-512751270")) {
            return (LottieMenuManager) iSurgeon.surgeon$dispatch("-512751270", new Object[]{this});
        }
        com.alibaba.aliexpresshd.home.manager.lottie.f fVar = new com.alibaba.aliexpresshd.home.manager.lottie.f();
        com.alibaba.aliexpresshd.home.manager.lottie.d dVar = new com.alibaba.aliexpresshd.home.manager.lottie.d();
        dVar.f8253a = fVar;
        this.C0 = dVar;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1465336741")) {
            lottieMenuManager = (LottieMenuManager) iSurgeon2.surgeon$dispatch("-1465336741", new Object[]{this, fVar});
        } else if (w() == null || this.C0 == null) {
            lottieMenuManager = null;
        } else {
            BottomNavigationView bottomNavigationViewW = w();
            kotlin.jvm.internal.i.c(bottomNavigationViewW);
            com.alibaba.aliexpresshd.home.manager.lottie.d dVar2 = this.C0;
            kotlin.jvm.internal.i.c(dVar2);
            lottieMenuManager = new LottieMenuManager(bottomNavigationViewW, dVar2);
            if (!lottieMenuManager.c()) {
                lottieMenuManager = null;
            }
        }
        d0(lottieMenuManager);
        return u();
    }

    @Override // com.alibaba.aliexpresshd.home.manager.f, com.alibaba.aliexpresshd.home.manager.DefaultBottomBarDecorator
    public final void P(@Nullable com.aliexpress.android.home.base.vm.b bVar) {
        IDMComponent data;
        JSONObject fields;
        IDMComponent data2;
        JSONObject fields2;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1391906286")) {
            iSurgeon.surgeon$dispatch("-1391906286", new Object[]{this, bVar});
            return;
        }
        super.P(bVar);
        this.R0 = (bVar == null || (data = bVar.getData()) == null || (fields = data.getFields()) == null) ? null : fields.getString("choiceTabLottie");
        k0((bVar == null || (data2 = bVar.getData()) == null || (fields2 = data2.getFields()) == null) ? null : fields2.getBoolean("isShowLabel"));
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1453022617")) {
            iSurgeon2.surgeon$dispatch("1453022617", new Object[]{this});
        } else if (u() != null && (str = this.R0) != null) {
            com.alibaba.aliexpresshd.home.manager.lottie.d dVar = this.C0;
            this.f8311c0 = dVar != null ? dVar.e(w0(), str) : null;
        }
        O();
        m();
    }

    @Override // com.alibaba.aliexpresshd.home.manager.f, com.alibaba.aliexpresshd.home.manager.DefaultBottomBarDecorator, com.alibaba.aliexpresshd.home.manager.d0
    public final void a() {
        NavigationBarItemView navigationBarItemViewFindItemViewAt;
        FrameLayout iconContainer;
        NavigationBarItemView navigationBarItemViewFindItemViewAt2;
        FrameLayout iconContainer2;
        NavigationBarItemView navigationBarItemViewFindItemViewAt3;
        ViewGroup labelGroup;
        NavigationBarItemView navigationBarItemViewFindItemViewAt4;
        ViewGroup labelGroup2;
        FrameLayout.LayoutParams layoutParams;
        NavigationBarItemView navigationBarItemViewFindItemViewAt5;
        FrameLayout iconContainer3;
        NavigationBarItemView navigationBarItemViewFindItemViewAt6;
        FrameLayout iconContainer4;
        NavigationBarItemView navigationBarItemViewFindItemViewAt7;
        ViewGroup labelGroup3;
        NavigationBarItemView navigationBarItemViewFindItemViewAt8;
        ViewGroup labelGroup4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "497825719")) {
            iSurgeon.surgeon$dispatch("497825719", new Object[]{this});
            return;
        }
        boolean zP = com.aliexpress.service.utils.a.p(com.aidc.immortal.a.f6247a);
        int i10 = this.S0;
        if (zP) {
            BottomNavigationView bottomNavigationViewW = w();
            ViewGroup.LayoutParams layoutParams2 = (bottomNavigationViewW == null || (navigationBarItemViewFindItemViewAt5 = bottomNavigationViewW.findItemViewAt(1)) == null || (iconContainer3 = navigationBarItemViewFindItemViewAt5.getIconContainer()) == null) ? null : iconContainer3.getLayoutParams();
            FrameLayout.LayoutParams layoutParams3 = layoutParams2 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams2 : null;
            if (layoutParams3 != null) {
                layoutParams3.setMargins(i10, 0, 0, 0);
            }
            BottomNavigationView bottomNavigationViewW2 = w();
            ViewGroup.LayoutParams layoutParams4 = (bottomNavigationViewW2 == null || (navigationBarItemViewFindItemViewAt6 = bottomNavigationViewW2.findItemViewAt(3)) == null || (iconContainer4 = navigationBarItemViewFindItemViewAt6.getIconContainer()) == null) ? null : iconContainer4.getLayoutParams();
            FrameLayout.LayoutParams layoutParams5 = layoutParams4 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams4 : null;
            if (layoutParams5 != null) {
                layoutParams5.setMargins(-i10, 0, 0, 0);
            }
            BottomNavigationView bottomNavigationViewW3 = w();
            ViewGroup.LayoutParams layoutParams6 = (bottomNavigationViewW3 == null || (navigationBarItemViewFindItemViewAt7 = bottomNavigationViewW3.findItemViewAt(1)) == null || (labelGroup3 = navigationBarItemViewFindItemViewAt7.getLabelGroup()) == null) ? null : labelGroup3.getLayoutParams();
            FrameLayout.LayoutParams layoutParams7 = layoutParams6 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams6 : null;
            if (layoutParams7 != null) {
                layoutParams7.setMargins(i10, 0, 0, 0);
            }
            BottomNavigationView bottomNavigationViewW4 = w();
            ViewGroup.LayoutParams layoutParams8 = (bottomNavigationViewW4 == null || (navigationBarItemViewFindItemViewAt8 = bottomNavigationViewW4.findItemViewAt(3)) == null || (labelGroup4 = navigationBarItemViewFindItemViewAt8.getLabelGroup()) == null) ? null : labelGroup4.getLayoutParams();
            layoutParams = layoutParams8 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams8 : null;
            if (layoutParams == null) {
                return;
            }
            layoutParams.setMargins(-i10, 0, 0, 0);
            return;
        }
        BottomNavigationView bottomNavigationViewW5 = w();
        ViewGroup.LayoutParams layoutParams9 = (bottomNavigationViewW5 == null || (navigationBarItemViewFindItemViewAt = bottomNavigationViewW5.findItemViewAt(1)) == null || (iconContainer = navigationBarItemViewFindItemViewAt.getIconContainer()) == null) ? null : iconContainer.getLayoutParams();
        FrameLayout.LayoutParams layoutParams10 = layoutParams9 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams9 : null;
        if (layoutParams10 != null) {
            layoutParams10.setMargins(0, 0, i10, 0);
        }
        BottomNavigationView bottomNavigationViewW6 = w();
        ViewGroup.LayoutParams layoutParams11 = (bottomNavigationViewW6 == null || (navigationBarItemViewFindItemViewAt2 = bottomNavigationViewW6.findItemViewAt(3)) == null || (iconContainer2 = navigationBarItemViewFindItemViewAt2.getIconContainer()) == null) ? null : iconContainer2.getLayoutParams();
        FrameLayout.LayoutParams layoutParams12 = layoutParams11 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams11 : null;
        if (layoutParams12 != null) {
            layoutParams12.setMargins(i10, 0, 0, 0);
        }
        BottomNavigationView bottomNavigationViewW7 = w();
        ViewGroup.LayoutParams layoutParams13 = (bottomNavigationViewW7 == null || (navigationBarItemViewFindItemViewAt3 = bottomNavigationViewW7.findItemViewAt(1)) == null || (labelGroup = navigationBarItemViewFindItemViewAt3.getLabelGroup()) == null) ? null : labelGroup.getLayoutParams();
        FrameLayout.LayoutParams layoutParams14 = layoutParams13 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams13 : null;
        if (layoutParams14 != null) {
            layoutParams14.setMargins(0, 0, i10, 0);
        }
        BottomNavigationView bottomNavigationViewW8 = w();
        ViewGroup.LayoutParams layoutParams15 = (bottomNavigationViewW8 == null || (navigationBarItemViewFindItemViewAt4 = bottomNavigationViewW8.findItemViewAt(3)) == null || (labelGroup2 = navigationBarItemViewFindItemViewAt4.getLabelGroup()) == null) ? null : labelGroup2.getLayoutParams();
        layoutParams = layoutParams15 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams15 : null;
        if (layoutParams == null) {
            return;
        }
        layoutParams.setMargins(i10, 0, 0, 0);
    }

    @Override // com.alibaba.aliexpresshd.home.manager.i0, com.alibaba.aliexpresshd.home.manager.f, com.alibaba.aliexpresshd.home.manager.DefaultBottomBarDecorator, com.alibaba.aliexpresshd.home.manager.d0
    public final void e(int i10, @NotNull MenuItem menuItem) {
        LottieMenuManager lottieMenuManagerU;
        k kVarD0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1009401964")) {
            iSurgeon.surgeon$dispatch("-1009401964", new Object[]{this, menuItem, Integer.valueOf(i10)});
            return;
        }
        kotlin.jvm.internal.i.f(menuItem, "item");
        s0(menuItem.getItemId(), i10);
        if (i10 != -1 && i10 != menuItem.getItemId() && (kVarD0 = D0()) != null) {
            kVarD0.a();
        }
        M();
        if (u() == null) {
            t0(menuItem.getItemId(), i10);
        } else if (menuItem.getIcon() instanceof LottieDrawable) {
            LottieMenuManager lottieMenuManagerU2 = u();
            if (lottieMenuManagerU2 != null) {
                lottieMenuManagerU2.a(menuItem);
            }
        } else if (menuItem.getItemId() == 2131365183 && (lottieMenuManagerU = u()) != null) {
            lottieMenuManagerU.e(menuItem);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1932145649")) {
            iSurgeon2.surgeon$dispatch("-1932145649", new Object[]{this, menuItem});
        } else if (menuItem.getItemId() == 2131365183) {
            LottieDrawable lottieDrawable = this.f8311c0;
            if (lottieDrawable != null) {
                lottieDrawable.i();
            }
        } else {
            LottieDrawable lottieDrawable2 = this.f8311c0;
            if (lottieDrawable2 != null) {
                lottieDrawable2.d();
            }
            LottieDrawable lottieDrawable3 = this.f8311c0;
            if (lottieDrawable3 != null) {
                lottieDrawable3.setProgress(0.0f);
            }
        }
        e0(menuItem);
        f0(i10);
        o40.h hVar = o40.h.a;
        String strC0 = o40.j.a.c0();
        if (hVar.c()) {
            StringBuilder sbB = android.taobao.windvane.extra.uc.v.b(strC0, ": ");
            StringBuilder sbA = androidx.core.app.q.a(i10, "lifecycle--selectMenuItem preItemId = ", ", curItemId = ");
            MenuItem menuItemV = v();
            sbA.append(menuItemV == null ? null : Integer.valueOf(menuItemV.getItemId()));
            sbB.append(sbA.toString());
            System.out.println((Object) sbB.toString());
            if (hVar.d()) {
                ArrayList arrayListA = hVar.a();
                StringBuilder sbA2 = androidx.core.app.q.a(i10, "lifecycle--selectMenuItem preItemId = ", ", curItemId = ");
                MenuItem menuItemV2 = v();
                sbA2.append(menuItemV2 != null ? Integer.valueOf(menuItemV2.getItemId()) : null);
                arrayListA.add(sbA2.toString());
            }
        }
    }

    @Override // com.alibaba.aliexpresshd.home.manager.f
    public final void y0(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-896142403")) {
            iSurgeon.surgeon$dispatch("-896142403", new Object[]{this, Boolean.valueOf(z10)});
        } else if (TextUtils.isEmpty(this.R0) || this.f8311c0 == null) {
            super.y0(z10);
        }
    }

    @Override // com.alibaba.aliexpresshd.home.manager.f
    public final void z0(boolean z10, boolean z11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-426633999")) {
            iSurgeon.surgeon$dispatch("-426633999", new Object[]{this, Boolean.valueOf(z10), Boolean.valueOf(z11)});
        } else if (TextUtils.isEmpty(this.R0) || this.f8311c0 == null) {
            super.z0(z10, z11);
        }
    }
}
