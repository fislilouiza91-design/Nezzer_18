package com.aliexpress.android.moduleaisku.ui.view;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.moduleaisku.ui.component.AISkuFoldableTextViewUS;
import com.aliexpress.service.utils.l;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final View a;
    public final boolean b;
    public final boolean c;
    public final int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public final RemoteImageView k;
    public final RecyclerView l;
    public final View m;

    @Nullable
    public AISkuFoldableTextViewUS n;
    public final ValueAnimator o;
    public final ValueAnimator p;

    public static final class a implements Animator.AnimatorListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "96934382")) {
                iSurgeon.surgeon$dispatch("96934382", new Object[]{this, animator});
            } else {
                kotlin.jvm.internal.i.f(animator, "animator");
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-195815423")) {
                iSurgeon.surgeon$dispatch("-195815423", new Object[]{this, animator});
                return;
            }
            kotlin.jvm.internal.i.f(animator, "animator");
            j jVar = j.this;
            RemoteImageView remoteImageViewA = jVar.a();
            if (remoteImageViewA != null) {
                remoteImageViewA.setVisibility(8);
            }
            RecyclerView recyclerViewB = jVar.b();
            if (recyclerViewB != null) {
                recyclerViewB.setVisibility(8);
            }
            View viewD = jVar.d();
            if (viewD != null) {
                viewD.setVisibility(0);
            }
            View viewE = jVar.e();
            if (viewE == null) {
                return;
            }
            viewE.setVisibility(8);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1884457299")) {
                iSurgeon.surgeon$dispatch("-1884457299", new Object[]{this, animator});
            } else {
                kotlin.jvm.internal.i.f(animator, "animator");
            }
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0059  */
        /* JADX WARN: Code duplicated, block: B:27:0x0072  */
        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(@NotNull Animator animator) {
            int i;
            int i2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-644462310")) {
                iSurgeon.surgeon$dispatch("-644462310", new Object[]{this, animator});
                return;
            }
            kotlin.jvm.internal.i.f(animator, "animator");
            j jVar = j.this;
            jVar.g = (int) (((double) com.aliexpress.service.utils.a.i(jVar.a.getContext())) * 0.7d);
            RemoteImageView remoteImageViewA = jVar.a();
            jVar.h = remoteImageViewA != null ? remoteImageViewA.getHeight() : 0;
            RemoteImageView remoteImageViewA2 = jVar.a();
            Object objValueOf = null;
            if (remoteImageViewA2 != null) {
                ViewGroup.LayoutParams layoutParams = remoteImageViewA2.getLayoutParams();
                if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                    layoutParams = null;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams != null) {
                    i = marginLayoutParams.leftMargin;
                } else {
                    i = 0;
                }
            } else {
                i = 0;
            }
            jVar.i = i;
            RemoteImageView remoteImageViewA3 = jVar.a();
            if (remoteImageViewA3 != null) {
                ViewGroup.LayoutParams layoutParams2 = remoteImageViewA3.getLayoutParams();
                if (!(layoutParams2 instanceof ViewGroup.MarginLayoutParams)) {
                    layoutParams2 = null;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                if (marginLayoutParams2 != null) {
                    i2 = marginLayoutParams2.rightMargin;
                } else {
                    i2 = 0;
                }
            } else {
                i2 = 0;
            }
            jVar.j = i2;
            StringBuilder sb = new StringBuilder("startAnimate: ");
            RemoteImageView remoteImageViewA4 = jVar.a();
            if (remoteImageViewA4 != null) {
                ViewGroup.LayoutParams layoutParams3 = remoteImageViewA4.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) (layoutParams3 instanceof ViewGroup.MarginLayoutParams ? layoutParams3 : null);
                objValueOf = Integer.valueOf(marginLayoutParams3 != null ? marginLayoutParams3.leftMargin : 0);
            }
            sb.append(objValueOf);
            sb.append(' ');
            ViewGroup.LayoutParams layoutParams4 = jVar.a().getLayoutParams();
            kotlin.jvm.internal.i.d(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            sb.append(((ViewGroup.MarginLayoutParams) layoutParams4).leftMargin);
            l.e("ImageHeaderAnimate", sb.toString(), new Object[0]);
            RemoteImageView remoteImageViewA5 = jVar.a();
            if (remoteImageViewA5 != null) {
                remoteImageViewA5.setVisibility(0);
            }
            RecyclerView recyclerViewB = jVar.b();
            if (recyclerViewB == null) {
                return;
            }
            recyclerViewB.setVisibility(8);
        }
    }

    public static final class b implements Animator.AnimatorListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-459157506")) {
                iSurgeon.surgeon$dispatch("-459157506", new Object[]{this, animator});
            } else {
                kotlin.jvm.internal.i.f(animator, "animator");
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "622042097")) {
                iSurgeon.surgeon$dispatch("622042097", new Object[]{this, animator});
                return;
            }
            kotlin.jvm.internal.i.f(animator, "animator");
            j jVar = j.this;
            RemoteImageView remoteImageViewA = jVar.a();
            if (remoteImageViewA != null) {
                remoteImageViewA.setVisibility(8);
            }
            RecyclerView recyclerViewB = jVar.b();
            if (recyclerViewB != null) {
                recyclerViewB.setVisibility(0);
            }
            View viewD = jVar.d();
            if (viewD != null) {
                viewD.setVisibility(8);
            }
            View viewE = jVar.e();
            if (viewE == null) {
                return;
            }
            viewE.setVisibility(0);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1854418109")) {
                iSurgeon.surgeon$dispatch("1854418109", new Object[]{this, animator});
            } else {
                kotlin.jvm.internal.i.f(animator, "animator");
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-662400758")) {
                iSurgeon.surgeon$dispatch("-662400758", new Object[]{this, animator});
                return;
            }
            kotlin.jvm.internal.i.f(animator, "animator");
            j jVar = j.this;
            jVar.g = jVar.b ? com.aliexpress.service.utils.a.a(jVar.a.getContext(), 30.0f) : com.aliexpress.service.utils.a.a(jVar.a.getContext(), 40.0f);
            jVar.h = com.aliexpress.service.utils.a.a(jVar.a.getContext(), 40.0f);
            jVar.i = com.aliexpress.service.utils.a.a(jVar.a.getContext(), 12.0f);
            jVar.j = com.aliexpress.service.utils.a.a(jVar.a.getContext(), 12.0f);
            RemoteImageView remoteImageViewA = jVar.a();
            if (remoteImageViewA != null) {
                remoteImageViewA.setVisibility(0);
            }
            View viewD = jVar.d();
            if (viewD == null) {
                return;
            }
            viewD.setVisibility(8);
        }
    }

    public static final class c implements ValueAnimator.AnimatorUpdateListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        /* JADX WARN: Code duplicated, block: B:100:0x0176  */
        /* JADX WARN: Code duplicated, block: B:102:0x017a  */
        /* JADX WARN: Code duplicated, block: B:105:0x0185  */
        /* JADX WARN: Code duplicated, block: B:108:0x01a2  */
        /* JADX WARN: Code duplicated, block: B:110:0x01a5  */
        /* JADX WARN: Code duplicated, block: B:112:0x01a9  */
        /* JADX WARN: Code duplicated, block: B:114:0x01b3  */
        /* JADX WARN: Code duplicated, block: B:116:0x01bb  */
        /* JADX WARN: Code duplicated, block: B:117:0x01be  */
        /* JADX WARN: Code duplicated, block: B:119:0x01d0  */
        /* JADX WARN: Code duplicated, block: B:121:0x01d3  */
        /* JADX WARN: Code duplicated, block: B:123:0x01d7  */
        /* JADX WARN: Code duplicated, block: B:125:0x01e1  */
        /* JADX WARN: Code duplicated, block: B:127:0x01e9  */
        /* JADX WARN: Code duplicated, block: B:128:0x01ec  */
        /* JADX WARN: Code duplicated, block: B:132:0x0200  */
        /* JADX WARN: Code duplicated, block: B:134:0x0211  */
        /* JADX WARN: Code duplicated, block: B:137:0x0225  */
        /* JADX WARN: Code duplicated, block: B:144:0x0237  */
        /* JADX WARN: Code duplicated, block: B:149:? A[RETURN, SYNTHETIC] */
        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(@Nullable ValueAnimator valueAnimator) {
            int iA;
            double dI;
            double d;
            int i;
            int i2;
            ViewGroup.MarginLayoutParams marginLayoutParams;
            double dC;
            int iAbs;
            int i3;
            int iA2;
            int i4;
            int i5;
            int iAbs2;
            int i6;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1533670968")) {
                iSurgeon.surgeon$dispatch("1533670968", new Object[]{this, valueAnimator});
                return;
            }
            j jVar = j.this;
            int i7 = jVar.f;
            View view = jVar.a;
            if (i7 <= 0) {
                jVar.f = view != null ? view.getHeight() : 0;
            }
            Object animatedValue = valueAnimator != null ? valueAnimator.getAnimatedValue() : null;
            Integer num = animatedValue instanceof Integer ? (Integer) animatedValue : null;
            int iIntValue = num != null ? num.intValue() : 0;
            ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
            if (layoutParams != null) {
                layoutParams.height = iIntValue;
            }
            if (view != null) {
                view.requestLayout();
            }
            RemoteImageView remoteImageViewFindViewById = view != null ? view.findViewById(2131364090) : null;
            if (remoteImageViewFindViewById == null || jVar.f <= 0) {
                return;
            }
            RecyclerView.Adapter adapter = jVar.b().getAdapter();
            int itemCount = adapter != null ? adapter.getItemCount() : 0;
            Object tag = remoteImageViewFindViewById.getTag();
            Integer num2 = tag instanceof Integer ? (Integer) tag : null;
            int iIntValue2 = num2 != null ? num2.intValue() : 0;
            if (jVar.e == 0) {
                int iA3 = com.aliexpress.service.utils.a.a(view.getContext(), 12.0f);
                int i8 = iA3 - (com.aliexpress.service.utils.a.p(view.getContext()) ? jVar.j : jVar.i);
                ViewGroup.LayoutParams layoutParams2 = remoteImageViewFindViewById.getLayoutParams();
                marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                double dC2 = ((double) (iIntValue - jVar.c())) / ((double) (jVar.f - jVar.c()));
                if (com.aliexpress.service.utils.a.p(view.getContext())) {
                    if (iIntValue2 < itemCount - 1) {
                        if (marginLayoutParams != null) {
                            marginLayoutParams.rightMargin = iA3 - ((int) (((double) i8) * dC2));
                        }
                    } else if (marginLayoutParams != null) {
                        marginLayoutParams.rightMargin = ((int) (((double) Math.abs(i8)) * dC2)) + iA3;
                    }
                } else if (iIntValue2 < itemCount - 1) {
                    if (marginLayoutParams != null) {
                        marginLayoutParams.leftMargin = iA3 - ((int) (((double) i8) * dC2));
                    }
                } else if (marginLayoutParams != null) {
                    marginLayoutParams.leftMargin = ((int) (((double) Math.abs(i8)) * dC2)) + iA3;
                }
                int i9 = itemCount - 1;
                int i11 = iIntValue - ((iA3 - ((int) (((double) iA3) * dC2))) * 2);
                if (marginLayoutParams != null) {
                    marginLayoutParams.height = i11;
                }
                int i12 = jVar.h;
                if (i12 > 0 && marginLayoutParams != null) {
                    marginLayoutParams.width = (i11 * jVar.g) / i12;
                }
                if (marginLayoutParams != null) {
                    remoteImageViewFindViewById.setLayoutParams(marginLayoutParams);
                    return;
                }
                return;
            }
            if (itemCount != 1) {
                if (itemCount <= 1 || iIntValue2 != itemCount - 1) {
                    iA = jVar.c ? com.aliexpress.service.utils.a.a(view.getContext(), 12.0f) : com.aliexpress.service.utils.a.a(view.getContext(), CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                } else {
                    dI = com.aliexpress.service.utils.a.i(view.getContext());
                    d = 0.3d;
                }
                if (com.aliexpress.service.utils.a.p(view.getContext())) {
                    i = jVar.j;
                } else {
                    i = jVar.i;
                }
                i2 = iA - i;
                ViewGroup.LayoutParams layoutParams3 = remoteImageViewFindViewById.getLayoutParams();
                marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                dC = ((double) (iIntValue - jVar.c())) / ((double) (jVar.f - jVar.c()));
                if (com.aliexpress.service.utils.a.p(view.getContext())) {
                    if (marginLayoutParams != null) {
                        if (iIntValue2 == itemCount - 1) {
                            if (com.aliexpress.service.utils.a.p(view.getContext())) {
                                i6 = jVar.j;
                            } else {
                                i6 = jVar.i;
                            }
                            iAbs2 = i6 + ((int) (((double) i2) * dC));
                        } else {
                            iAbs2 = Math.abs(jVar.i) - ((int) (((double) Math.abs(i2)) * dC));
                        }
                        marginLayoutParams.rightMargin = iAbs2;
                    }
                } else if (marginLayoutParams != null) {
                    if (iIntValue2 == itemCount - 1) {
                        if (com.aliexpress.service.utils.a.p(view.getContext())) {
                            i3 = jVar.j;
                        } else {
                            i3 = jVar.i;
                        }
                        iAbs = i3 + ((int) (((double) i2) * dC));
                    } else {
                        iAbs = Math.abs(jVar.i) - ((int) (((double) Math.abs(i2)) * dC));
                    }
                    marginLayoutParams.leftMargin = iAbs;
                }
                if (iIntValue2 < itemCount - 1) {
                    iA2 = (Math.abs(i2) - ((int) (((double) Math.abs(i2)) * dC))) * 2;
                } else {
                    iA2 = (int) ((((double) 1) - dC) * ((double) com.aliexpress.service.utils.a.a(view.getContext(), 24.0f)));
                }
                i4 = iIntValue - iA2;
                if (marginLayoutParams != null) {
                    marginLayoutParams.height = i4;
                }
                i5 = jVar.h;
                if (i5 > 0 && marginLayoutParams != null) {
                    marginLayoutParams.width = (i4 * jVar.g) / i5;
                }
                if (marginLayoutParams != null) {
                    remoteImageViewFindViewById.setLayoutParams(marginLayoutParams);
                }
            }
            dI = com.aliexpress.service.utils.a.i(view.getContext());
            d = 0.15d;
            iA = (int) (dI * d);
            if (com.aliexpress.service.utils.a.p(view.getContext())) {
                i = jVar.j;
            } else {
                i = jVar.i;
            }
            i2 = iA - i;
            ViewGroup.LayoutParams layoutParams4 = remoteImageViewFindViewById.getLayoutParams();
            if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
            }
            dC = ((double) (iIntValue - jVar.c())) / ((double) (jVar.f - jVar.c()));
            if (com.aliexpress.service.utils.a.p(view.getContext())) {
                if (marginLayoutParams != null) {
                    if (iIntValue2 == itemCount - 1) {
                        if (com.aliexpress.service.utils.a.p(view.getContext())) {
                            i6 = jVar.j;
                        } else {
                            i6 = jVar.i;
                        }
                        iAbs2 = i6 + ((int) (((double) i2) * dC));
                    } else {
                        iAbs2 = Math.abs(jVar.i) - ((int) (((double) Math.abs(i2)) * dC));
                    }
                    marginLayoutParams.rightMargin = iAbs2;
                }
            } else if (marginLayoutParams != null) {
                if (iIntValue2 == itemCount - 1) {
                    if (com.aliexpress.service.utils.a.p(view.getContext())) {
                        i3 = jVar.j;
                    } else {
                        i3 = jVar.i;
                    }
                    iAbs = i3 + ((int) (((double) i2) * dC));
                } else {
                    iAbs = Math.abs(jVar.i) - ((int) (((double) Math.abs(i2)) * dC));
                }
                marginLayoutParams.leftMargin = iAbs;
            }
            if (iIntValue2 < itemCount - 1) {
                iA2 = (Math.abs(i2) - ((int) (((double) Math.abs(i2)) * dC))) * 2;
            } else {
                iA2 = (int) ((((double) 1) - dC) * ((double) com.aliexpress.service.utils.a.a(view.getContext(), 24.0f)));
            }
            i4 = iIntValue - iA2;
            if (marginLayoutParams != null) {
                marginLayoutParams.height = i4;
            }
            i5 = jVar.h;
            if (i5 > 0) {
                marginLayoutParams.width = (i4 * jVar.g) / i5;
            }
            if (marginLayoutParams != null) {
                remoteImageViewFindViewById.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public j(@NotNull View view, boolean z, boolean z2) {
        kotlin.jvm.internal.i.f(view, "itemView");
        this.a = view;
        this.b = z;
        this.c = z2;
        int height = view.getHeight();
        int iA = com.aliexpress.service.utils.a.a(view.getContext(), 64.0f);
        this.d = iA;
        this.e = 1;
        this.k = view.findViewById(2131364090);
        this.l = view.findViewById(2131366153);
        this.m = view.findViewById(2131364507);
        c cVar = new c();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iA, height);
        valueAnimatorOfInt.setDuration(350L);
        valueAnimatorOfInt.addUpdateListener(cVar);
        valueAnimatorOfInt.addListener(new b());
        this.o = valueAnimatorOfInt;
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(height, iA);
        valueAnimatorOfInt2.setDuration(350L);
        valueAnimatorOfInt2.addUpdateListener(cVar);
        valueAnimatorOfInt2.addListener(new a());
        this.p = valueAnimatorOfInt2;
    }

    public final RemoteImageView a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1161545899") ? (RemoteImageView) iSurgeon.surgeon$dispatch("-1161545899", new Object[]{this}) : this.k;
    }

    public final RecyclerView b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "898555152") ? (RecyclerView) iSurgeon.surgeon$dispatch("898555152", new Object[]{this}) : this.l;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1770273491") ? ((Integer) iSurgeon.surgeon$dispatch("1770273491", new Object[]{this})).intValue() : this.d;
    }

    public final View d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-774417614") ? (View) iSurgeon.surgeon$dispatch("-774417614", new Object[]{this}) : this.m;
    }

    @Nullable
    public final View e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1588387486") ? (View) iSurgeon.surgeon$dispatch("1588387486", new Object[]{this}) : this.n;
    }

    public final boolean f(int i, @Nullable AISkuFoldableTextViewUS aISkuFoldableTextViewUS) {
        ValueAnimator valueAnimator = this.p;
        ValueAnimator valueAnimator2 = this.o;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "889568151")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("889568151", new Object[]{this, Integer.valueOf(i), aISkuFoldableTextViewUS})).booleanValue();
        }
        try {
            this.n = aISkuFoldableTextViewUS;
            if (i != this.e && !valueAnimator2.isRunning() && !valueAnimator.isRunning()) {
                if (i == 1) {
                    this.e = 1;
                    valueAnimator2.start();
                } else {
                    this.e = 0;
                    valueAnimator.start();
                }
                Result.constructor-impl(kotlin.l.a);
                return true;
            }
            return false;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return true;
        }
    }
}
