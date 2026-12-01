package com.alipay.android.phone.mobilesdk.socketcraft.integrated.monitor;

import android.taobao.windvane.extra.uc.v;
import com.alipay.android.phone.mobilesdk.socketcraft.monitor.DataflowMonitorModel;
import com.alipay.android.phone.mobilesdk.socketcraft.monitor.MonitorItemConstants;
import com.alipay.android.phone.mobilesdk.socketcraft.monitor.MonitorModel;
import com.alipay.android.phone.mobilesdk.socketcraft.platform.logcat.SCLogCatUtil;
import com.alipay.android.phone.mobilesdk.socketcraft.platform.monitor.DefaultMonitorPrinter;
import com.alipay.mobile.common.logging.api.LogCategory;
import com.alipay.mobile.common.logging.api.LoggerFactory;
import com.alipay.mobile.common.logging.api.monitor.DataflowID;
import com.alipay.mobile.common.logging.api.monitor.DataflowModel;
import com.alipay.mobile.common.logging.api.monitor.Performance;
import com.alipay.mobile.common.transport.utils.MiscUtils;
import com.alipay.mobile.common.transport.utils.TransportEnvUtil;
import com.alipay.mobile.monitor.api.MonitorFactory;
import com.taobao.analysis.v3.Constants;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MPaaSMonitorPrinter extends DefaultMonitorPrinter {
    private static final String TAG = "MonitorPrinter";

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.platform.monitor.DefaultMonitorPrinter, com.alipay.android.phone.mobilesdk.socketcraft.platform.monitor.MonitorPrinter
    public void noteTraficConsume(DataflowMonitorModel dataflowMonitorModel) {
        try {
            if (dataflowMonitorModel == null) {
                SCLogCatUtil.warn(TAG, "[noteTraficConsume] dataflowMonitorModel is null");
                return;
            }
            String str = dataflowMonitorModel.methodName;
            if (str != null && str.trim().length() > 0) {
                DataflowModel dataflowModelObtain = DataflowModel.obtain(DataflowID.WEB_SOCKET, dataflowMonitorModel.url, dataflowMonitorModel.sendSize, dataflowMonitorModel.receiveSize, dataflowMonitorModel.methodName);
                dataflowModelObtain.appId = dataflowMonitorModel.ownerId;
                if (DataflowMonitorModel.METHOD_NAME_SEND.equals(dataflowMonitorModel.methodName)) {
                    dataflowModelObtain.isUpload = true;
                }
                MonitorFactory.getMonitorContext().noteTraficConsume(dataflowModelObtain);
                if (MiscUtils.isDebugger(TransportEnvUtil.getContext())) {
                    SCLogCatUtil.info(TAG, "[noteTraficConsume]  dataflowMonitorModel: " + dataflowMonitorModel.toString());
                    return;
                }
                return;
            }
            SCLogCatUtil.warn(TAG, "[noteTraficConsume] methodName is empty.");
        } catch (Throwable th) {
            SCLogCatUtil.error(TAG, "[noteTraficConsume] exception. ", th);
        }
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.platform.monitor.DefaultMonitorPrinter, com.alipay.android.phone.mobilesdk.socketcraft.platform.monitor.MonitorPrinter
    public void print(MonitorModel monitorModel) {
        try {
            if (monitorModel.itemMap.isEmpty()) {
                SCLogCatUtil.info(TAG, "itemMap is empty!");
                return;
            }
            Performance performance = new Performance();
            performance.setSubType(MonitorItemConstants.MONITOR_SUB_TYPE);
            performance.setParam1(MonitorItemConstants.PARTITION_NAME);
            performance.setParam2(MonitorItemConstants.LEVEL_INFO);
            performance.setParam3(monitorModel.logTitle);
            monitorModel.itemMap.entrySet();
            for (Map.Entry<String, String> entry : monitorModel.itemMap.entrySet()) {
                performance.getExtPramas().put(entry.getKey(), entry.getValue());
            }
            LoggerFactory.getMonitorLogger().performance(LogCategory.CATEGORY_NETWORK, performance);
            SCLogCatUtil.debug(performance.getSubType() + "_PERF", toPerformanceString(performance) + "\n");
        } catch (Throwable th) {
            SCLogCatUtil.error(TAG, "monitorLog exception. ", th);
        }
    }

    public String toPerformanceString(Performance performance) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(performance.getSubType());
        stringBuffer.append(Constants.Symbol.COMMA);
        stringBuffer.append(performance.getParam1());
        stringBuffer.append(Constants.Symbol.COMMA);
        stringBuffer.append(performance.getParam2());
        stringBuffer.append(Constants.Symbol.COMMA);
        stringBuffer.append(performance.getParam3());
        stringBuffer.append(Constants.Symbol.COMMA);
        for (String str : performance.getExtPramas().keySet()) {
            StringBuilder sbB = v.b(str, "=");
            sbB.append((String) performance.getExtPramas().get(str));
            sbB.append("^");
            stringBuffer.append(sbB.toString());
        }
        return stringBuffer.toString();
    }
}
