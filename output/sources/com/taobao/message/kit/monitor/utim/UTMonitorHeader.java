package com.taobao.message.kit.monitor.utim;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class UTMonitorHeader {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String bizDomain;
    public String errorCode;
    public String errorMsg;
    public String ext;
    public String id;
    public String log_step;
    public String progressSteps;
    public String taskId;
    public String traceId;
    public int type;
    public String venture;
    public String pageName = IMUTMonitorManager.PAGE_NAME;
    public JSONObject content = new JSONObject();
    public boolean needGroup = false;
    public String log_time = String.valueOf(System.currentTimeMillis());

    public void addProgressStep(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1830681369")) {
            iSurgeon.surgeon$dispatch("1830681369", new Object[]{this, str});
        } else {
            this.progressSteps = str;
        }
    }

    public Map<String, String> getMonitorMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "601261062")) {
            return (Map) iSurgeon.surgeon$dispatch("601261062", new Object[]{this});
        }
        HashMap map = new HashMap();
        map.put("venture", this.venture);
        map.put(TLogEventConst.PARAM_ERR_CODE, this.errorCode);
        map.put(TLogEventConst.PARAM_ERR_MSG, this.errorMsg);
        map.put("bizDomain", this.bizDomain);
        map.put("log_step", this.log_step);
        map.put("log_time", this.log_time);
        JSONObject jSONObject = this.content;
        if (jSONObject != null) {
            map.put("content", jSONObject.toString());
        }
        return map;
    }

    public boolean needGroup() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1362129412") ? ((Boolean) iSurgeon.surgeon$dispatch("1362129412", new Object[]{this})).booleanValue() : this.needGroup;
    }
}
