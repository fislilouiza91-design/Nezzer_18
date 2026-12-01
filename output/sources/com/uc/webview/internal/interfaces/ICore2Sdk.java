package com.uc.webview.internal.interfaces;

import com.uc.webview.base.IExtender;
import com.uc.webview.base.annotations.Interface;
import com.uc.webview.internal.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Interface
public interface ICore2Sdk extends IExtender {

    @Interface
    @Deprecated
    public interface ExtenderID {
        public static final int LOAD_SP_DATA = 4;
        public static final int ON_CORE_AUTH_RESULT = 2;
        public static final int ON_PROCESS_LIB_CRASHED = 1;
        public static final int SAVE_SP_DATA = 5;
        public static final int SCHEDULE_TASK = 3;
        public static final int WEBVIEW_CORE_ON_INTERCEPT_TOUCH_EVENT = -206059113;
        public static final int WEBVIEW_CORE_ON_OVER_SCROLLED = 645920145;
        public static final int WEBVIEW_CORE_ON_TOUCH_EVENT = 1066264116;
    }

    @Interface
    public static final class Instance {
        public static ICore2Sdk get() {
            return a.f49362a;
        }
    }

    void onActivityStatus(int i12);

    void onInitStatus(int i12, boolean z12);

    void onPageView(int i12, String str);

    void postTask(String str, Runnable runnable);
}
