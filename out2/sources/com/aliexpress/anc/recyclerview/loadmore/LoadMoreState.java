package com.aliexpress.anc.recyclerview.loadmore;

import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/aliexpress/anc/recyclerview/loadmore/LoadMoreState;", InitSecurityBridge.BLANK_STRING, "state", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;II)V", "STATE_LOADING", "STATE_COMPLETE", "STATE_NO_MORE", "STATE_FAILURE", "STATE_DISABLE", "anc-recyclerview_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public enum LoadMoreState {
    STATE_LOADING(0),
    STATE_COMPLETE(1),
    STATE_NO_MORE(2),
    STATE_FAILURE(3),
    STATE_DISABLE(4);

    private final int state;

    LoadMoreState(int i) {
        this.state = i;
    }
}
