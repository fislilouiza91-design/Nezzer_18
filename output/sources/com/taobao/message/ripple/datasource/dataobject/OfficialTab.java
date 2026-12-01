package com.taobao.message.ripple.datasource.dataobject;

import android.taobao.windvane.webview.c;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OfficialTab {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private int accountType;
    private Code code;
    private Map<String, String> ext;
    private String icon;
    private int namespace;
    private int order;
    private Code parentSessionCode;
    private String publicAccountId;
    private Code sessionCode;
    private int sessionType;
    private int status;
    private boolean subscribeBindPush;
    private String subscribeLevel;
    private String title;

    public int getAccountType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "64078780") ? ((Integer) iSurgeon.surgeon$dispatch("64078780", new Object[]{this})).intValue() : this.accountType;
    }

    public Code getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "433469816") ? (Code) iSurgeon.surgeon$dispatch("433469816", new Object[]{this}) : this.code;
    }

    public Map<String, String> getExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-230086300") ? (Map) iSurgeon.surgeon$dispatch("-230086300", new Object[]{this}) : this.ext;
    }

    public String getIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1902382401") ? (String) iSurgeon.surgeon$dispatch("-1902382401", new Object[]{this}) : this.icon;
    }

    public int getNamespace() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "364674984") ? ((Integer) iSurgeon.surgeon$dispatch("364674984", new Object[]{this})).intValue() : this.namespace;
    }

    public int getOrder() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1915361877") ? ((Integer) iSurgeon.surgeon$dispatch("1915361877", new Object[]{this})).intValue() : this.order;
    }

    public Code getParentSessionCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1525940958") ? (Code) iSurgeon.surgeon$dispatch("-1525940958", new Object[]{this}) : this.parentSessionCode;
    }

    public String getPublicAccountId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1416222255") ? (String) iSurgeon.surgeon$dispatch("1416222255", new Object[]{this}) : this.publicAccountId;
    }

    public Code getSessionCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-407400680") ? (Code) iSurgeon.surgeon$dispatch("-407400680", new Object[]{this}) : this.sessionCode;
    }

    public int getSessionType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1118384947") ? ((Integer) iSurgeon.surgeon$dispatch("1118384947", new Object[]{this})).intValue() : this.sessionType;
    }

    public int getStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1864342683") ? ((Integer) iSurgeon.surgeon$dispatch("1864342683", new Object[]{this})).intValue() : this.status;
    }

    public String getSubscribeLevel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1686680992") ? (String) iSurgeon.surgeon$dispatch("-1686680992", new Object[]{this}) : this.subscribeLevel;
    }

    public String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1493148536") ? (String) iSurgeon.surgeon$dispatch("-1493148536", new Object[]{this}) : this.title;
    }

    public boolean isSubscribeBindPush() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1620976867") ? ((Boolean) iSurgeon.surgeon$dispatch("-1620976867", new Object[]{this})).booleanValue() : this.subscribeBindPush;
    }

    public void setAccountType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1388461618")) {
            iSurgeon.surgeon$dispatch("-1388461618", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.accountType = i12;
        }
    }

    public void setCode(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "810479258")) {
            iSurgeon.surgeon$dispatch("810479258", new Object[]{this, code});
        } else {
            this.code = code;
        }
    }

    public void setExt(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "514874538")) {
            iSurgeon.surgeon$dispatch("514874538", new Object[]{this, map});
        } else {
            this.ext = map;
        }
    }

    public void setIcon(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "862930943")) {
            iSurgeon.surgeon$dispatch("862930943", new Object[]{this, str});
        } else {
            this.icon = str;
        }
    }

    public void setNamespace(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "883576930")) {
            iSurgeon.surgeon$dispatch("883576930", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.namespace = i12;
        }
    }

    public void setOrder(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "795698517")) {
            iSurgeon.surgeon$dispatch("795698517", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.order = i12;
        }
    }

    public void setParentSessionCode(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-767205992")) {
            iSurgeon.surgeon$dispatch("-767205992", new Object[]{this, code});
        } else {
            this.parentSessionCode = code;
        }
    }

    public void setPublicAccountId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1235030311")) {
            iSurgeon.surgeon$dispatch("1235030311", new Object[]{this, str});
        } else {
            this.publicAccountId = str;
        }
    }

    public void setSessionCode(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-701992606")) {
            iSurgeon.surgeon$dispatch("-701992606", new Object[]{this, code});
        } else {
            this.sessionCode = code;
        }
    }

    public void setSessionType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1230258487")) {
            iSurgeon.surgeon$dispatch("1230258487", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.sessionType = i12;
        }
    }

    public void setStatus(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1560757913")) {
            iSurgeon.surgeon$dispatch("-1560757913", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.status = i12;
        }
    }

    public void setSubscribeBindPush(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1138354375")) {
            iSurgeon.surgeon$dispatch("-1138354375", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.subscribeBindPush = z12;
        }
    }

    public void setSubscribeLevel(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "135390078")) {
            iSurgeon.surgeon$dispatch("135390078", new Object[]{this, str});
        } else {
            this.subscribeLevel = str;
        }
    }

    public void setTitle(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-846564114")) {
            iSurgeon.surgeon$dispatch("-846564114", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }

    @NonNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "972561746")) {
            return (String) iSurgeon.surgeon$dispatch("972561746", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("OfficialTab{namespace=");
        sb2.append(this.namespace);
        sb2.append(", code=");
        sb2.append(this.code);
        sb2.append(", sessionCode=");
        sb2.append(this.sessionCode);
        sb2.append(", sessionType=");
        sb2.append(this.sessionType);
        sb2.append(", parentSessionCode=");
        sb2.append(this.parentSessionCode);
        sb2.append(", title='");
        sb2.append(this.title);
        sb2.append("', icon='");
        sb2.append(this.icon);
        sb2.append("', publicAccountId='");
        sb2.append(this.publicAccountId);
        sb2.append("', accountType=");
        sb2.append(this.accountType);
        sb2.append(", subscribeLevel='");
        sb2.append(this.subscribeLevel);
        sb2.append("', subscribeBindPush=");
        sb2.append(this.subscribeBindPush);
        sb2.append(", order=");
        sb2.append(this.order);
        sb2.append(", status=");
        return c.a(sb2, this.status, '}');
    }
}
