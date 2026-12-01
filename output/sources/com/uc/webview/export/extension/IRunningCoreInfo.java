package com.uc.webview.export.extension;

import com.uc.webview.base.IExtender;
import com.uc.webview.base.UCKnownException;
import com.uc.webview.base.annotations.Api;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public abstract class IRunningCoreInfo implements IExtender {

    @Api
    public interface FailedInfo {
        int errorCode();

        UCKnownException exception();

        String reason();
    }

    @Api
    public static final class Instance {
        private static volatile IRunningCoreInfo sInstance;

        public static final IRunningCoreInfo get() {
            com.uc.webview.internal.h.a();
            com.uc.webview.internal.h.f49405b.get();
            return sInstance;
        }

        public static final void set(IRunningCoreInfo iRunningCoreInfo) {
            sInstance = iRunningCoreInfo;
        }
    }

    @Api
    public interface IntegrationType {
        public static final int NORMAL = 1;
        public static final int THICK = 3;
        public static final int THIN = 2;
        public static final int UNKNOWN = 0;
        public static final int UPDATE = 4;
    }

    public abstract ClassLoader coreClassLoader();

    public abstract ICoreVersion coreVersion();

    public abstract FailedInfo failedInfo();

    public abstract int integrationType();

    @Override // com.uc.webview.base.IExtender
    public Object invoke(int i12, Object[] objArr) {
        return null;
    }

    public abstract boolean isFirstUsed();

    public abstract boolean isReUsed();

    public abstract String libPath();

    public abstract String path();

    public abstract ClassLoader sdkClassLoader();
}
