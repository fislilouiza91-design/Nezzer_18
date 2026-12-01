package com.taobao.android.trade.event;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class BackgroundPoster implements Runnable {
    private final EventCenter eventCenter;
    private volatile boolean executorRunning;
    private final PendingPostQueue queue = new PendingPostQueue();

    public BackgroundPoster(EventCenter eventCenter) {
        this.eventCenter = eventCenter;
    }

    public void enqueue(Subscription subscription, Event event, EventCallback eventCallback) {
        PendingPost pendingPostObtainPendingPost = PendingPost.obtainPendingPost(subscription, event, eventCallback);
        synchronized (this) {
            try {
                this.queue.enqueue(pendingPostObtainPendingPost);
                if (!this.executorRunning) {
                    this.executorRunning = true;
                    this.eventCenter.getExecutorService().execute(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            try {
                try {
                    PendingPost pendingPostPoll = this.queue.poll(1000);
                    if (pendingPostPoll == null) {
                        synchronized (this) {
                            pendingPostPoll = this.queue.poll();
                            if (pendingPostPoll == null) {
                                this.executorRunning = false;
                                this.executorRunning = false;
                                return;
                            }
                        }
                    }
                    this.eventCenter.invokeSubscriber(pendingPostPoll);
                } catch (InterruptedException unused) {
                    Thread.currentThread().getName();
                    this.executorRunning = false;
                    return;
                }
            } catch (Throwable th) {
                this.executorRunning = false;
                throw th;
            }
        }
    }
}
