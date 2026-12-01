package com.aliexpress.adc.sre.white;

import android.view.View;
import android.webkit.ValueCallback;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/l;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class DomDetectAlgorithm$detect$1 extends Lambda implements kv1.a<kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ f $callback;
    final /* synthetic */ View $view;
    final /* synthetic */ e this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DomDetectAlgorithm$detect$1(View view, e eVar, f fVar) {
        super(0);
        this.$view = view;
        this.this$0 = eVar;
        this.$callback = fVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$1(e eVar, f fVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2025702791")) {
            iSurgeon.surgeon$dispatch("-2025702791", new Object[]{eVar, fVar, str});
            return;
        }
        kotlin.jvm.internal.i.f(eVar, "this$0");
        kotlin.jvm.internal.i.f(fVar, "$callback");
        com.aliexpress.adc.utils.d.a.g("DomDetectAlgorithm:" + str);
        try {
            JSONObject object = JSON.parseObject(str);
            int intValue = object.getIntValue("top");
            int intValue2 = object.getIntValue("bottom");
            Float f = object.getFloat("tr");
            Float f2 = object.getFloat("br");
            String string = object.getString("streamEnd");
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            String str2 = string;
            kotlin.jvm.internal.i.e(f, "topRatio");
            float fFloatValue = f.floatValue();
            WhiteDetectConfig whiteDetectConfig = WhiteDetectConfig.d;
            boolean z = fFloatValue >= whiteDetectConfig.a0();
            kotlin.jvm.internal.i.e(f2, "bottomRatio");
            boolean z2 = f2.floatValue() >= whiteDetectConfig.Z();
            float fFloatValue2 = f.floatValue();
            float fFloatValue3 = f2.floatValue();
            boolean z3 = z && z2;
            int i = eVar.a;
            eVar.a = 1 + i;
            fVar.a(new c(intValue, intValue2, fFloatValue2, fFloatValue3, z3, i, str2));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m36invoke();
        return kotlin.l.a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m36invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1988569908")) {
            iSurgeon.surgeon$dispatch("-1988569908", new Object[]{this});
            return;
        }
        android.taobao.windvane.webview.h hVar = this.$view;
        final e eVar = this.this$0;
        final f fVar = this.$callback;
        hVar.evaluateJavascript("(()=>{function d(){const h=window.innerHeight/2;const w=window.innerWidth;const t={x:0,y:0,height:h,width:w};const b={x:0,y:h,height:h,width:w};function o(r1,r2){const r1R=r1.x+r1.width;const r1B=r1.y+r1.height;const r2R=r2.x+r2.width;const r2B=r2.y+r2.height;const xO=r1.x<r2R&&r2.x<r1R;const yO=r1.y<r2B&&r2.y<r1B;return xO&&yO};function a(r1,r2){const l=Math.max(r1.x,r2.x);const r=Math.min(r1.x+r1.width,r2.width+r2.x);const t=Math.max(r1.y,r2.y);const b=Math.min(r1.y+r1.height,r2.y+r2.height);const w=r-l;const h=b-t;return w*h};function i(rect){return rect.height>10&&rect.width>10};const da=document.body.querySelectorAll('*:not(script):not(noscript):not(link):not(style)');const vs=Array.from(da).filter(el=>(el.tagName==='IMG'||el.tagName==='INPUT'||el.textContent.trim().length>0)&&el.childElementCount==0);var ta=0;const ts=vs.filter(el=>{const re=el.getBoundingClientRect();const r=o(re,t)&&i(re);if(r){ta+=a(re,t)}return r});var ba=0;const bs=vs.filter(el=>{const re=el.getBoundingClientRect();const r=o(re,b)&&i(re);if(r){ba+=a(re,b)}return r});const ds=document.body.querySelectorAll('script');const stream=Array.from(ds).findLast(el=>(el.textContent.includes('stream-end')||el.textContent.includes('stream-error')));const streamEnd=stream?(stream.textContent.includes('stream-end')?'end':'error'):'';return{top:ts.length,bottom:bs.length,tr:ta/(t.height*t.width),br:ba/(b.height*b.width),streamEnd}};try{return d()}catch(e){console.log(e);return{top:0,bottom:0,tr:0,br:0,streamEnd:''}}})()", new ValueCallback() { // from class: com.aliexpress.adc.sre.white.d
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                DomDetectAlgorithm$detect$1.invoke$lambda$1(eVar, fVar, (String) obj);
            }
        });
    }
}
