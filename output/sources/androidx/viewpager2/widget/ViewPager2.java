package androidx.viewpager2.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.zcache.global.ZCacheGlobal;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.WeakHashMap;
import v1.a0;
import v1.w;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class ViewPager2 extends ViewGroup {
    public static final int OFFSCREEN_PAGE_LIMIT_DEFAULT = -1;
    public static final int ORIENTATION_HORIZONTAL = 0;
    public static final int ORIENTATION_VERTICAL = 1;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SETTLING = 2;
    static boolean sFeatureEnhancedA11yEnabled = true;
    e mAccessibilityProvider;
    int mCurrentItem;
    private RecyclerView.AdapterDataObserver mCurrentItemDataSetChangeObserver;
    boolean mCurrentItemDirty;
    private androidx.viewpager2.widget.c mExternalPageChangeCallbacks;
    private androidx.viewpager2.widget.d mFakeDragger;
    LinearLayoutManager mLayoutManager;
    private int mOffscreenPageLimit;
    private androidx.viewpager2.widget.c mPageChangeEventDispatcher;
    private androidx.viewpager2.widget.e mPageTransformerAdapter;
    private PagerSnapHelper mPagerSnapHelper;
    private Parcelable mPendingAdapterState;
    private int mPendingCurrentItem;
    RecyclerView mRecyclerView;
    private RecyclerView.ItemAnimator mSavedItemAnimator;
    private boolean mSavedItemAnimatorPresent;
    androidx.viewpager2.widget.f mScrollEventAdapter;
    private final Rect mTmpChildRect;
    private final Rect mTmpContainerRect;
    private boolean mUserInputEnabled;

    @IntRange(from = 1)
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface OffscreenPageLimit {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface Orientation {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface ScrollState {
    }

    public class a extends g {
        public a() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.g, androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onChanged() {
            ViewPager2 viewPager2 = ViewPager2.this;
            viewPager2.mCurrentItemDirty = true;
            viewPager2.mScrollEventAdapter.f4198l = true;
        }
    }

    public class b extends i {
        public b() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public final void a(int i12) {
            if (i12 == 0) {
                ViewPager2.this.updateCurrentItem();
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public final void c(int i12) {
            ViewPager2 viewPager2 = ViewPager2.this;
            if (viewPager2.mCurrentItem != i12) {
                viewPager2.mCurrentItem = i12;
                viewPager2.mAccessibilityProvider.p();
            }
        }
    }

    public class c extends i {
        public c() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public final void c(int i12) {
            ViewPager2 viewPager2 = ViewPager2.this;
            viewPager2.clearFocus();
            if (viewPager2.hasFocus()) {
                viewPager2.mRecyclerView.requestFocus(2);
            }
        }
    }

    public class d implements RecyclerView.OnChildAttachStateChangeListener {
        @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
        public final void onChildViewAttachedToWindow(@NonNull View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            if (((ViewGroup.MarginLayoutParams) layoutParams).width != -1 || ((ViewGroup.MarginLayoutParams) layoutParams).height != -1) {
                throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
        public final void onChildViewDetachedFromWindow(@NonNull View view) {
        }
    }

    public class f extends e {
        public f() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public final boolean a(int i12) {
            return (i12 == 8192 || i12 == 4096) && !ViewPager2.this.isUserInputEnabled();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public final void h(@NonNull w wVar) {
            if (ViewPager2.this.isUserInputEnabled()) {
                return;
            }
            w.a aVar = w.a.f71190i;
            wVar.getClass();
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction = (AccessibilityNodeInfo.AccessibilityAction) aVar.f71197a;
            AccessibilityNodeInfo accessibilityNodeInfo = wVar.f71184a;
            accessibilityNodeInfo.removeAction(accessibilityAction);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) w.a.f71189h.f71197a);
            accessibilityNodeInfo.setScrollable(false);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public final boolean j(int i12) {
            if (a(i12)) {
                return false;
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public final CharSequence m() {
            return "androidx.viewpager.widget.ViewPager";
        }
    }

    public static abstract class g extends RecyclerView.AdapterDataObserver {
        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public abstract void onChanged();

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i12, int i13) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeInserted(int i12, int i13) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeMoved(int i12, int i13, int i14) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeRemoved(int i12, int i13) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i12, int i13, @Nullable Object obj) {
            onChanged();
        }
    }

    public class h extends LinearLayoutManager {
        public h(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public final void calculateExtraLayoutSpace(@NonNull RecyclerView.State state, @NonNull int[] iArr) {
            ViewPager2 viewPager2 = ViewPager2.this;
            int offscreenPageLimit = viewPager2.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.calculateExtraLayoutSpace(state, iArr);
                return;
            }
            int pageSize = viewPager2.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final void onInitializeAccessibilityNodeInfo(@NonNull RecyclerView.Recycler recycler, @NonNull RecyclerView.State state, @NonNull w wVar) {
            super.onInitializeAccessibilityNodeInfo(recycler, state, wVar);
            ViewPager2.this.mAccessibilityProvider.h(wVar);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final void onInitializeAccessibilityNodeInfoForItem(@NonNull RecyclerView.Recycler recycler, @NonNull RecyclerView.State state, @NonNull View view, @NonNull w wVar) {
            ViewPager2.this.mAccessibilityProvider.i(view, wVar);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final boolean performAccessibilityAction(@NonNull RecyclerView.Recycler recycler, @NonNull RecyclerView.State state, int i12, @Nullable Bundle bundle) {
            ViewPager2 viewPager2 = ViewPager2.this;
            return viewPager2.mAccessibilityProvider.a(i12) ? viewPager2.mAccessibilityProvider.j(i12) : super.performAccessibilityAction(recycler, state, i12, bundle);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final boolean requestChildRectangleOnScreen(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z12, boolean z13) {
            return false;
        }
    }

    public static abstract class i {
        public void a(int i12) {
        }

        public void b(int i12, float f12, @Px int i13) {
        }

        public void c(int i12) {
        }
    }

    public class j extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f4167a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b f4168b = new b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public androidx.viewpager2.widget.g f4169c;

        public class a implements a0 {
            public a() {
            }

            @Override // v1.a0
            public final boolean a(@NonNull View view) {
                int currentItem = ((ViewPager2) view).getCurrentItem() + 1;
                ViewPager2 viewPager2 = ViewPager2.this;
                if (viewPager2.isUserInputEnabled()) {
                    viewPager2.setCurrentItemInternal(currentItem, true);
                }
                return true;
            }
        }

        public class b implements a0 {
            public b() {
            }

            @Override // v1.a0
            public final boolean a(@NonNull View view) {
                int currentItem = ((ViewPager2) view).getCurrentItem() - 1;
                ViewPager2 viewPager2 = ViewPager2.this;
                if (viewPager2.isUserInputEnabled()) {
                    viewPager2.setCurrentItemInternal(currentItem, true);
                }
                return true;
            }
        }

        public j() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public final boolean b(int i12) {
            return i12 == 8192 || i12 == 4096;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public final void c(@Nullable RecyclerView.Adapter<?> adapter) {
            s();
            if (adapter != null) {
                adapter.registerAdapterDataObserver(this.f4169c);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public final void d(@Nullable RecyclerView.Adapter<?> adapter) {
            if (adapter != null) {
                adapter.unregisterAdapterDataObserver(this.f4169c);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public final String e() {
            return "androidx.viewpager.widget.ViewPager";
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public final void f(@NonNull RecyclerView recyclerView) {
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
            ViewCompat.d.s(recyclerView, 2);
            this.f4169c = new androidx.viewpager2.widget.g(this);
            ViewPager2 viewPager2 = ViewPager2.this;
            if (ViewCompat.d.c(viewPager2) == 0) {
                ViewCompat.d.s(viewPager2, 1);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public final void g(AccessibilityNodeInfo accessibilityNodeInfo) {
            int itemCount;
            int itemCount2;
            int itemCount3;
            ViewPager2 viewPager2 = ViewPager2.this;
            if (viewPager2.getAdapter() == null) {
                itemCount = 0;
                itemCount2 = 0;
            } else if (viewPager2.getOrientation() == 1) {
                itemCount = viewPager2.getAdapter().getItemCount();
                itemCount2 = 1;
            } else {
                itemCount2 = viewPager2.getAdapter().getItemCount();
                itemCount = 1;
            }
            accessibilityNodeInfo.setCollectionInfo(w.c.a(itemCount, itemCount2, 0, false).f71201a);
            RecyclerView.Adapter adapter = viewPager2.getAdapter();
            if (adapter == null || (itemCount3 = adapter.getItemCount()) == 0 || !viewPager2.isUserInputEnabled()) {
                return;
            }
            if (viewPager2.mCurrentItem > 0) {
                accessibilityNodeInfo.addAction(8192);
            }
            if (viewPager2.mCurrentItem < itemCount3 - 1) {
                accessibilityNodeInfo.addAction(4096);
            }
            accessibilityNodeInfo.setScrollable(true);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public final void i(@NonNull View view, @NonNull w wVar) {
            ViewPager2 viewPager2 = ViewPager2.this;
            wVar.m(w.d.a(viewPager2.getOrientation() == 1 ? viewPager2.mLayoutManager.getPosition(view) : 0, 1, viewPager2.getOrientation() == 0 ? viewPager2.mLayoutManager.getPosition(view) : 0, 1, false));
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public final boolean k(int i12, Bundle bundle) {
            if (!b(i12)) {
                throw new IllegalStateException();
            }
            ViewPager2 viewPager2 = ViewPager2.this;
            int currentItem = i12 == 8192 ? viewPager2.getCurrentItem() - 1 : viewPager2.getCurrentItem() + 1;
            if (viewPager2.isUserInputEnabled()) {
                viewPager2.setCurrentItemInternal(currentItem, true);
            }
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public final void l() {
            s();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public final void n(@NonNull AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setSource(ViewPager2.this);
            accessibilityEvent.setClassName("androidx.viewpager.widget.ViewPager");
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public final void o() {
            s();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public final void p() {
            s();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public final void q() {
            s();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public final void r() {
            s();
        }

        public final void s() {
            int itemCount;
            ViewPager2 viewPager2 = ViewPager2.this;
            int i12 = R.id.accessibilityActionPageLeft;
            ViewCompat.m(R.id.accessibilityActionPageLeft, viewPager2);
            ViewCompat.h(0, viewPager2);
            ViewCompat.m(R.id.accessibilityActionPageRight, viewPager2);
            ViewCompat.h(0, viewPager2);
            ViewCompat.m(R.id.accessibilityActionPageUp, viewPager2);
            ViewCompat.h(0, viewPager2);
            ViewCompat.m(R.id.accessibilityActionPageDown, viewPager2);
            ViewCompat.h(0, viewPager2);
            if (viewPager2.getAdapter() == null || (itemCount = viewPager2.getAdapter().getItemCount()) == 0 || !viewPager2.isUserInputEnabled()) {
                return;
            }
            int orientation = viewPager2.getOrientation();
            b bVar = this.f4168b;
            a aVar = this.f4167a;
            if (orientation != 0) {
                if (viewPager2.mCurrentItem < itemCount - 1) {
                    ViewCompat.n(viewPager2, new w.a(R.id.accessibilityActionPageDown), aVar);
                }
                if (viewPager2.mCurrentItem > 0) {
                    ViewCompat.n(viewPager2, new w.a(R.id.accessibilityActionPageUp), bVar);
                    return;
                }
                return;
            }
            boolean zIsRtl = viewPager2.isRtl();
            int i13 = zIsRtl ? R.id.accessibilityActionPageLeft : R.id.accessibilityActionPageRight;
            if (zIsRtl) {
                i12 = R.id.accessibilityActionPageRight;
            }
            if (viewPager2.mCurrentItem < itemCount - 1) {
                ViewCompat.n(viewPager2, new w.a(i13), aVar);
            }
            if (viewPager2.mCurrentItem > 0) {
                ViewCompat.n(viewPager2, new w.a(i12), bVar);
            }
        }
    }

    public interface k {
    }

    public class l extends PagerSnapHelper {
        public l() {
        }

        @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
        @Nullable
        public final View findSnapView(RecyclerView.LayoutManager layoutManager) {
            if (ViewPager2.this.isFakeDragging()) {
                return null;
            }
            return super.findSnapView(layoutManager);
        }
    }

    public class m extends RecyclerView {
        public m(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        @RequiresApi(23)
        public final CharSequence getAccessibilityClassName() {
            ViewPager2 viewPager2 = ViewPager2.this;
            e eVar = viewPager2.mAccessibilityProvider;
            eVar.getClass();
            return eVar instanceof f ? viewPager2.mAccessibilityProvider.m() : super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            ViewPager2 viewPager2 = ViewPager2.this;
            accessibilityEvent.setFromIndex(viewPager2.mCurrentItem);
            accessibilityEvent.setToIndex(viewPager2.mCurrentItem);
            viewPager2.mAccessibilityProvider.n(accessibilityEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.isUserInputEnabled() && super.onInterceptTouchEvent(motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        @SuppressLint({"ClickableViewAccessibility"})
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.isUserInputEnabled() && super.onTouchEvent(motionEvent);
        }
    }

    public static class n implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4175a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final RecyclerView f4176b;

        public n(RecyclerView recyclerView, int i12) {
            this.f4175a = i12;
            this.f4176b = recyclerView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f4176b.smoothScrollToPosition(this.f4175a);
        }
    }

    public ViewPager2(@NonNull Context context) {
        super(context);
        this.mTmpContainerRect = new Rect();
        this.mTmpChildRect = new Rect();
        this.mExternalPageChangeCallbacks = new androidx.viewpager2.widget.c();
        this.mCurrentItemDirty = false;
        this.mCurrentItemDataSetChangeObserver = new a();
        this.mPendingCurrentItem = -1;
        this.mSavedItemAnimator = null;
        this.mSavedItemAnimatorPresent = false;
        this.mUserInputEnabled = true;
        this.mOffscreenPageLimit = -1;
        initialize(context, null);
    }

    private RecyclerView.OnChildAttachStateChangeListener enforceChildFillListener() {
        return new d();
    }

    private void initialize(Context context, AttributeSet attributeSet) {
        this.mAccessibilityProvider = sFeatureEnhancedA11yEnabled ? new j() : new f();
        m mVar = new m(context);
        this.mRecyclerView = mVar;
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
        mVar.setId(ViewCompat.e.a());
        this.mRecyclerView.setDescendantFocusability(ZCacheGlobal.ZCacheFeatureUseOldAWPServerAPI);
        h hVar = new h(context);
        this.mLayoutManager = hVar;
        this.mRecyclerView.setLayoutManager(hVar);
        this.mRecyclerView.setScrollingTouchSlop(1);
        setOrientation(context, attributeSet);
        this.mRecyclerView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.mRecyclerView.addOnChildAttachStateChangeListener(enforceChildFillListener());
        androidx.viewpager2.widget.f fVar = new androidx.viewpager2.widget.f(this);
        this.mScrollEventAdapter = fVar;
        this.mFakeDragger = new androidx.viewpager2.widget.d(this, fVar, this.mRecyclerView);
        l lVar = new l();
        this.mPagerSnapHelper = lVar;
        lVar.attachToRecyclerView(this.mRecyclerView);
        this.mRecyclerView.addOnScrollListener(this.mScrollEventAdapter);
        androidx.viewpager2.widget.c cVar = new androidx.viewpager2.widget.c();
        this.mPageChangeEventDispatcher = cVar;
        this.mScrollEventAdapter.f4187a = cVar;
        b bVar = new b();
        c cVar2 = new c();
        this.mPageChangeEventDispatcher.f4178a.add(bVar);
        this.mPageChangeEventDispatcher.f4178a.add(cVar2);
        this.mAccessibilityProvider.f(this.mRecyclerView);
        this.mPageChangeEventDispatcher.f4178a.add(this.mExternalPageChangeCallbacks);
        androidx.viewpager2.widget.e eVar = new androidx.viewpager2.widget.e();
        this.mPageTransformerAdapter = eVar;
        this.mPageChangeEventDispatcher.f4178a.add(eVar);
        RecyclerView recyclerView = this.mRecyclerView;
        attachViewToParent(recyclerView, 0, recyclerView.getLayoutParams());
    }

    private void registerCurrentItemDataSetTracker(@Nullable RecyclerView.Adapter<?> adapter) {
        if (adapter != null) {
            adapter.registerAdapterDataObserver(this.mCurrentItemDataSetChangeObserver);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void restorePendingState() {
        RecyclerView.Adapter adapter;
        if (this.mPendingCurrentItem == -1 || (adapter = getAdapter()) == 0) {
            return;
        }
        Parcelable parcelable = this.mPendingAdapterState;
        if (parcelable != null) {
            if (adapter instanceof androidx.viewpager2.adapter.f) {
                ((androidx.viewpager2.adapter.f) adapter).h(parcelable);
            }
            this.mPendingAdapterState = null;
        }
        int iMax = Math.max(0, Math.min(this.mPendingCurrentItem, adapter.getItemCount() - 1));
        this.mCurrentItem = iMax;
        this.mPendingCurrentItem = -1;
        this.mRecyclerView.scrollToPosition(iMax);
        this.mAccessibilityProvider.l();
    }

    private void setOrientation(Context context, AttributeSet attributeSet) {
        int[] iArr = com.aliexpress.app.d.W3;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        ViewCompat.o(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(0, 0));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void unregisterCurrentItemDataSetTracker(@Nullable RecyclerView.Adapter<?> adapter) {
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver(this.mCurrentItemDataSetChangeObserver);
        }
    }

    public void addItemDecoration(@NonNull RecyclerView.ItemDecoration itemDecoration) {
        this.mRecyclerView.addItemDecoration(itemDecoration);
    }

    public boolean beginFakeDrag() {
        androidx.viewpager2.widget.d dVar = this.mFakeDragger;
        androidx.viewpager2.widget.f fVar = dVar.f4180b;
        if (fVar.f4192f == 1) {
            return false;
        }
        dVar.f4185g = 0;
        dVar.f4184f = 0;
        dVar.f4186h = SystemClock.uptimeMillis();
        VelocityTracker velocityTracker = dVar.f4182d;
        if (velocityTracker == null) {
            dVar.f4182d = VelocityTracker.obtain();
            dVar.f4183e = ViewConfiguration.get(dVar.f4179a.getContext()).getScaledMaximumFlingVelocity();
        } else {
            velocityTracker.clear();
        }
        fVar.f4191e = 4;
        fVar.e(true);
        if (fVar.f4192f != 0) {
            dVar.f4181c.stopScroll();
        }
        long j12 = dVar.f4186h;
        MotionEvent motionEventObtain = MotionEvent.obtain(j12, j12, 0, 0.0f, 0.0f, 0);
        dVar.f4182d.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        return true;
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i12) {
        return this.mRecyclerView.canScrollHorizontally(i12);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i12) {
        return this.mRecyclerView.canScrollVertically(i12);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        Parcelable parcelable = sparseArray.get(getId());
        if (parcelable instanceof SavedState) {
            int i12 = ((SavedState) parcelable).f4159a;
            sparseArray.put(this.mRecyclerView.getId(), sparseArray.get(i12));
            sparseArray.remove(i12);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        restorePendingState();
    }

    public boolean endFakeDrag() {
        androidx.viewpager2.widget.d dVar = this.mFakeDragger;
        androidx.viewpager2.widget.f fVar = dVar.f4180b;
        boolean z12 = fVar.f4199m;
        if (!z12) {
            return false;
        }
        if (fVar.f4192f != 1 || z12) {
            fVar.f4199m = false;
            fVar.f();
            androidx.viewpager2.widget.f.a aVar = fVar.f4193g;
            if (aVar.f4202c == 0) {
                int i12 = aVar.f4200a;
                if (i12 != fVar.f4194h) {
                    fVar.b(i12);
                }
                fVar.c(0);
                fVar.d();
            } else {
                fVar.c(2);
            }
        }
        VelocityTracker velocityTracker = dVar.f4182d;
        velocityTracker.computeCurrentVelocity(1000, dVar.f4183e);
        if (!dVar.f4181c.fling((int) velocityTracker.getXVelocity(), (int) velocityTracker.getYVelocity())) {
            dVar.f4179a.snapToPage();
        }
        return true;
    }

    public boolean fakeDragBy(@Px @SuppressLint({"SupportAnnotationUsage"}) float f12) {
        androidx.viewpager2.widget.d dVar = this.mFakeDragger;
        if (!dVar.f4180b.f4199m) {
            return false;
        }
        float f13 = dVar.f4184f - f12;
        dVar.f4184f = f13;
        int iRound = Math.round(f13 - dVar.f4185g);
        dVar.f4185g += iRound;
        long jUptimeMillis = SystemClock.uptimeMillis();
        boolean z12 = dVar.f4179a.getOrientation() == 0;
        int i12 = z12 ? iRound : 0;
        int i13 = z12 ? 0 : iRound;
        float f14 = z12 ? dVar.f4184f : 0.0f;
        float f15 = z12 ? 0.0f : dVar.f4184f;
        dVar.f4181c.scrollBy(i12, i13);
        MotionEvent motionEventObtain = MotionEvent.obtain(dVar.f4186h, jUptimeMillis, 2, f14, f15, 0);
        dVar.f4182d.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    @RequiresApi(23)
    public CharSequence getAccessibilityClassName() {
        e eVar = this.mAccessibilityProvider;
        eVar.getClass();
        return eVar instanceof j ? this.mAccessibilityProvider.e() : super.getAccessibilityClassName();
    }

    @Nullable
    public RecyclerView.Adapter getAdapter() {
        return this.mRecyclerView.getAdapter();
    }

    public int getCurrentItem() {
        return this.mCurrentItem;
    }

    @NonNull
    public RecyclerView.ItemDecoration getItemDecorationAt(int i12) {
        return this.mRecyclerView.getItemDecorationAt(i12);
    }

    public int getItemDecorationCount() {
        return this.mRecyclerView.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.mOffscreenPageLimit;
    }

    public int getOrientation() {
        return this.mLayoutManager.getOrientation() == 1 ? 1 : 0;
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        RecyclerView recyclerView = this.mRecyclerView;
        if (getOrientation() == 0) {
            height = recyclerView.getWidth() - recyclerView.getPaddingLeft();
            paddingBottom = recyclerView.getPaddingRight();
        } else {
            height = recyclerView.getHeight() - recyclerView.getPaddingTop();
            paddingBottom = recyclerView.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.mScrollEventAdapter.f4192f;
    }

    public void invalidateItemDecorations() {
        this.mRecyclerView.invalidateItemDecorations();
    }

    public boolean isFakeDragging() {
        return this.mFakeDragger.f4180b.f4199m;
    }

    public boolean isRtl() {
        return this.mLayoutManager.getLayoutDirection() == 1;
    }

    public boolean isUserInputEnabled() {
        return this.mUserInputEnabled;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.mAccessibilityProvider.g(accessibilityNodeInfo);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        int measuredWidth = this.mRecyclerView.getMeasuredWidth();
        int measuredHeight = this.mRecyclerView.getMeasuredHeight();
        this.mTmpContainerRect.left = getPaddingLeft();
        this.mTmpContainerRect.right = (i14 - i12) - getPaddingRight();
        this.mTmpContainerRect.top = getPaddingTop();
        this.mTmpContainerRect.bottom = (i15 - i13) - getPaddingBottom();
        Gravity.apply(8388659, measuredWidth, measuredHeight, this.mTmpContainerRect, this.mTmpChildRect);
        RecyclerView recyclerView = this.mRecyclerView;
        Rect rect = this.mTmpChildRect;
        recyclerView.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.mCurrentItemDirty) {
            updateCurrentItem();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i12, int i13) {
        measureChild(this.mRecyclerView, i12, i13);
        int measuredWidth = this.mRecyclerView.getMeasuredWidth();
        int measuredHeight = this.mRecyclerView.getMeasuredHeight();
        int measuredState = this.mRecyclerView.getMeasuredState();
        int paddingRight = getPaddingRight() + getPaddingLeft() + measuredWidth;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + measuredHeight;
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i12, measuredState), View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i13, measuredState << 16));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.mPendingCurrentItem = savedState.f4160b;
        this.mPendingAdapterState = savedState.f4161c;
    }

    @Override // android.view.View
    @Nullable
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f4159a = this.mRecyclerView.getId();
        int i12 = this.mPendingCurrentItem;
        if (i12 == -1) {
            i12 = this.mCurrentItem;
        }
        savedState.f4160b = i12;
        Parcelable parcelable = this.mPendingAdapterState;
        if (parcelable != null) {
            savedState.f4161c = parcelable;
            return savedState;
        }
        Object adapter = this.mRecyclerView.getAdapter();
        if (adapter instanceof androidx.viewpager2.adapter.f) {
            savedState.f4161c = ((androidx.viewpager2.adapter.f) adapter).saveState();
        }
        return savedState;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        throw new IllegalStateException("ViewPager2 does not support direct child views");
    }

    @Override // android.view.View
    @RequiresApi(16)
    public boolean performAccessibilityAction(int i12, @Nullable Bundle bundle) {
        return this.mAccessibilityProvider.b(i12) ? this.mAccessibilityProvider.k(i12, bundle) : super.performAccessibilityAction(i12, bundle);
    }

    public void registerOnPageChangeCallback(@NonNull i iVar) {
        this.mExternalPageChangeCallbacks.f4178a.add(iVar);
    }

    public void removeItemDecoration(@NonNull RecyclerView.ItemDecoration itemDecoration) {
        this.mRecyclerView.removeItemDecoration(itemDecoration);
    }

    public void removeItemDecorationAt(int i12) {
        this.mRecyclerView.removeItemDecorationAt(i12);
    }

    public void requestTransform() {
        this.mPageTransformerAdapter.getClass();
    }

    public void setAdapter(@Nullable RecyclerView.Adapter adapter) {
        RecyclerView.Adapter adapter2 = this.mRecyclerView.getAdapter();
        this.mAccessibilityProvider.d(adapter2);
        unregisterCurrentItemDataSetTracker(adapter2);
        this.mRecyclerView.setAdapter(adapter);
        this.mCurrentItem = 0;
        restorePendingState();
        this.mAccessibilityProvider.c(adapter);
        registerCurrentItemDataSetTracker(adapter);
    }

    public void setCurrentItem(int i12) {
        setCurrentItem(i12, true);
    }

    public void setCurrentItemInternal(int i12, boolean z12) {
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter == null) {
            if (this.mPendingCurrentItem != -1) {
                this.mPendingCurrentItem = Math.max(i12, 0);
                return;
            }
            return;
        }
        if (adapter.getItemCount() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i12, 0), adapter.getItemCount() - 1);
        int i13 = this.mCurrentItem;
        if (iMin == i13 && this.mScrollEventAdapter.f4192f == 0) {
            return;
        }
        if (iMin == i13 && z12) {
            return;
        }
        double d12 = i13;
        this.mCurrentItem = iMin;
        this.mAccessibilityProvider.p();
        androidx.viewpager2.widget.f fVar = this.mScrollEventAdapter;
        if (fVar.f4192f != 0) {
            fVar.f();
            androidx.viewpager2.widget.f.a aVar = fVar.f4193g;
            d12 = ((double) aVar.f4200a) + ((double) aVar.f4201b);
        }
        androidx.viewpager2.widget.f fVar2 = this.mScrollEventAdapter;
        fVar2.getClass();
        fVar2.f4191e = z12 ? 2 : 3;
        fVar2.f4199m = false;
        boolean z13 = fVar2.f4195i != iMin;
        fVar2.f4195i = iMin;
        fVar2.c(2);
        if (z13) {
            fVar2.b(iMin);
        }
        if (!z12) {
            this.mRecyclerView.scrollToPosition(iMin);
            return;
        }
        double d13 = iMin;
        if (Math.abs(d13 - d12) <= 3.0d) {
            this.mRecyclerView.smoothScrollToPosition(iMin);
            return;
        }
        this.mRecyclerView.scrollToPosition(d13 > d12 ? iMin - 3 : iMin + 3);
        RecyclerView recyclerView = this.mRecyclerView;
        recyclerView.post(new n(recyclerView, iMin));
    }

    @Override // android.view.View
    @RequiresApi(17)
    public void setLayoutDirection(int i12) {
        super.setLayoutDirection(i12);
        this.mAccessibilityProvider.o();
    }

    public void setOffscreenPageLimit(int i12) {
        if (i12 < 1 && i12 != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.mOffscreenPageLimit = i12;
        this.mRecyclerView.requestLayout();
    }

    public void setPageTransformer(@Nullable k kVar) {
        if (kVar != null) {
            if (!this.mSavedItemAnimatorPresent) {
                this.mSavedItemAnimator = this.mRecyclerView.getItemAnimator();
                this.mSavedItemAnimatorPresent = true;
            }
            this.mRecyclerView.setItemAnimator(null);
        } else if (this.mSavedItemAnimatorPresent) {
            this.mRecyclerView.setItemAnimator(this.mSavedItemAnimator);
            this.mSavedItemAnimator = null;
            this.mSavedItemAnimatorPresent = false;
        }
        this.mPageTransformerAdapter.getClass();
        if (kVar == null) {
            return;
        }
        this.mPageTransformerAdapter.getClass();
        requestTransform();
    }

    public void setUserInputEnabled(boolean z12) {
        this.mUserInputEnabled = z12;
        this.mAccessibilityProvider.r();
    }

    public void snapToPage() {
        View viewFindSnapView = this.mPagerSnapHelper.findSnapView(this.mLayoutManager);
        if (viewFindSnapView == null) {
            return;
        }
        int[] iArrCalculateDistanceToFinalSnap = this.mPagerSnapHelper.calculateDistanceToFinalSnap(this.mLayoutManager, viewFindSnapView);
        int i12 = iArrCalculateDistanceToFinalSnap[0];
        if (i12 == 0 && iArrCalculateDistanceToFinalSnap[1] == 0) {
            return;
        }
        this.mRecyclerView.smoothScrollBy(i12, iArrCalculateDistanceToFinalSnap[1]);
    }

    public void unregisterOnPageChangeCallback(@NonNull i iVar) {
        this.mExternalPageChangeCallbacks.f4178a.remove(iVar);
    }

    public void updateCurrentItem() {
        PagerSnapHelper pagerSnapHelper = this.mPagerSnapHelper;
        if (pagerSnapHelper == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View viewFindSnapView = pagerSnapHelper.findSnapView(this.mLayoutManager);
        if (viewFindSnapView == null) {
            return;
        }
        int position = this.mLayoutManager.getPosition(viewFindSnapView);
        if (position != this.mCurrentItem && getScrollState() == 0) {
            this.mPageChangeEventDispatcher.c(position);
        }
        this.mCurrentItemDirty = false;
    }

    public void addItemDecoration(@NonNull RecyclerView.ItemDecoration itemDecoration, int i12) {
        this.mRecyclerView.addItemDecoration(itemDecoration, i12);
    }

    public void setCurrentItem(int i12, boolean z12) {
        if (isFakeDragging()) {
            throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
        }
        setCurrentItemInternal(i12, z12);
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4159a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4160b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Parcelable f4161c;

        @RequiresApi(24)
        @SuppressLint({"ClassVerificationFailure"})
        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f4159a = parcel.readInt();
            this.f4160b = parcel.readInt();
            this.f4161c = parcel.readParcelable(classLoader);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i12) {
            super.writeToParcel(parcel, i12);
            parcel.writeInt(this.f4159a);
            parcel.writeInt(this.f4160b);
            parcel.writeParcelable(this.f4161c, i12);
        }

        public class a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                if (Build.VERSION.SDK_INT >= 24) {
                    return new SavedState(parcel, null);
                }
                SavedState savedState = new SavedState(parcel);
                savedState.f4159a = parcel.readInt();
                savedState.f4160b = parcel.readInt();
                savedState.f4161c = parcel.readParcelable(null);
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i12) {
                return new SavedState[i12];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                if (Build.VERSION.SDK_INT >= 24) {
                    return new SavedState(parcel, classLoader);
                }
                SavedState savedState = new SavedState(parcel);
                savedState.f4159a = parcel.readInt();
                savedState.f4160b = parcel.readInt();
                savedState.f4161c = parcel.readParcelable(null);
                return savedState;
            }
        }
    }

    public void setOrientation(int i12) {
        this.mLayoutManager.setOrientation(i12);
        this.mAccessibilityProvider.q();
    }

    public ViewPager2(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mTmpContainerRect = new Rect();
        this.mTmpChildRect = new Rect();
        this.mExternalPageChangeCallbacks = new androidx.viewpager2.widget.c();
        this.mCurrentItemDirty = false;
        this.mCurrentItemDataSetChangeObserver = new a();
        this.mPendingCurrentItem = -1;
        this.mSavedItemAnimator = null;
        this.mSavedItemAnimatorPresent = false;
        this.mUserInputEnabled = true;
        this.mOffscreenPageLimit = -1;
        initialize(context, attributeSet);
    }

    public ViewPager2(@NonNull Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.mTmpContainerRect = new Rect();
        this.mTmpChildRect = new Rect();
        this.mExternalPageChangeCallbacks = new androidx.viewpager2.widget.c();
        this.mCurrentItemDirty = false;
        this.mCurrentItemDataSetChangeObserver = new a();
        this.mPendingCurrentItem = -1;
        this.mSavedItemAnimator = null;
        this.mSavedItemAnimatorPresent = false;
        this.mUserInputEnabled = true;
        this.mOffscreenPageLimit = -1;
        initialize(context, attributeSet);
    }

    public abstract class e {
        public boolean a(int i12) {
            return false;
        }

        public boolean b(int i12) {
            return false;
        }

        public void c(@Nullable RecyclerView.Adapter<?> adapter) {
        }

        public void d(@Nullable RecyclerView.Adapter<?> adapter) {
        }

        public String e() {
            throw new IllegalStateException("Not implemented.");
        }

        public void g(AccessibilityNodeInfo accessibilityNodeInfo) {
        }

        public boolean j(int i12) {
            throw new IllegalStateException("Not implemented.");
        }

        public boolean k(int i12, Bundle bundle) {
            throw new IllegalStateException("Not implemented.");
        }

        public void l() {
        }

        public CharSequence m() {
            throw new IllegalStateException("Not implemented.");
        }

        public void n(@NonNull AccessibilityEvent accessibilityEvent) {
        }

        public void o() {
        }

        public void p() {
        }

        public void q() {
        }

        public void r() {
        }

        public void f(@NonNull RecyclerView recyclerView) {
        }

        public void h(@NonNull w wVar) {
        }

        public void i(@NonNull View view, @NonNull w wVar) {
        }
    }

    @RequiresApi(21)
    @SuppressLint({"ClassVerificationFailure"})
    public ViewPager2(@NonNull Context context, @Nullable AttributeSet attributeSet, int i12, int i13) {
        super(context, attributeSet, i12, i13);
        this.mTmpContainerRect = new Rect();
        this.mTmpChildRect = new Rect();
        this.mExternalPageChangeCallbacks = new androidx.viewpager2.widget.c();
        this.mCurrentItemDirty = false;
        this.mCurrentItemDataSetChangeObserver = new a();
        this.mPendingCurrentItem = -1;
        this.mSavedItemAnimator = null;
        this.mSavedItemAnimatorPresent = false;
        this.mUserInputEnabled = true;
        this.mOffscreenPageLimit = -1;
        initialize(context, attributeSet);
    }
}
