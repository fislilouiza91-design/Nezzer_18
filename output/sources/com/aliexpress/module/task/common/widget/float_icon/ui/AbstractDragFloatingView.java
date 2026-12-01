package com.aliexpress.module.task.common.widget.float_icon.ui;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import j31.c;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0002H\u0004¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006H\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u00020\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010\"\u001a\u00020\u000eH\u0000¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\u000eH\u0014¢\u0006\u0004\b#\u0010!R\"\u0010+\u001a\u00020$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/aliexpress/module/task/common/widget/float_icon/ui/AbstractDragFloatingView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getLayoutId", "()Ljava/lang/Integer;", "Landroid/view/View;", AKPopConfig.ATTACH_MODE_VIEW, "Lkotlin/l;", "renderView", "(Landroid/view/View;)V", "initView", "(Landroid/content/Context;)V", "", "changed", kg0.a.PARA_FROM_PACKAGEINFO_LENGTH, "t", "r", "b", "onLayout", "(ZIIII)V", "Landroid/view/MotionEvent;", "event", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "onTouchEvent", "exitAnim$module_task_release", "()V", "exitAnim", "onDetachedFromWindow", "Lh31/a;", "a", "Lh31/a;", "getConfig", "()Lh31/a;", "setConfig", "(Lh31/a;)V", ManifestProperty.FetchType.CONFIG, "module-task_release"}, k = 1, mv = {1, 4, 0})
public abstract class AbstractDragFloatingView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public h31.a config;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f38516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f38517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f38518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f38519e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f38520f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f38521g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f38522h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f38523i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f38524j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f38525k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Rect f38526l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Rect f38527m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ViewGroup f38528n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f38529o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public HashMap f38530p;

    public static final class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f38531a = new a();

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "588153698")) {
                iSurgeon.surgeon$dispatch("588153698", new Object[]{this, view});
            }
        }
    }

    public static final class b implements Animator.AnimatorListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(@Nullable Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-117825506")) {
                iSurgeon.surgeon$dispatch("-117825506", new Object[]{this, animator});
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(@Nullable Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "964313041")) {
                iSurgeon.surgeon$dispatch("964313041", new Object[]{this, animator});
                return;
            }
            AbstractDragFloatingView abstractDragFloatingView = AbstractDragFloatingView.this;
            abstractDragFloatingView.getConfig().o(false);
            ViewGroup viewGroup = abstractDragFloatingView.f38528n;
            if (viewGroup != null) {
                viewGroup.removeView(abstractDragFloatingView);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(@Nullable Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2099217187")) {
                iSurgeon.surgeon$dispatch("-2099217187", new Object[]{this, animator});
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(@Nullable Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1842461930")) {
                iSurgeon.surgeon$dispatch("1842461930", new Object[]{this, animator});
            } else {
                AbstractDragFloatingView.this.getConfig().o(true);
            }
        }
    }

    public /* synthetic */ AbstractDragFloatingView(Context context, AttributeSet attributeSet, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i12);
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1395343309")) {
            iSurgeon.surgeon$dispatch("1395343309", new Object[]{this});
            return;
        }
        HashMap map = this.f38530p;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "334416165")) {
            return (View) iSurgeon.surgeon$dispatch("334416165", new Object[]{this, Integer.valueOf(i12)});
        }
        if (this.f38530p == null) {
            this.f38530p = new HashMap();
        }
        View view = (View) this.f38530p.get(Integer.valueOf(i12));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i12);
        this.f38530p.put(Integer.valueOf(i12), viewFindViewById);
        return viewFindViewById;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2029344736")) {
            iSurgeon.surgeon$dispatch("2029344736", new Object[]{this});
            return;
        }
        Rect rect = this.f38527m;
        getGlobalVisibleRect(rect);
        int i12 = rect.left;
        Rect rect2 = this.f38526l;
        int i13 = i12 - rect2.left;
        this.f38520f = i13;
        int i14 = rect2.right - rect.right;
        this.f38521g = i14;
        this.f38522h = rect.top - rect2.top;
        this.f38523i = rect2.bottom - rect.bottom;
        this.f38524j = Math.min(i13, i14);
        this.f38525k = Math.min(this.f38522h, this.f38523i);
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1369869316")) {
            iSurgeon.surgeon$dispatch("1369869316", new Object[]{this});
            return;
        }
        if (getParent() == null || !(getParent() instanceof ViewGroup)) {
            return;
        }
        ViewParent parent = getParent();
        if (parent == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup");
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        this.f38528n = viewGroup;
        this.f38516b = viewGroup.getHeight();
        ViewGroup viewGroup2 = this.f38528n;
        if (viewGroup2 == null) {
            i.m();
            throw null;
        }
        this.f38517c = viewGroup2.getWidth();
        ViewGroup viewGroup3 = this.f38528n;
        if (viewGroup3 != null) {
            viewGroup3.getGlobalVisibleRect(this.f38526l);
        } else {
            i.m();
            throw null;
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1831918567")) {
            iSurgeon.surgeon$dispatch("-1831918567", new Object[]{this});
            return;
        }
        this.config.o(false);
        this.config.q(false);
        i31.b bVarA = this.config.a();
        if (bVarA != null) {
            bVarA.c(this);
        }
    }

    public final void d(MotionEvent motionEvent) {
        float translationX;
        float f12;
        float translationX2;
        float translationY;
        float f13;
        float translationY2;
        float f14;
        float f15;
        int width;
        float f16;
        int height;
        Pair pair;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1863399525")) {
            iSurgeon.surgeon$dispatch("1863399525", new Object[]{this, motionEvent});
        }
        i31.b bVarA = this.config.a();
        if (bVarA != null) {
            bVarA.a(this, motionEvent);
        }
        if (!this.config.b() || this.config.m()) {
            this.config.q(false);
            setPressed(true);
            return;
        }
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        int action = motionEvent.getAction() & CommonSearchBar.STROKE_ALPHA_OPAQUE;
        if (action == 0) {
            this.config.q(false);
            setPressed(true);
            this.f38518d = rawX;
            this.f38519e = rawY;
            getParent().requestDisallowInterceptTouchEvent(true);
            b();
            return;
        }
        float fFloatValue = 0.0f;
        if (action != 1) {
            if (action == 2 && this.f38516b > 0 && this.f38517c > 0) {
                int i12 = rawX - this.f38518d;
                int i13 = rawY - this.f38519e;
                if (this.config.n() || (i13 * i13) + (i12 * i12) >= 81) {
                    this.config.q(true);
                    float x12 = getX() + i12;
                    float y12 = getY() + i13;
                    float f17 = 0;
                    if (x12 < f17) {
                        x12 = 0.0f;
                    } else if (x12 > this.f38517c - getWidth()) {
                        x12 = this.f38517c - getWidth();
                    }
                    if (y12 < f17) {
                        y12 = 0.0f;
                    } else if (y12 > this.f38516b - getHeight()) {
                        y12 = this.f38516b - getHeight();
                    }
                    int i14 = j31.a.f56918a[this.config.k().ordinal()];
                    Rect rect = this.f38526l;
                    switch (i14) {
                        case 1:
                            break;
                        case 2:
                            f15 = rect.right;
                            width = getWidth();
                            fFloatValue = f15 - width;
                            break;
                        case 3:
                            fFloatValue = x12;
                            y12 = 0.0f;
                            break;
                        case 4:
                            f16 = rect.bottom;
                            height = getHeight();
                            fFloatValue = f16 - height;
                            y12 = fFloatValue;
                            fFloatValue = x12;
                            break;
                        case 5:
                            int i15 = (rawX * 2) - rect.left;
                            int i16 = rect.right;
                            if (i15 > i16) {
                                f15 = i16;
                                width = getWidth();
                                fFloatValue = f15 - width;
                            }
                            break;
                        case 6:
                            int i17 = rawY - rect.top;
                            int i18 = rect.bottom;
                            if (i17 > i18 - rawY) {
                                f16 = i18;
                                height = getHeight();
                                fFloatValue = f16 - height;
                            }
                            y12 = fFloatValue;
                            fFloatValue = x12;
                            break;
                        case 7:
                            int i19 = rawX - rect.left;
                            this.f38520f = i19;
                            int i22 = rect.right - rawX;
                            this.f38521g = i22;
                            this.f38522h = rawY - rect.top;
                            this.f38523i = rect.bottom - rawY;
                            this.f38524j = Math.min(i19, i22);
                            this.f38525k = Math.min(this.f38522h, this.f38523i);
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "-1186268900")) {
                                pair = (Pair) iSurgeon2.surgeon$dispatch("-1186268900", new Object[]{this, Float.valueOf(x12), Float.valueOf(y12)});
                            } else {
                                int i23 = this.f38524j;
                                int i24 = this.f38525k;
                                if (i23 < i24) {
                                    x12 = this.f38520f != i23 ? this.f38517c - getWidth() : 0.0f;
                                } else {
                                    y12 = this.f38522h != i24 ? this.f38516b - getHeight() : 0.0f;
                                }
                                pair = new Pair(Float.valueOf(x12), Float.valueOf(y12));
                            }
                            fFloatValue = ((Number) pair.getFirst()).floatValue();
                            y12 = ((Number) pair.getSecond()).floatValue();
                            break;
                        default:
                            fFloatValue = x12;
                            break;
                    }
                    setX(fFloatValue);
                    setY(y12);
                    this.f38518d = rawX;
                    this.f38519e = rawY;
                    i31.b bVarA2 = this.config.a();
                    if (bVarA2 != null) {
                        bVarA2.d(this, motionEvent);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        setPressed(!this.config.n());
        switch (j31.a.f56919b[this.config.k().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (!InstrumentAPI.support(iSurgeon3, "-1872492202")) {
                    a();
                    String str = "translationY";
                    switch (j31.a.f56920c[this.config.k().ordinal()]) {
                        case 1:
                            translationX = getTranslationX();
                            f12 = -this.f38520f;
                            translationX2 = getTranslationX();
                            float f18 = f12 + translationX2;
                            float f19 = translationX;
                            fFloatValue = f18;
                            f14 = f19;
                            str = "translationX";
                            break;
                        case 2:
                            translationX = getTranslationX();
                            f12 = this.f38521g;
                            translationX2 = getTranslationX();
                            float f110 = f12 + translationX2;
                            float f111 = translationX;
                            fFloatValue = f110;
                            f14 = f111;
                            str = "translationX";
                            break;
                        case 3:
                            translationX = getTranslationX();
                            int i25 = this.f38520f;
                            int i26 = this.f38521g;
                            f12 = i25 < i26 ? -i25 : i26;
                            translationX2 = getTranslationX();
                            float f112 = f12 + translationX2;
                            float f113 = translationX;
                            fFloatValue = f112;
                            f14 = f113;
                            str = "translationX";
                            break;
                        case 4:
                            translationY = getTranslationY();
                            f13 = -this.f38522h;
                            translationY2 = getTranslationY();
                            float f22 = translationY;
                            fFloatValue = f13 + translationY2;
                            f14 = f22;
                            break;
                        case 5:
                            translationY = getTranslationY();
                            f13 = this.f38523i;
                            translationY2 = getTranslationY();
                            float f23 = translationY;
                            fFloatValue = f13 + translationY2;
                            f14 = f23;
                            break;
                        case 6:
                            translationY = getTranslationY();
                            int i27 = this.f38522h;
                            int i28 = this.f38523i;
                            f13 = i27 < i28 ? -i27 : i28;
                            translationY2 = getTranslationY();
                            float f24 = translationY;
                            fFloatValue = f13 + translationY2;
                            f14 = f24;
                            break;
                        case 7:
                            if (this.f38524j >= this.f38525k) {
                                float translationY3 = getTranslationY();
                                int i29 = this.f38522h;
                                int i32 = this.f38523i;
                                float translationY4 = getTranslationY() + (i29 < i32 ? -i29 : i32);
                                f14 = translationY3;
                                fFloatValue = translationY4;
                            } else {
                                translationX = getTranslationX();
                                int i33 = this.f38520f;
                                int i34 = this.f38521g;
                                f12 = i33 < i34 ? -i33 : i34;
                                translationX2 = getTranslationX();
                                float f114 = f12 + translationX2;
                                float f115 = translationX;
                                fFloatValue = f114;
                                f14 = f115;
                                str = "translationX";
                            }
                            break;
                        default:
                            str = "translationX";
                            f14 = 0.0f;
                            break;
                    }
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, str, f14, fFloatValue);
                    objectAnimatorOfFloat.addListener(new c(this));
                    objectAnimatorOfFloat.start();
                } else {
                    iSurgeon3.surgeon$dispatch("-1872492202", new Object[]{this});
                }
                break;
            default:
                if (this.config.n()) {
                    c();
                }
                break;
        }
    }

    public final void exitAnim$module_task_release() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "789737875")) {
            iSurgeon.surgeon$dispatch("789737875", new Object[]{this});
            return;
        }
        if (this.config.m() || this.f38528n == null) {
            return;
        }
        i31.a aVarC = this.config.c();
        ViewGroup viewGroup = this.f38528n;
        if (viewGroup == null) {
            i.m();
            throw null;
        }
        Animator animatorB = new g31.a(aVarC, this, viewGroup, this.config.k()).b();
        if (animatorB != null) {
            animatorB.addListener(new b());
            animatorB.start();
        } else {
            ViewGroup viewGroup2 = this.f38528n;
            if (viewGroup2 != null) {
                viewGroup2.removeView(this);
            }
        }
    }

    @NotNull
    public final h31.a getConfig() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1964060382") ? (h31.a) iSurgeon.surgeon$dispatch("-1964060382", new Object[]{this}) : this.config;
    }

    @Nullable
    public abstract Integer getLayoutId();

    public final void initView(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "345277823")) {
            iSurgeon.surgeon$dispatch("345277823", new Object[]{this, context});
            return;
        }
        i.g(context, "context");
        if (getLayoutId() != null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            Integer layoutId = getLayoutId();
            if (layoutId == null) {
                i.m();
                throw null;
            }
            View viewInflate = layoutInflaterFrom.inflate(layoutId.intValue(), this);
            i.b(viewInflate, "LayoutInflater.from(cont…te(getLayoutId()!!, this)");
            renderView(viewInflate);
            i31.c cVarG = this.config.g();
            if (cVarG != null) {
                cVarG.a(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1699776371")) {
            iSurgeon.surgeon$dispatch("1699776371", new Object[]{this});
            return;
        }
        super.onDetachedFromWindow();
        i31.b bVarA = this.config.a();
        if (bVarA != null) {
            bVarA.dismiss();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@Nullable MotionEvent event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "775024231")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("775024231", new Object[]{this, event})).booleanValue();
        }
        if (event != null) {
            d(event);
        }
        return this.config.n() || super.onInterceptTouchEvent(event);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onLayout(boolean changed, int l12, int t7, int r6, int b12) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "599752415")) {
            iSurgeon.surgeon$dispatch("599752415", new Object[]{this, Boolean.valueOf(changed), Integer.valueOf(l12), Integer.valueOf(t7), Integer.valueOf(r6), Integer.valueOf(b12)});
            return;
        }
        super.onLayout(changed, l12, t7, r6, b12);
        if (this.f38529o) {
            return;
        }
        this.f38529o = true;
        if (i.a(this.config.i(), new Pair(0, 0))) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-904759216")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-904759216", new Object[]{this})).booleanValue();
            } else {
                zBooleanValue = 1 == getLayoutDirection();
            }
            if (zBooleanValue) {
                setX(getX() - this.config.j().getFirst().floatValue());
            } else {
                setX(this.config.j().getFirst().floatValue() + getX());
            }
            setY(this.config.j().getSecond().floatValue() + getY());
        } else {
            setX(this.config.i().getFirst().intValue());
            setY(this.config.i().getSecond().intValue());
        }
        b();
        a();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-612039677")) {
            iSurgeon3.surgeon$dispatch("-612039677", new Object[]{this});
            return;
        }
        if (this.f38528n == null) {
            return;
        }
        i31.a aVarC = this.config.c();
        ViewGroup viewGroup = this.f38528n;
        if (viewGroup == null) {
            i.m();
            throw null;
        }
        Animator animatorA = new g31.a(aVarC, this, viewGroup, this.config.k()).a();
        if (animatorA != null) {
            animatorA.addListener(new j31.b(this));
        }
        if (animatorA != null) {
            animatorA.start();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(@Nullable MotionEvent event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1551290659")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1551290659", new Object[]{this, event})).booleanValue();
        }
        if (event != null) {
            d(event);
        }
        return this.config.n() || super.onTouchEvent(event);
    }

    public abstract void renderView(@NotNull View view);

    public final void setConfig(@NotNull h31.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1657061160")) {
            iSurgeon.surgeon$dispatch("1657061160", new Object[]{this, aVar});
        } else {
            i.g(aVar, "<set-?>");
            this.config = aVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractDragFloatingView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        i.g(context, "context");
        this.f38526l = new Rect();
        this.f38527m = new Rect();
        new FrameLayout(context, attributeSet, i12);
        this.config = new h31.a(null);
        initView(context);
        setOnClickListener(a.f38531a);
    }
}
