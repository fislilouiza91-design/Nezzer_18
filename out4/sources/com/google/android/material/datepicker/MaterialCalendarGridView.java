package com.google.android.material.datepicker;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Adapter;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.annotation.NonNull;
import androidx.core.util.Pair;
import androidx.core.view.ViewCompat;
import java.util.Calendar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class MaterialCalendarGridView extends GridView {
    public final Calendar a;
    public final boolean b;

    public class a extends androidx.core.view.a {
        public final void onInitializeAccessibilityNodeInfo(View view, @NonNull v1.w wVar) {
            super.onInitializeAccessibilityNodeInfo(view, wVar);
            wVar.l((v1.w.c) null);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @NonNull
    public final r a() {
        return (r) super.getAdapter();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    @NonNull
    public final Adapter getAdapter() {
        return (r) super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((r) super.getAdapter()).notifyDataSetChanged();
    }

    @Override // android.view.View
    public final void onDraw(@NonNull Canvas canvas) {
        int iH;
        int width;
        int iH2;
        int width2;
        int width3;
        int i;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        r rVar = (r) super.getAdapter();
        DateSelector<?> dateSelector = rVar.b;
        b bVar = rVar.d;
        Month month = rVar.a;
        Long item = rVar.getItem(month.h());
        Long item2 = rVar.getItem(rVar.b());
        for (Pair<Long, Long> pair : dateSelector.getSelectedRanges()) {
            Object obj = pair.a;
            if (obj != null) {
                Object obj2 = pair.b;
                if (obj2 != null) {
                    Long l = (Long) obj;
                    long jLongValue = l.longValue();
                    Long l2 = (Long) obj2;
                    long jLongValue2 = l2.longValue();
                    if (item == null || item2 == null || l.longValue() > item2.longValue() || l2.longValue() < item.longValue()) {
                        materialCalendarGridView = this;
                        rVar = rVar;
                    } else {
                        boolean zD = com.google.android.material.internal.s.d(materialCalendarGridView);
                        long jLongValue3 = item.longValue();
                        int i2 = month.d;
                        Calendar calendar = materialCalendarGridView.a;
                        if (jLongValue < jLongValue3) {
                            iH = month.h();
                            width = iH % i2 == 0 ? 0 : !zD ? materialCalendarGridView.getChildAt(iH - 1).getRight() : materialCalendarGridView.getChildAt(iH - 1).getLeft();
                        } else {
                            calendar.setTimeInMillis(jLongValue);
                            iH = month.h() + (calendar.get(5) - 1);
                            View childAt = materialCalendarGridView.getChildAt(iH);
                            width = (childAt.getWidth() / 2) + childAt.getLeft();
                        }
                        if (jLongValue2 > item2.longValue()) {
                            iH2 = Math.min(rVar.b(), materialCalendarGridView.getChildCount() - 1);
                            width2 = (iH2 + 1) % i2 == 0 ? materialCalendarGridView.getWidth() : !zD ? materialCalendarGridView.getChildAt(iH2).getRight() : materialCalendarGridView.getChildAt(iH2).getLeft();
                        } else {
                            calendar.setTimeInMillis(jLongValue2);
                            iH2 = month.h() + (calendar.get(5) - 1);
                            View childAt2 = materialCalendarGridView.getChildAt(iH2);
                            width2 = (childAt2.getWidth() / 2) + childAt2.getLeft();
                        }
                        int itemId = (int) rVar.getItemId(iH);
                        int itemId2 = (int) rVar.getItemId(iH2);
                        while (itemId <= itemId2) {
                            int numColumns = materialCalendarGridView.getNumColumns() * itemId;
                            int numColumns2 = (materialCalendarGridView.getNumColumns() + numColumns) - 1;
                            View childAt3 = materialCalendarGridView.getChildAt(numColumns);
                            int top = childAt3.getTop() + bVar.a.a.top;
                            r rVar2 = rVar;
                            int bottom = childAt3.getBottom() - bVar.a.a.bottom;
                            if (zD) {
                                int i3 = iH2 > numColumns2 ? 0 : width2;
                                width3 = numColumns > iH ? getWidth() : width;
                                i = i3;
                            } else {
                                i = numColumns > iH ? 0 : width;
                                width3 = iH2 > numColumns2 ? getWidth() : width2;
                            }
                            canvas.drawRect(i, top, width3, bottom, bVar.h);
                            itemId++;
                            materialCalendarGridView = this;
                            rVar = rVar2;
                        }
                    }
                }
            }
            materialCalendarGridView = this;
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        if (!z) {
            super.onFocusChanged(false, i, rect);
            return;
        }
        if (i == 33) {
            setSelection(((r) super.getAdapter()).b());
        } else if (i == 130) {
            setSelection(((r) super.getAdapter()).a.h());
        } else {
            super.onFocusChanged(true, i, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!super.onKeyDown(i, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= ((r) super.getAdapter()).a.h()) {
            return true;
        }
        if (19 != i) {
            return false;
        }
        setSelection(((r) super.getAdapter()).a.h());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.b) {
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final void setSelection(int i) {
        if (i < ((r) super.getAdapter()).a.h()) {
            super.setSelection(((r) super.getAdapter()).a.h());
        } else {
            super.setSelection(i);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = b0.h(null);
        if (MaterialDatePicker.F2(R.attr.windowFullscreen, getContext())) {
            setNextFocusLeftId(2131362598);
            setNextFocusRightId(2131362897);
        }
        this.b = MaterialDatePicker.F2(2130969972, getContext());
        ViewCompat.p(this, new a());
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    @NonNull
    public final ListAdapter getAdapter() {
        return (r) super.getAdapter();
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof r)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), r.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter);
    }
}
