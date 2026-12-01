package com.taobao.android.trade.event;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class EventRegisterOption {
    private EventFilter eventFilter;
    private boolean useWeakReference;

    public static final class Builder {
        private EventFilter eventFilter;
        private boolean useWeakReference;

        public EventRegisterOption build() {
            return new EventRegisterOption(this);
        }

        public Builder withEventFilter(EventFilter eventFilter) {
            this.eventFilter = eventFilter;
            return this;
        }

        public Builder withUseWeakReference(boolean z12) {
            this.useWeakReference = z12;
            return this;
        }
    }

    public EventFilter getEventFilter() {
        return this.eventFilter;
    }

    public boolean isUseWeakReference() {
        return this.useWeakReference;
    }

    private EventRegisterOption(Builder builder) {
        this.useWeakReference = builder.useWeakReference;
        this.eventFilter = builder.eventFilter;
    }
}
