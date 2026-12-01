package com.aliexpress.w.library.page.home.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/aliexpress/w/library/page/home/bean/CardTransactionBean;", "Ljava/io/Serializable;", "()V", "button", "Lcom/aliexpress/w/library/page/home/bean/Button;", "getButton", "()Lcom/aliexpress/w/library/page/home/bean/Button;", "setButton", "(Lcom/aliexpress/w/library/page/home/bean/Button;)V", "icon", "", "getIcon", "()Ljava/lang/String;", "setIcon", "(Ljava/lang/String;)V", "text", "getText", "setText", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CardTransactionBean implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private Button button;

    @Nullable
    private String icon;

    @Nullable
    private String text;

    @Nullable
    public final Button getButton() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1895874392") ? (Button) iSurgeon.surgeon$dispatch("1895874392", new Object[]{this}) : this.button;
    }

    @Nullable
    public final String getIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "492468352") ? (String) iSurgeon.surgeon$dispatch("492468352", new Object[]{this}) : this.icon;
    }

    @Nullable
    public final String getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1944576204") ? (String) iSurgeon.surgeon$dispatch("-1944576204", new Object[]{this}) : this.text;
    }

    public final void setButton(@Nullable Button button) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-401548060")) {
            iSurgeon.surgeon$dispatch("-401548060", new Object[]{this, button});
        } else {
            this.button = button;
        }
    }

    public final void setIcon(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2088860254")) {
            iSurgeon.surgeon$dispatch("2088860254", new Object[]{this, str});
        } else {
            this.icon = str;
        }
    }

    public final void setText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-445076950")) {
            iSurgeon.surgeon$dispatch("-445076950", new Object[]{this, str});
        } else {
            this.text = str;
        }
    }
}
