package com.taobao.tao.remotebusiness;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RequestPoolManager {
    private static ConcurrentHashMap<String, RequestPool> poolConcurrentHashMap = new ConcurrentHashMap<>();

    public interface Type {
        public static final String ANTI = "ANTI";
        public static final String AUTH = "AUTH";
        public static final String DEFAULT = "DEFAULT";
        public static final String SESSION = "SESSION";

        @Retention(RetentionPolicy.SOURCE)
        public @interface Definition {
        }
    }

    public static RequestPool getPool(String str) {
        RequestPool requestPool;
        RequestPool requestPool2 = poolConcurrentHashMap.get(str);
        if (requestPool2 != null) {
            return requestPool2;
        }
        synchronized (RequestPoolManager.class) {
            try {
                requestPool = poolConcurrentHashMap.get(str);
                if (requestPool == null) {
                    requestPool = new RequestPool();
                    poolConcurrentHashMap.put(str, requestPool);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return requestPool;
    }
}
