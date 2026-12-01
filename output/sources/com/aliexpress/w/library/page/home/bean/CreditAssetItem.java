package com.aliexpress.w.library.page.home.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\u0018B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/aliexpress/w/library/page/home/bean/CreditAssetItem;", "Ljava/io/Serializable;", "()V", "actionLink", "", "getActionLink", "()Ljava/lang/String;", "setActionLink", "(Ljava/lang/String;)V", "desc", "Lcom/aliexpress/w/library/page/home/bean/CreditAssetItem$Description;", "getDesc", "()Lcom/aliexpress/w/library/page/home/bean/CreditAssetItem$Description;", "setDesc", "(Lcom/aliexpress/w/library/page/home/bean/CreditAssetItem$Description;)V", "infos", "", "getInfos", "()Ljava/util/List;", "setInfos", "(Ljava/util/List;)V", "title", "getTitle", "setTitle", "Description", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CreditAssetItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String actionLink;

    @Nullable
    private Description desc;

    @Nullable
    private List<String> infos;

    @Nullable
    private String title;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lcom/aliexpress/w/library/page/home/bean/CreditAssetItem$Description;", "Ljava/io/Serializable;", "()V", "color", "", "getColor", "()Ljava/lang/String;", "setColor", "(Ljava/lang/String;)V", "text", "getText", "setText", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Description implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private String color;

        @Nullable
        private String text;

        @Nullable
        public final String getColor() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1459016362") ? (String) iSurgeon.surgeon$dispatch("-1459016362", new Object[]{this}) : this.color;
        }

        @Nullable
        public final String getText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1338535376") ? (String) iSurgeon.surgeon$dispatch("1338535376", new Object[]{this}) : this.text;
        }

        public final void setColor(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "211533280")) {
                iSurgeon.surgeon$dispatch("211533280", new Object[]{this, str});
            } else {
                this.color = str;
            }
        }

        public final void setText(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1747833074")) {
                iSurgeon.surgeon$dispatch("-1747833074", new Object[]{this, str});
            } else {
                this.text = str;
            }
        }
    }

    @Nullable
    public final String getActionLink() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-13283541") ? (String) iSurgeon.surgeon$dispatch("-13283541", new Object[]{this}) : this.actionLink;
    }

    @Nullable
    public final Description getDesc() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2023312041") ? (Description) iSurgeon.surgeon$dispatch("-2023312041", new Object[]{this}) : this.desc;
    }

    @Nullable
    public final List<String> getInfos() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1736916071") ? (List) iSurgeon.surgeon$dispatch("1736916071", new Object[]{this}) : this.infos;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1113366547") ? (String) iSurgeon.surgeon$dispatch("1113366547", new Object[]{this}) : this.title;
    }

    public final void setActionLink(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1773294099")) {
            iSurgeon.surgeon$dispatch("1773294099", new Object[]{this, str});
        } else {
            this.actionLink = str;
        }
    }

    public final void setDesc(@Nullable Description description) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-112596469")) {
            iSurgeon.surgeon$dispatch("-112596469", new Object[]{this, description});
        } else {
            this.desc = description;
        }
    }

    public final void setInfos(@Nullable List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "333918173")) {
            iSurgeon.surgeon$dispatch("333918173", new Object[]{this, list});
        } else {
            this.infos = list;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1648975165")) {
            iSurgeon.surgeon$dispatch("-1648975165", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }
}
