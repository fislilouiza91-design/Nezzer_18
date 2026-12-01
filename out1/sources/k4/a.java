package k4;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.taobao.windvane.extra.uc.i;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import aq0.a0;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHECanIUseDataParser;
import com.ahe.android.hybridengine.g;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.widget.AHETextViewWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.android.bindingx.core.internal.m;
import com.alibaba.android.bindingx.core.internal.v;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import rh.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends com.ahe.android.hybridengine.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final sh.e f14345d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f14346e;

    /* JADX INFO: renamed from: k4.a$a, reason: collision with other inner class name */
    public class C0149a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f14347a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AHERootView f14348b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AHEWidgetNode f14349c;

        public C0149a(d dVar, AHERootView aHERootView, AHEWidgetNode aHEWidgetNode) {
            this.f14347a = dVar;
            this.f14348b = aHERootView;
            this.f14349c = aHEWidgetNode;
        }

        public final void a(Map<String, Object> map) {
            AHEWidgetNode aHEWidgetNode = this.f14349c;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-637652522")) {
                iSurgeon.surgeon$dispatch("-637652522", new Object[]{this, map});
                return;
            }
            try {
                if (AHEngine.y()) {
                    b5.a.p(map.toString());
                }
                String str = (String) map.get("state");
                String str2 = (String) map.get("token");
                boolean zEquals = "exit".equals(str);
                d dVar = this.f14347a;
                a aVar = a.this;
                if (zEquals) {
                    if (AHEngine.y()) {
                        b5.a.k("动画 " + dVar.f14352a + "正常退出，收到bindingX  STATE_EXIT回调");
                    }
                    Map<String, Object> map2 = dVar.f14353b;
                    if (map2 != null && ((String) map2.get("token")).equalsIgnoreCase(str2)) {
                        aVar.p(null, dVar);
                        boolean z10 = dVar.f14360i;
                        AHERootView aHERootView = this.f14348b;
                        if (z10 && dVar.f14354c.equalsIgnoreCase("timing")) {
                            aVar.d(aHERootView, aHEWidgetNode, dVar);
                            return;
                        }
                        if (dVar.f14355d) {
                            aVar.m(aHEWidgetNode, dVar, 2, dVar.f14358g);
                        } else {
                            aVar.m(aHEWidgetNode, dVar, 1, dVar.f14358g);
                        }
                        aVar.j(aHERootView, aHEWidgetNode, dVar);
                        aVar.h(aHEWidgetNode, -5192979070104500639L, dVar.f14352a);
                        return;
                    }
                    return;
                }
                if ("start".equalsIgnoreCase(str)) {
                    if (AHEngine.y()) {
                        b5.a.k("step3 -->  动画 " + dVar.f14352a + "启动成功，收到bindingX  STATE_START回调");
                    }
                    if (dVar.f14354c.equalsIgnoreCase("timing")) {
                        aVar.h(aHEWidgetNode, -1026451533627932147L, dVar.f14352a);
                        return;
                    }
                    return;
                }
                if ("end".equalsIgnoreCase(str)) {
                    if (AHEngine.y()) {
                        b5.a.k("动画 " + dVar.f14352a + "手动退出，收到bindingX  STATE_END回调");
                        return;
                    }
                    return;
                }
                if ("scrollStart".equalsIgnoreCase(str)) {
                    aVar.h(aHEWidgetNode, -1026451533627932147L, dVar.f14352a);
                    return;
                }
                if ("scrollEnd".equalsIgnoreCase(str)) {
                    JSONObject jSONObject = dVar.f14363l;
                    if (jSONObject == null || jSONObject.isEmpty()) {
                        if (dVar.f14355d) {
                            aVar.m(aHEWidgetNode, dVar, 2, dVar.f14358g);
                        } else {
                            aVar.m(aHEWidgetNode, dVar, 1, dVar.f14358g);
                        }
                    }
                    aVar.h(aHEWidgetNode, 6689515913358780580L, dVar.f14352a);
                }
            } catch (Throwable th2) {
                n4.a.b(th2);
                String strM = aHEWidgetNode.getAHERuntimeContext() != null ? aHEWidgetNode.getAHERuntimeContext().m() : null;
                if (TextUtils.isEmpty(strM)) {
                    strM = "AHE";
                }
                AHEAppMonitor.k(strM, null, "AHE_BindingX", "AHE_BindingX_Crash", 121005, n4.a.a(th2));
            }
        }
    }

    public a(@NonNull g gVar) {
        super(gVar);
        b bVar = new b();
        f fVar = new f();
        c cVar = new c();
        cVar.f14351a = new HashMap();
        this.f14346e = cVar;
        sh.e eVar = new sh.e();
        sh.c cVar2 = new sh.c();
        sh.e.b bVar2 = new sh.e.b();
        bVar2.f15826a = fVar;
        sh.e.a aVar = new sh.e.a();
        aVar.f15825a = bVar;
        h hVar = new h();
        hVar.f15684b = aVar;
        hVar.f15683a = cVar2;
        hVar.f15685c = bVar2;
        hVar.f15686d = cVar;
        rh.a aVar2 = new rh.a(hVar);
        eVar.f15824a = aVar2;
        aVar2.a("scroll", new sh.d());
        this.f14345d = eVar;
    }

    public static String l(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "311798935")) {
            return (String) iSurgeon.surgeon$dispatch("311798935", new Object[]{str});
        }
        return (TextUtils.isEmpty(str) || !str.startsWith("@")) ? str : str.substring(1);
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0208  */
    /* JADX WARN: Code duplicated, block: B:111:0x0217  */
    /* JADX WARN: Code duplicated, block: B:122:0x0240  */
    /* JADX WARN: Code duplicated, block: B:124:0x024e  */
    public final void d(AHERootView aHERootView, AHEWidgetNode aHEWidgetNode, d dVar) {
        char c10;
        char c11;
        Map<String, Object> mapG;
        List list;
        HashMap map;
        Map<String, Object> map2;
        rh.e eVar;
        Map<String, Object> map3;
        com.twitter.sdk.android.core.g gVar;
        rh.e eVar2;
        rh.e eVar3;
        rh.e eVar4;
        HashMap map4;
        Map map5;
        Map map6;
        m mVarC;
        boolean zEquals;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1611245259")) {
            iSurgeon.surgeon$dispatch("-1611245259", new Object[]{this, aHERootView, dVar, aHEWidgetNode});
            return;
        }
        View viewK = aHEWidgetNode.getAHERuntimeContext().K();
        if (viewK != null) {
            viewK.setTag(2131362119, aHEWidgetNode);
        }
        if (AHEngine.y()) {
            b5.a.k(a0.b(new StringBuilder("step2.1 -->  开始进入启动动画 "), dVar.f14352a, "的bindAnimation阶段"));
        }
        Map<String, Object> map7 = dVar.f14362k;
        C0149a c0149a = new C0149a(dVar, aHERootView, aHEWidgetNode);
        sh.e eVar5 = this.f14345d;
        eVar5.getClass();
        if (viewK == null) {
            map2 = Collections.EMPTY_MAP;
            c10 = 3;
            c11 = 0;
        } else {
            if (map7 == null) {
                map7 = Collections.EMPTY_MAP;
            }
            rh.a aVar = eVar5.f15824a;
            Context context = viewK.getContext();
            com.twitter.sdk.android.core.g gVar2 = new com.twitter.sdk.android.core.g(c0149a);
            Object[] objArr = {viewK};
            aVar.getClass();
            String strD = v.d("eventType", map7);
            c10 = 3;
            String strD2 = v.d("instanceId", map7);
            c11 = 0;
            Object obj = map7.get("debug");
            if (obj != null) {
                if (obj instanceof Boolean) {
                    zEquals = ((Boolean) obj).booleanValue();
                } else {
                    zEquals = obj instanceof String ? "true".equals((String) obj) : false;
                }
                rh.g.f15682a = zEquals;
            }
            Object obj2 = map7.get("options");
            if (obj2 == null || !(obj2 instanceof Map)) {
                mapG = null;
            } else {
                try {
                    mapG = v.g(new org.json.JSONObject((Map) obj2));
                } catch (Exception unused) {
                    mapG = null;
                }
            }
            m mVarC2 = v.c("exitExpression", map7);
            String strD3 = v.d("anchor", map7);
            Object obj3 = map7.get("props");
            if (obj3 == null) {
                list = null;
            } else {
                try {
                    list = (List) obj3;
                } catch (Exception unused2) {
                    list = null;
                }
            }
            Object obj4 = map7.get("interceptors");
            if (obj4 == null || !(obj4 instanceof Map)) {
                map = null;
            } else {
                map = new HashMap(8);
                Iterator it = ((Map) obj4).entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Iterator it2 = it;
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    if ((key instanceof String) && (value instanceof Map)) {
                        try {
                            mVarC = v.c("expression", (Map) value);
                        } catch (Exception unused3) {
                            mVarC = null;
                        }
                        if (mVarC != null) {
                            map.put((String) key, mVarC);
                        }
                    }
                    it = it2;
                }
            }
            if (TextUtils.isEmpty(strD) || list == null) {
                Objects.toString(list);
                strD3 = null;
            } else {
                rh.e eVar6 = (aVar.f15669a == null || TextUtils.isEmpty(strD3) || (map6 = (Map) aVar.f15669a.get(strD3)) == null) ? null : (rh.e) map6.get(strD);
                if (eVar6 == null) {
                    if (TextUtils.isEmpty(strD) || context == null) {
                        eVar = eVar6;
                        map3 = mapG;
                        gVar = gVar2;
                    } else {
                        if (TextUtils.isEmpty(strD3)) {
                            strD3 = UUID.randomUUID().toString();
                        }
                        if (aVar.f15669a == null) {
                            aVar.f15669a = new HashMap();
                        }
                        Map map8 = (Map) aVar.f15669a.get(strD3);
                        if (map8 == null || (eVar4 = (rh.e) map8.get(strD)) == null) {
                            if (map8 == null) {
                                map8 = new HashMap(4);
                                aVar.f15669a.put(strD3, map8);
                            }
                            HashMap map9 = aVar.f15670b;
                            if (map9.isEmpty()) {
                                eVar = eVar6;
                            } else {
                                eVar = eVar6;
                                h hVar = aVar.f15671c;
                                if (hVar != null) {
                                    rh.a.g gVar3 = (rh.a.g) map9.get(strD);
                                    if (gVar3 == null) {
                                        gVar3 = (rh.a.g) rh.a.f15668d.get(strD);
                                    }
                                    map3 = mapG;
                                    gVar = gVar2;
                                    eVar3 = gVar3 != null ? (rh.e) gVar3.a(context, hVar, null) : null;
                                    if (eVar3 != null) {
                                        eVar3.d(aVar);
                                    }
                                }
                                if (eVar3 != null) {
                                    eVar3.f(strD2);
                                    eVar3.j(strD3);
                                    eVar3.c(objArr);
                                    if (eVar3.l(strD3)) {
                                        map8.put(strD, eVar3);
                                    }
                                }
                            }
                            map3 = mapG;
                            gVar = gVar2;
                            eVar3 = null;
                            if (eVar3 != null) {
                                eVar3.f(strD2);
                                eVar3.j(strD3);
                                eVar3.c(objArr);
                                if (eVar3.l(strD3)) {
                                    map8.put(strD, eVar3);
                                }
                            }
                        } else {
                            eVar4.c(objArr);
                            eVar = eVar6;
                            map3 = mapG;
                            gVar = gVar2;
                        }
                        if (TextUtils.isEmpty(strD3) && (map4 = aVar.f15669a) != null && (map5 = (Map) map4.get(strD3)) != null) {
                            eVar2 = (rh.e) map5.get(strD);
                        }
                        if (eVar2 != null) {
                            eVar2.m(map7);
                            eVar2.g(strD, map3, mVarC2, list, gVar);
                            if (rh.g.f15682a) {
                                Objects.toString(mVarC2);
                                list.toString();
                            }
                            eVar2.k(map);
                        }
                    }
                    strD3 = null;
                    if (TextUtils.isEmpty(strD3)) {
                    }
                    if (eVar2 != null) {
                        eVar2.m(map7);
                        eVar2.g(strD, map3, mVarC2, list, gVar);
                        if (rh.g.f15682a) {
                            Objects.toString(mVarC2);
                            list.toString();
                        }
                        eVar2.k(map);
                    }
                } else {
                    eVar = eVar6;
                    map3 = mapG;
                    gVar = gVar2;
                }
                eVar2 = eVar;
                if (eVar2 != null) {
                    eVar2.m(map7);
                    eVar2.g(strD, map3, mVarC2, list, gVar);
                    if (rh.g.f15682a) {
                        Objects.toString(mVarC2);
                        list.toString();
                    }
                    eVar2.k(map);
                }
            }
            HashMap map10 = new HashMap(2);
            map10.put("token", strD3);
            map10.put("eventType", v.d("eventType", map7));
            map2 = map10;
        }
        if (map2 == null || map2.isEmpty()) {
            return;
        }
        p(map2, dVar);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon2, "-1528676060")) {
            if (aHERootView != null) {
                aHEWidgetNode.putBindingXExecutingSpec(dVar);
                aHERootView._addAnimationWidget(aHEWidgetNode);
                return;
            }
            return;
        }
        Object[] objArr2 = new Object[4];
        objArr2[c11] = this;
        objArr2[1] = aHERootView;
        objArr2[2] = aHEWidgetNode;
        objArr2[c10] = dVar;
        iSurgeon2.surgeon$dispatch("-1528676060", objArr2);
    }

    public final sh.e e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1085890150") ? (sh.e) iSurgeon.surgeon$dispatch("-1085890150", new Object[]{this}) : this.f14345d;
    }

    public final AHEWidgetNode f(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-389827031")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("-389827031", new Object[]{this, aHEWidgetNode});
        }
        if (aHEWidgetNode == null) {
            return null;
        }
        return aHEWidgetNode.isFlatten() ? aHEWidgetNode : aHEWidgetNode.getReferenceNode();
    }

    public final String g(JSONArray jSONArray, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1721891514")) {
            return (String) iSurgeon.surgeon$dispatch("-1721891514", new Object[]{this, str, jSONArray});
        }
        StringBuilder sb2 = new StringBuilder("msg :action: ");
        sb2.append(str);
        sb2.append("  spec: ");
        sb2.append(jSONArray);
        return sb2.toString() == null ? " spec is null" : JSON.toJSONString(jSONArray);
    }

    public final void h(AHEWidgetNode aHEWidgetNode, long j10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1291456857")) {
            iSurgeon.surgeon$dispatch("-1291456857", new Object[]{this, aHEWidgetNode, Long.valueOf(j10), str});
        } else {
            aHEWidgetNode.postEvent(new q4.a(j10));
        }
    }

    /* JADX WARN: Code duplicated, block: B:173:0x039c  */
    /* JADX WARN: Code duplicated, block: B:175:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:177:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:178:0x03b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:179:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:180:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:183:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:185:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:186:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:262:0x03f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x03f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:87:0x01df  */
    public final void i(AHERootView aHERootView, JSONObject jSONObject) {
        JSONObject jSONObject2;
        Map<String, d> bindingXExecutingMap;
        AHEWidgetNode aHEWidgetNode;
        int i10;
        char c10;
        d dVar;
        String animation;
        ISurgeon iSurgeon;
        JSONObject jSONObject3;
        int i11;
        int i12;
        boolean zBooleanValue;
        a aVar = this;
        AHERootView aHERootView2 = aHERootView;
        int i13 = 5;
        int i14 = 4;
        int i15 = 3;
        char c11 = 2;
        char c12 = 0;
        char c13 = 1;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-531892675")) {
            iSurgeon2.surgeon$dispatch("-531892675", new Object[]{aVar, aHERootView2, jSONObject});
            return;
        }
        if (aVar.f14345d == null || jSONObject == null || (jSONObject2 = jSONObject.getJSONObject("params")) == null) {
            return;
        }
        String string = jSONObject2.getString("action");
        if ("scrolling".equalsIgnoreCase(string) || "scroll_beigin".equalsIgnoreCase(string) || "scroll_end".equalsIgnoreCase(string)) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "161312643")) {
                iSurgeon3.surgeon$dispatch("161312643", new Object[]{aVar, jSONObject2, string});
                return;
            }
            c cVar = aVar.f14346e;
            if (cVar == null) {
                return;
            }
            String string2 = jSONObject2.getString("sourceId");
            if (AHEngine.y()) {
                b5.a.k(com.facebook.m.c("step1--> 收到scroller bindingx消息:  action ", string, " sourceId ", string2));
            }
            int iIntValue = jSONObject2.containsKey("offsetX") ? jSONObject2.getInteger("offsetX").intValue() : 0;
            int iIntValue2 = jSONObject2.containsKey("offsetY") ? jSONObject2.getInteger("offsetY").intValue() : 0;
            JSONObject jSONObject4 = jSONObject2.getJSONObject("args");
            if ("scroll_beigin".equalsIgnoreCase(string)) {
                cVar.d(iIntValue, iIntValue2, jSONObject4, string2);
                return;
            } else if ("scrolling".equalsIgnoreCase(string)) {
                cVar.e(iIntValue, iIntValue2, jSONObject4, string2);
                return;
            } else {
                if ("scroll_end".equalsIgnoreCase(string)) {
                    cVar.c(iIntValue, iIntValue2, jSONObject4, string2);
                    return;
                }
                return;
            }
        }
        if (aHERootView2 == null) {
            b5.a.m("processAHEMsg timing动画，必须要有rootview");
            return;
        }
        JSONArray jSONArray = jSONObject2.getJSONArray("spec");
        if (AHEngine.y()) {
            b5.a.k("step1--> 收到bindingx消息: " + aVar.g(jSONArray, string));
        }
        Object obj = jSONObject2.get("widget");
        if (obj instanceof AHEWidgetNode) {
            AHEWidgetNode aHEWidgetNode2 = (AHEWidgetNode) obj;
            if (e.b(aHEWidgetNode2) != aHERootView2.getExpandWidgetNode()) {
                if (AHEngine.y()) {
                    b5.a.m("rootView 被复用 动画操作失败" + aVar.g(jSONArray, string));
                    return;
                }
                return;
            }
            JSONObject jSONObject5 = jSONObject2.getJSONObject("args");
            if (!"start".equalsIgnoreCase(string)) {
                if ("stop".equalsIgnoreCase(string)) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-668607653")) {
                        iSurgeon4.surgeon$dispatch("-668607653", new Object[]{aVar, aHERootView2, aHEWidgetNode2, jSONArray});
                        return;
                    }
                    if (aHEWidgetNode2.getAHERuntimeContext() == null || !aHERootView2._containAnimationWidget(aHEWidgetNode2) || (bindingXExecutingMap = aHEWidgetNode2.getBindingXExecutingMap()) == null || bindingXExecutingMap.isEmpty()) {
                        return;
                    }
                    if (jSONArray == null || jSONArray.isEmpty()) {
                        for (d dVar2 : bindingXExecutingMap.values()) {
                            if (dVar2 != null) {
                                o(aHERootView, aHEWidgetNode2, dVar2, false, dVar2.f14356e, dVar2.f14357f);
                            }
                        }
                        bindingXExecutingMap.clear();
                        aHERootView._removeAnimationWidget(aHEWidgetNode2);
                        return;
                    }
                    int i16 = 0;
                    while (i16 < jSONArray.size()) {
                        d dVar3 = bindingXExecutingMap.get(jSONArray.getString(i16));
                        if (dVar3 != null) {
                            aHEWidgetNode = aHEWidgetNode2;
                            aVar.o(aHERootView2, aHEWidgetNode, dVar3, true, dVar3.f14356e, dVar3.f14357f);
                        } else {
                            aHEWidgetNode = aHEWidgetNode2;
                        }
                        i16++;
                        aVar = this;
                        aHERootView2 = aHERootView;
                        aHEWidgetNode2 = aHEWidgetNode;
                    }
                    return;
                }
                return;
            }
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-785487486")) {
                iSurgeon5.surgeon$dispatch("-785487486", new Object[]{aVar, aHERootView2, aHEWidgetNode2, jSONArray, jSONObject5});
                return;
            }
            if (jSONArray == null || jSONArray.isEmpty()) {
                return;
            }
            int i17 = 0;
            while (i17 < jSONArray.size()) {
                String string3 = jSONArray.getString(i17);
                if (AHEngine.y()) {
                    b5.a.k(i.b("step2---> 开始启动", string3, "动画"));
                }
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "1280406880")) {
                    Object[] objArr = new Object[i13];
                    objArr[c12] = aVar;
                    objArr[c13] = aHERootView2;
                    objArr[c11] = aHEWidgetNode2;
                    objArr[i15] = string3;
                    objArr[i14] = jSONObject5;
                    iSurgeon6.surgeon$dispatch("1280406880", objArr);
                } else if (aHEWidgetNode2 == null) {
                    b5.a.m(i.b("启动", string3, "动画失败 原因为animationWidget == null"));
                } else {
                    AHEWidgetNode aHEWidgetNodeQueryRootWidgetNode = aHEWidgetNode2.queryRootWidgetNode();
                    if (TextUtils.isEmpty(aHEWidgetNodeQueryRootWidgetNode.getAnimation()) || aHEWidgetNodeQueryRootWidgetNode.getAHERuntimeContext() == null || TextUtils.isEmpty(string3)) {
                        i10 = i17;
                        if (AHEngine.y()) {
                            b5.a.m(i.b("启动", string3, "动画失败 原因为rootView == null || animationWidget == null || bindingX == null\n                || TextUtils.isEmpty(rootWidget.getAnimation())\n                || rootWidget.getAHERuntimeContext() == null\n                || TextUtils.isEmpty(specName)"));
                        }
                    } else if (!aHEWidgetNode2.containsExecutingAnimationSpec(string3)) {
                        Map<String, d> bindingXSpecMap = aHEWidgetNode2.getBindingXSpecMap();
                        d dVar4 = null;
                        if (bindingXSpecMap == null || (dVar = bindingXSpecMap.get(string3)) == null) {
                            c10 = 1;
                        } else {
                            c10 = 1;
                            if (!dVar.f14359h && jSONObject5 != null && !jSONObject5.isEmpty()) {
                            }
                            if (dVar == null) {
                                animation = aHEWidgetNodeQueryRootWidgetNode.getAnimation();
                                iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1364283368")) {
                                    Object[] objArr2 = new Object[i14];
                                    objArr2[0] = aVar;
                                    objArr2[c10] = string3;
                                    objArr2[c11] = animation;
                                    objArr2[i15] = jSONObject5;
                                    dVar4 = (d) iSurgeon.surgeon$dispatch("-1364283368", objArr2);
                                } else {
                                    if (TextUtils.isEmpty(string3) && !TextUtils.isEmpty(animation) && (jSONObject3 = JSON.parseObject(animation).getJSONObject(string3)) != null) {
                                        d dVar5 = new d();
                                        dVar5.f14352a = string3;
                                        dVar5.f14354c = jSONObject3.getString("eventType");
                                        dVar5.f14362k = jSONObject3;
                                        dVar5.f14359h = "true".equalsIgnoreCase(jSONObject3.getString("useConstantArgs"));
                                        String string4 = (jSONObject5 == null || !jSONObject5.containsKey("resetOnStop")) ? jSONObject3.getString("resetOnStop") : (String) jSONObject5.get("resetOnStop");
                                        if (!TextUtils.isEmpty(string4)) {
                                            dVar5.f14356e = !string4.equalsIgnoreCase("false");
                                        }
                                        String string5 = (jSONObject5 == null || !jSONObject5.containsKey("resetOnFinish")) ? jSONObject3.getString("resetOnFinish") : (String) jSONObject5.get("resetOnFinish");
                                        if (!TextUtils.isEmpty(string5)) {
                                            dVar5.f14355d = !string5.equalsIgnoreCase("false");
                                        }
                                        if (!dVar5.f14356e) {
                                            String string6 = (jSONObject5 == null || !jSONObject5.containsKey("updateFlattenOnlyOnStop")) ? jSONObject3.getString("updateFlattenOnlyOnStop") : (String) jSONObject5.get("updateFlattenOnlyOnStop");
                                            if (!TextUtils.isEmpty(string6)) {
                                                dVar5.f14357f = "true".equalsIgnoreCase(string6);
                                            }
                                        }
                                        if (!dVar5.f14355d) {
                                            String string7 = (jSONObject5 == null || !jSONObject5.containsKey("updateFlattenOnlyOnFinish")) ? jSONObject3.getString("updateFlattenOnlyOnFinish") : (String) jSONObject5.get("updateFlattenOnlyOnFinish");
                                            if (!TextUtils.isEmpty(string7)) {
                                                dVar5.f14358g = "true".equalsIgnoreCase(string7);
                                            }
                                        }
                                        String string8 = (jSONObject5 == null || !jSONObject5.containsKey("repeat")) ? jSONObject3.getString("repeat") : (String) jSONObject5.get("repeat");
                                        if (!TextUtils.isEmpty(string8)) {
                                            dVar5.f14360i = string8.equals("true");
                                        }
                                        dVar5.f14361j = jSONObject3.getJSONArray("props");
                                        dVar5.f14363l = jSONObject3.getJSONObject("exitExpression");
                                        ISurgeon iSurgeon7 = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon7, "409765035")) {
                                            Object[] objArr3 = new Object[i15];
                                            objArr3[0] = aVar;
                                            objArr3[c10] = dVar5;
                                            objArr3[c11] = jSONObject5;
                                            iSurgeon7.surgeon$dispatch("409765035", objArr3);
                                            dVar4 = dVar5;
                                        } else {
                                            JSONArray jSONArray2 = dVar5.f14361j;
                                            if (jSONArray2 != null) {
                                                int size = jSONArray2.size();
                                                int i18 = 0;
                                                while (i18 < size) {
                                                    JSONObject jSONObject6 = jSONArray2.getJSONObject(i18);
                                                    JSONObject jSONObject7 = jSONObject6.getJSONObject("expression").getJSONObject("transformed");
                                                    JSONArray jSONArray3 = jSONArray2;
                                                    ISurgeon iSurgeon8 = $surgeonFlag;
                                                    int i19 = size;
                                                    if (InstrumentAPI.support(iSurgeon8, "-1633146902")) {
                                                        i11 = i17;
                                                        i12 = i18;
                                                        Object[] objArr4 = new Object[2];
                                                        objArr4[0] = aVar;
                                                        objArr4[c10] = jSONObject6;
                                                        zBooleanValue = ((Boolean) iSurgeon8.surgeon$dispatch("-1633146902", objArr4)).booleanValue();
                                                    } else {
                                                        i11 = i17;
                                                        i12 = i18;
                                                        String string9 = jSONObject6.getString("property");
                                                        zBooleanValue = "transform.translate".equals(string9) || "transform.translateX".equals(string9) || "transform.translateY".equals(string9) || "width".equals(string9) || "height".equals(string9);
                                                    }
                                                    aVar.n(jSONObject7, jSONObject5, zBooleanValue);
                                                    i18 = i12 + 1;
                                                    size = i19;
                                                    jSONArray2 = jSONArray3;
                                                    i17 = i11;
                                                }
                                            }
                                            i10 = i17;
                                            JSONObject jSONObject8 = dVar5.f14363l;
                                            if (jSONObject8 != null) {
                                                aVar.n(jSONObject8.getJSONObject("transformed"), jSONObject5, false);
                                            }
                                            dVar4 = dVar5;
                                        }
                                    }
                                    dVar = dVar4;
                                }
                                i10 = i17;
                                dVar = dVar4;
                            } else {
                                i10 = i17;
                            }
                            if (dVar == null) {
                                if (bindingXSpecMap == null) {
                                    HashMap map = new HashMap();
                                    map.put(string3, dVar);
                                    aHEWidgetNode2.setBindingXSpecMap(map);
                                } else {
                                    bindingXSpecMap.put(string3, dVar);
                                }
                                if (dVar.f14353b != null) {
                                    aVar.d(aHERootView2, aHEWidgetNode2, dVar);
                                } else if (AHEngine.y()) {
                                    b5.a.m(i.b("启动", string3, "动画失败  当前动画已经在运行"));
                                }
                            } else if (AHEngine.y()) {
                                b5.a.m(i.b("启动", string3, "动画失败 原因为对应的动画描述是空 请检查对应的bindingx.json是否有误"));
                            }
                        }
                        dVar = null;
                        if (dVar == null) {
                            animation = aHEWidgetNodeQueryRootWidgetNode.getAnimation();
                            iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-1364283368")) {
                                Object[] objArr5 = new Object[i14];
                                objArr5[0] = aVar;
                                objArr5[c10] = string3;
                                objArr5[c11] = animation;
                                objArr5[i15] = jSONObject5;
                                dVar4 = (d) iSurgeon.surgeon$dispatch("-1364283368", objArr5);
                            } else {
                                if (TextUtils.isEmpty(string3)) {
                                }
                                dVar = dVar4;
                            }
                            i10 = i17;
                            dVar = dVar4;
                        } else {
                            i10 = i17;
                        }
                        if (dVar == null) {
                            if (bindingXSpecMap == null) {
                                HashMap map2 = new HashMap();
                                map2.put(string3, dVar);
                                aHEWidgetNode2.setBindingXSpecMap(map2);
                            } else {
                                bindingXSpecMap.put(string3, dVar);
                            }
                            if (dVar.f14353b != null) {
                                aVar.d(aHERootView2, aHEWidgetNode2, dVar);
                            } else if (AHEngine.y()) {
                                b5.a.m(i.b("启动", string3, "动画失败  当前动画已经在运行"));
                            }
                        } else if (AHEngine.y()) {
                            b5.a.m(i.b("启动", string3, "动画失败 原因为对应的动画描述是空 请检查对应的bindingx.json是否有误"));
                        }
                    } else if (AHEngine.y()) {
                        b5.a.m(i.b("启动", string3, "动画失败 原因为animationWidget.containsExecutingAnimationSpec(specName)"));
                    }
                    i17 = i10 + 1;
                    i13 = 5;
                    i14 = 4;
                    i15 = 3;
                    c11 = 2;
                    c12 = 0;
                    c13 = 1;
                }
                i10 = i17;
                i17 = i10 + 1;
                i13 = 5;
                i14 = 4;
                i15 = 3;
                c11 = 2;
                c12 = 0;
                c13 = 1;
            }
        }
    }

    public final void j(AHERootView aHERootView, AHEWidgetNode aHEWidgetNode, d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-555550745")) {
            iSurgeon.surgeon$dispatch("-555550745", new Object[]{this, aHERootView, aHEWidgetNode, dVar});
            return;
        }
        if (aHERootView == null || dVar == null) {
            return;
        }
        aHEWidgetNode.removeBindingXSpec(dVar);
        if (aHEWidgetNode.hasExecutingAnimationSpec()) {
            return;
        }
        aHERootView._removeAnimationWidget(aHEWidgetNode);
    }

    public final void k(AHERootView aHERootView) {
        List<AHEWidgetNode> list_getAnimationWidgets;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1789005470")) {
            iSurgeon.surgeon$dispatch("-1789005470", new Object[]{this, aHERootView});
            return;
        }
        if (aHERootView == null || (list_getAnimationWidgets = aHERootView._getAnimationWidgets()) == null || list_getAnimationWidgets.isEmpty()) {
            return;
        }
        for (AHEWidgetNode aHEWidgetNode : list_getAnimationWidgets) {
            Map<String, d> bindingXExecutingMap = aHEWidgetNode.getBindingXExecutingMap();
            if (bindingXExecutingMap != null && bindingXExecutingMap.size() > 0) {
                Iterator<d> it = bindingXExecutingMap.values().iterator();
                while (it.hasNext()) {
                    o(aHERootView, aHEWidgetNode, it.next(), false, true, false);
                }
                bindingXExecutingMap.clear();
            }
        }
        aHERootView._clearAnimationWidgets();
    }

    public final void m(AHEWidgetNode aHEWidgetNode, d dVar, int i10, boolean z10) {
        AHEWidgetNode aHEWidgetNode2;
        ViewGroup.LayoutParams layoutParams;
        View viewK;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        View viewK2;
        ViewGroup.LayoutParams layoutParams4;
        View viewK3;
        Drawable background;
        View viewK4;
        View viewK5;
        View viewK6;
        View viewK7;
        View viewK8;
        View viewK9;
        View viewK10;
        View viewK11;
        View viewK12;
        View viewK13;
        View viewK14;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2018177954")) {
            iSurgeon.surgeon$dispatch("2018177954", new Object[]{this, aHEWidgetNode, dVar, Integer.valueOf(i10), Boolean.valueOf(z10)});
            return;
        }
        JSONArray jSONArray = dVar.f14361j;
        int size = jSONArray.size();
        for (int i11 = 0; i11 < size; i11++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i11);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1880384787")) {
                iSurgeon2.surgeon$dispatch("-1880384787", new Object[]{this, aHEWidgetNode, jSONObject, Integer.valueOf(i10), Boolean.valueOf(z10)});
            } else {
                String string = jSONObject.getString("property");
                if (!TextUtils.isEmpty(string)) {
                    WeakReference weakReference = (WeakReference) jSONObject.get("element_widgetnode");
                    if (weakReference == null || weakReference.get() == null) {
                        String strL = l(jSONObject.getString(AHECanIUseDataParser.AHE_ELEMENT_TYPE));
                        AHEWidgetNode aHEWidgetNodeQueryWTByUserId = "this".equalsIgnoreCase(strL) ? aHEWidgetNode : !m4.a.B(aHEWidgetNode.getAHERuntimeContext()) ? aHEWidgetNode.queryWTByUserId(strL) : null;
                        AHEWidgetNode aHEWidgetNodeQueryWidgetNodeByUserId = aHEWidgetNodeQueryWTByUserId == null ? aHEWidgetNode.queryWidgetNodeByUserId(strL) : aHEWidgetNodeQueryWTByUserId;
                        if (aHEWidgetNodeQueryWidgetNodeByUserId != null) {
                            jSONObject.put("element_widgetnode", (Object) new WeakReference(aHEWidgetNodeQueryWidgetNodeByUserId));
                            aHEWidgetNode2 = aHEWidgetNodeQueryWidgetNodeByUserId;
                        }
                    } else {
                        aHEWidgetNode2 = (AHEWidgetNode) weakReference.get();
                    }
                    if ("opacity".equals(string)) {
                        if (i10 == 1) {
                            View viewK15 = aHEWidgetNode2.getAHERuntimeContext().K();
                            if (viewK15 != null) {
                                if (!z10) {
                                    aHEWidgetNode2.setAlpha(viewK15.getAlpha());
                                }
                                AHEWidgetNode aHEWidgetNodeF = f(aHEWidgetNode2);
                                if (aHEWidgetNodeF != null) {
                                    aHEWidgetNodeF.setAlpha(viewK15.getAlpha());
                                }
                            }
                        } else if (i10 == 2 && (viewK14 = aHEWidgetNode2.getAHERuntimeContext().K()) != null) {
                            viewK14.setAlpha(aHEWidgetNode2.getAlpha());
                        }
                    } else if ("transform.translate".equals(string)) {
                        if (i10 == 1) {
                            View viewK16 = aHEWidgetNode2.getAHERuntimeContext().K();
                            if (viewK16 != null) {
                                float translationX = viewK16.getTranslationX();
                                float translationY = viewK16.getTranslationY();
                                if (!z10) {
                                    aHEWidgetNode2.setTranslateX(translationX);
                                    aHEWidgetNode2.setTranslateY(translationY);
                                }
                                AHEWidgetNode aHEWidgetNodeF2 = f(aHEWidgetNode2);
                                if (aHEWidgetNodeF2 != null) {
                                    aHEWidgetNodeF2.setTranslateX(translationX);
                                    aHEWidgetNodeF2.setTranslateY(translationY);
                                }
                            }
                        } else if (i10 == 2 && (viewK13 = aHEWidgetNode2.getAHERuntimeContext().K()) != null) {
                            viewK13.setTranslationX(aHEWidgetNode2.getTranslateX());
                            viewK13.setTranslationY(aHEWidgetNode2.getTranslateY());
                        }
                    } else if ("transform.translateX".equals(string)) {
                        if (i10 == 1) {
                            View viewK17 = aHEWidgetNode2.getAHERuntimeContext().K();
                            if (viewK17 != null) {
                                float translationX2 = viewK17.getTranslationX();
                                if (!z10) {
                                    aHEWidgetNode2.setTranslateX(translationX2);
                                }
                                AHEWidgetNode aHEWidgetNodeF3 = f(aHEWidgetNode2);
                                if (aHEWidgetNodeF3 != null) {
                                    aHEWidgetNodeF3.setTranslateX(translationX2);
                                }
                            }
                        } else if (i10 == 2 && (viewK12 = aHEWidgetNode2.getAHERuntimeContext().K()) != null) {
                            viewK12.setTranslationX(aHEWidgetNode2.getTranslateX());
                        }
                    } else if ("transform.translateY".equals(string)) {
                        if (i10 == 1) {
                            View viewK18 = aHEWidgetNode2.getAHERuntimeContext().K();
                            if (viewK18 != null) {
                                float translationY2 = viewK18.getTranslationY();
                                if (!z10) {
                                    aHEWidgetNode2.setTranslateY(translationY2);
                                }
                                AHEWidgetNode aHEWidgetNodeF4 = f(aHEWidgetNode2);
                                if (aHEWidgetNodeF4 != null) {
                                    aHEWidgetNodeF4.setTranslateY(translationY2);
                                }
                            }
                        } else if (i10 == 2 && (viewK11 = aHEWidgetNode2.getAHERuntimeContext().K()) != null) {
                            viewK11.setTranslationY(aHEWidgetNode2.getTranslateY());
                        }
                    } else if ("transform.scale".equals(string)) {
                        if (i10 == 1) {
                            View viewK19 = aHEWidgetNode2.getAHERuntimeContext().K();
                            if (viewK19 != null) {
                                float scaleX = viewK19.getScaleX();
                                float scaleY = viewK19.getScaleY();
                                if (!z10) {
                                    aHEWidgetNode2.setScaleX(scaleX);
                                    aHEWidgetNode2.setScaleY(scaleY);
                                }
                                AHEWidgetNode aHEWidgetNodeF5 = f(aHEWidgetNode2);
                                if (aHEWidgetNodeF5 != null) {
                                    aHEWidgetNodeF5.setScaleX(scaleX);
                                    aHEWidgetNodeF5.setScaleY(scaleY);
                                }
                            }
                        } else if (i10 == 2 && (viewK10 = aHEWidgetNode2.getAHERuntimeContext().K()) != null) {
                            viewK10.setScaleX(aHEWidgetNode2.getScaleX());
                            viewK10.setScaleY(aHEWidgetNode2.getScaleY());
                        }
                    } else if ("transform.scaleX".equals(string)) {
                        if (i10 == 1) {
                            View viewK20 = aHEWidgetNode2.getAHERuntimeContext().K();
                            if (viewK20 != null) {
                                float scaleX2 = viewK20.getScaleX();
                                if (!z10) {
                                    aHEWidgetNode2.setScaleX(scaleX2);
                                }
                                AHEWidgetNode aHEWidgetNodeF6 = f(aHEWidgetNode2);
                                if (aHEWidgetNodeF6 != null) {
                                    aHEWidgetNodeF6.setScaleX(scaleX2);
                                }
                            }
                        } else if (i10 == 2 && (viewK9 = aHEWidgetNode2.getAHERuntimeContext().K()) != null) {
                            viewK9.setScaleX(aHEWidgetNode2.getScaleX());
                        }
                    } else if ("transform.scaleY".equals(string)) {
                        if (i10 == 1) {
                            View viewK21 = aHEWidgetNode2.getAHERuntimeContext().K();
                            if (viewK21 != null) {
                                float scaleY2 = viewK21.getScaleY();
                                if (!z10) {
                                    aHEWidgetNode2.setScaleY(scaleY2);
                                }
                                AHEWidgetNode aHEWidgetNodeF7 = f(aHEWidgetNode2);
                                if (aHEWidgetNodeF7 != null) {
                                    aHEWidgetNodeF7.setScaleY(scaleY2);
                                }
                            }
                        } else if (i10 == 2 && (viewK8 = aHEWidgetNode2.getAHERuntimeContext().K()) != null) {
                            viewK8.setScaleY(aHEWidgetNode2.getScaleY());
                        }
                    } else if ("transform.rotateX".equals(string)) {
                        if (i10 == 1) {
                            View viewK22 = aHEWidgetNode2.getAHERuntimeContext().K();
                            if (viewK22 != null) {
                                float rotationX = viewK22.getRotationX();
                                if (!z10) {
                                    aHEWidgetNode2.setRotationX(rotationX);
                                }
                                AHEWidgetNode aHEWidgetNodeF8 = f(aHEWidgetNode2);
                                if (aHEWidgetNodeF8 != null) {
                                    aHEWidgetNodeF8.setRotationX(rotationX);
                                }
                            }
                        } else if (i10 == 2 && (viewK7 = aHEWidgetNode2.getAHERuntimeContext().K()) != null) {
                            viewK7.setRotationX(aHEWidgetNode2.getRotationX());
                        }
                    } else if ("transform.rotateY".equals(string)) {
                        if (i10 == 1) {
                            View viewK23 = aHEWidgetNode2.getAHERuntimeContext().K();
                            if (viewK23 != null) {
                                float rotationY = viewK23.getRotationY();
                                if (!z10) {
                                    aHEWidgetNode2.setRotationY(rotationY);
                                }
                                AHEWidgetNode aHEWidgetNodeF9 = f(aHEWidgetNode2);
                                if (aHEWidgetNodeF9 != null) {
                                    aHEWidgetNodeF9.setRotationY(rotationY);
                                }
                            }
                        } else if (i10 == 2 && (viewK6 = aHEWidgetNode2.getAHERuntimeContext().K()) != null) {
                            viewK6.setRotationY(aHEWidgetNode2.getRotationY());
                        }
                    } else if ("transform.rotateZ".equals(string)) {
                        if (i10 == 1) {
                            View viewK24 = aHEWidgetNode2.getAHERuntimeContext().K();
                            if (viewK24 != null) {
                                float rotation = viewK24.getRotation();
                                if (!z10) {
                                    aHEWidgetNode2.setRotationZ(rotation);
                                }
                                AHEWidgetNode aHEWidgetNodeF10 = f(aHEWidgetNode2);
                                if (aHEWidgetNodeF10 != null) {
                                    aHEWidgetNodeF10.setRotationZ(rotation);
                                }
                            }
                        } else if (i10 == 2 && (viewK5 = aHEWidgetNode2.getAHERuntimeContext().K()) != null) {
                            viewK5.setRotation(aHEWidgetNode2.getRotationZ());
                        }
                    } else if ("background-color".equals(string)) {
                        if (i10 == 1) {
                            View viewK25 = aHEWidgetNode2.getAHERuntimeContext().K();
                            if (viewK25 != null && (background = viewK25.getBackground()) != null && (background instanceof ColorDrawable)) {
                                if (!z10) {
                                    aHEWidgetNode2.setBackGroundColor(((ColorDrawable) background).getColor());
                                }
                                AHEWidgetNode aHEWidgetNodeF11 = f(aHEWidgetNode2);
                                if (aHEWidgetNodeF11 != null) {
                                    aHEWidgetNodeF11.setBackGroundColor(((ColorDrawable) background).getColor());
                                }
                            }
                        } else if (i10 == 2 && (viewK4 = aHEWidgetNode2.getAHERuntimeContext().K()) != null) {
                            viewK4.setBackgroundColor(aHEWidgetNode2.getBackGroundColor());
                        }
                    } else if (Constants.DefType.DEF_TYPE_COLOR.equals(string)) {
                        if (aHEWidgetNode2 instanceof AHETextViewWidgetNode) {
                            if (i10 == 1) {
                                View viewK26 = aHEWidgetNode2.getAHERuntimeContext().K();
                                if (viewK26 != null && (viewK26 instanceof TextView)) {
                                    int currentTextColor = ((TextView) viewK26).getCurrentTextColor();
                                    if (!z10) {
                                        ((AHETextViewWidgetNode) aHEWidgetNode2).setTextColor(currentTextColor);
                                    }
                                    AHEWidgetNode aHEWidgetNodeF12 = f(aHEWidgetNode2);
                                    if (aHEWidgetNodeF12 != null && (aHEWidgetNodeF12 instanceof AHETextViewWidgetNode)) {
                                        ((AHETextViewWidgetNode) aHEWidgetNodeF12).setTextColor(currentTextColor);
                                    }
                                }
                            } else if (i10 == 2 && (viewK3 = aHEWidgetNode2.getAHERuntimeContext().K()) != null && (viewK3 instanceof TextView)) {
                                ((TextView) viewK3).setTextColor(((AHETextViewWidgetNode) aHEWidgetNode2).getTextColor());
                            }
                        }
                    } else if ("width".equals(string)) {
                        if (i10 == 1) {
                            View viewK27 = aHEWidgetNode2.getAHERuntimeContext().K();
                            if (viewK27 != null && (layoutParams3 = viewK27.getLayoutParams()) != null) {
                                int i12 = layoutParams3.width;
                                if (!z10) {
                                    aHEWidgetNode2.setMeasuredDimension(i12, aHEWidgetNode2.getMeasuredHeight());
                                }
                                AHEWidgetNode aHEWidgetNodeF13 = f(aHEWidgetNode2);
                                if (aHEWidgetNodeF13 != null) {
                                    aHEWidgetNodeF13.setMeasuredDimension(i12, aHEWidgetNodeF13.getMeasuredHeight());
                                }
                            }
                        } else if (i10 == 2 && (viewK2 = aHEWidgetNode2.getAHERuntimeContext().K()) != null && (layoutParams4 = viewK2.getLayoutParams()) != null) {
                            layoutParams4.width = aHEWidgetNode2.getMeasuredWidth();
                            viewK2.setLayoutParams(layoutParams4);
                        }
                    } else if ("height".equals(string)) {
                        if (i10 == 1) {
                            View viewK28 = aHEWidgetNode2.getAHERuntimeContext().K();
                            if (viewK28 != null && (layoutParams = viewK28.getLayoutParams()) != null) {
                                int i13 = layoutParams.height;
                                if (!z10) {
                                    aHEWidgetNode2.setMeasuredDimension(aHEWidgetNode2.getMeasuredWidth(), i13);
                                }
                                AHEWidgetNode aHEWidgetNodeF14 = f(aHEWidgetNode2);
                                if (aHEWidgetNodeF14 != null) {
                                    aHEWidgetNodeF14.setMeasuredDimension(aHEWidgetNodeF14.getMeasuredWidth(), i13);
                                }
                            }
                        } else if (i10 == 2 && (viewK = aHEWidgetNode2.getAHERuntimeContext().K()) != null && (layoutParams2 = viewK.getLayoutParams()) != null) {
                            layoutParams2.height = aHEWidgetNode2.getMeasuredHeight();
                            viewK.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
    }

    public final void n(JSONObject jSONObject, JSONObject jSONObject2, boolean z10) {
        Object obj;
        Object objSurgeon$dispatch;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "848973233")) {
            iSurgeon.surgeon$dispatch("848973233", new Object[]{this, jSONObject, jSONObject2, Boolean.valueOf(z10)});
            return;
        }
        if (jSONObject == null) {
            return;
        }
        String string = jSONObject.getString("type");
        Object objValueOf = jSONObject.get("value");
        if (objValueOf instanceof String) {
            String str = (String) objValueOf;
            if (str.startsWith("$")) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1441438423")) {
                    objSurgeon$dispatch = iSurgeon2.surgeon$dispatch("1441438423", new Object[]{this, jSONObject2, str, string});
                } else if (str.length() < 2) {
                    objValueOf = str;
                } else {
                    String strSubstring = str.substring(1);
                    if (jSONObject2 == null || !jSONObject2.containsKey(strSubstring)) {
                        objSurgeon$dispatch = CodeInputView.EMPTY_TEXT;
                    } else {
                        objSurgeon$dispatch = jSONObject2.get(strSubstring);
                        if ("StringLiteral".equals(string) && !str.startsWith("'")) {
                            objSurgeon$dispatch = "'" + objSurgeon$dispatch + "'";
                        }
                    }
                }
                objValueOf = objSurgeon$dispatch;
            }
        }
        if (z10) {
            try {
                if ("NumericLiteral".equals(string) && (objValueOf instanceof String)) {
                    String str2 = (String) objValueOf;
                    if (str2.endsWith("ap")) {
                        objValueOf = Integer.valueOf(o6.d.b(Float.parseFloat(str2.substring(0, str2.length() - 2)), AHEngine.p()));
                    } else if (((String) objValueOf).endsWith("np")) {
                        objValueOf = Integer.valueOf(o6.d.c(AHEngine.p(), Float.parseFloat(str2.substring(0, str2.length() - 2))));
                    }
                }
            } catch (Throwable th2) {
                n4.a.b(th2);
                obj = 0;
            }
        }
        obj = objValueOf;
        jSONObject.put("value", obj);
        JSONArray jSONArray = jSONObject.getJSONArray("children");
        if (jSONArray == null || jSONArray.size() <= 0) {
            return;
        }
        for (int i10 = 0; i10 < jSONArray.size(); i10++) {
            n(jSONArray.getJSONObject(i10), jSONObject2, z10);
        }
    }

    public final void o(AHERootView aHERootView, AHEWidgetNode aHEWidgetNode, d dVar, boolean z10, boolean z11, boolean z12) {
        Map<String, Object> map;
        HashMap map2;
        Map map3;
        rh.e eVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "614439412")) {
            iSurgeon.surgeon$dispatch("614439412", new Object[]{this, aHERootView, aHEWidgetNode, dVar, Boolean.valueOf(z10), Boolean.valueOf(z11), Boolean.valueOf(z12)});
            return;
        }
        if (dVar == null || (map = dVar.f14353b) == null) {
            return;
        }
        rh.a aVar = this.f14345d.f15824a;
        if (aVar != null) {
            String strD = v.d("eventType", map);
            String strD2 = v.d("token", map);
            if (!TextUtils.isEmpty(strD2) && !TextUtils.isEmpty(strD) && (map2 = aVar.f15669a) != null && !map2.isEmpty() && (map3 = (Map) aVar.f15669a.get(strD2)) != null && !map3.isEmpty() && (eVar = (rh.e) map3.get(strD)) != null && eVar.h(strD2)) {
                aVar.f15669a.remove(strD2);
            }
        }
        p(null, dVar);
        if (z11) {
            m(aHEWidgetNode, dVar, 2, z12);
        } else {
            m(aHEWidgetNode, dVar, 1, z12);
        }
        if (z10) {
            j(aHERootView, aHEWidgetNode, dVar);
        }
        if ("timing".equalsIgnoreCase(dVar.f14354c)) {
            h(aHEWidgetNode, 6689515913358780580L, dVar.f14352a);
        }
    }

    public final void p(Map<String, Object> map, d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-637943693")) {
            iSurgeon.surgeon$dispatch("-637943693", new Object[]{this, map, dVar});
        } else {
            dVar.f14353b = map;
        }
    }
}
