package com.bumptech.glide.request;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface RequestCoordinator {

    public enum RequestState {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);

        private final boolean isComplete;

        RequestState(boolean z12) {
            this.isComplete = z12;
        }

        public boolean isComplete() {
            return this.isComplete;
        }
    }

    boolean a();

    RequestCoordinator b();

    boolean d(d dVar);

    boolean e(d dVar);

    void g(d dVar);

    void i(d dVar);

    boolean k(d dVar);
}
