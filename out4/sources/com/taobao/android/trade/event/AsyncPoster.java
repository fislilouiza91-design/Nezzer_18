package com.taobao.android.trade.event;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class AsyncPoster implements Runnable {
    private final EventCenter eventCenter;
    private final PendingPostQueue queue = new PendingPostQueue();

    public AsyncPoster(EventCenter eventCenter) {
        this.eventCenter = eventCenter;
    }

    public void enqueue(Subscription subscription, Event event, EventCallback eventCallback) {
        this.queue.enqueue(PendingPost.obtainPendingPost(subscription, event, eventCallback));
        this.eventCenter.getExecutorService().execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        PendingPost pendingPostPoll = this.queue.poll();
        if (pendingPostPoll == null) {
            throw new IllegalStateException("No pending post available");
        }
        this.eventCenter.invokeSubscriber(pendingPostPoll);
    }
}
