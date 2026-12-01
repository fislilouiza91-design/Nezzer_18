package com.taobao.process.interaction.extension;

import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface Action {

    public interface Complete<T> extends Action {
        void onComplete(T t7);
    }

    public interface Exception extends Action {
        void onException(Extension extension, Throwable th2);
    }

    public interface Interrupt extends Action {
        void onInterrupt(Extension extension);
    }

    public interface Progress<T> extends Action {
        void onProgress(Extension extension, T t7);
    }

    public interface Start extends Action {
        void onStart(List<Extension> list);
    }
}
