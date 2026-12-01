package com.alibaba.aliexpresshd.home.manager;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.aliexpress.android.search.core.p4p.ProductTag;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.image.scale.PainterScaleType;
import com.alibaba.aliexpresshd.home.manager.lottie.LottieMenuManager;
import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.home.base.lawfulpermission.ru.DataModel;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.global.arch.material.enhanced.bottomnavigation.BottomNavigationView;
import com.aliexpress.global.arch.material.enhanced.navigation.NavigationBarItemView;
import com.aliexpress.module.account.MyAccountSettingsFragment;
import com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderEngine;
import com.aliexpress.module.wish.QuickWishListGroupListActivity;
import com.aliexpress.service.config.IAppConfig;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class DefaultBottomBarDecorator implements d0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a I = new a();

    @Nullable
    public Boolean A;

    @Nullable
    public MenuItem B;

    @Nullable
    public HashMap<String, Drawable> D;

    @Nullable
    public HashMap<String, Drawable> E;
    public boolean F;
    public boolean G;

    @Nullable
    public Drawable H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final MainActivity f8157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final BottomNavigationView f8158b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8161e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public com.aliexpress.android.home.base.vm.b f8162f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public String f8163g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public String f8164h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public String f8165i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public String f8166j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public String f8167k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public String f8168l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f8170n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public LottieMenuManager f8171o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public Boolean f8172p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f8173q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public final FrameLayout f8174r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public String f8175s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    public String f8176t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @Nullable
    public String f8177u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    public String f8178v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    public String f8179w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    public String f8180x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    public String f8181y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    public String f8182z;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8159c = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8169m = -1;
    public int C = 2131365186;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1827581461")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1827581461", new Object[]{this})).intValue();
            }
            try {
                String strB = gg0.c.b(com.aidc.immortal.a.f6247a.getCacheDir() + "/home/bottom_bar_menu");
                if (TextUtils.isEmpty(strB)) {
                    if (x40.e.a.g0()) {
                        Result.constructor-impl(kotlin.l.a);
                        return 0;
                    }
                    ke.i.u("HomeGetBottomMenuId", new LinkedHashMap());
                    return dq0.g.a.o() ? 2131623936 : 2131623954;
                }
                Integer numValueOf = strB == null ? null : Integer.valueOf(Integer.parseInt(strB));
                if (numValueOf == null || numValueOf.intValue() != 2131623936) {
                    if (numValueOf == null || numValueOf.intValue() != 2131623953) {
                        if (numValueOf != null && numValueOf.intValue() == 2131623954) {
                        }
                        ke.i.u("HomeGetBottomMenuId_Invalid", new LinkedHashMap());
                        if (dq0.g.a.o()) {
                        }
                    }
                }
                Integer num = dq0.g.a.o() ? 2131623936 : 2131623954;
                o40.h hVar = o40.h.a;
                String strC0 = o40.j.a.c0();
                if (hVar.c()) {
                    System.out.println((Object) (strC0 + ": " + kotlin.jvm.internal.i.l(num, "lifecycle--AsyncInflater bottom menu id = ")));
                    if (hVar.d()) {
                        hVar.a().add(kotlin.jvm.internal.i.l(num, "lifecycle--AsyncInflater bottom menu id = "));
                    }
                }
                return num.intValue();
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
        }

        @JvmStatic
        public final void b(int i10, @Nullable BottomNavigationView bottomNavigationView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1386325003")) {
                iSurgeon.surgeon$dispatch("-1386325003", new Object[]{this, Integer.valueOf(i10), bottomNavigationView});
                return;
            }
            if (!(bottomNavigationView instanceof AEBottomNavigationView)) {
                if (bottomNavigationView == null) {
                    return;
                }
                bottomNavigationView.inflateMenu(i10);
            } else {
                if (i10 == 2131623936) {
                    ((AEBottomNavigationView) bottomNavigationView).createMenuView(new ig.a.C0140a());
                    return;
                }
                if (i10 == 2131623953) {
                    ((AEBottomNavigationView) bottomNavigationView).createMenuView(new ig.c.a());
                    return;
                }
                if (i10 == 2131623954) {
                    ((AEBottomNavigationView) bottomNavigationView).createMenuView(new ig.d.a());
                    return;
                }
                IAppConfig iAppConfigA = y51.c.b().a();
                if (iAppConfigA != null && iAppConfigA.isDebug()) {
                    throw new RuntimeException(kotlin.jvm.internal.i.l(Integer.valueOf(i10), "not support menuId = "));
                }
                ((AEBottomNavigationView) bottomNavigationView).inflateMenu(i10);
            }
        }
    }

    public static final class b extends xq0.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f8183a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ DefaultBottomBarDecorator f8184b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f8185c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f8186d;

        public b(boolean z10, DefaultBottomBarDecorator defaultBottomBarDecorator, String str, int i10) {
            this.f8183a = z10;
            this.f8184b = defaultBottomBarDecorator;
            this.f8185c = str;
            this.f8186d = i10;
        }

        public final void c(@Nullable Object obj) {
            Menu menu;
            BottomNavigationView bottomNavigationViewW;
            Menu menu2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "127051822")) {
                iSurgeon.surgeon$dispatch("127051822", new Object[]{this, obj});
                return;
            }
            if (obj instanceof Drawable) {
                String str = this.f8185c;
                boolean z10 = this.f8183a;
                DefaultBottomBarDecorator defaultBottomBarDecorator = this.f8184b;
                if (z10) {
                    HashMap<String, Drawable> map = defaultBottomBarDecorator.D;
                    if (map != null) {
                        map.put(str, obj);
                    }
                } else {
                    HashMap<String, Drawable> map2 = defaultBottomBarDecorator.E;
                    if (map2 != null) {
                        map2.put(str, obj);
                    }
                }
                MenuItem menuItemFindItem = null;
                int i10 = this.f8186d;
                if (z10 && (bottomNavigationViewW = defaultBottomBarDecorator.w()) != null && i10 == bottomNavigationViewW.getSelectedItemId()) {
                    BottomNavigationView bottomNavigationViewW2 = defaultBottomBarDecorator.w();
                    if (bottomNavigationViewW2 != null && (menu2 = bottomNavigationViewW2.getMenu()) != null) {
                        menuItemFindItem = menu2.findItem(i10);
                    }
                    if (menuItemFindItem == null) {
                        return;
                    }
                    menuItemFindItem.setIcon((Drawable) obj);
                    return;
                }
                if (z10) {
                    return;
                }
                BottomNavigationView bottomNavigationViewW3 = defaultBottomBarDecorator.w();
                if (bottomNavigationViewW3 != null && i10 == bottomNavigationViewW3.getSelectedItemId()) {
                    return;
                }
                BottomNavigationView bottomNavigationViewW4 = defaultBottomBarDecorator.w();
                if (bottomNavigationViewW4 != null && (menu = bottomNavigationViewW4.getMenu()) != null) {
                    menuItemFindItem = menu.findItem(i10);
                }
                if (menuItemFindItem == null) {
                    return;
                }
                menuItemFindItem.setIcon((Drawable) obj);
            }
        }
    }

    public DefaultBottomBarDecorator(@NotNull MainActivity mainActivity, @Nullable BottomNavigationView bottomNavigationView, @Nullable FrameLayout frameLayout) {
        this.f8157a = mainActivity;
        this.f8158b = bottomNavigationView;
        this.f8174r = frameLayout;
        x40.c.a.i("enable2025NewBottomBar", true);
    }

    public static void h(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-78048713")) {
            iSurgeon.surgeon$dispatch("-78048713", new Object[]{Integer.valueOf(i10)});
            return;
        }
        gg0.c.e(com.aidc.immortal.a.f6247a.getCacheDir() + "/home/bottom_bar_menu", String.valueOf(i10));
    }

    public static void i(DefaultBottomBarDecorator defaultBottomBarDecorator, com.aliexpress.android.home.base.vm.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "213184804")) {
            iSurgeon.surgeon$dispatch("213184804", new Object[]{defaultBottomBarDecorator, bVar});
            return;
        }
        kotlin.jvm.internal.i.f(defaultBottomBarDecorator, "this$0");
        if (bVar == null || !dq0.g.a.u()) {
            return;
        }
        defaultBottomBarDecorator.P(bVar);
        if (defaultBottomBarDecorator.q() != -1) {
            defaultBottomBarDecorator.b(defaultBottomBarDecorator.q());
        }
        defaultBottomBarDecorator.Q();
        defaultBottomBarDecorator.r0();
        BottomNavigationView bottomNavigationViewW = defaultBottomBarDecorator.w();
        View viewFindItemView = bottomNavigationViewW == null ? null : bottomNavigationViewW.findItemView(2131365183);
        if (viewFindItemView == null) {
            return;
        }
        viewFindItemView.setContentDescription("Choice");
    }

    public static void j(f fVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1788734648")) {
            iSurgeon.surgeon$dispatch("1788734648", new Object[]{fVar, view});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1248508549")) {
            iSurgeon2.surgeon$dispatch("-1248508549", new Object[]{fVar});
        } else {
            fVar.n(fVar.f8161e, "choiceBadgeGifClickStamp", "choiceBadgeGifClickCount");
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if ((InstrumentAPI.support(iSurgeon3, "1413704253") ? ((Boolean) iSurgeon3.surgeon$dispatch("1413704253", new Object[]{fVar})).booleanValue() : fVar.G(fVar.f8161e, "choiceBadgeGifClickStamp", "choiceBadgeGifClickCount")) || view == null) {
            return;
        }
        view.setVisibility(8);
    }

    public static void k(t0 t0Var) {
        HashMap<String, Drawable> map;
        BottomNavigationView bottomNavigationView;
        Menu menu;
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-739563495")) {
            iSurgeon.surgeon$dispatch("-739563495", new Object[]{t0Var});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-136462889")) {
            iSurgeon2.surgeon$dispatch("-136462889", new Object[]{t0Var});
            return;
        }
        HashMap<String, Drawable> map2 = t0Var.D;
        if (map2 == null || map2.isEmpty() || (map = t0Var.E) == null || map.isEmpty() || (menu = (bottomNavigationView = t0Var.f8158b).getMenu()) == null) {
            return;
        }
        int selectedItemId = bottomNavigationView.getSelectedItemId();
        int[] iArr = {2131365186, 2131365182, 2131365181, 2131365188};
        while (i10 < 4) {
            int i11 = iArr[i10];
            i10++;
            MenuItem menuItemFindItem = menu.findItem(i11);
            if (menuItemFindItem != null) {
                if (i11 == selectedItemId) {
                    t0Var.Y(i11, menuItemFindItem);
                } else {
                    t0Var.h0(i11, menuItemFindItem);
                }
            }
        }
    }

    public static final void l(final DefaultBottomBarDecorator defaultBottomBarDecorator, Context context) {
        final int i10 = 0;
        defaultBottomBarDecorator.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1844486380")) {
            iSurgeon.surgeon$dispatch("-1844486380", new Object[]{defaultBottomBarDecorator, context});
        } else {
            ((com.aliexpress.android.home.base.vm.a) androidx.fragment.app.p.a((FragmentActivity) context, com.aliexpress.android.home.base.vm.a.class)).O0().f((androidx.p002lifecycle.x) context, new androidx.p002lifecycle.f0() { // from class: com.alibaba.aliexpresshd.home.manager.u
                @Override // androidx.p002lifecycle.f0
                public final void onChanged(Object obj) {
                    switch (i10) {
                        case 0:
                            DefaultBottomBarDecorator.i((DefaultBottomBarDecorator) defaultBottomBarDecorator, (com.aliexpress.android.home.base.vm.b) obj);
                            break;
                        case 1:
                            AISkuPanelViewModel.o1((androidx.p002lifecycle.d0) defaultBottomBarDecorator, (JSONObject) obj);
                            break;
                        default:
                            GalaxyPlaceOrderEngine.o((GalaxyPlaceOrderEngine) defaultBottomBarDecorator, (IAncItemModel) obj);
                            break;
                    }
                }
            });
        }
    }

    @Nullable
    public final String A() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1557806415") ? (String) iSurgeon.surgeon$dispatch("1557806415", new Object[]{this}) : this.f8168l;
    }

    @Nullable
    public final String B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1642260435") ? (String) iSurgeon.surgeon$dispatch("1642260435", new Object[]{this}) : this.f8163g;
    }

    @Nullable
    public final Drawable C() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1032057292") ? (Drawable) iSurgeon.surgeon$dispatch("1032057292", new Object[]{this}) : this.H;
    }

    public final void D(@NotNull final MainActivity mainActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2099624678")) {
            iSurgeon.surgeon$dispatch("2099624678", new Object[]{this, mainActivity});
        } else {
            com.aliexpress.android.aeflash.utils.b.d(new kv1.a<kotlin.l>() { // from class: com.alibaba.aliexpresshd.home.manager.DefaultBottomBarDecorator$initDecorate$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m177invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m177invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-923918973")) {
                        iSurgeon2.surgeon$dispatch("-923918973", new Object[]{this});
                    } else {
                        DefaultBottomBarDecorator.l(this.this$0, mainActivity);
                    }
                }
            });
            E();
        }
    }

    public void E() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1125588598")) {
            iSurgeon.surgeon$dispatch("-1125588598", new Object[]{this});
        }
    }

    public final boolean F() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-234078964") ? ((Boolean) iSurgeon.surgeon$dispatch("-234078964", new Object[]{this})).booleanValue() : this.f8170n;
    }

    public final boolean G(int i10, String str, String str2) {
        boolean z10 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "422970655")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("422970655", new Object[]{this, str, str2, Integer.valueOf(i10)})).booleanValue();
        }
        if (i10 != 0) {
            long jE = x40.f.d.e(str, System.currentTimeMillis());
            if (av0.b.a()) {
                String strK = com.aliexpress.android.home.base.debug.f.a.k();
                if (!TextUtils.isEmpty(strK) && !"null".equals(strK)) {
                    try {
                        jE = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(strK).getTime();
                        Result.constructor-impl(kotlin.l.a);
                    } catch (Throwable th2) {
                        Result.constructor-impl(kotlin.g.a(th2));
                    }
                }
            }
            int iD = x40.f.d.d(str2, 0);
            boolean z11 = jE - System.currentTimeMillis() < 86400000;
            if (z11 && iD + 1 <= i10) {
                z10 = true;
            }
            if (z11) {
                return z10;
            }
        }
        return true;
    }

    public final boolean H() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1694334038")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1694334038", new Object[]{this})).booleanValue();
        }
        return G(this.f8160d, "choiceBadgeGifTimeStamp", "choiceBadgeGifShowCount") && G(this.f8161e, "choiceBadgeGifClickStamp", "choiceBadgeGifClickCount");
    }

    public final boolean I() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-634970987")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-634970987", new Object[]{this})).booleanValue();
        }
        if (this.f8159c != -1) {
            long time = 0;
            long jE = x40.f.d.e("choiceTabGifTimeStamp", 0L);
            if (jE != 0) {
                long jS = s() + ((long) ((this.f8159c - 1) * 86400000));
                if (av0.b.a()) {
                    String strK = com.aliexpress.android.home.base.debug.f.a.k();
                    if (!TextUtils.isEmpty(strK) && !"null".equals(strK)) {
                        try {
                            time = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(strK).getTime();
                            Result.constructor-impl(kotlin.l.a);
                        } catch (Throwable th2) {
                            Result.constructor-impl(kotlin.g.a(th2));
                        }
                        return time - jE >= jS;
                    }
                }
                if (pm0.b.c() - jE < jS) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean J() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1189909595") ? ((Boolean) iSurgeon.surgeon$dispatch("1189909595", new Object[]{this})).booleanValue() : this.G;
    }

    public final boolean K() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-854819451") ? ((Boolean) iSurgeon.surgeon$dispatch("-854819451", new Object[]{this})).booleanValue() : this.F;
    }

    public final boolean L() {
        boolean z10 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1966618427")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1966618427", new Object[]{this})).booleanValue();
        }
        if (TabBarDecoratorDelegate.f8187n.c()) {
            Menu menu = this.f8158b.getMenu();
            z10 = (menu == null ? 0 : menu.size()) >= 4;
            o40.h hVar = o40.h.a;
            String strC0 = o40.j.a.c0();
            if (hVar.c()) {
                System.out.println((Object) androidx.room.j.e(android.taobao.windvane.extra.uc.v.b(strC0, ": "), "lifecycle--AsyncInflater bottom menu ", z10 ? "success" : "fail"));
                if (hVar.d()) {
                    hVar.a().add(kotlin.jvm.internal.i.l(z10 ? "success" : "fail", "lifecycle--AsyncInflater bottom menu "));
                }
            }
            x40.e.a.m0(z10);
        }
        return z10;
    }

    public final void M() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-743507802")) {
            iSurgeon.surgeon$dispatch("-743507802", new Object[]{this});
        } else if (LottieMenuManager.f8239e.a() && TabBarDecoratorDelegate.f8187n.b() && this.f8171o == null && com.aliexpress.component.monitor.launch.a.a.c()) {
            g();
        }
    }

    public final void N(int i10, String str, boolean z10) {
        HashMap<String, Drawable> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1563616913")) {
            iSurgeon.surgeon$dispatch("-1563616913", new Object[]{this, str, Boolean.valueOf(z10), Integer.valueOf(i10)});
            return;
        }
        if (str == null || str.length() == 0) {
            return;
        }
        if (z10) {
            if (this.D == null) {
                this.D = new HashMap<>(4);
            }
            map = this.D;
        } else {
            if (this.E == null) {
                this.E = new HashMap<>(4);
            }
            map = this.E;
        }
        if (map != null && map.containsKey(str)) {
            return;
        }
        te.g.h(com.aidc.immortal.a.f6247a).H(true).x(new b(z10, this, str, i10), RequestParams.p().j(Bitmap.Config.RGB_565).S0(c1.c.a(24.0f)).P(c1.c.a(24.0f)).O0(str).n0(RequestParams.Priority.HIGH).w0(PainterScaleType.FIT_XY));
    }

    public final void O() {
        IDMComponent data;
        JSONObject fields;
        IDMComponent data2;
        JSONObject fields2;
        BottomNavigationView bottomNavigationViewW;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "141245317")) {
            iSurgeon.surgeon$dispatch("141245317", new Object[]{this});
            return;
        }
        com.aliexpress.android.home.base.vm.b bVar = this.f8162f;
        JSONArray jSONArray = (bVar == null || (data = bVar.getData()) == null || (fields = data.getFields()) == null) ? null : fields.getJSONArray("iconItems");
        com.aliexpress.android.home.base.vm.b bVar2 = this.f8162f;
        JSONArray jSONArray2 = (bVar2 == null || (data2 = bVar2.getData()) == null || (fields2 = data2.getFields()) == null) ? null : fields2.getJSONArray("iconItemsV2");
        if (jSONArray2 != null && jSONArray2.size() > 0) {
            jSONArray = jSONArray2;
        }
        SharedPreferences sharedPreferences = com.aidc.immortal.a.f6247a.getSharedPreferences("home_bottom_bar", 0);
        String string = sharedPreferences.getString("homeIconItems", CodeInputView.EMPTY_TEXT);
        String str = string == null ? CodeInputView.EMPTY_TEXT : string;
        if (jSONArray == null || jSONArray.isEmpty()) {
            String str2 = CodeInputView.EMPTY_TEXT;
            if (str.equals(str2)) {
                return;
            }
            sharedPreferences.edit().putString("homeIconItems", str2).apply();
            return;
        }
        try {
            JSONObject jSONObject = jSONArray.getJSONObject(0);
            String string2 = jSONObject.getString("homeIcon");
            if (string2 == null) {
                string2 = CodeInputView.EMPTY_TEXT;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1025437189")) {
                iSurgeon2.surgeon$dispatch("-1025437189", new Object[]{this, string2});
            } else {
                this.f8175s = string2;
            }
            String string3 = jSONObject.getString("homeIconSelected");
            if (string3 == null) {
                string3 = r13;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "804262432")) {
                iSurgeon3.surgeon$dispatch("804262432", new Object[]{this, string3});
            } else {
                this.f8176t = string3;
            }
            String string4 = jSONObject.getString("categoryIcon");
            if (string4 == null) {
                string4 = r13;
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-398016324")) {
                iSurgeon4.surgeon$dispatch("-398016324", new Object[]{this, string4});
            } else {
                this.f8177u = string4;
            }
            String string5 = jSONObject.getString("categoryIconSelected");
            if (string5 == null) {
                string5 = r13;
            }
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "1801416673")) {
                iSurgeon5.surgeon$dispatch("1801416673", new Object[]{this, string5});
            } else {
                this.f8178v = string5;
            }
            String string6 = jSONObject.getString("cartIcon");
            if (string6 == null) {
                string6 = r13;
            }
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "53765850")) {
                iSurgeon6.surgeon$dispatch("53765850", new Object[]{this, string6});
            } else {
                this.f8179w = string6;
            }
            String string7 = jSONObject.getString("cartIconSelected");
            if (string7 == null) {
                string7 = r13;
            }
            ISurgeon iSurgeon7 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon7, "155981823")) {
                iSurgeon7.surgeon$dispatch("155981823", new Object[]{this, string7});
            } else {
                this.f8180x = string7;
            }
            String string8 = jSONObject.getString("myaeIcon");
            if (string8 == null) {
                string8 = r13;
            }
            ISurgeon iSurgeon8 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon8, "1238239530")) {
                iSurgeon8.surgeon$dispatch("1238239530", new Object[]{this, string8});
            } else {
                this.f8181y = string8;
            }
            String string9 = jSONObject.getString("myaeIconSelected");
            String str3 = string9 != null ? string9 : CodeInputView.EMPTY_TEXT;
            ISurgeon iSurgeon9 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon9, "1250323023")) {
                iSurgeon9.surgeon$dispatch("1250323023", new Object[]{this, str3});
            } else {
                this.f8182z = str3;
            }
            ISurgeon iSurgeon10 = $surgeonFlag;
            N(2131365186, InstrumentAPI.support(iSurgeon10, "-2115084477") ? (String) iSurgeon10.surgeon$dispatch("-2115084477", new Object[]{this}) : this.f8175s, false);
            ISurgeon iSurgeon11 = $surgeonFlag;
            N(2131365186, InstrumentAPI.support(iSurgeon11, "-1183182210") ? (String) iSurgeon11.surgeon$dispatch("-1183182210", new Object[]{this}) : this.f8176t, true);
            ISurgeon iSurgeon12 = $surgeonFlag;
            N(2131365182, InstrumentAPI.support(iSurgeon12, "-1134052766") ? (String) iSurgeon12.surgeon$dispatch("-1134052766", new Object[]{this}) : this.f8177u, false);
            ISurgeon iSurgeon13 = $surgeonFlag;
            N(2131365182, InstrumentAPI.support(iSurgeon13, "-1296965987") ? (String) iSurgeon13.surgeon$dispatch("-1296965987", new Object[]{this}) : this.f8178v, true);
            ISurgeon iSurgeon14 = $surgeonFlag;
            N(2131365181, InstrumentAPI.support(iSurgeon14, "1937601156") ? (String) iSurgeon14.surgeon$dispatch("1937601156", new Object[]{this}) : this.f8179w, false);
            ISurgeon iSurgeon15 = $surgeonFlag;
            N(2131365181, InstrumentAPI.support(iSurgeon15, "1705399487") ? (String) iSurgeon15.surgeon$dispatch("1705399487", new Object[]{this}) : this.f8180x, true);
            ISurgeon iSurgeon16 = $surgeonFlag;
            N(2131365188, InstrumentAPI.support(iSurgeon16, "1560167988") ? (String) iSurgeon16.surgeon$dispatch("1560167988", new Object[]{this}) : this.f8181y, false);
            ISurgeon iSurgeon17 = $surgeonFlag;
            N(2131365188, InstrumentAPI.support(iSurgeon17, "632322159") ? (String) iSurgeon17.surgeon$dispatch("632322159", new Object[]{this}) : this.f8182z, true);
            if (x40.c.a.i("enableHomeIconFix", true)) {
                StringBuilder sb2 = new StringBuilder();
                ISurgeon iSurgeon18 = $surgeonFlag;
                String str4 = InstrumentAPI.support(iSurgeon18, "-2115084477") ? (String) iSurgeon18.surgeon$dispatch("-2115084477", new Object[]{this}) : this.f8175s;
                if (str4 != null && str4.length() > 0) {
                    ISurgeon iSurgeon19 = $surgeonFlag;
                    String str5 = InstrumentAPI.support(iSurgeon19, "-1183182210") ? (String) iSurgeon19.surgeon$dispatch("-1183182210", new Object[]{this}) : this.f8176t;
                    if (str5 != null && str5.length() > 0) {
                        sb2.append("home,");
                    }
                }
                ISurgeon iSurgeon20 = $surgeonFlag;
                String str6 = InstrumentAPI.support(iSurgeon20, "-1134052766") ? (String) iSurgeon20.surgeon$dispatch("-1134052766", new Object[]{this}) : this.f8177u;
                if (str6 != null && str6.length() > 0) {
                    ISurgeon iSurgeon21 = $surgeonFlag;
                    String str7 = InstrumentAPI.support(iSurgeon21, "-1296965987") ? (String) iSurgeon21.surgeon$dispatch("-1296965987", new Object[]{this}) : this.f8178v;
                    if (str7 != null && str7.length() > 0) {
                        sb2.append("category,");
                    }
                }
                ISurgeon iSurgeon22 = $surgeonFlag;
                String str8 = InstrumentAPI.support(iSurgeon22, "1937601156") ? (String) iSurgeon22.surgeon$dispatch("1937601156", new Object[]{this}) : this.f8179w;
                if (str8 != null && str8.length() > 0) {
                    ISurgeon iSurgeon23 = $surgeonFlag;
                    String str9 = InstrumentAPI.support(iSurgeon23, "1705399487") ? (String) iSurgeon23.surgeon$dispatch("1705399487", new Object[]{this}) : this.f8180x;
                    if (str9 != null && str9.length() > 0) {
                        sb2.append("cart,");
                    }
                }
                ISurgeon iSurgeon24 = $surgeonFlag;
                String str10 = InstrumentAPI.support(iSurgeon24, "1560167988") ? (String) iSurgeon24.surgeon$dispatch("1560167988", new Object[]{this}) : this.f8181y;
                if (str10 != null && str10.length() > 0) {
                    ISurgeon iSurgeon25 = $surgeonFlag;
                    String str11 = InstrumentAPI.support(iSurgeon25, "632322159") ? (String) iSurgeon25.surgeon$dispatch("632322159", new Object[]{this}) : this.f8182z;
                    if (str11 != null && str11.length() > 0) {
                        sb2.append("myae,");
                    }
                }
                String string10 = sb2.toString();
                kotlin.jvm.internal.i.e(string10, "customItems.toString()");
                String strZ = kotlin.text.w.Z(string10, new char[]{','});
                String str12 = str;
                if (!kotlin.jvm.internal.i.a(strZ, str12)) {
                    sharedPreferences.edit().putString("homeIconItems", strZ).apply();
                    if (str12.length() == 0 && strZ.length() > 0 && (bottomNavigationViewW = w()) != null) {
                        final t0 t0Var = (t0) this;
                        final int i10 = 0;
                        bottomNavigationViewW.postDelayed(new Runnable() { // from class: com.alibaba.aliexpresshd.home.manager.v
                            @Override // java.lang.Runnable
                            public final void run() {
                                Object obj = t0Var;
                                switch (i10) {
                                    case 0:
                                        DefaultBottomBarDecorator.k((t0) obj);
                                        break;
                                    case 1:
                                        DataModel.b.a((DataModel) obj);
                                        break;
                                    case 2:
                                        ht0.b.b((ht0.b) obj);
                                        break;
                                    case 3:
                                        String str13 = QuickWishListGroupListActivity.EXTRA_WISH_LIST_GROUP_LIST_RESULT;
                                        ((QuickWishListGroupListActivity) obj).finish();
                                        break;
                                    default:
                                        ((MyAccountSettingsFragment) obj).N2();
                                        break;
                                }
                            }
                        }, 300L);
                    }
                }
            }
            BottomNavigationView bottomNavigationViewW2 = w();
            if (bottomNavigationViewW2 != null) {
                bottomNavigationViewW2.setItemIconTintList((ColorStateList) null);
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public void P(@Nullable com.aliexpress.android.home.base.vm.b bVar) {
        IDMComponent data;
        JSONObject fields;
        IDMComponent data2;
        JSONObject fields2;
        IDMComponent data3;
        JSONObject fields3;
        IDMComponent data4;
        JSONObject fields4;
        IDMComponent data5;
        JSONObject fields5;
        IDMComponent data6;
        JSONObject fields6;
        Object obj;
        String string;
        IDMComponent data7;
        JSONObject fields7;
        Object obj2;
        String string2;
        IDMComponent data8;
        JSONObject fields8;
        IDMComponent data9;
        JSONObject fields9;
        IDMComponent data10;
        JSONObject fields10;
        String string3;
        IDMComponent data11;
        JSONObject fields11;
        int i10 = 1;
        boolean zA = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1246366189")) {
            iSurgeon.surgeon$dispatch("1246366189", new Object[]{this, bVar});
            return;
        }
        this.f8162f = bVar;
        String string4 = null;
        this.f8163g = (bVar == null || (data = bVar.getData()) == null || (fields = data.getFields()) == null) ? null : fields.getString(ProductTag.TAG_IMAGE);
        com.aliexpress.android.home.base.vm.b bVar2 = this.f8162f;
        this.f8168l = (bVar2 == null || (data2 = bVar2.getData()) == null || (fields2 = data2.getFields()) == null) ? null : fields2.getString("gifImage");
        com.aliexpress.android.home.base.vm.b bVar3 = this.f8162f;
        this.f8165i = (bVar3 == null || (data3 = bVar3.getData()) == null || (fields3 = data3.getFields()) == null) ? null : fields3.getString("selectedImage");
        com.aliexpress.android.home.base.vm.b bVar4 = this.f8162f;
        this.f8164h = (bVar4 == null || (data4 = bVar4.getData()) == null || (fields4 = data4.getFields()) == null) ? null : fields4.getString("bUserUnSelectedImage");
        com.aliexpress.android.home.base.vm.b bVar5 = this.f8162f;
        this.f8166j = (bVar5 == null || (data5 = bVar5.getData()) == null || (fields5 = data5.getFields()) == null) ? null : fields5.getString("bUserSelectedImage");
        com.aliexpress.android.home.base.vm.b bVar6 = this.f8162f;
        if (bVar6 != null && (data11 = bVar6.getData()) != null && (fields11 = data11.getFields()) != null) {
            string4 = fields11.getString("badgeImage");
        }
        this.f8167k = string4;
        com.aliexpress.android.home.base.vm.b bVar7 = this.f8162f;
        this.f8160d = (bVar7 == null || (data6 = bVar7.getData()) == null || (fields6 = data6.getFields()) == null || (obj = fields6.get("badgeShowTimes")) == null || (string = obj.toString()) == null) ? 0 : Integer.parseInt(string);
        com.aliexpress.android.home.base.vm.b bVar8 = this.f8162f;
        this.f8161e = (bVar8 == null || (data7 = bVar8.getData()) == null || (fields7 = data7.getFields()) == null || (obj2 = fields7.get("badgeClickTimes")) == null || (string2 = obj2.toString()) == null) ? 0 : Integer.parseInt(string2);
        com.aliexpress.android.home.base.vm.b bVar9 = this.f8162f;
        if (bVar9 != null && (data10 = bVar9.getData()) != null && (fields10 = data10.getFields()) != null && (string3 = fields10.getString("showDays")) != null) {
            i10 = Integer.parseInt(string3);
        }
        this.f8159c = i10;
        com.aliexpress.android.home.base.vm.b bVar10 = this.f8162f;
        this.f8172p = Boolean.valueOf((bVar10 == null || (data8 = bVar10.getData()) == null || (fields8 = data8.getFields()) == null) ? false : kotlin.jvm.internal.i.a(fields8.getBoolean("isHiddenChoiceTab"), Boolean.TRUE));
        com.aliexpress.android.home.base.vm.b bVar11 = this.f8162f;
        if (bVar11 != null && (data9 = bVar11.getData()) != null && (fields9 = data9.getFields()) != null) {
            zA = kotlin.jvm.internal.i.a(fields9.getBoolean("isShowLabel"), Boolean.TRUE);
        }
        this.A = Boolean.valueOf(zA);
    }

    public void Q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-764043408")) {
            iSurgeon.surgeon$dispatch("-764043408", new Object[]{this});
        }
    }

    public final void R() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1519630211")) {
            iSurgeon.surgeon$dispatch("-1519630211", new Object[]{this});
            return;
        }
        MenuItem menuItem = this.B;
        if (menuItem == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        e(InstrumentAPI.support(iSurgeon2, "914726724") ? ((Integer) iSurgeon2.surgeon$dispatch("914726724", new Object[]{this})).intValue() : this.C, menuItem);
    }

    public final void S(final int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "905953638")) {
            iSurgeon.surgeon$dispatch("905953638", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        try {
            hh0.a.d.a().f9321a.execute(new Runnable() { // from class: com.alibaba.aliexpresshd.home.manager.w
                @Override // java.lang.Runnable
                public final void run() {
                    DefaultBottomBarDecorator.h(i10);
                }
            });
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public final void T(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1848183018")) {
            iSurgeon.surgeon$dispatch("-1848183018", new Object[]{this, str});
        } else {
            this.f8164h = str;
        }
    }

    public final void U(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1943032271")) {
            iSurgeon.surgeon$dispatch("1943032271", new Object[]{this, str});
        } else {
            this.f8166j = str;
        }
    }

    public final void V(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-839053245")) {
            iSurgeon.surgeon$dispatch("-839053245", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f8161e = i10;
        }
    }

    public final void W(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "868621984")) {
            iSurgeon.surgeon$dispatch("868621984", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f8160d = i10;
        }
    }

    public final void X(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "454841257")) {
            iSurgeon.surgeon$dispatch("454841257", new Object[]{this, str});
        } else {
            this.f8167k = str;
        }
    }

    public final void Y(int i10, final MenuItem menuItem) {
        HashMap<String, Drawable> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-520033735")) {
            iSurgeon.surgeon$dispatch("-520033735", new Object[]{this, Integer.valueOf(i10), menuItem});
            return;
        }
        HashMap<String, Drawable> map2 = this.D;
        if (map2 == null || map2.isEmpty()) {
            return;
        }
        final Drawable drawable = null;
        if (i10 == 2131365186) {
            HashMap<String, Drawable> map3 = this.D;
            if (map3 != null) {
                drawable = map3.get(this.f8176t);
            }
        } else if (i10 == 2131365181) {
            HashMap<String, Drawable> map4 = this.D;
            if (map4 != null) {
                drawable = map4.get(this.f8180x);
            }
        } else if (i10 == 2131365182) {
            HashMap<String, Drawable> map5 = this.D;
            if (map5 != null) {
                drawable = map5.get(this.f8178v);
            }
        } else if (i10 == 2131365188 && (map = this.D) != null) {
            drawable = map.get(this.f8182z);
        }
        if (drawable == null) {
            return;
        }
        com.aliexpress.android.aeflash.utils.b.d(new kv1.a<kotlin.l>() { // from class: com.alibaba.aliexpresshd.home.manager.DefaultBottomBarDecorator$setCurCustomIcon$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m178invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m178invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-600956725")) {
                    iSurgeon2.surgeon$dispatch("-600956725", new Object[]{this});
                    return;
                }
                MenuItem menuItem2 = menuItem;
                if (menuItem2 == null) {
                    return;
                }
                menuItem2.setIcon(drawable);
            }
        });
    }

    public final void Z(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1854148780")) {
            iSurgeon.surgeon$dispatch("-1854148780", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f8169m = i10;
        }
    }

    @Override // com.alibaba.aliexpresshd.home.manager.d0
    public void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2033112914")) {
            iSurgeon.surgeon$dispatch("2033112914", new Object[]{this});
        }
    }

    public final void a0(@Nullable com.aliexpress.android.home.base.vm.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1533793317")) {
            iSurgeon.surgeon$dispatch("-1533793317", new Object[]{this, bVar});
        } else {
            this.f8162f = bVar;
        }
    }

    @Override // com.alibaba.aliexpresshd.home.manager.d0
    public void b(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "450870109")) {
            iSurgeon.surgeon$dispatch("450870109", new Object[]{this, Integer.valueOf(i10)});
        } else if (this.f8170n) {
            p0();
        }
    }

    public final void b0(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1605429423")) {
            iSurgeon.surgeon$dispatch("-1605429423", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.G = z10;
        }
    }

    @Override // com.alibaba.aliexpresshd.home.manager.d0
    public void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-825130435")) {
            iSurgeon.surgeon$dispatch("-825130435", new Object[]{this});
        }
    }

    public final void c0(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "12173191")) {
            iSurgeon.surgeon$dispatch("12173191", new Object[]{this, bool});
        } else {
            this.f8172p = bool;
        }
    }

    public final void d0(@Nullable LottieMenuManager lottieMenuManager) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1549584016")) {
            iSurgeon.surgeon$dispatch("-1549584016", new Object[]{this, lottieMenuManager});
        } else {
            this.f8171o = lottieMenuManager;
        }
    }

    @Override // com.alibaba.aliexpresshd.home.manager.d0
    public void e(int i10, @NotNull MenuItem menuItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-852926993")) {
            iSurgeon.surgeon$dispatch("-852926993", new Object[]{this, menuItem, Integer.valueOf(i10)});
            return;
        }
        kotlin.jvm.internal.i.f(menuItem, "item");
        this.B = menuItem;
        this.C = i10;
    }

    public final void e0(@Nullable MenuItem menuItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1784409342")) {
            iSurgeon.surgeon$dispatch("-1784409342", new Object[]{this, menuItem});
        } else {
            this.B = menuItem;
        }
    }

    @Override // com.alibaba.aliexpresshd.home.manager.d0
    public boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1666574183")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1666574183", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void f0(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1646601694")) {
            iSurgeon.surgeon$dispatch("1646601694", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.C = i10;
        }
    }

    @Override // com.alibaba.aliexpresshd.home.manager.d0
    public void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-614870927")) {
            iSurgeon.surgeon$dispatch("-614870927", new Object[]{this});
        }
    }

    public final void g0(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "880152575")) {
            iSurgeon.surgeon$dispatch("880152575", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.F = z10;
        }
    }

    public final void h0(int i10, final MenuItem menuItem) {
        HashMap<String, Drawable> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1849544334")) {
            iSurgeon.surgeon$dispatch("1849544334", new Object[]{this, Integer.valueOf(i10), menuItem});
            return;
        }
        HashMap<String, Drawable> map2 = this.E;
        if (map2 == null || map2.isEmpty()) {
            return;
        }
        final Drawable drawable = null;
        if (i10 == 2131365186) {
            HashMap<String, Drawable> map3 = this.E;
            if (map3 != null) {
                drawable = map3.get(this.f8175s);
            }
        } else if (i10 == 2131365181) {
            HashMap<String, Drawable> map4 = this.E;
            if (map4 != null) {
                drawable = map4.get(this.f8179w);
            }
        } else if (i10 == 2131365182) {
            HashMap<String, Drawable> map5 = this.E;
            if (map5 != null) {
                drawable = map5.get(this.f8177u);
            }
        } else if (i10 == 2131365188 && (map = this.E) != null) {
            drawable = map.get(this.f8181y);
        }
        if (drawable == null) {
            return;
        }
        com.aliexpress.android.aeflash.utils.b.d(new kv1.a<kotlin.l>() { // from class: com.alibaba.aliexpresshd.home.manager.DefaultBottomBarDecorator$setPrevCustomIcon$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m181invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m181invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1290388306")) {
                    iSurgeon2.surgeon$dispatch("1290388306", new Object[]{this});
                } else {
                    menuItem.setIcon(drawable);
                }
            }
        });
    }

    public final void i0(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "94317188")) {
            iSurgeon.surgeon$dispatch("94317188", new Object[]{this, str});
        } else {
            this.f8165i = str;
        }
    }

    public final void j0(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2031447140")) {
            iSurgeon.surgeon$dispatch("2031447140", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f8159c = i10;
        }
    }

    public final void k0(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1201857949")) {
            iSurgeon.surgeon$dispatch("-1201857949", new Object[]{this, bool});
        } else {
            this.A = bool;
        }
    }

    public final void l0(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "582423815")) {
            iSurgeon.surgeon$dispatch("582423815", new Object[]{this, str});
        } else {
            this.f8168l = str;
        }
    }

    public final void m() {
        ViewGroup labelGroup;
        ViewGroup labelGroup2;
        FrameLayout.LayoutParams layoutParams;
        ViewGroup labelGroup3;
        ViewGroup labelGroup4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-321895518")) {
            iSurgeon.surgeon$dispatch("-321895518", new Object[]{this});
            return;
        }
        if (kotlin.jvm.internal.i.a(this.A, Boolean.TRUE)) {
            BottomNavigationView bottomNavigationView = this.f8158b;
            bottomNavigationView.setLabelVisibilityMode(1);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-757702145")) {
                iSurgeon2.surgeon$dispatch("-757702145", new Object[]{this});
                return;
            }
            if (com.aliexpress.service.utils.a.p(com.aidc.immortal.a.f6247a)) {
                NavigationBarItemView navigationBarItemViewFindItemViewAt = bottomNavigationView.findItemViewAt(1);
                ViewGroup.LayoutParams layoutParams2 = (navigationBarItemViewFindItemViewAt == null || (labelGroup3 = navigationBarItemViewFindItemViewAt.getLabelGroup()) == null) ? null : labelGroup3.getLayoutParams();
                FrameLayout.LayoutParams layoutParams3 = layoutParams2 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams2 : null;
                if (layoutParams3 != null) {
                    layoutParams3.setMargins(MainActivity.INSTANCE.a(), 0, 0, 0);
                }
                NavigationBarItemView navigationBarItemViewFindItemViewAt2 = bottomNavigationView.findItemViewAt(3);
                ViewGroup.LayoutParams layoutParams4 = (navigationBarItemViewFindItemViewAt2 == null || (labelGroup4 = navigationBarItemViewFindItemViewAt2.getLabelGroup()) == null) ? null : labelGroup4.getLayoutParams();
                layoutParams = layoutParams4 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams4 : null;
                if (layoutParams == null) {
                    return;
                }
                layoutParams.setMargins(-MainActivity.INSTANCE.a(), 0, 0, 0);
                return;
            }
            NavigationBarItemView navigationBarItemViewFindItemViewAt3 = bottomNavigationView.findItemViewAt(1);
            ViewGroup.LayoutParams layoutParams5 = (navigationBarItemViewFindItemViewAt3 == null || (labelGroup = navigationBarItemViewFindItemViewAt3.getLabelGroup()) == null) ? null : labelGroup.getLayoutParams();
            FrameLayout.LayoutParams layoutParams6 = layoutParams5 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams5 : null;
            if (layoutParams6 != null) {
                layoutParams6.setMargins(0, 0, MainActivity.INSTANCE.a(), 0);
            }
            NavigationBarItemView navigationBarItemViewFindItemViewAt4 = bottomNavigationView.findItemViewAt(3);
            ViewGroup.LayoutParams layoutParams7 = (navigationBarItemViewFindItemViewAt4 == null || (labelGroup2 = navigationBarItemViewFindItemViewAt4.getLabelGroup()) == null) ? null : labelGroup2.getLayoutParams();
            layoutParams = layoutParams7 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams7 : null;
            if (layoutParams == null) {
                return;
            }
            layoutParams.setMargins(MainActivity.INSTANCE.a(), 0, 0, 0);
        }
    }

    public final void m0(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-671540629")) {
            iSurgeon.surgeon$dispatch("-671540629", new Object[]{this, str});
        } else {
            this.f8163g = str;
        }
    }

    public final void n(int i10, String str, String str2) {
        boolean z10 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1256245944")) {
            iSurgeon.surgeon$dispatch("1256245944", new Object[]{this, str, str2, Integer.valueOf(i10)});
            return;
        }
        long jE = x40.f.d.e(str, System.currentTimeMillis());
        if (av0.b.a()) {
            String strK = com.aliexpress.android.home.base.debug.f.a.k();
            if (!TextUtils.isEmpty(strK) && !"null".equals(strK)) {
                try {
                    jE = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(strK).getTime();
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th2) {
                    Result.constructor-impl(kotlin.g.a(th2));
                }
            }
        }
        x40.f fVar = x40.f.d;
        int iD = fVar.d(str2, 0);
        boolean z11 = jE - System.currentTimeMillis() < 86400000;
        if (z11 && iD + 1 <= i10) {
            z10 = true;
        }
        if (!z11) {
            fVar.l(str2, 1);
            fVar.m(str, System.currentTimeMillis());
        }
        if (z10) {
            fVar.l(str2, iD + 1);
            fVar.m(str, System.currentTimeMillis());
        }
    }

    public final void n0(@Nullable Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "168595550")) {
            iSurgeon.surgeon$dispatch("168595550", new Object[]{this, drawable});
        } else {
            this.H = drawable;
        }
    }

    public final void o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2101240154")) {
            iSurgeon.surgeon$dispatch("2101240154", new Object[]{this});
        } else {
            n(this.f8160d, "choiceBadgeGifTimeStamp", "choiceBadgeGifShowCount");
        }
    }

    public final void o0(@Nullable final View view, long j10, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1578497736")) {
            iSurgeon.surgeon$dispatch("-1578497736", new Object[]{this, view, Long.valueOf(j10), Boolean.valueOf(z10)});
            return;
        }
        if (view == null) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "rotation", -5.0f, 0.0f, 5.0f, 0.0f);
        int i10 = z10 ? 1000 : 150;
        objectAnimatorOfFloat.setDuration(j10);
        objectAnimatorOfFloat.setStartDelay(i10);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        view.setPivotX(0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(objectAnimatorOfFloat);
        animatorSet.start();
        final f fVar = (f) this;
        view.postDelayed(new Runnable() { // from class: com.alibaba.aliexpresshd.home.manager.x
            @Override // java.lang.Runnable
            public final void run() {
                DefaultBottomBarDecorator.j(fVar, view);
            }
        }, i10 + 500);
    }

    @Nullable
    public final String p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "629141101") ? (String) iSurgeon.surgeon$dispatch("629141101", new Object[]{this}) : this.f8167k;
    }

    public final void p0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2125787779")) {
            iSurgeon.surgeon$dispatch("2125787779", new Object[]{this});
            return;
        }
        String str = this.f8166j;
        this.f8163g = str;
        this.f8165i = this.f8164h;
        this.f8168l = str;
    }

    public final int q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "274016526") ? ((Integer) iSurgeon.surgeon$dispatch("274016526", new Object[]{this})).intValue() : this.f8169m;
    }

    public final void q0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2067551189")) {
            iSurgeon.surgeon$dispatch("2067551189", new Object[]{this});
            return;
        }
        this.f8170n = true;
        this.f8172p = Boolean.FALSE;
        r0();
    }

    @NotNull
    public final Context r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "701036782") ? (Context) iSurgeon.surgeon$dispatch("701036782", new Object[]{this}) : this.f8157a;
    }

    public final void r0() {
        Menu menu;
        LottieMenuManager lottieMenuManagerU;
        NavigationBarItemView navigationBarItemViewFindItemViewAt;
        FrameLayout iconContainer;
        NavigationBarItemView navigationBarItemViewFindItemViewAt2;
        ViewGroup labelGroup;
        Menu menu2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1184377859")) {
            iSurgeon.surgeon$dispatch("1184377859", new Object[]{this});
            return;
        }
        if (this.f8172p == null || Boolean.valueOf(this.f8173q).equals(this.f8172p)) {
            return;
        }
        Boolean bool = this.f8172p;
        boolean zBooleanValue = bool == null ? false : bool.booleanValue();
        this.f8173q = zBooleanValue;
        FrameLayout frameLayout = this.f8174r;
        BottomNavigationView bottomNavigationView = this.f8158b;
        MenuItem menuItemFindItem = null;
        if (zBooleanValue) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1530578095")) {
                iSurgeon2.surgeon$dispatch("1530578095", new Object[]{this});
            } else if (bottomNavigationView != null) {
                int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    BottomNavigationView bottomNavigationViewW = w();
                    ViewGroup.LayoutParams layoutParams = (bottomNavigationViewW == null || (navigationBarItemViewFindItemViewAt = bottomNavigationViewW.findItemViewAt(i10)) == null || (iconContainer = navigationBarItemViewFindItemViewAt.getIconContainer()) == null) ? null : iconContainer.getLayoutParams();
                    FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
                    if (layoutParams2 != null) {
                        layoutParams2.setMargins(0, 0, 0, 0);
                    }
                    BottomNavigationView bottomNavigationViewW2 = w();
                    ViewGroup.LayoutParams layoutParams3 = (bottomNavigationViewW2 == null || (navigationBarItemViewFindItemViewAt2 = bottomNavigationViewW2.findItemViewAt(i10)) == null || (labelGroup = navigationBarItemViewFindItemViewAt2.getLabelGroup()) == null) ? null : labelGroup.getLayoutParams();
                    FrameLayout.LayoutParams layoutParams4 = layoutParams3 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams3 : null;
                    if (layoutParams4 != null) {
                        layoutParams4.setMargins(0, 0, 0, 0);
                    }
                    if (i11 >= 5) {
                        break;
                    } else {
                        i10 = i11;
                    }
                }
            }
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            if (bottomNavigationView != null && (menu2 = bottomNavigationView.getMenu()) != null) {
                menuItemFindItem = menu2.findItem(2131365183);
            }
            if (menuItemFindItem != null) {
                menuItemFindItem.setVisible(false);
            }
        } else if (!zBooleanValue) {
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            if (bottomNavigationView != null && (menu = bottomNavigationView.getMenu()) != null) {
                menuItemFindItem = menu.findItem(2131365183);
            }
            if (menuItemFindItem != null) {
                menuItemFindItem.setVisible(true);
            }
            a();
        }
        if (this.f8171o == null || (lottieMenuManagerU = u()) == null) {
            return;
        }
        lottieMenuManagerU.c();
    }

    public final long s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "862644082")) {
            return ((Long) iSurgeon.surgeon$dispatch("862644082", new Object[]{this})).longValue();
        }
        try {
            long jC = pm0.b.c();
            o40.h hVar = o40.h.a;
            if (hVar.c()) {
                System.out.println((Object) ("ChoiceTabLog: " + kotlin.jvm.internal.i.l(Long.valueOf(jC), "serverCurrentTimeMillis = ")));
                if (hVar.d()) {
                    hVar.a().add(kotlin.jvm.internal.i.l(Long.valueOf(jC), "serverCurrentTimeMillis = "));
                }
            }
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(new Date(jC));
            Calendar calendar2 = Calendar.getInstance();
            calendar2.set(1, calendar.get(1));
            calendar2.set(2, calendar.get(2));
            calendar2.set(5, calendar.get(5));
            calendar2.set(11, 23);
            calendar2.set(12, 59);
            calendar2.set(13, 59);
            if (hVar.c()) {
                System.out.println((Object) ("ChoiceTabLog: " + kotlin.jvm.internal.i.l(Long.valueOf(calendar2.getTimeInMillis() - pm0.b.c()), "countDownTime = ")));
                if (hVar.d()) {
                    hVar.a().add(kotlin.jvm.internal.i.l(Long.valueOf(calendar2.getTimeInMillis() - pm0.b.c()), "countDownTime = "));
                }
            }
            return calendar2.getTimeInMillis() - pm0.b.c();
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0L;
        }
    }

    public final void s0(int i10, int i11) {
        HashMap<String, Drawable> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-617429830")) {
            iSurgeon.surgeon$dispatch("-617429830", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        HashMap<String, Drawable> map2 = this.D;
        if (map2 == null || map2.isEmpty() || (map = this.E) == null || map.isEmpty()) {
            return;
        }
        Menu menu = this.f8158b.getMenu();
        MenuItem menuItemFindItem = null;
        MenuItem menuItemFindItem2 = (i11 == -1 || menu == null) ? null : menu.findItem(i11);
        if (i10 != -1) {
            menuItemFindItem = menu != null ? menu.findItem(i10) : null;
            if (menuItemFindItem == null) {
                return;
            }
        }
        if (menuItemFindItem2 != null) {
            h0(i11, menuItemFindItem2);
        }
        if (menuItemFindItem != null) {
            Y(i10, menuItemFindItem);
        }
    }

    @Nullable
    public final com.aliexpress.android.home.base.vm.b t() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1109885569") ? (com.aliexpress.android.home.base.vm.b) iSurgeon.surgeon$dispatch("-1109885569", new Object[]{this}) : this.f8162f;
    }

    public void t0(int i10, int i11) {
        final MenuItem menuItemFindItem;
        char c10;
        final Drawable drawableB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1636504277")) {
            iSurgeon.surgeon$dispatch("-1636504277", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        Menu menu = this.f8158b.getMenu();
        final Drawable drawableB2 = null;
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
            if (InstrumentAPI.support(iSurgeon2, "265306151")) {
                c10 = 2;
                iSurgeon2.surgeon$dispatch("265306151", new Object[]{this, Integer.valueOf(i11), menuItemFindItem2});
            } else {
                c10 = 2;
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
                    com.aliexpress.android.aeflash.utils.b.d(new kv1.a<kotlin.l>() { // from class: com.alibaba.aliexpresshd.home.manager.DefaultBottomBarDecorator$setPreIcon$1$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m180invoke();
                            return kotlin.l.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m180invoke() {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "305826041")) {
                                iSurgeon3.surgeon$dispatch("305826041", new Object[]{this});
                            } else {
                                menuItemFindItem2.setIcon(drawableB);
                            }
                        }
                    });
                }
            }
        } else {
            c10 = 2;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1496169706")) {
            Integer numValueOf = Integer.valueOf(i10);
            Object[] objArr = new Object[3];
            objArr[0] = this;
            objArr[1] = numValueOf;
            objArr[c10] = menuItemFindItem;
            iSurgeon3.surgeon$dispatch("1496169706", objArr);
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
        com.aliexpress.android.aeflash.utils.b.d(new kv1.a<kotlin.l>() { // from class: com.alibaba.aliexpresshd.home.manager.DefaultBottomBarDecorator$setCurIcon$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m179invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m179invoke() {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "645059132")) {
                    iSurgeon4.surgeon$dispatch("645059132", new Object[]{this});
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

    @Nullable
    public final LottieMenuManager u() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "905461614") ? (LottieMenuManager) iSurgeon.surgeon$dispatch("905461614", new Object[]{this}) : this.f8171o;
    }

    @Nullable
    public final MenuItem v() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "709488164") ? (MenuItem) iSurgeon.surgeon$dispatch("709488164", new Object[]{this}) : this.B;
    }

    @Nullable
    public final BottomNavigationView w() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1384370358") ? (BottomNavigationView) iSurgeon.surgeon$dispatch("-1384370358", new Object[]{this}) : this.f8158b;
    }

    @Nullable
    public final FrameLayout x() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-78002974") ? (FrameLayout) iSurgeon.surgeon$dispatch("-78002974", new Object[]{this}) : this.f8174r;
    }

    @Nullable
    public final String y() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1760272998") ? (String) iSurgeon.surgeon$dispatch("-1760272998", new Object[]{this}) : this.f8165i;
    }

    public final int z() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "867135078") ? ((Integer) iSurgeon.surgeon$dispatch("867135078", new Object[]{this})).intValue() : this.f8159c;
    }
}
