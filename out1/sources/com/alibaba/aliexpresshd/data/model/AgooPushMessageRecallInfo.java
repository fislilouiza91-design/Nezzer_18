package com.alibaba.aliexpresshd.data.model;

import androidx.room.ColumnInfo;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AgooPushMessageRecallInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int PRIORITY_DEFAULT = 0;
    public static final int STATUS_BAR_CLICK = -1000;
    public static final int STATUS_BAR_RECALL = -2;
    public static final int STATUS_BAR_SHOW = -1;
    public static final int STATUS_CONSUMED = 1000;
    public static final int STATUS_DISMISS_BY_CONFLICT = 102;
    public static final int STATUS_DISMISS_BY_SWIPE = 101;
    public static final int STATUS_DISMISS_BY_TIMEOUT = 100;
    public static final int STATUS_INIT = 0;
    public static final int STATUS_SHOW = 1;

    @ColumnInfo(name = "display_count")
    private int displayCount;

    @ColumnInfo(name = "display_time")
    private long displayTime;

    @ColumnInfo(name = "notify_id")
    private int notifyId;
    private int priority;

    @ColumnInfo(name = "receive_time")
    private long receiveTime;

    @ColumnInfo(name = AHEScrollableLayout.MSG_PROPERTY_status)
    private int status;

    @Retention(RetentionPolicy.SOURCE)
    public @interface RecallInfoStatus {
    }

    public int getDisplayCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1968171828") ? ((Integer) iSurgeon.surgeon$dispatch("1968171828", new Object[]{this})).intValue() : this.displayCount;
    }

    public long getDisplayTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-545753375") ? ((Long) iSurgeon.surgeon$dispatch("-545753375", new Object[]{this})).longValue() : this.displayTime;
    }

    public int getNotifyId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1914750083") ? ((Integer) iSurgeon.surgeon$dispatch("-1914750083", new Object[]{this})).intValue() : this.notifyId;
    }

    public int getPriority() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "113244189") ? ((Integer) iSurgeon.surgeon$dispatch("113244189", new Object[]{this})).intValue() : this.priority;
    }

    public long getReceiveTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-842488416") ? ((Long) iSurgeon.surgeon$dispatch("-842488416", new Object[]{this})).longValue() : this.receiveTime;
    }

    public int getStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1963148977") ? ((Integer) iSurgeon.surgeon$dispatch("-1963148977", new Object[]{this})).intValue() : this.status;
    }

    public void setDisplayCount(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-659913490")) {
            iSurgeon.surgeon$dispatch("-659913490", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.displayCount = i10;
        }
    }

    public void setDisplayTime(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1181578987")) {
            iSurgeon.surgeon$dispatch("1181578987", new Object[]{this, Long.valueOf(j10)});
        } else {
            this.displayTime = j10;
        }
    }

    public void setNotifyId(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1683071941")) {
            iSurgeon.surgeon$dispatch("1683071941", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.notifyId = i10;
        }
    }

    public void setPriority(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "126384933")) {
            iSurgeon.surgeon$dispatch("126384933", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.priority = i10;
        }
    }

    public void setReceiveTime(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "572727308")) {
            iSurgeon.surgeon$dispatch("572727308", new Object[]{this, Long.valueOf(j10)});
        } else {
            this.receiveTime = j10;
        }
    }

    public void setStatus(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "46084915")) {
            iSurgeon.surgeon$dispatch("46084915", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.status = i10;
        }
    }
}
