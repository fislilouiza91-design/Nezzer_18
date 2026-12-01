package bb0;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f5774a = new a();

    public static class a implements b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // bb0.d.b
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2109270197")) {
                iSurgeon.surgeon$dispatch("-2109270197", new Object[]{this, "detailAddtionalFeedbackFilterV1"});
            } else {
                ib0.a.c().A("detailAddtionalFeedbackFilterV1", "false");
            }
        }

        @Override // bb0.d.b
        public final boolean b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "354468632")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("354468632", new Object[]{this, "detailAddtionalFeedbackFilterV1"})).booleanValue();
            }
            String strN = ib0.a.c().n("detailAddtionalFeedbackFilterV1", "");
            if (TextUtils.isEmpty(strN)) {
                return true;
            }
            return com.aliexpress.service.utils.c.b(strN);
        }
    }

    public interface b {
        void a();

        boolean b();
    }

    public static b a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-925835255") ? (b) iSurgeon.surgeon$dispatch("-925835255", new Object[0]) : f5774a;
    }
}
