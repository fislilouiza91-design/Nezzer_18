package com.lazada.msg.ui.chatsetting.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ProfileInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private boolean blocked;
    private String profileCountry;
    private int profileFlag;
    private String profileIcon;
    private String profileMemberContent;
    private String profileMemberIcon;
    private String profileName;
    private String sessionId;
    private String userId;

    public String getProfileCountry() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1002106089") ? (String) iSurgeon.surgeon$dispatch("1002106089", new Object[]{this}) : this.profileCountry;
    }

    public int getProfileFlag() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1336143100") ? ((Integer) iSurgeon.surgeon$dispatch("-1336143100", new Object[]{this})).intValue() : this.profileFlag;
    }

    public String getProfileIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-912557508") ? (String) iSurgeon.surgeon$dispatch("-912557508", new Object[]{this}) : this.profileIcon;
    }

    public String getProfileMemberContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2137915054") ? (String) iSurgeon.surgeon$dispatch("-2137915054", new Object[]{this}) : this.profileMemberContent;
    }

    public String getProfileMemberIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-909721354") ? (String) iSurgeon.surgeon$dispatch("-909721354", new Object[]{this}) : this.profileMemberIcon;
    }

    public String getProfileName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1563165874") ? (String) iSurgeon.surgeon$dispatch("-1563165874", new Object[]{this}) : this.profileName;
    }

    public String getSessionId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1583791371") ? (String) iSurgeon.surgeon$dispatch("1583791371", new Object[]{this}) : this.sessionId;
    }

    public String getUserId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-827166718") ? (String) iSurgeon.surgeon$dispatch("-827166718", new Object[]{this}) : this.userId;
    }

    public boolean isBlocked() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-51611012") ? ((Boolean) iSurgeon.surgeon$dispatch("-51611012", new Object[]{this})).booleanValue() : this.blocked;
    }

    public void setBlocked(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1746604686")) {
            iSurgeon.surgeon$dispatch("1746604686", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.blocked = z12;
        }
    }

    public void setProfileCountry(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1883410965")) {
            iSurgeon.surgeon$dispatch("1883410965", new Object[]{this, str});
        } else {
            this.profileCountry = str;
        }
    }

    public void setProfileFlag(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1845666938")) {
            iSurgeon.surgeon$dispatch("-1845666938", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.profileFlag = i12;
        }
    }

    public void setProfileIcon(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-524462918")) {
            iSurgeon.surgeon$dispatch("-524462918", new Object[]{this, str});
        } else {
            this.profileIcon = str;
        }
    }

    public void setProfileMemberContent(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1501799372")) {
            iSurgeon.surgeon$dispatch("1501799372", new Object[]{this, str});
        } else {
            this.profileMemberContent = str;
        }
    }

    public void setProfileMemberIcon(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1420563392")) {
            iSurgeon.surgeon$dispatch("-1420563392", new Object[]{this, str});
        } else {
            this.profileMemberIcon = str;
        }
    }

    public void setProfileName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "781514216")) {
            iSurgeon.surgeon$dispatch("781514216", new Object[]{this, str});
        } else {
            this.profileName = str;
        }
    }

    public void setSessionId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-112312629")) {
            iSurgeon.surgeon$dispatch("-112312629", new Object[]{this, str});
        } else {
            this.sessionId = str;
        }
    }

    public void setUserId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1267456484")) {
            iSurgeon.surgeon$dispatch("-1267456484", new Object[]{this, str});
        } else {
            this.userId = str;
        }
    }
}
