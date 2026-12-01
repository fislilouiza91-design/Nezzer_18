package com.taobao.android.behavir.solution;

import android.content.Context;
import com.taobao.android.behavir.context.BHRContext;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface BHRSolution<O, R> {

    public enum Status {
        DEVICE_NOT_SUPPORT(1, "Device is not support."),
        BUSINESS_DEGRADE(2, "Business degrade."),
        CHECK_FATIGUE_FAILED(3, "Check fatigue failed."),
        SCROLL_INSTANCE_NOT_ENOUGH(4, "Scroll instance is not enough."),
        SCROLL_DURATION_NOT_ENOUGH(5, "Scroll duration is not enough."),
        CUSTOM_LOGIC_FAILED(6, "Custom logic check failed.");

        private final int code;
        private final String msg;

        Status(int i12, String str) {
            this.code = i12;
            this.msg = str;
        }

        public int getCode() {
            return this.code;
        }

        public String getMsg() {
            return this.msg;
        }
    }

    O getInput(BHRContext bHRContext);

    Map<String, String> getInternalEventArgs(BHRContext bHRContext);

    String getName();

    boolean isMultiInstance();

    boolean isNeedTakeOverRun();

    void onFinish(BHRContext bHRContext, R r6);

    void onPrepare(BHRContext bHRContext);

    boolean runnable(BHRContext bHRContext);

    Context sceneContext();

    void takeOverRun(BHRContext bHRContext, Runnable runnable);
}
