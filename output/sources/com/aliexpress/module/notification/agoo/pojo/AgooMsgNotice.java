package com.aliexpress.module.notification.agoo.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AgooMsgNotice implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 2670297724304717846L;
    private String img;
    private String sound;
    private String text;
    private String title;
    private String url;

    public String getImg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1645312150") ? (String) iSurgeon.surgeon$dispatch("-1645312150", new Object[]{this}) : this.img;
    }

    public String getSound() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2109354934") ? (String) iSurgeon.surgeon$dispatch("2109354934", new Object[]{this}) : this.sound;
    }

    public String getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1269609316") ? (String) iSurgeon.surgeon$dispatch("-1269609316", new Object[]{this}) : this.text;
    }

    public String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-818082177") ? (String) iSurgeon.surgeon$dispatch("-818082177", new Object[]{this}) : this.title;
    }

    public String getUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-136632554") ? (String) iSurgeon.surgeon$dispatch("-136632554", new Object[]{this}) : this.url;
    }

    public void setImg(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1953478988")) {
            iSurgeon.surgeon$dispatch("1953478988", new Object[]{this, str});
        } else {
            this.img = str;
        }
    }

    public void setSound(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-838106240")) {
            iSurgeon.surgeon$dispatch("-838106240", new Object[]{this, str});
        } else {
            this.sound = str;
        }
    }

    public void setText(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-995939902")) {
            iSurgeon.surgeon$dispatch("-995939902", new Object[]{this, str});
        } else {
            this.text = str;
        }
    }

    public void setTitle(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1394343465")) {
            iSurgeon.surgeon$dispatch("-1394343465", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }

    public void setUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1477906208")) {
            iSurgeon.surgeon$dispatch("1477906208", new Object[]{this, str});
        } else {
            this.url = str;
        }
    }
}
