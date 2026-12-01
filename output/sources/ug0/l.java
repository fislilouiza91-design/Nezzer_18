package ug0;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a extends Property<View, Float> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.util.Property
        public final Float get(View view) {
            View view2 = view;
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2055123556") ? (Float) iSurgeon.surgeon$dispatch("-2055123556", new Object[]{this, view2}) : Float.valueOf(view2.getAlpha());
        }

        @Override // android.util.Property
        public final void set(View view, Float f12) {
            View view2 = view;
            Float f13 = f12;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "8000090")) {
                iSurgeon.surgeon$dispatch("8000090", new Object[]{this, view2, f13});
            } else {
                view2.setAlpha(f13.floatValue());
            }
        }
    }

    public static void a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-887326860")) {
            iSurgeon.surgeon$dispatch("-887326860", new Object[]{view});
            return;
        }
        Object tag = view.getTag(2131368473);
        if (tag instanceof Animator) {
            Animator animator = (Animator) tag;
            if (animator.isRunning()) {
                animator.cancel();
            }
            view.setTag(2131368473, null);
        }
    }

    public static void b(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "506527366")) {
            iSurgeon.surgeon$dispatch("506527366", new Object[]{view});
        } else if (view != null) {
            a(view);
            view.setVisibility(8);
        }
    }

    public static void c(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1171350727")) {
            iSurgeon.surgeon$dispatch("1171350727", new Object[]{view});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1336703939")) {
            iSurgeon2.surgeon$dispatch("1336703939", new Object[]{view, null, null});
            return;
        }
        if (view == null) {
            return;
        }
        if (view.getVisibility() != 0) {
            view.setVisibility(0);
        }
        a(view);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, new a(Float.class, "AlphaProperty"), 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.addListener(new k(view, objectAnimatorOfFloat));
        objectAnimatorOfFloat.start();
    }
}
