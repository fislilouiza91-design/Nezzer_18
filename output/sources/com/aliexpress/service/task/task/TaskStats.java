package com.aliexpress.service.task.task;

import com.alibaba.fastjson.serializer.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.monitor.trace.TracerConsts;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class TaskStats implements Serializable, Cloneable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public long callbackEndTime;
    public long callbackTime;
    public long createTime;
    public long dataSpeed;
    public long doMtopRequestEndTime;
    public long doMtopRequestTime;
    public long executeEndTime;
    public long executeTime;
    public long firstDataTime;
    public long gdmnetRequestEndTime;
    public long gdmnetRequestTime;
    public int id;
    public boolean isMainThreadCallback;
    public boolean isSessionExpired;
    public boolean isSyncRequestMtop;
    public long mtopComputeMiniWuaTime;
    public long mtopComputeWuaTime;
    public long mtopJsonParseEndTime;
    public long mtopJsonParseTime;
    public long mtopNetTotalTime;
    public long mtopRequestEndTime;
    public long mtopRequestTime;
    public long mtopTotalTime;
    public long mtopWaitExecuteTime;
    public String name;
    public long netsceneRequestEndTime;
    public long netsceneRequestTime;
    public long oneWayTime_ANet;
    public long parseResponseEndTime;
    public long parseResponseTime;
    public long processTime;
    public long recDataTime;
    public long recvSize;
    public int resultCode;
    public String resultMsg;
    public int retryTimes;
    public long scheduleExecuteTime;
    public long scheduleFinishTime;
    public long sendSize;
    public long sendWaitTime;
    public long serverRT;
    public int status;
    public long submitTime;
    public long taskDoneCallbackEndTime;
    public long taskDoneCallbackTime;
    public String host = "";
    public String ip_port = "";
    public boolean isSSL = false;
    public String connectionType = "";

    public void setName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1122453099")) {
            iSurgeon.surgeon$dispatch("-1122453099", new Object[]{this, str});
        } else {
            this.name = str;
        }
    }

    public String toString() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1976167866")) {
            return (String) iSurgeon.surgeon$dispatch("1976167866", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("TaskStats [name=");
        sb2.append(this.name);
        sb2.append(",id=");
        sb2.append(this.id);
        int i12 = this.status;
        String str2 = "";
        if (i12 == 0) {
            str = "PENDING";
        } else if (i12 == 1) {
            str = "RUNNING";
        } else if (i12 == 2) {
            str = "SUCCEED";
        } else if (i12 != 3) {
            str = i12 != 4 ? "" : "CANCELED";
        } else {
            str = "FAILED";
        }
        sb2.append(",status=");
        sb2.append(str);
        int i13 = this.resultCode;
        if (i13 == 0) {
            str2 = "SUCCESS";
        } else if (i13 == 1) {
            str2 = TracerConsts.SPAN_STATUS_FAIL;
        } else if (i13 == 2) {
            str2 = "CANCEL";
        }
        sb2.append(",resultCode=");
        sb2.append(str2);
        if (this.resultCode != 0) {
            sb2.append(",resultMsg=");
            sb2.append(this.resultMsg);
        }
        sb2.append(",createTime=");
        sb2.append(this.createTime);
        sb2.append(",scheduleExecuteTime=");
        sb2.append(this.scheduleExecuteTime);
        sb2.append(",submitTime=");
        sb2.append(this.submitTime);
        sb2.append(",executeTime=");
        sb2.append(this.executeTime);
        sb2.append(",netsceneRequestTime=");
        sb2.append(this.netsceneRequestTime);
        sb2.append(",gdmnetRequestTime=");
        sb2.append(this.gdmnetRequestTime);
        sb2.append(",doMtopRequestTime=");
        sb2.append(this.doMtopRequestTime);
        sb2.append(",mtopRequestTime=");
        sb2.append(this.mtopRequestTime);
        sb2.append(",mtopRequestEndTime=");
        sb2.append(this.mtopRequestEndTime);
        sb2.append(",mtopJsonParseTime=");
        sb2.append(this.mtopJsonParseTime);
        sb2.append(",mtopJsonParseEndTime=");
        sb2.append(this.mtopJsonParseEndTime);
        sb2.append(",doMtopRequestEndTime=");
        sb2.append(this.doMtopRequestEndTime);
        sb2.append(",parseResponseTime=");
        sb2.append(this.parseResponseTime);
        sb2.append(",parseResponseEndTime=");
        sb2.append(this.parseResponseEndTime);
        sb2.append(",gdmnetRequestEndTime=");
        sb2.append(this.gdmnetRequestEndTime);
        sb2.append(",netsceneRequestEndTime=");
        sb2.append(this.netsceneRequestEndTime);
        sb2.append(",scheduleFinishTime=");
        sb2.append(this.scheduleFinishTime);
        sb2.append(",taskDoneCallbackTime=");
        sb2.append(this.taskDoneCallbackTime);
        sb2.append(",taskDoneCallbackEndTime=");
        sb2.append(this.taskDoneCallbackEndTime);
        sb2.append(",executeEndTime=");
        sb2.append(this.executeEndTime);
        sb2.append(",callbackTime=");
        sb2.append(this.callbackTime);
        sb2.append(",callbackEndTime=");
        sb2.append(this.callbackEndTime);
        sb2.append(",isMainThreadCallback=");
        sb2.append(this.isMainThreadCallback);
        sb2.append(",isSyncRequestMtop=");
        sb2.append(this.isSyncRequestMtop);
        sb2.append(",isSessionExpired=");
        sb2.append(this.isSessionExpired);
        sb2.append(",mtopTotalTime=");
        sb2.append(this.mtopTotalTime);
        sb2.append(",mtopNetTotalTime=");
        sb2.append(this.mtopNetTotalTime);
        sb2.append(",mtopWaitExecuteTime=");
        sb2.append(this.mtopWaitExecuteTime);
        sb2.append(",mtopComputeWuaTime=");
        sb2.append(this.mtopComputeWuaTime);
        sb2.append(",mtopComputeMiniWuaTime=");
        sb2.append(this.mtopComputeMiniWuaTime);
        sb2.append(",firstDataTime=");
        sb2.append(this.firstDataTime);
        sb2.append(",serverRT=");
        sb2.append(this.serverRT);
        sb2.append(",recDataTime=");
        sb2.append(this.recDataTime);
        sb2.append(",host=");
        sb2.append(this.host);
        sb2.append(",ip_port=");
        sb2.append(this.ip_port);
        sb2.append(",isSSL=");
        sb2.append(this.isSSL);
        sb2.append(",connectionType=");
        sb2.append(this.connectionType);
        sb2.append(",oneWayTime_ANet=");
        sb2.append(this.oneWayTime_ANet);
        sb2.append(",sendWaitTime=");
        sb2.append(this.sendWaitTime);
        sb2.append(",processTime=");
        sb2.append(this.processTime);
        sb2.append(",sendSize=");
        sb2.append(this.sendSize);
        sb2.append(",recvSize=");
        sb2.append(this.recvSize);
        sb2.append(",dataSpeed=");
        sb2.append(this.dataSpeed);
        sb2.append(",retryTimes=");
        return b.c(this.retryTimes, "]", sb2);
    }
}
