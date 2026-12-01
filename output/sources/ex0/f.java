package ex0;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.Callable;
import uu1.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f52471a = ar1.e.a(new a());

    public class a implements Callable<r> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.util.concurrent.Callable
        public final r call() throws Exception {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "497167753") ? (r) iSurgeon.surgeon$dispatch("497167753", new Object[]{this}) : b.f52472a;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f52472a = new c(new Handler(Looper.getMainLooper()));
    }

    public static r a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1023502145")) {
            return (r) iSurgeon.surgeon$dispatch("1023502145", new Object[0]);
        }
        r rVar = f52471a;
        ar1.e.b(rVar);
        return rVar;
    }
}
