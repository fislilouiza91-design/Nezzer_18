package com.alibaba.appmonitor.event;

import com.alibaba.global.verifysdk.widget.CodeInputView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Deprecated
public class RawAlarmEvent extends Event implements IRawEvent {
    @Override // com.alibaba.appmonitor.event.Event, com.alibaba.appmonitor.pool.Reusable
    public void clean() {
        super.clean();
    }

    @Override // com.alibaba.appmonitor.event.IRawEvent
    public UTEvent dumpToUTEvent() {
        return null;
    }

    public String getErrorCode() {
        return CodeInputView.EMPTY_TEXT;
    }

    public String getErrorMsg() {
        return CodeInputView.EMPTY_TEXT;
    }

    public int getFailCount() {
        return 0;
    }

    public int getSuccessCount() {
        return 0;
    }

    public void setFail(String str, String str2) {
    }

    public void setSuccess() {
    }
}
