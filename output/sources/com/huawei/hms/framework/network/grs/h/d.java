package com.huawei.hms.framework.network.grs.h;

import android.os.SystemClock;
import com.huawei.hms.framework.common.Logger;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, a> f47168a = new ConcurrentHashMap(16);

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f47169a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f47170b;

        public a(long j12, long j13) {
            this.f47169a = j12;
            this.f47170b = j13;
        }

        public boolean a() {
            return SystemClock.elapsedRealtime() - this.f47170b <= this.f47169a;
        }
    }

    public static a a(String str) {
        StringBuilder sb2 = new StringBuilder("map size of get is before: ");
        Map<String, a> map = f47168a;
        sb2.append(map.size());
        Logger.v("RequestUtil", sb2.toString());
        a aVar = map.get(str);
        Logger.v("RequestUtil", "map size of get is after: " + map.size());
        return aVar;
    }

    public static void a(String str, a aVar) {
        StringBuilder sb2 = new StringBuilder("map size of put is before: ");
        Map<String, a> map = f47168a;
        sb2.append(map.size());
        Logger.v("RequestUtil", sb2.toString());
        map.put(str, aVar);
        Logger.v("RequestUtil", "map size of put is after: " + map.size());
    }
}
