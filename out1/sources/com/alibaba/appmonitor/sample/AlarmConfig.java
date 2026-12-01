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

    private boolean checkSelfSampling(int i10, boolean z10) {
        if (z10) {
            e.f("AlarmConfig", "samplingSeed", Integer.valueOf(i10), "sampling", Integer.valueOf(this.successSampling));
            return i10 < this.successSampling;
        }
        e.f("AlarmConfig", "samplingSeed", Integer.valueOf(i10), "sampling", Integer.valueOf(this.failSampling));
        return i10 < this.failSampling;
    }

    private boolean sampling(int i10, ArrayList<String> arrayList, boolean z10) {
        if (arrayList == null || arrayList.size() == 0) {
            return checkSelfSampling(i10, z10);
        }
        String strRemove = arrayList.remove(0);
        return isContains(strRemove) ? ((AlarmConfig) getNext(strRemove)).sampling(i10, arrayList, z10) : checkSelfSampling(i10, z10);
    }

    public boolean isSampled(int i10, String str, String str2, Boolean bool, Map<String, String> map) {
        ArrayList<String> arrayList = new ArrayList<>(2);
        arrayList.add(str);
        arrayList.add(str2);
        return sampling(i10, arrayList, bool.booleanValue());
    }

    @Override // com.alibaba.appmonitor.sample.AMConifg
    public void setSampling(int i10) {
        this.successSampling = i10;
        this.failSampling = i10;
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
    public boolean isSampled(int i10, String str, String str2, Boolean bool) {
        return isSampled(i10, str, str2, bool, null);
    }
}
