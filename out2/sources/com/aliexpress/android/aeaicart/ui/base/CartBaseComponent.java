package com.aliexpress.android.aeaicart.ui.base;

import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.util.TypedValue;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aeaicart.ui.base.CartBaseComponent;
import com.aliexpress.android.aeaicart.viewmodel.a;
import com.taobao.monitor.procedure.ViewToken;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class CartBaseComponent<T extends a> extends st.a<T> {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/base/CartBaseComponent$CartBaseViewHolder;", "Lcom/aliexpress/android/aeaicart/viewmodel/a;", "F", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static abstract class CartBaseViewHolder<F extends a> extends ANCHolder<F> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final int a;

        public CartBaseViewHolder(@NotNull View view) {
            super(view);
            this.a = (int) TypedValue.applyDimension(1, 12.0f, view.getResources().getDisplayMetrics());
            view.setTag(ViewToken.APM_VIEW_TOKEN, "valid_view");
        }

        public static void S(ColorDrawable colorDrawable, ValueAnimator valueAnimator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2147004887")) {
                iSurgeon.surgeon$dispatch("2147004887", new Object[]{colorDrawable, valueAnimator});
                return;
            }
            Object animatedValue = valueAnimator.getAnimatedValue();
            i.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            colorDrawable.setColor(((Integer) animatedValue).intValue());
        }

        public static void T(ColorDrawable colorDrawable, ValueAnimator valueAnimator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1894247447")) {
                iSurgeon.surgeon$dispatch("1894247447", new Object[]{colorDrawable, valueAnimator});
                return;
            }
            Object animatedValue = valueAnimator.getAnimatedValue();
            i.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            colorDrawable.setColor(((Integer) animatedValue).intValue());
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public void U(@Nullable String str, @Nullable View view, @Nullable String str2, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "239288934")) {
                iSurgeon.surgeon$dispatch("239288934", new Object[]{this, str, view, null, Boolean.valueOf(z)});
                return;
            }
            if (view == null || !W()) {
                return;
            }
            final ColorDrawable colorDrawable = new ColorDrawable(-1);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1551984632")) {
                iSurgeon2.surgeon$dispatch("-1551984632", new Object[]{this, Boolean.valueOf(z), colorDrawable});
            } else if (z) {
                int color = Color.parseColor("#FEEBEF");
                ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), -1, Integer.valueOf(color));
                valueAnimatorOfObject.setDuration(1000L);
                valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: mu.d
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        CartBaseComponent.CartBaseViewHolder.T(colorDrawable, valueAnimator);
                    }
                });
                ValueAnimator valueAnimatorOfObject2 = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(color), -1);
                valueAnimatorOfObject2.setStartDelay(2000L);
                valueAnimatorOfObject2.setDuration(1000L);
                valueAnimatorOfObject2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: mu.e
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        CartBaseComponent.CartBaseViewHolder.S(colorDrawable, valueAnimator);
                    }
                });
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playSequentially(valueAnimatorOfObject, valueAnimatorOfObject2);
                animatorSet.start();
            }
            int paddingTop = view.getPaddingTop();
            int paddingBottom = view.getPaddingBottom();
            int i = this.a;
            view.setPadding(i, paddingTop, i, paddingBottom);
            view.setBackground(colorDrawable);
        }

        @Override // com.aliexpress.anc.core.container.vh.ANCHolder
        /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
        public void onBind(@Nullable F f) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2109883230")) {
                iSurgeon.surgeon$dispatch("2109883230", new Object[]{this, f});
                return;
            }
            U(f != null ? f.O0() : null, ((RecyclerView.ViewHolder) this).itemView, null, f != null ? f.S0() : false);
            if (f == null) {
                return;
            }
            f.a1(false);
        }

        public boolean W() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2011831156")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-2011831156", new Object[]{this})).booleanValue();
            }
            return true;
        }
    }
}
