package zt1;

import androidx.annotation.NonNull;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.aliexpress.module.windvane.plugin.AEPop;
import com.taobao.orange.OrangeConfig;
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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap<Integer, IPowerMsgDispatcher> f75671a = new HashMap<>();

    public class a implements IPowerMsgCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f75672a;

        public a(String str) {
            this.f75672a = str;
        }

        @Override // com.taobao.tao.powermsg.common.IPowerMsgCallback
        public final void onResult(int i12, Map<String, Object> map, Object... objArr) {
            LoginInfo loginInfoC;
            String string;
            j.j("UGCModule.PowerMsgMan", "powermsg subscribe return: " + i12);
            String topic = this.f75672a;
            i.f(topic, "topic");
            if (bu1.a.f6157b == null) {
                bu1.a.f6157b = Boolean.valueOf(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(OrangeConfig.getInstance().getConfig("live_powermsg_track", "track_disable", "false")));
            }
            Boolean bool = bu1.a.f6157b;
            if (bool != null ? bool.booleanValue() : true) {
                return;
            }
            Properties properties = new Properties();
            properties.put("topic", topic);
            properties.put("result", Integer.valueOf(i12));
            String str = "null";
            if (j61.a.b().k() && (loginInfoC = j61.a.b().c()) != null && (string = Long.valueOf(loginInfoC.memberSeq).toString()) != null) {
                str = string;
            }
            properties.put(AEPop.POP_MEMBERSEQ, str);
            long jCurrentTimeMillis = System.currentTimeMillis();
            bu1.a.f6156a = jCurrentTimeMillis;
            properties.put("register_timestamp", Long.valueOf(jCurrentTimeMillis));
            properties.put("upload_all", Boolean.FALSE);
            ke.i.d("PowerMessage_register", properties);
        }
    }

    public class b implements IPowerMsgCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f75673a;

        public b(String str) {
            this.f75673a = str;
        }

        @Override // com.taobao.tao.powermsg.common.IPowerMsgCallback
        public final void onResult(int i12, Map<String, Object> map, Object... objArr) {
            LoginInfo loginInfoC;
            String string;
            j.j("UGCModule.PowerMsgMan", "powermsg unSubscribe return: " + i12);
            String topic = this.f75673a;
            i.f(topic, "topic");
            if (bu1.a.f6157b == null) {
                bu1.a.f6157b = Boolean.valueOf(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(OrangeConfig.getInstance().getConfig("live_powermsg_track", "track_disable", "false")));
            }
            Boolean bool = bu1.a.f6157b;
            if (bool != null ? bool.booleanValue() : true) {
                return;
            }
            Properties properties = new Properties();
            properties.put("topic", topic);
            String str = "null";
            if (j61.a.b().k() && (loginInfoC = j61.a.b().c()) != null && (string = Long.valueOf(loginInfoC.memberSeq).toString()) != null) {
                str = string;
            }
            properties.put(AEPop.POP_MEMBERSEQ, str);
            properties.put("register_timestamp", Long.valueOf(bu1.a.f6156a));
            properties.put("unregister_timestamp", Long.valueOf(System.currentTimeMillis()));
            properties.put("upload_all", Boolean.FALSE);
            ke.i.d("PowerMessage_unregister", properties);
            bu1.a.f6156a = 0L;
        }
    }

    @Override // zt1.a
    public final void a(int i12, @NonNull String str, String str2) {
        j.d("UGCModule.PowerMsgMan", "powermsg setMsgFetchMode ");
        PowerMsgService.setMsgFetchMode(i12, str, 3);
        PowerMsgService.subscribe(i12, str, str2, new a(str), new Object[0]);
    }

    @Override // zt1.a
    public final void b(int i12, @NonNull String str, String str2) {
        PowerMsgService.unSubscribe(i12, str, str2, new b(str), new Object[0]);
    }

    @Override // zt1.a
    public final void c(int i12, String str, au1.b bVar) {
        yt1.a aVar = yt1.a.f74882d;
        aVar.getClass();
        String strI = bu1.b.i(i12, 12);
        if (aVar.f74883a.containsKey(strI) || aVar.f74885c.containsKey(strI)) {
            j.e("MessageDispatcher", "you've already added this msg type, can't add the same type+topic+bizCode to different parsers");
        } else {
            aVar.f74884b.put(strI, bVar);
        }
    }

    @Override // zt1.a
    public final void d(int i12) {
        yt1.b bVar = yt1.b.f74886h;
        ScheduledFuture<?> scheduledFuture = bVar.f74890d;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            bVar.f74890d = null;
        }
        ScheduledFuture<?> scheduledFuture2 = bVar.f74891e;
        if (scheduledFuture2 != null) {
            scheduledFuture2.cancel(true);
            bVar.f74891e = null;
        }
        bVar.f74887a.clear();
        HashMap<Integer, IPowerMsgDispatcher> map = f75671a;
        map.remove(Integer.valueOf(i12));
        yt1.a aVar = yt1.a.f74882d;
        Iterator<Map.Entry<String, au1.b>> it = aVar.f74883a.entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            if (!p.a(key)) {
                String[] strArrSplit = key.split("-");
                if (strArrSplit.length > 1 && strArrSplit[1].equals(String.valueOf(i12))) {
                    it.remove();
                }
            }
        }
        Iterator<Map.Entry<String, au1.b>> it2 = aVar.f74884b.entrySet().iterator();
        while (it2.hasNext()) {
            String key2 = it2.next().getKey();
            if (!p.a(key2)) {
                String[] strArrSplit2 = key2.split("-");
                if (strArrSplit2.length > 1 && strArrSplit2[1].equals(String.valueOf(i12))) {
                    it2.remove();
                }
            }
        }
        Iterator<Map.Entry<String, au1.b>> it3 = aVar.f74885c.entrySet().iterator();
        while (it3.hasNext()) {
            String key3 = it3.next().getKey();
            if (!p.a(key3)) {
                String[] strArrSplit3 = key3.split("-");
                if (strArrSplit3.length > 1 && strArrSplit3[1].equals(String.valueOf(i12))) {
                    it3.remove();
                }
            }
        }
        map.keySet().isEmpty();
    }

    @Override // zt1.a
    public final void e(int i12, String str, int i13, au1.b bVar) {
        yt1.a aVar = yt1.a.f74882d;
        aVar.getClass();
        String strI = bu1.b.i(i12, i13);
        if (aVar.f74883a.containsKey(strI) || aVar.f74884b.containsKey(strI)) {
            j.e("MessageDispatcher", "you've already added this msg type, can't add the same type+topic+bizCode to different parsers");
        } else {
            aVar.f74885c.put(strI, bVar);
        }
    }

    @Override // zt1.a
    public final int f(int i12) {
        HashMap<Integer, IPowerMsgDispatcher> map = f75671a;
        IPowerMsgDispatcher dVar = map.get(Integer.valueOf(i12));
        if (dVar == null) {
            dVar = new d(this);
            map.put(Integer.valueOf(i12), dVar);
        }
        yt1.b bVar = yt1.b.f74886h;
        ScheduledFuture<?> scheduledFuture = bVar.f74891e;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = bVar.f74889c;
        if (scheduledFuture == null) {
            bVar.f74891e = scheduledThreadPoolExecutor.scheduleWithFixedDelay(bVar.f74892f, 0L, 1000L, TimeUnit.MILLISECONDS);
        }
        if (bVar.f74890d == null) {
            bVar.f74890d = scheduledThreadPoolExecutor.scheduleWithFixedDelay(bVar.f74893g, 0L, 500L, TimeUnit.MILLISECONDS);
        }
        int iRegisterDispatcher = PowerMsgService.registerDispatcher(i12, dVar);
        j.d("UGCModule.PowerMsgMan", "powermsg registerDispatcher return: " + iRegisterDispatcher);
        return iRegisterDispatcher;
    }

    @Override // zt1.a
    public final void g() {
        yt1.a aVar = yt1.a.f74882d;
        aVar.f74883a.clear();
        aVar.f74884b.clear();
        aVar.f74885c.clear();
    }

    @Override // zt1.a
    public final void h(int i12, String str, int i13, au1.d dVar) {
        yt1.a aVar = yt1.a.f74882d;
        aVar.getClass();
        String strI = bu1.b.i(i12, i13);
        if (aVar.f74884b.containsKey(strI) || aVar.f74885c.containsKey(strI)) {
            j.e("MessageDispatcher", "you've already added this msg type, can't add the same type+topic+bizCode to different parsers");
        } else {
            aVar.f74883a.put(strI, dVar);
        }
    }
}
