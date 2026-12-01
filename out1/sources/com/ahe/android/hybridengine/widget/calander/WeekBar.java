package com.ahe.android.hybridengine.widget.calander;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WeekBar extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f5708a;

    public WeekBar(Context context) {
        super(context);
        LayoutInflater.from(context).inflate(2131559038, (ViewGroup) this, true);
    }

    public void onDateSelected(@Nullable Calendar calendar, int i10, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-666733323")) {
            iSurgeon.surgeon$dispatch("-666733323", new Object[]{this, calendar, Integer.valueOf(i10), Boolean.valueOf(z10)});
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "595904516")) {
            iSurgeon.surgeon$dispatch("595904516", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else {
            d dVar = this.f5708a;
            super.onMeasure(i10, dVar != null ? View.MeasureSpec.makeMeasureSpec(dVar.v(), 1073741824) : View.MeasureSpec.makeMeasureSpec(b.c(40.0f, getContext()), 1073741824));
        }
    }

    public void onWeekStartChange(int i10) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1774008479")) {
            iSurgeon.surgeon$dispatch("1774008479", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        int i11 = 0;
        while (i11 < getChildCount()) {
            TextView textView = (TextView) getChildAt(i11);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-183310920")) {
                str = (String) iSurgeon2.surgeon$dispatch("-183310920", new Object[]{this, Integer.valueOf(i11), Integer.valueOf(i10)});
            } else {
                String[] stringArray = getContext().getResources().getStringArray(2130903065);
                if (i10 == 1) {
                    str = stringArray[i11];
                } else {
                    if (i10 == 2) {
                        str = stringArray[i11 == 6 ? 0 : i11 + 1];
                    } else {
                        str = stringArray[i11 != 0 ? i11 - 1 : 6];
                    }
                }
            }
            textView.setText(str);
            i11++;
        }
    }

    public void setTextColor(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2123031856")) {
            iSurgeon.surgeon$dispatch("2123031856", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            ((TextView) getChildAt(i11)).setTextColor(i10);
        }
    }

    public void setTextSize(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-396671824")) {
            iSurgeon.surgeon$dispatch("-396671824", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            ((TextView) getChildAt(i11)).setTextSize(0, i10);
        }
    }

    public void setup(d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "918015763")) {
            iSurgeon.surgeon$dispatch("918015763", new Object[]{this, dVar});
            return;
        }
        this.f5708a = dVar;
        setTextSize(dVar.A());
        setTextColor(dVar.z());
        setBackgroundColor(dVar.u());
        setPadding(dVar.c(), 0, dVar.d(), 0);
    }
}
