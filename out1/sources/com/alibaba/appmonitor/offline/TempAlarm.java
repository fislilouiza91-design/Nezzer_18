package com.alibaba.appmonitor.offline;

import aq0.a0;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.analytics.core.db.annotation.Column;
import com.alibaba.analytics.core.db.annotation.TableName;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@TableName("alarm_temp")
public class TempAlarm extends TempEvent {

    @Column("arg")
    public String arg;

    @Column("err_code")
    public String errCode;

    @Column("err_msg")
    public String errMsg;

    @Column("success")
    public String success;

    public TempAlarm() {
    }

    public boolean isSuccessEvent() {
        return "1".equalsIgnoreCase(this.success);
    }

    @Override // com.alibaba.appmonitor.offline.TempEvent
    public String toString() {
        StringBuilder sb2 = new StringBuilder("TempAlarm{ module='");
        sb2.append(this.module);
        sb2.append("', monitorPoint='");
        sb2.append(this.monitorPoint);
        sb2.append("', commitTime=");
        sb2.append(this.commitTime);
        sb2.append(", access='");
        sb2.append(this.access);
        sb2.append("', accessSubType='");
        sb2.append(this.accessSubType);
        sb2.append("', arg='");
        sb2.append(this.arg);
        sb2.append("', errCode='");
        sb2.append(this.errCode);
        sb2.append("', errMsg='");
        sb2.append(this.errMsg);
        sb2.append("', success='");
        return a0.b(sb2, this.success, "'}");
    }

    public TempAlarm(String str, String str2, String str3, String str4, String str5, boolean z10, String str6, String str7) {
        super(str, str2, str6, str7);
        this.arg = str3;
        this.errCode = str4;
        this.errMsg = str5;
        this.success = z10 ? "1" : SplashScreen.track.spmD;
    }
}
