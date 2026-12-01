package com.alibaba.sky.auth.user.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class CpfVerifyRequestParams implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = -47222717408679856L;
    String complianceRuleId;
    String complianceRuleType;
    String complianceSafeTicket;
    String countryCode;
    String email;
    String password;
    String registerFrom;
    String registerType;
    String safeTicket;
    String verificationSafeTicket;
    String verificationSafeTicketType;

    public String getComplianceRuleId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-46676450") ? (String) iSurgeon.surgeon$dispatch("-46676450", new Object[]{this}) : this.complianceRuleId;
    }

    public String getComplianceRuleType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "47789245") ? (String) iSurgeon.surgeon$dispatch("47789245", new Object[]{this}) : this.complianceRuleType;
    }

    public String getComplianceSafeTicket() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "8866528") ? (String) iSurgeon.surgeon$dispatch("8866528", new Object[]{this}) : this.complianceSafeTicket;
    }

    public String getCountryCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-141968339") ? (String) iSurgeon.surgeon$dispatch("-141968339", new Object[]{this}) : this.countryCode;
    }

    public String getEmail() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1091055078") ? (String) iSurgeon.surgeon$dispatch("1091055078", new Object[]{this}) : this.email;
    }

    public String getPassword() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1140176391") ? (String) iSurgeon.surgeon$dispatch("1140176391", new Object[]{this}) : this.password;
    }

    public String getRegisterFrom() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1414932775") ? (String) iSurgeon.surgeon$dispatch("-1414932775", new Object[]{this}) : this.registerFrom;
    }

    public String getRegisterType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1663506839") ? (String) iSurgeon.surgeon$dispatch("-1663506839", new Object[]{this}) : this.registerType;
    }

    public String getSafeTicket() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "726979877") ? (String) iSurgeon.surgeon$dispatch("726979877", new Object[]{this}) : this.safeTicket;
    }

    public String getVerificationSafeTicket() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1059025760") ? (String) iSurgeon.surgeon$dispatch("-1059025760", new Object[]{this}) : this.verificationSafeTicket;
    }

    public String getVerificationSafeTicketType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "672918650") ? (String) iSurgeon.surgeon$dispatch("672918650", new Object[]{this}) : this.verificationSafeTicketType;
    }

    public void setComplianceRuleId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1676202624")) {
            iSurgeon.surgeon$dispatch("1676202624", new Object[]{this, str});
        } else {
            this.complianceRuleId = str;
        }
    }

    public void setComplianceRuleType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1439460033")) {
            iSurgeon.surgeon$dispatch("1439460033", new Object[]{this, str});
        } else {
            this.complianceRuleType = str;
        }
    }

    public void setComplianceSafeTicket(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-667448322")) {
            iSurgeon.surgeon$dispatch("-667448322", new Object[]{this, str});
        } else {
            this.complianceSafeTicket = str;
        }
    }

    public void setCountryCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1888964841")) {
            iSurgeon.surgeon$dispatch("1888964841", new Object[]{this, str});
        } else {
            this.countryCode = str;
        }
    }

    public void setEmail(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1954336592")) {
            iSurgeon.surgeon$dispatch("1954336592", new Object[]{this, str});
        } else {
            this.email = str;
        }
    }

    public void setPassword(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1103401911")) {
            iSurgeon.surgeon$dispatch("1103401911", new Object[]{this, str});
        } else {
            this.password = str;
        }
    }

    public void setRegisterFrom(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-515362011")) {
            iSurgeon.surgeon$dispatch("-515362011", new Object[]{this, str});
        } else {
            this.registerFrom = str;
        }
    }

    public void setRegisterType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "368776597")) {
            iSurgeon.surgeon$dispatch("368776597", new Object[]{this, str});
        } else {
            this.registerType = str;
        }
    }

    public void setSafeTicket(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1048343719")) {
            iSurgeon.surgeon$dispatch("-1048343719", new Object[]{this, str});
        } else {
            this.safeTicket = str;
        }
    }

    public void setVerificationSafeTicket(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1316211394")) {
            iSurgeon.surgeon$dispatch("-1316211394", new Object[]{this, str});
        } else {
            this.verificationSafeTicket = str;
        }
    }

    public void setVerificationSafeTicketType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-736758108")) {
            iSurgeon.surgeon$dispatch("-736758108", new Object[]{this, str});
        } else {
            this.verificationSafeTicketType = str;
        }
    }
}
