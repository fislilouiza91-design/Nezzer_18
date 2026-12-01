package com.lazada.msg.ui.view.tabs;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.tabs.BaseAETabLayout;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.d;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AETabLayout extends BaseAETabLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @LayoutRes
    public int A;
    public boolean B;
    public ViewPager2 C;
    public d D;
    public List<?> E;
    public up1.a<?> F;
    public b G;
    public boolean H;
    public Paint w;
    public Rect x;
    public int y;
    public int z;

    public interface a {
    }

    public class b implements d.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // com.google.android.material.tabs.d.b
        public final void l(@NonNull TabLayout.h hVar, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1178959718")) {
                iSurgeon.surgeon$dispatch("1178959718", new Object[]{this, hVar, Integer.valueOf(i)});
                return;
            }
            AETabLayout aETabLayout = AETabLayout.this;
            RecyclerView.Adapter adapter = aETabLayout.C == null ? null : aETabLayout.C.getAdapter();
            if (adapter instanceof d.b) {
                ((d.b) adapter).l(hVar, i);
            } else if (adapter instanceof up1.b) {
                hVar.c(((up1.b) adapter).a());
            }
            AETabLayout.access$200(aETabLayout);
        }
    }

    public AETabLayout(Context context) {
        super(context);
        this.y = 0;
        this.z = 0;
        this.A = -1;
        this.B = true;
        j(context, null, 0);
    }

    public static /* synthetic */ a access$200(AETabLayout aETabLayout) {
        aETabLayout.getClass();
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1908907335")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1908907335", new Object[]{this, motionEvent})).booleanValue();
        }
        if (this.H && motionEvent.getActionMasked() == 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void i(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1932536497")) {
            iSurgeon.surgeon$dispatch("-1932536497", new Object[]{this, str});
            return;
        }
        TabLayout.h hVarNewTab = newTab();
        hVarNewTab.c(str);
        addTab(hVarNewTab);
    }

    public final void j(Context context, AttributeSet attributeSet, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1999446728")) {
            iSurgeon.surgeon$dispatch("-1999446728", new Object[]{this, context, attributeSet, Integer.valueOf(i)});
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.b, i, 0);
        this.y = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.z = typedArrayObtainStyledAttributes.getColor(1, 0);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.A = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        }
        this.H = typedArrayObtainStyledAttributes.getBoolean(3, false);
        typedArrayObtainStyledAttributes.recycle();
        if (isInEditMode()) {
            i("Tab 1");
            i("Tab 2");
            i("Tab 3");
        }
    }

    @Override // com.google.android.material.tabs.TabLayout
    @NonNull
    public TabLayout.h newTab() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1108776358")) {
            return (TabLayout.h) iSurgeon.surgeon$dispatch("1108776358", new Object[]{this});
        }
        TabLayout.h hVarNewTab = super.newTab();
        int i = this.A;
        if (i != -1) {
            hVarNewTab.b(i);
        }
        return hVarNewTab;
    }

    @Override // com.google.android.material.tabs.TabLayout, android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        boolean zBooleanValue;
        int width;
        int height;
        int paddingLeft;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1310113581")) {
            iSurgeon.surgeon$dispatch("-1310113581", new Object[]{this, canvas});
            return;
        }
        super.onDraw(canvas);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-817713449")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-817713449", new Object[]{this})).booleanValue();
        } else {
            if (this.B) {
                this.B = false;
                if (this.y == 0) {
                    Rect rect = this.x;
                    if (rect != null) {
                        rect.setEmpty();
                    }
                } else {
                    if (this.w == null) {
                        Paint paint = new Paint();
                        this.w = paint;
                        paint.setStyle(Paint.Style.FILL);
                        this.w.setAntiAlias(true);
                        this.w.setColor(this.z);
                    }
                    if (this.x == null) {
                        this.x = new Rect();
                    }
                    if (getClipToPadding()) {
                        paddingLeft = getPaddingLeft();
                        width = getWidth() - getPaddingRight();
                        height = getHeight() - getPaddingBottom();
                    } else {
                        width = getWidth();
                        height = getHeight();
                        paddingLeft = 0;
                    }
                    this.x.set(paddingLeft, height - this.y, width, height);
                }
            }
            Rect rect2 = this.x;
            zBooleanValue = (rect2 == null || rect2.isEmpty()) ? false : true;
        }
        if (!zBooleanValue || this.z == 0) {
            return;
        }
        int scrollX = getScrollX();
        boolean z = scrollX != 0;
        if (z) {
            canvas.save();
            canvas.translate(scrollX, BitmapDescriptorFactory.HUE_RED);
        }
        canvas.drawRect(this.x, this.w);
        if (z) {
            canvas.restore();
        }
    }

    public void setLineColor(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2100895429")) {
            iSurgeon.surgeon$dispatch("-2100895429", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        if (this.z != i) {
            this.z = i;
            Paint paint = this.w;
            if (paint != null) {
                paint.setColor(i);
            }
            invalidate();
        }
    }

    public void setLineHeight(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-451757077")) {
            iSurgeon.surgeon$dispatch("-451757077", new Object[]{this, Integer.valueOf(i)});
        } else if (this.y != i) {
            this.y = i;
            this.B = true;
            invalidate();
        }
    }

    public void setTabConfigurationListener(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1310287300")) {
            iSurgeon.surgeon$dispatch("1310287300", new Object[]{this, aVar});
        }
    }

    public void setupWithList(List<?> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "589659301")) {
            iSurgeon.surgeon$dispatch("589659301", new Object[]{this, list});
        } else {
            setupWithList(list, -1);
        }
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void setupWithViewPager(@Nullable ViewPager viewPager, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-644305961")) {
            iSurgeon.surgeon$dispatch("-644305961", new Object[]{this, viewPager, Boolean.valueOf(z)});
            return;
        }
        if (viewPager != null) {
            setupWithViewPager2(null);
            setupWithList(null);
        }
        super.setupWithViewPager(viewPager, z);
    }

    public void setupWithViewPager2(@Nullable ViewPager2 viewPager2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2083943077")) {
            iSurgeon.surgeon$dispatch("-2083943077", new Object[]{this, viewPager2, Boolean.valueOf(z)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-177680167")) {
            iSurgeon2.surgeon$dispatch("-177680167", new Object[]{this, viewPager2, Boolean.TRUE, Boolean.valueOf(z)});
            return;
        }
        d dVar = this.D;
        if (dVar != null) {
            RecyclerView.Adapter<?> adapter = dVar.e;
            if (adapter != null) {
                adapter.unregisterAdapterDataObserver(dVar.i);
                dVar.i = null;
            }
            dVar.a.removeOnTabSelectedListener((TabLayout.d) dVar.h);
            dVar.b.unregisterOnPageChangeCallback(dVar.g);
            dVar.h = null;
            dVar.g = null;
            dVar.e = null;
            dVar.f = false;
            this.D = null;
        }
        this.C = viewPager2;
        if (viewPager2 != null) {
            setupWithViewPager(null);
            setupWithList(null);
            if (this.G == null) {
                this.G = new b();
            }
            d dVar2 = new d(this, viewPager2, z, this.G);
            this.D = dVar2;
            dVar2.a();
        }
    }

    public void updateTab(int i) {
        int tabCount;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1920089658")) {
            iSurgeon.surgeon$dispatch("1920089658", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        if (this.G != null && i < (tabCount = getTabCount())) {
            if (i >= 0) {
                TabLayout.h tabAt = getTabAt(i);
                if (tabAt != null) {
                    this.G.l(tabAt, i);
                    return;
                }
                return;
            }
            for (int i2 = 0; i2 < tabCount; i2++) {
                TabLayout.h tabAt2 = getTabAt(i2);
                if (tabAt2 != null) {
                    this.G.l(tabAt2, i2);
                }
            }
        }
    }

    public void updateTabs() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1922292270")) {
            iSurgeon.surgeon$dispatch("1922292270", new Object[]{this});
        } else {
            updateTab(-1);
        }
    }

    public void setupWithList(List<?> list, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1099598590")) {
            iSurgeon.surgeon$dispatch("1099598590", new Object[]{this, list, Integer.valueOf(i)});
            return;
        }
        up1.a<?> aVar = this.F;
        if (aVar != null) {
            aVar.b();
            this.F = null;
        }
        this.E = list;
        if (list != null) {
            setupWithViewPager(null);
            setupWithViewPager2(null);
            if (this.G == null) {
                this.G = new b();
            }
            up1.a<?> aVar2 = new up1.a<>(this, list, i, this.G);
            this.F = aVar2;
            aVar2.a();
        }
    }

    public AETabLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.y = 0;
        this.z = 0;
        this.A = -1;
        this.B = true;
        j(context, attributeSet, 0);
    }

    public AETabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.y = 0;
        this.z = 0;
        this.A = -1;
        this.B = true;
        j(context, attributeSet, i);
    }

    public void setupWithViewPager2(@Nullable ViewPager2 viewPager2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-67225447")) {
            iSurgeon.surgeon$dispatch("-67225447", new Object[]{this, viewPager2});
        } else {
            setupWithViewPager2(viewPager2, true);
        }
    }
}
