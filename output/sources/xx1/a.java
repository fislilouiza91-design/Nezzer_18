package xx1;

import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import com.braintreepayments.api.c3;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.EnvModeEnum;
import mtopsdk.mtop.intf.Mtop;
import tx1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: xx1.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C1071a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f73471a;

        static {
            int[] iArr = new int[EnvModeEnum.values().length];
            f73471a = iArr;
            try {
                iArr[EnvModeEnum.ONLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f73471a[EnvModeEnum.PREPARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f73471a[EnvModeEnum.TEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f73471a[EnvModeEnum.TEST_SANDBOX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x008f A[Catch: Exception -> 0x0095, TRY_LEAVE, TryCatch #0 {Exception -> 0x0095, blocks: (B:6:0x001e, B:8:0x0038, B:9:0x0040, B:11:0x0046, B:20:0x0081, B:21:0x0087, B:23:0x008f, B:12:0x004c, B:15:0x0058, B:18:0x0066), top: B:38:0x001e, inners: #1 }] */
    public static void a(Mtop mtop, HashMap map) {
        c.f70098s.getClass();
        if (c.f70097r.f62190h) {
            tx1.a aVar = mtop.f62235d;
            boolean zCompareAndSet = aVar.B.compareAndSet(false, true);
            ConcurrentHashMap concurrentHashMap = aVar.f70091x;
            if (zCompareAndSet) {
                try {
                    InputStream inputStreamOpen = aVar.f70072e.getAssets().open("mtopsdk.property");
                    Properties properties = new Properties();
                    properties.load(inputStreamOpen);
                    if (!properties.isEmpty()) {
                        for (Map.Entry entry : properties.entrySet()) {
                            try {
                                Object key = entry.getKey();
                                Object value = entry.getValue();
                                if (key == null || value == null) {
                                    TBSdkLog.d("mtopsdk.MtopConfig", null, "invalid mtopsdk property,key=" + key + ",value=" + value);
                                } else {
                                    concurrentHashMap.put(key.toString(), value.toString());
                                }
                            } catch (Exception e12) {
                                TBSdkLog.e("mtopsdk.MtopConfig", null, "load mtopsdk.property in android assets directory error.", e12);
                            }
                        }
                        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                            TBSdkLog.g("mtopsdk.MtopConfig", null, " load mtopsdk.property file in android assets directory succeed");
                        }
                    } else if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                        TBSdkLog.g("mtopsdk.MtopConfig", null, " load mtopsdk.property file in android assets directory succeed");
                    }
                } catch (Exception unused) {
                    TBSdkLog.d("mtopsdk.MtopConfig", null, "load mtopsdk.property in android assets directory failed!");
                }
            }
            for (Map.Entry entry2 : concurrentHashMap.entrySet()) {
                try {
                    String str = (String) entry2.getKey();
                    if (c3.e(str) && str.startsWith("mtopsdk.")) {
                        map.put(str.substring(8), (String) entry2.getValue());
                    }
                } catch (Exception unused2) {
                    TBSdkLog.d("mtopsdk.AbstractNetworkConverter", null, "[addMtopSdkProperty]get mtopsdk properties error,key=" + ((String) entry2.getKey()) + ",value=" + ((String) entry2.getValue()));
                }
            }
        }
    }

    public static String b(hx1.a aVar, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(64);
        try {
            tx1.a aVar2 = aVar.f55447a.f62235d;
            MtopNetworkProp mtopNetworkProp = aVar.f55450d;
            mtopNetworkProp.envMode = aVar2.f70070c;
            sb2.append(mtopNetworkProp.protocol.getProtocol());
            String strC = c(aVar);
            if (c3.e(strC)) {
                sb2.append(strC);
            } else {
                sb2.append(aVar2.F.a(aVar.f55450d.envMode));
            }
            sb2.append(MMYYInputEditText.Separator);
            sb2.append(aVar2.f70071d.getEntrance());
            sb2.append(MMYYInputEditText.Separator);
            sb2.append(str);
            sb2.append(MMYYInputEditText.Separator);
            sb2.append(str2);
            sb2.append(MMYYInputEditText.Separator);
        } catch (Exception e12) {
            TBSdkLog.e("mtopsdk.AbstractNetworkConverter", aVar.f55454h, "[buildBaseUrl] build mtop baseUrl error.", e12);
        }
        return sb2.toString();
    }

    public static String c(hx1.a aVar) {
        MtopNetworkProp mtopNetworkProp = aVar.f55450d;
        if (c3.e(mtopNetworkProp.customDomain)) {
            return mtopNetworkProp.customDomain;
        }
        int i12 = C1071a.f73471a[mtopNetworkProp.envMode.ordinal()];
        if (i12 == 1) {
            if (c3.e(mtopNetworkProp.customOnlineDomain)) {
                return mtopNetworkProp.customOnlineDomain;
            }
            return null;
        }
        if (i12 == 2) {
            if (c3.e(mtopNetworkProp.customPreDomain)) {
                return mtopNetworkProp.customPreDomain;
            }
            return null;
        }
        if (i12 == 3 && c3.e(mtopNetworkProp.customDailyDomain)) {
            return mtopNetworkProp.customDailyDomain;
        }
        return null;
    }
}
