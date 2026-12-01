package zt1;

import androidx.annotation.NonNull;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.messagekit.base.network.MtopConnection;
import com.taobao.tao.powermsg.common.IPowerMsgCallback;
import com.taobao.tao.powermsg.common.IPowerMsgDispatcher;
import com.taobao.tao.powermsg.common.PowerMsgService;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import com.ugc.aaf.base.util.j;
import com.ugc.aaf.base.util.p;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c implements zt1.a {
    public static final HashMap<Integer, IPowerMsgDispatcher> a = new HashMap<>();

    public class a implements IPowerMsgCallback {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // com.taobao.tao.powermsg.common.IPowerMsgCallback
        public final void onResult(int i, Map<String, Object> map, Object... objArr) {
            LoginInfo loginInfoC;
            String string;
            j.j("UGCModule.PowerMsgMan", "powermsg subscribe return: " + i);
            String topic = this.a;
            i.f(topic, "topic");
            if (bu1.a.b == null) {
                bu1.a.b = Boolean.valueOf(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(OrangeConfig.getInstance().getConfig("live_powermsg_track", "track_disable", "false")));
            }
            Boolean bool = bu1.a.b;
            if (bool != null ? bool.booleanValue() : true) {
                return;
            }
            Properties properties = new Properties();
            properties.put("topic", topic);
            properties.put(MtopConnection.KEY_RESULT, Integer.valueOf(i));
            String str = "null";
            if (j61.a.b().k() && (loginInfoC = j61.a.b().c()) != null && (string = Long.valueOf(loginInfoC.memberSeq).toString()) != null) {
                str = string;
            }
            properties.put("memberSeq", str);
            long jCurrentTimeMillis = System.currentTimeMillis();
            bu1.a.a = jCurrentTimeMillis;
            properties.put("register_timestamp", Long.valueOf(jCurrentTimeMillis));
            properties.put("upload_all", Boolean.FALSE);
            ke.i.d("PowerMessage_register", properties);
        }
    }

    public class b implements IPowerMsgCallback {
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        @Override // com.taobao.tao.powermsg.common.IPowerMsgCallback
        public final void onResult(int i, Map<String, Object> map, Object... objArr) {
            LoginInfo loginInfoC;
            String string;
            j.j("UGCModule.PowerMsgMan", "powermsg unSubscribe return: " + i);
            String topic = this.a;
            i.f(topic, "topic");
            if (bu1.a.b == null) {
                bu1.a.b = Boolean.valueOf(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(OrangeConfig.getInstance().getConfig("live_powermsg_track", "track_disable", "false")));
            }
            Boolean bool = bu1.a.b;
            if (bool != null ? bool.booleanValue() : true) {
                return;
            }
            Properties properties = new Properties();
            properties.put("topic", topic);
            String str = "null";
            if (j61.a.b().k() && (loginInfoC = j61.a.b().c()) != null && (string = Long.valueOf(loginInfoC.memberSeq).toString()) != null) {
                str = string;
            }
            properties.put("memberSeq", str);
            properties.put("register_timestamp", Long.valueOf(bu1.a.a));
            properties.put("unregister_timestamp", Long.valueOf(System.currentTimeMillis()));
            properties.put("upload_all", Boolean.FALSE);
            ke.i.d("PowerMessage_unregister", properties);
            bu1.a.a = 0L;
        }
    }

    @Override // zt1.a
    public final void a(int i, @NonNull String str, String str2) {
        j.d("UGCModule.PowerMsgMan", "powermsg setMsgFetchMode ");
        PowerMsgService.setMsgFetchMode(i, str, 3);
        PowerMsgService.subscribe(i, str, str2, new a(str), new Object[0]);
    }

    @Override // zt1.a
    public final void b(int i, @NonNull String str, String str2) {
        PowerMsgService.unSubscribe(i, str, str2, new b(str), new Object[0]);
    }

    @Override // zt1.a
    public final void c(int i, String str, au1.b bVar) {
        yt1.a aVar = yt1.a.d;
        aVar.getClass();
        String strI = bu1.b.i(i, 12);
        if (aVar.a.containsKey(strI) || aVar.c.containsKey(strI)) {
            j.e("MessageDispatcher", "you've already added this msg type, can't add the same type+topic+bizCode to different parsers");
        } else {
            aVar.b.put(strI, bVar);
        }
    }

    @Override // zt1.a
    public final void d(int i) {
        yt1.b bVar = yt1.b.h;
        ScheduledFuture<?> scheduledFuture = bVar.d;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            bVar.d = null;
        }
        ScheduledFuture<?> scheduledFuture2 = bVar.e;
        if (scheduledFuture2 != null) {
            scheduledFuture2.cancel(true);
            bVar.e = null;
        }
        bVar.a.clear();
        HashMap<Integer, IPowerMsgDispatcher> map = a;
        map.remove(Integer.valueOf(i));
        yt1.a aVar = yt1.a.d;
        Iterator<Map.Entry<String, au1.b>> it = aVar.a.entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            if (!p.a(key)) {
                String[] strArrSplit = key.split("-");
                if (strArrSplit.length > 1 && strArrSplit[1].equals(String.valueOf(i))) {
                    it.remove();
                }
            }
        }
        Iterator<Map.Entry<String, au1.b>> it2 = aVar.b.entrySet().iterator();
        while (it2.hasNext()) {
            String key2 = it2.next().getKey();
            if (!p.a(key2)) {
                String[] strArrSplit2 = key2.split("-");
                if (strArrSplit2.length > 1 && strArrSplit2[1].equals(String.valueOf(i))) {
                    it2.remove();
                }
            }
        }
        Iterator<Map.Entry<String, au1.b>> it3 = aVar.c.entrySet().iterator();
        while (it3.hasNext()) {
            String key3 = it3.next().getKey();
            if (!p.a(key3)) {
                String[] strArrSplit3 = key3.split("-");
                if (strArrSplit3.length > 1 && strArrSplit3[1].equals(String.valueOf(i))) {
                    it3.remove();
                }
            }
        }
        map.keySet().isEmpty();
    }

    @Override // zt1.a
    public final void e(int i, String str, int i2, au1.b bVar) {
        yt1.a aVar = yt1.a.d;
        aVar.getClass();
        String strI = bu1.b.i(i, i2);
        if (aVar.a.containsKey(strI) || aVar.b.containsKey(strI)) {
            j.e("MessageDispatcher", "you've already added this msg type, can't add the same type+topic+bizCode to different parsers");
        } else {
            aVar.c.put(strI, bVar);
        }
    }

    @Override // zt1.a
    public final int f(int i) {
        HashMap<Integer, IPowerMsgDispatcher> map = a;
        IPowerMsgDispatcher dVar = map.get(Integer.valueOf(i));
        if (dVar == null) {
            dVar = new d(this);
            map.put(Integer.valueOf(i), dVar);
        }
        yt1.b bVar = yt1.b.h;
        ScheduledFuture<?> scheduledFuture = bVar.e;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = bVar.c;
        if (scheduledFuture == null) {
            bVar.e = scheduledThreadPoolExecutor.scheduleWithFixedDelay(bVar.f, 0L, 1000L, TimeUnit.MILLISECONDS);
        }
        if (bVar.d == null) {
            bVar.d = scheduledThreadPoolExecutor.scheduleWithFixedDelay(bVar.g, 0L, 500L, TimeUnit.MILLISECONDS);
        }
        int iRegisterDispatcher = PowerMsgService.registerDispatcher(i, dVar);
        j.d("UGCModule.PowerMsgMan", "powermsg registerDispatcher return: " + iRegisterDispatcher);
        return iRegisterDispatcher;
    }

    @Override // zt1.a
    public final void g() {
        yt1.a aVar = yt1.a.d;
        aVar.a.clear();
        aVar.b.clear();
        aVar.c.clear();
    }

    @Override // zt1.a
    public final void h(int i, String str, int i2, au1.d dVar) {
        yt1.a aVar = yt1.a.d;
        aVar.getClass();
        String strI = bu1.b.i(i, i2);
        if (aVar.b.containsKey(strI) || aVar.c.containsKey(strI)) {
            j.e("MessageDispatcher", "you've already added this msg type, can't add the same type+topic+bizCode to different parsers");
        } else {
            aVar.a.put(strI, dVar);
        }
    }
}
