package com.taobao.message.sync.network.syncdata;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import java.util.Map;
import mtopsdk.mtop.domain.MtopRequest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SyncDataRequest extends MtopRequest {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final Integer SOURCE_VALUE_ACTIVE = 1;
    public static final Integer SOURCE_VALUE_PASSIVE = 0;
    private int accountType;
    private Map<String, Long> dataTypeIdMap;
    private String fetchSize;
    private int namespace;
    private Integer source;
    private String API_NAME = "mtop.taobao.wireless.lz.buyer.sync";
    private String VERSION = "1.0";
    private boolean NEED_ECODE = true;
    private boolean NEED_SESSION = true;
    private String sdkVersion = "1";
    private String protocolVersion = "1";

    public SyncDataRequest() {
        setApiName("mtop.taobao.wireless.lz.buyer.sync");
        setVersion(this.VERSION);
        setNeedEcode(this.NEED_ECODE);
        setNeedSession(this.NEED_SESSION);
    }

    public int getAccountType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "424427500") ? ((Integer) iSurgeon.surgeon$dispatch("424427500", new Object[]{this})).intValue() : this.accountType;
    }

    @Override // mtopsdk.mtop.domain.MtopRequest
    public String getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1048960096")) {
            return (String) iSurgeon.surgeon$dispatch("-1048960096", new Object[]{this});
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(OfficialTabModelKey.NAMESPACE, Integer.valueOf(this.namespace));
        jSONObject.put("accountType", Integer.valueOf(this.accountType));
        jSONObject.put("dataTypeIdMap", JSON.toJSONString(this.dataTypeIdMap));
        jSONObject.put("fetchSize", this.fetchSize);
        jSONObject.put("sdkVersion", this.sdkVersion);
        jSONObject.put("source", this.source);
        jSONObject.put("protocolVersion", this.protocolVersion);
        return jSONObject.toJSONString();
    }

    public Map<String, Long> getDataTypeIdMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1284361944") ? (Map) iSurgeon.surgeon$dispatch("1284361944", new Object[]{this}) : this.dataTypeIdMap;
    }

    public String getFetchSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1795271643") ? (String) iSurgeon.surgeon$dispatch("1795271643", new Object[]{this}) : this.fetchSize;
    }

    public int getNamespace() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1325942744") ? ((Integer) iSurgeon.surgeon$dispatch("1325942744", new Object[]{this})).intValue() : this.namespace;
    }

    public String getProtocolVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1198889184") ? (String) iSurgeon.surgeon$dispatch("1198889184", new Object[]{this}) : this.protocolVersion;
    }

    public String getSdkVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1945237748") ? (String) iSurgeon.surgeon$dispatch("1945237748", new Object[]{this}) : this.sdkVersion;
    }

    public Integer getSource() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1921089770") ? (Integer) iSurgeon.surgeon$dispatch("-1921089770", new Object[]{this}) : this.source;
    }

    public void setAccountType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1192414110")) {
            iSurgeon.surgeon$dispatch("1192414110", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.accountType = i;
        }
    }

    public void setDataTypeIdMap(Map<String, Long> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "443212982")) {
            iSurgeon.surgeon$dispatch("443212982", new Object[]{this, map});
        } else {
            this.dataTypeIdMap = map;
        }
    }

    public void setFetchSize(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2146358789")) {
            iSurgeon.surgeon$dispatch("-2146358789", new Object[]{this, str});
        } else {
            this.fetchSize = str;
        }
    }

    public void setNamespace(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "618106418")) {
            iSurgeon.surgeon$dispatch("618106418", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.namespace = i;
        }
    }

    public void setProtocolVersion(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1207327594")) {
            iSurgeon.surgeon$dispatch("-1207327594", new Object[]{this, str});
        } else {
            this.protocolVersion = str;
        }
    }

    public void setSdkVersion(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1937055382")) {
            iSurgeon.surgeon$dispatch("-1937055382", new Object[]{this, str});
        } else {
            this.sdkVersion = str;
        }
    }

    public void setSource(Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-744219788")) {
            iSurgeon.surgeon$dispatch("-744219788", new Object[]{this, num});
        } else {
            this.source = num;
        }
    }
}
