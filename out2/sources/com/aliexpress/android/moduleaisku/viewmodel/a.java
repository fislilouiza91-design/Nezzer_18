package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends b {
    /* JADX WARN: Illegal instructions before constructor call */
    public a(@NotNull GalaxyComponent galaxyComponent, @NotNull AISkuPanelViewModel aISkuPanelViewModel) {
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "skuVM");
        String engineType = galaxyComponent.getEngineType();
        String tag = InitSecurityBridge.BLANK_STRING;
        engineType = engineType == null ? InitSecurityBridge.BLANK_STRING : engineType;
        JSONObject engineInfo = galaxyComponent.getEngineInfo();
        String string = engineInfo != null ? engineInfo.getString("compName") : null;
        if (string == null) {
            if (kotlin.jvm.internal.i.a(galaxyComponent.getCompName(), "biz")) {
                tag = galaxyComponent.getTag();
            } else {
                String compName = galaxyComponent.getCompName();
                if (compName != null) {
                    tag = compName;
                }
            }
            kotlin.jvm.internal.i.e(tag, "if (data.compName == \"bi… else data.compName ?: \"\"");
            string = tag;
        }
        super(aISkuPanelViewModel, galaxyComponent, engineType, string);
    }
}
