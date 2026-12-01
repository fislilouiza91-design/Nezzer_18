package lx1;

import com.braintreepayments.api.c3;
import com.taobao.orange.OConstant;
import java.net.URLDecoder;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.EnvModeEnum;
import mtopsdk.mtop.intf.Mtop;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements ix1.b, ix1.a {

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[EnvModeEnum.values().length];
            a = iArr;
            try {
                iArr[EnvModeEnum.ONLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[EnvModeEnum.PREPARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[EnvModeEnum.TEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[EnvModeEnum.TEST_SANDBOX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Override // ix1.a
    public final String a(hx1.a aVar) {
        long j;
        Map<String, List<String>> headerFields = aVar.c.getHeaderFields();
        tx1.a aVar2 = aVar.a.d;
        String strA = fx1.a.a("x-orange-p-i", headerFields);
        if (c3.e(strA) && c3.e(strA)) {
            try {
                if (ay1.c.b == null) {
                    synchronized (ay1.c.class) {
                        try {
                            if (ay1.c.b == null) {
                                ay1.c.b = new ay1.c();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                ay1.c cVar = ay1.c.b;
                String strDecode = URLDecoder.decode(strA, OConstant.UTF_8);
                cVar.getClass();
                if (!c3.c(strDecode)) {
                    ay1.a aVar3 = new ay1.a();
                    Iterator it = ay1.c.a.iterator();
                    while (it.hasNext()) {
                        ((ay1.b) it.next()).onEvent(aVar3);
                    }
                }
            } catch (Exception e) {
                TBSdkLog.j("mtopsdk.AppConfigDuplexFilter", aVar.h, "parse XCommand header field x-orange-p error,xcmdOrange=" + strA, e);
            }
        }
        String strA2 = fx1.a.a("x-app-conf-v", headerFields);
        if (c3.c(strA2)) {
            return "CONTINUE";
        }
        try {
            j = Long.parseLong(strA2);
        } catch (NumberFormatException e2) {
            TBSdkLog.e("mtopsdk.AppConfigDuplexFilter", aVar.h, "parse remoteAppConfigVersion error.appConfigVersion=" + strA2, e2);
            j = 0;
        }
        if (j <= aVar2.o) {
            return "CONTINUE";
        }
        mtopsdk.mtop.util.e.h(new lx1.a(aVar.a.d, j, aVar));
        return "CONTINUE";
    }

    @Override // ix1.b
    public final String b(hx1.a aVar) {
        EnvModeEnum envModeEnum;
        Mtop mtop = aVar.a;
        mtopsdk.mtop.util.f fVar = aVar.g;
        MtopNetworkProp mtopNetworkProp = aVar.d;
        try {
            if (c3.e(fVar.q1) && tx1.c.r.L) {
                String str = fVar.q1;
                mtopNetworkProp.clientTraceId = str;
                fVar.h1 = str;
            } else {
                StringBuilder sb = new StringBuilder(64);
                sb.append(mtop.d.l);
                sb.append(System.currentTimeMillis());
                sb.append(new DecimalFormat("0000").format(fVar.f1 % 10000));
                sb.append("1");
                sb.append(mtop.d.n);
                String string = sb.toString();
                mtopNetworkProp.clientTraceId = string;
                fVar.h1 = string;
            }
        } catch (Exception e) {
            TBSdkLog.e("mtopsdk.AppConfigDuplexFilter", aVar.h, "generate client-trace-id failed.", e);
        }
        mtopNetworkProp.falcoId = fVar.q1;
        try {
            if (gx1.b.c().b.contains(aVar.b.getKey()) && (envModeEnum = mtop.d.c) != null) {
                int i = a.a[envModeEnum.ordinal()];
                if (i == 1) {
                    mtopNetworkProp.customOnlineDomain = "trade-acs.m.taobao.com";
                } else if (i == 2) {
                    mtopNetworkProp.customPreDomain = "trade-acs.wapa.taobao.com";
                } else if (i == 3 || i == 4) {
                    mtopNetworkProp.customDailyDomain = "trade-acs.waptest.taobao.com";
                }
            }
            return "CONTINUE";
        } catch (Exception e2) {
            TBSdkLog.e("mtopsdk.AppConfigDuplexFilter", aVar.h, "setCustomDomain for trade unit api error", e2);
            return "CONTINUE";
        }
    }

    @Override // ix1.c
    public final String getName() {
        return "mtopsdk.AppConfigDuplexFilter";
    }
}
