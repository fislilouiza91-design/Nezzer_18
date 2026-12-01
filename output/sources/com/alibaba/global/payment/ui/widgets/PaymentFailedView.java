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
    public final ImageView f14236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f14237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f14238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f14239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View.OnClickListener f14240e;

    public PaymentFailedView(Context context) {
        this(context, null);
    }

    public void hideErrorIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1272520202")) {
            iSurgeon.surgeon$dispatch("1272520202", new Object[]{this});
        } else {
            this.f14236a.setVisibility(8);
        }
    }

    public void setButtonClickListener(View.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1216922528")) {
            iSurgeon.surgeon$dispatch("1216922528", new Object[]{this, onClickListener});
        } else {
            this.f14240e = onClickListener;
        }
    }

    public void setButtonText(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-253911918")) {
            iSurgeon.surgeon$dispatch("-253911918", new Object[]{this, str});
        } else {
            this.f14239d.setText(str);
        }
    }

    public void setContentText(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1581057529")) {
            iSurgeon.surgeon$dispatch("-1581057529", new Object[]{this, str});
        } else {
            this.f14238c.setText(str);
        }
    }

    public void setIcon(@DrawableRes int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1393913419")) {
            iSurgeon.surgeon$dispatch("-1393913419", new Object[]{this, Integer.valueOf(i12)});
        } else if (i12 != 0) {
            this.f14236a.setImageResource(i12);
        }
    }

    public void setTitleText(String str) {
        TextView textView = this.f14237b;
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
            this.f14236a.setVisibility(0);
        }
    }

    public PaymentFailedView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PaymentFailedView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-189458575")) {
            iSurgeon.surgeon$dispatch("-189458575", new Object[]{this});
            return;
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(2131560357, (ViewGroup) null);
        this.f14236a = (ImageView) viewInflate.findViewById(2131363264);
        this.f14237b = (TextView) viewInflate.findViewById(2131368062);
        this.f14238c = (TextView) viewInflate.findViewById(2131367211);
        this.f14239d = (TextView) viewInflate.findViewById(2131367216);
        this.f14237b.setText(2131890093);
        this.f14239d.setText(2131890135);
        this.f14239d.setOnClickListener(new v0(this));
        addView(viewInflate);
    }
}
