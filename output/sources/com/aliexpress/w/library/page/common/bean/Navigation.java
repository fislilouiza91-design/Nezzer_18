package com.aliexpress.w.library.page.common.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.bean.OpenSourceData;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u0011R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/aliexpress/w/library/page/common/bean/Navigation;", "Ljava/io/Serializable;", "()V", "canBack", "", "getCanBack", "()Z", "setCanBack", "(Z)V", "hasClose", "getHasClose", "setHasClose", DictionaryKeys.V2_PAGENAME, "", "getPageName", "()Ljava/lang/String;", "setPageName", "(Ljava/lang/String;)V", "processBar", "Lcom/aliexpress/w/library/page/common/bean/ProcessBar;", "getProcessBar", "()Lcom/aliexpress/w/library/page/common/bean/ProcessBar;", "setProcessBar", "(Lcom/aliexpress/w/library/page/common/bean/ProcessBar;)V", OpenSourceData.BIZ_SCENE_URL, "getRegisterBizScene", "setRegisterBizScene", "title", "getTitle", "setTitle", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Navigation implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String pageName;

    @Nullable
    private ProcessBar processBar;

    @Nullable
    private String registerBizScene;

    @Nullable
    private String title;
    private boolean hasClose = true;
    private boolean canBack = true;

    public final boolean getCanBack() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2089538002") ? ((Boolean) iSurgeon.surgeon$dispatch("2089538002", new Object[]{this})).booleanValue() : this.canBack;
    }

    public final boolean getHasClose() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1517789525") ? ((Boolean) iSurgeon.surgeon$dispatch("-1517789525", new Object[]{this})).booleanValue() : this.hasClose;
    }

    @Nullable
    public final String getPageName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1906239765") ? (String) iSurgeon.surgeon$dispatch("1906239765", new Object[]{this}) : this.pageName;
    }

    @Nullable
    public final ProcessBar getProcessBar() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "728214496") ? (ProcessBar) iSurgeon.surgeon$dispatch("728214496", new Object[]{this}) : this.processBar;
    }

    @Nullable
    public final String getRegisterBizScene() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "673370455") ? (String) iSurgeon.surgeon$dispatch("673370455", new Object[]{this}) : this.registerBizScene;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1062869907") ? (String) iSurgeon.surgeon$dispatch("1062869907", new Object[]{this}) : this.title;
    }

    public final void setCanBack(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1420521926")) {
            iSurgeon.surgeon$dispatch("-1420521926", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.canBack = z12;
        }
    }

    public final void setHasClose(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1103963161")) {
            iSurgeon.surgeon$dispatch("1103963161", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.hasClose = z12;
        }
    }

    public final void setPageName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-918437271")) {
            iSurgeon.surgeon$dispatch("-918437271", new Object[]{this, str});
        } else {
            this.pageName = str;
        }
    }

    public final void setProcessBar(@Nullable ProcessBar processBar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-250742048")) {
            iSurgeon.surgeon$dispatch("-250742048", new Object[]{this, processBar});
        } else {
            this.processBar = processBar;
        }
    }

    public final void setRegisterBizScene(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1772147097")) {
            iSurgeon.surgeon$dispatch("-1772147097", new Object[]{this, str});
        } else {
            this.registerBizScene = str;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1080596291")) {
            iSurgeon.surgeon$dispatch("1080596291", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }
}
