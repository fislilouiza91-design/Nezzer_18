package androidx.fragment.app;

import android.R;
import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;
import androidx.annotation.AnimRes;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class u {
    @AnimRes
    public static int a(int i12, @NonNull Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i12});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Animation f3227a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Animator f3228b;

        public a(Animation animation) {
            this.f3227a = animation;
            this.f3228b = null;
        }

        public a(Animator animator) {
            this.f3227a = null;
            this.f3228b = animator;
        }
    }

    public static class b extends AnimationSet implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ViewGroup f3229a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final View f3230b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f3231c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f3232d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f3233e;

        public b(@NonNull Animation animation, @NonNull ViewGroup viewGroup, @NonNull View view) {
            super(false);
            this.f3233e = true;
            this.f3229a = viewGroup;
            this.f3230b = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public final boolean getTransformation(long j12, @NonNull Transformation transformation) {
            this.f3233e = true;
            if (this.f3231c) {
                return !this.f3232d;
            }
            if (!super.getTransformation(j12, transformation)) {
                this.f3231c = true;
                androidx.core.view.j0.a(this.f3229a, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z12 = this.f3231c;
            ViewGroup viewGroup = this.f3229a;
            if (z12 || !this.f3233e) {
                viewGroup.endViewTransition(this.f3230b);
                this.f3232d = true;
            } else {
                this.f3233e = false;
                viewGroup.post(this);
            }
        }

        @Override // android.view.animation.Animation
        public final boolean getTransformation(long j12, @NonNull Transformation transformation, float f12) {
            this.f3233e = true;
            if (this.f3231c) {
                return !this.f3232d;
            }
            if (!super.getTransformation(j12, transformation, f12)) {
                this.f3231c = true;
                androidx.core.view.j0.a(this.f3229a, this);
            }
            return true;
        }
    }
}
