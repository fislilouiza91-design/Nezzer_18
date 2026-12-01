package com.google.android.datatransport.runtime.firebase.transport;

import com.google.firebase.encoders.proto.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class LogEventDropped {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f43002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Reason f43003b;

    public enum Reason implements b {
        REASON_UNKNOWN(0),
        MESSAGE_TOO_OLD(1),
        CACHE_FULL(2),
        PAYLOAD_TOO_BIG(3),
        MAX_RETRIES_REACHED(4),
        INVALID_PAYLOD(5),
        SERVER_ERROR(6);

        private final int number_;

        Reason(int i12) {
            this.number_ = i12;
        }

        @Override // com.google.firebase.encoders.proto.b
        public int getNumber() {
            return this.number_;
        }
    }

    static {
        Reason reason = Reason.REASON_UNKNOWN;
    }

    public LogEventDropped(long j12, Reason reason) {
        this.f43002a = j12;
        this.f43003b = reason;
    }
}
