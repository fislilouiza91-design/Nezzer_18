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
    public LayoutInflater f8448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewPager f8449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f8452e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ValueAnimator f8453f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8454g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e f8455h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f8456i;

    public class a extends ViewPager.k {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f8457a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ SplashScreen.Screen f8458b;

        public a(int i10, SplashScreen.Screen screen) {
            this.f8457a = i10;
            this.f8458b = screen;
        }

        @Override // androidx.viewpager.widget.ViewPager.k, androidx.viewpager.widget.ViewPager.h
        public final void onPageScrollStateChanged(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "931032435")) {
                iSurgeon.surgeon$dispatch("931032435", new Object[]{this, Integer.valueOf(i10)});
                return;
            }
            ProgressPagerIndicator progressPagerIndicator = ProgressPagerIndicator.this;
            if (i10 == 2 || i10 == 1) {
                ProgressPagerIndicator.access$200(progressPagerIndicator);
            } else {
                ProgressPagerIndicator.access$300(progressPagerIndicator);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageSelected(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "527429758")) {
                iSurgeon.surgeon$dispatch("527429758", new Object[]{this, Integer.valueOf(i10)});
            } else {
                ProgressPagerIndicator.access$000(ProgressPagerIndicator.this, i10);
                ProgressPagerIndicator.c(i10, this.f8457a, this.f8458b);
            }
        }
    }

    public class b implements BaseApplication.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ BaseApplication f8460a;

        public b(BaseApplication baseApplication) {
            this.f8460a = baseApplication;
        }

        public final void onApplicationEnterBackground(Application application) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1080378361")) {
                iSurgeon.surgeon$dispatch("-1080378361", new Object[]{this, application});
                return;
            }
            ProgressPagerIndicator progressPagerIndicator = ProgressPagerIndicator.this;
            if (progressPagerIndicator.f8456i) {
                this.f8460a.unregisterApplicationCallbacks(this);
            } else {
                ProgressPagerIndicator.access$200(progressPagerIndicator);
            }
        }

        public final void onApplicationEnterForeground(Application application) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1095594340")) {
                iSurgeon.surgeon$dispatch("-1095594340", new Object[]{this, application});
                return;
            }
            ProgressPagerIndicator progressPagerIndicator = ProgressPagerIndicator.this;
            if (progressPagerIndicator.f8456i) {
                this.f8460a.unregisterApplicationCallbacks(this);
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
            if (progressPagerIndicator.f8456i) {
                return;
            }
            ((ProgressBar) progressPagerIndicator.f8452e.get(progressPagerIndicator.f8449b.getCurrentItem())).setProgress(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    public class d implements Animator.AnimatorListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f8463a = false;

        public d() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-456317187")) {
                iSurgeon.surgeon$dispatch("-456317187", new Object[]{this, animator});
            } else {
                this.f8463a = true;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-327893678")) {
                iSurgeon.surgeon$dispatch("-327893678", new Object[]{this, animator});
                return;
            }
            if (this.f8463a) {
                return;
            }
            ProgressPagerIndicator progressPagerIndicator = ProgressPagerIndicator.this;
            if (progressPagerIndicator.f8456i) {
                return;
            }
            int currentItem = progressPagerIndicator.f8449b.getCurrentItem();
            progressPagerIndicator.f8449b.setCurrentItem(currentItem + 1, true);
            if (currentItem != progressPagerIndicator.f8450c - 1 || progressPagerIndicator.f8455h == null) {
                return;
            }
            j jVar = (j) progressPagerIndicator.f8455h;
            a0.j(jVar.f8394a, jVar.f8395b);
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
        this.f8452e = new ArrayList();
        this.f8454g = false;
        this.f8456i = false;
        a(context);
    }

    public static void access$000(ProgressPagerIndicator progressPagerIndicator, int i10) {
        int i11;
        progressPagerIndicator.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2141015219")) {
            iSurgeon.surgeon$dispatch("-2141015219", new Object[]{progressPagerIndicator, Integer.valueOf(i10)});
            return;
        }
        l.a("AESplash.ProgressPagerIndicator", "startNewAnimator position: ", new Object[]{Integer.valueOf(i10)});
        try {
            progressPagerIndicator.f8453f.cancel();
            while (true) {
                ArrayList arrayList = progressPagerIndicator.f8452e;
                if (i11 >= arrayList.size()) {
                    try {
                        progressPagerIndicator.f8453f = progressPagerIndicator.b();
                        return;
                    } catch (Exception e10) {
                        l.b("AESplash.ProgressPagerIndicator", "startNewAnimator occur exception", e10, new Object[0]);
                        return;
                    }
                }
                ProgressBar progressBar = (ProgressBar) arrayList.get(i11);
                if (i11 > i10) {
                    progressBar.setProgress(0);
                } else {
                    progressBar.setProgress(progressBar.getMax());
                }
                i11++;
            }
        } catch (Exception e11) {
            l.b("AESplash.ProgressPagerIndicator", "startNewAnimator occur exception", e11, new Object[0]);
        }
        i11 = 0;
    }

    public static void access$200(ProgressPagerIndicator progressPagerIndicator) {
        progressPagerIndicator.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1850930926")) {
            iSurgeon.surgeon$dispatch("-1850930926", new Object[]{progressPagerIndicator});
            return;
        }
        if (progressPagerIndicator.f8454g) {
            return;
        }
        progressPagerIndicator.f8454g = true;
        l.e("AESplash.ProgressPagerIndicator", "pauseAnimator", new Object[0]);
        ValueAnimator valueAnimator = progressPagerIndicator.f8453f;
        if (valueAnimator == null || !valueAnimator.isStarted()) {
            return;
        }
        try {
            progressPagerIndicator.f8453f.pause();
        } catch (Exception e10) {
            l.b("AESplash.ProgressPagerIndicator", "pauseAnimator occur exception", e10, new Object[0]);
        }
    }

    public static void access$300(ProgressPagerIndicator progressPagerIndicator) {
        progressPagerIndicator.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1496788409")) {
            iSurgeon.surgeon$dispatch("-1496788409", new Object[]{progressPagerIndicator});
            return;
        }
        if (progressPagerIndicator.f8454g) {
            progressPagerIndicator.f8454g = false;
            l.e("AESplash.ProgressPagerIndicator", "resumeAnimator", new Object[0]);
            ValueAnimator valueAnimator = progressPagerIndicator.f8453f;
            if (valueAnimator == null || !valueAnimator.isPaused()) {
                return;
            }
            try {
                progressPagerIndicator.f8453f.resume();
            } catch (Exception e10) {
                l.b("AESplash.ProgressPagerIndicator", "pauseAnimator occur exception", e10, new Object[0]);
            }
        }
    }

    public static void c(int i10, int i11, SplashScreen.Screen screen) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1197379981")) {
            iSurgeon.surgeon$dispatch("-1197379981", new Object[]{Integer.valueOf(i10), Integer.valueOf(i11), screen});
            return;
        }
        HashMap<String, String> mapB = k.b("splash_screen_type", "onboarding");
        mapB.put("image_num", String.valueOf(i11));
        mapB.put("image_order", String.valueOf(i10 + 1));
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
        this.f8448a = LayoutInflater.from(context);
    }

    public final ValueAnimator b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1849574159")) {
            return (ValueAnimator) iSurgeon.surgeon$dispatch("-1849574159", new Object[]{this});
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(100);
        valueAnimatorOfInt.setDuration(this.f8451d);
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.addUpdateListener(new c());
        valueAnimatorOfInt.addListener(new d());
        valueAnimatorOfInt.start();
        this.f8454g = false;
        return valueAnimatorOfInt;
    }

    public void init(SplashScreen.Screen screen, ViewPager viewPager, int i10, int i11, e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1061423595")) {
            iSurgeon.surgeon$dispatch("1061423595", new Object[]{this, screen, viewPager, Integer.valueOf(i10), Integer.valueOf(i11), eVar});
            return;
        }
        if (i10 <= 0) {
            return;
        }
        for (int i12 = 0; i12 < i10; i12++) {
            View viewInflate = this.f8448a.inflate(2131560928, (ViewGroup) this, false);
            this.f8452e.add((ProgressBar) viewInflate.findViewById(2131368443));
            addView(viewInflate);
            if (i12 != i10 - 1) {
                Space space = new Space(getContext());
                space.setLayoutParams(new LinearLayout.LayoutParams(com.aliexpress.service.utils.a.a(getContext(), 4.0f), 1));
                addView(space);
            }
        }
        this.f8449b = viewPager;
        this.f8450c = i10;
        this.f8451d = i11 * 1000;
        this.f8455h = eVar;
        c(0, i10, screen);
        this.f8449b.addOnPageChangeListener(new a(i10, screen));
        this.f8453f = b();
        AEApp aEApp = com.aidc.immortal.a.f6247a;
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
        this.f8456i = true;
        try {
            this.f8453f.cancel();
        } catch (Exception e10) {
            l.b("AESplash.ProgressPagerIndicator", "onDestroy occur exception", e10, new Object[0]);
        }
    }

    public ProgressPagerIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8452e = new ArrayList();
        this.f8454g = false;
        this.f8456i = false;
        a(context);
    }

    public ProgressPagerIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f8452e = new ArrayList();
        this.f8454g = false;
        this.f8456i = false;
        a(context);
    }
}
