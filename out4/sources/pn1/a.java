package pn1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.ahe.widget.html.HtmlTextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public C0111a d;

    /* JADX INFO: renamed from: pn1.a$a, reason: collision with other inner class name */
    public static final class C0111a implements HtmlTextView.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final WeakReference<c> a;

        public C0111a(@NonNull a aVar) {
            this.a = new WeakReference<>(aVar);
        }

        @Override // com.lazada.msg.ui.component.messageflow.message.ahe.widget.html.HtmlTextView.b
        public final void a(int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1728324883")) {
                iSurgeon.surgeon$dispatch("1728324883", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
                return;
            }
            c cVar = this.a.get();
            if (cVar != null) {
                cVar.b();
            }
        }
    }

    @Override // pn1.c
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "768345021")) {
            iSurgeon.surgeon$dispatch("768345021", new Object[]{this});
        } else if (this.d == null) {
            C0111a c0111a = new C0111a(this);
            this.d = c0111a;
            this.a.addOnMeasuredListener(c0111a);
        }
    }

    @Override // pn1.c
    public final int d(int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "355812370") ? ((Integer) iSurgeon.surgeon$dispatch("355812370", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)})).intValue() : super.d(this.a.getMeasuredWidth(), i2, i3);
    }

    @Override // pn1.c
    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-583575732")) {
            iSurgeon.surgeon$dispatch("-583575732", new Object[]{this});
            return;
        }
        C0111a c0111a = this.d;
        if (c0111a == null) {
            return;
        }
        this.a.removeOnMeasuredListener(c0111a);
        this.d = null;
    }
}
