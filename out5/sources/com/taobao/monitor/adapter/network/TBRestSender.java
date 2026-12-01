package com.taobao.monitor.adapter.network;

import bl.b;
import com.taobao.monitor.adapter.common.TBAPMConstants;
import com.taobao.monitor.common.ThreadUtils;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.logger.Logger;
import com.taobao.monitor.network.INetworkSender;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TBRestSender implements INetworkSender {
    private static final String SPLIT = "HA_APM_______HA_APM";
    private static final String TAG = "TBRestSender";
    private static final int TRY_COUNT = 2;
    private final Integer eventId = 61004;
    private final String arg1 = "AliHAMonitor";
    private final String host = null;
    private boolean hasDiskData = true;
    private ILiteDb senderDb = new SenderLiteDb();

    /* JADX INFO: Access modifiers changed from: private */
    public void save2Disk(String str, String str2) {
        this.senderDb.insert(str + SPLIT + str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean sendApmContent(String str, String str2) {
        return b.m.b(this.host, System.currentTimeMillis(), (String) null, this.eventId.intValue(), "AliHAMonitor", str2, str, (Map) null).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryLastFailedSend() {
        List<String> listSelect = this.senderDb.select();
        if (listSelect != null) {
            for (String str : listSelect) {
                if (str != null) {
                    String[] strArrSplit = str.split(SPLIT);
                    if (strArrSplit.length >= 2) {
                        sendApmContent(strArrSplit[0], strArrSplit[1]);
                    }
                }
            }
        }
        this.senderDb.delete();
    }

    @Override // com.taobao.monitor.network.INetworkSender
    public void send(final String str, final String str2, boolean z) {
        DataLoggerUtils.log(TAG, str, str2);
        if (TBAPMConstants.needUpdateData && !z) {
            ThreadUtils.start(new Runnable() { // from class: com.taobao.monitor.adapter.network.TBRestSender.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Logger.i(TBRestSender.TAG, str2);
                        int i = 0;
                        boolean zSendApmContent = false;
                        while (true) {
                            int i2 = i + 1;
                            if (i >= 2) {
                                break;
                            }
                            zSendApmContent = TBRestSender.this.sendApmContent(str, str2);
                            if (zSendApmContent) {
                                Logger.i(TBRestSender.TAG, "send success" + i2);
                                break;
                            }
                            i = i2;
                        }
                        if (!zSendApmContent) {
                            TBRestSender.this.save2Disk(str, str2);
                            TBRestSender.this.hasDiskData = true;
                        }
                        if (zSendApmContent && TBRestSender.this.hasDiskData) {
                            TBRestSender.this.tryLastFailedSend();
                            TBRestSender.this.hasDiskData = false;
                        }
                    } catch (Throwable th) {
                        Logger.throwException(th);
                    }
                }
            });
        }
    }
}
