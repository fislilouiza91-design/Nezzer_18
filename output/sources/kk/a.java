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
    public InterfaceC0684a f57782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f57783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f57784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f57785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f57786e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f57787f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f57788g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CommonDialog f57789h;

    /* JADX INFO: renamed from: kk.a$a, reason: collision with other inner class name */
    public interface InterfaceC0684a {
        void a();

        void b();
    }

    public a(@NonNull Context context, InterfaceC0684a interfaceC0684a, int i12) {
        this.f57782a = interfaceC0684a;
        if (i12 == 1) {
            this.f57788g = View.inflate(context, 2131560340, null);
        } else {
            this.f57788g = View.inflate(context, 2131560339, null);
        }
        CommonDialog commonDialog = new CommonDialog(context, this.f57788g);
        this.f57789h = commonDialog;
        commonDialog.h();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1842723862")) {
            iSurgeon.surgeon$dispatch("1842723862", new Object[]{this});
            return;
        }
        View view = this.f57788g;
        this.f57783b = (TextView) view.findViewById(2131365799);
        this.f57784c = (TextView) view.findViewById(2131365798);
        this.f57785d = (TextView) view.findViewById(2131365797);
        this.f57786e = (TextView) view.findViewById(2131365796);
        this.f57787f = view.findViewById(2131364161);
        this.f57785d.setOnClickListener(this);
        this.f57786e.setOnClickListener(this);
        this.f57787f.setOnClickListener(this);
    }

    public final void a(String str) {
        TextView textView = this.f57786e;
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

    public final void b(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "279765106")) {
            iSurgeon.surgeon$dispatch("279765106", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        TextView textView = this.f57786e;
        if (textView != null) {
            textView.setVisibility(i12);
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "718664256")) {
            iSurgeon.surgeon$dispatch("718664256", new Object[]{this, 0});
            return;
        }
        View view = this.f57787f;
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
            if (TextUtils.isEmpty(str) || (textView = this.f57785d) == null) {
                return;
            }
            textView.setText(str);
        }
    }

    public final void e(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1773347592")) {
            iSurgeon.surgeon$dispatch("1773347592", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        TextView textView = this.f57785d;
        if (textView != null) {
            textView.setVisibility(i12);
        }
    }

    public final void f(String str) {
        TextView textView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-548958658")) {
            iSurgeon.surgeon$dispatch("-548958658", new Object[]{this, str});
        } else {
            if (TextUtils.isEmpty(str) || (textView = this.f57784c) == null) {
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
            this.f57782a = cVar;
        }
    }

    public final void h(String str) {
        TextView textView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1752840127")) {
            iSurgeon.surgeon$dispatch("1752840127", new Object[]{this, str});
        } else {
            if (TextUtils.isEmpty(str) || (textView = this.f57783b) == null) {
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
        CommonDialog commonDialog = this.f57789h;
        if (commonDialog != null) {
            try {
                commonDialog.i();
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC0684a interfaceC0684a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1846430844")) {
            iSurgeon.surgeon$dispatch("1846430844", new Object[]{this, view});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2036121941")) {
            iSurgeon2.surgeon$dispatch("2036121941", new Object[]{this});
        } else {
            CommonDialog commonDialog = this.f57789h;
            if (commonDialog != null) {
                try {
                    commonDialog.a();
                } catch (Exception unused) {
                }
            }
        }
        int id = view.getId();
        if (id == 2131365797) {
            InterfaceC0684a interfaceC0684a2 = this.f57782a;
            if (interfaceC0684a2 != null) {
                interfaceC0684a2.b();
                return;
            }
            return;
        }
        if (id == 2131365796) {
            InterfaceC0684a interfaceC0684a3 = this.f57782a;
            if (interfaceC0684a3 != null) {
                interfaceC0684a3.a();
                return;
            }
            return;
        }
        if (id != 2131364161 || (interfaceC0684a = this.f57782a) == null) {
            return;
        }
        interfaceC0684a.a();
    }
}
