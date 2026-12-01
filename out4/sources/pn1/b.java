package pn1;

import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public a d;

    public static final class a implements ViewTreeObserver.OnPreDrawListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final WeakReference<c> a;

        public a(@NonNull b bVar) {
            this.a = new WeakReference<>(bVar);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-519678947")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-519678947", new Object[]{this})).booleanValue();
            }
            c cVar = this.a.get();
            if (cVar != null) {
                cVar.b();
            }
            return true;
        }
    }

    @Override // pn1.c
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1042420494")) {
            iSurgeon.surgeon$dispatch("1042420494", new Object[]{this});
        } else if (this.d == null) {
            ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
            a aVar = new a(this);
            this.d = aVar;
            viewTreeObserver.addOnPreDrawListener(aVar);
        }
    }

    @Override // pn1.c
    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-333989285")) {
            iSurgeon.surgeon$dispatch("-333989285", new Object[]{this});
            return;
        }
        ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(this.d);
        }
        this.d = null;
    }
}
