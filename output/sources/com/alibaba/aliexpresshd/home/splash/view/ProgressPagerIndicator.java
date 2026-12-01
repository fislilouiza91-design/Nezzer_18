package com.alibaba.aliexpresshd.home.splash.view;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Application;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.k;
import androidx.fragment.app.g0;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.aliexpresshd.home.splash.a0;
import com.alibaba.aliexpresshd.home.splash.j;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.service.app.BaseApplication;
import com.aliexpress.service.utils.l;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ProgressPagerIndicator extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LayoutInflater f10555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewPager f10556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f10559e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ValueAnimator f10560f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10561g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e f10562h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f10563i;

    public class a extends ViewPager.k {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f10564a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ SplashScreen.Screen f10565b;

        public a(int i12, SplashScreen.Screen screen) {
            this.f10564a = i12;
            this.f10565b = screen;
        }

        @Override // androidx.viewpager.widget.ViewPager.k, androidx.viewpager.widget.ViewPager.h
        public final void onPageScrollStateChanged(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "931032435")) {
                iSurgeon.surgeon$dispatch("931032435", new Object[]{this, Integer.valueOf(i12)});
                return;
            }
            ProgressPagerIndicator progressPagerIndicator = ProgressPagerIndicator.this;
            if (i12 == 2 || i12 == 1) {
                ProgressPagerIndicator.access$200(progressPagerIndicator);
            } else {
                ProgressPagerIndicator.access$300(progressPagerIndicator);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageSelected(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "527429758")) {
                iSurgeon.surgeon$dispatch("527429758", new Object[]{this, Integer.valueOf(i12)});
            } else {
                ProgressPagerIndicator.access$000(ProgressPagerIndicator.this, i12);
                ProgressPagerIndicator.c(i12, this.f10564a, this.f10565b);
            }
        }
    }

    public class b implements BaseApplication.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ BaseApplication f10567a;

        public b(BaseApplication baseApplication) {
            this.f10567a = baseApplication;
        }

        @Override // com.aliexpress.service.app.BaseApplication.c
        public final void onApplicationEnterBackground(Application application) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1080378361")) {
                iSurgeon.surgeon$dispatch("-1080378361", new Object[]{this, application});
                return;
            }
            ProgressPagerIndicator progressPagerIndicator = ProgressPagerIndicator.this;
            if (progressPagerIndicator.f10563i) {
                this.f10567a.unregisterApplicationCallbacks(this);
            } else {
                ProgressPagerIndicator.access$200(progressPagerIndicator);
            }
        }

        @Override // com.aliexpress.service.app.BaseApplication.c
        public final void onApplicationEnterForeground(Application application) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1095594340")) {
                iSurgeon.surgeon$dispatch("-1095594340", new Object[]{this, application});
                return;
            }
            ProgressPagerIndicator progressPagerIndicator = ProgressPagerIndicator.this;
            if (progressPagerIndicator.f10563i) {
                this.f10567a.unregisterApplicationCallbacks(this);
            } else {
                ProgressPagerIndicator.access$300(progressPagerIndicator);
            }
        }
    }

    public class c implements ValueAnimator.AnimatorUpdateListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-126505660")) {
                iSurgeon.surgeon$dispatch("-126505660", new Object[]{this, valueAnimator});
                return;
            }
            ProgressPagerIndicator progressPagerIndicator = ProgressPagerIndicator.this;
            if (progressPagerIndicator.f10563i) {
                return;
            }
            ((ProgressBar) progressPagerIndicator.f10559e.get(progressPagerIndicator.f10556b.getCurrentItem())).setProgress(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    public class d implements Animator.AnimatorListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f10570a = false;

        public d() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-456317187")) {
                iSurgeon.surgeon$dispatch("-456317187", new Object[]{this, animator});
            } else {
                this.f10570a = true;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-327893678")) {
                iSurgeon.surgeon$dispatch("-327893678", new Object[]{this, animator});
                return;
            }
            if (this.f10570a) {
                return;
            }
            ProgressPagerIndicator progressPagerIndicator = ProgressPagerIndicator.this;
            if (progressPagerIndicator.f10563i) {
                return;
            }
            int currentItem = progressPagerIndicator.f10556b.getCurrentItem();
            progressPagerIndicator.f10556b.setCurrentItem(currentItem + 1, true);
            if (currentItem != progressPagerIndicator.f10557c - 1 || progressPagerIndicator.f10562h == null) {
                return;
            }
            j jVar = (j) progressPagerIndicator.f10562h;
            a0.j(jVar.f10501a, jVar.f10502b);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1857258428")) {
                iSurgeon.surgeon$dispatch("1857258428", new Object[]{this, animator});
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1277353515")) {
                iSurgeon.surgeon$dispatch("1277353515", new Object[]{this, animator});
            }
        }
    }

    public interface e {
    }

    public ProgressPagerIndicator(@NonNull Context context) {
        super(context);
        this.f10559e = new ArrayList();
        this.f10561g = false;
        this.f10563i = false;
        a(context);
    }

    public static void access$000(ProgressPagerIndicator progressPagerIndicator, int i12) {
        int i13;
        progressPagerIndicator.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2141015219")) {
            iSurgeon.surgeon$dispatch("-2141015219", new Object[]{progressPagerIndicator, Integer.valueOf(i12)});
            return;
        }
        l.a("AESplash.ProgressPagerIndicator", "startNewAnimator position: ", Integer.valueOf(i12));
        try {
            progressPagerIndicator.f10560f.cancel();
            while (true) {
                ArrayList arrayList = progressPagerIndicator.f10559e;
                if (i13 >= arrayList.size()) {
                    try {
                        progressPagerIndicator.f10560f = progressPagerIndicator.b();
                        return;
                    } catch (Exception e12) {
                        l.b("AESplash.ProgressPagerIndicator", "startNewAnimator occur exception", e12, new Object[0]);
                        return;
                    }
                }
                ProgressBar progressBar = (ProgressBar) arrayList.get(i13);
                if (i13 > i12) {
                    progressBar.setProgress(0);
                } else {
                    progressBar.setProgress(progressBar.getMax());
                }
                i13++;
            }
        } catch (Exception e13) {
            l.b("AESplash.ProgressPagerIndicator", "startNewAnimator occur exception", e13, new Object[0]);
        }
        i13 = 0;
    }

    public static void access$200(ProgressPagerIndicator progressPagerIndicator) {
        progressPagerIndicator.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1850930926")) {
            iSurgeon.surgeon$dispatch("-1850930926", new Object[]{progressPagerIndicator});
            return;
        }
        if (progressPagerIndicator.f10561g) {
            return;
        }
        progressPagerIndicator.f10561g = true;
        l.e("AESplash.ProgressPagerIndicator", "pauseAnimator", new Object[0]);
        ValueAnimator valueAnimator = progressPagerIndicator.f10560f;
        if (valueAnimator == null || !valueAnimator.isStarted()) {
            return;
        }
        try {
            progressPagerIndicator.f10560f.pause();
        } catch (Exception e12) {
            l.b("AESplash.ProgressPagerIndicator", "pauseAnimator occur exception", e12, new Object[0]);
        }
    }

    public static void access$300(ProgressPagerIndicator progressPagerIndicator) {
        progressPagerIndicator.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1496788409")) {
            iSurgeon.surgeon$dispatch("-1496788409", new Object[]{progressPagerIndicator});
            return;
        }
        if (progressPagerIndicator.f10561g) {
            progressPagerIndicator.f10561g = false;
            l.e("AESplash.ProgressPagerIndicator", "resumeAnimator", new Object[0]);
            ValueAnimator valueAnimator = progressPagerIndicator.f10560f;
            if (valueAnimator == null || !valueAnimator.isPaused()) {
                return;
            }
            try {
                progressPagerIndicator.f10560f.resume();
            } catch (Exception e12) {
                l.b("AESplash.ProgressPagerIndicator", "pauseAnimator occur exception", e12, new Object[0]);
            }
        }
    }

    public static void c(int i12, int i13, SplashScreen.Screen screen) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1197379981")) {
            iSurgeon.surgeon$dispatch("-1197379981", new Object[]{Integer.valueOf(i12), Integer.valueOf(i13), screen});
            return;
        }
        HashMap<String, String> mapB = k.b("splash_screen_type", "onboarding");
        mapB.put("image_num", String.valueOf(i13));
        mapB.put("image_order", String.valueOf(i12 + 1));
        a0.O.d(SplashScreen.track.DISPLAY, screen, mapB);
    }

    public final void a(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1606242493")) {
            iSurgeon.surgeon$dispatch("1606242493", new Object[]{this, context});
            return;
        }
        setOrientation(0);
        setGravity(17);
        setDescendantFocusability(262144);
        this.f10555a = LayoutInflater.from(context);
    }

    public final ValueAnimator b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1849574159")) {
            return (ValueAnimator) iSurgeon.surgeon$dispatch("-1849574159", new Object[]{this});
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(100);
        valueAnimatorOfInt.setDuration(this.f10558d);
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.addUpdateListener(new c());
        valueAnimatorOfInt.addListener(new d());
        valueAnimatorOfInt.start();
        this.f10561g = false;
        return valueAnimatorOfInt;
    }

    public void init(SplashScreen.Screen screen, ViewPager viewPager, int i12, int i13, e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1061423595")) {
            iSurgeon.surgeon$dispatch("1061423595", new Object[]{this, screen, viewPager, Integer.valueOf(i12), Integer.valueOf(i13), eVar});
            return;
        }
        if (i12 <= 0) {
            return;
        }
        for (int i14 = 0; i14 < i12; i14++) {
            View viewInflate = this.f10555a.inflate(2131560928, (ViewGroup) this, false);
            this.f10559e.add((ProgressBar) viewInflate.findViewById(2131368443));
            addView(viewInflate);
            if (i14 != i12 - 1) {
                Space space = new Space(getContext());
                space.setLayoutParams(new LinearLayout.LayoutParams(com.aliexpress.service.utils.a.a(getContext(), 4.0f), 1));
                addView(space);
            }
        }
        this.f10556b = viewPager;
        this.f10557c = i12;
        this.f10558d = i13 * 1000;
        this.f10562h = eVar;
        c(0, i12, screen);
        this.f10556b.addOnPageChangeListener(new a(i12, screen));
        this.f10560f = b();
        AEApp aEApp = com.aidc.immortal.a.f8351a;
        if (g0.b(aEApp)) {
            aEApp.registerApplicationCallbacks(new b(aEApp));
        }
    }

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1835669300")) {
            iSurgeon.surgeon$dispatch("1835669300", new Object[]{this});
            return;
        }
        this.f10563i = true;
        try {
            this.f10560f.cancel();
        } catch (Exception e12) {
            l.b("AESplash.ProgressPagerIndicator", "onDestroy occur exception", e12, new Object[0]);
        }
    }

    public ProgressPagerIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10559e = new ArrayList();
        this.f10561g = false;
        this.f10563i = false;
        a(context);
    }

    public ProgressPagerIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f10559e = new ArrayList();
        this.f10561g = false;
        this.f10563i = false;
        a(context);
    }
}
