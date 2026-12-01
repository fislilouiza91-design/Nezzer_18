package com.aliexpress.module.home.kr.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.ability.result.ExecuteError;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.material.tabs.TabLayout;
import q40.b;
import x40.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class HomeTabLayout extends TabLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public HomeTabLayout(@NonNull Context context) {
        super(context);
    }

    @Override // com.google.android.material.tabs.TabLayout, android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-399663607")) {
            iSurgeon.surgeon$dispatch("-399663607", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        try {
            super.onMeasure(i12, i13);
        } catch (Throwable th2) {
            th2.printStackTrace();
            if (c.f72747a.i("catch_tab_layout_measure_crash", true)) {
                setMeasuredDimension(0, 0);
            }
            b.f66208a.a(ExecuteError.apiNotFound, "HomeTabLayoutMeasure", th2.getMessage());
        }
    }

    public HomeTabLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public HomeTabLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
    }
}
