package com.taobao.accs.ut.statistics;

import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UTMini;
import com.taobao.tao.messagekit.core.Contants.Constant;
import com.ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SendAckStatistic implements UTInterface {
    private static final String TAG = "accs.SendAckStatistic";
    public String dataId;
    public String deviceId;
    public String failReason;
    public String sendTime;
    public String serviceId;
    public String sessionId;
    private final String PAGE_NAME = "sendAck";
    private boolean isCommitted = false;

    @Override // com.taobao.accs.ut.statistics.UTInterface
    public void commitUT() {
        String strValueOf;
        if (this.isCommitted) {
            return;
        }
        this.isCommitted = true;
        HashMap map = new HashMap();
        String str = null;
        try {
            String str2 = this.deviceId;
            try {
                strValueOf = String.valueOf(Constants.SDK_VERSION_CODE);
                try {
                    map.put("device_id", this.deviceId);
                    map.put(UTDataCollectorNodeColumn.SESSION_ID, this.sessionId);
                    map.put("data_id", this.dataId);
                    map.put("ack_date", this.sendTime);
                    map.put(Constant.KEY_SERVICE, this.serviceId);
                    map.put("fail_reasons", this.failReason);
                    UTMini.getInstance().commitEvent(66001, "sendAck", str2, (Object) null, strValueOf, map);
                } catch (Throwable th2) {
                    th = th2;
                    str = str2;
                    ALog.d(TAG, UTMini.getCommitInfo(66001, str, (String) null, strValueOf, map) + " " + th.toString(), new Object[0]);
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
}
