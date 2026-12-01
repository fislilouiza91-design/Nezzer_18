package com.aliexpress.module.cart.kr.beans;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ProgressBarVO implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private CurrentMoney currentMoney;
    private String currentMoneyStr;
    private String endColor;
    private List<Points> points;
    private String preProgress;
    private String progress;
    private String progressConfig;
    private Boolean progressFinish;
    private Boolean showProgressBar;
    private String startColor;
    private TotalMoney totalMoney;
    private String totalMoneyStr;
    private String type;

    public CurrentMoney getCurrentMoney() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2117814572") ? (CurrentMoney) iSurgeon.surgeon$dispatch("-2117814572", new Object[]{this}) : this.currentMoney;
    }

    public String getCurrentMoneyStr() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "104973560") ? (String) iSurgeon.surgeon$dispatch("104973560", new Object[]{this}) : this.currentMoneyStr;
    }

    public String getEndColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1967516624") ? (String) iSurgeon.surgeon$dispatch("-1967516624", new Object[]{this}) : this.endColor;
    }

    public List<Points> getPoints() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1320209906") ? (List) iSurgeon.surgeon$dispatch("1320209906", new Object[]{this}) : this.points;
    }

    public String getPreProgress() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1424842882") ? (String) iSurgeon.surgeon$dispatch("-1424842882", new Object[]{this}) : this.preProgress;
    }

    public String getProgress() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2022413675") ? (String) iSurgeon.surgeon$dispatch("-2022413675", new Object[]{this}) : this.progress;
    }

    public String getProgressConfig() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1029838199") ? (String) iSurgeon.surgeon$dispatch("1029838199", new Object[]{this}) : this.progressConfig;
    }

    public Boolean getProgressFinish() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2093657813") ? (Boolean) iSurgeon.surgeon$dispatch("2093657813", new Object[]{this}) : this.progressFinish;
    }

    public Boolean getShowProgressBar() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2136052742") ? (Boolean) iSurgeon.surgeon$dispatch("2136052742", new Object[]{this}) : this.showProgressBar;
    }

    public String getStartColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1093974857") ? (String) iSurgeon.surgeon$dispatch("1093974857", new Object[]{this}) : this.startColor;
    }

    public TotalMoney getTotalMoney() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-862945932") ? (TotalMoney) iSurgeon.surgeon$dispatch("-862945932", new Object[]{this}) : this.totalMoney;
    }

    public String getTotalMoneyStr() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1906554621") ? (String) iSurgeon.surgeon$dispatch("-1906554621", new Object[]{this}) : this.totalMoneyStr;
    }

    public String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-765966942") ? (String) iSurgeon.surgeon$dispatch("-765966942", new Object[]{this}) : this.type;
    }

    public void setCurrentMoney(CurrentMoney currentMoney) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1985653492")) {
            iSurgeon.surgeon$dispatch("1985653492", new Object[]{this, currentMoney});
        } else {
            this.currentMoney = currentMoney;
        }
    }

    public void setCurrentMoneyStr(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-758973570")) {
            iSurgeon.surgeon$dispatch("-758973570", new Object[]{this, str});
        } else {
            this.currentMoneyStr = str;
        }
    }

    public void setEndColor(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-745801042")) {
            iSurgeon.surgeon$dispatch("-745801042", new Object[]{this, str});
        } else {
            this.endColor = str;
        }
    }

    public void setPoints(List<Points> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1410375910")) {
            iSurgeon.surgeon$dispatch("-1410375910", new Object[]{this, list});
        } else {
            this.points = list;
        }
    }

    public void setPreProgress(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "774559672")) {
            iSurgeon.surgeon$dispatch("774559672", new Object[]{this, str});
        } else {
            this.preProgress = str;
        }
    }

    public void setProgress(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1847357673")) {
            iSurgeon.surgeon$dispatch("1847357673", new Object[]{this, str});
        } else {
            this.progress = str;
        }
    }

    public void setProgressConfig(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1551860921")) {
            iSurgeon.surgeon$dispatch("-1551860921", new Object[]{this, str});
        } else {
            this.progressConfig = str;
        }
    }

    public void setProgressFinish(Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "791507969")) {
            iSurgeon.surgeon$dispatch("791507969", new Object[]{this, bool});
        } else {
            this.progressFinish = bool;
        }
    }

    public void setShowProgressBar(Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "652142680")) {
            iSurgeon.surgeon$dispatch("652142680", new Object[]{this, bool});
        } else {
            this.showProgressBar = bool;
        }
    }

    public void setStartColor(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1738566069")) {
            iSurgeon.surgeon$dispatch("1738566069", new Object[]{this, str});
        } else {
            this.startColor = str;
        }
    }

    public void setTotalMoney(TotalMoney totalMoney) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1970935542")) {
            iSurgeon.surgeon$dispatch("-1970935542", new Object[]{this, totalMoney});
        } else {
            this.totalMoney = totalMoney;
        }
    }

    public void setTotalMoneyStr(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-842314797")) {
            iSurgeon.surgeon$dispatch("-842314797", new Object[]{this, str});
        } else {
            this.totalMoneyStr = str;
        }
    }

    public void setType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1732071804")) {
            iSurgeon.surgeon$dispatch("1732071804", new Object[]{this, str});
        } else {
            this.type = str;
        }
    }
}
