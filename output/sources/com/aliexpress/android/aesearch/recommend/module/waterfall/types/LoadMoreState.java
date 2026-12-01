package com.aliexpress.android.aesearch.recommend.module.waterfall.types;

import com.aliexpress.framework.pojo.MailingAddress;
import com.aliexpress.w.counter.signup.model.StateEvent;
import kotlin.Metadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/aliexpress/android/aesearch/recommend/module/waterfall/types/LoadMoreState;", "", "(Ljava/lang/String;I)V", "IDLE", StateEvent.LOADING, "NO_MORE", MailingAddress.ADDRESS_STATUS_ERROR, "DISABLED", "harness-ae-recommend_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum LoadMoreState {
    IDLE,
    LOADING,
    NO_MORE,
    ERROR,
    DISABLED
}
