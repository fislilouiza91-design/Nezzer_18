package com.taobao.android.trade.event;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class Subscription {
    volatile boolean active = true;
    private final int eventId;
    private final EventFilter filter;
    private final EventSubscriber subscriber;
    private final WeakReference<EventSubscriber> weakSubscriber;

    public Subscription(int i12, EventSubscriber eventSubscriber, EventFilter eventFilter, boolean z12) {
        this.eventId = i12;
        this.filter = eventFilter;
        if (z12) {
            this.subscriber = null;
            this.weakSubscriber = new WeakReference<>(eventSubscriber);
        } else {
            this.subscriber = eventSubscriber;
            this.weakSubscriber = null;
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof Subscription) {
            Subscription subscription = (Subscription) obj;
            if (this.subscriber == subscription.subscriber && this.eventId == subscription.eventId) {
                return true;
            }
        }
        return false;
    }

    public EventFilter getFilter() {
        return this.filter;
    }

    public EventSubscriber getSubscriber() {
        EventSubscriber eventSubscriber = this.subscriber;
        if (eventSubscriber != null) {
            return eventSubscriber;
        }
        WeakReference<EventSubscriber> weakReference = this.weakSubscriber;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public int hashCode() {
        return this.subscriber.hashCode();
    }
}
