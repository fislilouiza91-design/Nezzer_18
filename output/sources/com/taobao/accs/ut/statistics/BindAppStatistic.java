package com.taobao.accs.ut.statistics;

import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UTMini;
import com.taobao.mtop.wvplugin.ANetBridge;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class BindAppStatistic implements UTInterface {
    private static final String TAG = "BindAppStatistic";
    public String deviceId;
    public String failReason;
    public boolean ret;
    public String time;
    private final String PAGE_NAME = "BindApp";
    private boolean isCommitted = false;

    private void commit(String str) {
        Throwable th2;
        String strValueOf;
        if (this.isCommitted) {
            return;
        }
        this.isCommitted = true;
        HashMap map = new HashMap();
        String str2 = null;
        try {
            String str3 = this.deviceId;
            try {
                strValueOf = String.valueOf(Constants.SDK_VERSION_CODE);
                try {
                    map.put("device_id", this.deviceId);
                    map.put("bind_date", this.time);
                    map.put(ANetBridge.RESULT_KEY, this.ret ? "y" : "n");
                    map.put("fail_reasons", this.failReason);
                    map.put("push_token", "");
                    UTMini.getInstance().commitEvent(66001, str, str3, (Object) null, strValueOf, map);
                } catch (Throwable th3) {
                    th2 = th3;
                    str2 = str3;
                    ALog.d(TAG, UTMini.getCommitInfo(66001, str2, (String) null, strValueOf, map) + " " + th2.toString(), new Object[0]);
                }
            } catch (Throwable th4) {
                th2 = th4;
                strValueOf = null;
            }
        } catch (Throwable th5) {
            th2 = th5;
            strValueOf = null;
        }
    }

    @Override // com.taobao.accs.ut.statistics.UTInterface
    public void commitUT() {
        commit("BindApp");
    }

    public void setFailReason(String str) {
        this.failReason = str;
    }

    public void setFailReason(int i12) {
        if (i12 == -4) {
            setFailReason("msg too large");
            return;
        }
        if (i12 == -3) {
            setFailReason("service not available");
            return;
        }
        if (i12 == -2) {
            setFailReason("param error");
            return;
        }
        if (i12 == -1) {
            setFailReason("network fail");
        } else if (i12 != 200) {
            if (i12 != 300) {
                setFailReason(String.valueOf(i12));
            } else {
                setFailReason("app not bind");
            }
        }
    }
}
