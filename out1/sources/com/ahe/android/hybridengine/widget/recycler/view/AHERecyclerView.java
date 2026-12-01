package com.ahe.android.hybridengine.widget.recycler.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import b5.a;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.widget.AHERecyclerLayout;
import com.ahe.android.hybridengine.widget.recycler.h;
import com.ahe.jscore.sdk.module.AHEJSConstants;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import l6.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHERecyclerView extends RecyclerView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    c exposeHelper;

    public AHERecyclerView(Context context) {
        super(context);
    }

    public c getExposeHelper() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1547606223") ? (c) iSurgeon.surgeon$dispatch("1547606223", new Object[]{this}) : this.exposeHelper;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-664491420")) {
            iSurgeon.surgeon$dispatch("-664491420", new Object[]{this});
            return;
        }
        super.onAttachedToWindow();
        if (this.exposeHelper != null) {
            a.b("AHERecyclerView", "exposeHelper.attach();");
            this.exposeHelper.b();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "464320647")) {
            iSurgeon.surgeon$dispatch("464320647", new Object[]{this});
            return;
        }
        super.onDetachedFromWindow();
        if (this.exposeHelper != null) {
            a.b("AHERecyclerView", "exposeHelper.detach();");
            this.exposeHelper.c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        AHERecyclerLayout aHERecyclerLayoutX;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2025890741")) {
            iSurgeon.surgeon$dispatch("-2025890741", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        try {
            super.onLayout(z10, i10, i11, i12, i13);
            c cVar = this.exposeHelper;
            if (cVar != null) {
                cVar.d();
            }
        } catch (Throwable th2) {
            try {
                String strM = "AEHybridX";
                String userId = "null";
                if ((getAdapter() instanceof h) && (aHERecyclerLayoutX = ((h) getAdapter()).x()) != null && aHERecyclerLayoutX.getAHERuntimeContext() != null) {
                    strM = aHERecyclerLayoutX.getAHERuntimeContext().m();
                    userId = aHERecyclerLayoutX.getUserId();
                }
                com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h(strM);
                com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a(AHEJSConstants.MODULE_NATIVE, "native_crash", 210014);
                aVar.f5163e = "userId： " + userId + " stack： " + n4.a.a(th2);
                hVar.f5156c.add(aVar);
                AHEAppMonitor.h(hVar);
            } catch (Throwable unused) {
            }
        }
    }

    public void setExposeHelper(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-311052211")) {
            iSurgeon.surgeon$dispatch("-311052211", new Object[]{this, cVar});
        } else {
            this.exposeHelper = cVar;
        }
    }

    public AHERecyclerView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AHERecyclerView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
