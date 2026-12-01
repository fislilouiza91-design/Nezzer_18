package com.taobao.message.opensdk.view;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.t0;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.d;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.opensdk.view.listener.CycleIconPagerAdapter;
import com.taobao.message.opensdk.view.listener.PageIndicator;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CirclePageIndicator extends View implements PageIndicator {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final int INVALID_POINTER = -1;
    private int mActivePointerId;
    private boolean mCentered;
    private int mCurrentPage;
    private boolean mIsCycleScroll;
    private boolean mIsDragging;
    private float mLastMotionX;
    private ViewPager.h mListener;
    private int mOrientation;
    private float mPageOffset;
    private final Paint mPaintFill;
    private final Paint mPaintPageFill;
    private final Paint mPaintStroke;
    private float mRadius;
    private int mScrollState;
    private boolean mSnap;
    private int mSnapPage;
    private int mTouchSlop;
    private ViewPager mViewPager;

    public static class SavedState extends View.BaseSavedState {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.taobao.message.opensdk.view.CirclePageIndicator.SavedState.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1554535805") ? (SavedState) iSurgeon.surgeon$dispatch("-1554535805", new Object[]{this, parcel}) : new SavedState(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-235442854") ? (SavedState[]) iSurgeon.surgeon$dispatch("-235442854", new Object[]{this, Integer.valueOf(i)}) : new SavedState[i];
            }
        };
        int currentPage;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-734821176")) {
                iSurgeon.surgeon$dispatch("-734821176", new Object[]{this, parcel, Integer.valueOf(i)});
            } else {
                super.writeToParcel(parcel, i);
                parcel.writeInt(this.currentPage);
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.currentPage = parcel.readInt();
        }
    }

    public CirclePageIndicator(Context context) {
        this(context, null);
    }

    private int measureLong(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1808994283")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1808994283", new Object[]{this, Integer.valueOf(i)})).intValue();
        }
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824 || this.mViewPager == null) {
            return size;
        }
        int actualCount = getActualCount();
        float paddingRight = getPaddingRight() + getPaddingLeft();
        float f = this.mRadius;
        int i2 = (int) (((actualCount - 1) * f) + (actualCount * 2 * f) + paddingRight + 1.0f);
        return mode == Integer.MIN_VALUE ? Math.min(i2, size) : i2;
    }

    private int measureShort(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1861110513")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1861110513", new Object[]{this, Integer.valueOf(i)})).intValue();
        }
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824) {
            return size;
        }
        int paddingTop = (int) ((this.mRadius * 2.0f) + getPaddingTop() + getPaddingBottom() + 1.0f);
        return mode == Integer.MIN_VALUE ? Math.min(paddingTop, size) : paddingTop;
    }

    public int getActualCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "216762989")) {
            return ((Integer) iSurgeon.surgeon$dispatch("216762989", new Object[]{this})).intValue();
        }
        ViewPager viewPager = this.mViewPager;
        if (viewPager == null || viewPager.getAdapter() == null) {
            return 0;
        }
        return this.mViewPager.getAdapter() instanceof CycleIconPagerAdapter ? this.mViewPager.getAdapter().getActualCount() : this.mViewPager.getAdapter().getCount();
    }

    public int getFillColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1507433486") ? ((Integer) iSurgeon.surgeon$dispatch("1507433486", new Object[]{this})).intValue() : this.mPaintFill.getColor();
    }

    public int getInstanceCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1907746036")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1907746036", new Object[]{this})).intValue();
        }
        ViewPager viewPager = this.mViewPager;
        if (viewPager == null || viewPager.getAdapter() == null) {
            return 0;
        }
        return this.mViewPager.getAdapter() instanceof CycleIconPagerAdapter ? this.mViewPager.getAdapter().getInstanceCount() : this.mViewPager.getAdapter().getCount();
    }

    public int getOrientation() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-400653730") ? ((Integer) iSurgeon.surgeon$dispatch("-400653730", new Object[]{this})).intValue() : this.mOrientation;
    }

    public int getPageColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "743849242") ? ((Integer) iSurgeon.surgeon$dispatch("743849242", new Object[]{this})).intValue() : this.mPaintPageFill.getColor();
    }

    public float getRadius() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-864683251") ? ((Float) iSurgeon.surgeon$dispatch("-864683251", new Object[]{this})).floatValue() : this.mRadius;
    }

    public int getStrokeColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1507287485") ? ((Integer) iSurgeon.surgeon$dispatch("-1507287485", new Object[]{this})).intValue() : this.mPaintStroke.getColor();
    }

    public float getStrokeWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2029379837") ? ((Float) iSurgeon.surgeon$dispatch("2029379837", new Object[]{this})).floatValue() : this.mPaintStroke.getStrokeWidth();
    }

    public ViewPager getViewPager() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "811525444") ? (ViewPager) iSurgeon.surgeon$dispatch("811525444", new Object[]{this}) : this.mViewPager;
    }

    public boolean isCentered() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-656499317") ? ((Boolean) iSurgeon.surgeon$dispatch("-656499317", new Object[]{this})).booleanValue() : this.mCentered;
    }

    public boolean isSnap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1614882635") ? ((Boolean) iSurgeon.surgeon$dispatch("-1614882635", new Object[]{this})).booleanValue() : this.mSnap;
    }

    @Override // com.taobao.message.opensdk.view.listener.PageIndicator
    public void notifyDataSetChanged() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-239968192")) {
            iSurgeon.surgeon$dispatch("-239968192", new Object[]{this});
            return;
        }
        if (getInstanceCount() > 1) {
            setVisibility(0);
        } else {
            setVisibility(4);
        }
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int actualCount;
        int instanceCount;
        int height;
        int paddingTop;
        int paddingBottom;
        int paddingLeft;
        float f;
        float f2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1015944957")) {
            iSurgeon.surgeon$dispatch("-1015944957", new Object[]{this, canvas});
            return;
        }
        super.onDraw(canvas);
        if (this.mViewPager == null || (actualCount = getActualCount()) == 0 || (instanceCount = getInstanceCount()) == 0) {
            return;
        }
        int count = this.mViewPager.getAdapter() == null ? 0 : this.mViewPager.getAdapter().getCount();
        if (this.mCurrentPage >= count) {
            setCurrentItem(count - 1);
            return;
        }
        if (this.mOrientation == 0) {
            height = getWidth();
            paddingTop = getPaddingLeft();
            paddingBottom = getPaddingRight();
            paddingLeft = getPaddingTop();
        } else {
            height = getHeight();
            paddingTop = getPaddingTop();
            paddingBottom = getPaddingBottom();
            paddingLeft = getPaddingLeft();
        }
        float strokeWidth = this.mRadius;
        float f3 = 6.0f * strokeWidth;
        float f4 = paddingLeft + strokeWidth;
        float f5 = paddingTop + strokeWidth;
        if (this.mCentered) {
            f5 += (((height - paddingTop) - paddingBottom) / 2.0f) - ((instanceCount * f3) / 2.0f);
        }
        if (this.mPaintStroke.getStrokeWidth() > 0.0f) {
            strokeWidth -= this.mPaintStroke.getStrokeWidth() / 2.0f;
        }
        for (int i = 0; i < instanceCount; i++) {
            float f6 = (i * f3) + f5;
            if (this.mOrientation == 0) {
                f2 = f4;
            } else {
                f2 = f6;
                f6 = f4;
            }
            if (this.mPaintPageFill.getAlpha() > 0) {
                canvas.drawCircle(f6, f2, strokeWidth, this.mPaintPageFill);
            }
            float f7 = this.mRadius;
            if (strokeWidth != f7) {
                canvas.drawCircle(f6, f2, f7, this.mPaintStroke);
            }
        }
        boolean z = this.mSnap;
        float f8 = !z ? (this.mPageOffset * f3) + ((z ? this.mSnapPage % instanceCount : this.mCurrentPage % actualCount) * f3) : (this.mCurrentPage % instanceCount) * f3;
        if (this.mOrientation == 0) {
            float f9 = f5 + f8;
            f = f4;
            f4 = f9;
        } else {
            f = f5 + f8;
        }
        canvas.drawCircle(f4, f, this.mRadius, this.mPaintFill);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1319193690")) {
            iSurgeon.surgeon$dispatch("-1319193690", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else if (this.mOrientation == 0) {
            setMeasuredDimension(measureLong(i), measureShort(i2));
        } else {
            setMeasuredDimension(measureShort(i), measureLong(i2));
        }
    }

    @Override // com.taobao.message.opensdk.view.listener.PageIndicator
    public void onPageScrollStateChanged(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-930319012")) {
            iSurgeon.surgeon$dispatch("-930319012", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        this.mScrollState = i;
        ViewPager.h hVar = this.mListener;
        if (hVar != null) {
            hVar.onPageScrollStateChanged(i);
        }
    }

    @Override // com.taobao.message.opensdk.view.listener.PageIndicator
    public void onPageScrolled(int i, float f, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1301028347")) {
            iSurgeon.surgeon$dispatch("1301028347", new Object[]{this, Integer.valueOf(i), Float.valueOf(f), Integer.valueOf(i2)});
            return;
        }
        this.mCurrentPage = i;
        this.mPageOffset = f;
        invalidate();
        int actualCount = getActualCount();
        if (this.mIsCycleScroll && actualCount != 0) {
            i %= actualCount;
        }
        ViewPager.h hVar = this.mListener;
        if (hVar != null) {
            hVar.onPageScrolled(i, f, i2);
        }
    }

    @Override // com.taobao.message.opensdk.view.listener.PageIndicator
    public void onPageSelected(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1998722983")) {
            iSurgeon.surgeon$dispatch("1998722983", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        if (this.mSnap || this.mScrollState == 0) {
            this.mCurrentPage = i;
            this.mSnapPage = i;
            invalidate();
        }
        int actualCount = getActualCount();
        if (this.mIsCycleScroll && actualCount != 0) {
            int instanceCount = getInstanceCount();
            i = (instanceCount <= 0 || instanceCount == actualCount) ? i % actualCount : i % instanceCount;
        }
        ViewPager.h hVar = this.mListener;
        if (hVar != null) {
            hVar.onPageSelected(i);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1291256379")) {
            iSurgeon.surgeon$dispatch("1291256379", new Object[]{this, parcelable});
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        int i = savedState.currentPage;
        this.mCurrentPage = i;
        this.mSnapPage = i;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2047032968")) {
            return (Parcelable) iSurgeon.surgeon$dispatch("2047032968", new Object[]{this});
        }
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.currentPage = this.mCurrentPage;
        return savedState;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:48:0x00be  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:71:0x010d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actualCount;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "249054084")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("249054084", new Object[]{this, motionEvent})).booleanValue();
        }
        if (super.onTouchEvent(motionEvent)) {
            return true;
        }
        if (this.mViewPager == null || getActualCount() == 0) {
            return false;
        }
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.mActivePointerId = motionEvent.getPointerId(0);
            this.mLastMotionX = motionEvent.getX();
        } else if (action == 1) {
            if (!this.mIsDragging) {
                actualCount = getActualCount();
                float width = getWidth();
                float f = width / 2.0f;
                float f2 = width / 6.0f;
                if (this.mCurrentPage <= 0 && motionEvent.getX() < f - f2) {
                    if (action != 3) {
                        this.mViewPager.setCurrentItem(this.mCurrentPage - 1);
                    }
                    return true;
                }
                if (this.mCurrentPage < actualCount - 1 && motionEvent.getX() > f + f2) {
                    if (action != 3) {
                        this.mViewPager.setCurrentItem(this.mCurrentPage + 1);
                    }
                    return true;
                }
            }
            this.mIsDragging = false;
            this.mActivePointerId = -1;
            if (this.mViewPager.isFakeDragging()) {
                try {
                    this.mViewPager.endFakeDrag();
                } catch (NullPointerException e) {
                    e.printStackTrace();
                }
            }
        } else if (action == 2) {
            float x = motionEvent.getX(motionEvent.findPointerIndex(this.mActivePointerId));
            float f3 = x - this.mLastMotionX;
            if (!this.mIsDragging && Math.abs(f3) > this.mTouchSlop) {
                this.mIsDragging = true;
            }
            if (this.mIsDragging) {
                this.mLastMotionX = x;
                ViewPager viewPager = this.mViewPager;
                if (viewPager != null && (viewPager.isFakeDragging() || this.mViewPager.beginFakeDrag())) {
                    this.mViewPager.fakeDragBy(f3);
                }
            }
        } else if (action == 3) {
            if (!this.mIsDragging) {
                actualCount = getActualCount();
                float width2 = getWidth();
                float f4 = width2 / 2.0f;
                float f5 = width2 / 6.0f;
                if (this.mCurrentPage <= 0) {
                }
                if (this.mCurrentPage < actualCount - 1) {
                    if (action != 3) {
                        this.mViewPager.setCurrentItem(this.mCurrentPage + 1);
                    }
                    return true;
                }
            }
            this.mIsDragging = false;
            this.mActivePointerId = -1;
            if (this.mViewPager.isFakeDragging()) {
                this.mViewPager.endFakeDrag();
            }
        } else if (action == 5) {
            int actionIndex = motionEvent.getActionIndex();
            this.mLastMotionX = motionEvent.getX(actionIndex);
            this.mActivePointerId = motionEvent.getPointerId(actionIndex);
        } else if (action == 6) {
            int actionIndex2 = motionEvent.getActionIndex();
            if (motionEvent.getPointerId(actionIndex2) == this.mActivePointerId) {
                this.mActivePointerId = motionEvent.getPointerId(actionIndex2 == 0 ? 1 : 0);
            }
            this.mLastMotionX = motionEvent.getX(motionEvent.findPointerIndex(this.mActivePointerId));
        }
        return true;
    }

    public void setCentered(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "236848901")) {
            iSurgeon.surgeon$dispatch("236848901", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.mCentered = z;
            invalidate();
        }
    }

    @Override // com.taobao.message.opensdk.view.listener.PageIndicator
    public void setCurrentItem(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1438555080")) {
            iSurgeon.surgeon$dispatch("1438555080", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        if (this.mViewPager == null) {
            throw new IllegalStateException("ViewPager has not been bound.");
        }
        if (Env.isDebug()) {
            MessageLog.d("CycleViewPager", "setCurrentItem, item = " + i);
        }
        this.mViewPager.setCurrentItem(i);
        this.mCurrentPage = i;
        invalidate();
    }

    public void setFillColor(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1949352124")) {
            iSurgeon.surgeon$dispatch("1949352124", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.mPaintFill.setColor(i);
            invalidate();
        }
    }

    public void setIsCycleScroll(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-505701066")) {
            iSurgeon.surgeon$dispatch("-505701066", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.mIsCycleScroll = z;
        }
    }

    @Override // com.taobao.message.opensdk.view.listener.PageIndicator
    public void setOnPageChangeListener(ViewPager.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1939691380")) {
            iSurgeon.surgeon$dispatch("1939691380", new Object[]{this, hVar});
        } else {
            this.mListener = hVar;
        }
    }

    public void setOrientation(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1384699756")) {
            iSurgeon.surgeon$dispatch("1384699756", new Object[]{this, Integer.valueOf(i)});
        } else {
            if (i != 0 && i != 1) {
                throw new IllegalArgumentException("Orientation must be either HORIZONTAL or VERTICAL.");
            }
            this.mOrientation = i;
            requestLayout();
        }
    }

    public void setPageColor(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-246922960")) {
            iSurgeon.surgeon$dispatch("-246922960", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.mPaintPageFill.setColor(i);
            invalidate();
        }
    }

    public void setRadius(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-261218737")) {
            iSurgeon.surgeon$dispatch("-261218737", new Object[]{this, Float.valueOf(f)});
        } else {
            this.mRadius = f;
            invalidate();
        }
    }

    public void setSnap(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-495493861")) {
            iSurgeon.surgeon$dispatch("-495493861", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.mSnap = z;
            invalidate();
        }
    }

    public void setStrokeColor(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1438791719")) {
            iSurgeon.surgeon$dispatch("1438791719", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.mPaintStroke.setColor(i);
            invalidate();
        }
    }

    public void setStrokeWidth(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-593673785")) {
            iSurgeon.surgeon$dispatch("-593673785", new Object[]{this, Float.valueOf(f)});
        } else {
            this.mPaintStroke.setStrokeWidth(f);
            invalidate();
        }
    }

    @Override // com.taobao.message.opensdk.view.listener.PageIndicator
    public void setViewPager(ViewPager viewPager) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1809333550")) {
            iSurgeon.surgeon$dispatch("1809333550", new Object[]{this, viewPager});
        } else {
            setViewPager(viewPager, 0);
        }
    }

    public CirclePageIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 2130970605);
    }

    @Override // com.taobao.message.opensdk.view.listener.PageIndicator
    public void setViewPager(ViewPager viewPager, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "254794645")) {
            iSurgeon.surgeon$dispatch("254794645", new Object[]{this, viewPager, Integer.valueOf(i)});
            return;
        }
        ViewPager viewPager2 = this.mViewPager;
        if (viewPager2 == viewPager) {
            return;
        }
        if (viewPager2 != null) {
            viewPager2.setOnPageChangeListener((ViewPager.h) null);
        }
        if (viewPager == null) {
            this.mViewPager = null;
            return;
        }
        if (viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance.");
        }
        this.mViewPager = viewPager;
        viewPager.setOnPageChangeListener(this);
        boolean z = this.mViewPager.getAdapter() != null && (this.mViewPager.getAdapter() instanceof CycleIconPagerAdapter);
        this.mIsCycleScroll = z;
        if (z) {
            this.mSnap = true;
            int count = this.mViewPager.getAdapter().getCount();
            int actualCount = this.mViewPager.getAdapter().getActualCount();
            i = actualCount != 0 ? i + (((count / 2) / actualCount) * actualCount) : 0;
        }
        if (getInstanceCount() > 1) {
            setVisibility(0);
        } else {
            setVisibility(4);
        }
        setCurrentItem(i);
    }

    public CirclePageIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Paint paint = new Paint(1);
        this.mPaintPageFill = paint;
        Paint paint2 = new Paint(1);
        this.mPaintStroke = paint2;
        Paint paint3 = new Paint(1);
        this.mPaintFill = paint3;
        this.mLastMotionX = -1.0f;
        this.mActivePointerId = -1;
        this.mIsCycleScroll = false;
        if (isInEditMode()) {
            return;
        }
        try {
            Resources resources = getResources();
            int color = resources.getColor(2131100086);
            int color2 = resources.getColor(2131100085);
            int integer = resources.getInteger(2131427337);
            int color3 = resources.getColor(2131100087);
            float dimension = resources.getDimension(2131165508);
            float dimension2 = resources.getDimension(2131165507);
            boolean z = resources.getBoolean(2131034117);
            boolean z2 = resources.getBoolean(2131034118);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.U, i, 0);
            this.mCentered = typedArrayObtainStyledAttributes.getBoolean(2, z);
            this.mOrientation = typedArrayObtainStyledAttributes.getInt(1, integer);
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            paint.setColor(typedArrayObtainStyledAttributes.getColor(4, color));
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setColor(typedArrayObtainStyledAttributes.getColor(7, color3));
            paint2.setStrokeWidth(typedArrayObtainStyledAttributes.getDimension(8, dimension));
            paint3.setStyle(style);
            paint3.setColor(typedArrayObtainStyledAttributes.getColor(3, color2));
            this.mRadius = typedArrayObtainStyledAttributes.getDimension(5, dimension2);
            this.mSnap = typedArrayObtainStyledAttributes.getBoolean(6, z2);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            if (drawable != null) {
                setBackgroundDrawable(drawable);
            }
            typedArrayObtainStyledAttributes.recycle();
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            Method method = t0.a;
            this.mTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
