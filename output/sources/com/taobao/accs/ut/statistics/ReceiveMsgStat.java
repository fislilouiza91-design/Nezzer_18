package com.taobao.accs.ut.statistics;

import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UTMini;
import com.taobao.tao.messagekit.core.Contants.Constant;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ReceiveMsgStat implements UTInterface {
    private static final String TAG = "ReceiveMessage";
    public String dataId;
    public String dataLen;
    public String deviceId;
    public String messageType;
    public String receiveDate;
    public String serviceId;
    public String toBzDate;
    public String userId;
    private final String PAGE_NAME = "receiveMessage";
    public boolean repeat = false;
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
                    map.put("data_id", this.dataId);
                    map.put("receive_date", this.receiveDate);
                    map.put("to_bz_date", this.toBzDate);
                    map.put(Constant.KEY_SERVICE, this.serviceId);
                    map.put("data_length", this.dataLen);
                    map.put(Constant.KEY_MSG_TYPE, this.messageType);
                    map.put("repeat", this.repeat ? "y" : "n");
                    map.put("user_id", this.userId);
                    UTMini.getInstance().commitEvent(66001, "receiveMessage", str2, (Object) null, strValueOf, map);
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
