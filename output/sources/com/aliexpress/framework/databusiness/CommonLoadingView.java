package com.aliexpress.framework.databusiness;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;
import dh0.u;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class CommonLoadingView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String TAG = "CommonLoadingView";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f27529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public DIALOG_STATE f27530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f27531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ViewGroup f27532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f27533e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f27534f;

    public enum DIALOG_STATE {
        NETWORK_NORMAL,
        NETWORK_ERROR
    }

    public CommonLoadingView(Context context) {
        super(context);
        this.f27533e = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1651683259")) {
            iSurgeon.surgeon$dispatch("-1651683259", new Object[]{this, context});
            return;
        }
        setDescendantFocusability(393216);
        LayoutInflater layoutInflater = (LayoutInflater) getContext().getSystemService("layout_inflater");
        this.f27529a = layoutInflater.inflate(2131559742, (ViewGroup) this, false);
        this.f27534f = layoutInflater.inflate(2131559741, (ViewGroup) this, false);
        this.f27531c = (TextView) this.f27529a.findViewById(2131367559);
        switchTo(DIALOG_STATE.NETWORK_NORMAL);
    }

    public void dismiss(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "147852460")) {
            iSurgeon.surgeon$dispatch("147852460", new Object[]{this, viewGroup});
            return;
        }
        if (this.f27533e) {
            this.f27533e = false;
            if (viewGroup == null) {
                return;
            }
            if (getParent() == viewGroup) {
                viewGroup.removeView(this);
            }
            if (this.f27532d != null) {
                this.f27532d = null;
            }
        }
    }

    public boolean isShowing() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "325308576") ? ((Boolean) iSurgeon.surgeon$dispatch("325308576", new Object[]{this})).booleanValue() : this.f27533e;
    }

    public void setReloadClickListener(View.OnClickListener onClickListener) {
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-982421593")) {
            iSurgeon.surgeon$dispatch("-982421593", new Object[]{this, onClickListener});
        } else {
            if (onClickListener == null || (view = this.f27529a) == null) {
                return;
            }
            view.findViewById(2131362506).setOnClickListener(onClickListener);
        }
    }

    public void showInParent(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1773633178")) {
            iSurgeon.surgeon$dispatch("-1773633178", new Object[]{this, viewGroup});
            return;
        }
        if (viewGroup == null) {
            return;
        }
        this.f27532d = viewGroup;
        if (this.f27533e) {
            return;
        }
        this.f27533e = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        setVisibility(0);
        if (viewGroup instanceof LinearLayout) {
            viewGroup.addView(this, 0, layoutParams);
        } else if (viewGroup instanceof RelativeLayout) {
            ((RelativeLayout) viewGroup).addView(this, layoutParams);
        } else {
            viewGroup.addView(this, layoutParams);
        }
    }

    public void switchTo(DIALOG_STATE dialog_state, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "92786800")) {
            iSurgeon.surgeon$dispatch("92786800", new Object[]{this, dialog_state, str});
            return;
        }
        if (x.f(str)) {
            this.f27531c.setText(str);
        }
        switchTo(dialog_state);
    }

    public void switchTo(DIALOG_STATE dialog_state) {
        View view = this.f27534f;
        View view2 = this.f27529a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "838411302")) {
            iSurgeon.surgeon$dispatch("838411302", new Object[]{this, dialog_state});
            return;
        }
        if (dialog_state == this.f27530b) {
            return;
        }
        if (dialog_state == DIALOG_STATE.NETWORK_ERROR) {
            setOnClickListener(null);
            view2.setVisibility(0);
            if (!u.b(getContext())) {
            }
            addView(view2);
            if (view.getParent() != null) {
                removeView(view);
            }
        } else if (dialog_state == DIALOG_STATE.NETWORK_NORMAL) {
            addView(view);
            if (view2.getParent() != null) {
                removeView(view2);
            }
        }
        this.f27530b = dialog_state;
    }
}
