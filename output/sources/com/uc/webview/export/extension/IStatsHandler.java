package com.uc.webview.export.extension;

import com.uc.webview.base.IExtender;
import com.uc.webview.base.annotations.Api;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public abstract class IStatsHandler implements IExtender {

    @Api
    public static final class Instance {
        private static volatile IStatsHandler sInstance;

        public static IStatsHandler get() {
            return sInstance;
        }

        public static void set(IStatsHandler iStatsHandler) {
            sInstance = iStatsHandler;
        }
    }

    @Override // com.uc.webview.base.IExtender
    public Object invoke(int i12, Object[] objArr) {
        return null;
    }

    public abstract boolean stat(String str);
}
