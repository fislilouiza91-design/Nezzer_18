package com.uc.webview.export.extension;

import com.uc.webview.base.IExtender;
import com.uc.webview.base.annotations.Api;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public abstract class ICoreVersion implements IExtender {

    @Api
    public static final class Instance {
        private static volatile ICoreVersion sInstance;

        public static final ICoreVersion get() {
            return sInstance;
        }

        public static final void set(ICoreVersion iCoreVersion) {
            if (sInstance != null) {
                return;
            }
            sInstance = iCoreVersion;
        }
    }

    public abstract int apiLevel();

    public abstract String buildTimestamp();

    public String chromeVersion() {
        Object objInvoke = invoke(1992344604, null);
        return objInvoke instanceof String ? (String) objInvoke : "";
    }

    public abstract String cpuArch();

    public int getCoreFeature() {
        Object objInvoke = invoke(1, null);
        if (objInvoke instanceof Integer) {
            return ((Integer) objInvoke).intValue();
        }
        return 0;
    }

    @Override // com.uc.webview.base.IExtender
    public Object invoke(int i, Object[] objArr) {
        return null;
    }

    public boolean isChromeExtensionSupported() {
        return isCoreFeatureSupported(2);
    }

    public boolean isCoreFeatureSupported(int i) {
        return i == (getCoreFeature() & i);
    }

    public boolean isFullCapacitySupported() {
        return isCoreFeatureSupported(1);
    }

    public abstract String lastCommitAuthor();

    public abstract String lastCommitRevision();

    public abstract String minSupportVersion();

    public abstract boolean supportInspector();

    public String toString() {
        return version() + "." + buildTimestamp() + " " + Long.toBinaryString(getCoreFeature());
    }

    public abstract String version();
}
