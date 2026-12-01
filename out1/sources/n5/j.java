package n5;

import com.ahe.android.hybridengine.model.AHELongSparseArray;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f14868a;

    public j(e eVar) {
        this.f14868a = eVar;
    }

    public final androidx.collection.e<c.a> a(AHEWidgetNode aHEWidgetNode, List<AHEWidgetNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "544947787")) {
            return (androidx.collection.e) iSurgeon.surgeon$dispatch("544947787", new Object[]{this, aHEWidgetNode, list});
        }
        List<c> listB = this.f14868a.b(aHEWidgetNode, list);
        AHELongSparseArray aHELongSparseArray = new AHELongSparseArray();
        Iterator<c> it = listB.iterator();
        while (it.hasNext()) {
            AHELongSparseArray aHELongSparseArray2 = it.next().f14856b;
            if (aHELongSparseArray2 != null) {
                aHELongSparseArray.putAll((androidx.collection.e) aHELongSparseArray2);
            }
        }
        return aHELongSparseArray;
    }

    public final e b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "669738177") ? (e) iSurgeon.surgeon$dispatch("669738177", new Object[]{this}) : this.f14868a;
    }
}
