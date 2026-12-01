package com.alibaba.wireless.security.open.middletier.fc;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class FCAction {

    public enum FCMainAction {
        SUCCESS,
        FAIL,
        CANCEL,
        RETRY,
        TIMEOUT
    }

    public enum FCSubAction {
        WUA(1),
        NC(2),
        FL(4),
        LOGIN(8),
        DENY(16);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f15171a;

        FCSubAction(long j12) {
            this.f15171a = j12;
        }

        public long getValue() {
            return this.f15171a;
        }
    }
}
