package n5;

import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f14861a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedList f14862b = new LinkedList();

    public class a implements Comparator<c> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.util.Comparator
        public final int compare(c cVar, c cVar2) {
            c cVar3 = cVar;
            c cVar4 = cVar2;
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1793314937") ? ((Integer) iSurgeon.surgeon$dispatch("-1793314937", new Object[]{this, cVar3, cVar4})).intValue() : Integer.compare(cVar4.f14857c, cVar3.f14857c);
        }
    }

    public final void a(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1623034786")) {
            iSurgeon.surgeon$dispatch("1623034786", new Object[]{this, cVar});
        } else {
            this.f14861a.a(cVar);
            this.f14862b.add(cVar);
        }
    }

    public final List<c> b(AHEWidgetNode aHEWidgetNode, List<AHEWidgetNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2081266182")) {
            return (List) iSurgeon.surgeon$dispatch("-2081266182", new Object[]{this, aHEWidgetNode, list});
        }
        Set<c> setC = this.f14861a.c(aHEWidgetNode);
        ArrayList arrayList = new ArrayList();
        for (c cVar : setC) {
            if (k.a(cVar, list)) {
                arrayList.add(cVar);
            }
        }
        Collections.sort(arrayList, new a());
        return arrayList;
    }
}
