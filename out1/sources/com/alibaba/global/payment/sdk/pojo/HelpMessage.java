package com.alibaba.global.payment.sdk.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class HelpMessage implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JSONField(name = "helpMessageBgColor")
    @Nullable
    private String helpMessageBgColor;

    @JSONField(name = "helpMessageContent")
    @Nullable
    private String helpMessageContent;

    @JSONField(name = "helpMessageContentColor")
    @Nullable
    private String helpMessageContentColor;

    @Nullable
    public String getHelpMessageBgColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-626936476") ? (String) iSurgeon.surgeon$dispatch("-626936476", new Object[]{this}) : this.helpMessageBgColor;
    }

    @Nullable
    public String getHelpMessageContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-835512257") ? (String) iSurgeon.surgeon$dispatch("-835512257", new Object[]{this}) : this.helpMessageContent;
    }

    @Nullable
    public String getHelpMessageContentColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "357036954") ? (String) iSurgeon.surgeon$dispatch("357036954", new Object[]{this}) : this.helpMessageContentColor;
    }

    public void setHelpMessageBgColor(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1997799162")) {
            iSurgeon.surgeon$dispatch("1997799162", new Object[]{this, str});
        } else {
            this.helpMessageBgColor = str;
        }
    }

    public void setHelpMessageContent(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-173082753")) {
            iSurgeon.surgeon$dispatch("-173082753", new Object[]{this, str});
        } else {
            this.helpMessageContent = str;
        }
    }

    public void setHelpMessageContentColor(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1171204836")) {
            iSurgeon.surgeon$dispatch("-1171204836", new Object[]{this, str});
        } else {
            this.helpMessageContentColor = str;
        }
    }
}
