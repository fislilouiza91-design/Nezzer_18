package ro1;

import android.content.Context;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.translationpanel.p;
import com.lazada.msg.ui.util.m0;
import com.taobao.accs.connection.ConnectionServiceManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ h a;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2129603601")) {
                iSurgeon.surgeon$dispatch("2129603601", new Object[]{this});
            } else {
                h.a(c.this.a);
            }
        }
    }

    public class b implements p.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public class a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1531848481")) {
                    iSurgeon.surgeon$dispatch("-1531848481", new Object[]{this});
                    return;
                }
                b bVar = b.this;
                Toast.makeText((Context) c.this.a.a, 2131888810, 1).show();
                c.this.a.getClass();
            }
        }

        public b() {
        }

        @Override // com.lazada.msg.ui.component.translationpanel.p.a
        public final void onError() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "97768820")) {
                iSurgeon.surgeon$dispatch("97768820", new Object[]{this});
                return;
            }
            FragmentActivity fragmentActivity = c.this.a.a;
            if (fragmentActivity != null) {
                fragmentActivity.runOnUiThread(new a());
            }
        }

        @Override // com.lazada.msg.ui.component.translationpanel.p.a
        public final void onSuccess() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1444690905")) {
                iSurgeon.surgeon$dispatch("1444690905", new Object[]{this});
            } else {
                c.this.a.getClass();
            }
        }
    }

    /* JADX INFO: renamed from: ro1.c$c, reason: collision with other inner class name */
    public class RunnableC0124c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public RunnableC0124c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1485305325")) {
                iSurgeon.surgeon$dispatch("-1485305325", new Object[]{this});
                return;
            }
            h hVar = c.this.a;
            h.b(hVar);
            if (!m0.p("")) {
                hVar.c.getInputPanel().closeTranslation();
            } else {
                hVar.c.inflateTranslationPanel();
                hVar.c.getInputPanel().openTranslation();
            }
        }
    }

    public class d implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d(int i) {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1002207508")) {
                iSurgeon.surgeon$dispatch("1002207508", new Object[]{this});
                return;
            }
            h hVar = c.this.a;
            if (hVar.e) {
                hVar.c.getInputPanel().closeTranslation();
            }
        }
    }

    public class e implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-805246955")) {
                iSurgeon.surgeon$dispatch("-805246955", new Object[]{this});
                return;
            }
            h hVar = c.this.a;
            Toast.makeText((Context) hVar.a, 2131888810, 1).show();
            hVar.getClass();
        }
    }

    public c(h hVar) {
        this.a = hVar;
    }

    public final void a(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1253402509")) {
            iSurgeon.surgeon$dispatch("1253402509", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        m0.l(ConnectionServiceManager.TYPE_NONE);
        FragmentActivity fragmentActivity = this.a.a;
        if (fragmentActivity != null) {
            fragmentActivity.runOnUiThread(new d(i));
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1175004198")) {
            iSurgeon.surgeon$dispatch("1175004198", new Object[]{this});
            return;
        }
        FragmentActivity fragmentActivity = this.a.a;
        if (fragmentActivity != null) {
            fragmentActivity.runOnUiThread(new e());
        }
    }

    public final void c() {
        FragmentActivity fragmentActivity;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1916208658")) {
            iSurgeon.surgeon$dispatch("1916208658", new Object[]{this});
            return;
        }
        m0.l("1");
        p.a(new b());
        h hVar = this.a;
        if (hVar.e && (fragmentActivity = hVar.a) != null) {
            fragmentActivity.runOnUiThread(new RunnableC0124c());
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-489652585")) {
            iSurgeon.surgeon$dispatch("-489652585", new Object[]{this});
            return;
        }
        FragmentActivity fragmentActivity = this.a.a;
        if (fragmentActivity != null) {
            fragmentActivity.runOnUiThread(new a());
        }
    }
}
