package com.uc.webview.base.timing;

import com.uc.webview.base.annotations.Interface;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Interface
public interface ITimingTracer {

    @Interface
    public static final class Instance {
        public static final ITimingTracer get() {
            return a.f49269a;
        }
    }

    void mark(int i12);

    void mark(int i12, String str);

    void markBegin(int i12);

    void markEnd(int i12);
}
