package a4;

import anet.channel.util.ALog;
import com.taobao.orange.sync.NetworkInterceptor;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CopyOnWriteArrayList<b> f22a = new CopyOnWriteArrayList<>();

    public static void a(NetworkInterceptor networkInterceptor) {
        CopyOnWriteArrayList<b> copyOnWriteArrayList = f22a;
        if (copyOnWriteArrayList.contains(networkInterceptor)) {
            return;
        }
        copyOnWriteArrayList.add(networkInterceptor);
        ALog.f("anet.InterceptorManager", "[addInterceptor]", null, "interceptors", copyOnWriteArrayList.toString());
    }
}
