package com.aliexpress.android.aehome.widget.ahenode;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class KRDXNativePageIndicator extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public TextView a;
    public TextView b;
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
        this.a = (TextView) findViewById(2131363019);
        this.b = (TextView) findViewById(2131366925);
    }

    public void setSelectedView(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "488185708")) {
            iSurgeon.surgeon$dispatch("488185708", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        if (this.currentIndex == i) {
            return;
        }
        this.currentIndex = i;
        this.b.setText(this.pageCount + InitSecurityBridge.BLANK_STRING);
        this.a.setText((i + 1) + InitSecurityBridge.BLANK_STRING);
    }

    public KRDXNativePageIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.currentIndex = -1;
        this.pageCount = 0;
        a();
    }

    public KRDXNativePageIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.currentIndex = -1;
        this.pageCount = 0;
        a();
    }
}
