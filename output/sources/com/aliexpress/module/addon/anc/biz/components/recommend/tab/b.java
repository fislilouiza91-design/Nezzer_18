package com.aliexpress.module.addon.anc.biz.components.recommend.tab;

import com.aliexpress.module.addon.anc.data.MultiOptionBean;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface b {
    void bindData(@NotNull List<? extends MultiOptionBean> list, @Nullable String str);

    void setTabSelectedListener(@Nullable CategoryTabLayout.a aVar);
}
