package com.alibaba.taffy.core.util.io;

import android.support.v4.media.session.PlaybackStateCompat;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public enum SizeUtil$SizeType {
    BYTES { // from class: com.alibaba.taffy.core.util.io.SizeUtil$SizeType.1
        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long floor(long j12) {
            return j12;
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
        public long toBytes(long j12) {
            return j12;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toGB(long j12) {
            return j12 * 1073741824;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toKB(long j12) {
            return j12 * PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toMB(long j12) {
            return j12 * PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toPB(long j12) {
            return j12 * 1125899906842624L;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toTB(long j12) {
            return j12 * 1099511627776L;
        }
    },
    KB { // from class: com.alibaba.taffy.core.util.io.SizeUtil$SizeType.2
        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long floor(long j12) {
            return j12 / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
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
        public long toBytes(long j12) {
            return j12 / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toGB(long j12) {
            return j12 * PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toKB(long j12) {
            return j12;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toMB(long j12) {
            return j12 * PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toPB(long j12) {
            return j12 * 1099511627776L;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toTB(long j12) {
            return j12 * 1073741824;
        }
    },
    MB { // from class: com.alibaba.taffy.core.util.io.SizeUtil$SizeType.3
        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long floor(long j12) {
            return (j12 / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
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
        public long toBytes(long j12) {
            return (j12 / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toGB(long j12) {
            return j12 * PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toKB(long j12) {
            return j12 / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toMB(long j12) {
            return j12;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toPB(long j12) {
            return j12 * 1073741824;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toTB(long j12) {
            return j12 * PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        }
    },
    GB { // from class: com.alibaba.taffy.core.util.io.SizeUtil$SizeType.4
        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long floor(long j12) {
            return ((j12 / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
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
        public long toBytes(long j12) {
            return ((j12 / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toGB(long j12) {
            return j12;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toKB(long j12) {
            return (j12 / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toMB(long j12) {
            return j12 / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toPB(long j12) {
            return j12 * PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toTB(long j12) {
            return j12 * PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
    },
    TB { // from class: com.alibaba.taffy.core.util.io.SizeUtil$SizeType.5
        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long floor(long j12) {
            return (((j12 / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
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
        public long toBytes(long j12) {
            return (((j12 / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toGB(long j12) {
            return j12 / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toKB(long j12) {
            return ((j12 / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toMB(long j12) {
            return (j12 / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toPB(long j12) {
            return j12 * PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toTB(long j12) {
            return j12;
        }
    },
    PB { // from class: com.alibaba.taffy.core.util.io.SizeUtil$SizeType.6
        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long floor(long j12) {
            return ((((j12 / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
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
        public long toBytes(long j12) {
            return ((((j12 / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toGB(long j12) {
            return (j12 / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toKB(long j12) {
            return (((j12 / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toMB(long j12) {
            return ((j12 / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toPB(long j12) {
            return j12;
        }

        @Override // com.alibaba.taffy.core.util.io.SizeUtil$SizeType
        public long toTB(long j12) {
            return j12 / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
    };

    public long floor(long j12) {
        throw new AbstractMethodError();
    }

    public SizeUtil$SizeType next() {
        throw new AbstractMethodError();
    }

    public SizeUtil$SizeType prev() {
        throw new AbstractMethodError();
    }

    public long toBytes(long j12) {
        throw new AbstractMethodError();
    }

    public long toGB(long j12) {
        throw new AbstractMethodError();
    }

    public long toKB(long j12) {
        throw new AbstractMethodError();
    }

    public long toMB(long j12) {
        throw new AbstractMethodError();
    }

    public long toPB(long j12) {
        throw new AbstractMethodError();
    }

    public long toTB(long j12) {
        throw new AbstractMethodError();
    }
}
