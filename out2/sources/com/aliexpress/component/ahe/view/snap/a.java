package com.aliexpress.component.ahe.view.snap;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Locale;
import u1.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends LinearSnapHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int a;
    public boolean b;
    public boolean c;
    public int d;
    public OrientationHelper j;
    public OrientationHelper k;
    public c l;
    public RecyclerView m;
    public boolean e = false;
    public boolean f = false;
    public float g = 100.0f;
    public int h = -1;
    public float i = -1.0f;
    public final C0085a n = new C0085a();

    /* JADX INFO: renamed from: com.aliexpress.component.ahe.view.snap.a$a, reason: collision with other inner class name */
    public class C0085a extends RecyclerView.OnScrollListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public C0085a() {
        }

        public final void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "827269625")) {
                iSurgeon.surgeon$dispatch("827269625", new Object[]{this, recyclerView, Integer.valueOf(i)});
            } else {
                super.onScrollStateChanged(recyclerView, i);
                a.a(a.this, i);
            }
        }
    }

    public class b extends LinearSmoothScroller {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b(Context context) {
            super(context);
        }

        public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-16078350") ? ((Float) iSurgeon.surgeon$dispatch("-16078350", new Object[]{this, displayMetrics})).floatValue() : a.this.g / displayMetrics.densityDpi;
        }

        public final void onTargetFound(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1590826252")) {
                iSurgeon.surgeon$dispatch("-1590826252", new Object[]{this, view, state, action});
                return;
            }
            a aVar = a.this;
            RecyclerView recyclerView = aVar.m;
            if (recyclerView == null || recyclerView.getLayoutManager() == null) {
                return;
            }
            int[] iArrCalculateDistanceToFinalSnap = aVar.calculateDistanceToFinalSnap(aVar.m.getLayoutManager(), view);
            int i = iArrCalculateDistanceToFinalSnap[0];
            int i2 = iArrCalculateDistanceToFinalSnap[1];
            int iCalculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i), Math.abs(i2)));
            if (iCalculateTimeForDeceleration > 0) {
                action.update(i, i2, iCalculateTimeForDeceleration, ((LinearSmoothScroller) this).mDecelerateInterpolator);
            }
        }
    }

    public interface c {
        void a(int i);
    }

    public a(int i) {
        if (i != 8388611 && i != 8388613 && i != 80 && i != 48 && i != 17) {
            throw new IllegalArgumentException("Invalid gravity value. Use START | END | BOTTOM | TOP | CENTER constants");
        }
        this.c = false;
        this.a = i;
        this.l = null;
    }

    public static void a(a aVar, int i) {
        c cVar;
        View viewB;
        int childAdapterPosition;
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-618656503")) {
            iSurgeon.surgeon$dispatch("-618656503", new Object[]{aVar, Integer.valueOf(i)});
            return;
        }
        if (i == 0 && (cVar = aVar.l) != null && aVar.e) {
            int i2 = aVar.d;
            if (i2 != -1) {
                cVar.a(i2);
            } else {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1599137544")) {
                    iSurgeon2.surgeon$dispatch("-1599137544", new Object[]{aVar});
                } else {
                    RecyclerView.LayoutManager layoutManager = aVar.m.getLayoutManager();
                    if (layoutManager != null && (viewB = aVar.b(layoutManager, false)) != null && (childAdapterPosition = aVar.m.getChildAdapterPosition(viewB)) != -1) {
                        aVar.l.a(childAdapterPosition);
                    }
                }
            }
        }
        aVar.e = i != 0;
    }

    public final void attachToRecyclerView(@Nullable RecyclerView recyclerView) throws IllegalStateException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1574795506")) {
            iSurgeon.surgeon$dispatch("1574795506", new Object[]{this, recyclerView});
            return;
        }
        RecyclerView recyclerView2 = this.m;
        C0085a c0085a = this.n;
        if (recyclerView2 != null) {
            recyclerView2.removeOnScrollListener(c0085a);
        }
        if (recyclerView != null) {
            recyclerView.setOnFlingListener((RecyclerView.OnFlingListener) null);
            int i = this.a;
            if (i == 8388611 || i == 8388613) {
                Locale locale = Locale.getDefault();
                int i2 = k.a;
                this.b = k.a.a(locale) == 1;
            }
            recyclerView.addOnScrollListener(c0085a);
            this.m = recyclerView;
        } else {
            this.m = null;
        }
        super/*androidx.recyclerview.widget.SnapHelper*/.attachToRecyclerView(recyclerView);
    }

    @Nullable
    public final View b(@NonNull RecyclerView.LayoutManager layoutManager, boolean z) {
        View viewC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-370826273")) {
            return (View) iSurgeon.surgeon$dispatch("-370826273", new Object[]{this, layoutManager, Boolean.valueOf(z)});
        }
        int i = this.a;
        if (i == 17) {
            viewC = layoutManager.canScrollHorizontally() ? c(layoutManager, getHorizontalHelper(layoutManager), 17, z) : c(layoutManager, getVerticalHelper(layoutManager), 17, z);
        } else if (i == 48) {
            viewC = c(layoutManager, getVerticalHelper(layoutManager), 8388611, z);
        } else if (i == 80) {
            viewC = c(layoutManager, getVerticalHelper(layoutManager), 8388613, z);
        } else if (i != 8388611) {
            viewC = i != 8388613 ? null : c(layoutManager, getHorizontalHelper(layoutManager), 8388613, z);
        } else {
            viewC = c(layoutManager, getHorizontalHelper(layoutManager), 8388611, z);
        }
        if (viewC != null) {
            this.d = this.m.getChildAdapterPosition(viewC);
            return viewC;
        }
        this.d = -1;
        return viewC;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:75:0x0104  */
    /* JADX WARN: Code duplicated, block: B:77:0x0108  */
    /* JADX WARN: Code duplicated, block: B:78:0x0111  */
    /* JADX WARN: Code duplicated, block: B:79:0x011f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0121  */
    /* JADX WARN: Code duplicated, block: B:82:0x0125  */
    /* JADX WARN: Code duplicated, block: B:83:0x0133  */
    /* JADX WARN: Code duplicated, block: B:84:0x0141  */
    @Nullable
    public final View c(@NonNull RecyclerView.LayoutManager layoutManager, @NonNull OrientationHelper orientationHelper, int i, boolean z) {
        int end;
        boolean z2;
        boolean z3;
        View childAt;
        int iAbs;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1792953801")) {
            return (View) iSurgeon.surgeon$dispatch("-1792953801", new Object[]{this, layoutManager, orientationHelper, Integer.valueOf(i), Boolean.valueOf(z)});
        }
        View view = null;
        if (layoutManager.getChildCount() != 0 && (layoutManager instanceof LinearLayoutManager)) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            if (z) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (!(InstrumentAPI.support(iSurgeon2, "-618518219") ? ((Boolean) iSurgeon2.surgeon$dispatch("-618518219", new Object[]{this, linearLayoutManager})).booleanValue() : (linearLayoutManager.getReverseLayout() || this.a != 8388611) && (!(linearLayoutManager.getReverseLayout() && this.a == 8388613) && ((linearLayoutManager.getReverseLayout() || this.a != 48) && !(linearLayoutManager.getReverseLayout() && this.a == 80))) ? !(this.a != 17 ? linearLayoutManager.findFirstCompletelyVisibleItemPosition() != 0 : !(linearLayoutManager.findFirstCompletelyVisibleItemPosition() == 0 || linearLayoutManager.findLastCompletelyVisibleItemPosition() == linearLayoutManager.getItemCount() - 1)) : linearLayoutManager.findLastCompletelyVisibleItemPosition() == linearLayoutManager.getItemCount() - 1) || this.c) {
                    if (layoutManager.getClipToPadding()) {
                        end = (orientationHelper.getTotalSpace() / 2) + orientationHelper.getStartAfterPadding();
                    } else {
                        end = orientationHelper.getEnd() / 2;
                    }
                    z2 = !(i == 8388611 || this.b) || (i == 8388613 && this.b);
                    z3 = (i != 8388611 && this.b) || (i == 8388613 && !this.b);
                    int i2 = Integer.MAX_VALUE;
                    for (int i3 = 0; i3 < linearLayoutManager.getChildCount(); i3++) {
                        childAt = linearLayoutManager.getChildAt(i3);
                        if (z2) {
                            if (this.f) {
                                iAbs = Math.abs(orientationHelper.getStartAfterPadding() - orientationHelper.getDecoratedStart(childAt));
                            } else {
                                iAbs = Math.abs(orientationHelper.getDecoratedStart(childAt));
                            }
                        } else if (z3) {
                            iAbs = Math.abs(((orientationHelper.getDecoratedMeasurement(childAt) / 2) + orientationHelper.getDecoratedStart(childAt)) - end);
                        } else if (this.f) {
                            iAbs = Math.abs(orientationHelper.getEndAfterPadding() - orientationHelper.getDecoratedEnd(childAt));
                        } else {
                            iAbs = Math.abs(orientationHelper.getDecoratedEnd(childAt) - orientationHelper.getEnd());
                        }
                        if (childAt == null && childAt.getVisibility() == 0 && iAbs <= i2) {
                            view = childAt;
                            i2 = iAbs;
                        }
                    }
                }
            } else {
                if (layoutManager.getClipToPadding()) {
                    end = (orientationHelper.getTotalSpace() / 2) + orientationHelper.getStartAfterPadding();
                } else {
                    end = orientationHelper.getEnd() / 2;
                }
                if (i == 8388611) {
                }
                if (i != 8388611) {
                }
                int i4 = Integer.MAX_VALUE;
                while (i3 < linearLayoutManager.getChildCount()) {
                    childAt = linearLayoutManager.getChildAt(i3);
                    if (z2) {
                        if (this.f) {
                            iAbs = Math.abs(orientationHelper.getDecoratedStart(childAt));
                        } else {
                            iAbs = Math.abs(orientationHelper.getStartAfterPadding() - orientationHelper.getDecoratedStart(childAt));
                        }
                    } else if (z3) {
                        iAbs = Math.abs(((orientationHelper.getDecoratedMeasurement(childAt) / 2) + orientationHelper.getDecoratedStart(childAt)) - end);
                    } else if (this.f) {
                        iAbs = Math.abs(orientationHelper.getDecoratedEnd(childAt) - orientationHelper.getEnd());
                    } else {
                        iAbs = Math.abs(orientationHelper.getEndAfterPadding() - orientationHelper.getDecoratedEnd(childAt));
                    }
                    if (childAt == null) {
                    }
                }
            }
        }
        return view;
    }

    @NonNull
    public final int[] calculateDistanceToFinalSnap(@NonNull RecyclerView.LayoutManager layoutManager, @NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-914062101")) {
            return (int[]) iSurgeon.surgeon$dispatch("-914062101", new Object[]{this, layoutManager, view});
        }
        if (this.a == 17) {
            return super.calculateDistanceToFinalSnap(layoutManager, view);
        }
        int[] iArr = new int[2];
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            if (linearLayoutManager.canScrollHorizontally()) {
                boolean z = this.b;
                if (!(z && this.a == 8388613) && (z || this.a != 8388611)) {
                    iArr[0] = e(view, getHorizontalHelper(linearLayoutManager));
                    return iArr;
                }
                iArr[0] = f(view, getHorizontalHelper(linearLayoutManager));
                return iArr;
            }
            if (linearLayoutManager.canScrollVertically()) {
                if (this.a == 48) {
                    iArr[1] = f(view, getVerticalHelper(linearLayoutManager));
                    return iArr;
                }
                iArr[1] = e(view, getVerticalHelper(linearLayoutManager));
            }
        }
        return iArr;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0092  */
    @NonNull
    public final int[] calculateScrollDistance(int i, int i2) {
        int iIntValue;
        int i3;
        float width;
        float f;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1464241035")) {
            return (int[]) iSurgeon.surgeon$dispatch("1464241035", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        }
        if (this.m == null || ((this.j == null && this.k == null) || (this.h == -1 && this.i == -1.0f))) {
            return super/*androidx.recyclerview.widget.SnapHelper*/.calculateScrollDistance(i, i2);
        }
        Scroller scroller = new Scroller(this.m.getContext(), new DecelerateInterpolator());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon2, "-560199039")) {
            if (this.i != -1.0f) {
                if (this.j != null) {
                    width = this.m.getHeight();
                    f = this.i;
                } else if (this.k != null) {
                    width = this.m.getWidth();
                    f = this.i;
                } else {
                    i3 = Integer.MAX_VALUE;
                }
                iIntValue = (int) (width * f);
            } else {
                iIntValue = this.h;
                if (iIntValue == -1) {
                    i3 = Integer.MAX_VALUE;
                }
            }
            int i4 = -i3;
            scroller.fling(0, 0, i, i2, i4, i3, i4, i3);
            return new int[]{scroller.getFinalX(), scroller.getFinalY()};
        }
        iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("-560199039", new Object[]{this})).intValue();
        i3 = iIntValue;
        int i5 = -i3;
        scroller.fling(0, 0, i, i2, i5, i3, i5, i3);
        return new int[]{scroller.getFinalX(), scroller.getFinalY()};
    }

    @Nullable
    public final RecyclerView.SmoothScroller createScroller(RecyclerView.LayoutManager layoutManager) {
        RecyclerView recyclerView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1881488162")) {
            return (RecyclerView.SmoothScroller) iSurgeon.surgeon$dispatch("-1881488162", new Object[]{this, layoutManager});
        }
        if (!(layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) || (recyclerView = this.m) == null) {
            return null;
        }
        return new b(recyclerView.getContext());
    }

    public final int d() {
        View viewFindSnapView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-396608055")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-396608055", new Object[]{this})).intValue();
        }
        RecyclerView recyclerView = this.m;
        if (recyclerView == null || recyclerView.getLayoutManager() == null || (viewFindSnapView = findSnapView(this.m.getLayoutManager())) == null) {
            return -1;
        }
        return this.m.getChildAdapterPosition(viewFindSnapView);
    }

    public final int e(View view, @NonNull OrientationHelper orientationHelper) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "681315464")) {
            return ((Integer) iSurgeon.surgeon$dispatch("681315464", new Object[]{this, view, orientationHelper})).intValue();
        }
        if (this.f) {
            return orientationHelper.getDecoratedEnd(view) - orientationHelper.getEndAfterPadding();
        }
        int decoratedEnd = orientationHelper.getDecoratedEnd(view);
        return decoratedEnd >= orientationHelper.getEnd() - ((orientationHelper.getEnd() - orientationHelper.getEndAfterPadding()) / 2) ? orientationHelper.getDecoratedEnd(view) - orientationHelper.getEnd() : decoratedEnd - orientationHelper.getEndAfterPadding();
    }

    public final int f(View view, @NonNull OrientationHelper orientationHelper) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1550279345")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1550279345", new Object[]{this, view, orientationHelper})).intValue();
        }
        if (this.f) {
            return orientationHelper.getDecoratedStart(view) - orientationHelper.getStartAfterPadding();
        }
        int decoratedStart = orientationHelper.getDecoratedStart(view);
        return decoratedStart >= orientationHelper.getStartAfterPadding() / 2 ? decoratedStart - orientationHelper.getStartAfterPadding() : decoratedStart;
    }

    @Nullable
    public final View findSnapView(@NonNull RecyclerView.LayoutManager layoutManager) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1402972839") ? (View) iSurgeon.surgeon$dispatch("-1402972839", new Object[]{this, layoutManager}) : b(layoutManager, true);
    }

    public final boolean g(int i, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-497476874")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-497476874", new Object[]{this, Integer.valueOf(i), Boolean.valueOf(z)})).booleanValue();
        }
        if (this.m.getLayoutManager() != null) {
            if (z) {
                RecyclerView.SmoothScroller smoothScrollerCreateScroller = createScroller(this.m.getLayoutManager());
                if (smoothScrollerCreateScroller != null) {
                    smoothScrollerCreateScroller.setTargetPosition(i);
                    this.m.getLayoutManager().startSmoothScroll(smoothScrollerCreateScroller);
                    return true;
                }
            } else {
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.m.findViewHolderForAdapterPosition(i);
                if (viewHolderFindViewHolderForAdapterPosition != null) {
                    int[] iArrCalculateDistanceToFinalSnap = calculateDistanceToFinalSnap(this.m.getLayoutManager(), viewHolderFindViewHolderForAdapterPosition.itemView);
                    this.m.scrollBy(iArrCalculateDistanceToFinalSnap[0], iArrCalculateDistanceToFinalSnap[1]);
                    return true;
                }
            }
        }
        return false;
    }

    public final OrientationHelper getHorizontalHelper(RecyclerView.LayoutManager layoutManager) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-929580082")) {
            return (OrientationHelper) iSurgeon.surgeon$dispatch("-929580082", new Object[]{this, layoutManager});
        }
        OrientationHelper orientationHelper = this.k;
        if (orientationHelper == null || orientationHelper.getLayoutManager() != layoutManager) {
            this.k = OrientationHelper.createHorizontalHelper(layoutManager);
        }
        return this.k;
    }

    public final OrientationHelper getVerticalHelper(RecyclerView.LayoutManager layoutManager) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1229976636")) {
            return (OrientationHelper) iSurgeon.surgeon$dispatch("1229976636", new Object[]{this, layoutManager});
        }
        OrientationHelper orientationHelper = this.j;
        if (orientationHelper == null || orientationHelper.getLayoutManager() != layoutManager) {
            this.j = OrientationHelper.createVerticalHelper(layoutManager);
        }
        return this.j;
    }

    public final boolean h(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1699420399")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1699420399", new Object[]{this, Integer.valueOf(i)})).booleanValue();
        }
        if (i == -1) {
            return false;
        }
        return g(i, false);
    }

    public final void i(int i) {
        RecyclerView.LayoutManager layoutManager;
        View viewB;
        Boolean bool = Boolean.FALSE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2003531015")) {
            iSurgeon.surgeon$dispatch("2003531015", new Object[]{this, Integer.valueOf(i), bool});
            return;
        }
        if (this.a != i) {
            this.a = i;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "739268214")) {
                iSurgeon2.surgeon$dispatch("739268214", new Object[]{this, bool, bool});
                return;
            }
            RecyclerView recyclerView = this.m;
            if (recyclerView == null || recyclerView.getLayoutManager() == null || (viewB = b((layoutManager = this.m.getLayoutManager()), false)) == null) {
                return;
            }
            int[] iArrCalculateDistanceToFinalSnap = calculateDistanceToFinalSnap(layoutManager, viewB);
            this.m.scrollBy(iArrCalculateDistanceToFinalSnap[0], iArrCalculateDistanceToFinalSnap[1]);
        }
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1470640721")) {
            iSurgeon.surgeon$dispatch("1470640721", new Object[]{this, 200});
        } else {
            this.h = 200;
            this.i = -1.0f;
        }
    }

    public final void k(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-757611972")) {
            iSurgeon.surgeon$dispatch("-757611972", new Object[]{this, Float.valueOf(f)});
        } else {
            this.h = -1;
            this.i = f;
        }
    }

    public final void l(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1107604439")) {
            iSurgeon.surgeon$dispatch("-1107604439", new Object[]{this, Float.valueOf(f)});
        } else {
            this.g = f;
        }
    }

    public final void m(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "293096552")) {
            iSurgeon.surgeon$dispatch("293096552", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.c = z;
        }
    }

    public final void n(@Nullable c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2053922377")) {
            iSurgeon.surgeon$dispatch("-2053922377", new Object[]{this, cVar});
        } else {
            this.l = cVar;
        }
    }

    public final void o(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2122127349")) {
            iSurgeon.surgeon$dispatch("2122127349", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.f = z;
        }
    }

    public final boolean p(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "190256829")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("190256829", new Object[]{this, Integer.valueOf(i)})).booleanValue();
        }
        if (i == -1) {
            return false;
        }
        return g(i, true);
    }
}
