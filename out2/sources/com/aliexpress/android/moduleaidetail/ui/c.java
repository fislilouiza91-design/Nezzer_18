package com.aliexpress.android.moduleaidetail.ui;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.moduleaidetail.types.RenderDataType;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import kotlin.Pair;
import kotlin.Result;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class c extends jt.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a d = new a();

    @NotNull
    public final AIProductDetailViewModel a;

    @NotNull
    public final RenderDataType b;
    public boolean c;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @NotNull
        public final String a(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2142754011")) {
                return (String) iSurgeon.surgeon$dispatch("-2142754011", new Object[]{this, "native", str});
            }
            kotlin.jvm.internal.i.f(str, "floorName");
            return "native:".concat(str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull AIProductDetailViewModel aIProductDetailViewModel, @NotNull IGalaxyComponent iGalaxyComponent, @NotNull String str, @NotNull String str2, @NotNull RenderDataType renderDataType) {
        super(iGalaxyComponent, str, str2, null, 8, null);
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailVM");
        kotlin.jvm.internal.i.f(iGalaxyComponent, AHEWrapperView.DATA);
        kotlin.jvm.internal.i.f(str2, "floorName");
        kotlin.jvm.internal.i.f(renderDataType, "renderDataType");
        this.a = aIProductDetailViewModel;
        this.b = renderDataType;
    }

    @NotNull
    public final AIProductDetailViewModel N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1948453462") ? (AIProductDetailViewModel) iSurgeon.surgeon$dispatch("-1948453462", new Object[]{this}) : this.a;
    }

    public final boolean O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-198545614") ? ((Boolean) iSurgeon.surgeon$dispatch("-198545614", new Object[]{this})).booleanValue() : this.c;
    }

    @NotNull
    public final RenderDataType P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "48308515") ? (RenderDataType) iSurgeon.surgeon$dispatch("48308515", new Object[]{this}) : this.b;
    }

    public final void S0(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1494913394")) {
            iSurgeon.surgeon$dispatch("1494913394", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.c = z;
        }
    }

    @Override // jt.b, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public final String getUiTokenId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1331842343")) {
            return (String) iSurgeon.surgeon$dispatch("1331842343", new Object[]{this});
        }
        String key = getData().getKey();
        kotlin.jvm.internal.i.e(key, "data.key");
        return key;
    }

    @Override // jt.b, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public boolean sameContent(@NotNull dt.a aVar) {
        boolean zBooleanValue;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1702205110")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1702205110", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        if (!(aVar instanceof IAncItemModel) || !sameFloor((IAncItemModel) aVar) || !(aVar instanceof jt.b) || (aVar instanceof k1) || (x50.a.a.c() && (!(aVar instanceof c) || this.b != ((c) aVar).b))) {
            return false;
        }
        JSONObject fields = getData().getFields();
        jt.b bVar = (jt.b) aVar;
        JSONObject fields2 = bVar.getData().getFields();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1951317087")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1951317087", new Object[]{this, fields, fields2})).booleanValue();
        } else if (fields != fields2) {
            if (fields != null && fields2 != null) {
                try {
                    if (fields.equals(fields2)) {
                        zBooleanValue = true;
                    } else {
                        obj = Result.constructor-impl(kotlin.l.a);
                    }
                } catch (Throwable th) {
                    obj = Result.constructor-impl(kotlin.g.a(th));
                }
                Throwable th2 = Result.exceptionOrNull-impl(obj);
                if (th2 != null) {
                    try {
                        String tag = getData().getTag();
                        kotlin.jvm.internal.i.e(tag, "it");
                        if (tag.length() <= 0) {
                            tag = null;
                        }
                        if (tag == null) {
                            tag = getData().getCompName();
                        }
                        Pair pair = new Pair("floor", tag);
                        Pair pair2 = new Pair("errorMsg", th2.getMessage());
                        Throwable cause = th2.getCause();
                        ke.i.t("Page_AIDetail", "diff_same_field_error", kotlin.collections.i0.i(new Pair[]{pair, pair2, new Pair("errorCause", cause != null ? cause.toString() : null)}));
                        Result.constructor-impl(kotlin.l.a);
                    } catch (Throwable th3) {
                        Result.constructor-impl(kotlin.g.a(th3));
                    }
                }
            }
            zBooleanValue = false;
        } else {
            zBooleanValue = true;
        }
        return zBooleanValue && getData().getStatus() == bVar.getData().getStatus();
    }
}
