package com.aliexpress.module.cart.kr.beans;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class Points implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private PointAnimation animation;
    private DecreaseMoney decreaseMoney;
    private String location;
    private Boolean reached;
    private ThresholdMoney thresholdMoney;
    private String toolCode;

    public static class PointAnimation implements Serializable {
        public String animationGif;
        public String endPrice;
        public String startPrice;
        public String text;
        public String toolCode;
    }

    public PointAnimation getAnimation() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-212624207") ? (PointAnimation) iSurgeon.surgeon$dispatch("-212624207", new Object[]{this}) : this.animation;
    }

    public DecreaseMoney getDecreaseMoney() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2103579034") ? (DecreaseMoney) iSurgeon.surgeon$dispatch("-2103579034", new Object[]{this}) : this.decreaseMoney;
    }

    public String getLocation() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "738952843") ? (String) iSurgeon.surgeon$dispatch("738952843", new Object[]{this}) : this.location;
    }

    public Boolean getReached() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "217836843") ? (Boolean) iSurgeon.surgeon$dispatch("217836843", new Object[]{this}) : this.reached;
    }

    public ThresholdMoney getThresholdMoney() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1410564930") ? (ThresholdMoney) iSurgeon.surgeon$dispatch("1410564930", new Object[]{this}) : this.thresholdMoney;
    }

    public String getToolCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1097560453") ? (String) iSurgeon.surgeon$dispatch("-1097560453", new Object[]{this}) : this.toolCode;
    }

    public void setAnimation(PointAnimation pointAnimation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1388097923")) {
            iSurgeon.surgeon$dispatch("-1388097923", new Object[]{this, pointAnimation});
        } else {
            this.animation = pointAnimation;
        }
    }

    public void setDecreaseMoney(DecreaseMoney decreaseMoney) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1074837678")) {
            iSurgeon.surgeon$dispatch("1074837678", new Object[]{this, decreaseMoney});
        } else {
            this.decreaseMoney = decreaseMoney;
        }
    }

    public void setLocation(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1550373811")) {
            iSurgeon.surgeon$dispatch("1550373811", new Object[]{this, str});
        } else {
            this.location = str;
        }
    }

    public void setReached(Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1688508461")) {
            iSurgeon.surgeon$dispatch("-1688508461", new Object[]{this, bool});
        } else {
            this.reached = bool;
        }
    }

    public void setThresholdMoney(ThresholdMoney thresholdMoney) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1588394326")) {
            iSurgeon.surgeon$dispatch("-1588394326", new Object[]{this, thresholdMoney});
        } else {
            this.thresholdMoney = thresholdMoney;
        }
    }

    public void setToolCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "453036483")) {
            iSurgeon.surgeon$dispatch("453036483", new Object[]{this, str});
        } else {
            this.toolCode = str;
        }
    }
}
