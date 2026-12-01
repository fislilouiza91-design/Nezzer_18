package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.annotation.CallSuper;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.d1;
import androidx.core.view.g0;
import androidx.customview.view.AbsSavedState;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.uc.webview.export.extension.UCCore;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.WeakHashMap;
import v1.w;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ViewPager extends ViewGroup {
    private static final int CLOSE_ENOUGH = 2;
    private static final boolean DEBUG = false;
    private static final int DEFAULT_GUTTER_SIZE = 16;
    private static final int DEFAULT_OFFSCREEN_PAGES = 1;
    private static final int DRAW_ORDER_DEFAULT = 0;
    private static final int DRAW_ORDER_FORWARD = 1;
    private static final int DRAW_ORDER_REVERSE = 2;
    private static final int INVALID_POINTER = -1;
    private static final int MAX_SETTLE_DURATION = 600;
    private static final int MIN_DISTANCE_FOR_FLING = 25;
    private static final int MIN_FLING_VELOCITY = 400;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SETTLING = 2;
    private static final String TAG = "ViewPager";
    private static final boolean USE_CACHE = false;
    private int mActivePointerId;
    androidx.viewpager.widget.a mAdapter;
    private List<g> mAdapterChangeListeners;
    private int mBottomPageBounds;
    private boolean mCalledSuper;
    private int mChildHeightMeasureSpec;
    private int mChildWidthMeasureSpec;
    private int mCloseEnough;
    int mCurItem;
    private int mDecorChildCount;
    private int mDefaultGutterSize;
    private int mDrawingOrder;
    private ArrayList<View> mDrawingOrderedChildren;
    private final Runnable mEndScrollRunnable;
    private int mExpectedAdapterCount;
    private long mFakeDragBeginTime;
    private boolean mFakeDragging;
    private boolean mFirstLayout;
    private float mFirstOffset;
    private int mFlingDistance;
    private int mGutterSize;
    private boolean mInLayout;
    private float mInitialMotionX;
    private float mInitialMotionY;
    private h mInternalPageChangeListener;
    private boolean mIsBeingDragged;
    private boolean mIsScrollStarted;
    private boolean mIsUnableToDrag;
    private final ArrayList<e> mItems;
    private float mLastMotionX;
    private float mLastMotionY;
    private float mLastOffset;
    private EdgeEffect mLeftEdge;
    private Drawable mMarginDrawable;
    private int mMaximumVelocity;
    private int mMinimumVelocity;
    private boolean mNeedCalculatePageOffsets;
    private j mObserver;
    private int mOffscreenPageLimit;
    private h mOnPageChangeListener;
    private List<h> mOnPageChangeListeners;
    private int mPageMargin;
    private i mPageTransformer;
    private int mPageTransformerLayerType;
    private boolean mPopulatePending;
    private Parcelable mRestoredAdapterState;
    private ClassLoader mRestoredClassLoader;
    private int mRestoredCurItem;
    private EdgeEffect mRightEdge;
    private int mScrollState;
    private Scroller mScroller;
    private boolean mScrollingCacheEnabled;
    private final e mTempItem;
    private final Rect mTempRect;
    private int mTopPageBounds;
    private int mTouchSlop;
    private VelocityTracker mVelocityTracker;
    static final int[] LAYOUT_ATTRS = {R.attr.layout_gravity};
    private static final Comparator<e> COMPARATOR = new a();
    private static final Interpolator sInterpolator = new b();
    private static final l sPositionComparator = new l();

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface DecorView {
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        Parcelable adapterState;
        ClassLoader loader;
        int position;

        public static class a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i12) {
                return new SavedState[i12];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }
        }

        public SavedState(@NonNull Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("FragmentPager.SavedState{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" position=");
            return com.alibaba.fastjson.serializer.b.c(this.position, "}", sb2);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i12) {
            super.writeToParcel(parcel, i12);
            parcel.writeInt(this.position);
            parcel.writeParcelable(this.adapterState, i12);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.position = parcel.readInt();
            this.adapterState = parcel.readParcelable(classLoader);
            this.loader = classLoader;
        }
    }

    public static class a implements Comparator<e> {
        @Override // java.util.Comparator
        public final int compare(e eVar, e eVar2) {
            return eVar.f4124b - eVar2.f4124b;
        }
    }

    public static class b implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f12) {
            float f13 = f12 - 1.0f;
            return (f13 * f13 * f13 * f13 * f13) + 1.0f;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ViewPager viewPager = ViewPager.this;
            viewPager.setScrollState(0);
            viewPager.populate();
        }
    }

    public class d implements g0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Rect f4121a = new Rect();

        public d() {
        }

        @Override // androidx.core.view.g0
        public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
            WindowInsetsCompat windowInsetsCompatK = ViewCompat.k(view, windowInsetsCompat);
            if (windowInsetsCompatK.f2439a.m()) {
                return windowInsetsCompatK;
            }
            int iB = windowInsetsCompatK.b();
            Rect rect = this.f4121a;
            rect.left = iB;
            rect.top = windowInsetsCompatK.d();
            rect.right = windowInsetsCompatK.c();
            rect.bottom = windowInsetsCompatK.a();
            ViewPager viewPager = ViewPager.this;
            int childCount = viewPager.getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                WindowInsetsCompat windowInsetsCompatB = ViewCompat.b(viewPager.getChildAt(i12), windowInsetsCompatK);
                rect.left = Math.min(windowInsetsCompatB.b(), rect.left);
                rect.top = Math.min(windowInsetsCompatB.d(), rect.top);
                rect.right = Math.min(windowInsetsCompatB.c(), rect.right);
                rect.bottom = Math.min(windowInsetsCompatB.a(), rect.bottom);
            }
            return windowInsetsCompatK.f(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f4123a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4124b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f4125c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f4126d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f4127e;
    }

    public class f extends androidx.core.view.a {
        public f() {
        }

        /* JADX WARN: Code duplicated, block: B:7:0x001a  */
        @Override // androidx.core.view.a
        public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            boolean z12;
            androidx.viewpager.widget.a aVar;
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            ViewPager viewPager = ViewPager.this;
            androidx.viewpager.widget.a aVar2 = viewPager.mAdapter;
            if (aVar2 != null) {
                z12 = aVar2.getCount() > 1;
            }
            accessibilityEvent.setScrollable(z12);
            if (accessibilityEvent.getEventType() != 4096 || (aVar = viewPager.mAdapter) == null) {
                return;
            }
            accessibilityEvent.setItemCount(aVar.getCount());
            accessibilityEvent.setFromIndex(viewPager.mCurItem);
            accessibilityEvent.setToIndex(viewPager.mCurItem);
        }

        @Override // androidx.core.view.a
        public final void onInitializeAccessibilityNodeInfo(View view, w wVar) {
            super.onInitializeAccessibilityNodeInfo(view, wVar);
            wVar.j(ViewPager.class.getName());
            ViewPager viewPager = ViewPager.this;
            androidx.viewpager.widget.a aVar = viewPager.mAdapter;
            wVar.f71184a.setScrollable(aVar != null && aVar.getCount() > 1);
            if (viewPager.canScrollHorizontally(1)) {
                wVar.a(4096);
            }
            if (viewPager.canScrollHorizontally(-1)) {
                wVar.a(8192);
            }
        }

        @Override // androidx.core.view.a
        public final boolean performAccessibilityAction(View view, int i12, Bundle bundle) {
            if (super.performAccessibilityAction(view, i12, bundle)) {
                return true;
            }
            ViewPager viewPager = ViewPager.this;
            if (i12 == 4096) {
                if (!viewPager.canScrollHorizontally(1)) {
                    return false;
                }
                viewPager.setCurrentItem(viewPager.mCurItem + 1);
                return true;
            }
            if (i12 != 8192 || !viewPager.canScrollHorizontally(-1)) {
                return false;
            }
            viewPager.setCurrentItem(viewPager.mCurItem - 1);
            return true;
        }
    }

    public interface g {
        void a(@NonNull ViewPager viewPager, @Nullable androidx.viewpager.widget.a aVar, @Nullable androidx.viewpager.widget.a aVar2);
    }

    public interface h {
        void onPageScrollStateChanged(int i12);

        void onPageScrolled(int i12, float f12, @Px int i13);

        void onPageSelected(int i12);
    }

    public interface i {
    }

    public class j extends DataSetObserver {
        public j() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            ViewPager.this.dataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            ViewPager.this.dataSetChanged();
        }
    }

    public static class k implements h {
        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageScrollStateChanged(int i12) {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrolled(int i12, float f12, int i13) {
        }
    }

    public static class l implements Comparator<View> {
        @Override // java.util.Comparator
        public final int compare(View view, View view2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            LayoutParams layoutParams2 = (LayoutParams) view2.getLayoutParams();
            boolean z12 = layoutParams.isDecor;
            if (z12 != layoutParams2.isDecor) {
                return z12 ? 1 : -1;
            }
            return layoutParams.position - layoutParams2.position;
        }
    }

    public ViewPager(@NonNull Context context) {
        super(context);
        this.mItems = new ArrayList<>();
        this.mTempItem = new e();
        this.mTempRect = new Rect();
        this.mRestoredCurItem = -1;
        this.mRestoredAdapterState = null;
        this.mRestoredClassLoader = null;
        this.mFirstOffset = -3.4028235E38f;
        this.mLastOffset = Float.MAX_VALUE;
        this.mOffscreenPageLimit = 1;
        this.mActivePointerId = -1;
        this.mFirstLayout = true;
        this.mNeedCalculatePageOffsets = false;
        this.mEndScrollRunnable = new c();
        this.mScrollState = 0;
        initViewPager();
    }

    private void calculatePageOffsets(e eVar, int i12, e eVar2) {
        int i13;
        int i14;
        e eVar3;
        e eVar4;
        int count = this.mAdapter.getCount();
        int clientWidth = getClientWidth();
        float f12 = clientWidth > 0 ? this.mPageMargin / clientWidth : 0.0f;
        if (eVar2 != null) {
            int i15 = eVar2.f4124b;
            int i16 = eVar.f4124b;
            if (i15 < i16) {
                float pageWidth = eVar2.f4127e + eVar2.f4126d + f12;
                int i17 = i15 + 1;
                int i18 = 0;
                while (i17 <= eVar.f4124b && i18 < this.mItems.size()) {
                    e eVar5 = this.mItems.get(i18);
                    while (true) {
                        eVar4 = eVar5;
                        if (i17 <= eVar4.f4124b || i18 >= this.mItems.size() - 1) {
                            break;
                        }
                        i18++;
                        eVar5 = this.mItems.get(i18);
                    }
                    while (i17 < eVar4.f4124b) {
                        pageWidth += this.mAdapter.getPageWidth(i17) + f12;
                        i17++;
                    }
                    eVar4.f4127e = pageWidth;
                    pageWidth += eVar4.f4126d + f12;
                    i17++;
                }
            } else if (i15 > i16) {
                int size = this.mItems.size() - 1;
                float pageWidth2 = eVar2.f4127e;
                while (true) {
                    i15--;
                    if (i15 < eVar.f4124b || size < 0) {
                        break;
                    }
                    e eVar6 = this.mItems.get(size);
                    while (true) {
                        eVar3 = eVar6;
                        if (i15 >= eVar3.f4124b || size <= 0) {
                            break;
                        }
                        size--;
                        eVar6 = this.mItems.get(size);
                    }
                    while (i15 > eVar3.f4124b) {
                        pageWidth2 -= this.mAdapter.getPageWidth(i15) + f12;
                        i15--;
                    }
                    pageWidth2 -= eVar3.f4126d + f12;
                    eVar3.f4127e = pageWidth2;
                }
            }
        }
        int size2 = this.mItems.size();
        float pageWidth3 = eVar.f4127e;
        int i19 = eVar.f4124b;
        int i22 = i19 - 1;
        this.mFirstOffset = i19 == 0 ? pageWidth3 : -3.4028235E38f;
        int i23 = count - 1;
        this.mLastOffset = i19 == i23 ? (eVar.f4126d + pageWidth3) - 1.0f : Float.MAX_VALUE;
        int i24 = i12 - 1;
        while (i24 >= 0) {
            e eVar7 = this.mItems.get(i24);
            while (true) {
                i14 = eVar7.f4124b;
                if (i22 <= i14) {
                    break;
                }
                pageWidth3 -= this.mAdapter.getPageWidth(i22) + f12;
                i22--;
            }
            pageWidth3 -= eVar7.f4126d + f12;
            eVar7.f4127e = pageWidth3;
            if (i14 == 0) {
                this.mFirstOffset = pageWidth3;
            }
            i24--;
            i22--;
        }
        float pageWidth4 = eVar.f4127e + eVar.f4126d + f12;
        int i25 = eVar.f4124b + 1;
        int i26 = i12 + 1;
        while (i26 < size2) {
            e eVar8 = this.mItems.get(i26);
            while (true) {
                i13 = eVar8.f4124b;
                if (i25 >= i13) {
                    break;
                }
                pageWidth4 += this.mAdapter.getPageWidth(i25) + f12;
                i25++;
            }
            if (i13 == i23) {
                this.mLastOffset = (eVar8.f4126d + pageWidth4) - 1.0f;
            }
            eVar8.f4127e = pageWidth4;
            pageWidth4 += eVar8.f4126d + f12;
            i26++;
            i25++;
        }
        this.mNeedCalculatePageOffsets = false;
    }

    private void completeScroll(boolean z12) {
        boolean z13 = this.mScrollState == 2;
        if (z13) {
            setScrollingCacheEnabled(false);
            if (!this.mScroller.isFinished()) {
                this.mScroller.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.mScroller.getCurrX();
                int currY = this.mScroller.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        pageScrolled(currX);
                    }
                }
            }
        }
        this.mPopulatePending = false;
        for (int i12 = 0; i12 < this.mItems.size(); i12++) {
            e eVar = this.mItems.get(i12);
            if (eVar.f4125c) {
                eVar.f4125c = false;
                z13 = true;
            }
        }
        if (z13) {
            if (!z12) {
                this.mEndScrollRunnable.run();
                return;
            }
            Runnable runnable = this.mEndScrollRunnable;
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
            ViewCompat.d.m(this, runnable);
        }
    }

    private int determineTargetPage(int i12, float f12, int i13, int i14) {
        if (Math.abs(i14) <= this.mFlingDistance || Math.abs(i13) <= this.mMinimumVelocity) {
            i12 += (int) (f12 + (i12 >= this.mCurItem ? 0.4f : 0.6f));
        } else if (i13 <= 0) {
            i12++;
        }
        if (this.mItems.size() > 0) {
            return Math.max(this.mItems.get(0).f4124b, Math.min(i12, ((e) ah1.c.a(1, this.mItems)).f4124b));
        }
        return i12;
    }

    private void dispatchOnPageScrolled(int i12, float f12, int i13) {
        h hVar = this.mOnPageChangeListener;
        if (hVar != null) {
            hVar.onPageScrolled(i12, f12, i13);
        }
        List<h> list = this.mOnPageChangeListeners;
        if (list != null) {
            int size = list.size();
            for (int i14 = 0; i14 < size; i14++) {
                h hVar2 = this.mOnPageChangeListeners.get(i14);
                if (hVar2 != null) {
                    hVar2.onPageScrolled(i12, f12, i13);
                }
            }
        }
        h hVar3 = this.mInternalPageChangeListener;
        if (hVar3 != null) {
            hVar3.onPageScrolled(i12, f12, i13);
        }
    }

    private void dispatchOnPageSelected(int i12) {
        h hVar = this.mOnPageChangeListener;
        if (hVar != null) {
            hVar.onPageSelected(i12);
        }
        List<h> list = this.mOnPageChangeListeners;
        if (list != null) {
            int size = list.size();
            for (int i13 = 0; i13 < size; i13++) {
                h hVar2 = this.mOnPageChangeListeners.get(i13);
                if (hVar2 != null) {
                    hVar2.onPageSelected(i12);
                }
            }
        }
        h hVar3 = this.mInternalPageChangeListener;
        if (hVar3 != null) {
            hVar3.onPageSelected(i12);
        }
    }

    private void dispatchOnScrollStateChanged(int i12) {
        h hVar = this.mOnPageChangeListener;
        if (hVar != null) {
            hVar.onPageScrollStateChanged(i12);
        }
        List<h> list = this.mOnPageChangeListeners;
        if (list != null) {
            int size = list.size();
            for (int i13 = 0; i13 < size; i13++) {
                h hVar2 = this.mOnPageChangeListeners.get(i13);
                if (hVar2 != null) {
                    hVar2.onPageScrollStateChanged(i12);
                }
            }
        }
        h hVar3 = this.mInternalPageChangeListener;
        if (hVar3 != null) {
            hVar3.onPageScrollStateChanged(i12);
        }
    }

    private void enableLayers(boolean z12) {
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            getChildAt(i12).setLayerType(z12 ? this.mPageTransformerLayerType : 0, null);
        }
    }

    private void endDrag() {
        this.mIsBeingDragged = false;
        this.mIsUnableToDrag = false;
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    private Rect getChildRectInPagerCoordinates(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left = viewGroup.getLeft() + rect.left;
            rect.right = viewGroup.getRight() + rect.right;
            rect.top = viewGroup.getTop() + rect.top;
            rect.bottom = viewGroup.getBottom() + rect.bottom;
            parent = viewGroup.getParent();
        }
        return rect;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private e infoForCurrentScrollPosition() {
        int i12;
        int clientWidth = getClientWidth();
        float f12 = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f13 = clientWidth > 0 ? this.mPageMargin / clientWidth : 0.0f;
        e eVar = null;
        float f14 = 0.0f;
        int i13 = -1;
        int i14 = 0;
        boolean z12 = true;
        while (i14 < this.mItems.size()) {
            e eVar2 = this.mItems.get(i14);
            if (!z12 && eVar2.f4124b != (i12 = i13 + 1)) {
                eVar2 = this.mTempItem;
                eVar2.f4127e = f12 + f14 + f13;
                eVar2.f4124b = i12;
                eVar2.f4126d = this.mAdapter.getPageWidth(i12);
                i14--;
            }
            e eVar3 = eVar2;
            f12 = eVar3.f4127e;
            float f15 = eVar3.f4126d + f12 + f13;
            if (!z12 && scrollX < f12) {
                break;
            }
            if (scrollX < f15 || i14 == this.mItems.size() - 1) {
                return eVar3;
            }
            int i15 = eVar3.f4124b;
            float f16 = eVar3.f4126d;
            i14++;
            i13 = i15;
            f14 = f16;
            eVar = eVar3;
            z12 = false;
        }
        return eVar;
    }

    private static boolean isDecorView(@NonNull View view) {
        return view.getClass().getAnnotation(DecorView.class) != null;
    }

    private boolean isGutterDrag(float f12, float f13) {
        if (f12 >= this.mGutterSize || f13 <= 0.0f) {
            return f12 > ((float) (getWidth() - this.mGutterSize)) && f13 < 0.0f;
        }
        return true;
    }

    private void onSecondaryPointerUp(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.mActivePointerId) {
            int i12 = actionIndex == 0 ? 1 : 0;
            this.mLastMotionX = motionEvent.getX(i12);
            this.mActivePointerId = motionEvent.getPointerId(i12);
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    private boolean pageScrolled(int i12) {
        if (this.mItems.size() == 0) {
            if (this.mFirstLayout) {
                return false;
            }
            this.mCalledSuper = false;
            onPageScrolled(0, 0.0f, 0);
            if (this.mCalledSuper) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        e eVarInfoForCurrentScrollPosition = infoForCurrentScrollPosition();
        int clientWidth = getClientWidth();
        int i13 = this.mPageMargin;
        int i14 = clientWidth + i13;
        float f12 = clientWidth;
        int i15 = eVarInfoForCurrentScrollPosition.f4124b;
        float f13 = ((i12 / f12) - eVarInfoForCurrentScrollPosition.f4127e) / (eVarInfoForCurrentScrollPosition.f4126d + (i13 / f12));
        this.mCalledSuper = false;
        onPageScrolled(i15, f13, (int) (i14 * f13));
        if (this.mCalledSuper) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    private boolean performDrag(float f12) {
        boolean z12;
        boolean z13;
        float f13 = this.mLastMotionX - f12;
        this.mLastMotionX = f12;
        float scrollX = getScrollX() + f13;
        float clientWidth = getClientWidth();
        float f14 = this.mFirstOffset * clientWidth;
        float f15 = this.mLastOffset * clientWidth;
        boolean z14 = false;
        e eVar = this.mItems.get(0);
        e eVar2 = (e) ah1.c.a(1, this.mItems);
        if (eVar.f4124b != 0) {
            f14 = eVar.f4127e * clientWidth;
            z12 = false;
        } else {
            z12 = true;
        }
        if (eVar2.f4124b != this.mAdapter.getCount() - 1) {
            f15 = eVar2.f4127e * clientWidth;
            z13 = false;
        } else {
            z13 = true;
        }
        if (scrollX < f14) {
            if (z12) {
                this.mLeftEdge.onPull(Math.abs(f14 - scrollX) / clientWidth);
                z14 = true;
            }
            scrollX = f14;
        } else if (scrollX > f15) {
            if (z13) {
                this.mRightEdge.onPull(Math.abs(scrollX - f15) / clientWidth);
                z14 = true;
            }
            scrollX = f15;
        }
        int i12 = (int) scrollX;
        this.mLastMotionX = (scrollX - i12) + this.mLastMotionX;
        scrollTo(i12, getScrollY());
        pageScrolled(i12);
        return z14;
    }

    private void recomputeScrollPosition(int i12, int i13, int i14, int i15) {
        if (i13 > 0 && !this.mItems.isEmpty()) {
            if (!this.mScroller.isFinished()) {
                this.mScroller.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i13 - getPaddingLeft()) - getPaddingRight()) + i15)) * (((i12 - getPaddingLeft()) - getPaddingRight()) + i14)), getScrollY());
                return;
            }
        }
        e eVarInfoForPosition = infoForPosition(this.mCurItem);
        int iMin = (int) ((eVarInfoForPosition != null ? Math.min(eVarInfoForPosition.f4127e, this.mLastOffset) : 0.0f) * ((i12 - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            completeScroll(false);
            scrollTo(iMin, getScrollY());
        }
    }

    private void removeNonDecorViews() {
        int i12 = 0;
        while (i12 < getChildCount()) {
            if (!((LayoutParams) getChildAt(i12).getLayoutParams()).isDecor) {
                removeViewAt(i12);
                i12--;
            }
            i12++;
        }
    }

    private void requestParentDisallowInterceptTouchEvent(boolean z12) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z12);
        }
    }

    private boolean resetTouch() {
        this.mActivePointerId = -1;
        endDrag();
        this.mLeftEdge.onRelease();
        this.mRightEdge.onRelease();
        return this.mLeftEdge.isFinished() || this.mRightEdge.isFinished();
    }

    private void scrollToItem(int i12, boolean z12, int i13, boolean z13) {
        int iMax;
        e eVarInfoForPosition = infoForPosition(i12);
        if (eVarInfoForPosition != null) {
            iMax = (int) (Math.max(this.mFirstOffset, Math.min(eVarInfoForPosition.f4127e, this.mLastOffset)) * getClientWidth());
        } else {
            iMax = 0;
        }
        if (z12) {
            smoothScrollTo(iMax, 0, i13);
            if (z13) {
                dispatchOnPageSelected(i12);
                return;
            }
            return;
        }
        if (z13) {
            dispatchOnPageSelected(i12);
        }
        completeScroll(false);
        scrollTo(iMax, 0);
        pageScrolled(iMax);
    }

    private void setScrollingCacheEnabled(boolean z12) {
        if (this.mScrollingCacheEnabled != z12) {
            this.mScrollingCacheEnabled = z12;
        }
    }

    private void sortChildDrawingOrder() {
        if (this.mDrawingOrder != 0) {
            ArrayList<View> arrayList = this.mDrawingOrderedChildren;
            if (arrayList == null) {
                this.mDrawingOrderedChildren = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                this.mDrawingOrderedChildren.add(getChildAt(i12));
            }
            Collections.sort(this.mDrawingOrderedChildren, sPositionComparator);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i12, int i13) {
        e eVarInfoForChild;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i14 = 0; i14 < getChildCount(); i14++) {
                View childAt = getChildAt(i14);
                if (childAt.getVisibility() == 0 && (eVarInfoForChild = infoForChild(childAt)) != null && eVarInfoForChild.f4124b == this.mCurItem) {
                    childAt.addFocusables(arrayList, i12, i13);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i13 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    public e addNewItem(int i12, int i13) {
        e eVar = new e();
        eVar.f4124b = i12;
        eVar.f4123a = this.mAdapter.instantiateItem((ViewGroup) this, i12);
        eVar.f4126d = this.mAdapter.getPageWidth(i12);
        if (i13 < 0 || i13 >= this.mItems.size()) {
            this.mItems.add(eVar);
            return eVar;
        }
        this.mItems.add(i13, eVar);
        return eVar;
    }

    public void addOnAdapterChangeListener(@NonNull g gVar) {
        if (this.mAdapterChangeListeners == null) {
            this.mAdapterChangeListeners = new ArrayList();
        }
        this.mAdapterChangeListeners.add(gVar);
    }

    public void addOnPageChangeListener(@NonNull h hVar) {
        if (this.mOnPageChangeListeners == null) {
            this.mOnPageChangeListeners = new ArrayList();
        }
        this.mOnPageChangeListeners.add(hVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        e eVarInfoForChild;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() == 0 && (eVarInfoForChild = infoForChild(childAt)) != null && eVarInfoForChild.f4124b == this.mCurItem) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i12, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        boolean zIsDecorView = layoutParams2.isDecor | isDecorView(view);
        layoutParams2.isDecor = zIsDecorView;
        if (!this.mInLayout) {
            super.addView(view, i12, layoutParams);
        } else {
            if (zIsDecorView) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            layoutParams2.needsMeasure = true;
            addViewInLayout(view, i12, layoutParams);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a4  */
    public boolean arrowScroll(int i12) {
        boolean zPageLeft;
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
            break;
        }
        if (viewFindFocus != null) {
            ViewParent parent = viewFindFocus.getParent();
            while (true) {
                if (!(parent instanceof ViewGroup)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(viewFindFocus.getClass().getSimpleName());
                    for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                        sb2.append(" => ");
                        sb2.append(parent2.getClass().getSimpleName());
                    }
                    viewFindFocus = null;
                    break;
                }
                if (parent == this) {
                    break;
                }
                parent = parent.getParent();
            }
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i12);
        if (viewFindNextFocus == null || viewFindNextFocus == viewFindFocus) {
            if (i12 == 17 || i12 == 1) {
                zPageLeft = pageLeft();
            } else if (i12 == 66 || i12 == 2) {
                zPageLeft = pageRight();
            } else {
                zPageLeft = false;
            }
        } else if (i12 == 17) {
            zPageLeft = (viewFindFocus == null || getChildRectInPagerCoordinates(this.mTempRect, viewFindNextFocus).left < getChildRectInPagerCoordinates(this.mTempRect, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : pageLeft();
        } else if (i12 == 66) {
            zPageLeft = (viewFindFocus == null || getChildRectInPagerCoordinates(this.mTempRect, viewFindNextFocus).left > getChildRectInPagerCoordinates(this.mTempRect, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : pageRight();
        } else {
            zPageLeft = false;
        }
        if (zPageLeft) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i12));
        }
        return zPageLeft;
    }

    public boolean beginFakeDrag() {
        if (this.mIsBeingDragged) {
            return false;
        }
        this.mFakeDragging = true;
        setScrollState(1);
        this.mLastMotionX = 0.0f;
        this.mInitialMotionX = 0.0f;
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, 0.0f, 0.0f, 0);
        this.mVelocityTracker.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        this.mFakeDragBeginTime = jUptimeMillis;
        return true;
    }

    public boolean canScroll(View view, boolean z12, int i12, int i13, int i14) {
        int i15;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i16 = i13 + scrollX;
                if (i16 >= childAt.getLeft() && i16 < childAt.getRight() && (i15 = i14 + scrollY) >= childAt.getTop() && i15 < childAt.getBottom() && canScroll(childAt, true, i12, i16 - childAt.getLeft(), i15 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z12 && view.canScrollHorizontally(-i12);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i12) {
        if (this.mAdapter == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i12 < 0) {
            return scrollX > ((int) (((float) clientWidth) * this.mFirstOffset));
        }
        return i12 > 0 && scrollX < ((int) (((float) clientWidth) * this.mLastOffset));
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    public void clearOnPageChangeListeners() {
        List<h> list = this.mOnPageChangeListeners;
        if (list != null) {
            list.clear();
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        this.mIsScrollStarted = true;
        if (this.mScroller.isFinished() || !this.mScroller.computeScrollOffset()) {
            completeScroll(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.mScroller.getCurrX();
        int currY = this.mScroller.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!pageScrolled(currX)) {
                this.mScroller.abortAnimation();
                scrollTo(0, currY);
            }
        }
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
        ViewCompat.d.k(this);
    }

    void dataSetChanged() {
        int count = this.mAdapter.getCount();
        this.mExpectedAdapterCount = count;
        boolean z12 = this.mItems.size() < (this.mOffscreenPageLimit * 2) + 1 && this.mItems.size() < count;
        int iMax = this.mCurItem;
        int i12 = 0;
        boolean z13 = false;
        while (i12 < this.mItems.size()) {
            e eVar = this.mItems.get(i12);
            int itemPosition = this.mAdapter.getItemPosition(eVar.f4123a);
            if (itemPosition != -1) {
                if (itemPosition == -2) {
                    this.mItems.remove(i12);
                    i12--;
                    if (!z13) {
                        this.mAdapter.startUpdate((ViewGroup) this);
                        z13 = true;
                    }
                    this.mAdapter.destroyItem((ViewGroup) this, eVar.f4124b, eVar.f4123a);
                    int i13 = this.mCurItem;
                    if (i13 == eVar.f4124b) {
                        iMax = Math.max(0, Math.min(i13, count - 1));
                    }
                } else {
                    int i14 = eVar.f4124b;
                    if (i14 != itemPosition) {
                        if (i14 == this.mCurItem) {
                            iMax = itemPosition;
                        }
                        eVar.f4124b = itemPosition;
                    }
                }
                z12 = true;
            }
            i12++;
        }
        if (z13) {
            this.mAdapter.finishUpdate((ViewGroup) this);
        }
        Collections.sort(this.mItems, COMPARATOR);
        if (z12) {
            int childCount = getChildCount();
            for (int i15 = 0; i15 < childCount; i15++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i15).getLayoutParams();
                if (!layoutParams.isDecor) {
                    layoutParams.widthFactor = 0.0f;
                }
            }
            setCurrentItemInternal(iMax, false, true);
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || executeKeyEvent(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        e eVarInfoForChild;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() == 0 && (eVarInfoForChild = infoForChild(childAt)) != null && eVarInfoForChild.f4124b == this.mCurItem && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    public float distanceInfluenceForSnapDuration(float f12) {
        return (float) Math.sin((f12 - 0.5f) * 0.47123894f);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        androidx.viewpager.widget.a aVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (aVar = this.mAdapter) != null && aVar.getCount() > 1)) {
            if (!this.mLeftEdge.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate(getPaddingTop() + (-height), this.mFirstOffset * width);
                this.mLeftEdge.setSize(height, width);
                zDraw = this.mLeftEdge.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.mRightEdge.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.mLastOffset + 1.0f)) * width2);
                this.mRightEdge.setSize(height2, width2);
                zDraw |= this.mRightEdge.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            this.mLeftEdge.finish();
            this.mRightEdge.finish();
        }
        if (zDraw) {
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
            ViewCompat.d.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.mMarginDrawable;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    public void endFakeDrag() {
        if (!this.mFakeDragging) {
            throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
        }
        if (this.mAdapter != null) {
            VelocityTracker velocityTracker = this.mVelocityTracker;
            velocityTracker.computeCurrentVelocity(1000, this.mMaximumVelocity);
            int xVelocity = (int) velocityTracker.getXVelocity(this.mActivePointerId);
            this.mPopulatePending = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            e eVarInfoForCurrentScrollPosition = infoForCurrentScrollPosition();
            setCurrentItemInternal(determineTargetPage(eVarInfoForCurrentScrollPosition.f4124b, ((scrollX / clientWidth) - eVarInfoForCurrentScrollPosition.f4127e) / eVarInfoForCurrentScrollPosition.f4126d, xVelocity, (int) (this.mLastMotionX - this.mInitialMotionX)), true, true, xVelocity);
        }
        endDrag();
        this.mFakeDragging = false;
    }

    public boolean executeKeyEvent(@NonNull KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 21) {
            return keyEvent.hasModifiers(2) ? pageLeft() : arrowScroll(17);
        }
        if (keyCode == 22) {
            return keyEvent.hasModifiers(2) ? pageRight() : arrowScroll(66);
        }
        if (keyCode != 61) {
            return false;
        }
        if (keyEvent.hasNoModifiers()) {
            return arrowScroll(2);
        }
        if (keyEvent.hasModifiers(1)) {
            return arrowScroll(1);
        }
        return false;
    }

    public void fakeDragBy(float f12) {
        if (!this.mFakeDragging) {
            throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
        }
        if (this.mAdapter == null) {
            return;
        }
        this.mLastMotionX += f12;
        float scrollX = getScrollX() - f12;
        float clientWidth = getClientWidth();
        float f13 = this.mFirstOffset * clientWidth;
        float f14 = this.mLastOffset * clientWidth;
        e eVar = this.mItems.get(0);
        e eVar2 = (e) ah1.c.a(1, this.mItems);
        if (eVar.f4124b != 0) {
            f13 = eVar.f4127e * clientWidth;
        }
        if (eVar2.f4124b != this.mAdapter.getCount() - 1) {
            f14 = eVar2.f4127e * clientWidth;
        }
        if (scrollX < f13) {
            scrollX = f13;
        } else if (scrollX > f14) {
            scrollX = f14;
        }
        int i12 = (int) scrollX;
        this.mLastMotionX = (scrollX - i12) + this.mLastMotionX;
        scrollTo(i12, getScrollY());
        pageScrolled(i12);
        MotionEvent motionEventObtain = MotionEvent.obtain(this.mFakeDragBeginTime, SystemClock.uptimeMillis(), 2, this.mLastMotionX, 0.0f, 0);
        this.mVelocityTracker.addMovement(motionEventObtain);
        motionEventObtain.recycle();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    @Nullable
    public androidx.viewpager.widget.a getAdapter() {
        return this.mAdapter;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i12, int i13) {
        if (this.mDrawingOrder == 2) {
            i13 = (i12 - 1) - i13;
        }
        return ((LayoutParams) this.mDrawingOrderedChildren.get(i13).getLayoutParams()).childIndex;
    }

    public int getCurrentItem() {
        return this.mCurItem;
    }

    public int getOffscreenPageLimit() {
        return this.mOffscreenPageLimit;
    }

    public int getPageMargin() {
        return this.mPageMargin;
    }

    public e infoForAnyChild(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent == this) {
                return infoForChild(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    public e infoForChild(View view) {
        for (int i12 = 0; i12 < this.mItems.size(); i12++) {
            e eVar = this.mItems.get(i12);
            if (this.mAdapter.isViewFromObject(view, eVar.f4123a)) {
                return eVar;
            }
        }
        return null;
    }

    public e infoForPosition(int i12) {
        for (int i13 = 0; i13 < this.mItems.size(); i13++) {
            e eVar = this.mItems.get(i13);
            if (eVar.f4124b == i12) {
                return eVar;
            }
        }
        return null;
    }

    void initViewPager() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.mScroller = new Scroller(context, sInterpolator);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f12 = context.getResources().getDisplayMetrics().density;
        this.mTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
        this.mMinimumVelocity = (int) (400.0f * f12);
        this.mMaximumVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.mLeftEdge = new EdgeEffect(context);
        this.mRightEdge = new EdgeEffect(context);
        this.mFlingDistance = (int) (25.0f * f12);
        this.mCloseEnough = (int) (2.0f * f12);
        this.mDefaultGutterSize = (int) (f12 * 16.0f);
        ViewCompat.p(this, new f());
        if (ViewCompat.d.c(this) == 0) {
            ViewCompat.d.s(this, 1);
        }
        ViewCompat.i.u(this, new d());
    }

    public boolean isFakeDragging() {
        return this.mFakeDragging;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mFirstLayout = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.mEndScrollRunnable);
        Scroller scroller = this.mScroller;
        if (scroller != null && !scroller.isFinished()) {
            this.mScroller.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i12;
        float f12;
        super.onDraw(canvas);
        if (this.mPageMargin <= 0 || this.mMarginDrawable == null || this.mItems.size() <= 0 || this.mAdapter == null) {
            return;
        }
        int scrollX = getScrollX();
        int width = getWidth();
        float f13 = width;
        float f14 = this.mPageMargin / f13;
        int i13 = 0;
        e eVar = this.mItems.get(0);
        float f15 = eVar.f4127e;
        int size = this.mItems.size();
        int i14 = eVar.f4124b;
        int i15 = this.mItems.get(size - 1).f4124b;
        while (i14 < i15) {
            while (true) {
                i12 = eVar.f4124b;
                if (i14 <= i12 || i13 >= size) {
                    break;
                }
                i13++;
                eVar = this.mItems.get(i13);
            }
            if (i14 == i12) {
                float f16 = eVar.f4127e;
                float f17 = eVar.f4126d;
                f12 = (f16 + f17) * f13;
                f15 = f16 + f17 + f14;
            } else {
                float pageWidth = this.mAdapter.getPageWidth(i14);
                f12 = (f15 + pageWidth) * f13;
                f15 = pageWidth + f14 + f15;
            }
            if (this.mPageMargin + f12 > scrollX) {
                this.mMarginDrawable.setBounds(Math.round(f12), this.mTopPageBounds, Math.round(this.mPageMargin + f12), this.mBottomPageBounds);
                this.mMarginDrawable.draw(canvas);
            }
            if (f12 > scrollX + width) {
                return;
            }
            i14++;
            scrollX = scrollX;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & CommonSearchBar.STROKE_ALPHA_OPAQUE;
        if (action == 3 || action == 1) {
            resetTouch();
            return false;
        }
        if (action != 0) {
            if (this.mIsBeingDragged) {
                return true;
            }
            if (this.mIsUnableToDrag) {
                return false;
            }
        }
        if (action == 0) {
            float x12 = motionEvent.getX();
            this.mInitialMotionX = x12;
            this.mLastMotionX = x12;
            float y12 = motionEvent.getY();
            this.mInitialMotionY = y12;
            this.mLastMotionY = y12;
            this.mActivePointerId = motionEvent.getPointerId(0);
            this.mIsUnableToDrag = false;
            this.mIsScrollStarted = true;
            this.mScroller.computeScrollOffset();
            if (this.mScrollState != 2 || Math.abs(this.mScroller.getFinalX() - this.mScroller.getCurrX()) <= this.mCloseEnough) {
                completeScroll(false);
                this.mIsBeingDragged = false;
            } else {
                this.mScroller.abortAnimation();
                this.mPopulatePending = false;
                populate();
                this.mIsBeingDragged = true;
                requestParentDisallowInterceptTouchEvent(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i12 = this.mActivePointerId;
            if (i12 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i12);
                float x13 = motionEvent.getX(iFindPointerIndex);
                float f12 = x13 - this.mLastMotionX;
                float fAbs = Math.abs(f12);
                float y13 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y13 - this.mInitialMotionY);
                if (f12 != 0.0f && !isGutterDrag(this.mLastMotionX, f12) && canScroll(this, false, (int) f12, (int) x13, (int) y13)) {
                    this.mLastMotionX = x13;
                    this.mLastMotionY = y13;
                    this.mIsUnableToDrag = true;
                    return false;
                }
                int i13 = this.mTouchSlop;
                if (fAbs > i13 && fAbs * 0.5f > fAbs2) {
                    this.mIsBeingDragged = true;
                    requestParentDisallowInterceptTouchEvent(true);
                    setScrollState(1);
                    float f13 = this.mInitialMotionX;
                    float f14 = this.mTouchSlop;
                    this.mLastMotionX = f12 > 0.0f ? f13 + f14 : f13 - f14;
                    this.mLastMotionY = y13;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > i13) {
                    this.mIsUnableToDrag = true;
                }
                if (this.mIsBeingDragged && performDrag(x13)) {
                    WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                    ViewCompat.d.k(this);
                }
            }
        } else if (action == 6) {
            onSecondaryPointerUp(motionEvent);
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        return this.mIsBeingDragged;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        boolean z13;
        e eVarInfoForChild;
        int iMax;
        int measuredWidth;
        int iMax2;
        int measuredHeight;
        int childCount = getChildCount();
        int i16 = i14 - i12;
        int i17 = i15 - i13;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i18 = 0;
        for (int i19 = 0; i19 < childCount; i19++) {
            View childAt = getChildAt(i19);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.isDecor) {
                    int i22 = layoutParams.gravity;
                    int i23 = i22 & 7;
                    int i24 = i22 & 112;
                    if (i23 != 1) {
                        if (i23 == 3) {
                            measuredWidth = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i23 != 5) {
                            measuredWidth = paddingLeft;
                        } else {
                            iMax = (i16 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i24 != 16) {
                            if (i24 != 48) {
                                measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i24 != 80) {
                                measuredHeight = paddingTop;
                            } else {
                                iMax2 = (i17 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i25 = paddingLeft + scrollX;
                            childAt.layout(i25, paddingTop, childAt.getMeasuredWidth() + i25, childAt.getMeasuredHeight() + paddingTop);
                            i18++;
                            paddingTop = measuredHeight;
                            paddingLeft = measuredWidth;
                        } else {
                            iMax2 = Math.max((i17 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i26 = iMax2;
                        measuredHeight = paddingTop;
                        paddingTop = i26;
                        int i27 = paddingLeft + scrollX;
                        childAt.layout(i27, paddingTop, childAt.getMeasuredWidth() + i27, childAt.getMeasuredHeight() + paddingTop);
                        i18++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax = Math.max((i16 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i28 = iMax;
                    measuredWidth = paddingLeft;
                    paddingLeft = i28;
                    if (i24 != 16) {
                        if (i24 != 48) {
                            measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                        } else if (i24 != 80) {
                            measuredHeight = paddingTop;
                        } else {
                            iMax2 = (i17 - paddingBottom) - childAt.getMeasuredHeight();
                            paddingBottom += childAt.getMeasuredHeight();
                        }
                        int i29 = paddingLeft + scrollX;
                        childAt.layout(i29, paddingTop, childAt.getMeasuredWidth() + i29, childAt.getMeasuredHeight() + paddingTop);
                        i18++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax2 = Math.max((i17 - childAt.getMeasuredHeight()) / 2, paddingTop);
                    }
                    int i210 = iMax2;
                    measuredHeight = paddingTop;
                    paddingTop = i210;
                    int i211 = paddingLeft + scrollX;
                    childAt.layout(i211, paddingTop, childAt.getMeasuredWidth() + i211, childAt.getMeasuredHeight() + paddingTop);
                    i18++;
                    paddingTop = measuredHeight;
                    paddingLeft = measuredWidth;
                }
            }
        }
        int i32 = (i16 - paddingLeft) - paddingRight;
        for (int i33 = 0; i33 < childCount; i33++) {
            View childAt2 = getChildAt(i33);
            if (childAt2.getVisibility() != 8) {
                LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                if (!layoutParams2.isDecor && (eVarInfoForChild = infoForChild(childAt2)) != null) {
                    float f12 = i32;
                    int i34 = ((int) (eVarInfoForChild.f4127e * f12)) + paddingLeft;
                    if (layoutParams2.needsMeasure) {
                        layoutParams2.needsMeasure = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f12 * layoutParams2.widthFactor), UCCore.VERIFY_POLICY_QUICK), View.MeasureSpec.makeMeasureSpec((i17 - paddingTop) - paddingBottom, UCCore.VERIFY_POLICY_QUICK));
                    }
                    childAt2.layout(i34, paddingTop, childAt2.getMeasuredWidth() + i34, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.mTopPageBounds = paddingTop;
        this.mBottomPageBounds = i17 - paddingBottom;
        this.mDecorChildCount = i18;
        if (this.mFirstLayout) {
            z13 = false;
            scrollToItem(this.mCurItem, false, 0, false);
        } else {
            z13 = false;
        }
        this.mFirstLayout = z13;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0086  */
    /* JADX WARN: Code duplicated, block: B:35:0x0088  */
    /* JADX WARN: Code duplicated, block: B:38:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0090  */
    /* JADX WARN: Code duplicated, block: B:41:0x0092  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ae A[SYNTHETIC] */
    @Override // android.view.View
    public void onMeasure(int i12, int i13) {
        LayoutParams layoutParams;
        LayoutParams layoutParams2;
        int i14;
        int i15;
        int i16;
        setMeasuredDimension(View.getDefaultSize(0, i12), View.getDefaultSize(0, i13));
        int measuredWidth = getMeasuredWidth();
        this.mGutterSize = Math.min(measuredWidth / 10, this.mDefaultGutterSize);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i17 = 0;
        while (true) {
            boolean z12 = true;
            int i18 = UCCore.VERIFY_POLICY_QUICK;
            if (i17 >= childCount) {
                break;
            }
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8 && (layoutParams2 = (LayoutParams) childAt.getLayoutParams()) != null && layoutParams2.isDecor) {
                int i19 = layoutParams2.gravity;
                int i22 = i19 & 7;
                int i23 = i19 & 112;
                boolean z13 = i23 == 48 || i23 == 80;
                if (i22 != 3 && i22 != 5) {
                    z12 = false;
                }
                int i24 = Integer.MIN_VALUE;
                if (z13) {
                    i24 = UCCore.VERIFY_POLICY_QUICK;
                } else {
                    i14 = z12 ? UCCore.VERIFY_POLICY_QUICK : Integer.MIN_VALUE;
                    i15 = ((ViewGroup.LayoutParams) layoutParams2).width;
                    if (i15 != -2) {
                        if (i15 == -1) {
                            i15 = paddingLeft;
                        }
                        i24 = UCCore.VERIFY_POLICY_QUICK;
                    } else {
                        i15 = paddingLeft;
                    }
                    i16 = ((ViewGroup.LayoutParams) layoutParams2).height;
                    if (i16 != -2) {
                        i16 = measuredHeight;
                        i18 = i14;
                    } else if (i16 == -1) {
                        i16 = measuredHeight;
                    }
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i15, i24), View.MeasureSpec.makeMeasureSpec(i16, i18));
                    if (z13) {
                        measuredHeight -= childAt.getMeasuredHeight();
                    } else if (z12) {
                        paddingLeft -= childAt.getMeasuredWidth();
                    }
                }
                i15 = ((ViewGroup.LayoutParams) layoutParams2).width;
                if (i15 != -2) {
                    if (i15 == -1) {
                        i15 = paddingLeft;
                    }
                    i24 = UCCore.VERIFY_POLICY_QUICK;
                } else {
                    i15 = paddingLeft;
                }
                i16 = ((ViewGroup.LayoutParams) layoutParams2).height;
                if (i16 != -2) {
                    i16 = measuredHeight;
                    i18 = i14;
                } else if (i16 == -1) {
                    i16 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i15, i24), View.MeasureSpec.makeMeasureSpec(i16, i18));
                if (z13) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z12) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i17++;
        }
        this.mChildWidthMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingLeft, UCCore.VERIFY_POLICY_QUICK);
        this.mChildHeightMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, UCCore.VERIFY_POLICY_QUICK);
        this.mInLayout = true;
        populate();
        this.mInLayout = false;
        int childCount2 = getChildCount();
        for (int i25 = 0; i25 < childCount2; i25++) {
            View childAt2 = getChildAt(i25);
            if (childAt2.getVisibility() != 8 && ((layoutParams = (LayoutParams) childAt2.getLayoutParams()) == null || !layoutParams.isDecor)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * layoutParams.widthFactor), UCCore.VERIFY_POLICY_QUICK), this.mChildHeightMeasureSpec);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    @CallSuper
    public void onPageScrolled(int i12, float f12, int i13) {
        int iMax;
        int width;
        int left;
        if (this.mDecorChildCount > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width2 = getWidth();
            int childCount = getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt = getChildAt(i14);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.isDecor) {
                    int i15 = layoutParams.gravity & 7;
                    if (i15 != 1) {
                        if (i15 == 3) {
                            width = childAt.getWidth() + paddingLeft;
                        } else if (i15 != 5) {
                            width = paddingLeft;
                        } else {
                            iMax = (width2 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = width;
                    } else {
                        iMax = Math.max((width2 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i16 = iMax;
                    width = paddingLeft;
                    paddingLeft = i16;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                        childAt.offsetLeftAndRight(left);
                    }
                    paddingLeft = width;
                }
            }
        }
        dispatchOnPageScrolled(i12, f12, i13);
        this.mCalledSuper = true;
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i12, Rect rect) {
        int i13;
        int i14;
        int i15;
        e eVarInfoForChild;
        int childCount = getChildCount();
        if ((i12 & 2) != 0) {
            i14 = childCount;
            i13 = 0;
            i15 = 1;
        } else {
            i13 = childCount - 1;
            i14 = -1;
            i15 = -1;
        }
        while (i13 != i14) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() == 0 && (eVarInfoForChild = infoForChild(childAt)) != null && eVarInfoForChild.f4124b == this.mCurItem && childAt.requestFocus(i12, rect)) {
                return true;
            }
            i13 += i15;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        androidx.viewpager.widget.a aVar = this.mAdapter;
        if (aVar != null) {
            aVar.restoreState(savedState.adapterState, savedState.loader);
            setCurrentItemInternal(savedState.position, false, true);
        } else {
            this.mRestoredCurItem = savedState.position;
            this.mRestoredAdapterState = savedState.adapterState;
            this.mRestoredClassLoader = savedState.loader;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.position = this.mCurItem;
        androidx.viewpager.widget.a aVar = this.mAdapter;
        if (aVar != null) {
            savedState.adapterState = aVar.saveState();
        }
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i12, int i13, int i14, int i15) {
        super.onSizeChanged(i12, i13, i14, i15);
        if (i12 != i14) {
            int i16 = this.mPageMargin;
            recomputeScrollPosition(i12, i14, i16, i16);
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00dc  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        androidx.viewpager.widget.a aVar;
        if (this.mFakeDragging) {
            return true;
        }
        boolean zResetTouch = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (aVar = this.mAdapter) == null || aVar.getCount() == 0) {
            return false;
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        int action = motionEvent.getAction() & CommonSearchBar.STROKE_ALPHA_OPAQUE;
        if (action == 0) {
            this.mScroller.abortAnimation();
            this.mPopulatePending = false;
            populate();
            float x12 = motionEvent.getX();
            this.mInitialMotionX = x12;
            this.mLastMotionX = x12;
            float y12 = motionEvent.getY();
            this.mInitialMotionY = y12;
            this.mLastMotionY = y12;
            this.mActivePointerId = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        this.mLastMotionX = motionEvent.getX(actionIndex);
                        this.mActivePointerId = motionEvent.getPointerId(actionIndex);
                    } else if (action == 6) {
                        onSecondaryPointerUp(motionEvent);
                        this.mLastMotionX = motionEvent.getX(motionEvent.findPointerIndex(this.mActivePointerId));
                    }
                } else if (this.mIsBeingDragged) {
                    scrollToItem(this.mCurItem, true, 0, false);
                    zResetTouch = resetTouch();
                }
            } else if (!this.mIsBeingDragged) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.mActivePointerId);
                if (iFindPointerIndex == -1) {
                    zResetTouch = resetTouch();
                } else {
                    float x13 = motionEvent.getX(iFindPointerIndex);
                    float fAbs = Math.abs(x13 - this.mLastMotionX);
                    float y13 = motionEvent.getY(iFindPointerIndex);
                    float fAbs2 = Math.abs(y13 - this.mLastMotionY);
                    if (fAbs > this.mTouchSlop && fAbs > fAbs2) {
                        this.mIsBeingDragged = true;
                        requestParentDisallowInterceptTouchEvent(true);
                        float f12 = this.mInitialMotionX;
                        this.mLastMotionX = x13 - f12 > 0.0f ? f12 + this.mTouchSlop : f12 - this.mTouchSlop;
                        this.mLastMotionY = y13;
                        setScrollState(1);
                        setScrollingCacheEnabled(true);
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    if (this.mIsBeingDragged) {
                        zResetTouch = performDrag(motionEvent.getX(motionEvent.findPointerIndex(this.mActivePointerId)));
                    }
                }
            } else if (this.mIsBeingDragged) {
                zResetTouch = performDrag(motionEvent.getX(motionEvent.findPointerIndex(this.mActivePointerId)));
            }
        } else if (this.mIsBeingDragged) {
            VelocityTracker velocityTracker = this.mVelocityTracker;
            velocityTracker.computeCurrentVelocity(1000, this.mMaximumVelocity);
            int xVelocity = (int) velocityTracker.getXVelocity(this.mActivePointerId);
            this.mPopulatePending = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            e eVarInfoForCurrentScrollPosition = infoForCurrentScrollPosition();
            float f13 = clientWidth;
            setCurrentItemInternal(determineTargetPage(eVarInfoForCurrentScrollPosition.f4124b, ((scrollX / f13) - eVarInfoForCurrentScrollPosition.f4127e) / (eVarInfoForCurrentScrollPosition.f4126d + (this.mPageMargin / f13)), xVelocity, (int) (motionEvent.getX(motionEvent.findPointerIndex(this.mActivePointerId)) - this.mInitialMotionX)), true, true, xVelocity);
            zResetTouch = resetTouch();
        }
        if (zResetTouch) {
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
            ViewCompat.d.k(this);
        }
        return true;
    }

    public boolean pageLeft() {
        int i12 = this.mCurItem;
        if (i12 <= 0) {
            return false;
        }
        setCurrentItem(i12 - 1, true);
        return true;
    }

    public boolean pageRight() {
        androidx.viewpager.widget.a aVar = this.mAdapter;
        if (aVar == null || this.mCurItem >= aVar.getCount() - 1) {
            return false;
        }
        setCurrentItem(this.mCurItem + 1, true);
        return true;
    }

    void populate() {
        populate(this.mCurItem);
    }

    public void removeOnAdapterChangeListener(@NonNull g gVar) {
        List<g> list = this.mAdapterChangeListeners;
        if (list != null) {
            list.remove(gVar);
        }
    }

    public void removeOnPageChangeListener(@NonNull h hVar) {
        List<h> list = this.mOnPageChangeListeners;
        if (list != null) {
            list.remove(hVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.mInLayout) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(@Nullable androidx.viewpager.widget.a aVar) {
        androidx.viewpager.widget.a aVar2 = this.mAdapter;
        if (aVar2 != null) {
            aVar2.setViewPagerObserver(null);
            this.mAdapter.startUpdate((ViewGroup) this);
            for (int i12 = 0; i12 < this.mItems.size(); i12++) {
                e eVar = this.mItems.get(i12);
                this.mAdapter.destroyItem((ViewGroup) this, eVar.f4124b, eVar.f4123a);
            }
            this.mAdapter.finishUpdate((ViewGroup) this);
            this.mItems.clear();
            removeNonDecorViews();
            this.mCurItem = 0;
            scrollTo(0, 0);
        }
        androidx.viewpager.widget.a aVar3 = this.mAdapter;
        this.mAdapter = aVar;
        this.mExpectedAdapterCount = 0;
        if (aVar != null) {
            if (this.mObserver == null) {
                this.mObserver = new j();
            }
            this.mAdapter.setViewPagerObserver(this.mObserver);
            this.mPopulatePending = false;
            boolean z12 = this.mFirstLayout;
            this.mFirstLayout = true;
            this.mExpectedAdapterCount = this.mAdapter.getCount();
            if (this.mRestoredCurItem >= 0) {
                this.mAdapter.restoreState(this.mRestoredAdapterState, this.mRestoredClassLoader);
                setCurrentItemInternal(this.mRestoredCurItem, false, true);
                this.mRestoredCurItem = -1;
                this.mRestoredAdapterState = null;
                this.mRestoredClassLoader = null;
            } else if (z12) {
                requestLayout();
            } else {
                populate();
            }
        }
        List<g> list = this.mAdapterChangeListeners;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.mAdapterChangeListeners.size();
        for (int i13 = 0; i13 < size; i13++) {
            this.mAdapterChangeListeners.get(i13).a(this, aVar3, aVar);
        }
    }

    public void setCurrentItem(int i12) {
        this.mPopulatePending = false;
        setCurrentItemInternal(i12, !this.mFirstLayout, false);
    }

    void setCurrentItemInternal(int i12, boolean z12, boolean z13) {
        setCurrentItemInternal(i12, z12, z13, 0);
    }

    public h setInternalPageChangeListener(h hVar) {
        h hVar2 = this.mInternalPageChangeListener;
        this.mInternalPageChangeListener = hVar;
        return hVar2;
    }

    public void setOffscreenPageLimit(int i12) {
        if (i12 < 1) {
            i12 = 1;
        }
        if (i12 != this.mOffscreenPageLimit) {
            this.mOffscreenPageLimit = i12;
            populate();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(h hVar) {
        this.mOnPageChangeListener = hVar;
    }

    public void setPageMargin(int i12) {
        int i13 = this.mPageMargin;
        this.mPageMargin = i12;
        int width = getWidth();
        recomputeScrollPosition(width, width, i12, i13);
        requestLayout();
    }

    public void setPageMarginDrawable(@Nullable Drawable drawable) {
        this.mMarginDrawable = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setPageTransformer(boolean z12, @Nullable i iVar) {
        setPageTransformer(z12, iVar, 2);
    }

    public void setScrollState(int i12) {
        if (this.mScrollState == i12) {
            return;
        }
        this.mScrollState = i12;
        dispatchOnScrollStateChanged(i12);
    }

    void smoothScrollTo(int i12, int i13) {
        smoothScrollTo(i12, i13, 0);
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.mMarginDrawable;
    }

    public static class LayoutParams extends ViewGroup.LayoutParams {
        int childIndex;
        public int gravity;
        public boolean isDecor;
        boolean needsMeasure;
        int position;
        float widthFactor;

        public LayoutParams() {
            super(-1, -1);
            this.widthFactor = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.widthFactor = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.LAYOUT_ATTRS);
            this.gravity = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00cc A[PHI: r7 r10 r14
      0x00cc: PHI (r7v6 int) = (r7v5 int), (r7v4 int), (r7v9 int) binds: [B:64:0x00f0, B:61:0x00da, B:53:0x00c1] A[DONT_GENERATE, DONT_INLINE]
      0x00cc: PHI (r10v9 int) = (r10v1 int), (r10v8 int), (r10v12 int) binds: [B:64:0x00f0, B:61:0x00da, B:53:0x00c1] A[DONT_GENERATE, DONT_INLINE]
      0x00cc: PHI (r14v6 float) = (r14v4 float), (r14v5 float), (r14v3 float) binds: [B:64:0x00f0, B:61:0x00da, B:53:0x00c1] A[DONT_GENERATE, DONT_INLINE]] */
    public void populate(int i12) {
        e eVarInfoForPosition;
        String hexString;
        e eVarAddNewItem;
        e eVarInfoForChild;
        e eVar;
        int i13 = this.mCurItem;
        if (i13 != i12) {
            eVarInfoForPosition = infoForPosition(i13);
            this.mCurItem = i12;
        } else {
            eVarInfoForPosition = null;
        }
        if (this.mAdapter == null) {
            sortChildDrawingOrder();
            return;
        }
        if (this.mPopulatePending) {
            sortChildDrawingOrder();
            return;
        }
        if (getWindowToken() == null) {
            return;
        }
        this.mAdapter.startUpdate((ViewGroup) this);
        int i14 = this.mOffscreenPageLimit;
        int iMax = Math.max(0, this.mCurItem - i14);
        int count = this.mAdapter.getCount();
        int iMin = Math.min(count - 1, this.mCurItem + i14);
        if (count != this.mExpectedAdapterCount) {
            try {
                hexString = getResources().getResourceName(getId());
            } catch (Resources.NotFoundException unused) {
                hexString = Integer.toHexString(getId());
            }
            throw new IllegalStateException("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: " + this.mExpectedAdapterCount + ", found: " + count + " Pager id: " + hexString + " Pager class: " + getClass() + " Problematic adapter: " + this.mAdapter.getClass());
        }
        int i15 = 0;
        while (true) {
            if (i15 < this.mItems.size()) {
                eVarAddNewItem = this.mItems.get(i15);
                int i16 = eVarAddNewItem.f4124b;
                int i17 = this.mCurItem;
                if (i16 >= i17) {
                    if (i16 != i17) {
                        break;
                    } else {
                        break;
                    }
                }
                i15++;
            }
            eVarAddNewItem = null;
            break;
        }
        if (eVarAddNewItem == null && count > 0) {
            eVarAddNewItem = addNewItem(this.mCurItem, i15);
        }
        if (eVarAddNewItem != null) {
            int i18 = i15 - 1;
            e eVar2 = i18 >= 0 ? this.mItems.get(i18) : null;
            int clientWidth = getClientWidth();
            float paddingLeft = clientWidth <= 0 ? 0.0f : (getPaddingLeft() / clientWidth) + (2.0f - eVarAddNewItem.f4126d);
            float f12 = 0.0f;
            for (int i19 = this.mCurItem - 1; i19 >= 0; i19--) {
                if (f12 < paddingLeft || i19 >= iMax) {
                    if (eVar2 == null || i19 != eVar2.f4124b) {
                        f12 += addNewItem(i19, i18 + 1).f4126d;
                        i15++;
                        if (i18 >= 0) {
                            eVar = this.mItems.get(i18);
                        } else {
                            eVar = null;
                        }
                    } else {
                        f12 += eVar2.f4126d;
                        i18--;
                        if (i18 >= 0) {
                            eVar = this.mItems.get(i18);
                        } else {
                            eVar = null;
                        }
                    }
                    eVar2 = eVar;
                } else {
                    if (eVar2 == null) {
                        break;
                    }
                    if (i19 == eVar2.f4124b && !eVar2.f4125c) {
                        this.mItems.remove(i18);
                        this.mAdapter.destroyItem((ViewGroup) this, i19, eVar2.f4123a);
                        i18--;
                        i15--;
                        if (i18 >= 0) {
                            eVar = this.mItems.get(i18);
                        } else {
                            eVar = null;
                        }
                        eVar2 = eVar;
                    }
                }
            }
            float f13 = eVarAddNewItem.f4126d;
            int i22 = i15 + 1;
            if (f13 < 2.0f) {
                e eVar3 = i22 < this.mItems.size() ? this.mItems.get(i22) : null;
                float paddingRight = clientWidth <= 0 ? 0.0f : (getPaddingRight() / clientWidth) + 2.0f;
                int i23 = this.mCurItem;
                while (true) {
                    i23++;
                    if (i23 >= count) {
                        break;
                    }
                    if (f13 >= paddingRight && i23 > iMin) {
                        if (eVar3 == null) {
                            break;
                        }
                        if (i23 == eVar3.f4124b && !eVar3.f4125c) {
                            this.mItems.remove(i22);
                            this.mAdapter.destroyItem((ViewGroup) this, i23, eVar3.f4123a);
                            if (i22 < this.mItems.size()) {
                                eVar3 = this.mItems.get(i22);
                            }
                        }
                    } else if (eVar3 == null || i23 != eVar3.f4124b) {
                        e eVarAddNewItem2 = addNewItem(i23, i22);
                        i22++;
                        f13 += eVarAddNewItem2.f4126d;
                        eVar3 = i22 < this.mItems.size() ? this.mItems.get(i22) : null;
                    } else {
                        f13 += eVar3.f4126d;
                        i22++;
                        if (i22 < this.mItems.size()) {
                            eVar3 = this.mItems.get(i22);
                        }
                    }
                }
            }
            calculatePageOffsets(eVarAddNewItem, i15, eVarInfoForPosition);
            this.mAdapter.setPrimaryItem((ViewGroup) this, this.mCurItem, eVarAddNewItem.f4123a);
        }
        this.mAdapter.finishUpdate((ViewGroup) this);
        int childCount = getChildCount();
        for (int i24 = 0; i24 < childCount; i24++) {
            View childAt = getChildAt(i24);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            layoutParams.childIndex = i24;
            if (!layoutParams.isDecor && layoutParams.widthFactor == 0.0f && (eVarInfoForChild = infoForChild(childAt)) != null) {
                layoutParams.widthFactor = eVarInfoForChild.f4126d;
                layoutParams.position = eVarInfoForChild.f4124b;
            }
        }
        sortChildDrawingOrder();
        if (hasFocus()) {
            View viewFindFocus = findFocus();
            e eVarInfoForAnyChild = viewFindFocus != null ? infoForAnyChild(viewFindFocus) : null;
            if (eVarInfoForAnyChild == null || eVarInfoForAnyChild.f4124b != this.mCurItem) {
                for (int i25 = 0; i25 < getChildCount(); i25++) {
                    View childAt2 = getChildAt(i25);
                    e eVarInfoForChild2 = infoForChild(childAt2);
                    if (eVarInfoForChild2 != null && eVarInfoForChild2.f4124b == this.mCurItem && childAt2.requestFocus(2)) {
                        return;
                    }
                }
            }
        }
    }

    public void setCurrentItemInternal(int i12, boolean z12, boolean z13, int i13) {
        androidx.viewpager.widget.a aVar = this.mAdapter;
        if (aVar == null || aVar.getCount() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (!z13 && this.mCurItem == i12 && this.mItems.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i12 < 0) {
            i12 = 0;
        } else if (i12 >= this.mAdapter.getCount()) {
            i12 = this.mAdapter.getCount() - 1;
        }
        int i14 = this.mOffscreenPageLimit;
        int i15 = this.mCurItem;
        if (i12 > i15 + i14 || i12 < i15 - i14) {
            for (int i16 = 0; i16 < this.mItems.size(); i16++) {
                this.mItems.get(i16).f4125c = true;
            }
        }
        boolean z14 = this.mCurItem != i12;
        if (!this.mFirstLayout) {
            populate(i12);
            scrollToItem(i12, z12, i13, z14);
        } else {
            this.mCurItem = i12;
            if (z14) {
                dispatchOnPageSelected(i12);
            }
            requestLayout();
        }
    }

    public void setPageTransformer(boolean z12, @Nullable i iVar, int i12) {
        boolean z13 = iVar != null;
        setChildrenDrawingOrderEnabled(z13);
        if (z13) {
            this.mDrawingOrder = z12 ? 2 : 1;
            this.mPageTransformerLayerType = i12;
        } else {
            this.mDrawingOrder = 0;
        }
        if (z13) {
            populate();
        }
    }

    public void smoothScrollTo(int i12, int i13, int i14) {
        int scrollX;
        int iAbs;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.mScroller;
        if (scroller == null || scroller.isFinished()) {
            scrollX = getScrollX();
        } else {
            scrollX = this.mIsScrollStarted ? this.mScroller.getCurrX() : this.mScroller.getStartX();
            this.mScroller.abortAnimation();
            setScrollingCacheEnabled(false);
        }
        int i15 = scrollX;
        int scrollY = getScrollY();
        int i16 = i12 - i15;
        int i17 = i13 - scrollY;
        if (i16 == 0 && i17 == 0) {
            completeScroll(false);
            populate();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i18 = clientWidth / 2;
        float f12 = clientWidth;
        float f13 = i18;
        float fDistanceInfluenceForSnapDuration = (distanceInfluenceForSnapDuration(Math.min(1.0f, (Math.abs(i16) * 1.0f) / f12)) * f13) + f13;
        int iAbs2 = Math.abs(i14);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs(fDistanceInfluenceForSnapDuration / iAbs2) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(i16) / ((this.mAdapter.getPageWidth(this.mCurItem) * f12) + this.mPageMargin)) + 1.0f) * 100.0f);
        }
        int iMin = Math.min(iAbs, 600);
        this.mIsScrollStarted = false;
        this.mScroller.startScroll(i15, scrollY, i16, i17, iMin);
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
        ViewCompat.d.k(this);
    }

    public void setCurrentItem(int i12, boolean z12) {
        this.mPopulatePending = false;
        setCurrentItemInternal(i12, z12, false);
    }

    public void setPageMarginDrawable(@DrawableRes int i12) {
        setPageMarginDrawable(ContextCompat.c.b(getContext(), i12));
    }

    public ViewPager(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mItems = new ArrayList<>();
        this.mTempItem = new e();
        this.mTempRect = new Rect();
        this.mRestoredCurItem = -1;
        this.mRestoredAdapterState = null;
        this.mRestoredClassLoader = null;
        this.mFirstOffset = -3.4028235E38f;
        this.mLastOffset = Float.MAX_VALUE;
        this.mOffscreenPageLimit = 1;
        this.mActivePointerId = -1;
        this.mFirstLayout = true;
        this.mNeedCalculatePageOffsets = false;
        this.mEndScrollRunnable = new c();
        this.mScrollState = 0;
        initViewPager();
    }
}
