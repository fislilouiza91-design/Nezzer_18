package com.aliexpress.w.library.page.home.component.card2;

import androidx.lifecycle.e0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.home.bean.AddCardInfo;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nAddCardViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddCardViewModel.kt\ncom/aliexpress/w/library/page/home/component/card2/AddCardViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,43:1\n1#2:44\n*E\n"})
public final class b extends zd1.a implements com.aliexpress.w.library.page.home.component.action.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e0<com.alibaba.arch.lifecycle.b<yd1.b>> d;

    public static final class a extends zd1.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // zd1.b
        public final zd1.a c(IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1657691212")) {
                return (b) iSurgeon.surgeon$dispatch("1657691212", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            return new b(iDMComponent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull IDMComponent iDMComponent) {
        super(iDMComponent);
        kotlin.jvm.internal.i.f(iDMComponent, "data");
        this.d = new e0<>();
    }

    @Nullable
    public final AddCardInfo T0() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1974303016")) {
            return (AddCardInfo) iSurgeon.surgeon$dispatch("1974303016", new Object[]{this});
        }
        JSONObject fields = getData().getFields();
        if (fields == null) {
            return null;
        }
        try {
            obj = Result.constructor-impl((AddCardInfo) JSON.parseObject(fields.toJSONString(), AddCardInfo.class));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        return (AddCardInfo) (Result.isFailure-impl(obj) ? null : obj);
    }

    @Override // com.aliexpress.w.library.page.home.component.action.b
    @NotNull
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public final e0<com.alibaba.arch.lifecycle.b<yd1.b>> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1454007052") ? (e0) iSurgeon.surgeon$dispatch("1454007052", new Object[]{this}) : this.d;
    }
}
