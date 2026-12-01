package com.aliexpress.w.library.page.setting.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/aliexpress/w/library/page/setting/bean/SettingDTO;", "Ljava/io/Serializable;", "()V", "settingItems", "", "Lcom/aliexpress/w/library/page/setting/bean/SettingItemDTO;", "getSettingItems", "()Ljava/util/List;", "setSettingItems", "(Ljava/util/List;)V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SettingDTO implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private List<SettingItemDTO> settingItems;

    @Nullable
    public final List<SettingItemDTO> getSettingItems() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1092096994") ? (List) iSurgeon.surgeon$dispatch("-1092096994", new Object[]{this}) : this.settingItems;
    }

    public final void setSettingItems(@Nullable List<SettingItemDTO> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-699605138")) {
            iSurgeon.surgeon$dispatch("-699605138", new Object[]{this, list});
        } else {
            this.settingItems = list;
        }
    }
}
