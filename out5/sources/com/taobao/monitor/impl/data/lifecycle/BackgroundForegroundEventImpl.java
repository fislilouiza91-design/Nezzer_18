package com.taobao.monitor.impl.data.lifecycle;

import com.taobao.application.common.IApmEventListener;
import com.taobao.application.common.data.AppLaunchHelper;
import com.taobao.application.common.data.BackgroundForegroundHelper;
import com.taobao.application.common.impl.ApmImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class BackgroundForegroundEventImpl {
    private static final long DARK_BACKGROUND = 300000;
    private static final long LIGHT_BACKGROUND = 10000;
    private final BackgroundForegroundHelper backgroundForegroundHelper = new BackgroundForegroundHelper();
    private final AppLaunchHelper launchHelper = new AppLaunchHelper();
    private final IApmEventListener apmEventListener = ApmImpl.instance().getApmEventListenerGroup();
    private boolean isInBackground = false;
    private final Runnable fullBackgroundRunnable = new Runnable() { // from class: com.taobao.monitor.impl.data.lifecycle.BackgroundForegroundEventImpl.1
        @Override // java.lang.Runnable
        public void run() {
            if (BackgroundForegroundEventImpl.this.isInBackground) {
                BackgroundForegroundEventImpl.this.backgroundForegroundHelper.setIsInFullBackground(true);
            }
        }
    };
    private final Runnable lightBackgroundRunnable = new Runnable() { // from class: com.taobao.monitor.impl.data.lifecycle.BackgroundForegroundEventImpl.2
        @Override // java.lang.Runnable
        public void run() {
            if (BackgroundForegroundEventImpl.this.isInBackground) {
                BackgroundForegroundEventImpl.this.apmEventListener.onEvent(50);
            }
        }
    };

    public void background2Foreground() {
        this.isInBackground = false;
        this.backgroundForegroundHelper.setIsInBackground(false);
        this.backgroundForegroundHelper.setIsInFullBackground(false);
        this.apmEventListener.onEvent(2);
        ApmImpl.instance().getAsyncHandler().removeCallbacks(this.fullBackgroundRunnable);
        ApmImpl.instance().getAsyncHandler().removeCallbacks(this.lightBackgroundRunnable);
    }

    public void foreground2Background() {
        this.isInBackground = true;
        this.backgroundForegroundHelper.setIsInBackground(true);
        this.apmEventListener.onEvent(1);
        ApmImpl.instance().getAsyncHandler().postDelayed(this.fullBackgroundRunnable, DARK_BACKGROUND);
        ApmImpl.instance().getAsyncHandler().postDelayed(this.lightBackgroundRunnable, LIGHT_BACKGROUND);
    }

    public void init() {
        this.isInBackground = true;
        this.backgroundForegroundHelper.setIsInBackground(true);
        ApmImpl.instance().getAsyncHandler().postDelayed(this.fullBackgroundRunnable, DARK_BACKGROUND);
    }
}
