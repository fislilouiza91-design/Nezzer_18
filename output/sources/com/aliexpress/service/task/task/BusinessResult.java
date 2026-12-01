package com.aliexpress.service.task.task;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.Pack;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class BusinessResult extends Pack<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int RESULT_CANCEL = 2;
    public static final int RESULT_FAIL = 1;
    public static final int RESULT_SUCCESS = 0;
    private static final long serialVersionUID = -2313525078625494027L;
    public final int id;
    private Object mData;
    private Exception mException;
    private Map<String, String> mRequestParams;
    public int mResultCode;
    private TaskStats mTaskStats;
    private String resultMsg;

    public BusinessResult(int i12) {
        this.id = i12;
    }

    public Object getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1793278471") ? iSurgeon.surgeon$dispatch("1793278471", new Object[]{this}) : this.mData;
    }

    public Exception getException() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1575031684") ? (Exception) iSurgeon.surgeon$dispatch("-1575031684", new Object[]{this}) : this.mException;
    }

    public Map<String, String> getRequestParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "708004757") ? (Map) iSurgeon.surgeon$dispatch("708004757", new Object[]{this}) : this.mRequestParams;
    }

    public String getResultMsg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "542766831") ? (String) iSurgeon.surgeon$dispatch("542766831", new Object[]{this}) : this.resultMsg;
    }

    public TaskStats getTaskStats() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-71693703") ? (TaskStats) iSurgeon.surgeon$dispatch("-71693703", new Object[]{this}) : this.mTaskStats;
    }

    public boolean isSuccessful() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1623028193")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1623028193", new Object[]{this})).booleanValue();
        }
        return this.mResultCode == 0;
    }

    public void setData(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-131500005")) {
            iSurgeon.surgeon$dispatch("-131500005", new Object[]{this, obj});
        } else {
            this.mData = obj;
        }
    }

    public void setException(Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1352597772")) {
            iSurgeon.surgeon$dispatch("-1352597772", new Object[]{this, exc});
        } else {
            this.mException = exc;
        }
    }

    public void setRequestParams(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-243990631")) {
            iSurgeon.surgeon$dispatch("-243990631", new Object[]{this, map});
        } else {
            this.mRequestParams = map;
        }
    }

    public void setResultMsg(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1975664999")) {
            iSurgeon.surgeon$dispatch("1975664999", new Object[]{this, str});
        } else {
            this.resultMsg = str;
        }
    }

    public void setTaskStats(TaskStats taskStats) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "306234373")) {
            iSurgeon.surgeon$dispatch("306234373", new Object[]{this, taskStats});
        } else {
            this.mTaskStats = taskStats;
        }
    }
}
