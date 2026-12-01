package n5;

import com.ahe.android.hybridengine.model.AHELongSparseArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f62736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AHELongSparseArray f62737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f62738c;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public short f62739a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f62740b;

        public final short a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-216275282") ? ((Short) iSurgeon.surgeon$dispatch("-216275282", new Object[]{this})).shortValue() : this.f62739a;
        }

        public final Object b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "256989966") ? iSurgeon.surgeon$dispatch("256989966", new Object[]{this}) : this.f62740b;
        }
    }

    public c() {
        throw null;
    }
}
