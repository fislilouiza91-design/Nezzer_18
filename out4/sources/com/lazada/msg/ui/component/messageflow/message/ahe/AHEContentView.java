package com.lazada.msg.ui.component.messageflow.message.ahe;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.view.dynamic.DynamicContentView;
import java.util.Collections;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AHEContentView extends DynamicContentView<x0, AHETemplateItem, AHERootView> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public h u;
    public i v;

    public interface a {
    }

    public AHEContentView(@NonNull Context context) {
        super(context);
    }

    public final void a(@NonNull x0 x0Var, @NonNull AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1142172925")) {
            iSurgeon.surgeon$dispatch("-1142172925", new Object[]{this, x0Var, aHETemplateItem});
            return;
        }
        i iVar = this.v;
        if (iVar != null) {
            iVar.a(aHETemplateItem);
        } else {
            x0Var.e(Collections.singletonList(aHETemplateItem));
        }
    }

    @Override // com.lazada.msg.ui.view.dynamic.DynamicContentView
    public int getDefaultHeightMeasureSpec() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1027859256") ? ((Integer) iSurgeon.surgeon$dispatch("1027859256", new Object[]{this})).intValue() : o6.d.e();
    }

    @Override // com.lazada.msg.ui.view.dynamic.DynamicContentView
    public int getDefaultWidthMeasureSpec() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-143033837") ? ((Integer) iSurgeon.surgeon$dispatch("-143033837", new Object[]{this})).intValue() : o6.d.f();
    }

    public void setDownloadChecker(@Nullable h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-209833653")) {
            iSurgeon.surgeon$dispatch("-209833653", new Object[]{this, hVar});
        } else {
            this.u = hVar;
        }
    }

    public void setDownloadHandler(i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2053046315")) {
            iSurgeon.surgeon$dispatch("2053046315", new Object[]{this, iVar});
        } else {
            this.v = iVar;
        }
    }

    public void setOnErrorListener(@Nullable a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "146755087")) {
            iSurgeon.surgeon$dispatch("146755087", new Object[]{this, aVar});
        }
    }

    public AHEContentView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.lazada.msg.ui.view.dynamic.DynamicContentView
    @Nullable
    public AHERootView createRootView(@NonNull x0 x0Var, @NonNull AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1733412200")) {
            return (AHERootView) iSurgeon.surgeon$dispatch("1733412200", new Object[]{this, x0Var, aHETemplateItem});
        }
        f0 f0VarD = x0Var.d(getContext(), this, aHETemplateItem);
        if (f0VarD == null || f0VarD.c()) {
            return null;
        }
        return (AHERootView) f0VarD.a;
    }

    @Override // com.lazada.msg.ui.view.dynamic.DynamicContentView
    public void fetchTemplate(@NonNull x0 x0Var, @NonNull AHETemplateItem aHETemplateItem, @NonNull DynamicContentView.b<AHETemplateItem> bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2090992467")) {
            iSurgeon.surgeon$dispatch("-2090992467", new Object[]{this, x0Var, aHETemplateItem, bVar});
            return;
        }
        AHETemplateItem aHETemplateItemF = x0Var.f(aHETemplateItem);
        if (aHETemplateItemF == null) {
            return;
        }
        bVar.b = aHETemplateItemF;
        if (aHETemplateItemF.version < aHETemplateItem.version) {
            bVar.a = true;
        }
    }

    @Override // com.lazada.msg.ui.view.dynamic.DynamicContentView
    public void onDownloadTemplate(@NonNull x0 x0Var, @NonNull AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-114685848")) {
            iSurgeon.surgeon$dispatch("-114685848", new Object[]{this, x0Var, aHETemplateItem});
            return;
        }
        if (com.aliexpress.service.utils.a.n(getContext())) {
            h hVar = this.u;
            if (hVar == null) {
                a(x0Var, aHETemplateItem);
            } else if (hVar.startDownloadForResult(aHETemplateItem)) {
                a(x0Var, aHETemplateItem);
            }
        }
    }

    @Override // com.lazada.msg.ui.view.dynamic.DynamicContentView
    public void onRootViewAppear(@NonNull x0 x0Var, @NonNull AHERootView aHERootView, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-63729747")) {
            iSurgeon.surgeon$dispatch("-63729747", new Object[]{this, x0Var, aHERootView, Integer.valueOf(i)});
        } else {
            x0Var.h().E(i, aHERootView);
        }
    }

    @Override // com.lazada.msg.ui.view.dynamic.DynamicContentView
    public void onRootViewDisappear(@NonNull x0 x0Var, @NonNull AHERootView aHERootView, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1494683847")) {
            iSurgeon.surgeon$dispatch("-1494683847", new Object[]{this, x0Var, aHERootView, Integer.valueOf(i)});
        } else {
            x0Var.h().G(i, aHERootView);
        }
    }

    @Override // com.lazada.msg.ui.view.dynamic.DynamicContentView
    public void renderTemplate(@NonNull x0 x0Var, @NonNull AHERootView aHERootView, @Nullable JSONObject jSONObject, int i, int i2, @Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1600525089")) {
            iSurgeon.surgeon$dispatch("1600525089", new Object[]{this, x0Var, aHERootView, jSONObject, Integer.valueOf(i), Integer.valueOf(i2), obj});
            return;
        }
        f0 f0VarR = x0Var.r(aHERootView.getContext(), jSONObject, aHERootView, i, i2, obj);
        if (f0VarR != null) {
            f0VarR.c();
        }
    }

    public AHEContentView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AHEContentView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
