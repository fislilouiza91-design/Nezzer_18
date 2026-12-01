package com.lazada.msg.ui.fragment;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.util.t;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o implements View.OnLayoutChangeListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.collection.a<View, Integer> f48113a = new androidx.collection.a<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f48114b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f48115c;

    public final void a(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1367549393")) {
            iSurgeon.surgeon$dispatch("-1367549393", new Object[]{this, view});
            return;
        }
        androidx.collection.a<View, Integer> aVar = this.f48113a;
        if (aVar.containsKey(view)) {
            return;
        }
        view.addOnLayoutChangeListener(this);
        aVar.put(view, 0);
        e();
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-449733408")) {
            iSurgeon.surgeon$dispatch("-449733408", new Object[]{this});
            return;
        }
        View view = this.f48115c;
        if (view == null) {
            return;
        }
        int iA = t.a(view.getContext()) + this.f48114b;
        ViewGroup.LayoutParams layoutParams = this.f48115c.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams.topMargin == iA) {
                return;
            }
            marginLayoutParams.topMargin = iA;
            if (this.f48115c.getVisibility() != 8) {
                this.f48115c.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public final void c(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1668890593")) {
            iSurgeon.surgeon$dispatch("-1668890593", new Object[]{this, view});
        } else {
            this.f48115c = view;
            b();
        }
    }

    public final void d(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "822532872")) {
            iSurgeon.surgeon$dispatch("822532872", new Object[]{this, view});
            return;
        }
        view.removeOnLayoutChangeListener(this);
        this.f48113a.remove(view);
        e();
    }

    public final void e() {
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "600902591")) {
            iSurgeon.surgeon$dispatch("600902591", new Object[]{this});
            return;
        }
        int iIntValue = 0;
        while (true) {
            androidx.collection.a<View, Integer> aVar = this.f48113a;
            if (i12 >= aVar.size()) {
                break;
            }
            Integer numValueAt = aVar.valueAt(i12);
            if (numValueAt != null && numValueAt.intValue() > iIntValue) {
                iIntValue = numValueAt.intValue();
            }
            i12++;
        }
        if (iIntValue != this.f48114b) {
            this.f48114b = iIntValue;
            b();
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "137535718")) {
            iSurgeon.surgeon$dispatch("137535718", new Object[]{this, view, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19)});
            return;
        }
        androidx.collection.a<View, Integer> aVar = this.f48113a;
        int iIndexOfKey = aVar.indexOfKey(view);
        if (iIndexOfKey < 0) {
            return;
        }
        if (view.getVisibility() == 8) {
            i15 = 0;
        }
        Integer numValueAt = aVar.valueAt(iIndexOfKey);
        if (numValueAt == null || numValueAt.intValue() != i15) {
            aVar.setValueAt(iIndexOfKey, Integer.valueOf(i15));
            e();
        }
    }
}
