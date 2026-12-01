package com.alibaba.aliexpresshd.home.manager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.content.res.AppCompatResources;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.image.scale.PainterScaleType;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.alibaba.aliexpresshd.home.ui.view.KRDesignBottomNavigationItemChoiceOverlay;
import com.alibaba.aliexpresshd.home.ui.view.KRDesignBottomNavigationItemChoiceOverlayBig;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.global.arch.material.enhanced.bottomnavigation.BottomNavigationView;
import com.aliexpress.global.arch.material.enhanced.navigation.NavigationBarItemView;
import com.aliexpress.module.home.service.IHomeService;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.taobao.android.ultron.common.model.IDMComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"RestrictedApi"})
public class h0 extends DefaultBottomBarDecorator implements com.aliexpress.service.eventcenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final MainActivity J;

    @Nullable
    public FrameLayout K;

    @Nullable
    public RemoteImageView L;

    @Nullable
    public RemoteImageView M;
    public final LayoutInflater N;

    @Nullable
    public we.h<Object> O;

    @Nullable
    public final Drawable P;

    @Nullable
    public Drawable Q;

    @Nullable
    public final Drawable R;

    @Nullable
    public Boolean S;

    public static final class a implements we.h<Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: com.alibaba.aliexpresshd.home.manager.h0$a$a, reason: collision with other inner class name */
        public static final class C0073a extends t2.c.a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ h0 f8228b;

            public C0073a(h0 h0Var) {
                this.f8228b = h0Var;
            }

            @Override // t2.c.a
            public final void a(@Nullable Drawable drawable) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-908137257")) {
                    iSurgeon.surgeon$dispatch("-908137257", new Object[]{this, drawable});
                    return;
                }
                o40.h hVar = o40.h.a;
                String strC0 = o40.j.a.c0();
                if (hVar.c()) {
                    System.out.println((Object) android.taobao.windvane.jsbridge.api.d.b(strC0, ": delay loadGif start load gif onAnimationEnd"));
                    if (hVar.d()) {
                        hVar.a().add("delay loadGif start load gif onAnimationEnd");
                    }
                }
                h0 h0Var = this.f8228b;
                RemoteImageView remoteImageView = h0Var.M;
                if (remoteImageView != null) {
                    remoteImageView.setVisibility(8);
                }
                h0Var.g0(false);
                h0Var.y0();
            }
        }

        public a() {
        }

        @Override // we.h
        public final boolean a(@Nullable ImageView imageView, @Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "178859222")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("178859222", new Object[]{this, imageView, obj})).booleanValue();
            }
            h0 h0Var = h0.this;
            if (h0Var.z() != -1) {
                nf1.c cVar = obj instanceof nf1.c ? (nf1.c) obj : null;
                if (cVar != null) {
                    cVar.setLoopCount(1);
                }
            }
            h0Var.Q = obj instanceof Drawable ? (Drawable) obj : null;
            nf1.c cVar2 = obj instanceof nf1.c ? (nf1.c) obj : null;
            if (cVar2 != null) {
                cVar2.b(new C0073a(h0Var));
            }
            RemoteImageView remoteImageView = h0Var.M;
            if (remoteImageView != null) {
                remoteImageView.setVisibility(0);
            }
            RemoteImageView remoteImageView2 = h0Var.L;
            if (remoteImageView2 != null) {
                remoteImageView2.setVisibility(8);
            }
            x40.f.d.m("choiceTabGifTimeStamp", pm0.b.c());
            return false;
        }

        @Override // we.h
        public final boolean b(@Nullable ImageView imageView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-164579084")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-164579084", new Object[]{this, imageView})).booleanValue();
            }
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h0(@NotNull MainActivity mainActivity, @Nullable BottomNavigationView bottomNavigationView, @Nullable FrameLayout frameLayout) {
        super(mainActivity, bottomNavigationView, frameLayout);
        this.J = mainActivity;
        this.N = LayoutInflater.from(mainActivity);
        Drawable drawable = com.alibaba.droid.ripper.c.getServiceInstance(IHomeService.class).isNewJPHome() ? AppCompatResources.getDrawable(r(), 2131232224) : AppCompatResources.getDrawable(r(), 2131232225);
        this.P = drawable;
        this.Q = drawable;
        this.R = drawable;
        D(mainActivity);
        if (x40.e.a.Q()) {
            EventCenter.b().e(this, new EventType[]{EventType.build("home_event_ui_render_callback_delay_1000ms", 1002)});
        }
        this.S = Boolean.FALSE;
    }

    public static void u0(BottomNavigationView bottomNavigationView, int i10, h0 h0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1983594939")) {
            iSurgeon.surgeon$dispatch("1983594939", new Object[]{bottomNavigationView, Integer.valueOf(i10), h0Var});
            return;
        }
        kotlin.jvm.internal.i.f(h0Var, "this$0");
        NavigationBarItemView navigationBarItemViewFindItemView = bottomNavigationView.findItemView(2131365183);
        if (navigationBarItemViewFindItemView == null) {
            return;
        }
        if (i10 == 2131365183) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1541528972")) {
                iSurgeon2.surgeon$dispatch("1541528972", new Object[]{h0Var, navigationBarItemViewFindItemView});
                return;
            } else {
                h0Var.x0(true);
                return;
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1517345829")) {
            iSurgeon3.surgeon$dispatch("1517345829", new Object[]{h0Var, navigationBarItemViewFindItemView});
        } else {
            h0Var.x0(false);
        }
    }

    @Override // com.alibaba.aliexpresshd.home.manager.DefaultBottomBarDecorator
    public final void E() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-288839162")) {
            iSurgeon.surgeon$dispatch("-288839162", new Object[]{this});
        } else if (this.K == null) {
            w0(2131559620);
        }
    }

    @Override // com.alibaba.aliexpresshd.home.manager.DefaultBottomBarDecorator
    public final void P(@Nullable com.aliexpress.android.home.base.vm.b bVar) {
        IDMComponent data;
        JSONObject fields;
        IDMComponent data2;
        JSONObject fields2;
        IDMComponent data3;
        JSONObject fields3;
        ViewGroup.LayoutParams layoutParams;
        IDMComponent data4;
        JSONObject fields4;
        String string;
        String string2;
        boolean zEquals = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1217462423")) {
            iSurgeon.surgeon$dispatch("-1217462423", new Object[]{this, bVar});
            return;
        }
        super.P(bVar);
        com.aliexpress.android.home.base.vm.b bVarT = t();
        String string3 = (bVarT == null || (data = bVarT.getData()) == null || (fields = data.getFields()) == null) ? null : fields.getString("imageV2");
        if (string3 == null) {
            string3 = B();
        }
        m0(string3);
        com.aliexpress.android.home.base.vm.b bVarT2 = t();
        String string4 = (bVarT2 == null || (data2 = bVarT2.getData()) == null || (fields2 = data2.getFields()) == null) ? null : fields2.getString("gifImageV2");
        if (string4 == null) {
            string4 = A();
        }
        l0(string4);
        com.aliexpress.android.home.base.vm.b bVarT3 = t();
        String string5 = (bVarT3 == null || (data3 = bVarT3.getData()) == null || (fields3 = data3.getFields()) == null) ? null : fields3.getString("selectedImageV2");
        if (string5 == null) {
            string5 = y();
        }
        i0(string5);
        com.aliexpress.android.home.base.vm.b bVarT4 = t();
        if (bVarT4 != null && (data4 = bVarT4.getData()) != null && (fields4 = data4.getFields()) != null && (string = fields4.getString("isBeyondTabbar")) != null && (string2 = string.toString()) != null) {
            zEquals = string2.equals("true");
        }
        if (Boolean.valueOf(zEquals).equals(this.S)) {
            return;
        }
        if (zEquals) {
            w0(2131559621);
            FrameLayout frameLayoutX = x();
            layoutParams = frameLayoutX != null ? frameLayoutX.getLayoutParams() : null;
            if (layoutParams != null) {
                layoutParams.height = com.aliexpress.service.utils.a.a(r(), 79.0f);
            }
        } else {
            w0(2131559620);
            FrameLayout frameLayoutX2 = x();
            layoutParams = frameLayoutX2 != null ? frameLayoutX2.getLayoutParams() : null;
            if (layoutParams != null) {
                layoutParams.height = com.aliexpress.service.utils.a.a(r(), 49.0f);
            }
        }
        this.S = Boolean.valueOf(zEquals);
    }

    @Override // com.alibaba.aliexpresshd.home.manager.DefaultBottomBarDecorator, com.alibaba.aliexpresshd.home.manager.d0
    public final void b(final int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "63132001")) {
            iSurgeon.surgeon$dispatch("63132001", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        super.b(i10);
        Z(i10);
        final BottomNavigationView bottomNavigationViewW = w();
        if (bottomNavigationViewW == null) {
            return;
        }
        bottomNavigationViewW.postDelayed(new Runnable() { // from class: com.alibaba.aliexpresshd.home.manager.e0
            @Override // java.lang.Runnable
            public final void run() {
                h0.u0(bottomNavigationViewW, i10, this);
            }
        }, 10L);
    }

    @Override // com.alibaba.aliexpresshd.home.manager.d0
    public void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "572806688")) {
            iSurgeon.surgeon$dispatch("572806688", new Object[]{this});
            return;
        }
        BottomNavigationView bottomNavigationViewW = w();
        if (bottomNavigationViewW != null) {
            bottomNavigationViewW.setLabelVisibilityMode(1);
        }
        if (L()) {
            return;
        }
        DefaultBottomBarDecorator.I.b(2131623953, w());
        S(2131623953);
    }

    @Override // com.alibaba.aliexpresshd.home.manager.DefaultBottomBarDecorator, com.alibaba.aliexpresshd.home.manager.d0
    public void e(int i10, @NotNull MenuItem menuItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1409538709")) {
            iSurgeon.surgeon$dispatch("-1409538709", new Object[]{this, menuItem, Integer.valueOf(i10)});
        } else {
            kotlin.jvm.internal.i.f(menuItem, "item");
            t0(menuItem.getItemId(), i10);
        }
    }

    public void onEventHandler(@Nullable EventBean eventBean) {
        String strA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "960734138")) {
            iSurgeon.surgeon$dispatch("960734138", new Object[]{this, eventBean});
            return;
        }
        if (eventBean != null && "home_event_ui_render_callback_delay_1000ms".equals(eventBean.getEventName()) && eventBean.getEventId() == 1002 && (strA = A()) != null && strA.length() != 0 && J()) {
            if (this.O == null) {
                this.O = new a();
            }
            if (C() != null) {
                RemoteImageView remoteImageView = this.M;
                if (remoteImageView != null) {
                    remoteImageView.setDefaultDrawable(C());
                }
                RemoteImageView remoteImageView2 = this.M;
                if (remoteImageView2 != null) {
                    remoteImageView2.setErrorDrawable(C());
                }
            }
            RemoteImageView remoteImageView3 = this.M;
            if (remoteImageView3 != null) {
                remoteImageView3.setImageLoadListener(this.O);
            }
            RemoteImageView remoteImageView4 = this.M;
            if (remoteImageView4 != null) {
                remoteImageView4.load(A());
            }
            g0(true);
            b0(false);
        }
    }

    @NotNull
    public final Context v0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "180093274") ? (Context) iSurgeon.surgeon$dispatch("180093274", new Object[]{this}) : this.J;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0051 A[PHI: r0
      0x0051: PHI (r0v10 android.widget.FrameLayout) = (r0v4 android.widget.FrameLayout), (r0v6 android.widget.FrameLayout) binds: [B:17:0x004f, B:25:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    public final void w0(int i10) {
        FrameLayout frameLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-179119872")) {
            iSurgeon.surgeon$dispatch("-179119872", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        FrameLayout frameLayoutX = x();
        if (frameLayoutX != null) {
            frameLayoutX.removeAllViews();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1514717363")) {
            frameLayout = (FrameLayout) iSurgeon2.surgeon$dispatch("1514717363", new Object[]{this, Integer.valueOf(i10)});
        } else {
            View viewB = e20.a.b(com.aidc.immortal.a.f6247a, i10);
            FrameLayout kRDesignBottomNavigationItemChoiceOverlay = viewB instanceof FrameLayout ? (FrameLayout) viewB : null;
            if (kRDesignBottomNavigationItemChoiceOverlay != null) {
                frameLayout = kRDesignBottomNavigationItemChoiceOverlay;
            } else {
                eq0.a aVar = this.J;
                if (i10 == 2131559621) {
                    kRDesignBottomNavigationItemChoiceOverlay = new KRDesignBottomNavigationItemChoiceOverlayBig(aVar);
                } else if (i10 == 2131559620) {
                    kRDesignBottomNavigationItemChoiceOverlay = new KRDesignBottomNavigationItemChoiceOverlay(aVar);
                }
                if (kRDesignBottomNavigationItemChoiceOverlay == null) {
                    View viewInflate = this.N.inflate(i10, (ViewGroup) null);
                    frameLayout = viewInflate instanceof FrameLayout ? (FrameLayout) viewInflate : null;
                } else {
                    frameLayout = kRDesignBottomNavigationItemChoiceOverlay;
                }
            }
        }
        this.K = frameLayout;
        this.L = frameLayout == null ? null : (RemoteImageView) frameLayout.findViewById(2131364019);
        FrameLayout frameLayout2 = this.K;
        this.M = frameLayout2 == null ? null : (RemoteImageView) frameLayout2.findViewById(2131364015);
        FrameLayout frameLayout3 = this.K;
        ViewParent parent = frameLayout3 == null ? null : frameLayout3.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this.K);
        }
        RemoteImageView remoteImageView = this.L;
        if (remoteImageView != null) {
            remoteImageView.setImageDrawable(this.R);
        }
        FrameLayout frameLayoutX2 = x();
        if (frameLayoutX2 == null) {
            return;
        }
        frameLayoutX2.addView(this.K);
    }

    public final void x0(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1933845658")) {
            iSurgeon.surgeon$dispatch("1933845658", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1209558854")) {
            iSurgeon2.surgeon$dispatch("1209558854", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        if (z10) {
            RemoteImageView remoteImageView = this.L;
            if (remoteImageView != null) {
                remoteImageView.setVisibility(0);
            }
            RemoteImageView remoteImageView2 = this.M;
            if (remoteImageView2 != null) {
                remoteImageView2.setVisibility(8);
            }
            g0(false);
            RemoteImageView remoteImageView3 = this.L;
            if (remoteImageView3 != null) {
                remoteImageView3.setDefaultDrawable(this.Q);
            }
            RemoteImageView remoteImageView4 = this.L;
            if (remoteImageView4 != null) {
                remoteImageView4.setErrorDrawable(this.Q);
            }
            if (TextUtils.isEmpty(y())) {
                RemoteImageView remoteImageView5 = this.L;
                if (remoteImageView5 == null) {
                    return;
                }
                remoteImageView5.setImageDrawable(this.Q);
                return;
            }
            RemoteImageView remoteImageView6 = this.L;
            if (remoteImageView6 == null) {
                return;
            }
            remoteImageView6.load(y(), this.Q);
            return;
        }
        this.Q = this.P;
        if (TextUtils.isEmpty(A()) || !I()) {
            if (!x40.e.a.Q()) {
                y0();
                return;
            } else {
                if (K()) {
                    return;
                }
                y0();
                return;
            }
        }
        RemoteImageView remoteImageView7 = this.L;
        if (remoteImageView7 != null) {
            remoteImageView7.setVisibility(8);
        }
        String strA = A();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "391344635")) {
            iSurgeon3.surgeon$dispatch("391344635", new Object[]{this, strA});
            return;
        }
        if (x40.e.a.Q() && !com.aliexpress.component.monitor.launch.a.a.c()) {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "1934691685")) {
                iSurgeon4.surgeon$dispatch("1934691685", new Object[]{this, strA});
                return;
            }
            o40.h hVar = o40.h.a;
            String strC0 = o40.j.a.c0();
            if (hVar.c()) {
                System.out.println((Object) android.taobao.windvane.jsbridge.api.d.b(strC0, ": loadGif isInteractive = false"));
                if (hVar.d()) {
                    hVar.a().add("loadGif isInteractive = false");
                }
            }
            te.g.h(com.aidc.immortal.a.f6247a).H(true).x(new f0(this), RequestParams.p().j(Bitmap.Config.RGB_565).S0(c1.c.a(32.0f)).P(c1.c.a(32.0f)).O0(kotlin.jvm.internal.i.l("?frame=0", strA)).n0(RequestParams.Priority.HIGH).w0(PainterScaleType.CENTER_INSIDE));
            b0(true);
            return;
        }
        o40.h hVar2 = o40.h.a;
        if (hVar2.c()) {
            System.out.println((Object) "ChoiceTabLog: start load gif");
            if (hVar2.d()) {
                hVar2.a().add("start load gif");
            }
        }
        if (this.O == null) {
            this.O = new g0(this);
        }
        RemoteImageView remoteImageView8 = this.M;
        Drawable drawable = this.R;
        if (remoteImageView8 != null) {
            remoteImageView8.setDefaultDrawable(drawable);
        }
        RemoteImageView remoteImageView9 = this.M;
        if (remoteImageView9 != null) {
            remoteImageView9.setErrorDrawable(drawable);
        }
        RemoteImageView remoteImageView10 = this.M;
        if (remoteImageView10 != null) {
            remoteImageView10.setImageLoadListener(this.O);
        }
        RemoteImageView remoteImageView11 = this.M;
        if (remoteImageView11 != null) {
            remoteImageView11.load(strA);
        }
        g0(true);
    }

    public final void y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1320142354")) {
            iSurgeon.surgeon$dispatch("-1320142354", new Object[]{this});
            return;
        }
        RemoteImageView remoteImageView = this.L;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(0);
        }
        RemoteImageView remoteImageView2 = this.L;
        Drawable drawable = this.R;
        if (remoteImageView2 != null) {
            remoteImageView2.setDefaultDrawable(drawable);
        }
        RemoteImageView remoteImageView3 = this.L;
        if (remoteImageView3 != null) {
            remoteImageView3.setErrorDrawable(drawable);
        }
        if (TextUtils.isEmpty(B())) {
            RemoteImageView remoteImageView4 = this.L;
            if (remoteImageView4 == null) {
                return;
            }
            remoteImageView4.setImageDrawable(drawable);
            return;
        }
        RemoteImageView remoteImageView5 = this.L;
        if (remoteImageView5 == null) {
            return;
        }
        remoteImageView5.load(B(), drawable);
    }
}
