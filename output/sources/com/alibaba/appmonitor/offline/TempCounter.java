package com.alibaba.appmonitor.offline;

import com.alibaba.analytics.core.db.annotation.Column;
import com.alibaba.analytics.core.db.annotation.TableName;
import com.taobao.android.abilitykit.utils.AppMonitorUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@TableName("counter_temp")
public class TempCounter extends TempEvent {

    @Column(AppMonitorUtils.P_KEY_ARG)
    public String arg;

    @Column("value")
    public double value;

    public TempCounter(String str, String str2, String str3, double d12, String str4, String str5) {
        super(str, str2, str4, str5);
        this.arg = str3;
        this.value = d12;
    }

    @Override // com.alibaba.appmonitor.offline.TempEvent
    public String toString() {
        return "TempCounter{arg='" + this.arg + "', value=" + this.value + '}';
    }

    public TempCounter() {
    }
}
