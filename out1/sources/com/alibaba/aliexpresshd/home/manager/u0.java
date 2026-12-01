package com.alibaba.aliexpresshd.home.manager;

import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import androidx.core.content.ContextCompat;
import com.alibaba.aliexpresshd.home.manager.lottie.LottieMenuManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.global.arch.material.enhanced.bottomnavigation.BottomNavigationView;
import com.aliexpress.module.home.service.IHomeService;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class u0 extends t0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public com.alibaba.aliexpresshd.home.manager.lottie.d T0;

    /* JADX WARN: Code duplicated, block: B:19:0x006d  */
    @Override // com.alibaba.aliexpresshd.home.manager.t0, com.alibaba.aliexpresshd.home.manager.i0
    @Nullable
    public final LottieMenuManager C0() {
        LottieMenuManager lottieMenuManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1232181811")) {
            return (LottieMenuManager) iSurgeon.surgeon$dispatch("1232181811", new Object[]{this});
        }
        com.alibaba.aliexpresshd.home.manager.lottie.d.b eVar = com.aliexpress.service.utils.a.p(com.aidc.immortal.a.f6247a) ? new com.alibaba.aliexpresshd.home.manager.lottie.e() : new com.alibaba.aliexpresshd.home.manager.lottie.f();
        com.alibaba.aliexpresshd.home.manager.lottie.d dVar = new com.alibaba.aliexpresshd.home.manager.lottie.d();
        dVar.f8253a = eVar;
        this.T0 = dVar;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-630782629")) {
            lottieMenuManager = (LottieMenuManager) iSurgeon2.surgeon$dispatch("-630782629", new Object[]{this, dVar});
        } else if (w() == null || this.T0 == null) {
            lottieMenuManager = null;
        } else {
            BottomNavigationView bottomNavigationViewW = w();
            kotlin.jvm.internal.i.c(bottomNavigationViewW);
            com.alibaba.aliexpresshd.home.manager.lottie.d dVar2 = this.T0;
            kotlin.jvm.internal.i.c(dVar2);
            lottieMenuManager = new LottieMenuManager(bottomNavigationViewW, dVar2);
            if (!lottieMenuManager.c()) {
                lottieMenuManager = null;
            }
        }
        d0(lottieMenuManager);
        return u();
    }

    @Override // com.alibaba.aliexpresshd.home.manager.i0, com.alibaba.aliexpresshd.home.manager.f, com.alibaba.aliexpresshd.home.manager.d0
    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1230453470")) {
            iSurgeon.surgeon$dispatch("-1230453470", new Object[]{this});
            return;
        }
        if (com.alibaba.droid.ripper.c.getServiceInstance(IHomeService.class).isNewEUHome() || com.alibaba.droid.ripper.c.getServiceInstance(IHomeService.class).isNewMidEastHome()) {
            BottomNavigationView bottomNavigationViewW = w();
            if (bottomNavigationViewW != null) {
                bottomNavigationViewW.setLabelVisibilityMode(2);
            }
        } else {
            BottomNavigationView bottomNavigationViewW2 = w();
            if (bottomNavigationViewW2 != null) {
                bottomNavigationViewW2.setLabelVisibilityMode(1);
            }
        }
        BottomNavigationView bottomNavigationViewW3 = w();
        if (bottomNavigationViewW3 != null) {
            bottomNavigationViewW3.setItemIconTintList(ContextCompat.c(r(), 2131100987));
        }
        BottomNavigationView bottomNavigationViewW4 = w();
        if (bottomNavigationViewW4 != null) {
            bottomNavigationViewW4.setItemTextColor(ContextCompat.c(r(), 2131100987));
        }
        if (!L()) {
            DefaultBottomBarDecorator.I.b(2131623936, w());
        }
        S(2131623936);
        t0(2131365186, -1);
        if (x40.c.a.i("optBottomBar", true)) {
            BottomNavigationView bottomNavigationViewW5 = w();
            AEBottomNavigationView aEBottomNavigationView = bottomNavigationViewW5 instanceof AEBottomNavigationView ? (AEBottomNavigationView) bottomNavigationViewW5 : null;
            if (aEBottomNavigationView == null) {
                return;
            }
            aEBottomNavigationView.setMaterialBgDrawable();
        }
    }

    @Override // com.alibaba.aliexpresshd.home.manager.i0, com.alibaba.aliexpresshd.home.manager.DefaultBottomBarDecorator, com.alibaba.aliexpresshd.home.manager.d0
    public final void g() {
        BottomNavigationView bottomNavigationViewW;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "916023791")) {
            iSurgeon.surgeon$dispatch("916023791", new Object[]{this});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TabBarDecoratorDelegate.f8187n.b()) {
            d0(C0());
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

    @Override // com.alibaba.aliexpresshd.home.manager.DefaultBottomBarDecorator
    public final void t0(int i10, int i11) {
        final MenuItem menuItemFindItem;
        final Drawable drawableB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1255172183")) {
            iSurgeon.surgeon$dispatch("-1255172183", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        BottomNavigationView bottomNavigationViewW = w();
        final Drawable drawableB2 = null;
        Menu menu = bottomNavigationViewW == null ? null : bottomNavigationViewW.getMenu();
        final MenuItem menuItemFindItem2 = (i11 == -1 || menu == null) ? null : menu.findItem(i11);
        if (i10 == -1) {
            menuItemFindItem = null;
        } else {
            menuItemFindItem = menu == null ? null : menu.findItem(i10);
            if (menuItemFindItem == null) {
                return;
            }
        }
        if (menuItemFindItem2 != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-208523611")) {
                iSurgeon2.surgeon$dispatch("-208523611", new Object[]{this, Integer.valueOf(i11), menuItemFindItem2});
            } else {
                if (i11 == 2131365186) {
                    drawableB = ContextCompat.c.b(com.aidc.immortal.a.f6247a, 2131230891);
                } else if (i11 == 2131365181) {
                    drawableB = ContextCompat.c.b(com.aidc.immortal.a.f6247a, 2131230885);
                } else if (i11 == 2131365182) {
                    drawableB = ContextCompat.c.b(com.aidc.immortal.a.f6247a, 2131230887);
                } else {
                    drawableB = i11 == 2131365188 ? ContextCompat.c.b(com.aidc.immortal.a.f6247a, 2131230893) : null;
                }
                if (drawableB != null) {
                    com.aliexpress.android.aeflash.utils.b.d(new kv1.a<kotlin.l>() { // from class: com.alibaba.aliexpresshd.home.manager.UnifyBottomBarDecorator$setPreIcon$1$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m183invoke();
                            return kotlin.l.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m183invoke() {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "381740475")) {
                                iSurgeon3.surgeon$dispatch("381740475", new Object[]{this});
                            } else {
                                menuItemFindItem2.setIcon(drawableB);
                            }
                        }
                    });
                }
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1022339944")) {
            iSurgeon3.surgeon$dispatch("1022339944", new Object[]{this, Integer.valueOf(i10), menuItemFindItem});
            return;
        }
        if (i10 == 2131365186) {
            drawableB2 = ContextCompat.c.b(com.aidc.immortal.a.f6247a, 2131230892);
        } else if (i10 == 2131365181) {
            drawableB2 = ContextCompat.c.b(com.aidc.immortal.a.f6247a, 2131230886);
        } else if (i10 == 2131365182) {
            drawableB2 = ContextCompat.c.b(com.aidc.immortal.a.f6247a, 2131230888);
        } else if (i10 == 2131365188) {
            drawableB2 = ContextCompat.c.b(com.aidc.immortal.a.f6247a, 2131230894);
        }
        if (drawableB2 == null) {
            return;
        }
        com.aliexpress.android.aeflash.utils.b.d(new kv1.a<kotlin.l>() { // from class: com.alibaba.aliexpresshd.home.manager.UnifyBottomBarDecorator$setCurIcon$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m182invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m182invoke() {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "720973566")) {
                    iSurgeon4.surgeon$dispatch("720973566", new Object[]{this});
                    return;
                }
                MenuItem menuItem = menuItemFindItem;
                if (menuItem == null) {
                    return;
                }
                menuItem.setIcon(drawableB2);
            }
        });
    }
}
