package qp1;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.collection.i;
import androidx.core.app.q;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.model.TypeData;
import pp1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final i<a> a = new i<>();

    public final void a(int i, @NonNull a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1323654201")) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-361387695")) {
            return;
        }
        i<a> iVar = this.a;
        if (iVar.e(i, (Integer) null) == null) {
            iVar.g(i, aVar);
        } else {
            StringBuilder sbA = q.a(i, "An AdapterDelegate is already registered for the viewType = ", ". Already registered AdapterDelegate is ");
            sbA.append(iVar.e(i, (Integer) null));
            throw new IllegalArgumentException(sbA.toString());
        }
    }

    @NonNull
    public final e<? extends TypeData> b(ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "30393805")) {
            return (e) iSurgeon.surgeon$dispatch("30393805", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        a aVar = (a) this.a.e(i, (Integer) null);
        if (aVar == null) {
            throw new NullPointerException(androidx.appcompat.view.menu.c.a(i, "No AdapterDelegate added for ViewType "));
        }
        e<? extends TypeData> eVarA = aVar.a(viewGroup, i);
        if (eVarA != null) {
            return eVarA;
        }
        throw new NullPointerException("ViewHolder returned from AdapterDelegate " + aVar + " for ViewType =" + i + " is null!");
    }
}
