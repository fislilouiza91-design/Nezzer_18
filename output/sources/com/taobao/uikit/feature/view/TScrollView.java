package com.taobao.uikit.feature.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import com.taobao.uikit.feature.callback.CanvasCallback;
import com.taobao.uikit.feature.callback.FocusCallback;
import com.taobao.uikit.feature.callback.InterceptTouchEventCallback;
import com.taobao.uikit.feature.callback.LayoutCallback;
import com.taobao.uikit.feature.callback.MeasureCallback;
import com.taobao.uikit.feature.callback.ScrollCallback;
import com.taobao.uikit.feature.callback.SetClipToPaddingCallBack;
import com.taobao.uikit.feature.callback.TouchEventCallback;
import com.taobao.uikit.feature.features.AbsFeature;
import com.taobao.uikit.utils.FeatureList;
import com.taobao.uikit.utils.IFeatureList;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TScrollView extends ScrollView implements ViewHelper, ViewGroupHelper, IFeatureList<ScrollView> {
    private FeatureList<ScrollView> mFeatureList;
    private List<ViewGroup.OnHierarchyChangeListener> mOnHierarchyChangeListeners;
    private boolean mScrollable;

    public TScrollView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.mFeatureList = new FeatureList<>(this);
        this.mOnHierarchyChangeListeners = new ArrayList();
        this.mScrollable = true;
        this.mFeatureList.init(context, attributeSet, i12);
        super.setOnHierarchyChangeListener(new ViewGroup.OnHierarchyChangeListener() { // from class: com.taobao.uikit.feature.view.TScrollView.1
            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewAdded(View view, View view2) {
                int size = TScrollView.this.mOnHierarchyChangeListeners.size();
                for (int i13 = 0; i13 < size; i13++) {
                    ((ViewGroup.OnHierarchyChangeListener) TScrollView.this.mOnHierarchyChangeListeners.get(i13)).onChildViewAdded(view, view2);
                }
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewRemoved(View view, View view2) {
                int size = TScrollView.this.mOnHierarchyChangeListeners.size();
                for (int i13 = 0; i13 < size; i13++) {
                    ((ViewGroup.OnHierarchyChangeListener) TScrollView.this.mOnHierarchyChangeListeners.get(i13)).onChildViewRemoved(view, view2);
                }
            }
        });
    }

    @Override // com.taobao.uikit.utils.IFeatureList
    public boolean addFeature(AbsFeature<? super ScrollView> absFeature) {
        return this.mFeatureList.addFeature(absFeature);
    }

    @Override // com.taobao.uikit.utils.IFeatureList
    public void clearFeatures() {
        this.mFeatureList.clearFeatures();
    }

    @Override // android.widget.ScrollView, android.view.View
    public void computeScroll() {
        int size = this.mFeatureList.size();
        for (int i12 = 0; i12 < size; i12++) {
            Object obj = (AbsFeature) this.mFeatureList.get(i12);
            if (obj instanceof ScrollCallback) {
                ((ScrollCallback) obj).beforeComputeScroll();
            }
        }
        super.computeScroll();
        for (int i13 = size - 1; i13 >= 0; i13--) {
            Object obj2 = (AbsFeature) this.mFeatureList.get(i13);
            if (obj2 instanceof ScrollCallback) {
                ((ScrollCallback) obj2).afterComputeScroll();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int size = this.mFeatureList.size();
        for (int i12 = 0; i12 < size; i12++) {
            Object obj = (AbsFeature) this.mFeatureList.get(i12);
            if (obj instanceof CanvasCallback) {
                ((CanvasCallback) obj).beforeDispatchDraw(canvas);
            }
        }
        super.dispatchDraw(canvas);
        for (int i13 = size - 1; i13 >= 0; i13--) {
            Object obj2 = (AbsFeature) this.mFeatureList.get(i13);
            if (obj2 instanceof CanvasCallback) {
                ((CanvasCallback) obj2).afterDispatchDraw(canvas);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int size = this.mFeatureList.size();
        for (int i12 = 0; i12 < size; i12++) {
            Object obj = (AbsFeature) this.mFeatureList.get(i12);
            if (obj instanceof TouchEventCallback) {
                ((TouchEventCallback) obj).beforeDispatchTouchEvent(motionEvent);
            }
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        for (int i13 = size - 1; i13 >= 0; i13--) {
            Object obj2 = (AbsFeature) this.mFeatureList.get(i13);
            if (obj2 instanceof TouchEventCallback) {
                ((TouchEventCallback) obj2).afterDispatchTouchEvent(motionEvent);
            }
        }
        return zDispatchTouchEvent;
    }

    @Override // android.widget.ScrollView, android.view.View
    public void draw(Canvas canvas) {
        int size = this.mFeatureList.size();
        for (int i12 = 0; i12 < size; i12++) {
            Object obj = (AbsFeature) this.mFeatureList.get(i12);
            if (obj instanceof CanvasCallback) {
                ((CanvasCallback) obj).beforeDraw(canvas);
            }
        }
        super.draw(canvas);
        for (int i13 = size - 1; i13 >= 0; i13--) {
            Object obj2 = (AbsFeature) this.mFeatureList.get(i13);
            if (obj2 instanceof CanvasCallback) {
                ((CanvasCallback) obj2).afterDraw(canvas);
            }
        }
    }

    @Override // com.taobao.uikit.feature.view.ViewGroupHelper
    public boolean drawChild(Canvas canvas, View view, long j12, int i12) {
        return super.drawChild(canvas, view, j12);
    }

    @Override // com.taobao.uikit.utils.IFeatureList
    public AbsFeature<? super ScrollView> findFeature(Class<? extends AbsFeature<? super ScrollView>> cls) {
        return this.mFeatureList.findFeature(cls);
    }

    @Override // com.taobao.uikit.utils.IFeatureList
    public void init(Context context, AttributeSet attributeSet, int i12) {
        this.mFeatureList.init(context, attributeSet, i12);
    }

    public boolean isScrollable() {
        return this.mScrollable;
    }

    @Override // com.taobao.uikit.feature.view.ViewGroupHelper
    public void measureChild(View view, int i12, int i13, int i14) {
        super.measureChild(view, i12, i13);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int size = this.mFeatureList.size();
        for (int i12 = 0; i12 < size; i12++) {
            Object obj = (AbsFeature) this.mFeatureList.get(i12);
            if (obj instanceof CanvasCallback) {
                ((CanvasCallback) obj).beforeOnDraw(canvas);
            }
        }
        super.onDraw(canvas);
        for (int i13 = size - 1; i13 >= 0; i13--) {
            Object obj2 = (AbsFeature) this.mFeatureList.get(i13);
            if (obj2 instanceof CanvasCallback) {
                ((CanvasCallback) obj2).afterOnDraw(canvas);
            }
        }
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z12, int i12, Rect rect) {
        int size = this.mFeatureList.size();
        for (int i13 = 0; i13 < size; i13++) {
            Object obj = (AbsFeature) this.mFeatureList.get(i13);
            if (obj instanceof FocusCallback) {
                ((FocusCallback) obj).beforeOnFocusChanged(z12, i12, rect);
            }
        }
        super.onFocusChanged(z12, i12, rect);
        for (int i14 = size - 1; i14 >= 0; i14--) {
            Object obj2 = (AbsFeature) this.mFeatureList.get(i14);
            if (obj2 instanceof FocusCallback) {
                ((FocusCallback) obj2).afterOnFocusChanged(z12, i12, rect);
            }
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        for (int size = this.mFeatureList.size() - 1; size >= 0; size--) {
            Object obj = (AbsFeature) this.mFeatureList.get(size);
            if (obj instanceof InterceptTouchEventCallback) {
                zOnInterceptTouchEvent |= ((InterceptTouchEventCallback) obj).onInterceptTouchEvent(motionEvent);
            }
        }
        return zOnInterceptTouchEvent;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        int size = this.mFeatureList.size();
        for (int i16 = 0; i16 < size; i16++) {
            Object obj = (AbsFeature) this.mFeatureList.get(i16);
            if (obj instanceof LayoutCallback) {
                ((LayoutCallback) obj).beforeOnLayout(z12, i12, i13, i14, i15);
            }
        }
        super.onLayout(z12, i12, i13, i14, i15);
        for (int i17 = size - 1; i17 >= 0; i17--) {
            Object obj2 = (AbsFeature) this.mFeatureList.get(i17);
            if (obj2 instanceof LayoutCallback) {
                ((LayoutCallback) obj2).afterOnLayout(z12, i12, i13, i14, i15);
            }
        }
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i12, int i13) {
        int size = this.mFeatureList.size();
        for (int i14 = 0; i14 < size; i14++) {
            Object obj = (AbsFeature) this.mFeatureList.get(i14);
            if (obj instanceof MeasureCallback) {
                ((MeasureCallback) obj).beforeOnMeasure(i12, i13);
            }
        }
        super.onMeasure(i12, i13);
        for (int i15 = size - 1; i15 >= 0; i15--) {
            Object obj2 = (AbsFeature) this.mFeatureList.get(i15);
            if (obj2 instanceof MeasureCallback) {
                ((MeasureCallback) obj2).afterOnMeasure(i12, i13);
            }
        }
    }

    @Override // android.view.View
    public void onScrollChanged(int i12, int i13, int i14, int i15) {
        int size = this.mFeatureList.size();
        for (int i16 = 0; i16 < size; i16++) {
            Object obj = (AbsFeature) this.mFeatureList.get(i16);
            if (obj instanceof ScrollCallback) {
                ((ScrollCallback) obj).beforeOnScrollChanged(i12, i13, i14, i15);
            }
        }
        super.onScrollChanged(i12, i13, i14, i15);
        for (int i17 = size - 1; i17 >= 0; i17--) {
            Object obj2 = (AbsFeature) this.mFeatureList.get(i17);
            if (obj2 instanceof ScrollCallback) {
                ((ScrollCallback) obj2).afterOnScrollChanged(i12, i13, i14, i15);
            }
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int size = this.mFeatureList.size();
        for (int i12 = 0; i12 < size; i12++) {
            Object obj = (AbsFeature) this.mFeatureList.get(i12);
            if (obj instanceof TouchEventCallback) {
                ((TouchEventCallback) obj).beforeOnTouchEvent(motionEvent);
            }
        }
        boolean zOnTouchEvent = this.mScrollable ? super.onTouchEvent(motionEvent) : false;
        for (int i13 = size - 1; i13 >= 0; i13--) {
            Object obj2 = (AbsFeature) this.mFeatureList.get(i13);
            if (obj2 instanceof TouchEventCallback) {
                ((TouchEventCallback) obj2).afterOnTouchEvent(motionEvent);
            }
        }
        return zOnTouchEvent;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z12) {
        int size = this.mFeatureList.size();
        for (int i12 = 0; i12 < size; i12++) {
            Object obj = (AbsFeature) this.mFeatureList.get(i12);
            if (obj instanceof FocusCallback) {
                ((FocusCallback) obj).beforeOnWindowFocusChanged(z12);
            }
        }
        super.onWindowFocusChanged(z12);
        for (int i13 = size - 1; i13 >= 0; i13--) {
            Object obj2 = (AbsFeature) this.mFeatureList.get(i13);
            if (obj2 instanceof FocusCallback) {
                ((FocusCallback) obj2).afterOnWindowFocusChanged(z12);
            }
        }
    }

    @Override // com.taobao.uikit.utils.IFeatureList
    public boolean removeFeature(Class<? extends AbsFeature<? super ScrollView>> cls) {
        return this.mFeatureList.removeFeature(cls);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z12) {
        FeatureList<ScrollView> featureList = this.mFeatureList;
        if (featureList == null) {
            super.setClipToPadding(z12);
            return;
        }
        int size = featureList.size();
        for (int i12 = 0; i12 < size; i12++) {
            Object obj = (AbsFeature) this.mFeatureList.get(i12);
            if (obj instanceof SetClipToPaddingCallBack) {
                ((SetClipToPaddingCallBack) obj).beforeSetClipToPadding(z12);
            }
        }
        super.setClipToPadding(z12);
        for (int i13 = size - 1; i13 >= 0; i13--) {
            Object obj2 = (AbsFeature) this.mFeatureList.get(i13);
            if (obj2 instanceof SetClipToPaddingCallBack) {
                ((SetClipToPaddingCallBack) obj2).afterSetClipToPadding(z12);
            }
        }
    }

    @Override // com.taobao.uikit.feature.view.ViewHelper
    public void setMeasuredDimension(long j12, long j13) {
        super.setMeasuredDimension((int) j12, (int) j13);
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.mOnHierarchyChangeListeners.add(onHierarchyChangeListener);
    }

    public void setScrollingEnabled(boolean z12) {
        this.mScrollable = z12;
    }

    public TScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TScrollView(Context context) {
        this(context, null);
    }
}
