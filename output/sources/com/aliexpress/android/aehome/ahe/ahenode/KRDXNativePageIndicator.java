package com.aliexpress.android.aehome.ahe.ahenode;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class KRDXNativePageIndicator extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f17671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f17672b;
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
        if (InstrumentAPI.support(iSurgeon, "714192705")) {
            iSurgeon.surgeon$dispatch("714192705", new Object[]{this});
            return;
        }
        setOrientation(0);
        setGravity(17);
        LayoutInflater.from(getContext()).inflate(2131558666, this);
        this.f17671a = (TextView) findViewById(2131363019);
        this.f17672b = (TextView) findViewById(2131366925);
    }

    public void setSelectedView(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "488185708")) {
            iSurgeon.surgeon$dispatch("488185708", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        if (this.currentIndex == i12) {
            return;
        }
        this.currentIndex = i12;
        this.f17672b.setText(this.pageCount + "");
        this.f17671a.setText((i12 + 1) + "");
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
