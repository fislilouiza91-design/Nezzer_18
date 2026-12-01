package com.aliexpress.sky.user.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.widgets.verifyPhoneNumWidget.ScrollSnsContainerLayout;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SkySnsContainerLayout extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final ScrollSnsContainerLayout a;

    public SkySnsContainerLayout(Context context) {
        this(context, null);
    }

    public void addSnsViews(List<View> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-271471122")) {
            iSurgeon.surgeon$dispatch("-271471122", new Object[]{this, list});
        } else {
            this.a.addSnsViews(list);
        }
    }

    public void removeAllSnsViews() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1625787489")) {
            iSurgeon.surgeon$dispatch("1625787489", new Object[]{this});
        } else {
            this.a.removeAllViews();
        }
    }

    public void withDecorationTop(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1827985793")) {
            iSurgeon.surgeon$dispatch("-1827985793", new Object[]{this, Boolean.valueOf(z)});
        } else {
            findViewById(2131367784).setVisibility(z ? 0 : 8);
        }
    }

    public SkySnsContainerLayout(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SkySnsContainerLayout(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(2131560809, this);
        this.a = (ScrollSnsContainerLayout) findViewById(2131366215);
    }
}
