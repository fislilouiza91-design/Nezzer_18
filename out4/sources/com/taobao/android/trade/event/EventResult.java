package com.taobao.android.trade.event;

import android.os.Bundle;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface EventResult {
    public static final EventResult SUCCESS = new EventResult() { // from class: com.taobao.android.trade.event.EventResult.1
        @Override // com.taobao.android.trade.event.EventResult
        public Bundle getData() {
            return null;
        }

        @Override // com.taobao.android.trade.event.EventResult
        public boolean isSuccess() {
            return true;
        }
    };
    public static final EventResult FAILURE = new EventResult() { // from class: com.taobao.android.trade.event.EventResult.2
        @Override // com.taobao.android.trade.event.EventResult
        public Bundle getData() {
            return null;
        }

        @Override // com.taobao.android.trade.event.EventResult
        public boolean isSuccess() {
            return false;
        }
    };

    Bundle getData();

    boolean isSuccess();
}
