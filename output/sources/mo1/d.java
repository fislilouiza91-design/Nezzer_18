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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f62101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f62102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f62103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a.C0773a f62104d;

    public d(Context context) {
        super(context, false, null);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "754420832")) {
            iSurgeon.surgeon$dispatch("754420832", new Object[]{this, context});
            return;
        }
        this.f62101a = context;
        Window window = getWindow();
        window.requestFeature(1);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2096996488")) {
            iSurgeon2.surgeon$dispatch("-2096996488", new Object[]{this});
        } else {
            setContentView(2131558944);
            this.f62102b = (TextView) findViewById(2131363091);
            this.f62103c = (TextView) findViewById(2131363092);
            this.f62102b.setOnClickListener(this);
            this.f62103c.setOnClickListener(this);
        }
        window.getDecorView().setPadding(0, 0, 0, 0);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = (int) (((double) this.f62101a.getResources().getDisplayMetrics().widthPixels) * 0.8d);
        attributes.height = -2;
        attributes.gravity = 17;
        window.setAttributes(attributes);
        window.setBackgroundDrawableResource(R.color.transparent);
    }

    public final void a(a.C0773a c0773a) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1298143014")) {
            iSurgeon.surgeon$dispatch("1298143014", new Object[]{this, c0773a});
        } else {
            this.f62104d = c0773a;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a.C0773a c0773a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "168657193")) {
            iSurgeon.surgeon$dispatch("168657193", new Object[]{this, view});
            return;
        }
        long id = view.getId();
        if (id == 2131363091) {
            a.C0773a c0773a2 = this.f62104d;
            if (c0773a2 != null) {
                c0773a2.a();
                return;
            }
            return;
        }
        if (id != 2131363092 || (c0773a = this.f62104d) == null) {
            return;
        }
        c0773a.b();
    }
}
