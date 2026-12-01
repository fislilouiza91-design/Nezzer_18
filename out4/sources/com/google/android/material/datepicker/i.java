package com.google.android.material.datepicker;

import android.graphics.Canvas;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.util.Pair;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i extends RecyclerView.ItemDecoration {
    public final Calendar a = b0.h(null);
    public final Calendar b = b0.h(null);
    public final /* synthetic */ MaterialCalendar c;

    public i(MaterialCalendar materialCalendar) {
        this.c = materialCalendar;
    }

    public final void onDraw(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        Object obj;
        if ((recyclerView.getAdapter() instanceof d0) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            d0 d0Var = (d0) recyclerView.getAdapter();
            GridLayoutManager layoutManager = recyclerView.getLayoutManager();
            MaterialCalendar materialCalendar = this.c;
            for (Pair<Long, Long> pair : materialCalendar.c.getSelectedRanges()) {
                Object obj2 = pair.a;
                if (obj2 != null && (obj = pair.b) != null) {
                    long jLongValue = ((Long) obj2).longValue();
                    Calendar calendar = this.a;
                    calendar.setTimeInMillis(jLongValue);
                    long jLongValue2 = ((Long) obj).longValue();
                    Calendar calendar2 = this.b;
                    calendar2.setTimeInMillis(jLongValue2);
                    int i = calendar.get(1) - d0Var.a.d.getStart().c;
                    int i2 = calendar2.get(1) - d0Var.a.d.getStart().c;
                    View viewFindViewByPosition = layoutManager.findViewByPosition(i);
                    View viewFindViewByPosition2 = layoutManager.findViewByPosition(i2);
                    int spanCount = i / layoutManager.getSpanCount();
                    int spanCount2 = i2 / layoutManager.getSpanCount();
                    int i3 = spanCount;
                    while (i3 <= spanCount2) {
                        View viewFindViewByPosition3 = layoutManager.findViewByPosition(layoutManager.getSpanCount() * i3);
                        if (viewFindViewByPosition3 != null) {
                            canvas.drawRect(i3 == spanCount ? (viewFindViewByPosition.getWidth() / 2) + viewFindViewByPosition.getLeft() : 0, viewFindViewByPosition3.getTop() + materialCalendar.g.d.a.top, i3 == spanCount2 ? (viewFindViewByPosition2.getWidth() / 2) + viewFindViewByPosition2.getLeft() : recyclerView.getWidth(), viewFindViewByPosition3.getBottom() - materialCalendar.g.d.a.bottom, materialCalendar.g.h);
                        }
                        i3++;
                    }
                }
            }
        }
    }
}
