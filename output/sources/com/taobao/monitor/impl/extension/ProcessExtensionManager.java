package com.taobao.monitor.impl.extension;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ProcessExtensionManager {
    private static volatile ProcessExtensionManager sInstance;
    private LaunchProcessExtension launchProcessExtension;
    private PageProcessExtension pageProcessExtension;
    private ViewProcessExtension viewProcessExtension;

    private ProcessExtensionManager() {
    }

    public static ProcessExtensionManager getInstance() {
        if (sInstance == null) {
            synchronized (ProcessExtensionManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new ProcessExtensionManager();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return sInstance;
    }

    @Nullable
    public LaunchProcessExtension getLaunchProcessExtension() {
        return this.launchProcessExtension;
    }

    @Nullable
    public PageProcessExtension getPageProcessExtension() {
        return this.pageProcessExtension;
    }

    @Nullable
    public ViewProcessExtension getViewProcessExtension() {
        return this.viewProcessExtension;
    }

    public void setLaunchProcessExtension(@NonNull LaunchProcessExtension launchProcessExtension) {
        this.launchProcessExtension = launchProcessExtension;
    }

    public void setPageProcessExtension(@NonNull PageProcessExtension pageProcessExtension) {
        this.pageProcessExtension = pageProcessExtension;
    }

    public void setViewProcessExtension(@NonNull ViewProcessExtension viewProcessExtension) {
        this.viewProcessExtension = viewProcessExtension;
    }
}
