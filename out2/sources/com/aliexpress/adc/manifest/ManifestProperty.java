package com.aliexpress.adc.manifest;

import com.aliexpress.app.init.tasks.InitSecurityBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class ManifestProperty {
    public long a;
    public long b;
    public long c;
    public long d;
    public String e = InitSecurityBridge.BLANK_STRING;
    public String f = FetchType.NETWORK;

    public @interface CacheType {
        public static final int EXPIRED = 2;
        public static final int HIT = 1;
        public static final int UNHIT = 0;
    }

    public @interface FetchType {
        public static final String CACHE = "cache";
        public static final String CONFIG = "config";
        public static final String DEFAULT = "default";
        public static final String NETWORK = "network";
        public static final String UPDATE = "update";
    }
}
