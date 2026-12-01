package yh;

import android.net.Uri;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import anet.channel.session.h;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile c f17332f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f17333a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f17334b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f17335c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f17336d = new ConcurrentHashMap(128);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f17337e = new ConcurrentHashMap(128);

    public static c b() {
        if (f17332f == null) {
            synchronized (c.class) {
                try {
                    if (f17332f == null) {
                        f17332f = new c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f17332f;
    }

    public static String c(String str) {
        Uri uri = Uri.parse(str);
        if (!uri.isHierarchical()) {
            return str;
        }
        String str2 = uri.getHost() + uri.getPath();
        return str2.endsWith(WVUtils.URL_SEPARATOR) ? h.b(1, 0, str2) : str2;
    }

    public final HashMap a() {
        HashMap map = new HashMap();
        ConcurrentHashMap concurrentHashMap = this.f17335c;
        Iterator it = concurrentHashMap.keySet().iterator();
        int iIntValue = 0;
        int iIntValue2 = 0;
        while (it.hasNext()) {
            iIntValue2 += ((Integer) this.f17334b.get((String) it.next())).intValue();
        }
        map.put("sizeByHostPath", Integer.valueOf(iIntValue2));
        ConcurrentHashMap concurrentHashMap2 = this.f17336d;
        Iterator it2 = concurrentHashMap2.keySet().iterator();
        int iIntValue3 = 0;
        while (it2.hasNext()) {
            iIntValue3 += ((Integer) concurrentHashMap2.get((String) it2.next())).intValue();
        }
        map.put("sizeByJSModule", Integer.valueOf(iIntValue3));
        for (String str : concurrentHashMap.keySet()) {
            Iterator it3 = ((Map) concurrentHashMap.get(str)).keySet().iterator();
            while (it3.hasNext()) {
                iIntValue += ((Integer) ((Map) concurrentHashMap.get(str)).get((String) it3.next())).intValue();
            }
        }
        map.put("sizeEachByHostPath", Integer.valueOf(iIntValue));
        return map;
    }
}
