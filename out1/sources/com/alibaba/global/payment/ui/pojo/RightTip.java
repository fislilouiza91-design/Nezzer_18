package com.alibaba.global.payment.ui.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR&\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR \u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR \u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR \u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\b¨\u0006\u001e"}, d2 = {"Lcom/alibaba/global/payment/ui/pojo/RightTip;", "Ljava/io/Serializable;", "()V", "btnText", CodeInputView.EMPTY_TEXT, "getBtnText", "()Ljava/lang/String;", "setBtnText", "(Ljava/lang/String;)V", "content", "getContent", "setContent", "contentList", CodeInputView.EMPTY_TEXT, "getContentList", "()Ljava/util/List;", "setContentList", "(Ljava/util/List;)V", "icon", "getIcon", "setIcon", "originalContent", "getOriginalContent", "setOriginalContent", "tip", "getTip", "setTip", "title", "getTitle", "setTitle", "global-payment-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RightTip implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String btnText;

    @JSONField(name = "content")
    @Nullable
    private String content;

    @JSONField(name = "items")
    @Nullable
    private List<RightTip> contentList;

    @Nullable
    private String icon;

    @JSONField(name = "originalContent")
    @Nullable
    private String originalContent;

    @JSONField(name = "tip")
    @Nullable
    private String tip;

    @JSONField(name = "title")
    @Nullable
    private String title;

    @Nullable
    public final String getBtnText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-593447726") ? (String) iSurgeon.surgeon$dispatch("-593447726", new Object[]{this}) : this.btnText;
    }

    @Nullable
    public final String getContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1269544866") ? (String) iSurgeon.surgeon$dispatch("1269544866", new Object[]{this}) : this.content;
    }

    @Nullable
    public final List<RightTip> getContentList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1445493639") ? (List) iSurgeon.surgeon$dispatch("1445493639", new Object[]{this}) : this.contentList;
    }

    @Nullable
    public final String getIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-782160730") ? (String) iSurgeon.surgeon$dispatch("-782160730", new Object[]{this}) : this.icon;
    }

    @Nullable
    public final String getOriginalContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-391004911") ? (String) iSurgeon.surgeon$dispatch("-391004911", new Object[]{this}) : this.originalContent;
    }

    @Nullable
    public final String getTip() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-960266812") ? (String) iSurgeon.surgeon$dispatch("-960266812", new Object[]{this}) : this.tip;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1126015103") ? (String) iSurgeon.surgeon$dispatch("-1126015103", new Object[]{this}) : this.title;
    }

    public final void setBtnText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1461703396")) {
            iSurgeon.surgeon$dispatch("1461703396", new Object[]{this, str});
        } else {
            this.btnText = str;
        }
    }

    public final void setContent(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-915068396")) {
            iSurgeon.surgeon$dispatch("-915068396", new Object[]{this, str});
        } else {
            this.content = str;
        }
    }

    public final void setContentList(@Nullable List<RightTip> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "800971709")) {
            iSurgeon.surgeon$dispatch("800971709", new Object[]{this, list});
        } else {
            this.contentList = list;
        }
    }

    public final void setIcon(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1230064376")) {
            iSurgeon.surgeon$dispatch("1230064376", new Object[]{this, str});
        } else {
            this.icon = str;
        }
    }

    public final void setOriginalContent(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1045563013")) {
            iSurgeon.surgeon$dispatch("1045563013", new Object[]{this, str});
        } else {
            this.originalContent = str;
        }
    }

    public final void setTip(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1715047986")) {
            iSurgeon.surgeon$dispatch("1715047986", new Object[]{this, str});
        } else {
            this.tip = str;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1944637717")) {
            iSurgeon.surgeon$dispatch("1944637717", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }
}
