package com.taobao.message.opensdk.component.panel.adapter;

import android.view.View;
import androidx.viewpager.widget.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ExpressionIndicatorAdapter extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private int mCount = 5;

    public int getCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1017452940") ? ((Integer) iSurgeon.surgeon$dispatch("-1017452940", new Object[]{this})).intValue() : this.mCount;
    }

    public boolean isViewFromObject(View view, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "476562640")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("476562640", new Object[]{this, view, obj})).booleanValue();
        }
        return view == obj;
    }

    public void setCount(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "72752406")) {
            iSurgeon.surgeon$dispatch("72752406", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.mCount = i;
        }
    }
}
