package com.lazada.msg.ui.view.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SingleLineItem extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final TextView a;
    public final TextView b;
    public final ImageView c;
    public final RelativeLayout d;
    public final ImageView e;
    public final ImageView f;
    public final ImageView g;
    public boolean h;

    public SingleLineItem(Context context) {
        this(context, null);
    }

    public TextView getLeftContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1876667758") ? (TextView) iSurgeon.surgeon$dispatch("1876667758", new Object[]{this}) : this.a;
    }

    public boolean isCheck() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-629130854") ? ((Boolean) iSurgeon.surgeon$dispatch("-629130854", new Object[]{this})).booleanValue() : this.h;
    }

    public void setCheck(boolean z) {
        ImageView imageView = this.c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1332377060")) {
            iSurgeon.surgeon$dispatch("1332377060", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        this.h = z;
        if (z) {
            imageView.setBackgroundResource(2131232599);
        } else {
            imageView.setBackgroundResource(2131232598);
        }
    }

    public void setLeftTextValue(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1704529381")) {
            iSurgeon.surgeon$dispatch("1704529381", new Object[]{this, str});
        } else {
            this.a.setText(str);
        }
    }

    public void setRightArrowVisible(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-513807504")) {
            iSurgeon.surgeon$dispatch("-513807504", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.g.setVisibility(i);
        }
    }

    public void setRightContainerVisible(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "622928760")) {
            iSurgeon.surgeon$dispatch("622928760", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.d.setVisibility(i);
        }
    }

    public void setRightIconBackground(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1999522958")) {
            iSurgeon.surgeon$dispatch("1999522958", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.e.setBackgroundResource(i);
        }
    }

    public void setRightIconVisible(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "562754222")) {
            iSurgeon.surgeon$dispatch("562754222", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.e.setVisibility(i);
        }
    }

    public void setRightRecDotVisible(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2019007182")) {
            iSurgeon.surgeon$dispatch("2019007182", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.f.setVisibility(i);
        }
    }

    public void setRightSwitchBtnVisible(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1480023279")) {
            iSurgeon.surgeon$dispatch("-1480023279", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.c.setVisibility(i);
        }
    }

    public void setRightSwtichBtnBackground(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-761400383")) {
            iSurgeon.surgeon$dispatch("-761400383", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.c.setBackgroundResource(i);
        }
    }

    public void setRightTextValue(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-725733868")) {
            iSurgeon.surgeon$dispatch("-725733868", new Object[]{this, str});
        } else {
            this.b.setText(str);
        }
    }

    public void setRightTextViewVisible(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-909543275")) {
            iSurgeon.surgeon$dispatch("-909543275", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.b.setVisibility(i);
        }
    }

    public SingleLineItem(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SingleLineItem(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2124593535")) {
            iSurgeon.surgeon$dispatch("-2124593535", new Object[]{this});
            return;
        }
        View viewInflate = LayoutInflater.from(context).inflate(2131558877, this);
        this.a = (TextView) viewInflate.findViewById(2131364027);
        this.d = (RelativeLayout) viewInflate.findViewById(2131364037);
        this.b = (TextView) viewInflate.findViewById(2131364038);
        this.c = (ImageView) viewInflate.findViewById(2131364041);
        this.e = (ImageView) viewInflate.findViewById(2131364039);
        this.f = (ImageView) viewInflate.findViewById(2131364040);
        this.g = (ImageView) viewInflate.findViewById(2131364036);
    }
}
