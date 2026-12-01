package com.alibaba.global.payment.ui.viewmodel;

import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.LiveData;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.ui.pojo.RichSelectListFieldData;
import com.alibaba.global.payment.ui.widgets.RichSelectListLayout;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n0 extends hk.c implements com.alibaba.global.payment.sdk.viewmodel.b, hk.i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final IDMComponent f11786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final RichSelectListFieldData f11787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public RichSelectListLayout f11788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<hk.a>> f11789f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(@NotNull IDMComponent iDMComponent) {
        Object obj;
        super(iDMComponent, "native$richSelectList");
        kotlin.jvm.internal.i.f(iDMComponent, "component");
        this.f11786c = iDMComponent;
        try {
            obj = Result.constructor-impl((RichSelectListFieldData) JSON.parseObject(iDMComponent.getFields().toString(), RichSelectListFieldData.class));
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        this.f11787d = (RichSelectListFieldData) (Result.isFailure-impl(obj) ? null : obj);
        this.f11789f = new C0250e0<>();
    }

    @Override // hk.i
    @NotNull
    public final String D() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1763963690") ? (String) iSurgeon.surgeon$dispatch("1763963690", new Object[]{this}) : CodeInputView.EMPTY_TEXT;
    }

    @Override // hk.c
    public final void V(@NotNull kv1.p<? super Boolean, Object, kotlin.l> pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1708269701")) {
            iSurgeon.surgeon$dispatch("-1708269701", new Object[]{this, pVar});
        } else {
            RichSelectListLayout richSelectListLayout = this.f11788e;
            pVar.invoke(Boolean.valueOf(richSelectListLayout != null ? richSelectListLayout.checkValid() : true), (Object) null);
        }
    }

    @Override // hk.c
    public final void X(@NotNull kv1.p<? super Boolean, ? super Map<String, ? extends Object>, kotlin.l> pVar) {
        String str;
        String selectedId;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1343324401")) {
            iSurgeon.surgeon$dispatch("-1343324401", new Object[]{this, pVar});
            return;
        }
        IDMComponent iDMComponent = this.f11786c;
        iDMComponent.record();
        RichSelectListLayout richSelectListLayout = this.f11788e;
        String str2 = "selectedId";
        if (richSelectListLayout != null && (selectedId = richSelectListLayout.getSelectedId()) != null && (!kotlin.text.w.E(selectedId))) {
            RichSelectListLayout richSelectListLayout2 = this.f11788e;
            iDMComponent.writeFields("selectedId", richSelectListLayout2 != null ? richSelectListLayout2.getSelectedId() : null);
        }
        Map<String, Object> mapZ = Z();
        if (mapZ != null) {
            RichSelectListLayout richSelectListLayout3 = this.f11788e;
            mapZ.put("selectedId", richSelectListLayout3 != null ? richSelectListLayout3.getSelectedId() : null);
        }
        Boolean bool = Boolean.TRUE;
        Pair pair = new Pair("showEdit", bool);
        RichSelectListLayout richSelectListLayout4 = this.f11788e;
        Pair pair2 = new Pair("foldTitle", richSelectListLayout4 != null ? richSelectListLayout4.getSelectedTitle() : null);
        RichSelectListFieldData richSelectListFieldData = this.f11787d;
        if (richSelectListFieldData != null && (str = richSelectListFieldData.commitKey) != null) {
            str2 = str;
        }
        RichSelectListLayout richSelectListLayout5 = this.f11788e;
        pVar.invoke(bool, kotlin.collections.i0.i(new Pair[]{pair, pair2, new Pair("collectParams", com.alibaba.global.payment.cards.d.a(str2, richSelectListLayout5 != null ? richSelectListLayout5.getSelectedId() : null))}));
    }

    @Nullable
    public final RichSelectListFieldData X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "403594313") ? (RichSelectListFieldData) iSurgeon.surgeon$dispatch("403594313", new Object[]{this}) : this.f11787d;
    }

    public final void Y0(@NotNull RichSelectListFieldData.Item item) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2008800702")) {
            iSurgeon.surgeon$dispatch("-2008800702", new Object[]{this, item});
            return;
        }
        IDMComponent iDMComponent = this.f11786c;
        iDMComponent.record();
        iDMComponent.writeFields("selectedId", item.id);
        ISurgeon iSurgeon2 = $surgeonFlag;
        (InstrumentAPI.support(iSurgeon2, "-1921728212") ? (C0250e0) iSurgeon2.surgeon$dispatch("-1921728212", new Object[]{this}) : this.f11789f).j(new com.alibaba.arch.lifecycle.b<>(this));
        V0("click", null);
    }

    @Override // hk.i
    @Nullable
    public final Map<String, Object> Z() {
        String str;
        com.alibaba.global.payment.sdk.model.d dVarA;
        Map<String, String> mapB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-166846241")) {
            return (Map) iSurgeon.surgeon$dispatch("-166846241", new Object[]{this});
        }
        com.alibaba.global.payment.sdk.model.b bVarN0 = N0();
        if (bVarN0 == null || (mapB = bVarN0.b()) == null || (str = mapB.get("methodCode")) == null) {
            str = CodeInputView.EMPTY_TEXT;
        }
        com.alibaba.global.payment.sdk.model.b bVarN1 = N0();
        if (bVarN1 == null || (dVarA = bVarN1.a()) == null) {
            return null;
        }
        StringBuilder sbA = m0.b.a(str);
        sbA.append(getData().getKey());
        return dVarA.b(sbA.toString());
    }

    public final void Z0(@Nullable RichSelectListLayout richSelectListLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1974106238")) {
            iSurgeon.surgeon$dispatch("1974106238", new Object[]{this, richSelectListLayout});
        } else {
            this.f11788e = richSelectListLayout;
        }
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.b
    public final LiveData f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1921728212") ? (C0250e0) iSurgeon.surgeon$dispatch("-1921728212", new Object[]{this}) : this.f11789f;
    }

    @Override // hk.i
    public final void o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-626634632")) {
            iSurgeon.surgeon$dispatch("-626634632", new Object[]{this});
            return;
        }
        Map<String, Object> mapZ = Z();
        if (mapZ != null) {
            mapZ.get("selectedId");
        }
    }

    @Override // hk.i
    public final void y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-251370928")) {
            iSurgeon.surgeon$dispatch("-251370928", new Object[]{this});
        }
    }
}
