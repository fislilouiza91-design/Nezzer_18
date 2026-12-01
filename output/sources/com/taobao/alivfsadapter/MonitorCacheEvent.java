package com.taobao.alivfsadapter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MonitorCacheEvent {
    public static final String CACHE_FILE = "file";
    public static final String CACHE_MMAP = "mmap";
    public static final String CACHE_SQL = "sql";
    public static final String OPERATION_READ = "read";
    public static final String OPERATION_WRITE = "write";
    public static final String RESOURCE_OBJECT = "object";
    public static final String RESOURCE_STREAM = "stream";
    public final String cache;
    public long diskTime;
    public int errorCode;
    public String errorMessage;
    public Exception exception;
    public boolean hitMemory;
    public final boolean memoryCache;
    public final String moduleName;
    public String operation;

    public static final class Builder {
        private final String cache;
        private long diskTime;
        private int errorCode;
        private String errorMessage;
        private Exception exception;
        private boolean hitMemory;
        private final boolean memoryCache;
        private final String moduleName;
        private String operation;

        public MonitorCacheEvent build() {
            return new MonitorCacheEvent(this);
        }

        public Builder diskTime(long j12) {
            this.diskTime = j12;
            return this;
        }

        public Builder errorCode(int i12) {
            this.errorCode = i12;
            return this;
        }

        public Builder errorMessage(String str) {
            this.errorMessage = str;
            return this;
        }

        public Builder exception(Exception exc) {
            this.exception = exc;
            return this;
        }

        public Builder hitMemory(boolean z12) {
            this.hitMemory = z12;
            return this;
        }

        public Builder operation(String str) {
            this.operation = str;
            return this;
        }

        private Builder(String str, String str2, boolean z12) {
            this.moduleName = str;
            this.cache = str2;
            this.memoryCache = z12;
        }
    }

    public static Builder newBuilder(String str, String str2, boolean z12) {
        return new Builder(str, str2, z12);
    }

    private MonitorCacheEvent(Builder builder) {
        this.moduleName = builder.moduleName;
        this.cache = builder.cache;
        this.exception = builder.exception;
        this.errorMessage = builder.errorMessage;
        this.errorCode = builder.errorCode;
        this.operation = builder.operation;
        this.memoryCache = builder.memoryCache;
        this.hitMemory = builder.hitMemory;
        this.diskTime = builder.diskTime;
    }
}
