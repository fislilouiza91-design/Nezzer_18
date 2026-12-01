package kn1;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.core.app.q;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final ArrayList a;

    @NonNull
    public final Context b;
    public final int c;

    @NonNull
    public final d d;

    public c(ArrayList arrayList, @NonNull Context context, int i, @NonNull d dVar) {
        this.a = arrayList;
        this.b = context;
        this.c = i;
        this.d = dVar;
    }

    @NonNull
    public final Context a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-25288380") ? (Context) iSurgeon.surgeon$dispatch("-25288380", new Object[]{this}) : this.b;
    }

    public final void b(@NonNull d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "76914660")) {
            iSurgeon.surgeon$dispatch("76914660", new Object[]{this, dVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-1584028");
        Context context = this.b;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("-1584028", new Object[]{this, dVar, context});
            return;
        }
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = this.c;
        if (i < size) {
            ((a) arrayList.get(i)).a(new c(arrayList, context, 1 + i, dVar));
        } else {
            StringBuilder sbA = q.a(i, "index ", ", over size ");
            sbA.append(arrayList.size());
            throw new IndexOutOfBoundsException(sbA.toString());
        }
    }

    @NonNull
    public final d c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1970536479") ? (d) iSurgeon.surgeon$dispatch("-1970536479", new Object[]{this}) : this.d;
    }
}
