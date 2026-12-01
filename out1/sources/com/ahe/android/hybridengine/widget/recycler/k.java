package com.ahe.android.hybridengine.widget.recycler;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.g0;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k extends RecyclerView.ItemDecoration {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public StickyLayout f5936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f5937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseArray<List<RecyclerView.ViewHolder>> f5938c = new SparseArray<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseArray<RecyclerView.ViewHolder> f5939d = new SparseArray<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f5940e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f5941f = new ArrayList();

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-487552285")) {
            iSurgeon.surgeon$dispatch("-487552285", new Object[]{this});
        } else {
            this.f5941f.clear();
        }
    }

    public final RecyclerView.ViewHolder b(RecyclerView recyclerView, int i10, boolean z10) {
        int i11;
        int i12;
        int i13;
        int i14;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "563010966")) {
            return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("563010966", new Object[]{this, recyclerView, Integer.valueOf(i10), Boolean.valueOf(z10)});
        }
        int iF = this.f5937b.f(i10);
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "734060123");
        SparseArray<RecyclerView.ViewHolder> sparseArray = this.f5939d;
        RecyclerView.ViewHolder viewHolderOnCreateViewHolder = zSupport ? (RecyclerView.ViewHolder) iSurgeon2.surgeon$dispatch("734060123", new Object[]{this, Integer.valueOf(iF)}) : sparseArray.get(iF);
        List<Integer> listM = this.f5937b.m();
        int iIndexOf = listM != null ? listM.indexOf(Integer.valueOf(iF)) : -1;
        RecyclerView.ViewHolder viewHolderRemove = null;
        if (viewHolderOnCreateViewHolder != null && iIndexOf >= 0) {
            d(viewHolderOnCreateViewHolder, iF);
            viewHolderOnCreateViewHolder = null;
        }
        if (viewHolderOnCreateViewHolder == null) {
            List<RecyclerView.ViewHolder> list = this.f5938c.get(this.f5937b.getItemViewType(iF));
            if (list != null && list.size() > 0) {
                viewHolderRemove = list.remove(0);
            }
            if (viewHolderRemove == null) {
                e eVar = this.f5937b;
                viewHolderOnCreateViewHolder = eVar.onCreateViewHolder(recyclerView, eVar.getItemViewType(iF));
            } else {
                viewHolderOnCreateViewHolder = viewHolderRemove;
            }
            View view = viewHolderOnCreateViewHolder.itemView;
            view.setTag(2131362110, viewHolderOnCreateViewHolder);
            view.setTag(2131362111, Integer.valueOf(iF));
            this.f5937b.c(viewHolderOnCreateViewHolder, iF);
            if (iIndexOf >= 0) {
                listM.remove(iIndexOf);
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                i12 = marginLayoutParams.leftMargin;
                i13 = marginLayoutParams.topMargin;
                i14 = marginLayoutParams.rightMargin;
                i11 = marginLayoutParams.bottomMargin;
            } else {
                i11 = 0;
                i12 = 0;
                i13 = 0;
                i14 = 0;
            }
            view.measure(View.MeasureSpec.makeMeasureSpec((((recyclerView.getMeasuredWidth() - recyclerView.getPaddingLeft()) - recyclerView.getPaddingRight()) - i12) - i14, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            view.layout(i12, i13, view.getMeasuredWidth() + i14, view.getMeasuredHeight() + i11);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "128704425")) {
                iSurgeon3.surgeon$dispatch("128704425", new Object[]{this, Integer.valueOf(iF), viewHolderOnCreateViewHolder});
            } else {
                sparseArray.put(iF, viewHolderOnCreateViewHolder);
            }
        }
        if (z10 && viewHolderOnCreateViewHolder.itemView.getParent() == null && this.f5936a != null) {
            this.f5936a.addView(viewHolderOnCreateViewHolder.itemView, viewHolderOnCreateViewHolder.itemView.getLayoutParams());
        }
        return viewHolderOnCreateViewHolder;
    }

    public final boolean c(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-347772677")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-347772677", new Object[]{this, Integer.valueOf(i10)})).booleanValue();
        }
        e eVar = this.f5937b;
        return eVar != null && eVar.a(i10);
    }

    public final void d(RecyclerView.ViewHolder viewHolder, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1492756856")) {
            iSurgeon.surgeon$dispatch("-1492756856", new Object[]{this, Integer.valueOf(i10), viewHolder});
            return;
        }
        this.f5939d.remove(i10);
        if (viewHolder == null) {
            return;
        }
        int itemViewType = this.f5937b.getItemViewType(i10);
        SparseArray<List<RecyclerView.ViewHolder>> sparseArray = this.f5938c;
        List<RecyclerView.ViewHolder> linkedList = sparseArray.get(itemViewType);
        if (linkedList == null) {
            linkedList = new LinkedList<>();
            sparseArray.put(itemViewType, linkedList);
        }
        linkedList.add(viewHolder);
    }

    public final void e(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1061874739")) {
            iSurgeon.surgeon$dispatch("-1061874739", new Object[]{this, bVar});
        } else if (g0.b(bVar)) {
            this.f5937b = bVar;
        }
    }

    public final void f(StickyLayout stickyLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "375833477")) {
            iSurgeon.surgeon$dispatch("375833477", new Object[]{this, stickyLayout});
        } else {
            this.f5936a = stickyLayout;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int i10;
        int i11;
        int i12;
        int i13 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-476716396")) {
            iSurgeon.surgeon$dispatch("-476716396", new Object[]{this, rect, view, recyclerView, state});
            return;
        }
        rect.set(0, 0, 0, 0);
        if (recyclerView.getAdapter() == null || this.f5937b == null) {
            return;
        }
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-340144049")) {
            iSurgeon2.surgeon$dispatch("-340144049", new Object[]{this, recyclerView});
        } else {
            HashSet hashSet = this.f5940e;
            hashSet.clear();
            int childCount = recyclerView.getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                int childAdapterPosition2 = recyclerView.getChildAdapterPosition(recyclerView.getChildAt(i14));
                if (c(childAdapterPosition2) || (i14 == 0 && this.f5937b.j(childAdapterPosition2))) {
                    hashSet.add(Integer.valueOf(this.f5937b.f(childAdapterPosition2)));
                }
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1121417471")) {
                iSurgeon3.surgeon$dispatch("-1121417471", new Object[]{this});
            } else {
                ArrayList arrayList = new ArrayList(0);
                for (int i15 = 0; i15 < this.f5936a.getChildCount(); i15++) {
                    View childAt = this.f5936a.getChildAt(i15);
                    int iF = this.f5937b.f(((Integer) childAt.getTag(2131362111)).intValue());
                    if (!hashSet.contains(Integer.valueOf(iF))) {
                        d((RecyclerView.ViewHolder) childAt.getTag(2131362110), iF);
                        arrayList.add(childAt);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    this.f5936a.removeView((View) it.next());
                }
            }
        }
        if (c(childAdapterPosition)) {
            RecyclerView.ViewHolder viewHolderB = b(recyclerView, childAdapterPosition, true);
            ViewGroup.LayoutParams layoutParams = viewHolderB.itemView.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                i13 = marginLayoutParams.leftMargin;
                i11 = marginLayoutParams.topMargin;
                i12 = marginLayoutParams.rightMargin;
                i10 = marginLayoutParams.bottomMargin;
            } else {
                i10 = 0;
                i11 = 0;
                i12 = 0;
            }
            rect.set(i13, viewHolderB.itemView.getMeasuredHeight() - i11, i12, i10);
        }
    }

    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v2 */
    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        char c10;
        int iD;
        int iMax;
        int i10 = 7;
        char c11 = 4;
        int i11 = 2;
        char c12 = 0;
        ?? r10 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2049568144")) {
            iSurgeon.surgeon$dispatch("2049568144", new Object[]{this, canvas, recyclerView, state});
            return;
        }
        super.onDrawOver(canvas, recyclerView, state);
        if (this.f5937b == null) {
            return;
        }
        int childCount = recyclerView.getChildCount();
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter instanceof b) {
            int i12 = 0;
            while (i12 < childCount) {
                View childAt = recyclerView.getChildAt(i12);
                int childAdapterPosition = recyclerView.getChildAdapterPosition(childAt);
                if (c(childAdapterPosition)) {
                    c10 = 6;
                } else {
                    c10 = 6;
                    if (i12 != 0 || !this.f5937b.j(childAdapterPosition)) {
                    }
                    i12++;
                    i10 = 7;
                    c11 = 4;
                    i11 = 2;
                    r10 = 1;
                }
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2050479690")) {
                    Integer numValueOf = Integer.valueOf(childAdapterPosition);
                    Integer numValueOf2 = Integer.valueOf(i12);
                    Object[] objArr = new Object[i10];
                    objArr[c12] = this;
                    objArr[r10] = canvas;
                    objArr[i11] = recyclerView;
                    objArr[3] = childAt;
                    objArr[c11] = adapter;
                    objArr[5] = numValueOf;
                    objArr[c10] = numValueOf2;
                    iSurgeon2.surgeon$dispatch("-2050479690", objArr);
                } else {
                    View view = b(recyclerView, childAdapterPosition, r10).itemView;
                    canvas.save();
                    Rect rect = new Rect();
                    if (recyclerView.getLayoutManager() != null) {
                        recyclerView.getLayoutManager().calculateItemDecorationsForChild(childAt, rect);
                    }
                    int paddingLeft = recyclerView.getPaddingLeft() + rect.left;
                    int itemCount = adapter.getItemCount();
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "161061668")) {
                        Integer numValueOf3 = Integer.valueOf(itemCount);
                        Integer numValueOf4 = Integer.valueOf(childAdapterPosition);
                        Integer numValueOf5 = Integer.valueOf(i12);
                        Object[] objArr2 = new Object[i10];
                        objArr2[0] = this;
                        objArr2[1] = recyclerView;
                        objArr2[i11] = numValueOf3;
                        objArr2[3] = childAt;
                        objArr2[4] = view;
                        objArr2[5] = numValueOf4;
                        objArr2[c10] = numValueOf5;
                        iMax = ((Integer) iSurgeon3.surgeon$dispatch("161061668", objArr2)).intValue();
                    } else {
                        int height = view.getHeight();
                        int y10 = ((int) childAt.getY()) - height;
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "-555464163")) {
                            Integer numValueOf6 = Integer.valueOf(childAdapterPosition);
                            Object[] objArr3 = new Object[i11];
                            objArr3[0] = this;
                            objArr3[1] = numValueOf6;
                            iD = ((Integer) iSurgeon4.surgeon$dispatch("-555464163", objArr3)).intValue();
                        } else {
                            e eVar = this.f5937b;
                            iD = eVar == null ? 0 : eVar.d(childAdapterPosition);
                        }
                        if (i12 == 0) {
                            int childCount2 = recyclerView.getChildCount();
                            int iF = this.f5937b.f(childAdapterPosition);
                            int i13 = 1;
                            while (true) {
                                if (i13 < childCount2) {
                                    int childAdapterPosition2 = recyclerView.getChildAdapterPosition(recyclerView.getChildAt(i13));
                                    int i14 = height;
                                    if (childAdapterPosition2 == -1 || !this.f5937b.j(childAdapterPosition2) || iF == this.f5937b.f(childAdapterPosition2)) {
                                        i13++;
                                        height = i14;
                                    } else {
                                        iMax = ((int) recyclerView.getChildAt(i13).getY()) - (b(recyclerView, childAdapterPosition2, false).itemView.getHeight() + i14);
                                        if (iMax < 0) {
                                        }
                                    }
                                }
                                y10 = Math.max(iD, y10);
                                iMax = Math.max(iD, y10);
                            }
                        } else {
                            iMax = Math.max(iD, y10);
                        }
                    }
                    int measuredHeight = view.getMeasuredHeight() + iMax;
                    if (measuredHeight <= 0 || iMax >= recyclerView.getMeasuredHeight()) {
                        c12 = 0;
                    } else {
                        if (c(childAdapterPosition)) {
                            String strValueOf = String.valueOf(childAdapterPosition);
                            ArrayList arrayList = this.f5941f;
                            if (iMax == 0) {
                                if (!arrayList.contains(strValueOf)) {
                                    arrayList.add(strValueOf);
                                    this.f5937b.o(childAdapterPosition, true);
                                }
                            } else if (iMax > m4.a.j() && arrayList.contains(strValueOf)) {
                                arrayList.remove(strValueOf);
                                c12 = 0;
                                this.f5937b.o(childAdapterPosition, false);
                            }
                            c12 = 0;
                        } else {
                            c12 = 0;
                        }
                        canvas.translate(paddingLeft, iMax);
                        view.draw(canvas);
                        canvas.restore();
                        view.layout(paddingLeft, iMax, view.getMeasuredWidth() + paddingLeft, measuredHeight);
                    }
                }
                i12++;
                i10 = 7;
                c11 = 4;
                i11 = 2;
                r10 = 1;
            }
        }
    }
}
