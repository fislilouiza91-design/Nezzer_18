package d61;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f50933a;

        static {
            int i12 = f.f50935d;
            f50933a = new d("busi_threadpool", i12 + 1, i12 * 2);
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f50934a = new d();
    }

    public static d a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2089756522") ? (d) iSurgeon.surgeon$dispatch("2089756522", new Object[0]) : a.f50933a;
    }

    public static d b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "555320345") ? (d) iSurgeon.surgeon$dispatch("555320345", new Object[0]) : b.f50934a;
    }
}
