package com.aliexpress.w.library.page.home.component.card2;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i extends zd1.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final class a extends zd1.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // zd1.b
        public final zd1.a c(IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2077882974")) {
                return (i) iSurgeon.surgeon$dispatch("-2077882974", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            return new i(iDMComponent);
        }
    }

    @Nullable
    public final String T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "758437573")) {
            return (String) iSurgeon.surgeon$dispatch("758437573", new Object[]{this});
        }
        JSONObject fields = getData().getFields();
        if (fields != null) {
            return fields.getString("icon");
        }
        return null;
    }

    @Nullable
    public final String U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1678606983")) {
            return (String) iSurgeon.surgeon$dispatch("-1678606983", new Object[]{this});
        }
        JSONObject fields = getData().getFields();
        if (fields != null) {
            return fields.getString("text");
        }
        return null;
    }
}
