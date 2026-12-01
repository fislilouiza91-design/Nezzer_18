package kk;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.global.payment.ui.dialog.CommonDialog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.global.payment.result.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC0152a f14465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f14466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f14467c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f14468d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f14469e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f14470f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f14471g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CommonDialog f14472h;

    /* JADX INFO: renamed from: kk.a$a, reason: collision with other inner class name */
    public interface InterfaceC0152a {
        void a();

        void b();
    }

    public a(@NonNull Context context, InterfaceC0152a interfaceC0152a, int i10) {
        this.f14465a = interfaceC0152a;
        if (i10 == 1) {
            this.f14471g = View.inflate(context, 2131560340, null);
        } else {
            this.f14471g = View.inflate(context, 2131560339, null);
        }
        CommonDialog commonDialog = new CommonDialog(context, this.f14471g);
        this.f14472h = commonDialog;
        commonDialog.h();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1842723862")) {
            iSurgeon.surgeon$dispatch("1842723862", new Object[]{this});
            return;
        }
        View view = this.f14471g;
        this.f14466b = (TextView) view.findViewById(2131365799);
        this.f14467c = (TextView) view.findViewById(2131365798);
        this.f14468d = (TextView) view.findViewById(2131365797);
        this.f14469e = (TextView) view.findViewById(2131365796);
        this.f14470f = view.findViewById(2131364161);
        this.f14468d.setOnClickListener(this);
        this.f14469e.setOnClickListener(this);
        this.f14470f.setOnClickListener(this);
    }

    public final void a(String str) {
        TextView textView = this.f14469e;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "956667776")) {
            iSurgeon.surgeon$dispatch("956667776", new Object[]{this, str});
        } else if (TextUtils.isEmpty(str) || textView == null) {
            textView.setVisibility(8);
        } else {
            textView.setText(str);
            textView.setVisibility(0);
        }
    }

    public final void b(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "279765106")) {
            iSurgeon.surgeon$dispatch("279765106", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        TextView textView = this.f14469e;
        if (textView != null) {
            textView.setVisibility(i10);
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "718664256")) {
            iSurgeon.surgeon$dispatch("718664256", new Object[]{this, 0});
            return;
        }
        View view = this.f14470f;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public final void d(String str) {
        TextView textView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1861810986")) {
            iSurgeon.surgeon$dispatch("1861810986", new Object[]{this, str});
        } else {
            if (TextUtils.isEmpty(str) || (textView = this.f14468d) == null) {
                return;
            }
            textView.setText(str);
        }
    }

    public final void e(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1773347592")) {
            iSurgeon.surgeon$dispatch("1773347592", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        TextView textView = this.f14468d;
        if (textView != null) {
            textView.setVisibility(i10);
        }
    }

    public final void f(String str) {
        TextView textView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-548958658")) {
            iSurgeon.surgeon$dispatch("-548958658", new Object[]{this, str});
        } else {
            if (TextUtils.isEmpty(str) || (textView = this.f14467c) == null) {
                return;
            }
            textView.setText(str);
        }
    }

    public final void g(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1541247257")) {
            iSurgeon.surgeon$dispatch("1541247257", new Object[]{this, cVar});
        } else {
            this.f14465a = cVar;
        }
    }

    public final void h(String str) {
        TextView textView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1752840127")) {
            iSurgeon.surgeon$dispatch("1752840127", new Object[]{this, str});
        } else {
            if (TextUtils.isEmpty(str) || (textView = this.f14466b) == null) {
                return;
            }
            textView.setText(str);
        }
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2025617134")) {
            iSurgeon.surgeon$dispatch("2025617134", new Object[]{this});
            return;
        }
        CommonDialog commonDialog = this.f14472h;
        if (commonDialog != null) {
            try {
                commonDialog.i();
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC0152a interfaceC0152a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1846430844")) {
            iSurgeon.surgeon$dispatch("1846430844", new Object[]{this, view});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2036121941")) {
            iSurgeon2.surgeon$dispatch("2036121941", new Object[]{this});
        } else {
            CommonDialog commonDialog = this.f14472h;
            if (commonDialog != null) {
                try {
                    commonDialog.a();
                } catch (Exception unused) {
                }
            }
        }
        int id = view.getId();
        if (id == 2131365797) {
            InterfaceC0152a interfaceC0152a2 = this.f14465a;
            if (interfaceC0152a2 != null) {
                interfaceC0152a2.b();
                return;
            }
            return;
        }
        if (id == 2131365796) {
            InterfaceC0152a interfaceC0152a3 = this.f14465a;
            if (interfaceC0152a3 != null) {
                interfaceC0152a3.a();
                return;
            }
            return;
        }
        if (id != 2131364161 || (interfaceC0152a = this.f14465a) == null) {
            return;
        }
        interfaceC0152a.a();
    }
}
