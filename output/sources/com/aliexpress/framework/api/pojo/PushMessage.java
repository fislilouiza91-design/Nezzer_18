package com.aliexpress.framework.api.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.Date;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class PushMessage implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String MSG_TYPE_MSG = "msg";
    public static final String MSG_TYPE_ORDER_MSG = "icbu_ae_order_msg";
    public static final String MSG_TYPE_ORDER_STATUS = "icbu_ae_order";
    public static final String MSG_TYPE_PROMOTION = "icbu_ae_promotion";
    public static final String MSG_TYPE_START = "start";
    public static final String MSG_TYPE_TREND_ALERT = "icbu_ae_trends_alert";
    public static final String MSG_TYPE_UGC = "icbu_ae_ugc";
    public static final String MSG_TYPE_WEB = "icbu_ae_web";
    public static final String MSG_TYPE_WISH_LIST_MSG = "icbu_ae_wishlist";
    public Map<String, String> args;

    /* JADX INFO: renamed from: ct, reason: collision with root package name */
    public Date f27406ct;
    public String detail;
    public String icon;
    public String img;
    public String msgType;
    public String promotionId;
    public String seid;
    public String subject;
    private String task_uuid;
    public String url;

    public Map<String, String> getArgs() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-502293602") ? (Map) iSurgeon.surgeon$dispatch("-502293602", new Object[]{this}) : this.args;
    }

    public Date getCt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1639995202") ? (Date) iSurgeon.surgeon$dispatch("1639995202", new Object[]{this}) : this.f27406ct;
    }

    public String getDetail() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1006251083") ? (String) iSurgeon.surgeon$dispatch("1006251083", new Object[]{this}) : this.detail;
    }

    public String getIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1586039859") ? (String) iSurgeon.surgeon$dispatch("1586039859", new Object[]{this}) : this.icon;
    }

    public String getImg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "723495871") ? (String) iSurgeon.surgeon$dispatch("723495871", new Object[]{this}) : this.img;
    }

    public String getMsgType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "29661655") ? (String) iSurgeon.surgeon$dispatch("29661655", new Object[]{this}) : this.msgType;
    }

    public String getPromotionId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-767885158") ? (String) iSurgeon.surgeon$dispatch("-767885158", new Object[]{this}) : this.promotionId;
    }

    public String getSeid() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "635428007") ? (String) iSurgeon.surgeon$dispatch("635428007", new Object[]{this}) : this.seid;
    }

    public String getSubject() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1931847128") ? (String) iSurgeon.surgeon$dispatch("-1931847128", new Object[]{this}) : this.subject;
    }

    public String getTask_uuid() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1574584207") ? (String) iSurgeon.surgeon$dispatch("-1574584207", new Object[]{this}) : this.task_uuid;
    }

    public String getUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2062791829") ? (String) iSurgeon.surgeon$dispatch("-2062791829", new Object[]{this}) : this.url;
    }

    public boolean isMsg() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "212058057")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("212058057", new Object[]{this})).booleanValue();
        }
        String str = this.msgType;
        return str != null && str.equals("msg");
    }

    public boolean isOrderMsg() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-449843083")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-449843083", new Object[]{this})).booleanValue();
        }
        String str = this.msgType;
        return str != null && str.equals(MSG_TYPE_ORDER_MSG);
    }

    public boolean isOrderStatusMsg() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1550179001")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1550179001", new Object[]{this})).booleanValue();
        }
        String str = this.msgType;
        return str != null && str.equals(MSG_TYPE_ORDER_STATUS);
    }

    public boolean isPromotion() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1329944921")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1329944921", new Object[]{this})).booleanValue();
        }
        String str = this.msgType;
        return str != null && str.equals(MSG_TYPE_PROMOTION);
    }

    public boolean isStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "282546952")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("282546952", new Object[]{this})).booleanValue();
        }
        String str = this.msgType;
        return str != null && str.equals("start");
    }

    public boolean isTrendAlert() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1053743927")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1053743927", new Object[]{this})).booleanValue();
        }
        String str = this.msgType;
        return str != null && str.equals(MSG_TYPE_TREND_ALERT);
    }

    public boolean isUGC() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "399383865")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("399383865", new Object[]{this})).booleanValue();
        }
        String str = this.msgType;
        return str != null && str.equals(MSG_TYPE_UGC);
    }

    public boolean isWeb() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "485271318")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("485271318", new Object[]{this})).booleanValue();
        }
        String str = this.msgType;
        return str != null && str.equals(MSG_TYPE_WEB);
    }

    public boolean isWishListMsg() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1951656690")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1951656690", new Object[]{this})).booleanValue();
        }
        String str = this.msgType;
        return str != null && str.equals(MSG_TYPE_WISH_LIST_MSG);
    }

    public void setArgs(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1981211832")) {
            iSurgeon.surgeon$dispatch("-1981211832", new Object[]{this, map});
        } else {
            this.args = map;
        }
    }

    public void setCt(Date date) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-631421526")) {
            iSurgeon.surgeon$dispatch("-631421526", new Object[]{this, date});
        } else {
            this.f27406ct = date;
        }
    }

    public void setDetail(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-266079501")) {
            iSurgeon.surgeon$dispatch("-266079501", new Object[]{this, str});
        } else {
            this.detail = str;
        }
    }

    public void setIcon(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1629838603")) {
            iSurgeon.surgeon$dispatch("1629838603", new Object[]{this, str});
        } else {
            this.icon = str;
        }
    }

    public void setImg(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1922883689")) {
            iSurgeon.surgeon$dispatch("-1922883689", new Object[]{this, str});
        } else {
            this.img = str;
        }
    }

    public void setMsgType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-696742273")) {
            iSurgeon.surgeon$dispatch("-696742273", new Object[]{this, str});
        } else {
            this.msgType = str;
        }
    }

    public void setPromotionId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-334587364")) {
            iSurgeon.surgeon$dispatch("-334587364", new Object[]{this, str});
        } else {
            this.promotionId = str;
        }
    }

    public void setSeid(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2069325033")) {
            iSurgeon.surgeon$dispatch("-2069325033", new Object[]{this, str});
        } else {
            this.seid = str;
        }
    }

    public void setSubject(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1373972402")) {
            iSurgeon.surgeon$dispatch("-1373972402", new Object[]{this, str});
        } else {
            this.subject = str;
        }
    }

    public void setTask_uuid(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "762292261")) {
            iSurgeon.surgeon$dispatch("762292261", new Object[]{this, str});
        } else {
            this.task_uuid = str;
        }
    }

    public void setUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1896510827")) {
            iSurgeon.surgeon$dispatch("1896510827", new Object[]{this, str});
        } else {
            this.url = str;
        }
    }
}
