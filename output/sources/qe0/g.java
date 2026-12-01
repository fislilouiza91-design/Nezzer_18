package qe0;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class g extends RecyclerView.ViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f66415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f66416b;

    public g(View view, b bVar) {
        super(view);
        this.f66416b = new HashMap();
        this.f66415a = bVar;
    }

    public final void S(IDMComponent iDMComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-568228005")) {
            return;
        }
        HashMap map = this.f66416b;
        map.clear();
        map.put("DinamicXComponent", iDMComponent);
    }

    public final boolean T() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1083956469")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1083956469", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final b U() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-352288122") ? (b) iSurgeon.surgeon$dispatch("-352288122", new Object[]{this}) : this.f66415a;
    }
}
