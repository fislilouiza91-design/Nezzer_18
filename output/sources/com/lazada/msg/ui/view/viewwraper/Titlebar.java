package com.lazada.msg.ui.view.viewwraper;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.util.t;
import xp1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class Titlebar extends LinearLayout implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f48599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f48600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f48601c;

    public Titlebar(Context context) {
        this(context, null);
    }

    public void setBackActionDrawable(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1719498826")) {
            iSurgeon.surgeon$dispatch("-1719498826", new Object[]{this, drawable});
        } else {
            this.f48599a.setImageDrawable(drawable);
        }
    }

    @Override // xp1.a
    public void setBackActionListener(View.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-47315715")) {
            iSurgeon.surgeon$dispatch("-47315715", new Object[]{this, onClickListener});
        } else {
            this.f48599a.setOnClickListener(onClickListener);
        }
    }

    public void setBackActionVisible(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-359447316")) {
            iSurgeon.surgeon$dispatch("-359447316", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f48599a.setVisibility(z12 ? 0 : 8);
        }
    }

    @Override // xp1.a
    public void setRightActionValueAndListener(String str, View.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1851862686")) {
            iSurgeon.surgeon$dispatch("1851862686", new Object[]{this, str, onClickListener});
        }
    }

    @Override // xp1.a
    public void setTitle(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1431995375")) {
            iSurgeon.surgeon$dispatch("1431995375", new Object[]{this, str});
        } else {
            this.f48600b.setText(str);
        }
    }

    public void setTitleActionListener(View.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1316903330")) {
            iSurgeon.surgeon$dispatch("-1316903330", new Object[]{this, onClickListener});
        } else {
            this.f48600b.setOnClickListener(onClickListener);
        }
    }

    public void setTitleTextColor(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-407938252")) {
            iSurgeon.surgeon$dispatch("-407938252", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f48600b.setTextColor(this.f48601c.getResources().getColor(i12));
        }
    }

    @Override // xp1.a
    public void useImmersivePadding() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1403397806")) {
            iSurgeon.surgeon$dispatch("-1403397806", new Object[]{this});
        } else {
            setPadding(getPaddingLeft(), t.c(this.f48601c), getPaddingRight(), getPaddingBottom());
        }
    }

    public Titlebar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public Titlebar(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f48601c = context;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-891547070")) {
            iSurgeon.surgeon$dispatch("-891547070", new Object[]{this, context});
            return;
        }
        LayoutInflater.from(context).inflate(2131560121, this);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.f48599a = (ImageView) findViewById(2131366852);
        this.f48600b = (TextView) findViewById(2131366861);
    }
}
