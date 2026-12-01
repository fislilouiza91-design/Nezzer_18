package com.aliexpress.android.aeaicart.ui.recommend;

import android.view.View;
import androidx.collection.i;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final RecyclerView a;

    @NotNull
    public final i<Boolean> b = new i<>();

    public b(@NotNull RecyclerView recyclerView) {
        this.a = recyclerView;
    }

    @NotNull
    public final List<Integer> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-766526331")) {
            return (List) iSurgeon.surgeon$dispatch("-766526331", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        i<Boolean> iVar = this.b;
        int iJ = iVar.j();
        for (int i = 0; i < iJ; i++) {
            int iF = iVar.f(i);
            Boolean bool = (Boolean) iVar.k(i);
            kotlin.jvm.internal.i.e(bool, "isExposure");
            if (bool.booleanValue()) {
                arrayList.add(Integer.valueOf(iF));
            }
        }
        return arrayList;
    }

    public final void b(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1032399351")) {
            iSurgeon.surgeon$dispatch("-1032399351", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        RecyclerView.LayoutManager layoutManager = this.a.getLayoutManager();
        if (layoutManager == null) {
            return;
        }
        i<Boolean> iVar = this.b;
        iVar.b();
        int childCount = layoutManager.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = layoutManager.getChildAt(i3);
            if (childAt != null) {
                int position = layoutManager.getPosition(childAt);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                if ((i > bottom || bottom > i2) && (i > top || top > i2)) {
                    iVar.g(position, Boolean.FALSE);
                } else {
                    iVar.g(position, Boolean.TRUE);
                }
            }
        }
    }
}
