package qp1;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.model.ItemArray;
import com.lazada.msg.ui.model.TypeData;
import java.util.List;
import pp1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class c extends pp1.b<TypeData> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final b f66701e;

    public c(List<TypeData> list) {
        b bVar = new b();
        super(list == null ? new ItemArray() : list);
        this.f66701e = bVar;
    }

    @Override // pp1.b
    public final int p(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1259062651") ? ((Integer) iSurgeon.surgeon$dispatch("-1259062651", new Object[]{this, Integer.valueOf(i12)})).intValue() : ((TypeData) this.f65924a.get(i12)).getDataType();
    }

    @Override // pp1.b
    public final e<TypeData> u(@NonNull ViewGroup viewGroup, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "389117638") ? (e) iSurgeon.surgeon$dispatch("389117638", new Object[]{this, viewGroup, Integer.valueOf(i12)}) : this.f66701e.b(viewGroup, i12);
    }

    public final void w(int i12, @NonNull a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-532755996")) {
            iSurgeon.surgeon$dispatch("-532755996", new Object[]{this, Integer.valueOf(i12), aVar});
        } else {
            this.f66701e.a(i12, aVar);
        }
    }
}
