package com.aliexpress.w.library.page.home.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/aliexpress/w/library/page/home/bean/PADHeaderBean;", "Ljava/io/Serializable;", "()V", "homeHeaderBean", "Lcom/aliexpress/w/library/page/home/bean/HomeHeaderBean;", "getHomeHeaderBean", "()Lcom/aliexpress/w/library/page/home/bean/HomeHeaderBean;", "setHomeHeaderBean", "(Lcom/aliexpress/w/library/page/home/bean/HomeHeaderBean;)V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PADHeaderBean implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private HomeHeaderBean homeHeaderBean;

    @Nullable
    public final HomeHeaderBean getHomeHeaderBean() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-693534778") ? (HomeHeaderBean) iSurgeon.surgeon$dispatch("-693534778", new Object[]{this}) : this.homeHeaderBean;
    }

    public final void setHomeHeaderBean(@Nullable HomeHeaderBean homeHeaderBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "842016162")) {
            iSurgeon.surgeon$dispatch("842016162", new Object[]{this, homeHeaderBean});
        } else {
            this.homeHeaderBean = homeHeaderBean;
        }
    }
}
