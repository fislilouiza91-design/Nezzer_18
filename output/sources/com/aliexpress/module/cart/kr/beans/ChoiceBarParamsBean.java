package com.aliexpress.module.cart.kr.beans;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ChoiceBarParamsBean implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String endColor;
    private String noticeText;
    private List<SimplePoints> points;
    private String progress;
    private String startColor;
    private String type;

    public static class SimplePoints implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String location;
        private Boolean reached;

        public String getLocation() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1093351907") ? (String) iSurgeon.surgeon$dispatch("-1093351907", new Object[]{this}) : this.location;
        }

        public Boolean getReached() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1614467907") ? (Boolean) iSurgeon.surgeon$dispatch("-1614467907", new Object[]{this}) : this.reached;
        }

        public void setLocation(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "583501409")) {
                iSurgeon.surgeon$dispatch("583501409", new Object[]{this, str});
            } else {
                this.location = str;
            }
        }

        public void setReached(Boolean bool) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1639586433")) {
                iSurgeon.surgeon$dispatch("1639586433", new Object[]{this, bool});
            } else {
                this.reached = bool;
            }
        }
    }

    public String getEndColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-494100153") ? (String) iSurgeon.surgeon$dispatch("-494100153", new Object[]{this}) : this.endColor;
    }

    public String getNoticeText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1615892316") ? (String) iSurgeon.surgeon$dispatch("-1615892316", new Object[]{this}) : this.noticeText;
    }

    public List<SimplePoints> getPoints() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1425310071") ? (List) iSurgeon.surgeon$dispatch("-1425310071", new Object[]{this}) : this.points;
    }

    public String getProgress() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-548997204") ? (String) iSurgeon.surgeon$dispatch("-548997204", new Object[]{this}) : this.progress;
    }

    public String getStartColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-292004192") ? (String) iSurgeon.surgeon$dispatch("-292004192", new Object[]{this}) : this.startColor;
    }

    public String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "783480377") ? (String) iSurgeon.surgeon$dispatch("783480377", new Object[]{this}) : this.type;
    }

    public void setEndColor(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1980436599")) {
            iSurgeon.surgeon$dispatch("1980436599", new Object[]{this, str});
        } else {
            this.endColor = str;
        }
    }

    public void setNoticeText(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-662937670")) {
            iSurgeon.surgeon$dispatch("-662937670", new Object[]{this, str});
        } else {
            this.noticeText = str;
        }
    }

    public void setPoints(List<SimplePoints> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-622149277")) {
            iSurgeon.surgeon$dispatch("-622149277", new Object[]{this, list});
        } else {
            this.points = list;
        }
    }

    public void setProgress(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "278628018")) {
            iSurgeon.surgeon$dispatch("278628018", new Object[]{this, str});
        } else {
            this.progress = str;
        }
    }

    public void setStartColor(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1722888510")) {
            iSurgeon.surgeon$dispatch("1722888510", new Object[]{this, str});
        } else {
            this.startColor = str;
        }
    }

    public void setType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1774668859")) {
            iSurgeon.surgeon$dispatch("-1774668859", new Object[]{this, str});
        } else {
            this.type = str;
        }
    }
}
