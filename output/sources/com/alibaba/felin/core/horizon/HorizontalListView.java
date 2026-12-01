package com.alibaba.felin.core.horizon;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.EdgeEffect;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.Scroller;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import androidx.core.widget.h;
import com.uc.webview.export.extension.UCCore;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class HorizontalListView extends AdapterView<ListAdapter> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GestureDetector f11746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f11748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f11750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f11751f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11752g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f11753h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Integer f11754i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11755j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11756k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11757l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11758m;
    protected ListAdapter mAdapter;
    protected int mCurrentX;
    protected Scroller mFlingTracker;
    protected int mNextX;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public OnScrollStateChangedListener.ScrollState f11759n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final h f11760o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final h f11761p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f11762q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f11763r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f11764s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public View.OnClickListener f11765t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final a f11766u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final b f11767v;

    public interface OnScrollStateChangedListener {

        public enum ScrollState {
            SCROLL_STATE_IDLE,
            SCROLL_STATE_TOUCH_SCROLL,
            SCROLL_STATE_FLING
        }
    }

    public class a extends DataSetObserver {
        public a() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            HorizontalListView horizontalListView = HorizontalListView.this;
            horizontalListView.f11749d = true;
            HorizontalListView.access$302(horizontalListView, false);
            HorizontalListView.access$400(horizontalListView);
            horizontalListView.invalidate();
            horizontalListView.requestLayout();
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            HorizontalListView horizontalListView = HorizontalListView.this;
            HorizontalListView.access$302(horizontalListView, false);
            HorizontalListView.access$400(horizontalListView);
            HorizontalListView.access$500(horizontalListView);
            horizontalListView.invalidate();
            horizontalListView.requestLayout();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            HorizontalListView.this.requestLayout();
        }
    }

    public class c extends GestureDetector.SimpleOnGestureListener {
        public c() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            return HorizontalListView.this.onDown(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f12, float f13) {
            return HorizontalListView.this.onFling(motionEvent, motionEvent2, f12, f13);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
            HorizontalListView horizontalListView = HorizontalListView.this;
            HorizontalListView.access$400(horizontalListView);
            int iAccess$900 = HorizontalListView.access$900(horizontalListView, (int) motionEvent.getX(), (int) motionEvent.getY());
            if (iAccess$900 < 0 || horizontalListView.f11763r) {
                return;
            }
            View childAt = horizontalListView.getChildAt(iAccess$900);
            AdapterView.OnItemLongClickListener onItemLongClickListener = horizontalListView.getOnItemLongClickListener();
            if (onItemLongClickListener != null) {
                int i12 = horizontalListView.f11756k + iAccess$900;
                HorizontalListView horizontalListView2 = HorizontalListView.this;
                if (onItemLongClickListener.onItemLongClick(horizontalListView2, childAt, i12, horizontalListView2.mAdapter.getItemId(i12))) {
                    horizontalListView.performHapticFeedback(0);
                }
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f12, float f13) {
            Boolean bool = Boolean.TRUE;
            HorizontalListView horizontalListView = HorizontalListView.this;
            horizontalListView.c(bool);
            horizontalListView.setCurrentScrollState(OnScrollStateChangedListener.ScrollState.SCROLL_STATE_TOUCH_SCROLL);
            HorizontalListView.access$400(horizontalListView);
            horizontalListView.mNextX += (int) f12;
            HorizontalListView.access$800(horizontalListView, Math.round(f12));
            horizontalListView.requestLayout();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            HorizontalListView horizontalListView = HorizontalListView.this;
            HorizontalListView.access$400(horizontalListView);
            AdapterView.OnItemClickListener onItemClickListener = horizontalListView.getOnItemClickListener();
            int iAccess$900 = HorizontalListView.access$900(horizontalListView, (int) motionEvent.getX(), (int) motionEvent.getY());
            if (iAccess$900 >= 0 && !horizontalListView.f11763r) {
                View childAt = horizontalListView.getChildAt(iAccess$900);
                int i12 = horizontalListView.f11756k + iAccess$900;
                if (onItemClickListener != null) {
                    HorizontalListView horizontalListView2 = HorizontalListView.this;
                    onItemClickListener.onItemClick(horizontalListView2, childAt, i12, horizontalListView2.mAdapter.getItemId(i12));
                    return true;
                }
            }
            if (horizontalListView.f11765t == null || horizontalListView.f11763r) {
                return false;
            }
            horizontalListView.f11765t.onClick(horizontalListView);
            return false;
        }
    }

    public interface d {
    }

    public HorizontalListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mFlingTracker = new Scroller(getContext());
        c cVar = new c();
        this.f11748c = new ArrayList();
        this.f11749d = false;
        this.f11750e = new Rect();
        this.f11751f = null;
        this.f11752g = 0;
        this.f11753h = null;
        this.f11754i = null;
        this.f11755j = Integer.MAX_VALUE;
        this.f11759n = OnScrollStateChangedListener.ScrollState.SCROLL_STATE_IDLE;
        this.f11763r = false;
        this.f11764s = false;
        this.f11766u = new a();
        this.f11767v = new b();
        this.f11760o = new h(context);
        this.f11761p = new h(context);
        this.f11746a = new GestureDetector(context, cVar);
        setOnTouchListener(new com.alibaba.felin.core.horizon.a(this));
        b();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.C1);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
            if (drawable != null) {
                setDivider(drawable);
            }
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
            if (dimensionPixelSize != 0) {
                setDividerWidth(dimensionPixelSize);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        setWillNotDraw(false);
        Scroller scroller = this.mFlingTracker;
        if (scroller != null) {
            scroller.setFriction(0.009f);
        }
    }

    public static /* synthetic */ boolean access$302(HorizontalListView horizontalListView, boolean z12) {
        horizontalListView.getClass();
        return z12;
    }

    public static void access$400(HorizontalListView horizontalListView) {
        View view = horizontalListView.f11751f;
        if (view != null) {
            view.setPressed(false);
            horizontalListView.refreshDrawableState();
            horizontalListView.f11751f = null;
        }
    }

    public static void access$500(HorizontalListView horizontalListView) {
        horizontalListView.b();
        horizontalListView.removeAllViewsInLayout();
        horizontalListView.requestLayout();
    }

    public static void access$800(HorizontalListView horizontalListView, int i12) {
        h hVar;
        h hVar2 = horizontalListView.f11760o;
        if (hVar2 == null || (hVar = horizontalListView.f11761p) == null) {
            return;
        }
        int i13 = horizontalListView.mCurrentX + i12;
        Scroller scroller = horizontalListView.mFlingTracker;
        if (scroller == null || scroller.isFinished()) {
            EdgeEffect edgeEffect = hVar2.f2583a;
            EdgeEffect edgeEffect2 = hVar.f2583a;
            if (i13 < 0) {
                edgeEffect.onPull(Math.abs(i12) / horizontalListView.getRenderWidth());
                if (edgeEffect2.isFinished()) {
                    return;
                }
                edgeEffect2.onRelease();
                edgeEffect2.isFinished();
                return;
            }
            if (i13 > horizontalListView.f11755j) {
                edgeEffect2.onPull(Math.abs(i12) / horizontalListView.getRenderWidth());
                if (edgeEffect.isFinished()) {
                    return;
                }
                edgeEffect.onRelease();
                edgeEffect.isFinished();
            }
        }
    }

    public static int access$900(HorizontalListView horizontalListView, int i12, int i13) {
        int childCount = horizontalListView.getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = horizontalListView.getChildAt(i14);
            Rect rect = horizontalListView.f11750e;
            childAt.getHitRect(rect);
            if (rect.contains(i12, i13)) {
                return i14;
            }
        }
        return -1;
    }

    private View getLeftmostChild() {
        return getChildAt(0);
    }

    private int getRenderHeight() {
        return (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    private int getRenderWidth() {
        return (getWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private View getRightmostChild() {
        return getChildAt(getChildCount() - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCurrentScrollState(OnScrollStateChangedListener.ScrollState scrollState) {
        this.f11759n = scrollState;
    }

    public final void a(int i12, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, -1);
        }
        addViewInLayout(view, i12, layoutParams, true);
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new ViewGroup.LayoutParams(-2, -1);
        }
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f11762q, getPaddingBottom() + getPaddingTop(), layoutParams2.height);
        int i13 = layoutParams2.width;
        view.measure(i13 > 0 ? View.MeasureSpec.makeMeasureSpec(i13, UCCore.VERIFY_POLICY_QUICK) : View.MeasureSpec.makeMeasureSpec(0, 0), childMeasureSpec);
    }

    public final void b() {
        this.f11756k = -1;
        this.f11757l = -1;
        this.f11747b = 0;
        this.mCurrentX = 0;
        this.mNextX = 0;
        this.f11755j = Integer.MAX_VALUE;
        setCurrentScrollState(OnScrollStateChangedListener.ScrollState.SCROLL_STATE_IDLE);
    }

    public final void c(Boolean bool) {
        if (this.f11764s != bool.booleanValue()) {
            for (View view = this; view.getParent() instanceof View; view = (View) view.getParent()) {
                if ((view.getParent() instanceof ListView) || (view.getParent() instanceof ScrollView)) {
                    view.getParent().requestDisallowInterceptTouchEvent(bool.booleanValue());
                    this.f11764s = bool.booleanValue();
                    return;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        ListAdapter listAdapter;
        ListAdapter listAdapter2;
        super.dispatchDraw(canvas);
        h hVar = this.f11760o;
        if (hVar != null) {
            EdgeEffect edgeEffect = hVar.f2583a;
            if (!edgeEffect.isFinished() && (listAdapter2 = this.mAdapter) != null && !listAdapter2.isEmpty() && this.f11755j > 0) {
                int iSave = canvas.save();
                int height = getHeight();
                canvas.rotate(-90.0f, 0.0f, 0.0f);
                canvas.translate(getPaddingBottom() + (-height), 0.0f);
                edgeEffect.setSize(getRenderHeight(), getRenderWidth());
                if (edgeEffect.draw(canvas)) {
                    invalidate();
                }
                canvas.restoreToCount(iSave);
                return;
            }
        }
        h hVar2 = this.f11761p;
        if (hVar2 != null) {
            EdgeEffect edgeEffect2 = hVar2.f2583a;
            if (edgeEffect2.isFinished() || (listAdapter = this.mAdapter) == null || listAdapter.isEmpty() || this.f11755j <= 0) {
                return;
            }
            int iSave2 = canvas.save();
            int width = getWidth();
            canvas.rotate(90.0f, 0.0f, 0.0f);
            canvas.translate(getPaddingTop(), -width);
            edgeEffect2.setSize(getRenderHeight(), getRenderWidth());
            if (edgeEffect2.draw(canvas)) {
                invalidate();
            }
            canvas.restoreToCount(iSave2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSetPressed(boolean z12) {
    }

    @Override // android.widget.AdapterView
    public int getFirstVisiblePosition() {
        return this.f11756k;
    }

    @Override // android.widget.AdapterView
    public int getLastVisiblePosition() {
        return this.f11757l;
    }

    @Override // android.view.View
    public float getLeftFadingEdgeStrength() {
        int horizontalFadingEdgeLength = getHorizontalFadingEdgeLength();
        int i12 = this.mCurrentX;
        if (i12 == 0) {
            return 0.0f;
        }
        if (i12 < horizontalFadingEdgeLength) {
            return i12 / horizontalFadingEdgeLength;
        }
        return 1.0f;
    }

    @Override // android.view.View
    public float getRightFadingEdgeStrength() {
        int horizontalFadingEdgeLength = getHorizontalFadingEdgeLength();
        int i12 = this.mCurrentX;
        int i13 = this.f11755j;
        if (i12 == i13) {
            return 0.0f;
        }
        if (i13 - i12 < horizontalFadingEdgeLength) {
            return (i13 - i12) / horizontalFadingEdgeLength;
        }
        return 1.0f;
    }

    @Override // android.widget.AdapterView
    public View getSelectedView() {
        int i12 = this.f11758m;
        int i13 = this.f11756k;
        if (i12 < i13 || i12 > this.f11757l) {
            return null;
        }
        return getChildAt(i12 - i13);
    }

    public boolean onDown(MotionEvent motionEvent) {
        this.f11763r = !this.mFlingTracker.isFinished();
        this.mFlingTracker.forceFinished(true);
        setCurrentScrollState(OnScrollStateChangedListener.ScrollState.SCROLL_STATE_IDLE);
        View view = this.f11751f;
        int i12 = 0;
        if (view != null) {
            view.setPressed(false);
            refreshDrawableState();
            this.f11751f = null;
        }
        if (!this.f11763r) {
            int x12 = (int) motionEvent.getX();
            int y12 = (int) motionEvent.getY();
            int childCount = getChildCount();
            while (true) {
                if (i12 >= childCount) {
                    i12 = -1;
                    break;
                }
                View childAt = getChildAt(i12);
                Rect rect = this.f11750e;
                childAt.getHitRect(rect);
                if (rect.contains(x12, y12)) {
                    break;
                }
                i12++;
            }
            if (i12 >= 0) {
                View childAt2 = getChildAt(i12);
                this.f11751f = childAt2;
                if (childAt2 != null) {
                    childAt2.setPressed(true);
                    refreshDrawableState();
                }
            }
        }
        return true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int childCount = getChildCount();
        int paddingTop = getPaddingTop();
        Rect rect = this.f11750e;
        rect.top = paddingTop;
        rect.bottom = paddingTop + getRenderHeight();
        for (int i12 = 0; i12 < childCount; i12++) {
            if (i12 != childCount - 1 || this.f11757l != this.mAdapter.getCount() - 1) {
                View childAt = getChildAt(i12);
                rect.left = childAt.getRight();
                rect.right = childAt.getRight() + this.f11752g;
                if (rect.left < getPaddingLeft()) {
                    rect.left = getPaddingLeft();
                }
                if (rect.right > getWidth() - getPaddingRight()) {
                    rect.right = getWidth() - getPaddingRight();
                }
                Drawable drawable = this.f11753h;
                if (drawable != null) {
                    drawable.setBounds(rect);
                    this.f11753h.draw(canvas);
                }
                if (i12 == 0 && childAt.getLeft() > getPaddingLeft()) {
                    rect.left = getPaddingLeft();
                    rect.right = childAt.getLeft();
                    Drawable drawable2 = this.f11753h;
                    if (drawable2 != null) {
                        drawable2.setBounds(rect);
                        this.f11753h.draw(canvas);
                    }
                }
            }
        }
    }

    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f12, float f13) {
        this.mFlingTracker.fling(this.mNextX, 0, (int) (-f12), 0, 0, this.f11755j, 0, 0);
        setCurrentScrollState(OnScrollStateChangedListener.ScrollState.SCROLL_STATE_FLING);
        requestLayout();
        return true;
    }

    @Override // android.widget.AdapterView, android.view.ViewGroup, android.view.View
    @SuppressLint({"WrongCall"})
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        View rightmostChild;
        int i16;
        ArrayList arrayList = this.f11748c;
        super.onLayout(z12, i12, i13, i14, i15);
        if (this.mAdapter == null) {
            return;
        }
        invalidate();
        if (this.f11749d) {
            int i17 = this.mCurrentX;
            b();
            removeAllViewsInLayout();
            this.mNextX = i17;
            this.f11749d = false;
        }
        Integer num = this.f11754i;
        if (num != null) {
            this.mNextX = num.intValue();
            this.f11754i = null;
        }
        if (this.mFlingTracker.computeScrollOffset()) {
            this.mNextX = this.mFlingTracker.getCurrX();
        }
        int i18 = this.mNextX;
        if (i18 < 0) {
            this.mNextX = 0;
            h hVar = this.f11760o;
            if (hVar.f2583a.isFinished()) {
                hVar.f2583a.onAbsorb((int) this.mFlingTracker.getCurrVelocity());
            }
            this.mFlingTracker.forceFinished(true);
            setCurrentScrollState(OnScrollStateChangedListener.ScrollState.SCROLL_STATE_IDLE);
        } else {
            int i19 = this.f11755j;
            if (i18 > i19) {
                this.mNextX = i19;
                h hVar2 = this.f11761p;
                if (hVar2.f2583a.isFinished()) {
                    hVar2.f2583a.onAbsorb((int) this.mFlingTracker.getCurrVelocity());
                }
                this.mFlingTracker.forceFinished(true);
                setCurrentScrollState(OnScrollStateChangedListener.ScrollState.SCROLL_STATE_IDLE);
            }
        }
        int i22 = this.mCurrentX - this.mNextX;
        View leftmostChild = getLeftmostChild();
        while (leftmostChild != null && leftmostChild.getRight() + i22 <= 0) {
            this.f11747b += this.f11756k == this.mAdapter.getCount() - 1 ? leftmostChild.getMeasuredWidth() : this.f11752g + leftmostChild.getMeasuredWidth();
            int itemViewType = this.mAdapter.getItemViewType(this.f11756k);
            if (itemViewType < arrayList.size()) {
                ((Queue) arrayList.get(itemViewType)).offer(leftmostChild);
            }
            removeViewInLayout(leftmostChild);
            this.f11756k++;
            leftmostChild = getLeftmostChild();
        }
        View rightmostChild2 = getRightmostChild();
        while (rightmostChild2 != null && rightmostChild2.getLeft() + i22 >= getWidth()) {
            int itemViewType2 = this.mAdapter.getItemViewType(this.f11757l);
            if (itemViewType2 < arrayList.size()) {
                ((Queue) arrayList.get(itemViewType2)).offer(rightmostChild2);
            }
            removeViewInLayout(rightmostChild2);
            this.f11757l--;
            rightmostChild2 = getRightmostChild();
        }
        View rightmostChild3 = getRightmostChild();
        int right = rightmostChild3 != null ? rightmostChild3.getRight() : 0;
        while (right + i22 + this.f11752g < getWidth() && this.f11757l + 1 < this.mAdapter.getCount()) {
            int i23 = this.f11757l + 1;
            this.f11757l = i23;
            if (this.f11756k < 0) {
                this.f11756k = i23;
            }
            ListAdapter listAdapter = this.mAdapter;
            int itemViewType3 = listAdapter.getItemViewType(i23);
            View view = listAdapter.getView(i23, itemViewType3 < arrayList.size() ? (View) ((Queue) arrayList.get(itemViewType3)).poll() : null, this);
            a(-1, view);
            right += view.getMeasuredWidth() + (this.f11757l == 0 ? 0 : this.f11752g);
        }
        View leftmostChild2 = getLeftmostChild();
        int left = leftmostChild2 != null ? leftmostChild2.getLeft() : 0;
        while ((left + i22) - this.f11752g > 0 && (i16 = this.f11756k) >= 1) {
            int i24 = i16 - 1;
            this.f11756k = i24;
            ListAdapter listAdapter2 = this.mAdapter;
            int itemViewType4 = listAdapter2.getItemViewType(i24);
            View view2 = listAdapter2.getView(i24, itemViewType4 < arrayList.size() ? (View) ((Queue) arrayList.get(itemViewType4)).poll() : null, this);
            a(0, view2);
            left -= this.f11756k == 0 ? view2.getMeasuredWidth() : this.f11752g + view2.getMeasuredWidth();
            this.f11747b -= left + i22 == 0 ? view2.getMeasuredWidth() : view2.getMeasuredWidth() + this.f11752g;
        }
        int childCount = getChildCount();
        if (childCount > 0) {
            int measuredWidth = this.f11747b + i22;
            this.f11747b = measuredWidth;
            for (int i25 = 0; i25 < childCount; i25++) {
                View childAt = getChildAt(i25);
                int paddingLeft = getPaddingLeft() + measuredWidth;
                int paddingTop = getPaddingTop();
                childAt.layout(paddingLeft, paddingTop, childAt.getMeasuredWidth() + paddingLeft, childAt.getMeasuredHeight() + paddingTop);
                measuredWidth += childAt.getMeasuredWidth() + this.f11752g;
            }
        }
        this.mCurrentX = this.mNextX;
        if (this.f11757l == this.mAdapter.getCount() - 1 && (rightmostChild = getRightmostChild()) != null) {
            int i26 = this.f11755j;
            int right2 = ((rightmostChild.getRight() - getPaddingLeft()) + this.mCurrentX) - getRenderWidth();
            this.f11755j = right2;
            if (right2 < 0) {
                this.f11755j = 0;
            }
            if (this.f11755j != i26) {
                onLayout(z12, i12, i13, i14, i15);
                return;
            }
        }
        if (this.mFlingTracker.isFinished()) {
            if (this.f11759n == OnScrollStateChangedListener.ScrollState.SCROLL_STATE_FLING) {
                setCurrentScrollState(OnScrollStateChangedListener.ScrollState.SCROLL_STATE_IDLE);
            }
        } else {
            b bVar = this.f11767v;
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
            ViewCompat.d.m(this, bVar);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i12, int i13) {
        super.onMeasure(i12, i13);
        this.f11762q = i13;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f11754i = Integer.valueOf(bundle.getInt("BUNDLE_ID_CURRENT_X"));
            super.onRestoreInstanceState(bundle.getParcelable("BUNDLE_ID_PARENT_STATE"));
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("BUNDLE_ID_PARENT_STATE", super.onSaveInstanceState());
        bundle.putInt("BUNDLE_ID_CURRENT_X", this.mCurrentX);
        return bundle;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            Scroller scroller = this.mFlingTracker;
            if (scroller == null || scroller.isFinished()) {
                setCurrentScrollState(OnScrollStateChangedListener.ScrollState.SCROLL_STATE_IDLE);
            }
            c(Boolean.FALSE);
            h hVar = this.f11760o;
            if (hVar != null) {
                EdgeEffect edgeEffect = hVar.f2583a;
                edgeEffect.onRelease();
                edgeEffect.isFinished();
            }
            h hVar2 = this.f11761p;
            if (hVar2 != null) {
                EdgeEffect edgeEffect2 = hVar2.f2583a;
                edgeEffect2.onRelease();
                edgeEffect2.isFinished();
            }
        } else if (motionEvent.getAction() == 3) {
            View view = this.f11751f;
            if (view != null) {
                view.setPressed(false);
                refreshDrawableState();
                this.f11751f = null;
            }
            h hVar3 = this.f11760o;
            if (hVar3 != null) {
                EdgeEffect edgeEffect3 = hVar3.f2583a;
                edgeEffect3.onRelease();
                edgeEffect3.isFinished();
            }
            h hVar4 = this.f11761p;
            if (hVar4 != null) {
                EdgeEffect edgeEffect4 = hVar4.f2583a;
                edgeEffect4.onRelease();
                edgeEffect4.isFinished();
            }
            c(Boolean.FALSE);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void scrollTo(int i12) {
        Scroller scroller = this.mFlingTracker;
        int i13 = this.mNextX;
        scroller.startScroll(i13, 0, i12 - i13, 0);
        setCurrentScrollState(OnScrollStateChangedListener.ScrollState.SCROLL_STATE_FLING);
        requestLayout();
    }

    public void setDivider(Drawable drawable) {
        this.f11753h = drawable;
        if (drawable != null) {
            setDividerWidth(drawable.getIntrinsicWidth());
        } else {
            setDividerWidth(0);
        }
    }

    public void setDividerWidth(int i12) {
        this.f11752g = i12;
        requestLayout();
        invalidate();
    }

    @Override // android.widget.AdapterView, android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f11765t = onClickListener;
    }

    public void setOnScrollStateChangedListener(OnScrollStateChangedListener onScrollStateChangedListener) {
    }

    public void setRunningOutOfDataListener(d dVar, int i12) {
    }

    @Override // android.widget.AdapterView
    public void setSelection(int i12) {
        this.f11758m = i12;
    }

    @Override // android.widget.AdapterView
    public ListAdapter getAdapter() {
        return this.mAdapter;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(ListAdapter listAdapter) {
        ListAdapter listAdapter2 = this.mAdapter;
        a aVar = this.f11766u;
        if (listAdapter2 != null) {
            listAdapter2.unregisterDataSetObserver(aVar);
        }
        if (listAdapter != null) {
            this.mAdapter = listAdapter;
            listAdapter.registerDataSetObserver(aVar);
        }
        int viewTypeCount = this.mAdapter.getViewTypeCount();
        ArrayList arrayList = this.f11748c;
        arrayList.clear();
        for (int i12 = 0; i12 < viewTypeCount; i12++) {
            arrayList.add(new LinkedList());
        }
        b();
        removeAllViewsInLayout();
        requestLayout();
    }
}
