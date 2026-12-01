package hy1;

import androidx.annotation.NonNull;
import com.braintreepayments.api.c3;
import java.text.DecimalFormat;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.intf.Mtop;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements iy1.b {
    @Override // iy1.b
    public final String d(gy1.g gVar) {
        Mtop mtop = gVar.j;
        gy1.b bVar = gVar.d;
        MtopNetworkProp mtopNetworkProp = gVar.a;
        try {
            if (c3.e(bVar.Q) && tx1.c.r.L) {
                mtopNetworkProp.clientTraceId = bVar.Q;
            } else {
                StringBuilder sb = new StringBuilder(64);
                sb.append(mtop.d.l);
                sb.append(System.currentTimeMillis());
                sb.append(new DecimalFormat("0000").format(bVar.L % 10000));
                sb.append("1");
                sb.append(mtop.d.n);
                mtopNetworkProp.clientTraceId = sb.toString();
            }
        } catch (Exception e) {
            TBSdkLog.e("ssr.SsrAppConfigBeforeFilter", gVar.b, "generate client-trace-id failed.", e);
        }
        mtopNetworkProp.falcoId = bVar.Q;
        return "CONTINUE";
    }

    @Override // ix1.c
    @NonNull
    public final String getName() {
        return "ssr.SsrAppConfigBeforeFilter";
    }
}
