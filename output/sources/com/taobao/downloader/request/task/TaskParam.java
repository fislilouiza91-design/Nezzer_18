package com.taobao.downloader.request.task;

import android.taobao.windvane.webview.c;
import com.taobao.downloader.request.Item;
import com.taobao.downloader.request.Param;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TaskParam {
    public List<Item> inputItems;
    public TaskListener listener;
    public int status;
    public int taskId;
    public Param userParam;

    public String toString() {
        StringBuilder sb2 = new StringBuilder("TaskParam{param=");
        sb2.append(this.userParam);
        sb2.append(", taskId=");
        sb2.append(this.taskId);
        sb2.append(", status=");
        return c.a(sb2, this.status, '}');
    }
}
