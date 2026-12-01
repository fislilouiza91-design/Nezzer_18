package mo1;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends Dialog implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final Context a;
    public final TextView b;
    public final TextView c;
    public a.C0101a d;

    public d(Context context) {
        super(context, false, null);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "754420832")) {
            iSurgeon.surgeon$dispatch("754420832", new Object[]{this, context});
            return;
        }
        this.a = context;
        Window window = getWindow();
        window.requestFeature(1);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2096996488")) {
            iSurgeon2.surgeon$dispatch("-2096996488", new Object[]{this});
        } else {
            setContentView(2131558944);
            this.b = (TextView) findViewById(2131363091);
            this.c = (TextView) findViewById(2131363092);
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

    public final void a(a.C0101a c0101a) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1298143014")) {
            iSurgeon.surgeon$dispatch("1298143014", new Object[]{this, c0101a});
        } else {
            this.d = c0101a;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a.C0101a c0101a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "168657193")) {
            iSurgeon.surgeon$dispatch("168657193", new Object[]{this, view});
            return;
        }
        long id = view.getId();
        if (id == 2131363091) {
            a.C0101a c0101a2 = this.d;
            if (c0101a2 != null) {
                c0101a2.a();
                return;
            }
            return;
        }
        if (id != 2131363092 || (c0101a = this.d) == null) {
            return;
        }
        c0101a.b();
    }
}
