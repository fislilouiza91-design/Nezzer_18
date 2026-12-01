package g50;

import android.R;
import androidx.annotation.Nullable;
import androidx.databinding.ViewDataBinding;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public long y;

    public final void a() {
        long j;
        String strC;
        String strB;
        String strD;
        String strA;
        String strF;
        boolean z;
        int iD = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-501220699")) {
            iSurgeon.surgeon$dispatch("-501220699", new Object[]{this});
            return;
        }
        synchronized (this) {
            j = this.y;
            this.y = 0L;
        }
        com.aliexpress.android.moduleaidetail.ui.overlay.a aVar = this.x;
        long j2 = j & 3;
        Integer numE = null;
        if (j2 != 0) {
            if (aVar != null) {
                numE = aVar.e();
                strB = aVar.b();
                strD = aVar.d();
                strA = aVar.a();
                strF = aVar.f();
                strC = aVar.c();
            } else {
                strC = null;
                strB = null;
                strD = null;
                strA = null;
                strF = null;
            }
            z = numE == null;
            if (j2 != 0) {
                j |= z ? 8L : 4L;
            }
        } else {
            strC = null;
            strB = null;
            strD = null;
            strA = null;
            strF = null;
            z = false;
        }
        long j3 = j & 3;
        if (j3 != 0) {
            iD = z ? ViewDataBinding.d(R.color.black, this.v) : numE.intValue();
        }
        if (j3 != 0) {
            d2.d.b(this.s, strA);
            d2.d.b(this.t, strB);
            d2.d.b(this.u, strC);
            d2.d.b(this.v, strD);
            this.v.setTextColor(iD);
            d2.d.b(this.w, strF);
        }
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-5182405")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-5182405", new Object[]{this})).booleanValue();
        }
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2049455938")) {
            iSurgeon.surgeon$dispatch("2049455938", new Object[]{this});
            return;
        }
        synchronized (this) {
            this.y = 2L;
        }
        k();
    }

    public final boolean i(int i, int i2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1530496997")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1530496997", new Object[]{this, Integer.valueOf(i), obj, Integer.valueOf(i2)})).booleanValue();
        }
        return false;
    }

    @Override // g50.c
    public final void q(@Nullable com.aliexpress.android.moduleaidetail.ui.overlay.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1979221339")) {
            iSurgeon.surgeon$dispatch("1979221339", new Object[]{this, aVar});
            return;
        }
        this.x = aVar;
        synchronized (this) {
            this.y |= 1;
        }
        notifyPropertyChanged(9);
        k();
    }
}
