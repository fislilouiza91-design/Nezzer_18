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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f48362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f48363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f48364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RelativeLayout f48365d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f48366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ImageView f48367f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ImageView f48368g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f48369h;

    public SingleLineItem(Context context) {
        this(context, null);
    }

    public TextView getLeftContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1876667758") ? (TextView) iSurgeon.surgeon$dispatch("1876667758", new Object[]{this}) : this.f48362a;
    }

    public boolean isCheck() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-629130854") ? ((Boolean) iSurgeon.surgeon$dispatch("-629130854", new Object[]{this})).booleanValue() : this.f48369h;
    }

    public void setCheck(boolean z12) {
        ImageView imageView = this.f48364c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1332377060")) {
            iSurgeon.surgeon$dispatch("1332377060", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        this.f48369h = z12;
        if (z12) {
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
            this.f48362a.setText(str);
        }
    }

    public void setRightArrowVisible(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-513807504")) {
            iSurgeon.surgeon$dispatch("-513807504", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f48368g.setVisibility(i12);
        }
    }

    public void setRightContainerVisible(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "622928760")) {
            iSurgeon.surgeon$dispatch("622928760", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f48365d.setVisibility(i12);
        }
    }

    public void setRightIconBackground(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1999522958")) {
            iSurgeon.surgeon$dispatch("1999522958", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f48366e.setBackgroundResource(i12);
        }
    }

    public void setRightIconVisible(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "562754222")) {
            iSurgeon.surgeon$dispatch("562754222", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f48366e.setVisibility(i12);
        }
    }

    public void setRightRecDotVisible(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2019007182")) {
            iSurgeon.surgeon$dispatch("2019007182", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f48367f.setVisibility(i12);
        }
    }

    public void setRightSwitchBtnVisible(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1480023279")) {
            iSurgeon.surgeon$dispatch("-1480023279", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f48364c.setVisibility(i12);
        }
    }

    public void setRightSwtichBtnBackground(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-761400383")) {
            iSurgeon.surgeon$dispatch("-761400383", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f48364c.setBackgroundResource(i12);
        }
    }

    public void setRightTextValue(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-725733868")) {
            iSurgeon.surgeon$dispatch("-725733868", new Object[]{this, str});
        } else {
            this.f48363b.setText(str);
        }
    }

    public void setRightTextViewVisible(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-909543275")) {
            iSurgeon.surgeon$dispatch("-909543275", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f48363b.setVisibility(i12);
        }
    }

    public SingleLineItem(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SingleLineItem(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2124593535")) {
            iSurgeon.surgeon$dispatch("-2124593535", new Object[]{this});
            return;
        }
        View viewInflate = LayoutInflater.from(context).inflate(2131558877, this);
        this.f48362a = (TextView) viewInflate.findViewById(2131364027);
        this.f48365d = (RelativeLayout) viewInflate.findViewById(2131364037);
        this.f48363b = (TextView) viewInflate.findViewById(2131364038);
        this.f48364c = (ImageView) viewInflate.findViewById(2131364041);
        this.f48366e = (ImageView) viewInflate.findViewById(2131364039);
        this.f48367f = (ImageView) viewInflate.findViewById(2131364040);
        this.f48368g = (ImageView) viewInflate.findViewById(2131364036);
    }
}
