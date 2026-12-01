package com.taobao.android.trade.event;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class PendingPost {
    private static final List<PendingPost> pendingPostPool = new ArrayList();
    EventCallback callback;
    Event event;
    PendingPost next;
    Subscription subscription;

    private PendingPost(Event event, Subscription subscription, EventCallback eventCallback) {
        this.event = event;
        this.subscription = subscription;
        this.callback = eventCallback;
    }

    public static PendingPost obtainPendingPost(Subscription subscription, Event event, EventCallback eventCallback) {
        List<PendingPost> list = pendingPostPool;
        synchronized (list) {
            try {
                int size = list.size();
                if (size <= 0) {
                    return new PendingPost(event, subscription, eventCallback);
                }
                PendingPost pendingPostRemove = list.remove(size - 1);
                pendingPostRemove.event = event;
                pendingPostRemove.subscription = subscription;
                pendingPostRemove.callback = eventCallback;
                pendingPostRemove.next = null;
                return pendingPostRemove;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void releasePendingPost(PendingPost pendingPost) {
        pendingPost.event = null;
        pendingPost.subscription = null;
        pendingPost.callback = null;
        pendingPost.next = null;
        List<PendingPost> list = pendingPostPool;
        synchronized (list) {
            try {
                if (list.size() < 10000) {
                    list.add(pendingPost);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
