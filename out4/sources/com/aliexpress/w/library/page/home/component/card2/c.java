package com.aliexpress.w.library.page.home.component.card2;

import androidx.lifecycle.e0;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.home.bean.HomeHeaderBean;
import com.taobao.android.ultron.common.model.IDMComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends zd1.a implements com.aliexpress.w.library.page.home.component.action.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IDMComponent d;

    @NotNull
    public final e0<com.alibaba.arch.lifecycle.b<HomeHeaderBean>> e;

    public static final class a extends zd1.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // zd1.b
        public final zd1.a c(IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1401461516")) {
                return (c) iSurgeon.surgeon$dispatch("1401461516", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            return new c(iDMComponent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull IDMComponent iDMComponent) {
        super(iDMComponent);
        kotlin.jvm.internal.i.f(iDMComponent, "component");
        this.d = iDMComponent;
        this.e = new e0<>();
    }

    @Nullable
    public final HomeHeaderBean T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1522304843") ? (HomeHeaderBean) iSurgeon.surgeon$dispatch("1522304843", new Object[]{this}) : (HomeHeaderBean) JSON.parseObject(getData().getFields().toJSONString(), HomeHeaderBean.class);
    }

    @Override // com.aliexpress.w.library.page.home.component.action.e
    @NotNull
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public final e0<com.alibaba.arch.lifecycle.b<HomeHeaderBean>> s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1316531526") ? (e0) iSurgeon.surgeon$dispatch("1316531526", new Object[]{this}) : this.e;
    }
}
