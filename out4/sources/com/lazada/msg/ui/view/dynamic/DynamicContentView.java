package com.lazada.msg.ui.view.dynamic;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.n;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.d;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class DynamicContentView<T, E, V extends View> extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int NO_POSITION = -1;

    @Nullable
    public JSONObject a;
    public int b;

    @Nullable
    public Object c;

    @Nullable
    public T d;
    public final b<E> e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public int l;
    public boolean m;
    public boolean n;
    public boolean o;
    public int p;
    public int q;
    public final n r;

    @Nullable
    protected V rootView;
    public View.OnClickListener s;
    public View.OnLongClickListener t;

    @Nullable
    protected E templateItem;

    public static class a implements View.OnLongClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "10447352")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("10447352", new Object[]{this, view})).booleanValue();
            }
            return false;
        }
    }

    public static class b<E> {
        public boolean a;

        @Nullable
        public AHETemplateItem b;
    }

    public class c implements GestureDetector.OnGestureListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onDown(@NonNull MotionEvent motionEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "557359537")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("557359537", new Object[]{this, motionEvent})).booleanValue();
            }
            return DynamicContentView.this.s != null;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onFling(@NonNull MotionEvent motionEvent, @NonNull MotionEvent motionEvent2, float f, float f2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-915263070")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-915263070", new Object[]{this, motionEvent, motionEvent2, Float.valueOf(f), Float.valueOf(f2)})).booleanValue();
            }
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final void onLongPress(@NonNull MotionEvent motionEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-856584994")) {
                iSurgeon.surgeon$dispatch("-856584994", new Object[]{this, motionEvent});
                return;
            }
            DynamicContentView dynamicContentView = DynamicContentView.this;
            if (dynamicContentView.t != null) {
                dynamicContentView.t.onLongClick(dynamicContentView);
            }
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(@NonNull MotionEvent motionEvent, @NonNull MotionEvent motionEvent2, float f, float f2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1325346811")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1325346811", new Object[]{this, motionEvent, motionEvent2, Float.valueOf(f), Float.valueOf(f2)})).booleanValue();
            }
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final void onShowPress(@NonNull MotionEvent motionEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-832028385")) {
                iSurgeon.surgeon$dispatch("-832028385", new Object[]{this, motionEvent});
                return;
            }
            DynamicContentView dynamicContentView = DynamicContentView.this;
            if (dynamicContentView.k) {
                dynamicContentView.setPressed(true);
                V v = dynamicContentView.rootView;
                if (v != null) {
                    v.setPressed(true);
                }
            }
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(@NonNull MotionEvent motionEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1203619187")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1203619187", new Object[]{this, motionEvent})).booleanValue();
            }
            DynamicContentView dynamicContentView = DynamicContentView.this;
            if (dynamicContentView.s == null) {
                return false;
            }
            dynamicContentView.s.onClick(dynamicContentView);
            return true;
        }
    }

    public DynamicContentView(@NonNull Context context) {
        this(context, null);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004a  */
    public static int getMeasureSpec(int i, int i2, boolean z) {
        int i3 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2017030808")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2017030808", new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z)})).intValue();
        }
        int mode = View.MeasureSpec.getMode(i);
        int iMax = Math.max(0, View.MeasureSpec.getSize(i) - i2);
        int i4 = 1073741824;
        if (mode == Integer.MIN_VALUE) {
            if (z) {
                i3 = 1073741824;
            } else {
                i3 = Integer.MIN_VALUE;
            }
            i4 = i3;
            i3 = iMax;
        } else if (mode == 0) {
            if (z) {
                i3 = 1073741824;
            }
            i4 = i3;
            i3 = iMax;
        } else if (mode != 1073741824) {
            i4 = 0;
        } else {
            i3 = iMax;
        }
        return View.MeasureSpec.makeMeasureSpec(i3, i4);
    }

    private int getNotOnMeasureRenderHeightMeasureSpec() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "988314155") ? ((Integer) iSurgeon.surgeon$dispatch("988314155", new Object[]{this})).intValue() : getDefaultHeightMeasureSpec();
    }

    private int getNotOnMeasureRenderWidthMeasureSpec() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1379711168")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1379711168", new Object[]{this})).intValue();
        }
        return this.m ? this.l : getDefaultWidthMeasureSpec();
    }

    @CallSuper
    public void bindEngineRouter(@NonNull T t) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-284494490")) {
            iSurgeon.surgeon$dispatch("-284494490", new Object[]{this, t});
        } else {
            this.d = t;
        }
    }

    @Nullable
    public abstract V createRootView(@NonNull T t, @NonNull E e);

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-311692330")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-311692330", new Object[]{this, motionEvent})).booleanValue();
        }
        if ((this.s != null && isClickable()) || (this.t != null && isLongClickable())) {
            zOnTouchEvent = this.r.a.a.onTouchEvent(motionEvent);
        }
        if (zOnTouchEvent) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public abstract void fetchTemplate(@NonNull T t, @NonNull E e, @NonNull b<E> bVar);

    public int getDefaultHeightMeasureSpec() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1896054660") ? ((Integer) iSurgeon.surgeon$dispatch("1896054660", new Object[]{this})).intValue() : View.MeasureSpec.makeMeasureSpec(0, 0);
    }

    public int getDefaultWidthMeasureSpec() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "577709127") ? ((Integer) iSurgeon.surgeon$dispatch("577709127", new Object[]{this})).intValue() : View.MeasureSpec.makeMeasureSpec(0, 0);
    }

    @Nullable
    public T getEngineRouter() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-228035301") ? (T) iSurgeon.surgeon$dispatch("-228035301", new Object[]{this}) : this.d;
    }

    @Override // android.view.View
    @Nullable
    public V getRootView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-631365379") ? (V) iSurgeon.surgeon$dispatch("-631365379", new Object[]{this}) : this.rootView;
    }

    public boolean isDownloadTemplate() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1761677078") ? ((Boolean) iSurgeon.surgeon$dispatch("-1761677078", new Object[]{this})).booleanValue() : this.i;
    }

    public abstract void onDownloadTemplate(@NonNull T t, @NonNull E e);

    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-629066055")) {
            iSurgeon.surgeon$dispatch("-629066055", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        if (this.rootView == null || this.d == null) {
            super.onMeasure(i, i2);
            return;
        }
        if (this.j) {
            int paddingRight = getPaddingRight() + getPaddingLeft();
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            int measureSpec = getMeasureSpec(i, paddingRight, this.g);
            int measureSpec2 = getMeasureSpec(i2, paddingBottom, false);
            if (this.o || this.p != measureSpec || this.q != measureSpec2) {
                this.p = measureSpec;
                this.q = measureSpec2;
                this.o = false;
                this.n = true;
                renderTemplate(this.d, this.rootView, this.a, measureSpec, measureSpec2, this.c);
                this.n = false;
            }
        }
        super.onMeasure(i, i2);
    }

    public final void onRootViewAppear() {
        V v;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1444467031")) {
            iSurgeon.surgeon$dispatch("1444467031", new Object[]{this});
            return;
        }
        T t = this.d;
        if (t == null || (v = this.rootView) == null) {
            return;
        }
        onRootViewAppear(t, v, this.b);
    }

    public abstract void onRootViewAppear(@NonNull T t, @NonNull V v, int i);

    public final void onRootViewDisappear() {
        V v;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-632356357")) {
            iSurgeon.surgeon$dispatch("-632356357", new Object[]{this});
            return;
        }
        T t = this.d;
        if (t == null || (v = this.rootView) == null) {
            return;
        }
        onRootViewDisappear(t, v, this.b);
    }

    public abstract void onRootViewDisappear(@NonNull T t, @NonNull V v, int i);

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z) {
        T t;
        V v;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1040643720")) {
            iSurgeon.surgeon$dispatch("-1040643720", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        super.onVisibilityAggregated(z);
        if (!this.f || (t = this.d) == null || (v = this.rootView) == null) {
            return;
        }
        if (z) {
            onRootViewAppear(t, v, this.b);
        } else {
            onRootViewDisappear(t, v, this.b);
        }
    }

    public abstract void renderTemplate(@NonNull T t, @NonNull V v, @Nullable JSONObject jSONObject, int i, int i2, @Nullable Object obj);

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-277060417")) {
            iSurgeon.surgeon$dispatch("-277060417", new Object[]{this});
        } else {
            if (this.n) {
                return;
            }
            super.requestLayout();
        }
    }

    public void setAutoAppear(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-614513918")) {
            iSurgeon.surgeon$dispatch("-614513918", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.f = z;
        }
    }

    public void setData(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1877888284")) {
            iSurgeon.surgeon$dispatch("-1877888284", new Object[]{this, jSONObject});
        } else {
            setData(jSONObject, -1);
        }
    }

    public void setDownloadTemplate(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1744193984")) {
            iSurgeon.surgeon$dispatch("1744193984", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.i = z;
        }
    }

    public void setFullWidth(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1041375177")) {
            iSurgeon.surgeon$dispatch("-1041375177", new Object[]{this, Boolean.valueOf(z)});
        } else if (this.g != z) {
            this.g = z;
            if (this.j) {
                requestLayout();
            }
        }
    }

    public void setOnMeasureRender(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "12916981")) {
            iSurgeon.surgeon$dispatch("12916981", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.j = z;
        }
    }

    public void setOnPreClickListener(@Nullable View.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-29182149")) {
            iSurgeon.surgeon$dispatch("-29182149", new Object[]{this, onClickListener});
            return;
        }
        if (!isClickable()) {
            setClickable(true);
        }
        this.s = onClickListener;
    }

    public void setOnPreLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-902944069")) {
            iSurgeon.surgeon$dispatch("-902944069", new Object[]{this, onLongClickListener});
            return;
        }
        if (!isLongClickable()) {
            setLongClickable(true);
            this.r.a.a.setIsLongpressEnabled(true);
        }
        this.t = onLongClickListener;
        V v = this.rootView;
        if (v != null) {
            v.setOnLongClickListener(onLongClickListener != null ? new a() : null);
        }
    }

    public void setShowPressWhenPreClick(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1065593947")) {
            iSurgeon.surgeon$dispatch("-1065593947", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.k = z;
        }
    }

    public void setSkipTemplateCheck(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1000590383")) {
            iSurgeon.surgeon$dispatch("1000590383", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.h = z;
        }
    }

    public final void setTemplateInfo(@Nullable E e) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "759235466")) {
            iSurgeon.surgeon$dispatch("759235466", new Object[]{this, e});
        } else {
            setTemplateInfo(e, null, true);
        }
    }

    public void setWidthMeasureSpecWhenNotOnMeasureRender(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1614697476")) {
            iSurgeon.surgeon$dispatch("-1614697476", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.l = i;
            this.m = true;
        }
    }

    public DynamicContentView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setData(@Nullable JSONObject jSONObject, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1915034783")) {
            iSurgeon.surgeon$dispatch("1915034783", new Object[]{this, jSONObject, Integer.valueOf(i)});
        } else {
            setData(jSONObject, i, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00fc  */
    public final void setTemplateInfo(@Nullable E e, @Nullable ViewGroup.LayoutParams layoutParams, boolean z) {
        V v;
        DynamicContentView<T, E, V> dynamicContentView;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "306532321")) {
            iSurgeon.surgeon$dispatch("306532321", new Object[]{this, e, layoutParams, Boolean.valueOf(z)});
            return;
        }
        if (this.d == null) {
            throw new IllegalStateException("engineRouter is null");
        }
        if (!Objects.equals(this.templateItem, e)) {
            if (z) {
                this.a = null;
            }
            this.o = true;
            V v2 = this.rootView;
            if (v2 != null) {
                removeView(v2);
                this.rootView = null;
            }
            this.templateItem = e;
            if (e != null) {
                if (this.h) {
                    v = (V) createRootView(this.d, e);
                    this.rootView = v;
                    if (v != null) {
                        if (this.t != null) {
                            v.setOnLongClickListener(new a());
                        }
                        if (!this.j || (jSONObject = this.a) == null) {
                            dynamicContentView = this;
                        } else {
                            dynamicContentView = this;
                            dynamicContentView.renderTemplate(this.d, this.rootView, jSONObject, getNotOnMeasureRenderWidthMeasureSpec(), getNotOnMeasureRenderHeightMeasureSpec(), this.c);
                        }
                        if (layoutParams != null) {
                            addView(dynamicContentView.rootView, layoutParams);
                        } else {
                            addView(dynamicContentView.rootView, generateDefaultLayoutParams());
                        }
                    }
                } else {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    boolean zSupport = InstrumentAPI.support(iSurgeon2, "477184236");
                    b<E> bVar = this.e;
                    if (zSupport) {
                        iSurgeon2.surgeon$dispatch("477184236", new Object[]{this});
                    } else {
                        bVar.a = false;
                        bVar.b = null;
                    }
                    fetchTemplate(this.d, e, bVar);
                    AHETemplateItem aHETemplateItem = bVar.b;
                    boolean z2 = bVar.a;
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "477184236")) {
                        iSurgeon3.surgeon$dispatch("477184236", new Object[]{this});
                    } else {
                        bVar.a = false;
                        bVar.b = null;
                    }
                    if (aHETemplateItem == null) {
                        T t = this.d;
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "1581606504")) {
                            iSurgeon4.surgeon$dispatch("1581606504", new Object[]{this, t, e});
                        } else if (this.i) {
                            onDownloadTemplate(t, e);
                        }
                    } else {
                        if (z2) {
                            T t2 = this.d;
                            ISurgeon iSurgeon5 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon5, "1581606504")) {
                                iSurgeon5.surgeon$dispatch("1581606504", new Object[]{this, t2, e});
                            } else if (this.i) {
                                onDownloadTemplate(t2, e);
                            }
                        }
                        e = (E) aHETemplateItem;
                        v = (V) createRootView(this.d, e);
                        this.rootView = v;
                        if (v != null) {
                            if (this.t != null) {
                                v.setOnLongClickListener(new a());
                            }
                            if (this.j) {
                                dynamicContentView = this;
                            } else {
                                dynamicContentView = this;
                            }
                            if (layoutParams != null) {
                                addView(dynamicContentView.rootView, layoutParams);
                            } else {
                                addView(dynamicContentView.rootView, generateDefaultLayoutParams());
                            }
                        }
                    }
                }
            }
        }
    }

    public DynamicContentView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public void setData(@Nullable JSONObject jSONObject, int i, @Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1481850181")) {
            iSurgeon.surgeon$dispatch("-1481850181", new Object[]{this, jSONObject, Integer.valueOf(i), obj});
        } else {
            setData(jSONObject, i, obj, false);
        }
    }

    public DynamicContentView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.b = -1;
        this.e = new b<>();
        this.r = new n(getContext(), new c());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.B0);
        try {
            this.f = typedArrayObtainStyledAttributes.getBoolean(0, false);
            this.g = typedArrayObtainStyledAttributes.getBoolean(2, true);
            this.h = typedArrayObtainStyledAttributes.getBoolean(5, false);
            this.i = typedArrayObtainStyledAttributes.getBoolean(1, true);
            this.j = typedArrayObtainStyledAttributes.getBoolean(3, false);
            this.k = typedArrayObtainStyledAttributes.getBoolean(4, false);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setData(@Nullable JSONObject jSONObject, int i, @Nullable Object obj, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1307330425")) {
            iSurgeon.surgeon$dispatch("1307330425", new Object[]{this, jSONObject, Integer.valueOf(i), obj, Boolean.valueOf(z)});
            return;
        }
        if (this.a == jSONObject && this.b == i && this.c == obj && !z) {
            return;
        }
        this.a = jSONObject;
        this.b = i;
        this.c = obj;
        if (this.j) {
            this.o = true;
            requestLayout();
            return;
        }
        T t = this.d;
        if (t != null) {
            V v = this.rootView;
            if (v == null) {
                return;
            }
            renderTemplate(t, v, jSONObject, getNotOnMeasureRenderWidthMeasureSpec(), getNotOnMeasureRenderHeightMeasureSpec(), this.c);
            return;
        }
        throw new IllegalStateException("engineRouter is null");
    }
}
