package jx1;

import androidx.annotation.NonNull;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f implements ix1.a {
    @Override // ix1.a
    public final String a(hx1.a aVar) {
        String retCode = aVar.c.getRetCode();
        HashMap<String, String> map = mtopsdk.mtop.util.a.a;
        if (!"FAIL_SYS_ILEGEL_SIGN".equals(retCode)) {
            return "CONTINUE";
        }
        mtopsdk.mtop.util.f fVar = aVar.g;
        if (!fVar.W1 || fVar.X1) {
            return "CONTINUE";
        }
        fVar.X1 = true;
        mx1.b bVar = aVar.a.d.D;
        if (bVar == null) {
            return "CONTINUE";
        }
        bVar.d("mtopsdk.ProtocolParamBuilderBeforeFilter", aVar);
        return "STOP";
    }

    @Override // ix1.c
    @NonNull
    public final String getName() {
        return "mtopsdk.SignDegradedErrorAfterFilter";
    }
}
