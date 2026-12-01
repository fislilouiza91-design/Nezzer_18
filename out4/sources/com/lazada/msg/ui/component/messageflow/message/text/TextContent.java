package com.lazada.msg.ui.component.messageflow.message.text;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TextContent implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 1;
    public List<String> callUserIds;
    public String flag;
    public String title;
    public String translateText;
    public List<String> urls;

    public TextContent() {
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-356351319")) {
            return (String) iSurgeon.surgeon$dispatch("-356351319", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("TextContent{title='");
        sb.append(this.title);
        sb.append("', callUserIds=");
        sb.append(this.callUserIds);
        sb.append(", urls=");
        sb.append(this.urls);
        sb.append(", translateText=");
        sb.append(this.translateText);
        sb.append(", flag");
        return z0.b(sb, this.flag, '}');
    }

    public TextContent(String str) {
        this.title = str;
    }

    public TextContent(String str, List<String> list) {
        this.title = str;
        this.callUserIds = list;
    }

    public TextContent(String str, List<String> list, List<String> list2) {
        this.title = str;
        this.callUserIds = list;
        this.urls = list2;
    }
}
