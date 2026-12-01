package com.lazada.msg.ui.fragment;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.util.t;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o implements View.OnLayoutChangeListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final androidx.collection.a<View, Integer> a = new androidx.collection.a<>();
    public int b = 0;
    public View c;

    public final void a(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1367549393")) {
            iSurgeon.surgeon$dispatch("-1367549393", new Object[]{this, view});
            return;
        }
        androidx.collection.a<View, Integer> aVar = this.a;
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
        View view = this.c;
        if (view == null) {
            return;
        }
        int iA = t.a(view.getContext()) + this.b;
        ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams.topMargin == iA) {
                return;
            }
            marginLayoutParams.topMargin = iA;
            if (this.c.getVisibility() != 8) {
                this.c.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public final void c(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1668890593")) {
            iSurgeon.surgeon$dispatch("-1668890593", new Object[]{this, view});
        } else {
            this.c = view;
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
        this.a.remove(view);
        e();
    }

    public final void e() {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "600902591")) {
            iSurgeon.surgeon$dispatch("600902591", new Object[]{this});
            return;
        }
        int iIntValue = 0;
        while (true) {
            androidx.collection.a<View, Integer> aVar = this.a;
            if (i >= aVar.size()) {
                break;
            }
            Integer num = (Integer) aVar.valueAt(i);
            if (num != null && num.intValue() > iIntValue) {
                iIntValue = num.intValue();
            }
            i++;
        }
        if (iIntValue != this.b) {
            this.b = iIntValue;
            b();
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "137535718")) {
            iSurgeon.surgeon$dispatch("137535718", new Object[]{this, view, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8)});
            return;
        }
        androidx.collection.a<View, Integer> aVar = this.a;
        int iIndexOfKey = aVar.indexOfKey(view);
        if (iIndexOfKey < 0) {
            return;
        }
        if (view.getVisibility() == 8) {
            i4 = 0;
        }
        Integer num = (Integer) aVar.valueAt(iIndexOfKey);
        if (num == null || num.intValue() != i4) {
            aVar.setValueAt(iIndexOfKey, Integer.valueOf(i4));
            e();
        }
    }
}
