package op1;

import android.view.View;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final View g;

    public b(@NonNull View view) {
        int paddingStart = view.getPaddingStart();
        int paddingTop = view.getPaddingTop();
        int paddingEnd = view.getPaddingEnd();
        int paddingBottom = view.getPaddingBottom();
        this.a = paddingTop;
        this.b = paddingBottom;
        this.c = paddingStart;
        this.d = paddingTop;
        this.e = paddingEnd;
        this.f = paddingBottom;
        this.g = view;
    }

    public final b e(@NonNull o1.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1343550669")) {
            return (b) iSurgeon.surgeon$dispatch("1343550669", new Object[]{this, bVar});
        }
        a(bVar);
        return this;
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1741737948")) {
            iSurgeon.surgeon$dispatch("1741737948", new Object[]{this});
        } else {
            d(this.g);
        }
    }

    public final b g(@NonNull o1.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1937901605")) {
            return (b) iSurgeon.surgeon$dispatch("1937901605", new Object[]{this, bVar});
        }
        c(bVar);
        return this;
    }
}
