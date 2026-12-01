package com.taobao.message.orm_common.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ChatMessageBody {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int READ_STATUS = 1;
    public static final int UNREAD_STATUS = 0;
    private Map<String, Object> ext;
    private Map<String, Object> layoutData;
    private int layoutType;
    private int readStatus;
    private int remindType;
    private String templateData;
    private String templateInfo;
    private int templateType;

    public Map<String, Object> getExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1338032086") ? (Map) iSurgeon.surgeon$dispatch("1338032086", new Object[]{this}) : this.ext;
    }

    public Map<String, Object> getLayoutData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1370108439") ? (Map) iSurgeon.surgeon$dispatch("-1370108439", new Object[]{this}) : this.layoutData;
    }

    public int getLayoutType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1377893655") ? ((Integer) iSurgeon.surgeon$dispatch("1377893655", new Object[]{this})).intValue() : this.layoutType;
    }

    public int getReadStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1983908109") ? ((Integer) iSurgeon.surgeon$dispatch("-1983908109", new Object[]{this})).intValue() : this.readStatus;
    }

    public int getRemindType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-946414884") ? ((Integer) iSurgeon.surgeon$dispatch("-946414884", new Object[]{this})).intValue() : this.remindType;
    }

    public String getTemplateData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2121340540") ? (String) iSurgeon.surgeon$dispatch("2121340540", new Object[]{this}) : this.templateData;
    }

    public String getTemplateInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2079661696") ? (String) iSurgeon.surgeon$dispatch("-2079661696", new Object[]{this}) : this.templateInfo;
    }

    public int getTemplateType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-399347449") ? ((Integer) iSurgeon.surgeon$dispatch("-399347449", new Object[]{this})).intValue() : this.templateType;
    }

    public void setExt(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1881904248")) {
            iSurgeon.surgeon$dispatch("1881904248", new Object[]{this, map});
        } else {
            this.ext = map;
        }
    }

    public void setLayoutData(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "252639581")) {
            iSurgeon.surgeon$dispatch("252639581", new Object[]{this, map});
        } else {
            this.layoutData = map;
        }
    }

    public void setLayoutType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1175092629")) {
            iSurgeon.surgeon$dispatch("-1175092629", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.layoutType = i12;
        }
    }

    public void setReadStatus(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1983235087")) {
            iSurgeon.surgeon$dispatch("1983235087", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.readStatus = i12;
        }
    }

    public void setRemindType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-214213306")) {
            iSurgeon.surgeon$dispatch("-214213306", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.remindType = i12;
        }
    }

    public void setTemplateData(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1734928354")) {
            iSurgeon.surgeon$dispatch("1734928354", new Object[]{this, str});
        } else {
            this.templateData = str;
        }
    }

    public void setTemplateInfo(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "352877918")) {
            iSurgeon.surgeon$dispatch("352877918", new Object[]{this, str});
        } else {
            this.templateInfo = str;
        }
    }

    public void setTemplateType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1038567045")) {
            iSurgeon.surgeon$dispatch("-1038567045", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.templateType = i12;
        }
    }
}
