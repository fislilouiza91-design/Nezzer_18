package com.taobao.uikit.feature.view;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.taobao.uikit.feature.callback.CanvasCallback;
import com.taobao.uikit.feature.callback.FocusCallback;
import com.taobao.uikit.feature.callback.ImageCallback;
import com.taobao.uikit.feature.callback.ImageSaveCallback;
import com.taobao.uikit.feature.callback.LayoutCallback;
import com.taobao.uikit.feature.callback.MeasureCallback;
import com.taobao.uikit.feature.callback.ScrollCallback;
import com.taobao.uikit.feature.callback.TouchEventCallback;
import com.taobao.uikit.feature.features.AbsFeature;
import com.taobao.uikit.utils.FeatureList;
import com.taobao.uikit.utils.IFeatureList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TImageView extends ImageView implements ViewHelper, IFeatureList<ImageView> {
    private FeatureList<ImageView> mFeatureList;

    public TImageView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        FeatureList<ImageView> featureList = new FeatureList<>(this);
        this.mFeatureList = featureList;
        featureList.init(context, attributeSet, i12);
    }

    @Override // com.taobao.uikit.utils.IFeatureList
    public boolean addFeature(AbsFeature<? super ImageView> absFeature) {
        return this.mFeatureList.addFeature(absFeature);
    }

    @Override // com.taobao.uikit.utils.IFeatureList
    public void clearFeatures() {
        this.mFeatureList.clearFeatures();
    }

    @Override // android.view.View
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

    @Override // android.view.View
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

    @Override // android.view.View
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

    @Override // android.view.View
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

    @Override // com.taobao.uikit.utils.IFeatureList
    public AbsFeature<? super ImageView> findFeature(Class<? extends AbsFeature<? super ImageView>> cls) {
        return this.mFeatureList.findFeature(cls);
    }

    @Override // com.taobao.uikit.utils.IFeatureList
    public void init(Context context, AttributeSet attributeSet, int i12) {
        this.mFeatureList.init(context, attributeSet, i12);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.widget.ImageView, android.view.View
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

    @Override // android.view.View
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

    @Override // android.widget.ImageView, android.view.View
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
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int size = this.mFeatureList.size();
        for (int i12 = 0; i12 < size; i12++) {
            Object obj = (AbsFeature) this.mFeatureList.get(i12);
            if (obj instanceof TouchEventCallback) {
                ((TouchEventCallback) obj).beforeOnTouchEvent(motionEvent);
            }
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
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

    @Override // android.view.View
    public boolean performLongClick() {
        int size = this.mFeatureList.size();
        for (int i12 = 0; i12 < size; i12++) {
            Object obj = (AbsFeature) this.mFeatureList.get(i12);
            if (obj instanceof ImageSaveCallback) {
                ((ImageSaveCallback) obj).beforePerformLongClick();
            }
        }
        boolean zPerformLongClick = super.performLongClick();
        for (int i13 = size - 1; i13 >= 0; i13--) {
            Object obj2 = (AbsFeature) this.mFeatureList.get(i13);
            if (obj2 instanceof ImageSaveCallback) {
                ((ImageSaveCallback) obj2).afterPerformLongClick();
            }
        }
        return zPerformLongClick;
    }

    @Override // com.taobao.uikit.utils.IFeatureList
    public boolean removeFeature(Class<? extends AbsFeature<? super ImageView>> cls) {
        return this.mFeatureList.removeFeature(cls);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        FeatureList<ImageView> featureList = this.mFeatureList;
        if (featureList != null) {
            int size = featureList.size();
            for (int i12 = 0; i12 < size; i12++) {
                if (this.mFeatureList.get(i12) instanceof ImageCallback) {
                    drawable = ((ImageCallback) this.mFeatureList.get(i12)).wrapImageDrawable(drawable);
                }
            }
        }
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i12) {
        Drawable drawable = getResources().getDrawable(i12);
        FeatureList<ImageView> featureList = this.mFeatureList;
        if (featureList != null) {
            int size = featureList.size();
            for (int i13 = 0; i13 < size; i13++) {
                if (this.mFeatureList.get(i13) instanceof ImageCallback) {
                    drawable = ((ImageCallback) this.mFeatureList.get(i13)).wrapImageDrawable(drawable);
                }
            }
        }
        super.setImageDrawable(drawable);
    }

    @Override // com.taobao.uikit.feature.view.ViewHelper
    public void setMeasuredDimension(long j12, long j13) {
        super.setMeasuredDimension((int) j12, (int) j13);
    }

    public TImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TImageView(Context context) {
        super(context);
        this.mFeatureList = new FeatureList<>(this);
    }
}
