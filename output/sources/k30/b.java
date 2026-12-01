package k30;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.layermanager.PopRequest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(PopRequest popRequest, PopRequest.Status status) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1561844993")) {
            iSurgeon.surgeon$dispatch("1561844993", new Object[]{popRequest, status});
            return;
        }
        if (popRequest == null || status == null) {
            return;
        }
        popRequest.u(status);
        PopRequest.b bVarM = popRequest.m();
        if (bVarM == null) {
            return;
        }
        if (status == PopRequest.Status.READY) {
            bVarM.e(popRequest);
            return;
        }
        if (status == PopRequest.Status.SHOWING) {
            bVarM.d(popRequest);
            return;
        }
        if (status == PopRequest.Status.SUSPENDED) {
            bVarM.b(popRequest);
            return;
        }
        if (status == PopRequest.Status.REMOVED) {
            if (bVarM instanceof PopRequest.c) {
                ((PopRequest.c) bVarM).a(popRequest);
            }
        } else if (status == PopRequest.Status.ENQUEUED) {
            if (bVarM instanceof PopRequest.c) {
                ((PopRequest.c) bVarM).f(popRequest);
            }
        } else if (status == PopRequest.Status.FORCE_REMOVED) {
            bVarM.c(popRequest);
        }
    }
}
