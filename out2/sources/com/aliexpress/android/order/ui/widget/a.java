package com.aliexpress.android.order.ui.widget;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public final void a(@NotNull View view, @NotNull ArrayList arrayList, int i, int i2, int i3) {
        int paddingEnd;
        ArrayList arrayList2;
        int measuredWidth;
        int i4 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "440408064")) {
            iSurgeon.surgeon$dispatch("440408064", new Object[]{this, view, arrayList, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            return;
        }
        kotlin.jvm.internal.i.f(view, "container");
        ArrayList<TextView> arrayList3 = new ArrayList();
        for (Object obj : arrayList) {
            if (((TextView) obj).getVisibility() == 0) {
                arrayList3.add(obj);
            }
        }
        if (arrayList3.isEmpty()) {
            return;
        }
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            ((TextView) it.next()).setMaxWidth(Integer.MAX_VALUE);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1352806106")) {
            paddingEnd = ((Integer) iSurgeon2.surgeon$dispatch("-1352806106", new Object[]{this, view})).intValue();
        } else {
            int width = (view.getWidth() - view.getPaddingStart()) - view.getPaddingEnd();
            if (width > 0) {
                paddingEnd = width;
            } else {
                Object parent = view.getParent();
                View view2 = parent instanceof View ? (View) parent : null;
                paddingEnd = view.getResources().getDisplayMetrics().widthPixels - (view2 != null ? view2.getPaddingEnd() + view2.getPaddingStart() : 0);
            }
        }
        int size = (paddingEnd - i2) - ((arrayList3.size() - 1) * i);
        if (size > 0) {
            arrayList2 = new ArrayList(kotlin.collections.s.m(arrayList3));
            for (TextView textView : arrayList3) {
                a aVar = a;
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1978986705")) {
                    measuredWidth = ((Integer) iSurgeon3.surgeon$dispatch("1978986705", new Object[]{aVar, textView, Integer.valueOf(size)})).intValue();
                } else {
                    textView.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), aVar.c());
                    measuredWidth = textView.getMeasuredWidth();
                }
                arrayList2.add(Integer.valueOf(measuredWidth));
            }
        } else {
            arrayList2 = EmptyList.INSTANCE;
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        Iterator it2 = arrayList2.iterator();
        int iIntValue = 0;
        while (it2.hasNext()) {
            iIntValue += ((Number) it2.next()).intValue();
        }
        if (iIntValue <= size) {
            return;
        }
        for (Object obj2 : arrayList3) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                kotlin.collections.r.l();
                throw null;
            }
            TextView textView2 = (TextView) obj2;
            int size2 = size - (((arrayList3.size() - 1) - i4) * i3);
            if (size2 < i3) {
                size2 = i3;
            }
            int iMin = Math.min(((Number) arrayList2.get(i4)).intValue(), size2);
            textView2.setMaxWidth(iMin);
            size -= iMin;
            i4 = i5;
        }
    }

    public final int b(int i, @Nullable View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "784988164")) {
            return ((Integer) iSurgeon.surgeon$dispatch("784988164", new Object[]{this, view, Integer.valueOf(i)})).intValue();
        }
        if (view != null) {
            if (view.getVisibility() != 0) {
                view = null;
            }
            if (view != null) {
                view.measure(c(), c());
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                return view.getMeasuredWidth() + (marginLayoutParams != null ? marginLayoutParams.getMarginStart() : 0) + (marginLayoutParams != null ? marginLayoutParams.getMarginEnd() : 0) + i;
            }
        }
        return 0;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-337551345") ? ((Integer) iSurgeon.surgeon$dispatch("-337551345", new Object[]{this})).intValue() : View.MeasureSpec.makeMeasureSpec(0, 0);
    }
}
