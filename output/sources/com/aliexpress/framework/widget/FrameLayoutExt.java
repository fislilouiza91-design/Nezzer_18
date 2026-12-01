package com.aliexpress.framework.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Parcelable;
import android.util.SparseArray;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class FrameLayoutExt extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public interface a {
    }

    public FrameLayoutExt(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "35464020")) {
            iSurgeon.surgeon$dispatch("35464020", new Object[]{this, canvas});
            return;
        }
        try {
            super.dispatchDraw(canvas);
        } catch (Error e12) {
            l.d("FrameLayoutExt", e12, new Object[0]);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-299706422")) {
            iSurgeon.surgeon$dispatch("-299706422", new Object[]{this, sparseArray});
        } else {
            super.dispatchRestoreInstanceState(sparseArray);
            com.aliexpress.common.util.l.c("FrameLayoutExt", "FrameLayoutExt.dispatchRestoreInstanceState");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2082884857")) {
            iSurgeon.surgeon$dispatch("2082884857", new Object[]{this, sparseArray});
        } else {
            super.dispatchSaveInstanceState(sparseArray);
            com.aliexpress.common.util.l.c("FrameLayoutExt", "FrameLayoutExt.dispatchSaveInstanceState");
        }
    }

    public void setViewListener(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2020398937")) {
            iSurgeon.surgeon$dispatch("2020398937", new Object[]{this, aVar});
        }
    }
}
