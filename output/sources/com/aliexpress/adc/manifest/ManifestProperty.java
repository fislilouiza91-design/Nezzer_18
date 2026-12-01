package com.aliexpress.adc.manifest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class ManifestProperty {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f15528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f15529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f15530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f15531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f15532e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f15533f = "network";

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
