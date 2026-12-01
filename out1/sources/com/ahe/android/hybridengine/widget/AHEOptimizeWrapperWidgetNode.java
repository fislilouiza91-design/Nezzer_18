package com.ahe.android.hybridengine.widget;

import android.content.Context;
import android.view.View;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import h5.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEOptimizeWrapperWidgetNode<K extends View, T extends h5.a> extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    protected static final g5.c widgetNodeStrategy = new g5.c();
    protected final e5.f<K, T> description;
    private final T tempViewProps;
    private final T viewProps;
    private final e5.c wrapperContext;

    public static class Builder<K extends View, T extends e5.b> implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private final e5.f<K, T> description;

        public Builder(e5.f<K, T> fVar) {
            this.description = fVar;
        }

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1596743611") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1596743611", new Object[]{this, obj}) : new AHEOptimizeWrapperWidgetNode(this.description);
        }
    }

    public AHEOptimizeWrapperWidgetNode(e5.f<K, T> fVar) {
        this.isEnableOptimize = true;
        setStrategy(widgetNodeStrategy);
        this.description = fVar;
        e5.c cVar = new e5.c();
        cVar.f13038e = null;
        this.wrapperContext = cVar;
        cVar.j(this);
        this.viewProps = (T) fVar.d();
        this.tempViewProps = (T) fVar.d();
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1511351890") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1511351890", new Object[]{this, obj}) : new AHEOptimizeWrapperWidgetNode(this.description);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void layoutWithOptimize(int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "290041059")) {
            iSurgeon.surgeon$dispatch("290041059", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            this.description.h(this.wrapperContext, this.tempViewProps);
            getNativeView().layout(i10, i11, i12, i13);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void measureWithOptimize(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1275471801")) {
            iSurgeon.surgeon$dispatch("1275471801", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        this.description.i(this.wrapperContext);
        getNativeView().measure(i10, i11);
        setMeasuredDimension(getNativeView().getMeasuredWidthAndState(), getNativeView().getMeasuredHeightAndState());
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBindEvent(Context context, View view, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1575830270")) {
            iSurgeon.surgeon$dispatch("1575830270", new Object[]{this, context, view, Long.valueOf(j10)});
            return;
        }
        super.onBindEvent(context, view, j10);
        e5.h hVarB = this.wrapperContext.b();
        if (hVarB instanceof e5.d) {
            ((e5.d) hVarB).a(j10, this.tempViewProps);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-919395846")) {
            return (View) iSurgeon.surgeon$dispatch("-919395846", new Object[]{this, context});
        }
        this.wrapperContext.e(context);
        View viewE = this.description.e(this.wrapperContext);
        this.wrapperContext.h(viewE);
        e5.e eVar = (e5.e) this.description.c(this.wrapperContext);
        if (eVar != null) {
            this.wrapperContext.g(eVar);
        }
        e5.d dVar = (e5.d) this.description.b(this.wrapperContext);
        if (dVar != null) {
            dVar.b();
            this.wrapperContext.f(dVar);
        }
        return viewE;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public boolean onEvent(p4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1034055364")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1034055364", new Object[]{this, cVar})).booleanValue();
        }
        if (super.onEvent(cVar)) {
            return true;
        }
        e5.h hVarB = this.wrapperContext.b();
        if (hVarB instanceof e5.d) {
            return ((e5.d) hVarB).c(cVar);
        }
        return false;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-748772544")) {
            iSurgeon.surgeon$dispatch("-748772544", new Object[]{this, context, view});
        } else {
            this.description.l(this.wrapperContext, view, this.viewProps, this.tempViewProps);
            this.viewProps.e(this.tempViewProps);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetDoubleAttribute(long j10, double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-71106110")) {
            iSurgeon.surgeon$dispatch("-71106110", new Object[]{this, Long.valueOf(j10), Double.valueOf(d10)});
        } else {
            this.tempViewProps.f(j10, d10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1171260393")) {
            iSurgeon.surgeon$dispatch("1171260393", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
        } else {
            this.tempViewProps.a(i10, j10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetListAttribute(long j10, JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1763099639")) {
            iSurgeon.surgeon$dispatch("1763099639", new Object[]{this, Long.valueOf(j10), jSONArray});
        } else {
            this.tempViewProps.d(j10, jSONArray);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetLongAttribute(long j10, long j11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "8053555")) {
            iSurgeon.surgeon$dispatch("8053555", new Object[]{this, Long.valueOf(j10), Long.valueOf(j11)});
        } else {
            this.tempViewProps.g(j10, j11);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetMapAttribute(long j10, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1527007875")) {
            iSurgeon.surgeon$dispatch("1527007875", new Object[]{this, Long.valueOf(j10), jSONObject});
        } else {
            this.tempViewProps.h(j10, jSONObject);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetObjAttribute(long j10, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1213649326")) {
            iSurgeon.surgeon$dispatch("1213649326", new Object[]{this, Long.valueOf(j10), obj});
        } else {
            this.tempViewProps.b(j10, obj);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetStringAttribute(long j10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1294390406")) {
            iSurgeon.surgeon$dispatch("1294390406", new Object[]{this, Long.valueOf(j10), str});
        } else {
            this.tempViewProps.c(j10, str);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void sendBroadcastEvent(p4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "988985160")) {
            iSurgeon.surgeon$dispatch("988985160", new Object[]{this, cVar});
            return;
        }
        if (getVisibility() != 0) {
            return;
        }
        super.sendBroadcastEvent(cVar);
        if (5288671110273408574L == cVar.b()) {
            this.description.f(this.wrapperContext, cVar);
        } else if (5388973340095122049L == cVar.b()) {
            this.description.g(this.wrapperContext, cVar);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void setBackground(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1882685816")) {
            iSurgeon.surgeon$dispatch("-1882685816", new Object[]{this, view});
        } else {
            if (this.description.j(this.wrapperContext)) {
                return;
            }
            super.setBackground(view);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public int tryFetchDarkModeColor(String str, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1473210548") ? ((Integer) iSurgeon.surgeon$dispatch("-1473210548", new Object[]{this, str, Integer.valueOf(i10), Integer.valueOf(i11)})).intValue() : super.tryFetchDarkModeColor(str, i10, i11);
    }
}
