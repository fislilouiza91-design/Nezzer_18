package com.taobao.android.trade.event;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class HandlerPoster extends Handler {
    private final EventCenter eventCenter;
    private boolean handlerActive;
    private final int maxMillisInsideHandleMessage;
    private final PendingPostQueue queue;

    public HandlerPoster(EventCenter eventCenter, Looper looper, int i) {
        super(looper);
        this.eventCenter = eventCenter;
        this.maxMillisInsideHandleMessage = i;
        this.queue = new PendingPostQueue();
    }

    public void enqueue(Subscription subscription, Event event, EventCallback eventCallback) {
        PendingPost pendingPostObtainPendingPost = PendingPost.obtainPendingPost(subscription, event, eventCallback);
        synchronized (this) {
            try {
                this.queue.enqueue(pendingPostObtainPendingPost);
                if (!this.handlerActive) {
                    this.handlerActive = true;
                    if (!sendMessage(obtainMessage())) {
                        throw new RuntimeException("Could not send handler message");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            do {
                PendingPost pendingPostPoll = this.queue.poll();
                if (pendingPostPoll == null) {
                    synchronized (this) {
                        pendingPostPoll = this.queue.poll();
                        if (pendingPostPoll == null) {
                            this.handlerActive = false;
                            return;
                        }
                    }
                }
                this.eventCenter.invokeSubscriber(pendingPostPoll);
            } while (SystemClock.uptimeMillis() - jUptimeMillis < this.maxMillisInsideHandleMessage);
            if (!sendMessage(obtainMessage())) {
                throw new RuntimeException("Could not send handler message");
            }
            this.handlerActive = true;
        } catch (Throwable th) {
            this.handlerActive = false;
            throw th;
        }
    }
}
