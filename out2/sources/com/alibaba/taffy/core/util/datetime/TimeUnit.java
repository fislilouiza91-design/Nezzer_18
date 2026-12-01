package com.alibaba.taffy.core.util.datetime;

import java.util.TimeZone;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public enum TimeUnit {
    SECOND { // from class: com.alibaba.taffy.core.util.datetime.TimeUnit.1
        @Override // com.alibaba.taffy.core.util.datetime.TimeUnit
        public int distance(long j, long j2) {
            return (int) ((j2 - j) / TimeUnit.C0);
        }

        @Override // com.alibaba.taffy.core.util.datetime.TimeUnit
        public long floor(long j, long j2) {
            return (((j - j2) / TimeUnit.C0) * TimeUnit.C0) + j2;
        }

        @Override // com.alibaba.taffy.core.util.datetime.TimeUnit
        public long next(long j, int i) {
            return (((long) i) * TimeUnit.C0) + j;
        }

        @Override // com.alibaba.taffy.core.util.datetime.TimeUnit
        public long toMillis() {
            return TimeUnit.C0;
        }

        @Override // com.alibaba.taffy.core.util.datetime.TimeUnit
        public long toMillis(int i) {
            return ((long) i) * TimeUnit.C0;
        }
    },
    MINUTE { // from class: com.alibaba.taffy.core.util.datetime.TimeUnit.2
        @Override // com.alibaba.taffy.core.util.datetime.TimeUnit
        public int distance(long j, long j2) {
            return (int) ((j2 - j) / TimeUnit.C1);
        }

        @Override // com.alibaba.taffy.core.util.datetime.TimeUnit
        public long floor(long j, long j2) {
            return (((j - j2) / TimeUnit.C1) * TimeUnit.C1) + j2;
        }

        @Override // com.alibaba.taffy.core.util.datetime.TimeUnit
        public long next(long j, int i) {
            return (((long) i) * TimeUnit.C1) + j;
        }

        @Override // com.alibaba.taffy.core.util.datetime.TimeUnit
        public long toMillis() {
            return TimeUnit.C1;
        }

        @Override // com.alibaba.taffy.core.util.datetime.TimeUnit
        public long toMillis(int i) {
            return ((long) i) * TimeUnit.C1;
        }
    },
    HOUR { // from class: com.alibaba.taffy.core.util.datetime.TimeUnit.3
        @Override // com.alibaba.taffy.core.util.datetime.TimeUnit
        public int distance(long j, long j2) {
            return (int) ((j2 - j) / TimeUnit.C2);
        }

        @Override // com.alibaba.taffy.core.util.datetime.TimeUnit
        public long floor(long j, long j2) {
            return (((j - j2) / TimeUnit.C2) * TimeUnit.C2) + j2;
        }

        @Override // com.alibaba.taffy.core.util.datetime.TimeUnit
        public long next(long j, int i) {
            return (((long) i) * TimeUnit.C2) + j;
        }

        @Override // com.alibaba.taffy.core.util.datetime.TimeUnit
        public long toMillis() {
            return TimeUnit.C2;
        }

        @Override // com.alibaba.taffy.core.util.datetime.TimeUnit
        public long toMillis(int i) {
            return ((long) i) * TimeUnit.C2;
        }
    },
    DAY { // from class: com.alibaba.taffy.core.util.datetime.TimeUnit.4
        @Override // com.alibaba.taffy.core.util.datetime.TimeUnit
        public int distance(long j, long j2) {
            return (int) ((j2 - j) / TimeUnit.C3);
        }

        @Override // com.alibaba.taffy.core.util.datetime.TimeUnit
        public long floor(long j, long j2) {
            long j3 = j2 - TimeUnit.RAW_OFFSET;
            return (((j - j3) / TimeUnit.C3) * TimeUnit.C3) + j3;
        }

        @Override // com.alibaba.taffy.core.util.datetime.TimeUnit
        public long next(long j, int i) {
            return (((long) i) * TimeUnit.C3) + j;
        }

        @Override // com.alibaba.taffy.core.util.datetime.TimeUnit
        public long toMillis() {
            return TimeUnit.C3;
        }

        @Override // com.alibaba.taffy.core.util.datetime.TimeUnit
        public long toMillis(int i) {
            return ((long) i) * TimeUnit.C3;
        }
    },
    MONTH { // from class: com.alibaba.taffy.core.util.datetime.TimeUnit.5
        @Override // com.alibaba.taffy.core.util.datetime.TimeUnit
        public int distance(long j, long j2) {
            return (int) ((j2 - j) / TimeUnit.C4);
        }

        @Override // com.alibaba.taffy.core.util.datetime.TimeUnit
        public long floor(long j, long j2) {
            return (((j - j2) / TimeUnit.C4) * TimeUnit.C4) + j2;
        }

        @Override // com.alibaba.taffy.core.util.datetime.TimeUnit
        public long next(long j, int i) {
            return (((long) i) * TimeUnit.C4) + j;
        }

        @Override // com.alibaba.taffy.core.util.datetime.TimeUnit
        public long toMillis() {
            return TimeUnit.C4;
        }

        @Override // com.alibaba.taffy.core.util.datetime.TimeUnit
        public long toMillis(int i) {
            return ((long) i) * TimeUnit.C4;
        }
    },
    YEAR { // from class: com.alibaba.taffy.core.util.datetime.TimeUnit.6
        @Override // com.alibaba.taffy.core.util.datetime.TimeUnit
        public int distance(long j, long j2) {
            return (int) ((j2 - j) / TimeUnit.C5);
        }

        @Override // com.alibaba.taffy.core.util.datetime.TimeUnit
        public long floor(long j, long j2) {
            return (((j - j2) / TimeUnit.C5) * TimeUnit.C5) + j2;
        }

        @Override // com.alibaba.taffy.core.util.datetime.TimeUnit
        public long next(long j, int i) {
            return (((long) i) * TimeUnit.C5) + j;
        }

        @Override // com.alibaba.taffy.core.util.datetime.TimeUnit
        public long toMillis() {
            return TimeUnit.C5;
        }

        @Override // com.alibaba.taffy.core.util.datetime.TimeUnit
        public long toMillis(int i) {
            return ((long) i) * TimeUnit.C5;
        }
    };

    private static final long C0 = 1000;
    private static final long C1 = 60000;
    private static final long C2 = 3600000;
    private static final long C3 = 86400000;
    private static final long C4 = 2592000000L;
    private static final long C5 = 946080000000L;
    private static final long RAW_OFFSET = TimeZone.getDefault().getRawOffset();

    public int distance(long j, long j2) {
        throw new AbstractMethodError();
    }

    public long floor(long j, long j2) {
        throw new AbstractMethodError();
    }

    public long next(long j, int i) {
        throw new AbstractMethodError();
    }

    public long toMillis() {
        throw new AbstractMethodError();
    }

    public long toMillis(int i) {
        throw new AbstractMethodError();
    }
}
