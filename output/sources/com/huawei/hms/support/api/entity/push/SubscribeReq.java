package com.huawei.hms.support.api.entity.push;

import android.content.Context;
import aq0.a0;
import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.core.aidl.annotation.Packed;
import com.huawei.hms.push.c;
import com.huawei.hms.utils.Util;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SubscribeReq implements IMessageEntity {

    @Packed
    private String appId;

    @Packed
    private boolean isFastApp = false;

    @Packed
    private String operation;

    @Packed
    private String packageName;

    @Packed
    private String projectId;

    @Packed
    private String subjectId;

    @Packed
    private String token;

    @Packed
    private String topic;

    public SubscribeReq() {
    }

    public String getAppId() {
        return this.appId;
    }

    public String getOperation() {
        return this.operation;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public String getProjectId() {
        return this.projectId;
    }

    public String getSubjectId() {
        return this.subjectId;
    }

    public String getToken() {
        return this.token;
    }

    public String getTopic() {
        return this.topic;
    }

    public boolean isFastApp() {
        return this.isFastApp;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setFastApp(boolean z12) {
        this.isFastApp = z12;
    }

    public void setOperation(String str) {
        this.operation = str;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setProjectId(String str) {
        this.projectId = str;
    }

    public void setSubjectId(String str) {
        this.subjectId = str;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public void setTopic(String str) {
        this.topic = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("SubscribeReq{packageName='");
        sb2.append(this.packageName);
        sb2.append("', operation='");
        return a0.b(sb2, this.operation, "'}");
    }

    public SubscribeReq(Context context, String str, String str2) {
        this.packageName = context.getPackageName();
        this.operation = str;
        this.topic = str2;
        this.appId = Util.getAppId(context);
        this.projectId = c.c(context);
    }
}
