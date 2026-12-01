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
import androidx.appcompat.widget.ActivityChooserView;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import androidx.core.widget.h;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class HorizontalListView extends AdapterView<ListAdapter> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GestureDetector f9637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f9639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f9640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f9641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f9642f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9643g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f9644h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Integer f9645i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9646j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9647k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9648l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9649m;
    protected ListAdapter mAdapter;
    protected int mCurrentX;
    protected Scroller mFlingTracker;
    protected int mNextX;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public OnScrollStateChangedListener.ScrollState f9650n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final h f9651o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final h f9652p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f9653q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f9654r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f9655s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public View.OnClickListener f9656t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final a f9657u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final b f9658v;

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
            horizontalListView.f9640d = true;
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
        public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            return HorizontalListView.this.onFling(motionEvent, motionEvent2, f10, f11);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
            HorizontalListView horizontalListView = HorizontalListView.this;
            HorizontalListView.access$400(horizontalListView);
            int iAccess$900 = HorizontalListView.access$900(horizontalListView, (int) motionEvent.getX(), (int) motionEvent.getY());
            if (iAccess$900 < 0 || horizontalListView.f9654r) {
                return;
            }
            View childAt = horizontalListView.getChildAt(iAccess$900);
            AdapterView.OnItemLongClickListener onItemLongClickListener = horizontalListView.getOnItemLongClickListener();
            if (onItemLongClickListener != null) {
                int i10 = horizontalListView.f9647k + iAccess$900;
                HorizontalListView horizontalListView2 = HorizontalListView.this;
                if (onItemLongClickListener.onItemLongClick(horizontalListView2, childAt, i10, horizontalListView2.mAdapter.getItemId(i10))) {
                    horizontalListView.performHapticFeedback(0);
                }
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            Boolean bool = Boolean.TRUE;
            HorizontalListView horizontalListView = HorizontalListView.this;
            horizontalListView.c(bool);
            horizontalListView.setCurrentScrollState(OnScrollStateChangedListener.ScrollState.SCROLL_STATE_TOUCH_SCROLL);
            HorizontalListView.access$400(horizontalListView);
            horizontalListView.mNextX += (int) f10;
            HorizontalListView.access$800(horizontalListView, Math.round(f10));
            horizontalListView.requestLayout();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            HorizontalListView horizontalListView = HorizontalListView.this;
            HorizontalListView.access$400(horizontalListView);
            AdapterView.OnItemClickListener onItemClickListener = horizontalListView.getOnItemClickListener();
            int iAccess$900 = HorizontalListView.access$900(horizontalListView, (int) motionEvent.getX(), (int) motionEvent.getY());
            if (iAccess$900 >= 0 && !horizontalListView.f9654r) {
                View childAt = horizontalListView.getChildAt(iAccess$900);
                int i10 = horizontalListView.f9647k + iAccess$900;
                if (onItemClickListener != null) {
                    HorizontalListView horizontalListView2 = HorizontalListView.this;
                    onItemClickListener.onItemClick(horizontalListView2, childAt, i10, horizontalListView2.mAdapter.getItemId(i10));
                    return true;
                }
            }
            if (horizontalListView.f9656t == null || horizontalListView.f9654r) {
                return false;
            }
            horizontalListView.f9656t.onClick(horizontalListView);
            return false;
        }
    }

    public interface d {
    }

    public HorizontalListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mFlingTracker = new Scroller(getContext());
        c cVar = new c();
        this.f9639c = new ArrayList();
        this.f9640d = false;
        this.f9641e = new Rect();
        this.f9642f = null;
        this.f9643g = 0;
        this.f9644h = null;
        this.f9645i = null;
        this.f9646j = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        this.f9650n = OnScrollStateChangedListener.ScrollState.SCROLL_STATE_IDLE;
        this.f9654r = false;
        this.f9655s = false;
        this.f9657u = new a();
        this.f9658v = new b();
        this.f9651o = new h(context);
        this.f9652p = new h(context);
        this.f9637a = new GestureDetector(context, cVar);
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

    public static /* synthetic */ boolean access$302(HorizontalListView horizontalListView, boolean z10) {
        horizontalListView.getClass();
        return z10;
    }

    public static void access$400(HorizontalListView horizontalListView) {
        View view = horizontalListView.f9642f;
        if (view != null) {
            view.setPressed(false);
            horizontalListView.refreshDrawableState();
            horizontalListView.f9642f = null;
        }
    }

    public static void access$500(HorizontalListView horizontalListView) {
        horizontalListView.b();
        horizontalListView.removeAllViewsInLayout();
        horizontalListView.requestLayout();
    }

    public static void access$800(HorizontalListView horizontalListView, int i10) {
        h hVar;
        h hVar2 = horizontalListView.f9651o;
        if (hVar2 == null || (hVar = horizontalListView.f9652p) == null) {
            return;
        }
        int i11 = horizontalListView.mCurrentX + i10;
        Scroller scroller = horizontalListView.mFlingTracker;
        if (scroller == null || scroller.isFinished()) {
            EdgeEffect edgeEffect = hVar2.f2055a;
            EdgeEffect edgeEffect2 = hVar.f2055a;
            if (i11 < 0) {
                edgeEffect.onPull(Math.abs(i10) / horizontalListView.getRenderWidth());
                if (edgeEffect2.isFinished()) {
                    return;
                }
                edgeEffect2.onRelease();
                edgeEffect2.isFinished();
                return;
            }
            if (i11 > horizontalListView.f9646j) {
                edgeEffect2.onPull(Math.abs(i10) / horizontalListView.getRenderWidth());
                if (edgeEffect.isFinished()) {
                    return;
                }
                edgeEffect.onRelease();
                edgeEffect.isFinished();
            }
        }
    }

    public static int access$900(HorizontalListView horizontalListView, int i10, int i11) {
        int childCount = horizontalListView.getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = horizontalListView.getChildAt(i12);
            Rect rect = horizontalListView.f9641e;
            childAt.getHitRect(rect);
            if (rect.contains(i10, i11)) {
                return i12;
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
        this.f9650n = scrollState;
    }

    public final void a(int i10, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, -1);
        }
        addViewInLayout(view, i10, layoutParams, true);
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new ViewGroup.LayoutParams(-2, -1);
        }
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f9653q, getPaddingBottom() + getPaddingTop(), layoutParams2.height);
        int i11 = layoutParams2.width;
        view.measure(i11 > 0 ? View.MeasureSpec.makeMeasureSpec(i11, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0), childMeasureSpec);
    }

    public final void b() {
        this.f9647k = -1;
        this.f9648l = -1;
        this.f9638b = 0;
        this.mCurrentX = 0;
        this.mNextX = 0;
        this.f9646j = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        setCurrentScrollState(OnScrollStateChangedListener.ScrollState.SCROLL_STATE_IDLE);
    }

    public final void c(Boolean bool) {
        if (this.f9655s != bool.booleanValue()) {
            for (View view = this; view.getParent() instanceof View; view = (View) view.getParent()) {
                if ((view.getParent() instanceof ListView) || (view.getParent() instanceof ScrollView)) {
                    view.getParent().requestDisallowInterceptTouchEvent(bool.booleanValue());
                    this.f9655s = bool.booleanValue();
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
        h hVar = this.f9651o;
        if (hVar != null) {
            EdgeEffect edgeEffect = hVar.f2055a;
            if (!edgeEffect.isFinished() && (listAdapter2 = this.mAdapter) != null && !listAdapter2.isEmpty() && this.f9646j > 0) {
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
        h hVar2 = this.f9652p;
        if (hVar2 != null) {
            EdgeEffect edgeEffect2 = hVar2.f2055a;
            if (edgeEffect2.isFinished() || (listAdapter = this.mAdapter) == null || listAdapter.isEmpty() || this.f9646j <= 0) {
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
    public void dispatchSetPressed(boolean z10) {
    }

    @Override // android.widget.AdapterView
    public int getFirstVisiblePosition() {
        return this.f9647k;
    }

    @Override // android.widget.AdapterView
    public int getLastVisiblePosition() {
        return this.f9648l;
    }

    @Override // android.view.View
    public float getLeftFadingEdgeStrength() {
        int horizontalFadingEdgeLength = getHorizontalFadingEdgeLength();
        int i10 = this.mCurrentX;
        if (i10 == 0) {
            return 0.0f;
        }
        if (i10 < horizontalFadingEdgeLength) {
            return i10 / horizontalFadingEdgeLength;
        }
        return 1.0f;
    }

    @Override // android.view.View
    public float getRightFadingEdgeStrength() {
        int horizontalFadingEdgeLength = getHorizontalFadingEdgeLength();
        int i10 = this.mCurrentX;
        int i11 = this.f9646j;
        if (i10 == i11) {
            return 0.0f;
        }
        if (i11 - i10 < horizontalFadingEdgeLength) {
            return (i11 - i10) / horizontalFadingEdgeLength;
        }
        return 1.0f;
    }

    @Override // android.widget.AdapterView
    public View getSelectedView() {
        int i10 = this.f9649m;
        int i11 = this.f9647k;
        if (i10 < i11 || i10 > this.f9648l) {
            return null;
        }
        return getChildAt(i10 - i11);
    }

    public boolean onDown(MotionEvent motionEvent) {
        this.f9654r = !this.mFlingTracker.isFinished();
        this.mFlingTracker.forceFinished(true);
        setCurrentScrollState(OnScrollStateChangedListener.ScrollState.SCROLL_STATE_IDLE);
        View view = this.f9642f;
        int i10 = 0;
        if (view != null) {
            view.setPressed(false);
            refreshDrawableState();
            this.f9642f = null;
        }
        if (!this.f9654r) {
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            int childCount = getChildCount();
            while (true) {
                if (i10 >= childCount) {
                    i10 = -1;
                    break;
                }
                View childAt = getChildAt(i10);
                Rect rect = this.f9641e;
                childAt.getHitRect(rect);
                if (rect.contains(x10, y10)) {
                    break;
                }
                i10++;
            }
            if (i10 >= 0) {
                View childAt2 = getChildAt(i10);
                this.f9642f = childAt2;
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
        Rect rect = this.f9641e;
        rect.top = paddingTop;
        rect.bottom = paddingTop + getRenderHeight();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (i10 != childCount - 1 || this.f9648l != this.mAdapter.getCount() - 1) {
                View childAt = getChildAt(i10);
                rect.left = childAt.getRight();
                rect.right = childAt.getRight() + this.f9643g;
                if (rect.left < getPaddingLeft()) {
                    rect.left = getPaddingLeft();
                }
                if (rect.right > getWidth() - getPaddingRight()) {
                    rect.right = getWidth() - getPaddingRight();
                }
                Drawable drawable = this.f9644h;
                if (drawable != null) {
                    drawable.setBounds(rect);
                    this.f9644h.draw(canvas);
                }
                if (i10 == 0 && childAt.getLeft() > getPaddingLeft()) {
                    rect.left = getPaddingLeft();
                    rect.right = childAt.getLeft();
                    Drawable drawable2 = this.f9644h;
                    if (drawable2 != null) {
                        drawable2.setBounds(rect);
                        this.f9644h.draw(canvas);
                    }
                }
            }
        }
    }

    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        this.mFlingTracker.fling(this.mNextX, 0, (int) (-f10), 0, 0, this.f9646j, 0, 0);
        setCurrentScrollState(OnScrollStateChangedListener.ScrollState.SCROLL_STATE_FLING);
        requestLayout();
        return true;
    }

    @Override // android.widget.AdapterView, android.view.ViewGroup, android.view.View
    @SuppressLint({"WrongCall"})
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        View rightmostChild;
        int i14;
        ArrayList arrayList = this.f9639c;
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.mAdapter == null) {
            return;
        }
        invalidate();
        if (this.f9640d) {
            int i15 = this.mCurrentX;
            b();
            removeAllViewsInLayout();
            this.mNextX = i15;
            this.f9640d = false;
        }
        Integer num = this.f9645i;
        if (num != null) {
            this.mNextX = num.intValue();
            this.f9645i = null;
        }
        if (this.mFlingTracker.computeScrollOffset()) {
            this.mNextX = this.mFlingTracker.getCurrX();
        }
        int i16 = this.mNextX;
        if (i16 < 0) {
            this.mNextX = 0;
            h hVar = this.f9651o;
            if (hVar.f2055a.isFinished()) {
                hVar.f2055a.onAbsorb((int) this.mFlingTracker.getCurrVelocity());
            }
            this.mFlingTracker.forceFinished(true);
            setCurrentScrollState(OnScrollStateChangedListener.ScrollState.SCROLL_STATE_IDLE);
        } else {
            int i17 = this.f9646j;
            if (i16 > i17) {
                this.mNextX = i17;
                h hVar2 = this.f9652p;
                if (hVar2.f2055a.isFinished()) {
                    hVar2.f2055a.onAbsorb((int) this.mFlingTracker.getCurrVelocity());
                }
                this.mFlingTracker.forceFinished(true);
                setCurrentScrollState(OnScrollStateChangedListener.ScrollState.SCROLL_STATE_IDLE);
            }
        }
        int i18 = this.mCurrentX - this.mNextX;
        View leftmostChild = getLeftmostChild();
        while (leftmostChild != null && leftmostChild.getRight() + i18 <= 0) {
            this.f9638b += this.f9647k == this.mAdapter.getCount() - 1 ? leftmostChild.getMeasuredWidth() : this.f9643g + leftmostChild.getMeasuredWidth();
            int itemViewType = this.mAdapter.getItemViewType(this.f9647k);
            if (itemViewType < arrayList.size()) {
                ((Queue) arrayList.get(itemViewType)).offer(leftmostChild);
            }
            removeViewInLayout(leftmostChild);
            this.f9647k++;
            leftmostChild = getLeftmostChild();
        }
        View rightmostChild2 = getRightmostChild();
        while (rightmostChild2 != null && rightmostChild2.getLeft() + i18 >= getWidth()) {
            int itemViewType2 = this.mAdapter.getItemViewType(this.f9648l);
            if (itemViewType2 < arrayList.size()) {
                ((Queue) arrayList.get(itemViewType2)).offer(rightmostChild2);
            }
            removeViewInLayout(rightmostChild2);
            this.f9648l--;
            rightmostChild2 = getRightmostChild();
        }
        View rightmostChild3 = getRightmostChild();
        int right = rightmostChild3 != null ? rightmostChild3.getRight() : 0;
        while (right + i18 + this.f9643g < getWidth() && this.f9648l + 1 < this.mAdapter.getCount()) {
            int i19 = this.f9648l + 1;
            this.f9648l = i19;
            if (this.f9647k < 0) {
                this.f9647k = i19;
            }
            ListAdapter listAdapter = this.mAdapter;
            int itemViewType3 = listAdapter.getItemViewType(i19);
            View view = listAdapter.getView(i19, itemViewType3 < arrayList.size() ? (View) ((Queue) arrayList.get(itemViewType3)).poll() : null, this);
            a(-1, view);
            right += view.getMeasuredWidth() + (this.f9648l == 0 ? 0 : this.f9643g);
        }
        View leftmostChild2 = getLeftmostChild();
        int left = leftmostChild2 != null ? leftmostChild2.getLeft() : 0;
        while ((left + i18) - this.f9643g > 0 && (i14 = this.f9647k) >= 1) {
            int i20 = i14 - 1;
            this.f9647k = i20;
            ListAdapter listAdapter2 = this.mAdapter;
            int itemViewType4 = listAdapter2.getItemViewType(i20);
            View view2 = listAdapter2.getView(i20, itemViewType4 < arrayList.size() ? (View) ((Queue) arrayList.get(itemViewType4)).poll() : null, this);
            a(0, view2);
            left -= this.f9647k == 0 ? view2.getMeasuredWidth() : this.f9643g + view2.getMeasuredWidth();
            this.f9638b -= left + i18 == 0 ? view2.getMeasuredWidth() : view2.getMeasuredWidth() + this.f9643g;
        }
        int childCount = getChildCount();
        if (childCount > 0) {
            int measuredWidth = this.f9638b + i18;
            this.f9638b = measuredWidth;
            for (int i21 = 0; i21 < childCount; i21++) {
                View childAt = getChildAt(i21);
                int paddingLeft = getPaddingLeft() + measuredWidth;
                int paddingTop = getPaddingTop();
                childAt.layout(paddingLeft, paddingTop, childAt.getMeasuredWidth() + paddingLeft, childAt.getMeasuredHeight() + paddingTop);
                measuredWidth += childAt.getMeasuredWidth() + this.f9643g;
            }
        }
        this.mCurrentX = this.mNextX;
        if (this.f9648l == this.mAdapter.getCount() - 1 && (rightmostChild = getRightmostChild()) != null) {
            int i22 = this.f9646j;
            int right2 = ((rightmostChild.getRight() - getPaddingLeft()) + this.mCurrentX) - getRenderWidth();
            this.f9646j = right2;
            if (right2 < 0) {
                this.f9646j = 0;
            }
            if (this.f9646j != i22) {
                onLayout(z10, i10, i11, i12, i13);
                return;
            }
        }
        if (this.mFlingTracker.isFinished()) {
            if (this.f9650n == OnScrollStateChangedListener.ScrollState.SCROLL_STATE_FLING) {
                setCurrentScrollState(OnScrollStateChangedListener.ScrollState.SCROLL_STATE_IDLE);
            }
        } else {
            b bVar = this.f9658v;
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            ViewCompat.d.m(this, bVar);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.f9653q = i11;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f9645i = Integer.valueOf(bundle.getInt("BUNDLE_ID_CURRENT_X"));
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
            h hVar = this.f9651o;
            if (hVar != null) {
                EdgeEffect edgeEffect = hVar.f2055a;
                edgeEffect.onRelease();
                edgeEffect.isFinished();
            }
            h hVar2 = this.f9652p;
            if (hVar2 != null) {
                EdgeEffect edgeEffect2 = hVar2.f2055a;
                edgeEffect2.onRelease();
                edgeEffect2.isFinished();
            }
        } else if (motionEvent.getAction() == 3) {
            View view = this.f9642f;
            if (view != null) {
                view.setPressed(false);
                refreshDrawableState();
                this.f9642f = null;
            }
            h hVar3 = this.f9651o;
            if (hVar3 != null) {
                EdgeEffect edgeEffect3 = hVar3.f2055a;
                edgeEffect3.onRelease();
                edgeEffect3.isFinished();
            }
            h hVar4 = this.f9652p;
            if (hVar4 != null) {
                EdgeEffect edgeEffect4 = hVar4.f2055a;
                edgeEffect4.onRelease();
                edgeEffect4.isFinished();
            }
            c(Boolean.FALSE);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void scrollTo(int i10) {
        Scroller scroller = this.mFlingTracker;
        int i11 = this.mNextX;
        scroller.startScroll(i11, 0, i10 - i11, 0);
        setCurrentScrollState(OnScrollStateChangedListener.ScrollState.SCROLL_STATE_FLING);
        requestLayout();
    }

    public void setDivider(Drawable drawable) {
        this.f9644h = drawable;
        if (drawable != null) {
            setDividerWidth(drawable.getIntrinsicWidth());
        } else {
            setDividerWidth(0);
        }
    }

    public void setDividerWidth(int i10) {
        this.f9643g = i10;
        requestLayout();
        invalidate();
    }

    @Override // android.widget.AdapterView, android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f9656t = onClickListener;
    }

    public void setOnScrollStateChangedListener(OnScrollStateChangedListener onScrollStateChangedListener) {
    }

    public void setRunningOutOfDataListener(d dVar, int i10) {
    }

    @Override // android.widget.AdapterView
    public void setSelection(int i10) {
        this.f9649m = i10;
    }

    @Override // android.widget.AdapterView
    public ListAdapter getAdapter() {
        return this.mAdapter;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(ListAdapter listAdapter) {
        ListAdapter listAdapter2 = this.mAdapter;
        a aVar = this.f9657u;
        if (listAdapter2 != null) {
            listAdapter2.unregisterDataSetObserver(aVar);
        }
        if (listAdapter != null) {
            this.mAdapter = listAdapter;
            listAdapter.registerDataSetObserver(aVar);
        }
        int viewTypeCount = this.mAdapter.getViewTypeCount();
        ArrayList arrayList = this.f9639c;
        arrayList.clear();
        for (int i10 = 0; i10 < viewTypeCount; i10++) {
            arrayList.add(new LinkedList());
        }
        b();
        removeAllViewsInLayout();
        requestLayout();
    }
}
