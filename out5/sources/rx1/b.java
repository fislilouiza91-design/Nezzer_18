package rx1;

import android.content.Context;
import com.braintreepayments.api.c3;
import com.ut.device.UTDevice;
import eg1.j;
import java.util.HashMap;
import java.util.concurrent.FutureTask;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.util.e;
import org.android.agoo.common.Config;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {
    public static final HashMap a = new HashMap();
    public static final HashMap b = new HashMap();
    public static b c;

    public class a {
        public final FutureTask a;
        public String b;

        public a(FutureTask futureTask) {
            this.a = futureTask;
        }
    }

    public static String b(Context context) {
        String strB;
        HashMap map = b;
        if (map.isEmpty()) {
            strB = null;
        } else {
            strB = (String) map.get("utdid");
            TBSdkLog.g("mtopsdk.DeviceIDManager", null, "[getLocalUtdid] 从paramCacheMap获取到utdid " + strB);
        }
        if (c3.d(strB)) {
            strB = mtopsdk.xstate.b.b(null, "utdid");
        }
        if (c3.e(strB)) {
            Mtop mtopInstance = Mtop.instance("INNER", (Context) null);
            if (strB == null) {
                mtopInstance.getClass();
                return strB;
            }
            mtopInstance.d.l = strB;
            mtopsdk.xstate.b.f(null, "utdid", strB);
            return strB;
        }
        if (context == null) {
            if (TBSdkLog.h(TBSdkLog.LogEnable.WarnEnable)) {
                TBSdkLog.i("mtopsdk.DeviceIDManager", null, "[getLocalUtdid] Context is null,get Utdid failed");
            }
            return null;
        }
        String utdid = UTDevice.getUtdid(context);
        Mtop mtopInstance2 = Mtop.instance("INNER", (Context) null);
        if (utdid == null) {
            mtopInstance2.getClass();
            return utdid;
        }
        mtopInstance2.d.l = utdid;
        mtopsdk.xstate.b.f(null, "utdid", utdid);
        return utdid;
    }

    public static void c(Context context, String str, String str2) {
        if (context == null) {
            return;
        }
        mtopsdk.common.util.b.b().getClass();
        mtopsdk.common.util.b.c(context, "MtopConfigStore", "MTOPSDK_DEVICEID_STORE." + str, Config.KEY_DEVICE_TOKEN, str2);
        mtopsdk.common.util.b.b().getClass();
        mtopsdk.common.util.b.c(context, "MtopConfigStore", "MTOPSDK_DEVICEID_STORE." + str, "deviceId_created", "1");
        HashMap map = a;
        a aVar = (a) map.get(str);
        if (aVar == null) {
            aVar = new a(null);
        }
        aVar.b = str2;
        map.put(str, aVar);
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            StringBuilder sb = new StringBuilder(32);
            sb.append("[saveDeviceIdToStore] appkey=");
            sb.append(str);
            sb.append("; deviceId=");
            sb.append(str2);
            sb.append("; mCreated=1");
            TBSdkLog.g("mtopsdk.DeviceIDManager", null, sb.toString());
        }
    }

    public final void a(Context context, String str) {
        FutureTask futureTask;
        if (c3.c(str)) {
            TBSdkLog.d("mtopsdk.DeviceIDManager", null, "appkey is null,get DeviceId error");
            return;
        }
        HashMap map = a;
        a aVar = (a) map.get(str);
        if (aVar == null || (futureTask = aVar.a) == null || futureTask.isDone()) {
            FutureTask futureTask2 = new FutureTask(new rx1.a(this, context, str));
            e.h(new j(futureTask2, 1));
            map.put(str, new a(futureTask2));
        } else if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g("mtopsdk.DeviceIDManager", null, "[getDeviceID] appKey=" + str + " return mLastFuture");
        }
    }
}
