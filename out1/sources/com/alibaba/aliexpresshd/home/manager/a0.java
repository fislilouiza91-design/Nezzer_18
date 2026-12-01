package com.alibaba.aliexpresshd.home.manager;

import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.global.arch.material.enhanced.bottomnavigation.BottomNavigationView;
import com.aliexpress.global.arch.material.enhanced.navigation.NavigationBarItemView;
import com.aliexpress.module.ugc.adapter.service.IUgcAdapterService;
import com.aliexpress.module.ugc.adapter.service.UgcAdapterServiceFinder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"RestrictedApi"})
public final class a0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public BottomNavigationView f8204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public FrameLayout f8205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public RemoteImageView f8206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f8207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public String f8208e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LayoutInflater f8209f;

    public static void a(BottomNavigationView bottomNavigationView, a0 a0Var, int i10) {
        ViewGroup viewGroup;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "419035018")) {
            iSurgeon.surgeon$dispatch("419035018", new Object[]{bottomNavigationView, a0Var, Integer.valueOf(i10)});
            return;
        }
        kotlin.jvm.internal.i.f(a0Var, "this$0");
        NavigationBarItemView navigationBarItemViewFindItemView = bottomNavigationView.findItemView(2131365184);
        if (navigationBarItemViewFindItemView == null) {
            return;
        }
        navigationBarItemViewFindItemView.setLabelVisibilityMode(1);
        navigationBarItemViewFindItemView.setShifting(false);
        BottomNavigationView bottomNavigationView2 = a0Var.f8204a;
        bottomNavigationView2.setLabelVisibilityMode(1);
        bottomNavigationView2.setItemHorizontalTranslationEnabled(false);
        if (i10 == 2131365184) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "219768365")) {
                iSurgeon2.surgeon$dispatch("219768365", new Object[]{a0Var, navigationBarItemViewFindItemView});
                return;
            }
            navigationBarItemViewFindItemView.setIconVisibility(4);
            navigationBarItemViewFindItemView.setLargeLabelTextSize(0, 0.0f);
            navigationBarItemViewFindItemView.setSmallLabelTextSize(0, 0.0f);
            navigationBarItemViewFindItemView.setLargeLabelVisibility(4);
            navigationBarItemViewFindItemView.setSmallLabelVisibility(4);
            navigationBarItemViewFindItemView.setTitle(a0Var.f8208e);
            FrameLayout frameLayout = a0Var.f8205b;
            ViewParent parent = frameLayout == null ? null : frameLayout.getParent();
            viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(a0Var.f8205b);
            }
            navigationBarItemViewFindItemView.addView(a0Var.f8205b);
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "2118844877")) {
            return;
        }
        navigationBarItemViewFindItemView.setIconVisibility(0);
        navigationBarItemViewFindItemView.setLargeLabelTextSize(0, a0Var.f8207d);
        navigationBarItemViewFindItemView.setSmallLabelTextSize(0, a0Var.f8207d);
        navigationBarItemViewFindItemView.setLargeLabelVisibility(0);
        navigationBarItemViewFindItemView.setSmallLabelVisibility(0);
        FrameLayout frameLayout2 = a0Var.f8205b;
        ViewParent parent2 = frameLayout2 == null ? null : frameLayout2.getParent();
        viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
        if (viewGroup != null) {
            viewGroup.removeView(a0Var.f8205b);
        }
        NavigationBarItemView navigationBarItemViewFindItemView2 = bottomNavigationView.findItemView(2131365184);
        if (navigationBarItemViewFindItemView2 == null) {
            return;
        }
        navigationBarItemViewFindItemView2.removeView(a0Var.f8205b);
        kotlin.l lVar = kotlin.l.a;
    }

    public static void b(Fragment fragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1678645898")) {
            iSurgeon.surgeon$dispatch("1678645898", new Object[]{fragment, view});
            return;
        }
        kotlin.jvm.internal.i.f(fragment, "$currentFragment");
        IUgcAdapterService iUgcAdapterServiceFindInFeature$default = UgcAdapterServiceFinder.findInFeature$default(UgcAdapterServiceFinder.INSTANCE, false, 1, (Object) null);
        if (iUgcAdapterServiceFindInFeature$default == null) {
            return;
        }
        iUgcAdapterServiceFindInFeature$default.feedPublishClick(fragment);
    }

    public final void c(@Nullable Drawable drawable, @NotNull Fragment fragment) {
        BottomNavigationView bottomNavigationView;
        NavigationBarItemView navigationBarItemViewFindItemView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1067197108")) {
            iSurgeon.surgeon$dispatch("1067197108", new Object[]{this, 2131365184, drawable, fragment});
            return;
        }
        kotlin.jvm.internal.i.f(fragment, "currentFragment");
        if (drawable == null || (navigationBarItemViewFindItemView = (bottomNavigationView = this.f8204a).findItemView(2131365184)) == null) {
            return;
        }
        if (this.f8207d <= 0.0f) {
            this.f8207d = navigationBarItemViewFindItemView.getLargeLabelTextSize();
            bottomNavigationView.getItemTextColor();
            this.f8208e = navigationBarItemViewFindItemView.getLargeLabelText().toString();
        }
        if (this.f8205b == null) {
            View viewInflate = this.f8209f.inflate(2131559053, (ViewGroup) null);
            if (viewInflate == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout");
            }
            FrameLayout frameLayout = (FrameLayout) viewInflate;
            this.f8205b = frameLayout;
            this.f8206c = (RemoteImageView) frameLayout.findViewById(2131363367);
        }
        RemoteImageView remoteImageView = this.f8206c;
        if (remoteImageView != null) {
            remoteImageView.setImageDrawable(drawable);
        }
        navigationBarItemViewFindItemView.removeView(this.f8205b);
        navigationBarItemViewFindItemView.addView(this.f8205b);
        navigationBarItemViewFindItemView.setLargeLabelVisibility(4);
        navigationBarItemViewFindItemView.setSmallLabelVisibility(4);
        navigationBarItemViewFindItemView.setLargeLabelTextSize(0, 0.0f);
        navigationBarItemViewFindItemView.setSmallLabelTextSize(0, 0.0f);
        navigationBarItemViewFindItemView.setIconVisibility(4);
        FrameLayout frameLayout2 = this.f8205b;
        if (frameLayout2 == null) {
            return;
        }
        frameLayout2.setOnClickListener(new av0.k(fragment, 1));
    }

    public final void d(final int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-526774770")) {
            iSurgeon.surgeon$dispatch("-526774770", new Object[]{this, Integer.valueOf(i10)});
        } else {
            if (this.f8205b == null) {
                return;
            }
            final BottomNavigationView bottomNavigationView = this.f8204a;
            bottomNavigationView.postDelayed(new Runnable() { // from class: com.alibaba.aliexpresshd.home.manager.z
                @Override // java.lang.Runnable
                public final void run() {
                    a0.a(bottomNavigationView, this, i10);
                }
            }, 10L);
        }
    }
}
