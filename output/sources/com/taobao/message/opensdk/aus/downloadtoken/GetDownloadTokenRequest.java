package com.taobao.message.opensdk.aus.downloadtoken;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import sx1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class GetDownloadTokenRequest implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String API_NAME;
    private Integer heigth;
    private String objectKey;
    private int rotation;
    private Integer width;
    private String VERSION = "1.0";
    private boolean NEED_ECODE = true;
    private boolean NEED_SESSION = true;
    private String accessKey = Env.getMtopAccessKey();
    private String accessToken = Env.getMtopAccessToken();

    public String getAPI_NAME() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-317457424") ? (String) iSurgeon.surgeon$dispatch("-317457424", new Object[]{this}) : this.API_NAME;
    }

    public String getAccessKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1676137137") ? (String) iSurgeon.surgeon$dispatch("1676137137", new Object[]{this}) : this.accessKey;
    }

    public String getAccessToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1404881013") ? (String) iSurgeon.surgeon$dispatch("-1404881013", new Object[]{this}) : this.accessToken;
    }

    public Integer getHeigth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-849358600") ? (Integer) iSurgeon.surgeon$dispatch("-849358600", new Object[]{this}) : this.heigth;
    }

    public String getObjectKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-5669258") ? (String) iSurgeon.surgeon$dispatch("-5669258", new Object[]{this}) : this.objectKey;
    }

    public int getRotation() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-81189387") ? ((Integer) iSurgeon.surgeon$dispatch("-81189387", new Object[]{this})).intValue() : this.rotation;
    }

    public String getVERSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "405013358") ? (String) iSurgeon.surgeon$dispatch("405013358", new Object[]{this}) : this.VERSION;
    }

    public Integer getWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1445490475") ? (Integer) iSurgeon.surgeon$dispatch("1445490475", new Object[]{this}) : this.width;
    }

    public boolean isNEED_ECODE() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "589684549") ? ((Boolean) iSurgeon.surgeon$dispatch("589684549", new Object[]{this})).booleanValue() : this.NEED_ECODE;
    }

    public boolean isNEED_SESSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "935554689") ? ((Boolean) iSurgeon.surgeon$dispatch("935554689", new Object[]{this})).booleanValue() : this.NEED_SESSION;
    }

    public void setAPI_NAME(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1133573394")) {
            iSurgeon.surgeon$dispatch("-1133573394", new Object[]{this, str});
        } else {
            this.API_NAME = str;
        }
    }

    public void setAccessKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1544561179")) {
            iSurgeon.surgeon$dispatch("-1544561179", new Object[]{this, str});
        } else {
            this.accessKey = str;
        }
    }

    public void setAccessToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1393377611")) {
            iSurgeon.surgeon$dispatch("1393377611", new Object[]{this, str});
        } else {
            this.accessToken = str;
        }
    }

    public void setHeigth(Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1880291886")) {
            iSurgeon.surgeon$dispatch("-1880291886", new Object[]{this, num});
        } else {
            this.heigth = num;
        }
    }

    public void setNEED_ECODE(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1141079671")) {
            iSurgeon.surgeon$dispatch("-1141079671", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.NEED_ECODE = z12;
        }
    }

    public void setNEED_SESSION(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "951499853")) {
            iSurgeon.surgeon$dispatch("951499853", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.NEED_SESSION = z12;
        }
    }

    public void setObjectKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2140951872")) {
            iSurgeon.surgeon$dispatch("-2140951872", new Object[]{this, str});
        } else {
            this.objectKey = str;
        }
    }

    public void setRotation(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1606088627")) {
            iSurgeon.surgeon$dispatch("-1606088627", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.rotation = i12;
        }
    }

    public void setVERSION(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1945741368")) {
            iSurgeon.surgeon$dispatch("-1945741368", new Object[]{this, str});
        } else {
            this.VERSION = str;
        }
    }

    public void setWidth(Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "761714279")) {
            iSurgeon.surgeon$dispatch("761714279", new Object[]{this, num});
        } else {
            this.width = num;
        }
    }
}
