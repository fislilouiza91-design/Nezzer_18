package mtopsdk.instanceconfigs;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.session.h;
import com.alibaba.fastjson.JSON;
import com.braintreepayments.api.c3;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.util.f;
import zx1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {
    public static final HashMap a = new HashMap();
    public static final HashMap b = new HashMap();
    public static a c;

    /* JADX INFO: renamed from: mtopsdk.instanceconfigs.a$a, reason: collision with other inner class name */
    public class CallableC0127a implements Callable<String> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        public CallableC0127a(Context context, String str, String str2) {
            this.a = context;
            this.b = str;
            this.c = str2;
        }

        @Override // java.util.concurrent.Callable
        public final String call() throws Exception {
            int i;
            a aVar = a.this;
            Context context = this.a;
            String str = this.b;
            String str2 = this.c;
            aVar.getClass();
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.g("mtopsdk.InstanceConfigsManager", null, "[getRemoteInstanceConfig] called!accountSite=" + str2);
            }
            int iCurrentTimeMillis = (int) System.currentTimeMillis();
            MtopExternalInstanceConfigsGetRequest mtopExternalInstanceConfigsGetRequest = new MtopExternalInstanceConfigsGetRequest();
            Mtop mtopInstance = Mtop.instance("INNER", (Context) null);
            MtopResponse mtopResponseSyncRequest = mtopInstance.build((sx1.a) mtopExternalInstanceConfigsGetRequest, (String) null).setBizId(4099).syncRequest();
            String str3 = "";
            if (mtopResponseSyncRequest.isApiSuccess()) {
                try {
                    byte[] bytedata = mtopResponseSyncRequest.getBytedata();
                    if (bytedata != null && bytedata.length != 0) {
                        String str4 = new String(bytedata, StandardCharsets.UTF_8);
                        if (context == null) {
                            return null;
                        }
                        try {
                            mtopsdk.common.util.b.b().getClass();
                            mtopsdk.common.util.b.c(context, "MtopConfigStore", "MTOPSDK_INSTANCE_CONFIG_STORE" + str, "instance_config", str4);
                            str3 = str4;
                        } catch (Throwable th) {
                            th = th;
                            str3 = str4;
                            h.e(th, new StringBuilder("[getRemoteInstanceConfig] error ---"), "mtopsdk.InstanceConfigsManager", (String) null);
                        }
                    }
                    TBSdkLog.d("mtopsdk.InstanceConfigsManager", null, "jsonData is blank");
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            tx1.a aVar2 = mtopInstance.d;
            f mtopStat = mtopResponseSyncRequest.getMtopStat();
            if (mtopStat != null) {
                mtopStat.R1 = aVar2.F.a(aVar2.c);
                mtopStat.c1 = "INNER";
                mtopStat.Q1 = str2;
                mtopStat.S1 = !c3.c(str2) ? 1 : 0;
                mtopStat.U1 = iCurrentTimeMillis;
                mtopStat.V1 = System.currentTimeMillis();
                if (mtopResponseSyncRequest.isApiSuccess()) {
                    i = c3.c(str3) ? 0 : 1;
                } else {
                    i = -1;
                }
                mtopStat.T1 = i;
                if (f.i2.compareAndSet(false, true)) {
                    HashSet hashSet = new HashSet();
                    hashSet.add("instanceId");
                    hashSet.add("accountSite");
                    hashSet.add("requestDomain");
                    hashSet.add("requestType");
                    hashSet.add("returnType");
                    hashSet.add("allTime");
                    e eVar = mtopStat.o1;
                    if (eVar != null) {
                        eVar.b("mtopsdk", "mtopH5Site", hashSet, null);
                    }
                }
                HashMap map = new HashMap();
                map.put("instanceId", mtopStat.c1);
                map.put("accountSite", mtopStat.Q1);
                map.put("requestDomain", mtopStat.R1);
                map.put("requestType", String.valueOf(mtopStat.S1));
                map.put("returnType", String.valueOf(mtopStat.T1));
                map.put("allTime", String.valueOf(mtopStat.V1 - mtopStat.U1));
                e eVar2 = mtopStat.o1;
                if (eVar2 != null) {
                    eVar2.a("mtopsdk", "mtopH5Site", map, null);
                }
            }
            return str3;
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ FutureTask a;

        public b(FutureTask futureTask) {
            this.a = futureTask;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.run();
        }
    }

    public static a a() {
        if (c == null) {
            synchronized (a.class) {
                try {
                    if (c == null) {
                        c = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    public static MtopExternalInstanceConfigsData.a b(String str, String str2) {
        BaseOutDo baseOutDo;
        MtopExternalInstanceConfigsData mtopExternalInstanceConfigsData;
        List<MtopExternalInstanceConfigsData.a> list;
        if (c3.e(str) && (baseOutDo = (BaseOutDo) JSON.parseObject(str, MtopExternalInstanceConfigsGetResponse.class)) != null && (mtopExternalInstanceConfigsData = (MtopExternalInstanceConfigsData) baseOutDo.getData()) != null && (list = mtopExternalInstanceConfigsData.externalInstanceConfigs) != null && list.size() > 0) {
            for (MtopExternalInstanceConfigsData.a aVar : mtopExternalInstanceConfigsData.externalInstanceConfigs) {
                if (aVar != null && TextUtils.equals(null, str2)) {
                    return aVar;
                }
            }
        }
        return null;
    }

    public final MtopExternalInstanceConfigsData.a c(Context context, String str, String str2, long j) {
        if (!c3.c(str)) {
            HashMap map = b;
            Future future = (Future) map.get(str);
            if (future == null || future.isDone()) {
                FutureTask futureTask = new FutureTask(new CallableC0127a(context, str, str2));
                mtopsdk.mtop.util.e.h(new b(futureTask));
                map.put(str, futureTask);
                try {
                    return j > 0 ? b((String) futureTask.get(j, TimeUnit.MILLISECONDS), str2) : b((String) futureTask.get(), str2);
                } catch (Throwable th) {
                    h.e(th, new StringBuilder("[getInstanceFromAccountSite] error ---"), "mtopsdk.InstanceConfigsManager", (String) null);
                }
            } else {
                try {
                    return b(j > 0 ? (String) future.get(j, TimeUnit.MILLISECONDS) : (String) future.get(), str2);
                } catch (Throwable th2) {
                    h.e(th2, new StringBuilder("[getInstanceFromAccountSite] error ---"), "mtopsdk.InstanceConfigsManager", (String) null);
                }
            }
        }
        return null;
    }
}
