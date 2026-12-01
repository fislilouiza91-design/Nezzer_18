package com.aliexpress.module.home.kr.tab;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.widget.RelativeLayout;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.home.service.HomeEventConst;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u0000  2\u00020\u0001:\u0002!\"B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001aR\u001c\u0010\u001c\u001a\u00020\n8B@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006#"}, d2 = {"Lcom/aliexpress/module/home/kr/tab/KRTouchRelativeLayout;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/MotionEvent;", "ev", "", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "Lcom/aliexpress/module/home/kr/tab/KRTouchRelativeLayout$b;", "listener", "Lkotlin/l;", "setScrollChangeListener", "(Lcom/aliexpress/module/home/kr/tab/KRTouchRelativeLayout$b;)V", "", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "draw", "removeMeasureCatch", "Z", "getRemoveMeasureCatch", "()Z", "Companion", "a", "b", "biz-home-kr_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class KRTouchRelativeLayout extends RelativeLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static AtomicBoolean f31667g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public b f31668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final float[] f31669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public VelocityTracker f31670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31671d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f31672e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f31673f;

    /* JADX INFO: renamed from: com.aliexpress.module.home.kr.tab.KRTouchRelativeLayout$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
    }

    public interface b {
        void fling(float f12);

        void handleScroll(int i12);

        boolean needScroll(boolean z12);

        void resetScroll();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public KRTouchRelativeLayout(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2094546977")) {
            iSurgeon.surgeon$dispatch("2094546977", new Object[0]);
            return;
        }
        o40.j.f63780a.V1();
        if (fd0.a.f52770a.b()) {
            com.aliexpress.component.monitor.launch.a.f26396a.e();
        }
        EventCenter.b().d(EventBean.build(EventType.build(HomeEventConst.HOME_UI_DRAW_START_EVENT, 200)));
    }

    private final boolean getRemoveMeasureCatch() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "82394557") ? ((Boolean) iSurgeon.surgeon$dispatch("82394557", new Object[]{this})).booleanValue() : x40.c.f72747a.i("removeMeasureCatch", true);
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-686391215")) {
            iSurgeon.surgeon$dispatch("-686391215", new Object[]{this});
        }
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
    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@Nullable MotionEvent ev2) {
        b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2012550686")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2012550686", new Object[]{this, ev2})).booleanValue();
        }
        if (ev2 == null) {
            return super.onInterceptTouchEvent(ev2);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "985995756")) {
            iSurgeon2.surgeon$dispatch("985995756", new Object[]{this, ev2});
        } else {
            if (this.f31672e < 0) {
                this.f31672e = ViewConfiguration.get(getContext()).getScaledTouchSlop();
            }
            int action = ev2.getAction();
            float[] fArr = this.f31669b;
            if (action == 0) {
                fArr[0] = ev2.getX();
                fArr[1] = ev2.getY();
                this.f31671d = ev2.getPointerId(0);
                b bVar2 = this.f31668a;
                if (bVar2 != null) {
                    bVar2.resetScroll();
                }
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "922472723")) {
                    iSurgeon3.surgeon$dispatch("922472723", new Object[]{this});
                } else if (this.f31670c == null) {
                    this.f31670c = VelocityTracker.obtain();
                }
            } else if (action == 1) {
                VelocityTracker velocityTracker = this.f31670c;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(ev2);
                    velocityTracker.computeCurrentVelocity(1000);
                    float yVelocity = velocityTracker.getYVelocity(this.f31671d);
                    if (yVelocity > velocityTracker.getXVelocity(this.f31671d) && (bVar = this.f31668a) != null) {
                        bVar.fling(yVelocity);
                    }
                }
            } else if (action != 2) {
                if (action == 3) {
                    this.f31671d = -1;
                    VelocityTracker velocityTracker2 = this.f31670c;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                        this.f31670c = null;
                    }
                } else if (action == 6) {
                    this.f31671d = ev2.getPointerId(ev2.getActionIndex() != 0 ? 0 : 1);
                }
            } else if (this.f31671d != -1) {
                b bVar3 = this.f31668a;
                if (bVar3 != null) {
                    float x12 = ev2.getX() - fArr[0];
                    float y12 = ev2.getY() - fArr[1];
                    fArr[0] = ev2.getX();
                    fArr[1] = ev2.getY();
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "1747582127")) {
                        iSurgeon4.surgeon$dispatch("1747582127", new Object[]{this, Float.valueOf(x12), Float.valueOf(y12)});
                    } else if (!this.f31673f) {
                        String str = Math.abs(x12) > Math.abs(y12) ? Constants.ViewPager.SCROLL_DIRECTION_HORIZONTAL : Constants.ViewPager.SCROLL_DIRECTION_VERTICAL;
                        o40.j jVar = o40.j.f63780a;
                        jVar.C1(jVar.i(), str);
                        this.f31673f = true;
                    }
                    if (Math.abs(y12) > Math.abs(x12)) {
                        if (bVar3.needScroll(y12 > 0.0f)) {
                            com.aliexpress.service.utils.l.a("", "KRHomeOffset yDiff = " + y12 + ", touchSlop = " + this.f31672e, new Object[0]);
                            bVar3.handleScroll((int) y12);
                        }
                    }
                }
            }
            VelocityTracker velocityTracker3 = this.f31670c;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(ev2);
            }
        }
        return super.dispatchTouchEvent(ev2);
    }

    @Override // android.view.View
    public void draw(@Nullable Canvas canvas) {
        Object objM197constructorimpl;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-410125809")) {
            iSurgeon.surgeon$dispatch("-410125809", new Object[]{this, canvas});
            return;
        }
        try {
            super.draw(canvas);
            objM197constructorimpl = Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
        }
        Throwable thM200exceptionOrNullimpl = Result.m200exceptionOrNullimpl(objM197constructorimpl);
        if (thM200exceptionOrNullimpl != null) {
            thM200exceptionOrNullimpl.printStackTrace();
            q40.b bVar = q40.b.f66208a;
            bVar.a(bVar.g(), "HomeRootViewDraw", thM200exceptionOrNullimpl.getMessage());
        }
    }

    @Override // android.view.View
    public void onDraw(@Nullable Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1634987342")) {
            iSurgeon.surgeon$dispatch("1634987342", new Object[]{this, canvas});
            return;
        }
        super.onDraw(canvas);
        if (f31667g.compareAndSet(false, true)) {
            post(new z());
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Object objM197constructorimpl;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1877445489")) {
            iSurgeon.surgeon$dispatch("1877445489", new Object[]{this, Integer.valueOf(widthMeasureSpec), Integer.valueOf(heightMeasureSpec)});
            return;
        }
        if (getRemoveMeasureCatch()) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            return;
        }
        try {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            objM197constructorimpl = Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
        }
        Throwable thM200exceptionOrNullimpl = Result.m200exceptionOrNullimpl(objM197constructorimpl);
        if (thM200exceptionOrNullimpl != null) {
            thM200exceptionOrNullimpl.printStackTrace();
            q40.b bVar = q40.b.f66208a;
            bVar.a(bVar.g(), "HomeRootViewMeasure", thM200exceptionOrNullimpl.getMessage());
        }
    }

    public final void setScrollChangeListener(@NotNull b listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1260450656")) {
            iSurgeon.surgeon$dispatch("1260450656", new Object[]{this, listener});
        } else {
            kotlin.jvm.internal.i.f(listener, "listener");
            this.f31668a = listener;
        }
    }

    public /* synthetic */ KRTouchRelativeLayout(Context context, AttributeSet attributeSet, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public KRTouchRelativeLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        this.f31669b = new float[2];
        this.f31671d = -1;
        this.f31672e = -1;
    }
}
