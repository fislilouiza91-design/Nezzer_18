package com.alibaba.aliexpresshd.home.manager.lottie;

import android.util.Log;
import android.view.MenuItem;
import com.airbnb.lottie.LottieDrawable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.global.arch.material.enhanced.bottomnavigation.BottomNavigationView;
import com.aliexpress.global.arch.material.enhanced.navigation.NavigationBarView;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class LottieMenuManager implements NavigationBarView.c, NavigationBarView.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f8239e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final BottomNavigationView f8240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public ArrayList<com.alibaba.aliexpresshd.home.manager.lottie.a> f8241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final d f8243d;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1780739408")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1780739408", new Object[]{this})).booleanValue();
            }
            return !Log.isLoggable("disableLottie", 2) && a41.a.b.d() < x40.c.a.c("lottieEnableDLevel", 3);
        }

        public final boolean b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1048449419")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1048449419", new Object[]{this})).booleanValue();
            }
            return true;
        }

        public final void c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-229538266")) {
                iSurgeon.surgeon$dispatch("-229538266", new Object[]{this});
            } else {
                if (b()) {
                    return;
                }
                d.f8252b.a(new f());
            }
        }
    }

    public LottieMenuManager(@NotNull BottomNavigationView bottomNavigationView, @NotNull d dVar) {
        i.f(dVar, "lottieResFactory");
        this.f8240a = bottomNavigationView;
        this.f8241b = new ArrayList<>();
        this.f8242c = 2131365186;
        this.f8243d = dVar;
    }

    public static final void b(LottieMenuManager lottieMenuManager, MenuItem menuItem) {
        LottieDrawable lottieDrawableB;
        lottieMenuManager.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1115911328")) {
            iSurgeon.surgeon$dispatch("1115911328", new Object[]{lottieMenuManager, menuItem});
            return;
        }
        for (com.alibaba.aliexpresshd.home.manager.lottie.a aVar : lottieMenuManager.f8241b) {
            if (menuItem.getItemId() == aVar.a() && (lottieDrawableB = aVar.b()) != null) {
                lottieDrawableB.i();
            }
        }
    }

    public final boolean a(@NotNull MenuItem menuItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-360889355")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-360889355", new Object[]{this, menuItem})).booleanValue();
        }
        i.f(menuItem, "item");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1467353118")) {
            iSurgeon2.surgeon$dispatch("1467353118", new Object[]{this, menuItem});
        } else {
            com.aliexpress.android.aeflash.utils.b.d(new LottieMenuManager$selectMenuItem$1(this, menuItem));
        }
        return true;
    }

    public final boolean c() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2115606582")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2115606582", new Object[]{this})).booleanValue();
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f8241b = this.f8243d.c(this.f8240a);
            yr0.b.a.a("HomeLottieTest", i.l(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), " initMenu cost "));
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
        return Result.exceptionOrNull-impl(obj) == null;
    }

    public final void d(@NotNull MenuItem menuItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1110672356")) {
            iSurgeon.surgeon$dispatch("1110672356", new Object[]{this, menuItem});
            return;
        }
        i.f(menuItem, "item");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1467353118")) {
            iSurgeon2.surgeon$dispatch("1467353118", new Object[]{this, menuItem});
        } else {
            com.aliexpress.android.aeflash.utils.b.d(new LottieMenuManager$selectMenuItem$1(this, menuItem));
        }
    }

    public final void e(@NotNull final MenuItem menuItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2012987601")) {
            iSurgeon.surgeon$dispatch("2012987601", new Object[]{this, menuItem});
        } else {
            i.f(menuItem, "item");
            com.aliexpress.android.aeflash.utils.b.d(new kv1.a<l>() { // from class: com.alibaba.aliexpresshd.home.manager.lottie.LottieMenuManager$resetStatus$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m184invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m184invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1496573043")) {
                        iSurgeon2.surgeon$dispatch("1496573043", new Object[]{this});
                        return;
                    }
                    int itemId = menuItem.getItemId();
                    LottieMenuManager lottieMenuManager = this;
                    if (itemId == lottieMenuManager.f8242c) {
                        return;
                    }
                    for (a aVar : lottieMenuManager.f8241b) {
                        if (lottieMenuManager.f8242c == aVar.a()) {
                            aVar.b().d();
                            aVar.b().setProgress(0.0f);
                            MenuItem menuItemFindItem = lottieMenuManager.f8240a.getMenu().findItem(aVar.a());
                            if (menuItemFindItem != null) {
                                menuItemFindItem.setIcon(aVar.b());
                            }
                        }
                    }
                }
            });
        }
    }
}
