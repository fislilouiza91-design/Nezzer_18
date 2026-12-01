package anet.channel.strategy;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f4031a;

        public a(d dVar) {
            this.f4031a = dVar;
        }

        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "622648590") ? (String) iSurgeon.surgeon$dispatch("622648590", new Object[]{this}) : this.f4031a.getIp();
        }

        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-995704905") ? (String) iSurgeon.surgeon$dispatch("-995704905", new Object[]{this}) : this.f4031a.toString();
        }
    }

    public static ArrayList<a> a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "211967597")) {
            return (ArrayList) iSurgeon.surgeon$dispatch("211967597", new Object[]{str});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1870773371")) {
            return (ArrayList) iSurgeon2.surgeon$dispatch("1870773371", new Object[]{str, Boolean.TRUE});
        }
        List<d> listR = n.a().r(str);
        if (listR == null || listR.size() == 0) {
            return null;
        }
        ArrayList<a> arrayList = new ArrayList<>(listR.size());
        Iterator<d> it = listR.iterator();
        while (it.hasNext()) {
            arrayList.add(new a(it.next()));
        }
        return arrayList;
    }
}
