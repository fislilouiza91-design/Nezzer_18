package com.google.android.material.circularreveal;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface b extends CircularRevealHelper.a {

    public static class a implements TypeEvaluator<d> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f45130b = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f45131a = new d();

        @Override // android.animation.TypeEvaluator
        @NonNull
        public final d evaluate(float f12, @NonNull d dVar, @NonNull d dVar2) {
            d dVar3 = dVar;
            d dVar4 = dVar2;
            float f13 = dVar3.f45134a;
            float f14 = 1.0f - f12;
            float f15 = (dVar4.f45134a * f12) + (f13 * f14);
            float f16 = dVar3.f45135b;
            float f17 = (dVar4.f45135b * f12) + (f16 * f14);
            float f18 = dVar3.f45136c;
            float f19 = (f12 * dVar4.f45136c) + (f14 * f18);
            d dVar5 = this.f45131a;
            dVar5.f45134a = f15;
            dVar5.f45135b = f17;
            dVar5.f45136c = f19;
            return dVar5;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.circularreveal.b$b, reason: collision with other inner class name */
    public static class C0374b extends Property<b, d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0374b f45132a = new C0374b(d.class, "circularReveal");

        @Override // android.util.Property
        @Nullable
        public final d get(@NonNull b bVar) {
            return bVar.getRevealInfo();
        }

        @Override // android.util.Property
        public final void set(@NonNull b bVar, @Nullable d dVar) {
            bVar.setRevealInfo(dVar);
        }
    }

    public static class c extends Property<b, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f45133a = new c(Integer.class, "circularRevealScrimColor");

        @Override // android.util.Property
        @NonNull
        public final Integer get(@NonNull b bVar) {
            return Integer.valueOf(bVar.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        public final void set(@NonNull b bVar, @NonNull Integer num) {
            bVar.setCircularRevealScrimColor(num.intValue());
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f45134a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f45135b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f45136c;

        public d() {
        }

        public d(float f12, float f13, float f14) {
            this.f45134a = f12;
            this.f45135b = f13;
            this.f45136c = f14;
        }

        public d(@NonNull d dVar) {
            this(dVar.f45134a, dVar.f45135b, dVar.f45136c);
        }
    }

    void buildCircularRevealCache();

    void destroyCircularRevealCache();

    @ColorInt
    int getCircularRevealScrimColor();

    @Nullable
    d getRevealInfo();

    void setCircularRevealOverlayDrawable(@Nullable Drawable drawable);

    void setCircularRevealScrimColor(@ColorInt int i12);

    void setRevealInfo(@Nullable d dVar);
}
