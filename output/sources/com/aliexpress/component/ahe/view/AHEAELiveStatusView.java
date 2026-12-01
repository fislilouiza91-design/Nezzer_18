package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAELiveStatusView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public AHEAELiveStatusView(Context context) {
        super(context);
        a();
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1347840632")) {
            iSurgeon.surgeon$dispatch("-1347840632", new Object[]{this});
            return;
        }
        LayoutInflater.from(getContext()).inflate(2131558663, this);
        TextView textView = (TextView) findViewById(2131367553);
        Drawable drawable = getContext().getResources().getDrawable(2131234343);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        textView.setCompoundDrawables(drawable, null, null, null);
        ((AnimationDrawable) textView.getCompoundDrawables()[0]).start();
    }

    public AHEAELiveStatusView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public AHEAELiveStatusView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        a();
    }
}
