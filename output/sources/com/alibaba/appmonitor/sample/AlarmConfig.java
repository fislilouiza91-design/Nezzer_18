package com.alibaba.appmonitor.sample;

import android.taobao.windvane.webview.c;
import com.alibaba.analytics.core.db.annotation.Column;
import com.alibaba.analytics.core.db.annotation.TableName;
import java.util.ArrayList;
import java.util.Map;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@TableName("ap_alarm")
public class AlarmConfig extends AMConifg {

    @Column("scp")
    protected int successSampling = 0;

    @Column("fcp")
    protected int failSampling = 0;

    private boolean checkSelfSampling(int i12, boolean z12) {
        if (z12) {
            e.f("AlarmConfig", "samplingSeed", Integer.valueOf(i12), "sampling", Integer.valueOf(this.successSampling));
            return i12 < this.successSampling;
        }
        e.f("AlarmConfig", "samplingSeed", Integer.valueOf(i12), "sampling", Integer.valueOf(this.failSampling));
        return i12 < this.failSampling;
    }

    private boolean sampling(int i12, ArrayList<String> arrayList, boolean z12) {
        if (arrayList == null || arrayList.size() == 0) {
            return checkSelfSampling(i12, z12);
        }
        String strRemove = arrayList.remove(0);
        return isContains(strRemove) ? ((AlarmConfig) getNext(strRemove)).sampling(i12, arrayList, z12) : checkSelfSampling(i12, z12);
    }

    public boolean isSampled(int i12, String str, String str2, Boolean bool, Map<String, String> map) {
        ArrayList<String> arrayList = new ArrayList<>(2);
        arrayList.add(str);
        arrayList.add(str2);
        return sampling(i12, arrayList, bool.booleanValue());
    }

    @Override // com.alibaba.appmonitor.sample.AMConifg
    public void setSampling(int i12) {
        this.successSampling = i12;
        this.failSampling = i12;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AlarmConfig{module=");
        sb2.append(this.module);
        sb2.append(", monitorPoint=");
        sb2.append(this.monitorPoint);
        sb2.append(", offline=");
        sb2.append(this.offline);
        sb2.append(", failSampling=");
        sb2.append(this.failSampling);
        sb2.append(", successSampling=");
        return c.a(sb2, this.successSampling, '}');
    }

    @Deprecated
    public boolean isSampled(int i12, String str, String str2, Boolean bool) {
        return isSampled(i12, str, str2, bool, null);
    }
}
