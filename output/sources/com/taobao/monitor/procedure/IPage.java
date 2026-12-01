package com.taobao.monitor.procedure;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface IPage {
    public static final IPage DEFAULT_PAGE = new DefaultPage();
    public static final int STATUS_BACK = -4;
    public static final int STATUS_DEFAULT = 1;
    public static final int STATUS_F2B = -3;
    public static final int STATUS_JUMP_NEXT_PAGE = -5;
    public static final int STATUS_LIFECYCLE_MISS = -6;
    public static final int STATUS_MOVE = -2;
    public static final int STATUS_SUCCESS = 0;
    public static final int STATUS_TIME_OUT = -1;

    public interface IFspBackCalculator {
        public static final long CALCULATE_FAIL = -1;

        BackCalculateResult doBackCalculate(IPage iPage);
    }

    public interface PageBeginStandard {
        void onPageClickTime(long j12);

        void onPageNavStartTime(long j12);
    }

    public interface PageDataSetter {
        void addBiz(String str, Map<String, Object> map);

        void addProperty(String str, Object obj);

        void addStatisticListElement(String str, Object obj);

        void onEvent(String str, Object obj);

        void onStage(String str, long j12);
    }

    public interface PageLifecycleCallback {
        void onPageAppear();

        void onPageCreate(String str, String str2, Map<String, Object> map);

        void onPageDestroy();

        void onPageDisappear();
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface PageRenderError {
    }

    public interface PageRenderStandard {
        void onPageInteractive(long j12);

        void onPageLoadError(int i12);

        void onPageRenderPercent(float f12, long j12);

        void onPageRenderStart(long j12);

        void onPageVisible(long j12);
    }

    @NonNull
    PageBeginStandard getPageBeginStandard();

    @NonNull
    PageDataSetter getPageDataSetter();

    @NonNull
    PageLifecycleCallback getPageLifecycleCallback();

    @Nullable
    String getPageName();

    @NonNull
    PageRenderStandard getPageRenderStandard();

    @NonNull
    String getPageSession();

    void setFspBackCalculator(@NonNull View view, @NonNull IFspBackCalculator iFspBackCalculator);
}
