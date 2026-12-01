package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n {
    public final Context a;

    @NonNull
    public final TextInputLayout b;
    public LinearLayout c;
    public int d;
    public FrameLayout e;

    @Nullable
    public AnimatorSet f;
    public final float g;
    public int h;
    public int i;

    @Nullable
    public CharSequence j;
    public boolean k;

    @Nullable
    public AppCompatTextView l;

    @Nullable
    public CharSequence m;
    public int n;

    @Nullable
    public ColorStateList o;
    public CharSequence p;
    public boolean q;

    @Nullable
    public AppCompatTextView r;
    public int s;

    @Nullable
    public ColorStateList t;
    public Typeface u;

    public class a extends AnimatorListenerAdapter {
        public final /* synthetic */ int a;
        public final /* synthetic */ TextView b;
        public final /* synthetic */ int c;
        public final /* synthetic */ TextView d;

        public a(int i, TextView textView, int i2, TextView textView2) {
            this.a = i;
            this.b = textView;
            this.c = i2;
            this.d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            AppCompatTextView appCompatTextView;
            int i = this.a;
            n nVar = n.this;
            nVar.h = i;
            nVar.f = null;
            TextView textView = this.b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.c == 1 && (appCompatTextView = nVar.l) != null) {
                    appCompatTextView.setText(null);
                }
            }
            TextView textView2 = this.d;
            if (textView2 != null) {
                textView2.setTranslationY(BitmapDescriptorFactory.HUE_RED);
                textView2.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            TextView textView = this.d;
            if (textView != null) {
                textView.setVisibility(0);
            }
        }
    }

    public n(@NonNull TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.a = context;
        this.b = textInputLayout;
        this.g = context.getResources().getDimensionPixelSize(2131165577);
    }

    public final void a(AppCompatTextView appCompatTextView, int i) {
        if (this.c == null && this.e == null) {
            Context context = this.a;
            LinearLayout linearLayout = new LinearLayout(context);
            this.c = linearLayout;
            linearLayout.setOrientation(0);
            LinearLayout linearLayout2 = this.c;
            TextInputLayout textInputLayout = this.b;
            textInputLayout.addView(linearLayout2, -1, -2);
            this.e = new FrameLayout(context);
            this.c.addView(this.e, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (textInputLayout.getEditText() != null) {
                b();
            }
        }
        if (i == 0 || i == 1) {
            this.e.setVisibility(0);
            this.e.addView(appCompatTextView);
        } else {
            this.c.addView((View) appCompatTextView, (ViewGroup.LayoutParams) new LinearLayout.LayoutParams(-2, -2));
        }
        this.c.setVisibility(0);
        this.d++;
    }

    public final void b() {
        if (this.c != null) {
            TextInputLayout textInputLayout = this.b;
            if (textInputLayout.getEditText() != null) {
                EditText editText = textInputLayout.getEditText();
                Context context = this.a;
                boolean zE = lj1.c.e(context);
                LinearLayout linearLayout = this.c;
                WeakHashMap weakHashMap = ViewCompat.a;
                int iF = ViewCompat.e.f(editText);
                if (zE) {
                    iF = context.getResources().getDimensionPixelSize(2131166010);
                }
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(2131166009);
                if (zE) {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(2131166011);
                }
                int iE = ViewCompat.e.e(editText);
                if (zE) {
                    iE = context.getResources().getDimensionPixelSize(2131166010);
                }
                ViewCompat.e.k(linearLayout, iF, dimensionPixelSize, iE, 0);
            }
        }
    }

    public final void c() {
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public final void d(@NonNull ArrayList arrayList, boolean z, @Nullable AppCompatTextView appCompatTextView, int i, int i2, int i3) {
        if (appCompatTextView == null || !z) {
            return;
        }
        if (i == i3 || i == i2) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(appCompatTextView, (Property<AppCompatTextView, Float>) View.ALPHA, i3 == i ? 1.0f : BitmapDescriptorFactory.HUE_RED);
            objectAnimatorOfFloat.setDuration(167L);
            objectAnimatorOfFloat.setInterpolator(aj1.a.a);
            arrayList.add(objectAnimatorOfFloat);
            if (i3 == i) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(appCompatTextView, (Property<AppCompatTextView, Float>) View.TRANSLATION_Y, -this.g, BitmapDescriptorFactory.HUE_RED);
                objectAnimatorOfFloat2.setDuration(217L);
                objectAnimatorOfFloat2.setInterpolator(aj1.a.d);
                arrayList.add(objectAnimatorOfFloat2);
            }
        }
    }

    public final boolean e() {
        return (this.i != 1 || this.l == null || TextUtils.isEmpty(this.j)) ? false : true;
    }

    @Nullable
    public final TextView f(int i) {
        if (i == 1) {
            return this.l;
        }
        if (i != 2) {
            return null;
        }
        return this.r;
    }

    public final void g() {
        this.j = null;
        c();
        if (this.h == 1) {
            if (!this.q || TextUtils.isEmpty(this.p)) {
                this.i = 0;
            } else {
                this.i = 2;
            }
        }
        j(this.h, this.i, i(this.l, null));
    }

    public final void h(AppCompatTextView appCompatTextView, int i) {
        FrameLayout frameLayout;
        LinearLayout linearLayout = this.c;
        if (linearLayout == null) {
            return;
        }
        if ((i == 0 || i == 1) && (frameLayout = this.e) != null) {
            frameLayout.removeView(appCompatTextView);
        } else {
            linearLayout.removeView(appCompatTextView);
        }
        int i2 = this.d - 1;
        this.d = i2;
        LinearLayout linearLayout2 = this.c;
        if (i2 == 0) {
            linearLayout2.setVisibility(8);
        }
    }

    public final boolean i(@Nullable AppCompatTextView appCompatTextView, @Nullable CharSequence charSequence) {
        WeakHashMap weakHashMap = ViewCompat.a;
        TextInputLayout textInputLayout = this.b;
        if (ViewCompat.g.c(textInputLayout) && textInputLayout.isEnabled()) {
            return (this.i == this.h && appCompatTextView != null && TextUtils.equals(appCompatTextView.getText(), charSequence)) ? false : true;
        }
        return false;
    }

    public final void j(int i, int i2, boolean z) {
        n nVar;
        TextView textViewF;
        TextView textViewF2;
        if (i == i2) {
            return;
        }
        if (z) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f = animatorSet;
            ArrayList arrayList = new ArrayList();
            nVar = this;
            nVar.d(arrayList, this.q, this.r, 2, i, i2);
            nVar.d(arrayList, nVar.k, nVar.l, 1, i, i2);
            aj1.b.a(animatorSet, arrayList);
            animatorSet.addListener(nVar.new a(i2, f(i), i, f(i2)));
            animatorSet.start();
        } else {
            nVar = this;
            if (i != i2) {
                if (i2 != 0 && (textViewF2 = f(i2)) != null) {
                    textViewF2.setVisibility(0);
                    textViewF2.setAlpha(1.0f);
                }
                if (i != 0 && (textViewF = f(i)) != null) {
                    textViewF.setVisibility(4);
                    if (i == 1) {
                        textViewF.setText((CharSequence) null);
                    }
                }
                nVar.h = i2;
            }
        }
        TextInputLayout textInputLayout = nVar.b;
        textInputLayout.updateEditTextBackground();
        textInputLayout.updateLabelState(z);
        textInputLayout.updateTextInputBoxState();
    }
}
