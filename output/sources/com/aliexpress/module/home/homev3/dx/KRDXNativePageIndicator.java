package com.aliexpress.module.home.homev3.dx;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class KRDXNativePageIndicator extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f31344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f31345b;
    public int currentIndex;
    public int pageCount;

    public KRDXNativePageIndicator(Context context) {
        super(context);
        this.currentIndex = -1;
        this.pageCount = 0;
        a();
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1426740746")) {
            iSurgeon.surgeon$dispatch("1426740746", new Object[]{this});
            return;
        }
        setOrientation(0);
        setGravity(17);
        LayoutInflater.from(getContext()).inflate(2131559141, this);
        this.f31344a = (TextView) findViewById(2131363019);
        this.f31345b = (TextView) findViewById(2131366925);
    }

    public void setSelectedView(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1987369141")) {
            iSurgeon.surgeon$dispatch("1987369141", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        if (this.currentIndex == i12) {
            return;
        }
        this.currentIndex = i12;
        this.f31345b.setText(this.pageCount + "");
        this.f31344a.setText((i12 + 1) + "");
    }

    public KRDXNativePageIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.currentIndex = -1;
        this.pageCount = 0;
        a();
    }

    public KRDXNativePageIndicator(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.currentIndex = -1;
        this.pageCount = 0;
        a();
    }
}
