package qo1;

import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e extends Dialog implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public FragmentActivity a;
    public TextView b;
    public TextView c;
    public qo1.b d;
    public c e;
    public boolean f;

    public class a implements qo1.b.InterfaceC0118b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // qo1.b.InterfaceC0118b
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-556211606")) {
                iSurgeon.surgeon$dispatch("-556211606", new Object[]{this});
                return;
            }
            e eVar = e.this;
            eVar.dismiss();
            c cVar = eVar.e;
            if (cVar != null) {
                cVar.a();
            }
        }

        @Override // qo1.b.InterfaceC0118b
        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-305327740")) {
                iSurgeon.surgeon$dispatch("-305327740", new Object[]{this});
                return;
            }
            e eVar = e.this;
            eVar.dismiss();
            c cVar = eVar.e;
            if (cVar != null) {
                cVar.d();
            }
        }
    }

    public class b implements DialogInterface.OnDismissListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1797575764")) {
                iSurgeon.surgeon$dispatch("1797575764", new Object[]{this, dialogInterface});
            } else {
                e.this.dismiss();
            }
        }
    }

    public interface c {
        void a();

        void b();

        void c();

        void d();
    }

    public final void a(FragmentActivity fragmentActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1117371549")) {
            iSurgeon.surgeon$dispatch("1117371549", new Object[]{this, fragmentActivity});
            return;
        }
        this.a = fragmentActivity;
        Window window = getWindow();
        window.requestFeature(1);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1952799131")) {
            iSurgeon2.surgeon$dispatch("1952799131", new Object[]{this});
        } else {
            setContentView(2131558950);
            this.b = (TextView) findViewById(2131366952);
            this.c = (TextView) findViewById(2131366951);
            this.b.setOnClickListener(this);
            this.c.setOnClickListener(this);
        }
        window.getDecorView().setPadding(0, 0, 0, 0);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = (int) (((double) this.a.getResources().getDisplayMetrics().widthPixels) * 0.93d);
        attributes.height = -2;
        attributes.gravity = 17;
        window.setAttributes(attributes);
        window.setBackgroundDrawableResource(R.color.transparent);
    }

    public final void b(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "949051386")) {
            iSurgeon.surgeon$dispatch("949051386", new Object[]{this, cVar});
        } else {
            this.e = cVar;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        c cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1991410188")) {
            iSurgeon.surgeon$dispatch("1991410188", new Object[]{this, view});
            return;
        }
        long id = view.getId();
        if (id != 2131366952) {
            if (id == 2131366951) {
                dismiss();
                c cVar2 = this.e;
                if (cVar2 != null) {
                    cVar2.b();
                    return;
                }
                return;
            }
            return;
        }
        if (!this.f && (cVar = this.e) != null) {
            cVar.c();
            dismiss();
            return;
        }
        if (this.d == null) {
            qo1.b bVar = new qo1.b(this.a);
            this.d = bVar;
            bVar.b(new a());
        }
        this.d.setOnDismissListener(new b());
        this.d.show();
    }
}
