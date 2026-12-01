package com.lazada.msg.ui.view.common;

import android.R;
import android.app.Dialog;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.quickandautoreply.AutoReplySettingActivity;
import ep1.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends Dialog implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final AutoReplySettingActivity a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public d f;

    public a(AutoReplySettingActivity autoReplySettingActivity) {
        super(autoReplySettingActivity, false, null);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-5366855")) {
            iSurgeon.surgeon$dispatch("-5366855", new Object[]{this, autoReplySettingActivity});
            return;
        }
        this.a = autoReplySettingActivity;
        Window window = getWindow();
        window.requestFeature(1);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1855328513")) {
            iSurgeon2.surgeon$dispatch("-1855328513", new Object[]{this});
        } else {
            setContentView(2131558979);
            this.b = (TextView) findViewById(2131363089);
            this.c = (TextView) findViewById(2131363090);
            this.d = (TextView) findViewById(2131363112);
            this.e = (TextView) findViewById(2131363101);
            this.b.setOnClickListener(this);
            this.c.setOnClickListener(this);
        }
        window.getDecorView().setPadding(0, 0, 0, 0);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = (int) (((double) this.a.getResources().getDisplayMetrics().widthPixels) * 0.8d);
        attributes.height = -2;
        attributes.gravity = 17;
        window.setAttributes(attributes);
        window.setBackgroundDrawableResource(R.color.transparent);
    }

    public final void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1162472754")) {
            iSurgeon.surgeon$dispatch("1162472754", new Object[]{this, str});
            return;
        }
        TextView textView = this.e;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1404814943")) {
            iSurgeon.surgeon$dispatch("-1404814943", new Object[]{this, str});
            return;
        }
        TextView textView = this.b;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public final void c(d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1470895934")) {
            iSurgeon.surgeon$dispatch("1470895934", new Object[]{this, dVar});
        } else {
            this.f = dVar;
        }
    }

    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "100880094")) {
            iSurgeon.surgeon$dispatch("100880094", new Object[]{this, str});
            return;
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public final void e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1169146803")) {
            iSurgeon.surgeon$dispatch("1169146803", new Object[]{this, str});
        } else if (this.e != null) {
            this.d.setText(str);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1262737520")) {
            iSurgeon.surgeon$dispatch("1262737520", new Object[]{this, view});
            return;
        }
        long id = view.getId();
        if (id == 2131363089) {
            if (this.f != null) {
                dismiss();
                this.f.a();
                return;
            }
            return;
        }
        if (id != 2131363090 || this.f == null) {
            return;
        }
        dismiss();
        this.f.b();
    }
}
