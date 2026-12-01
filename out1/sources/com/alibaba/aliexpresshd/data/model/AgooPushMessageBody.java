package com.alibaba.aliexpresshd.data.model;

import androidx.room.ColumnInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AgooPushMessageBody implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private AgooPushMessageBodyContent content;
    private AgooPushMessageBodyExts exts;
    private String img;
    private String sound;

    @ColumnInfo(name = "template_type")
    private String templateType;
    private String text;
    private String title;
    private String url;

    @ColumnInfo(name = "view_type")
    private int viewType = 0;

    public AgooPushMessageBodyContent getContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "207266538") ? (AgooPushMessageBodyContent) iSurgeon.surgeon$dispatch("207266538", new Object[]{this}) : this.content;
    }

    public AgooPushMessageBodyExts getExts() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2027028960") ? (AgooPushMessageBodyExts) iSurgeon.surgeon$dispatch("-2027028960", new Object[]{this}) : this.exts;
    }

    public String getImg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-958867350") ? (String) iSurgeon.surgeon$dispatch("-958867350", new Object[]{this}) : this.img;
    }

    public String getSound() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "357844150") ? (String) iSurgeon.surgeon$dispatch("357844150", new Object[]{this}) : this.sound;
    }

    public String getTemplateType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "772479939") ? (String) iSurgeon.surgeon$dispatch("772479939", new Object[]{this}) : this.templateType;
    }

    public String getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1464656996") ? (String) iSurgeon.surgeon$dispatch("-1464656996", new Object[]{this}) : this.text;
    }

    public String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1725374335") ? (String) iSurgeon.surgeon$dispatch("1725374335", new Object[]{this}) : this.title;
    }

    public String getUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "549812246") ? (String) iSurgeon.surgeon$dispatch("549812246", new Object[]{this}) : this.url;
    }

    public int getViewType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-847746075") ? ((Integer) iSurgeon.surgeon$dispatch("-847746075", new Object[]{this})).intValue() : this.viewType;
    }

    public void setContent(AgooPushMessageBodyContent agooPushMessageBodyContent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1173112352")) {
            iSurgeon.surgeon$dispatch("-1173112352", new Object[]{this, agooPushMessageBodyContent});
        } else {
            this.content = agooPushMessageBodyContent;
        }
    }

    public void setExts(AgooPushMessageBodyExts agooPushMessageBodyExts) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1265610462")) {
            iSurgeon.surgeon$dispatch("1265610462", new Object[]{this, agooPushMessageBodyExts});
        } else {
            this.exts = agooPushMessageBodyExts;
        }
    }

    public void setImg(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1758431308")) {
            iSurgeon.surgeon$dispatch("1758431308", new Object[]{this, str});
        } else {
            this.img = str;
        }
    }

    public void setSound(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "699634304")) {
            iSurgeon.surgeon$dispatch("699634304", new Object[]{this, str});
        } else {
            this.sound = str;
        }
    }

    public void setTemplateType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1425044613")) {
            iSurgeon.surgeon$dispatch("-1425044613", new Object[]{this, str});
        } else {
            this.templateType = str;
        }
    }

    public void setText(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1547516610")) {
            iSurgeon.surgeon$dispatch("1547516610", new Object[]{this, str});
        } else {
            this.text = str;
        }
    }

    public void setTitle(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "143397079")) {
            iSurgeon.surgeon$dispatch("143397079", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }

    public void setUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1282858528")) {
            iSurgeon.surgeon$dispatch("1282858528", new Object[]{this, str});
        } else {
            this.url = str;
        }
    }

    public void setViewType(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "400457821")) {
            iSurgeon.surgeon$dispatch("400457821", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.viewType = i10;
        }
    }
}
