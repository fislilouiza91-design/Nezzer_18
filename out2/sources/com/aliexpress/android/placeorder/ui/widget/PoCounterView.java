package com.aliexpress.android.placeorder.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.g0;
import c2.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import dh0.f;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.w;
import v1.x;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 ;2\u00020\u0001:\u0003<=>B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u0006¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0006¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\f2\b\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\f2\u0006\u0010,\u001a\u00020\u001c¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u00020\f2\u0006\u0010,\u001a\u00020\u001c¢\u0006\u0004\b/\u0010.J\r\u00100\u001a\u00020\u001c¢\u0006\u0004\b0\u0010\u001eJ\u0017\u00101\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001fH\u0014¢\u0006\u0004\b1\u0010\"J\u0017\u00103\u001a\u00020\u001c2\u0006\u0010 \u001a\u000202H\u0016¢\u0006\u0004\b3\u00104J)\u00109\u001a\u00020\f2\u0006\u00105\u001a\u00020\u001c2\u0006\u00106\u001a\u00020\u00062\b\u00108\u001a\u0004\u0018\u000107H\u0014¢\u0006\u0004\b9\u0010:¨\u0006?"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/widget/PoCounterView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "widthMeasureSpec", "heightMeasureSpec", "Lkotlin/l;", "onMeasure", "(II)V", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/view/accessibility/AccessibilityNodeProvider;", "getAccessibilityNodeProvider", "()Landroid/view/accessibility/AccessibilityNodeProvider;", InitSecurityBridge.BLANK_STRING, "performClick", "()Z", "Landroid/view/MotionEvent;", "event", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "count", "setCount", "(I)V", "getCount", "()I", "Lcom/aliexpress/android/placeorder/ui/widget/PoCounterView$b;", "listener", "setOnCountChangeListener", "(Lcom/aliexpress/android/placeorder/ui/widget/PoCounterView$b;)V", "enable", "setMinusEnable", "(Z)V", "setPlusEnable", "isMinusEnabled", "dispatchHoverEvent", "Landroid/view/KeyEvent;", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "gainFocus", "direction", "Landroid/graphics/Rect;", "previouslyFocusedRect", "onFocusChanged", "(ZILandroid/graphics/Rect;)V", "Companion", "ClickArea", "a", "b", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PoCounterView extends View {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    public final d a;

    @NotNull
    public final Paint b;

    @NotNull
    public final Paint c;

    @NotNull
    public final Paint d;
    public int e;
    public boolean f;
    public boolean g;
    public float h;
    public float i;
    public float j;
    public final float k;
    public float l;
    public float m;

    @NotNull
    public final RectF n;

    @NotNull
    public final RectF o;

    @NotNull
    public final RectF p;

    @Nullable
    public final Drawable q;

    @Nullable
    public final Drawable r;

    @Nullable
    public final Drawable s;

    @Nullable
    public final Drawable t;

    @NotNull
    public final Rect u;

    @NotNull
    public final Rect v;

    @Nullable
    public ClickArea w;

    @Nullable
    public b x;

    @NotNull
    public final Rect y;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/widget/PoCounterView$ClickArea;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "MINUS", "NUMBER", "PLUS", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum ClickArea {
        MINUS,
        NUMBER,
        PLUS
    }

    /* JADX INFO: renamed from: com.aliexpress.android.placeorder.ui.widget.PoCounterView$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final float a(Companion companion, Context context, float f) {
            companion.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1076099455") ? ((Float) iSurgeon.surgeon$dispatch("-1076099455", new Object[]{companion, context, Float.valueOf(f)})).floatValue() : f * context.getResources().getDisplayMetrics().density;
        }
    }

    public interface b {
        void a(int i);

        void b(int i);

        void c(int i);
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ClickArea.values().length];
            iArr[ClickArea.MINUS.ordinal()] = 1;
            iArr[ClickArea.NUMBER.ordinal()] = 2;
            iArr[ClickArea.PLUS.ordinal()] = 3;
            a = iArr;
        }
    }

    public static final class d extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Context o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(PoCounterView.this);
            this.o = context;
        }

        public final int f(float f, float f2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "454430616")) {
                return ((Integer) iSurgeon.surgeon$dispatch("454430616", new Object[]{this, Float.valueOf(f), Float.valueOf(f2)})).intValue();
            }
            PoCounterView poCounterView = PoCounterView.this;
            if (poCounterView.n.contains(f, f2)) {
                return ClickArea.MINUS.ordinal();
            }
            if (poCounterView.o.contains(f, f2)) {
                return ClickArea.NUMBER.ordinal();
            }
            if (poCounterView.p.contains(f, f2)) {
                return ClickArea.PLUS.ordinal();
            }
            return Integer.MIN_VALUE;
        }

        public final void g(@NotNull ArrayList arrayList) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1476063556")) {
                iSurgeon.surgeon$dispatch("1476063556", new Object[]{this, arrayList});
                return;
            }
            arrayList.add(Integer.valueOf(ClickArea.MINUS.ordinal()));
            arrayList.add(Integer.valueOf(ClickArea.NUMBER.ordinal()));
            arrayList.add(Integer.valueOf(ClickArea.PLUS.ordinal()));
        }

        public final boolean l(int i, int i2, @Nullable Bundle bundle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "352039071")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("352039071", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), bundle})).booleanValue();
            }
            int iOrdinal = ClickArea.MINUS.ordinal();
            PoCounterView poCounterView = PoCounterView.this;
            if (i == iOrdinal) {
                if (i2 == 16 && poCounterView.f) {
                    poCounterView.c();
                    q(i, 1);
                    return true;
                }
            } else if (i == ClickArea.NUMBER.ordinal()) {
                if (i2 == 16) {
                    PoCounterView.access$performNumberClick(poCounterView);
                    q(i, 1);
                    return true;
                }
            } else if (i == ClickArea.PLUS.ordinal() && i2 == 16 && poCounterView.g) {
                poCounterView.d();
                q(i, 1);
                return true;
            }
            return false;
        }

        public final void n(int i, @NotNull w wVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-94924173")) {
                iSurgeon.surgeon$dispatch("-94924173", new Object[]{this, Integer.valueOf(i), wVar});
                return;
            }
            int iOrdinal = ClickArea.MINUS.ordinal();
            Context context = this.o;
            PoCounterView poCounterView = PoCounterView.this;
            if (i == iOrdinal) {
                wVar.r(context.getString(2131890331));
                wVar.n(context.getString(2131890331));
                wVar.j("android.widget.Button");
                wVar.o(poCounterView.f);
                wVar.k(poCounterView.f);
                wVar.h(PoCounterView.access$toRect(poCounterView, poCounterView.n));
                if (poCounterView.f) {
                    wVar.a(16);
                    return;
                }
                return;
            }
            if (i == ClickArea.NUMBER.ordinal()) {
                wVar.r(String.valueOf(poCounterView.e));
                wVar.n(String.valueOf(poCounterView.e));
                wVar.j("android.widget.TextView");
                wVar.o(true);
                wVar.k(true);
                wVar.h(PoCounterView.access$toRect(poCounterView, poCounterView.o));
                wVar.a(16);
                return;
            }
            if (i == ClickArea.PLUS.ordinal()) {
                wVar.r(context.getString(2131890332));
                wVar.n(context.getString(2131890332));
                wVar.j("android.widget.Button");
                wVar.o(poCounterView.g);
                wVar.k(poCounterView.g);
                wVar.h(PoCounterView.access$toRect(poCounterView, poCounterView.p));
                if (poCounterView.g) {
                    wVar.a(16);
                }
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PoCounterView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        i.f(context, "context");
    }

    public static final void access$performNumberClick(PoCounterView poCounterView) {
        poCounterView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-111921267")) {
            iSurgeon.surgeon$dispatch("-111921267", new Object[]{poCounterView});
            return;
        }
        b bVar = poCounterView.x;
        if (bVar != null) {
            bVar.b(poCounterView.e);
        }
    }

    public static final Rect access$toRect(PoCounterView poCounterView, RectF rectF) {
        poCounterView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1007418406") ? (Rect) iSurgeon.surgeon$dispatch("1007418406", new Object[]{poCounterView, rectF}) : new Rect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }

    public final void a(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "205920620")) {
            iSurgeon.surgeon$dispatch("205920620", new Object[]{this, canvas});
            return;
        }
        Paint paint = this.b;
        float strokeWidth = paint.getStrokeWidth() / 2;
        RectF rectF = new RectF(strokeWidth, strokeWidth, this.h - strokeWidth, this.i - strokeWidth);
        float f = this.m;
        canvas.drawRoundRect(rectF, f, f, this.d);
        float f2 = this.m;
        canvas.drawRoundRect(rectF, f2, f2, paint);
    }

    public final void b(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "970637319")) {
            iSurgeon.surgeon$dispatch("970637319", new Object[]{this, canvas});
            return;
        }
        float f = 2;
        float f2 = (this.l / f) + this.j;
        float f3 = this.i / f;
        String strValueOf = String.valueOf(this.e);
        Paint paint = this.c;
        int length = strValueOf.length();
        Rect rect = this.y;
        paint.getTextBounds(strValueOf, 0, length, rect);
        canvas.drawText(strValueOf, f2, f3 + (rect.height() / 2), paint);
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1231832474")) {
            iSurgeon.surgeon$dispatch("-1231832474", new Object[]{this});
            return;
        }
        if (this.f) {
            invalidate();
        }
        b bVar = this.x;
        if (bVar != null) {
            bVar.a(this.e);
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-562582882")) {
            iSurgeon.surgeon$dispatch("-562582882", new Object[]{this});
            return;
        }
        if (this.g) {
            invalidate();
        }
        b bVar = this.x;
        if (bVar != null) {
            bVar.c(this.e);
        }
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(@NotNull MotionEvent event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-470521748")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-470521748", new Object[]{this, event})).booleanValue();
        }
        i.f(event, "event");
        return this.a.d(event) || super.dispatchHoverEvent(event);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(@NotNull KeyEvent event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1716629194")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1716629194", new Object[]{this, event})).booleanValue();
        }
        i.f(event, "event");
        return this.a.e(event) || super.dispatchKeyEvent(event);
    }

    @Override // android.view.View
    @Nullable
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1016085231")) {
            return (AccessibilityNodeProvider) iSurgeon.surgeon$dispatch("1016085231", new Object[]{this});
        }
        x accessibilityNodeProvider = this.a.getAccessibilityNodeProvider(this);
        if (accessibilityNodeProvider == null) {
            return null;
        }
        AccessibilityNodeProvider accessibilityNodeProvider2 = accessibilityNodeProvider.a;
        if (g0.b(accessibilityNodeProvider2)) {
            return accessibilityNodeProvider2;
        }
        return null;
    }

    public final int getCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "813909861") ? ((Integer) iSurgeon.surgeon$dispatch("813909861", new Object[]{this})).intValue() : this.e;
    }

    public final boolean isMinusEnabled() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1447650324") ? ((Boolean) iSurgeon.surgeon$dispatch("1447650324", new Object[]{this})).booleanValue() : this.f;
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "357092893")) {
            iSurgeon.surgeon$dispatch("357092893", new Object[]{this, canvas});
            return;
        }
        i.f(canvas, "canvas");
        super.onDraw(canvas);
        try {
            a(canvas);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1900130926")) {
                iSurgeon2.surgeon$dispatch("-1900130926", new Object[]{this, canvas});
            } else {
                Drawable drawable = this.f ? this.q : this.r;
                if (drawable != null) {
                    drawable.setBounds(this.u);
                    drawable.draw(canvas);
                }
            }
            b(canvas);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1370287528")) {
                iSurgeon3.surgeon$dispatch("-1370287528", new Object[]{this, canvas});
            } else {
                Drawable drawable2 = this.g ? this.s : this.t;
                if (drawable2 != null) {
                    drawable2.setBounds(this.v);
                    drawable2.draw(canvas);
                }
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @Override // android.view.View
    public void onFocusChanged(boolean gainFocus, int direction, @Nullable Rect previouslyFocusedRect) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "643149882")) {
            iSurgeon.surgeon$dispatch("643149882", new Object[]{this, Boolean.valueOf(gainFocus), Integer.valueOf(direction), previouslyFocusedRect});
        } else {
            super.onFocusChanged(gainFocus, direction, previouslyFocusedRect);
            this.a.k(gainFocus, direction, previouslyFocusedRect);
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-641488448")) {
            iSurgeon.surgeon$dispatch("-641488448", new Object[]{this, Integer.valueOf(widthMeasureSpec), Integer.valueOf(heightMeasureSpec)});
            return;
        }
        String strValueOf = String.valueOf(this.e);
        Paint paint = this.c;
        int length = strValueOf.length();
        Rect rect = this.y;
        paint.getTextBounds(strValueOf, 0, length, rect);
        float fWidth = rect.width();
        Companion companion = INSTANCE;
        Context context = getContext();
        i.e(context, "context");
        int iMax = (int) ((this.j * 2) + Math.max(Companion.a(companion, context, 8.0f) + fWidth, this.k));
        Context context2 = getContext();
        i.e(context2, "context");
        setMeasuredDimension(View.resolveSize(iMax, widthMeasureSpec), View.resolveSize((int) Companion.a(companion, context2, 24.0f), heightMeasureSpec));
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-767002133")) {
            iSurgeon.surgeon$dispatch("-767002133", new Object[]{this, Integer.valueOf(w), Integer.valueOf(h), Integer.valueOf(oldw), Integer.valueOf(oldh)});
            return;
        }
        super.onSizeChanged(w, h, oldw, oldh);
        this.h = w;
        float f = h;
        this.i = f;
        float f2 = 2;
        this.m = f / f2;
        float fMin = Math.min(this.j, f);
        this.j = fMin;
        this.l = this.h - (fMin * f2);
        this.n.set(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, fMin, this.i);
        RectF rectF = this.o;
        float f3 = this.j;
        rectF.set(f3, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, this.l + f3, this.i);
        this.p.set(this.j + this.l, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, this.h, this.i);
        float f4 = this.j;
        int i = (int) f4;
        int i2 = (int) (f4 / f2);
        float f5 = this.i;
        int i3 = (int) (f5 / f2);
        int i4 = (int) ((f4 / f2) + this.l + f4);
        int i5 = (int) (f5 / f2);
        int i6 = i / 2;
        this.u.set(i2 - i6, i3 - i6, i2 + i6, i3 + i6);
        this.v.set(i4 - i6, i5 - i6, i4 + i6, i5 + i6);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent event) throws NoWhenBranchMatchedException {
        boolean zContains;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "440683818")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("440683818", new Object[]{this, event})).booleanValue();
        }
        i.f(event, "event");
        float x = event.getX();
        float y = event.getY();
        int action = event.getAction();
        RectF rectF = this.n;
        RectF rectF2 = this.o;
        RectF rectF3 = this.p;
        ClickArea clickArea = null;
        if (action == 0) {
            if (rectF.contains(x, y)) {
                clickArea = ClickArea.MINUS;
            } else if (rectF2.contains(x, y)) {
                clickArea = ClickArea.NUMBER;
            } else if (rectF3.contains(x, y)) {
                clickArea = ClickArea.PLUS;
            }
            this.w = clickArea;
            return clickArea != null;
        }
        if (action != 1) {
            if (action != 3) {
                return super.onTouchEvent(event);
            }
            this.w = null;
            return true;
        }
        ClickArea clickArea2 = this.w;
        if (clickArea2 != null) {
            int i = c.a[clickArea2.ordinal()];
            if (i == 1) {
                zContains = rectF.contains(x, y);
            } else if (i == 2) {
                zContains = rectF2.contains(x, y);
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                zContains = rectF3.contains(x, y);
            }
            if (zContains) {
                performClick();
            }
        }
        this.w = null;
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1496021400")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1496021400", new Object[]{this})).booleanValue();
        }
        super.performClick();
        ClickArea clickArea = this.w;
        if (clickArea != null) {
            int i = c.a[clickArea.ordinal()];
            if (i == 1) {
                c();
            } else if (i == 2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-111921267")) {
                    iSurgeon2.surgeon$dispatch("-111921267", new Object[]{this});
                    return true;
                }
                b bVar = this.x;
                if (bVar != null) {
                    bVar.b(this.e);
                    return true;
                }
            } else if (i == 3) {
                d();
                return true;
            }
        }
        return true;
    }

    public final void setCount(int count) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1010424389")) {
            iSurgeon.surgeon$dispatch("1010424389", new Object[]{this, Integer.valueOf(count)});
            return;
        }
        if (this.e != count) {
            this.e = count;
            invalidate();
            ClickArea clickArea = ClickArea.NUMBER;
            int iOrdinal = clickArea.ordinal();
            d dVar = this.a;
            dVar.h(iOrdinal);
            dVar.q(clickArea.ordinal(), 2048);
        }
    }

    public final void setMinusEnable(boolean enable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "485361434")) {
            iSurgeon.surgeon$dispatch("485361434", new Object[]{this, Boolean.valueOf(enable)});
        } else if (this.f != enable) {
            this.f = enable;
            invalidate();
            this.a.h(ClickArea.MINUS.ordinal());
        }
    }

    public final void setOnCountChangeListener(@Nullable b listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "309819871")) {
            iSurgeon.surgeon$dispatch("309819871", new Object[]{this, listener});
        } else {
            this.x = listener;
        }
    }

    public final void setPlusEnable(boolean enable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-342501964")) {
            iSurgeon.surgeon$dispatch("-342501964", new Object[]{this, Boolean.valueOf(enable)});
        } else if (this.g != enable) {
            this.g = enable;
            invalidate();
            this.a.h(ClickArea.PLUS.ordinal());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PoCounterView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    public /* synthetic */ PoCounterView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PoCounterView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
        d dVar = new d(context);
        this.a = dVar;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        Companion companion = INSTANCE;
        paint.setStrokeWidth(Companion.a(companion, context, 1.0f));
        paint.setColor(Color.parseColor("#EBEBEB"));
        this.b = paint;
        Paint paint2 = new Paint(1);
        paint2.setTextSize(Companion.a(companion, context, 12.0f));
        paint2.setColor(Color.parseColor("#191919"));
        paint2.setTextAlign(Paint.Align.CENTER);
        paint2.setTypeface(Typeface.DEFAULT_BOLD);
        this.c = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(Paint.Style.FILL);
        paint3.setColor(-1);
        this.d = paint3;
        this.e = 1;
        this.f = true;
        this.g = true;
        this.j = Companion.a(companion, context, 24.0f);
        this.k = Companion.a(companion, context, 21.0f);
        this.n = new RectF();
        this.o = new RectF();
        this.p = new RectF();
        this.u = new Rect();
        this.v = new Rect();
        this.y = new Rect();
        setMinimumWidth((int) Companion.a(companion, context, 69.0f));
        setMinimumHeight((int) Companion.a(companion, context, 24.0f));
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1516087911")) {
            iSurgeon.surgeon$dispatch("1516087911", new Object[]{this});
        } else {
            this.q = ContextCompat.c.b(getContext(), 2131233757);
            this.r = ContextCompat.c.b(getContext(), 2131233756);
            this.s = ContextCompat.c.b(getContext(), 2131233759);
            this.t = ContextCompat.c.b(getContext(), 2131233758);
        }
        ViewCompat.p(this, dVar);
        f.j(this);
    }
}
