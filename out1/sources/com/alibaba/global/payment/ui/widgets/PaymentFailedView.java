package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class PaymentFailedView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f12119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f12120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f12121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f12122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View.OnClickListener f12123e;

    public PaymentFailedView(Context context) {
        this(context, null);
    }

    public void hideErrorIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1272520202")) {
            iSurgeon.surgeon$dispatch("1272520202", new Object[]{this});
        } else {
            this.f12119a.setVisibility(8);
        }
    }

    public void setButtonClickListener(View.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1216922528")) {
            iSurgeon.surgeon$dispatch("1216922528", new Object[]{this, onClickListener});
        } else {
            this.f12123e = onClickListener;
        }
    }

    public void setButtonText(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-253911918")) {
            iSurgeon.surgeon$dispatch("-253911918", new Object[]{this, str});
        } else {
            this.f12122d.setText(str);
        }
    }

    public void setContentText(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1581057529")) {
            iSurgeon.surgeon$dispatch("-1581057529", new Object[]{this, str});
        } else {
            this.f12121c.setText(str);
        }
    }

    public void setIcon(@DrawableRes int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1393913419")) {
            iSurgeon.surgeon$dispatch("-1393913419", new Object[]{this, Integer.valueOf(i10)});
        } else if (i10 != 0) {
            this.f12119a.setImageResource(i10);
        }
    }

    public void setTitleText(String str) {
        TextView textView = this.f12120b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "943923336")) {
            iSurgeon.surgeon$dispatch("943923336", new Object[]{this, str});
        } else if (TextUtils.isEmpty(str)) {
            textView.setText(2131890093);
        } else {
            textView.setText(str);
        }
    }

    public void showErrorIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "486562629")) {
            iSurgeon.surgeon$dispatch("486562629", new Object[]{this});
        } else {
            this.f12119a.setVisibility(0);
        }
    }

    public PaymentFailedView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PaymentFailedView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-189458575")) {
            iSurgeon.surgeon$dispatch("-189458575", new Object[]{this});
            return;
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(2131560357, (ViewGroup) null);
        this.f12119a = (ImageView) viewInflate.findViewById(2131363264);
        this.f12120b = (TextView) viewInflate.findViewById(2131368062);
        this.f12121c = (TextView) viewInflate.findViewById(2131367211);
        this.f12122d = (TextView) viewInflate.findViewById(2131367216);
        this.f12120b.setText(2131890093);
        this.f12122d.setText(2131890135);
        this.f12122d.setOnClickListener(new v0(this));
        addView(viewInflate);
    }
}
