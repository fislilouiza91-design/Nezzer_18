package om1;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.e0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class d extends a implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public e0<Object> d;

    public d(@NonNull Application application) {
        super(application);
    }

    public final void S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "898266632")) {
            iSurgeon.surgeon$dispatch("898266632", new Object[]{this});
        } else if (this.d == null) {
            this.d = new e0<>();
        }
    }

    public final void T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1660447586")) {
            iSurgeon.surgeon$dispatch("1660447586", new Object[]{this});
            return;
        }
        S0();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-65686606")) {
            iSurgeon2.surgeon$dispatch("-65686606", new Object[]{this, Boolean.FALSE});
        } else {
            S0();
            this.d.m(Boolean.FALSE);
        }
    }

    public final void U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-172770467")) {
            iSurgeon.surgeon$dispatch("-172770467", new Object[]{this});
        } else {
            S0();
            this.d.m(Boolean.TRUE);
        }
    }

    @Override // om1.b
    @NonNull
    public final LiveData<Object> j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-742782206")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-742782206", new Object[]{this});
        }
        S0();
        return this.d;
    }
}
