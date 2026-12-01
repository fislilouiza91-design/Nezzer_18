package com.taobao.downloader.request.task;

import android.text.TextUtils;
import aq0.a0;
import com.taobao.downloader.request.Item;
import com.taobao.downloader.request.Param;
import com.taobao.downloader.util.MonitorUtil;
import java.io.File;
import java.net.URL;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SingleTask {
    public MonitorUtil.DownloadStat downloadStat;
    public int errorCode;
    public String errorMsg;
    public boolean foreground;
    public Item item;
    public Param param;
    public RetryStrategy retryStrategy = new RetryStrategy();
    public String storeDir;
    public String storeFilePath;
    public boolean success;

    public class RetryStrategy {
        private int connectError;
        private int readStreamError;

        public RetryStrategy() {
        }

        public boolean canRetry() {
            return SingleTask.this.param.retryTimes > this.connectError + this.readStreamError;
        }

        public void increaseError(boolean z12) {
            if (z12) {
                this.connectError++;
            } else {
                this.readStreamError++;
            }
        }
    }

    public SingleTask copyNewTask() {
        SingleTask singleTask = new SingleTask();
        singleTask.item = this.item;
        singleTask.param = this.param;
        singleTask.storeDir = this.storeDir;
        singleTask.foreground = this.foreground;
        return singleTask;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SingleTask)) {
            return false;
        }
        SingleTask singleTask = (SingleTask) obj;
        Item item = this.item;
        if (item == null ? singleTask.item != null : !item.equals(singleTask.item)) {
            return false;
        }
        String str = this.storeDir;
        String str2 = singleTask.storeDir;
        return str == null ? str2 == null : str.equals(str2);
    }

    public String getFileName() {
        if (!TextUtils.isEmpty(this.item.name)) {
            return this.item.name;
        }
        try {
            return new File(new URL(this.item.url).getFile()).getName();
        } catch (Throwable unused) {
            return this.item.url;
        }
    }

    public int hashCode() {
        Item item = this.item;
        int iHashCode = (item != null ? item.hashCode() : 0) * 31;
        String str = this.storeDir;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public void reset(boolean z12) {
        this.errorCode = 0;
        this.errorMsg = "";
        this.success = false;
        if (z12) {
            this.retryStrategy = new RetryStrategy();
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("@Task{success=");
        sb2.append(this.success);
        sb2.append(", errorCode=");
        sb2.append(this.errorCode);
        sb2.append(", errorMsg='");
        sb2.append(this.errorMsg);
        sb2.append("', item=");
        sb2.append(this.item);
        sb2.append(", storeDir='");
        return a0.b(sb2, this.storeDir, "'}");
    }
}
