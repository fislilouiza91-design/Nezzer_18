package az0;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e extends Dialog {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5354c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5355d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View.OnClickListener f5356e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View.OnClickListener f5357f;

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1426842677")) {
                iSurgeon.surgeon$dispatch("-1426842677", new Object[]{this, view});
                return;
            }
            e eVar = e.this;
            View.OnClickListener onClickListener = eVar.f5357f;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            eVar.dismiss();
        }
    }

    public class b implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "858020778")) {
                iSurgeon.surgeon$dispatch("858020778", new Object[]{this, view});
                return;
            }
            e eVar = e.this;
            View.OnClickListener onClickListener = eVar.f5356e;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            eVar.dismiss();
        }
    }

    public class c implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1152083063")) {
                iSurgeon.surgeon$dispatch("-1152083063", new Object[]{this, view});
                return;
            }
            e eVar = e.this;
            View.OnClickListener onClickListener = eVar.f5357f;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            eVar.dismiss();
        }
    }

    public e(Context context, String str, String str2, String str3, View.OnClickListener onClickListener, String str4, View.OnClickListener onClickListener2) {
        super(context, R.style.Theme.Translucent.NoTitleBar);
        this.f5352a = str;
        this.f5353b = str2;
        this.f5354c = str3;
        this.f5356e = onClickListener;
        this.f5355d = str4;
        this.f5357f = onClickListener2;
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2028943960")) {
            iSurgeon.surgeon$dispatch("-2028943960", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(2131560558);
        TextView textView = (TextView) findViewById(2131363112);
        TextView textView2 = (TextView) findViewById(2131363105);
        LinearLayout linearLayout = (LinearLayout) findViewById(2131363109);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(2131363107);
        TextView textView3 = (TextView) findViewById(2131363108);
        TextView textView4 = (TextView) findViewById(2131363106);
        ((ImageView) findViewById(2131363096)).setOnClickListener(new a());
        linearLayout.setOnClickListener(new b());
        linearLayout2.setOnClickListener(new c());
        textView.setText(this.f5352a);
        textView2.setText(this.f5353b);
        textView3.setText(this.f5354c);
        textView4.setText(this.f5355d);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        getWindow().addFlags(2);
        getWindow().setDimAmount(0.5f);
    }
}
