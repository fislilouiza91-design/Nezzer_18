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
    public static int a(int i10, @NonNull Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i10});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Animation f2699a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Animator f2700b;

        public a(Animation animation) {
            this.f2699a = animation;
            this.f2700b = null;
        }

        public a(Animator animator) {
            this.f2699a = null;
            this.f2700b = animator;
        }
    }

    public static class b extends AnimationSet implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ViewGroup f2701a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final View f2702b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f2703c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f2704d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f2705e;

        public b(@NonNull Animation animation, @NonNull ViewGroup viewGroup, @NonNull View view) {
            super(false);
            this.f2705e = true;
            this.f2701a = viewGroup;
            this.f2702b = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public final boolean getTransformation(long j10, @NonNull Transformation transformation) {
            this.f2705e = true;
            if (this.f2703c) {
                return !this.f2704d;
            }
            if (!super.getTransformation(j10, transformation)) {
                this.f2703c = true;
                androidx.core.view.j0.a(this.f2701a, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z10 = this.f2703c;
            ViewGroup viewGroup = this.f2701a;
            if (z10 || !this.f2705e) {
                viewGroup.endViewTransition(this.f2702b);
                this.f2704d = true;
            } else {
                this.f2705e = false;
                viewGroup.post(this);
            }
        }

        @Override // android.view.animation.Animation
        public final boolean getTransformation(long j10, @NonNull Transformation transformation, float f10) {
            this.f2705e = true;
            if (this.f2703c) {
                return !this.f2704d;
            }
            if (!super.getTransformation(j10, transformation, f10)) {
                this.f2703c = true;
                androidx.core.view.j0.a(this.f2701a, this);
            }
            return true;
        }
    }
}
