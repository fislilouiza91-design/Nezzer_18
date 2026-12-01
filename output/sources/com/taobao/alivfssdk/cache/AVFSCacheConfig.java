package com.taobao.alivfssdk.cache;

import com.taobao.alivfssdk.utils.AVFSCacheLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AVFSCacheConfig {
    public long fileMemMaxSize;
    public Long limitSize;
    public long sqliteMemMaxSize;

    public static final class Builder {
        private long fileMemMaxSize;
        private long limitSize;
        private long sqliteMemMaxSize;

        public AVFSCacheConfig build() {
            return new AVFSCacheConfig(this);
        }

        public Builder fileMemMaxSize(long j12) {
            this.fileMemMaxSize = j12;
            return this;
        }

        public Builder limitSize(long j12) {
            this.limitSize = j12;
            return this;
        }

        public Builder sqliteMemMaxSize(long j12) {
            this.sqliteMemMaxSize = j12;
            return this;
        }

        private Builder() {
            this.limitSize = -1L;
            this.fileMemMaxSize = -1L;
            this.sqliteMemMaxSize = -1L;
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public static AVFSCacheConfig newDefaultConfig() {
        AVFSCacheConfig aVFSCacheConfig = new AVFSCacheConfig();
        aVFSCacheConfig.limitSize = 10485760L;
        aVFSCacheConfig.fileMemMaxSize = 0L;
        aVFSCacheConfig.sqliteMemMaxSize = 0L;
        return aVFSCacheConfig;
    }

    public void setConfig(AVFSCacheConfig aVFSCacheConfig) {
        if (aVFSCacheConfig.limitSize.longValue() >= 0) {
            this.limitSize = aVFSCacheConfig.limitSize;
        }
        long j12 = aVFSCacheConfig.fileMemMaxSize;
        if (j12 >= 0) {
            this.fileMemMaxSize = j12;
        }
        long j13 = aVFSCacheConfig.sqliteMemMaxSize;
        if (j13 >= 0) {
            this.sqliteMemMaxSize = j13;
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("AVFSCacheConfig{limitSize=");
        stringBuffer.append(AVFSCacheLog.bytesIntoHumanReadable(this.limitSize.longValue()));
        stringBuffer.append(", fileMemMaxSize=");
        stringBuffer.append(AVFSCacheLog.bytesIntoHumanReadable(this.fileMemMaxSize));
        stringBuffer.append(", sqliteMemMaxSize=");
        stringBuffer.append(AVFSCacheLog.bytesIntoHumanReadable(this.sqliteMemMaxSize));
        stringBuffer.append('}');
        return stringBuffer.toString();
    }

    public AVFSCacheConfig() {
        this.limitSize = -1L;
        this.fileMemMaxSize = -1L;
        this.sqliteMemMaxSize = -1L;
    }

    private AVFSCacheConfig(Builder builder) {
        this.limitSize = -1L;
        this.fileMemMaxSize = -1L;
        this.sqliteMemMaxSize = -1L;
        this.limitSize = Long.valueOf(builder.limitSize);
        this.fileMemMaxSize = builder.fileMemMaxSize;
        this.sqliteMemMaxSize = builder.sqliteMemMaxSize;
    }
}
