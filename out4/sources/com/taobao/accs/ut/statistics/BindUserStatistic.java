package com.taobao.accs.ut.statistics;

import com.facebook.AccessToken;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UTMini;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class BindUserStatistic implements UTInterface {
    private static final String TAG = "accs.BindUserStatistic";
    public String deviceId;
    public String failReason;
    public boolean ret;
    public String time;
    public String userId;
    private final String PAGE_NAME = "BindUser";
    private boolean isCommitted = false;

    private void commit(String str) {
        Throwable th;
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
                    map.put("ret", this.ret ? "y" : "n");
                    map.put("fail_reasons", this.failReason);
                    map.put(AccessToken.USER_ID_KEY, this.userId);
                    if (ALog.isPrintLog(ALog.Level.D)) {
                        ALog.d(TAG, UTMini.getCommitInfo(66001, str3, (String) null, strValueOf, map), new Object[0]);
                    }
                    UTMini.getInstance().commitEvent(66001, str, str3, (Object) null, strValueOf, map);
                } catch (Throwable th2) {
                    th = th2;
                    str2 = str3;
                    ALog.d(TAG, UTMini.getCommitInfo(66001, str2, (String) null, strValueOf, map) + " " + th.toString(), new Object[0]);
                }
            } catch (Throwable th3) {
                th = th3;
                strValueOf = null;
            }
        } catch (Throwable th4) {
            th = th4;
            strValueOf = null;
        }
    }

    @Override // com.taobao.accs.ut.statistics.UTInterface
    public void commitUT() {
        commit("BindUser");
    }

    public void setFailReason(String str) {
        this.failReason = str;
    }

    public void setFailReason(int i) {
        if (i == -4) {
            setFailReason("msg too large");
            return;
        }
        if (i == -3) {
            setFailReason("service not available");
            return;
        }
        if (i == -2) {
            setFailReason("param error");
            return;
        }
        if (i == -1) {
            setFailReason("network fail");
        } else if (i != 200) {
            if (i != 300) {
                setFailReason(String.valueOf(i));
            } else {
                setFailReason("app not bind");
            }
        }
    }
}
