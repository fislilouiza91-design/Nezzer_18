package com.alibaba.taffy.core.util.io;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public enum SizeUtil$SizeType {
    BYTES { // from class: com.alibaba.taffy.core.util.io.SizeUtil$SizeType.1
        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long floor(long j) {
            return j;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public SizeUtil$SizeType next() {
            return SizeUtil$SizeType.KB;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public SizeUtil$SizeType prev() {
            return null;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toBytes(long j) {
            return j;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toGB(long j) {
            return j * 1073741824;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toKB(long j) {
            return j * 1024;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toMB(long j) {
            return j * 1048576;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toPB(long j) {
            return j * 1125899906842624L;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toTB(long j) {
            return j * 1099511627776L;
        }
    },
    KB { // from class: com.alibaba.taffy.core.util.io.SizeUtil$SizeType.2
        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long floor(long j) {
            return j / 1024;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public SizeUtil$SizeType next() {
            return SizeUtil$SizeType.MB;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public SizeUtil$SizeType prev() {
            return SizeUtil$SizeType.BYTES;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toBytes(long j) {
            return j / 1024;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toGB(long j) {
            return j * 1048576;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toKB(long j) {
            return j;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toMB(long j) {
            return j * 1024;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toPB(long j) {
            return j * 1099511627776L;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toTB(long j) {
            return j * 1073741824;
        }
    },
    MB { // from class: com.alibaba.taffy.core.util.io.SizeUtil$SizeType.3
        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long floor(long j) {
            return (j / 1024) / 1024;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public SizeUtil$SizeType next() {
            return SizeUtil$SizeType.GB;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public SizeUtil$SizeType prev() {
            return SizeUtil$SizeType.KB;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toBytes(long j) {
            return (j / 1024) / 1024;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toGB(long j) {
            return j * 1024;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toKB(long j) {
            return j / 1024;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toMB(long j) {
            return j;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toPB(long j) {
            return j * 1073741824;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toTB(long j) {
            return j * 1048576;
        }
    },
    GB { // from class: com.alibaba.taffy.core.util.io.SizeUtil$SizeType.4
        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long floor(long j) {
            return ((j / 1024) / 1024) / 1024;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public SizeUtil$SizeType next() {
            return SizeUtil$SizeType.TB;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public SizeUtil$SizeType prev() {
            return SizeUtil$SizeType.MB;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toBytes(long j) {
            return ((j / 1024) / 1024) / 1024;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toGB(long j) {
            return j;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toKB(long j) {
            return (j / 1024) / 1024;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toMB(long j) {
            return j / 1024;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toPB(long j) {
            return j * 1048576;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toTB(long j) {
            return j * 1024;
        }
    },
    TB { // from class: com.alibaba.taffy.core.util.io.SizeUtil$SizeType.5
        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long floor(long j) {
            return (((j / 1024) / 1024) / 1024) / 1024;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public SizeUtil$SizeType next() {
            return SizeUtil$SizeType.PB;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public SizeUtil$SizeType prev() {
            return SizeUtil$SizeType.GB;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toBytes(long j) {
            return (((j / 1024) / 1024) / 1024) / 1024;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toGB(long j) {
            return j / 1024;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toKB(long j) {
            return ((j / 1024) / 1024) / 1024;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toMB(long j) {
            return (j / 1024) / 1024;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toPB(long j) {
            return j * 1024;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toTB(long j) {
            return j;
        }
    },
    PB { // from class: com.alibaba.taffy.core.util.io.SizeUtil$SizeType.6
        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long floor(long j) {
            return ((((j / 1024) / 1024) / 1024) / 1024) / 1024;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public SizeUtil$SizeType next() {
            return null;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public SizeUtil$SizeType prev() {
            return SizeUtil$SizeType.TB;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toBytes(long j) {
            return ((((j / 1024) / 1024) / 1024) / 1024) / 1024;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toGB(long j) {
            return (j / 1024) / 1024;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toKB(long j) {
            return (((j / 1024) / 1024) / 1024) / 1024;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toMB(long j) {
            return ((j / 1024) / 1024) / 1024;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toPB(long j) {
            return j;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toTB(long j) {
            return j / 1024;
        }
    };

    public long floor(long j) {
        throw new AbstractMethodError();
    }

    public SizeUtil$SizeType next() {
        throw new AbstractMethodError();
    }

    public SizeUtil$SizeType prev() {
        throw new AbstractMethodError();
    }

    public long toBytes(long j) {
        throw new AbstractMethodError();
    }

    public long toGB(long j) {
        throw new AbstractMethodError();
    }

    public long toKB(long j) {
        throw new AbstractMethodError();
    }

    public long toMB(long j) {
        throw new AbstractMethodError();
    }

    public long toPB(long j) {
        throw new AbstractMethodError();
    }

    public long toTB(long j) {
        throw new AbstractMethodError();
    }
}
