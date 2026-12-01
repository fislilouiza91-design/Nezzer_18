package tt;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.g0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.decoreation.DividerHelper;
import kotlin.Result;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class a extends RecyclerView.ItemDecoration {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final i a;
    public int b = -1;

    /* JADX INFO: renamed from: tt.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C0209a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[DividerHelper.DividerType.values().length];
            iArr[DividerHelper.DividerType.LINEAR_HORIZONTAL.ordinal()] = 1;
            iArr[DividerHelper.DividerType.LINEAR_VERTICAL.ordinal()] = 2;
            iArr[DividerHelper.DividerType.GRID_VERTICAL.ordinal()] = 3;
            iArr[DividerHelper.DividerType.GRID_HORIZONTAL.ordinal()] = 4;
            iArr[DividerHelper.DividerType.STAGGERED_GRID_VERTICAL.ordinal()] = 5;
            iArr[DividerHelper.DividerType.STAGGERED_GRID_HORIZONTAL.ordinal()] = 6;
            iArr[DividerHelper.DividerType.UNKNOWN.ordinal()] = 7;
            a = iArr;
        }
    }

    public a(@NotNull i iVar) {
        this.a = iVar;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x012f  */
    /* JADX WARN: Code duplicated, block: B:48:0x013f  */
    /* JADX WARN: Code duplicated, block: B:50:0x014b  */
    /* JADX WARN: Code duplicated, block: B:51:0x014f  */
    /* JADX WARN: Code duplicated, block: B:57:0x016e A[LOOP:0: B:57:0x016e->B:82:0x0231, LOOP_START, PHI: r3 r4 r6 r8
      0x016e: PHI (r3v15 int) = (r3v14 int), (r3v21 int) binds: [B:56:0x016c, B:82:0x0231] A[DONT_GENERATE, DONT_INLINE]
      0x016e: PHI (r4v5 int) = (r4v4 int), (r4v7 int) binds: [B:56:0x016c, B:82:0x0231] A[DONT_GENERATE, DONT_INLINE]
      0x016e: PHI (r6v11 int) = (r6v10 int), (r6v16 int) binds: [B:56:0x016c, B:82:0x0231] A[DONT_GENERATE, DONT_INLINE]
      0x016e: PHI (r8v11 androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) = 
      (r8v10 androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup)
      (r8v12 androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup)
     binds: [B:56:0x016c, B:82:0x0231] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:59:0x017a  */
    /* JADX WARN: Code duplicated, block: B:61:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:63:0x01b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:68:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:69:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:73:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:79:0x0210  */
    /* JADX WARN: Code duplicated, block: B:82:0x0231 A[LOOP:0: B:57:0x016e->B:82:0x0231, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:87:0x0243 A[EDGE_INSN: B:87:0x0243->B:85:0x0243 BREAK  A[LOOP:0: B:57:0x016e->B:82:0x0231], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x023d A[SYNTHETIC] */
    public final void a(Canvas canvas, RecyclerView recyclerView, c cVar) {
        char c;
        char c2;
        char c3;
        char c4;
        int i;
        int i2;
        ISurgeon iSurgeon;
        RecyclerView.Adapter adapter;
        GridLayoutManager layoutManager;
        GridLayoutManager gridLayoutManager;
        int i3;
        int iC;
        int iC2;
        int childCount;
        GridLayoutManager.SpanSizeLookup spanSizeLookup;
        int spanCount;
        int i4;
        View childAt;
        RecyclerView.LayoutParams layoutParams;
        RecyclerView.LayoutParams layoutParams2;
        int spanIndex;
        int spanGroupIndex;
        int right;
        int top;
        int i5;
        int i6;
        int i7;
        int bottom;
        int i8;
        int i9;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1779346576")) {
            iSurgeon2.surgeon$dispatch("-1779346576", new Object[]{this, canvas, recyclerView, cVar});
            return;
        }
        if (cVar == null) {
            return;
        }
        canvas.save();
        ISurgeon iSurgeon3 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon3, "1919764002");
        DividerHelper.a aVar = DividerHelper.a;
        if (!zSupport) {
            RecyclerView.Adapter adapter2 = recyclerView.getAdapter();
            GridLayoutManager layoutManager2 = recyclerView.getLayoutManager();
            GridLayoutManager gridLayoutManager2 = layoutManager2 instanceof GridLayoutManager ? layoutManager2 : null;
            if (adapter2 != null && gridLayoutManager2 != null) {
                int iC3 = cVar.c(false);
                int iC4 = cVar.c(true);
                int childCount2 = recyclerView.getChildCount();
                GridLayoutManager.SpanSizeLookup spanSizeLookup2 = gridLayoutManager2.getSpanSizeLookup();
                int spanCount2 = gridLayoutManager2.getSpanCount();
                if (childCount2 > 0) {
                    int i11 = 0;
                    c = 3;
                    c2 = 2;
                    while (true) {
                        int i12 = i11 + 1;
                        View childAt2 = recyclerView.getChildAt(i11);
                        RecyclerView.LayoutParams layoutParams3 = childAt2.getLayoutParams();
                        if (layoutParams3 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                        }
                        RecyclerView.LayoutParams layoutParams4 = layoutParams3;
                        spanSizeLookup2.getSpanSize(i11);
                        int spanIndex2 = spanSizeLookup2.getSpanIndex(i11, spanCount2);
                        spanSizeLookup2.getSpanGroupIndex(i11, spanCount2);
                        c3 = 1;
                        int left = childAt2.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams4).leftMargin;
                        c4 = 0;
                        int bottom2 = childAt2.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin;
                        int right2 = childAt2.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams4).rightMargin;
                        int i13 = bottom2 + iC3;
                        if (cVar.e()) {
                            int top2 = (childAt2.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin) - iC3;
                            int top3 = childAt2.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin;
                            if (!cVar.f()) {
                                left -= iC4;
                                right2 += iC4;
                            }
                            i = iC3;
                            i2 = left;
                            if (spanIndex2 == 0) {
                                cVar.b().setBounds(i2, top2, right2, top3);
                                cVar.b().draw(canvas);
                            }
                        } else {
                            i = iC3;
                            if (!cVar.f() && !aVar.h(recyclerView, childCount2, i11)) {
                                right2 += iC4;
                            }
                            i2 = left;
                        }
                        cVar.b().setBounds(i2, bottom2, right2, i13);
                        cVar.b().draw(canvas);
                        if (i12 >= childCount2) {
                            break;
                        }
                        i11 = i12;
                        iC3 = i;
                        spanCount2 = spanCount2;
                    }
                }
            }
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "827900208")) {
                Object[] objArr = new Object[4];
                objArr[c4] = this;
                objArr[c3] = canvas;
                objArr[c2] = recyclerView;
                objArr[c] = cVar;
                iSurgeon.surgeon$dispatch("827900208", objArr);
            } else {
                adapter = recyclerView.getAdapter();
                layoutManager = recyclerView.getLayoutManager();
                if (layoutManager instanceof GridLayoutManager) {
                    gridLayoutManager = layoutManager;
                } else {
                    gridLayoutManager = null;
                }
                if (adapter != null && gridLayoutManager != null) {
                    i3 = 0;
                    iC = cVar.c(false);
                    iC2 = cVar.c(true);
                    childCount = recyclerView.getChildCount();
                    spanSizeLookup = gridLayoutManager.getSpanSizeLookup();
                    spanCount = gridLayoutManager.getSpanCount();
                    if (childCount > 0) {
                        while (true) {
                            i4 = i3 + 1;
                            childAt = recyclerView.getChildAt(i3);
                            layoutParams = childAt.getLayoutParams();
                            if (layoutParams != null) {
                                throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                            }
                            layoutParams2 = layoutParams;
                            spanSizeLookup.getSpanSize(i3);
                            spanIndex = spanSizeLookup.getSpanIndex(i3, spanCount);
                            spanGroupIndex = spanSizeLookup.getSpanGroupIndex(i3, spanCount);
                            right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                            top = childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                            i5 = iC;
                            i6 = right + iC2;
                            i7 = iC2;
                            bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                            if (cVar.e()) {
                                if (cVar.f()) {
                                    if (spanIndex == 0) {
                                        top -= i5;
                                    }
                                    bottom += i5;
                                }
                                i9 = bottom;
                                if (spanGroupIndex == 0) {
                                    cVar.d().setBounds((childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin) - i7, top, childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin, i9);
                                    cVar.d().draw(canvas);
                                }
                                cVar.d().setBounds(right, top, i6, i9);
                                cVar.d().draw(canvas);
                            } else {
                                spanSizeLookup = spanSizeLookup;
                                if (cVar.f()) {
                                    bottom += i5;
                                }
                                i8 = bottom;
                                if (!aVar.h(recyclerView, childCount, i3)) {
                                    cVar.d().setBounds(right, top, i6, i8);
                                    cVar.d().draw(canvas);
                                }
                                i9 = i8;
                            }
                            if (spanGroupIndex != 0) {
                                cVar.d().setBounds((childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin) - i7, top, childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin, i9);
                                cVar.d().draw(canvas);
                            }
                            if (i4 >= childCount) {
                                break;
                            }
                            i3 = i4;
                            iC = i5;
                            iC2 = i7;
                            spanSizeLookup = spanSizeLookup;
                        }
                    }
                }
            }
            canvas.restore();
        }
        iSurgeon3.surgeon$dispatch("1919764002", new Object[]{this, canvas, recyclerView, cVar});
        c = 3;
        c2 = 2;
        c3 = 1;
        c4 = 0;
        iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "827900208")) {
            Object[] objArr2 = new Object[4];
            objArr2[c4] = this;
            objArr2[c3] = canvas;
            objArr2[c2] = recyclerView;
            objArr2[c] = cVar;
            iSurgeon.surgeon$dispatch("827900208", objArr2);
        } else {
            adapter = recyclerView.getAdapter();
            layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof GridLayoutManager) {
                gridLayoutManager = layoutManager;
            } else {
                gridLayoutManager = null;
            }
            if (adapter != null) {
                i3 = 0;
                iC = cVar.c(false);
                iC2 = cVar.c(true);
                childCount = recyclerView.getChildCount();
                spanSizeLookup = gridLayoutManager.getSpanSizeLookup();
                spanCount = gridLayoutManager.getSpanCount();
                if (childCount > 0) {
                    while (true) {
                        i4 = i3 + 1;
                        childAt = recyclerView.getChildAt(i3);
                        layoutParams = childAt.getLayoutParams();
                        if (layoutParams != null) {
                            throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                        }
                        layoutParams2 = layoutParams;
                        spanSizeLookup.getSpanSize(i3);
                        spanIndex = spanSizeLookup.getSpanIndex(i3, spanCount);
                        spanGroupIndex = spanSizeLookup.getSpanGroupIndex(i3, spanCount);
                        right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                        top = childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                        i5 = iC;
                        i6 = right + iC2;
                        i7 = iC2;
                        bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                        if (cVar.e()) {
                            if (cVar.f()) {
                                if (spanIndex == 0) {
                                    top -= i5;
                                }
                                bottom += i5;
                            }
                            i9 = bottom;
                            if (spanGroupIndex == 0) {
                                cVar.d().setBounds((childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin) - i7, top, childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin, i9);
                                cVar.d().draw(canvas);
                            }
                            cVar.d().setBounds(right, top, i6, i9);
                            cVar.d().draw(canvas);
                        } else {
                            spanSizeLookup = spanSizeLookup;
                            if (cVar.f()) {
                                bottom += i5;
                            }
                            i8 = bottom;
                            if (!aVar.h(recyclerView, childCount, i3)) {
                                cVar.d().setBounds(right, top, i6, i8);
                                cVar.d().draw(canvas);
                            }
                            i9 = i8;
                        }
                        if (spanGroupIndex != 0) {
                            cVar.d().setBounds((childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin) - i7, top, childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin, i9);
                            cVar.d().draw(canvas);
                        }
                        if (i4 >= childCount) {
                            break;
                            break;
                        }
                        i3 = i4;
                        iC = i5;
                        iC2 = i7;
                        spanSizeLookup = spanSizeLookup;
                    }
                }
            }
        }
        canvas.restore();
    }

    public final void b(Canvas canvas, RecyclerView recyclerView, f fVar) {
        boolean zG;
        boolean zG2;
        RecyclerView recyclerView2 = recyclerView;
        f fVar2 = fVar;
        int i = 3;
        int i2 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1939254768")) {
            iSurgeon.surgeon$dispatch("-1939254768", new Object[]{this, canvas, recyclerView2, fVar2});
            return;
        }
        RecyclerView.Adapter adapter = recyclerView2.getAdapter();
        if (fVar2 == null || adapter == null) {
            return;
        }
        canvas.save();
        boolean zN = fVar2.n();
        int itemCount = adapter.getItemCount();
        if (!zN) {
            itemCount--;
        }
        int i3 = fVar2.i(recyclerView2);
        int iF = fVar2.f(recyclerView2);
        int childCount = recyclerView2.getChildCount();
        Drawable drawableB = fVar2.b();
        if (childCount > 0) {
            int i4 = 0;
            while (true) {
                int i5 = i4 + 1;
                View childAt = recyclerView2.getChildAt(i4);
                RecyclerView.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                }
                RecyclerView.LayoutParams layoutParams2 = layoutParams;
                layoutParams2.getViewLayoutPosition();
                int iL = fVar2.l();
                int iJ = fVar2.j();
                g gVarE = fVar2.e();
                e eVarA = gVarE == null ? null : gVarE.a();
                if (eVarA == null) {
                    zG2 = false;
                    zG = false;
                } else {
                    iL = eVarA.f();
                    iJ = eVarA.b();
                    drawableB = eVarA.c();
                    zG = eVarA.g(i2);
                    zG2 = eVarA.g(i);
                }
                int i6 = iL + i3;
                int height = (recyclerView2.getHeight() - iF) - iJ;
                int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                int iK = fVar2.k() + right;
                if (zG) {
                    int left = childAt.getLeft() + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                    int top = (childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin) - fVar.k();
                    drawableB.setBounds(left, top, childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin, fVar.k() + top);
                    drawableB.draw(canvas);
                }
                if (zG2) {
                    int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                    drawableB.setBounds(childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin, bottom, childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin, fVar.k() + bottom);
                    drawableB.draw(canvas);
                }
                if (i4 == 0 && fVar.m()) {
                    int left2 = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                    drawableB.setBounds(left2 - fVar.k(), i6, left2, height);
                    drawableB.draw(canvas);
                }
                if (i4 < itemCount) {
                    drawableB.setBounds(right, i6, iK, height);
                    drawableB.draw(canvas);
                } else {
                    drawableB.setBounds(right, i6, right, height);
                }
                if (i5 < childCount) {
                    recyclerView2 = recyclerView;
                    fVar2 = fVar;
                    i4 = i5;
                    i3 = i3;
                    iF = iF;
                    i = 3;
                    i2 = 1;
                }
            }
        }
        canvas.restore();
    }

    /* JADX WARN: Code duplicated, block: B:55:0x016b  */
    /* JADX WARN: Code duplicated, block: B:56:0x017d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0189  */
    /* JADX WARN: Code duplicated, block: B:59:0x018d  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b7 A[LOOP:0: B:66:0x01b7->B:83:0x0230, LOOP_START, PHI: r1 r3
      0x01b7: PHI (r1v1 androidx.recyclerview.widget.RecyclerView) = (r1v0 androidx.recyclerview.widget.RecyclerView), (r1v7 androidx.recyclerview.widget.RecyclerView) binds: [B:65:0x01b5, B:83:0x0230] A[DONT_GENERATE, DONT_INLINE]
      0x01b7: PHI (r3v5 int) = (r3v4 int), (r3v7 int) binds: [B:65:0x01b5, B:83:0x0230] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:70:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:75:0x0206  */
    /* JADX WARN: Code duplicated, block: B:76:0x0215  */
    /* JADX WARN: Code duplicated, block: B:78:0x021b  */
    /* JADX WARN: Code duplicated, block: B:83:0x0230 A[LOOP:0: B:66:0x01b7->B:83:0x0230, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:88:0x0235 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x023b A[SYNTHETIC] */
    public final void c(Canvas canvas, RecyclerView recyclerView, c cVar) {
        char c;
        char c2;
        char c3;
        int i;
        int i2;
        int i3;
        ISurgeon iSurgeon;
        GridLayoutManager layoutManager;
        GridLayoutManager gridLayoutManager;
        int i4;
        int iC;
        int iC2;
        int childCount;
        GridLayoutManager.SpanSizeLookup spanSizeLookup;
        int spanCount;
        int i5;
        View childAt;
        RecyclerView.LayoutParams layoutParams;
        RecyclerView.LayoutParams layoutParams2;
        int spanIndex;
        int top;
        int bottom;
        int i6;
        int left;
        int left2;
        RecyclerView recyclerView2 = recyclerView;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1348192990")) {
            iSurgeon2.surgeon$dispatch("-1348192990", new Object[]{this, canvas, recyclerView2, cVar});
            return;
        }
        canvas.save();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon3, "-1944049708")) {
            RecyclerView.Adapter adapter = recyclerView2.getAdapter();
            GridLayoutManager layoutManager2 = recyclerView2.getLayoutManager();
            GridLayoutManager gridLayoutManager2 = layoutManager2 instanceof GridLayoutManager ? layoutManager2 : null;
            if (cVar != null && adapter != null && gridLayoutManager2 != null) {
                int iC3 = cVar.c(false);
                int iC4 = cVar.c(true);
                int childCount2 = recyclerView2.getChildCount();
                GridLayoutManager.SpanSizeLookup spanSizeLookup2 = gridLayoutManager2.getSpanSizeLookup();
                int spanCount2 = gridLayoutManager2.getSpanCount();
                if (childCount2 > 0) {
                    int i7 = 0;
                    c = 3;
                    while (true) {
                        int i8 = i7 + 1;
                        View childAt2 = recyclerView2.getChildAt(i7);
                        RecyclerView.LayoutParams layoutParams3 = childAt2.getLayoutParams();
                        if (layoutParams3 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                        }
                        c2 = 2;
                        RecyclerView.LayoutParams layoutParams4 = layoutParams3;
                        int spanSize = spanSizeLookup2.getSpanSize(i7);
                        int spanGroupIndex = spanSizeLookup2.getSpanGroupIndex(i7, spanCount2);
                        c3 = 0;
                        int left3 = childAt2.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams4).leftMargin;
                        int bottom2 = childAt2.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin;
                        int right = childAt2.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams4).rightMargin;
                        int i9 = bottom2 + iC3;
                        int top2 = (childAt2.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin) - iC3;
                        int top3 = childAt2.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin;
                        if (cVar.e()) {
                            if (cVar.f()) {
                                i3 = right;
                            } else {
                                left3 -= iC4;
                                i3 = right + iC4;
                            }
                            int i11 = left3;
                            i = iC4;
                            if (spanGroupIndex == 0) {
                                cVar.b().setBounds(i11, top2, i3, top3);
                                cVar.b().draw(canvas);
                            }
                            if (spanGroupIndex != 0 && spanSize > 1) {
                                cVar.b().setBounds(i11, top2, i3, top3);
                                cVar.b().draw(canvas);
                            }
                            cVar.b().setBounds(i11, bottom2, i3, i9);
                            cVar.b().draw(canvas);
                        } else {
                            iC3 = iC3;
                            i = iC4;
                            if (cVar.f()) {
                                i2 = right;
                            } else {
                                left3 -= i;
                                i2 = right + i;
                            }
                            int i12 = left3;
                            if (spanGroupIndex != 0 && spanSize > 1) {
                                cVar.b().setBounds(i12, top2, i2, top3);
                                cVar.b().draw(canvas);
                            }
                            cVar.b().setBounds(i12, bottom2, i2, i9);
                            cVar.b().draw(canvas);
                        }
                        if (i8 >= childCount2) {
                            break;
                        }
                        i7 = i8;
                        iC3 = iC3;
                        spanCount2 = spanCount2;
                        iC4 = i;
                    }
                }
            }
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1259053794")) {
                Object[] objArr = new Object[4];
                objArr[c3] = this;
                objArr[1] = canvas;
                objArr[c2] = recyclerView2;
                objArr[c] = cVar;
                iSurgeon.surgeon$dispatch("1259053794", objArr);
            } else {
                RecyclerView.Adapter adapter2 = recyclerView2.getAdapter();
                layoutManager = recyclerView2.getLayoutManager();
                if (layoutManager instanceof GridLayoutManager) {
                    gridLayoutManager = layoutManager;
                } else {
                    gridLayoutManager = null;
                }
                if (cVar != null && adapter2 != null && gridLayoutManager != null) {
                    i4 = 0;
                    iC = cVar.c(false);
                    iC2 = cVar.c(true);
                    childCount = recyclerView2.getChildCount();
                    GridLayoutManager layoutManager3 = recyclerView2.getLayoutManager();
                    kotlin.jvm.internal.i.c(layoutManager3);
                    spanSizeLookup = layoutManager3.getSpanSizeLookup();
                    spanCount = layoutManager3.getSpanCount();
                    if (childCount > 0) {
                        while (true) {
                            i5 = i4 + 1;
                            childAt = recyclerView2.getChildAt(i4);
                            layoutParams = childAt.getLayoutParams();
                            if (layoutParams != null) {
                                throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                            }
                            layoutParams2 = layoutParams;
                            spanIndex = spanSizeLookup.getSpanIndex(i4, spanCount);
                            int right2 = childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                            top = childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                            int i13 = right2 + iC2;
                            bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                            if (cVar.e()) {
                                left = (childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin) - iC2;
                                left2 = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                                if (cVar.f()) {
                                    top -= iC;
                                    bottom += iC;
                                }
                                i6 = bottom;
                                if (spanIndex == 0) {
                                    cVar.d().setBounds(left, top, left2, i6);
                                    cVar.d().draw(canvas);
                                }
                            } else {
                                if (cVar.f()) {
                                    bottom += iC;
                                }
                                i6 = bottom;
                            }
                            cVar.d().setBounds(right2, top, i13, i6);
                            cVar.d().draw(canvas);
                            if (i5 >= childCount) {
                                recyclerView2 = recyclerView;
                                i4 = i5;
                            }
                        }
                    }
                }
            }
            canvas.restore();
        }
        iSurgeon3.surgeon$dispatch("-1944049708", new Object[]{this, canvas, recyclerView2, cVar});
        c = 3;
        c2 = 2;
        c3 = 0;
        iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1259053794")) {
            Object[] objArr2 = new Object[4];
            objArr2[c3] = this;
            objArr2[1] = canvas;
            objArr2[c2] = recyclerView2;
            objArr2[c] = cVar;
            iSurgeon.surgeon$dispatch("1259053794", objArr2);
        } else {
            RecyclerView.Adapter adapter3 = recyclerView2.getAdapter();
            layoutManager = recyclerView2.getLayoutManager();
            if (layoutManager instanceof GridLayoutManager) {
                gridLayoutManager = layoutManager;
            } else {
                gridLayoutManager = null;
            }
            if (cVar != null) {
                i4 = 0;
                iC = cVar.c(false);
                iC2 = cVar.c(true);
                childCount = recyclerView2.getChildCount();
                GridLayoutManager layoutManager4 = recyclerView2.getLayoutManager();
                kotlin.jvm.internal.i.c(layoutManager4);
                spanSizeLookup = layoutManager4.getSpanSizeLookup();
                spanCount = layoutManager4.getSpanCount();
                if (childCount > 0) {
                    while (true) {
                        i5 = i4 + 1;
                        childAt = recyclerView2.getChildAt(i4);
                        layoutParams = childAt.getLayoutParams();
                        if (layoutParams != null) {
                            throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                        }
                        layoutParams2 = layoutParams;
                        spanIndex = spanSizeLookup.getSpanIndex(i4, spanCount);
                        int right3 = childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                        top = childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                        int i14 = right3 + iC2;
                        bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                        if (cVar.e()) {
                            left = (childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin) - iC2;
                            left2 = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                            if (cVar.f()) {
                                top -= iC;
                                bottom += iC;
                            }
                            i6 = bottom;
                            if (spanIndex == 0) {
                                cVar.d().setBounds(left, top, left2, i6);
                                cVar.d().draw(canvas);
                            }
                        } else {
                            if (cVar.f()) {
                                bottom += iC;
                            }
                            i6 = bottom;
                        }
                        cVar.d().setBounds(right3, top, i14, i6);
                        cVar.d().draw(canvas);
                        if (i5 >= childCount) {
                            recyclerView2 = recyclerView;
                            i4 = i5;
                        }
                    }
                }
            }
        }
        canvas.restore();
    }

    public final void d(Canvas canvas, RecyclerView recyclerView, f fVar) {
        RecyclerView.Adapter adapter;
        boolean zG;
        boolean zG2;
        RecyclerView recyclerView2 = recyclerView;
        f fVar2 = fVar;
        int i = 2;
        int i2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-376436030")) {
            iSurgeon.surgeon$dispatch("-376436030", new Object[]{this, canvas, recyclerView2, fVar2});
            return;
        }
        if (fVar2 == null || (adapter = recyclerView2.getAdapter()) == null) {
            return;
        }
        canvas.save();
        boolean zN = fVar2.n();
        int itemCount = adapter.getItemCount();
        if (!zN) {
            itemCount--;
        }
        int iG = fVar2.g(recyclerView2);
        int iH = fVar2.h(recyclerView2);
        int childCount = recyclerView2.getChildCount();
        if (childCount > 0) {
            int i3 = 0;
            while (true) {
                int i4 = i3 + 1;
                View childAt = recyclerView2.getChildAt(i3);
                RecyclerView.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                }
                RecyclerView.LayoutParams layoutParams2 = layoutParams;
                layoutParams2.getViewLayoutPosition();
                int iC = fVar2.c();
                int iJ = fVar2.j();
                Drawable drawableB = fVar2.b();
                g gVarE = fVar2.e();
                e eVarA = gVarE == null ? null : gVarE.a();
                if (eVarA == null) {
                    zG2 = false;
                    zG = false;
                } else {
                    iC = eVarA.d();
                    iJ = eVarA.e();
                    drawableB = eVarA.c();
                    zG = eVarA.g(i2);
                    zG2 = eVarA.g(i);
                }
                Drawable drawable = drawableB;
                int i5 = iC + iG;
                int width = (recyclerView2.getWidth() - iH) - iJ;
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                int iK = fVar2.k() + bottom;
                if (zG) {
                    drawable.setBounds(i5, childAt.getTop() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin, fVar.k() + i5, childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin);
                    drawable.draw(canvas);
                }
                if (zG2) {
                    drawable.setBounds(width - fVar.k(), childAt.getTop() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin, width, childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin);
                    drawable.draw(canvas);
                }
                if (i3 == 0 && fVar.m()) {
                    int top = childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                    drawable.setBounds(i5, top - fVar.k(), width, top);
                    drawable.draw(canvas);
                }
                if (i3 < itemCount) {
                    drawable.setBounds(i5, bottom, width, iK);
                } else {
                    drawable.setBounds(i5, bottom, width, bottom);
                }
                drawable.draw(canvas);
                if (i4 < childCount) {
                    recyclerView2 = recyclerView;
                    fVar2 = fVar;
                    i3 = i4;
                    iG = iG;
                    i = 2;
                    i2 = 0;
                }
            }
        }
        canvas.restore();
    }

    public final void e(Rect rect, View view, RecyclerView recyclerView, c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1588635126")) {
            iSurgeon.surgeon$dispatch("1588635126", new Object[]{this, rect, view, recyclerView, cVar});
            return;
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        GridLayoutManager layoutManager = recyclerView.getLayoutManager();
        GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? layoutManager : null;
        if (cVar == null || adapter == null || gridLayoutManager == null) {
            return;
        }
        int iC = cVar.c(false);
        int iC2 = cVar.c(true);
        int itemCount = adapter.getItemCount() - 1;
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (childAdapterPosition > itemCount) {
            return;
        }
        GridLayoutManager.SpanSizeLookup spanSizeLookup = gridLayoutManager.getSpanSizeLookup();
        int spanCount = gridLayoutManager.getSpanCount();
        int spanSize = spanSizeLookup.getSpanSize(childAdapterPosition);
        int i = spanCount / spanSize;
        int spanIndex = spanSizeLookup.getSpanIndex(childAdapterPosition, spanCount);
        boolean z = spanSize == spanCount;
        int i2 = spanIndex / spanSize;
        int spanGroupIndex = spanSizeLookup.getSpanGroupIndex(childAdapterPosition, spanCount);
        int orientation = gridLayoutManager.getOrientation();
        if (cVar.e()) {
            if (orientation == 1) {
                rect.left = iC2 - ((i2 * iC2) / i);
                rect.right = ((i2 + 1) * iC2) / i;
            } else {
                rect.top = iC - ((i2 * iC) / i);
                rect.bottom = ((i2 + 1) * iC) / i;
            }
            if (spanGroupIndex < 1 && childAdapterPosition < i) {
                if (orientation == 1) {
                    rect.top = iC;
                } else {
                    rect.left = iC2;
                }
            }
            if (orientation == 1) {
                rect.bottom = iC;
                return;
            } else {
                rect.right = iC2;
                return;
            }
        }
        if (orientation == 1) {
            rect.left = (i2 * iC2) / i;
            rect.right = iC2 - (((i2 + 1) * iC2) / i);
        } else {
            rect.top = (i2 * iC) / i;
            rect.bottom = iC - (((i2 + 1) * iC) / i);
        }
        if (spanGroupIndex >= 1) {
            if (orientation == 1) {
                rect.top = iC;
            } else {
                rect.left = iC2;
            }
        }
        if (childAdapterPosition == itemCount && z) {
            rect.right = 0;
            rect.bottom = 0;
        }
    }

    public final void f(@NotNull Rect rect, @Nullable View view, @NotNull RecyclerView recyclerView, @NotNull DividerHelper.DividerType dividerType) {
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1296886660")) {
            iSurgeon.surgeon$dispatch("1296886660", new Object[]{this, rect, view, recyclerView, dividerType});
            return;
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter == null) {
            return;
        }
        f fVar = (f) this.a;
        int itemCount = adapter.getItemCount();
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        d dVarD = fVar.d();
        int[] iArrA = dVarD == null ? null : dVarD.a();
        DividerHelper.a aVar = DividerHelper.a;
        if (iArrA != null && iArrA.length != 0 && aVar.f(iArrA, childAdapterPosition)) {
            rect.set(0, 0, 0, 0);
            return;
        }
        e eVarA = aVar.a(fVar, childAdapterPosition);
        int iK = fVar.k();
        if (dividerType == DividerHelper.DividerType.LINEAR_VERTICAL) {
            Boolean boolG = aVar.g(eVarA, 0);
            Boolean boolG2 = aVar.g(eVarA, 2);
            int i2 = boolG == null ? 0 : iK;
            int i3 = boolG2 == null ? 0 : iK;
            int i4 = (fVar.m() && childAdapterPosition == 0) ? iK : 0;
            i = (fVar.n() || childAdapterPosition != itemCount + (-1)) ? iK : 0;
            if (childAdapterPosition < itemCount) {
                rect.set(i2, i4, i3, i);
                return;
            }
            return;
        }
        Boolean boolG3 = aVar.g(eVarA, 1);
        Boolean boolG4 = aVar.g(eVarA, 3);
        int i5 = boolG3 == null ? 0 : iK;
        int i6 = boolG4 == null ? 0 : iK;
        int i7 = (fVar.m() && childAdapterPosition == 0) ? iK : 0;
        i = (fVar.n() || childAdapterPosition != itemCount + (-1)) ? iK : 0;
        if (childAdapterPosition < itemCount) {
            rect.set(i7, i5, i, i6);
        }
    }

    public final void g(Rect rect, View view, RecyclerView recyclerView, i iVar) {
        RecyclerView.Adapter adapter;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "458443142")) {
            iSurgeon.surgeon$dispatch("458443142", new Object[]{this, rect, view, recyclerView, iVar});
            return;
        }
        if (iVar == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        int iC = iVar.c(false);
        int iC2 = iVar.c(true);
        int itemCount = adapter.getItemCount() - 1;
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (childAdapterPosition > itemCount) {
            return;
        }
        StaggeredGridLayoutManager layoutManager = recyclerView.getLayoutManager();
        StaggeredGridLayoutManager.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        }
        StaggeredGridLayoutManager.LayoutParams layoutParams2 = layoutParams;
        int spanIndex = layoutParams2.getSpanIndex();
        boolean zIsFullSpan = layoutParams2.isFullSpan();
        kotlin.jvm.internal.i.c(layoutManager);
        int spanCount = layoutManager.getSpanCount();
        int i = spanCount / (zIsFullSpan ? spanCount : 1);
        int orientation = layoutManager.getOrientation();
        int i2 = this.b;
        if (i2 >= 0 && i2 == childAdapterPosition && !zIsFullSpan) {
            this.b = -1;
        }
        if (!iVar.h()) {
            if (zIsFullSpan && !iVar.g()) {
                rect.left = 0;
                rect.right = 0;
            } else if (orientation == 1) {
                rect.left = (spanIndex * iC2) / i;
                rect.right = iC2 - (((spanIndex + 1) * iC2) / i);
            } else {
                rect.top = (spanIndex * iC) / i;
                rect.bottom = iC - (((spanIndex + 1) * iC) / i);
            }
            if (this.b == -1 && childAdapterPosition < i && zIsFullSpan) {
                this.b = childAdapterPosition;
            }
            if (((childAdapterPosition >= i || zIsFullSpan) && childAdapterPosition != 0) || !(this.b == -1 || childAdapterPosition == 0)) {
                if (orientation == 1) {
                    rect.top = iC;
                    return;
                } else {
                    rect.left = iC2;
                    return;
                }
            }
            return;
        }
        if (zIsFullSpan && !iVar.g()) {
            rect.left = 0;
            rect.right = 0;
        } else if (orientation == 1) {
            rect.left = iC2 - ((spanIndex * iC2) / i);
            rect.right = ((spanIndex + 1) * iC2) / i;
        } else {
            rect.top = iC - ((spanIndex * iC) / i);
            rect.bottom = ((spanIndex + 1) * iC) / i;
        }
        if (this.b == -1 && childAdapterPosition < i && zIsFullSpan) {
            this.b = childAdapterPosition;
        }
        int i3 = this.b;
        if ((i3 == -1 || childAdapterPosition < i3) && childAdapterPosition < i) {
            if (orientation == 1) {
                rect.top = iC;
            } else {
                rect.left = iC2;
            }
        }
        if (orientation == 1) {
            rect.bottom = iC;
        } else {
            rect.right = iC2;
        }
    }

    public void getItemOffsets(@NotNull Rect rect, @NotNull View view, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.State state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1922490413")) {
            iSurgeon.surgeon$dispatch("-1922490413", new Object[]{this, rect, view, recyclerView, state});
            return;
        }
        kotlin.jvm.internal.i.f(rect, "outRect");
        kotlin.jvm.internal.i.f(view, "view");
        kotlin.jvm.internal.i.f(recyclerView, "parent");
        kotlin.jvm.internal.i.f(state, "state");
        try {
            DividerHelper.DividerType dividerTypeB = DividerHelper.a.b(recyclerView);
            int i = C0209a.a[dividerTypeB.ordinal()];
            i iVar = this.a;
            switch (i) {
                case 1:
                case 2:
                    f(rect, view, recyclerView, dividerTypeB);
                    break;
                case 3:
                case 4:
                    e(rect, view, recyclerView, null);
                    break;
                case 5:
                case 6:
                    g(rect, view, recyclerView, g0.b(iVar) ? iVar : null);
                    break;
                case 7:
                    super.getItemOffsets(rect, view, recyclerView, state);
                    break;
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public void onDraw(@NotNull Canvas canvas, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.State state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-784347395")) {
            iSurgeon.surgeon$dispatch("-784347395", new Object[]{this, canvas, recyclerView, state});
            return;
        }
        kotlin.jvm.internal.i.f(canvas, "c");
        kotlin.jvm.internal.i.f(recyclerView, "parent");
        kotlin.jvm.internal.i.f(state, "state");
        super.onDraw(canvas, recyclerView, state);
        try {
            int i = C0209a.a[DividerHelper.a.b(recyclerView).ordinal()];
            if (i == 1) {
                b(canvas, recyclerView, null);
            } else if (i == 2) {
                d(canvas, recyclerView, null);
            } else if (i == 3) {
                c(canvas, recyclerView, null);
            } else if (i == 4) {
                a(canvas, recyclerView, null);
            } else if (i == 7) {
                super.onDraw(canvas, recyclerView, state);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
