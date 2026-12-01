package com.ahe.android.hybridengine;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import com.ahe.android.hybridengine.progressive.AHESuspenseWidgetNode;
import com.ahe.android.hybridengine.widget.AHETemplateWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class q0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n5.a f5309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n5.g f5310b;

    public final androidx.collection.e<n5.c.a> a(AHEWidgetNode aHEWidgetNode, n5.j jVar, List<AHEWidgetNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1926333801")) {
            return (androidx.collection.e) iSurgeon.surgeon$dispatch("-1926333801", new Object[]{this, aHEWidgetNode, jVar, list});
        }
        if (jVar == null || list == null) {
            return null;
        }
        return jVar.a(aHEWidgetNode, list);
    }

    public final boolean b(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-996062353")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-996062353", new Object[]{this, aHEWidgetNode})).booleanValue();
        }
        return !(aHEWidgetNode instanceof AHESuspenseWidgetNode);
    }

    public final void c(Context context, AHEWidgetNode aHEWidgetNode, long j10, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1108182402")) {
            iSurgeon.surgeon$dispatch("-1108182402", new Object[]{this, context, aHEWidgetNode, Long.valueOf(j10), obj});
        } else {
            aHEWidgetNode.setIntAttribute(j10, o6.d.i(context, aHEWidgetNode.getDefaultValueForIntAttr(j10), String.valueOf(obj)));
        }
    }

    @Deprecated
    public final AHEWidgetNode d(AHEWidgetNode aHEWidgetNode, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1736815567")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("1736815567", new Object[]{this, aHEWidgetNode, aHERuntimeContext});
        }
        try {
            if (aHEWidgetNode.getCssStyleSheet() == null) {
                f(aHEWidgetNode, aHERuntimeContext);
                return aHEWidgetNode;
            }
            n5.j jVar = new n5.j(aHEWidgetNode.getCssStyleSheet());
            ArrayList arrayList = new ArrayList();
            u5.f fVar = u5.f.f16403a;
            if (fVar.d()) {
                fVar.g("AHECSSLoadLog", "start parse widget with css");
            }
            g(aHEWidgetNode, aHERuntimeContext, jVar, arrayList);
            return aHEWidgetNode;
        } catch (Exception e10) {
            if (AHEngine.y()) {
                e10.printStackTrace();
            }
            q.b("Pipeline", "Pipeline_Stage_Load_Binary", 71001, aHERuntimeContext.f().f5156c);
            return null;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 13851. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final void e(com.ahe.android.hybridengine.widget.AHEWidgetNode r32, com.ahe.android.hybridengine.AHERuntimeContext r33, n5.j r34, java.util.List<com.ahe.android.hybridengine.widget.AHEWidgetNode> r35) {
        /*
            Method dump skipped, instruction units count: 1385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ahe.android.hybridengine.q0.e(com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.AHERuntimeContext, n5.j, java.util.List):void");
    }

    public final void f(AHEWidgetNode aHEWidgetNode, AHERuntimeContext aHERuntimeContext) {
        AHEWidgetNode aHEWidgetNode2;
        Object objB;
        String str;
        p4.c cVar;
        int defaultValueForIntAttr;
        q0 q0Var;
        Object objB2;
        AHEWidgetNode aHEWidgetNode3 = aHEWidgetNode;
        short s10 = 2;
        short s11 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "368558943")) {
            iSurgeon.surgeon$dispatch("368558943", new Object[]{this, aHEWidgetNode3, aHERuntimeContext});
            return;
        }
        long j10 = 5802348655878590802L;
        if (aHEWidgetNode3.getVisibility() == 2 && aHEWidgetNode3.getDataParsersExprNode() != null && aHEWidgetNode3.getDataParsersExprNode().get(5802348655878590802L) == null) {
            return;
        }
        boolean z10 = aHERuntimeContext == null || !aHERuntimeContext.h0() ? aHEWidgetNode3.getDataParsersExprNode() != null : !(aHEWidgetNode3.getDataParsersExprNode() == null || !aHEWidgetNode3.getStatInPrivateFlags(1) || aHEWidgetNode3.getStatInPrivateFlags(2));
        aHEWidgetNode3.beginParser(z10);
        if (z10) {
            int i10 = 71002;
            p4.c cVar2 = null;
            String str2 = "Pipeline";
            if (aHEWidgetNode3.getDataParsersExprNode().get(5802348655878590802L) != null) {
                o4.g gVar = aHEWidgetNode3.getDataParsersExprNode().get(5802348655878590802L);
                try {
                    com.ahe.android.preview.c.e().b(gVar, aHERuntimeContext);
                    objB2 = gVar.b(null, aHERuntimeContext);
                    try {
                        com.ahe.android.preview.c.e().a(gVar, aHERuntimeContext);
                    } catch (Exception e10) {
                        e = e10;
                        if (AHEngine.y()) {
                            e.printStackTrace();
                        }
                        q.b("Pipeline", "Pipeline_Stage_Load_Binary", 71002, aHERuntimeContext.f().f5156c);
                    }
                } catch (Exception e11) {
                    e = e11;
                    objB2 = null;
                }
                try {
                    if (objB2 instanceof String) {
                        String strValueOf = String.valueOf(objB2);
                        if (aHEWidgetNode3.getEnumMap() == null || aHEWidgetNode3.getEnumMap().get(5802348655878590802L) == null || aHEWidgetNode3.getEnumMap().get(5802348655878590802L).get(strValueOf) == null) {
                            aHEWidgetNode3.setIntAttribute(5802348655878590802L, aHEWidgetNode3.getDefaultValueForIntAttr(5802348655878590802L));
                        } else {
                            aHEWidgetNode3.setIntAttribute(5802348655878590802L, aHEWidgetNode3.getEnumMap().get(5802348655878590802L).get(strValueOf).intValue());
                            if (aHEWidgetNode3.getVisibility() == 2) {
                                return;
                            }
                        }
                    } else {
                        aHEWidgetNode3.setIntAttribute(5802348655878590802L, aHEWidgetNode3.getDefaultValueForIntAttr(5802348655878590802L));
                    }
                } catch (Exception e12) {
                    if (AHEngine.y()) {
                        e12.printStackTrace();
                    }
                    q.b("Pipeline", "Pipeline_Stage_Load_Binary", 71003, aHERuntimeContext.f().f5156c);
                }
            }
            int i11 = 0;
            while (i11 < aHEWidgetNode3.getDataParsersExprNode().size()) {
                long jKeyAt = aHEWidgetNode3.getDataParsersExprNode().keyAt(i11);
                if (jKeyAt == j10) {
                    cVar = cVar2;
                    str = str2;
                } else {
                    o4.g gVarValueAt = aHEWidgetNode3.getDataParsersExprNode().valueAt(i11);
                    try {
                        com.ahe.android.preview.c.e().b(gVarValueAt, aHERuntimeContext);
                        objB = gVarValueAt.b(cVar2, aHERuntimeContext);
                        try {
                            com.ahe.android.preview.c.e().a(gVarValueAt, aHERuntimeContext);
                        } catch (Exception e13) {
                            e = e13;
                            if (AHEngine.y()) {
                                e.printStackTrace();
                            }
                            q.b(str2, "Pipeline_Stage_Load_Binary", i10, aHERuntimeContext.f().f5156c);
                        }
                    } catch (Exception e14) {
                        e = e14;
                        objB = cVar2;
                    }
                    short sC = gVarValueAt.c();
                    if (sC == 96) {
                        cVar = null;
                        str = str2;
                        c(aHERuntimeContext.q(), aHEWidgetNode3, jKeyAt, objB);
                    } else {
                        str = str2;
                        i11 = i11;
                        Object obj = objB;
                        cVar = null;
                        if (sC == 608) {
                            String strValueOf2 = String.valueOf(obj);
                            if (aHEWidgetNode3.getEnumMap() == null || aHEWidgetNode3.getEnumMap().get(jKeyAt) == null || aHEWidgetNode3.getEnumMap().get(jKeyAt).get(strValueOf2) == null) {
                                q0Var = this;
                                q0Var.c(aHERuntimeContext.q(), aHEWidgetNode3, jKeyAt, obj);
                                aHEWidgetNode3 = aHEWidgetNode3;
                            } else {
                                aHEWidgetNode3.setIntAttribute(jKeyAt, aHEWidgetNode3.getEnumMap().get(jKeyAt).get(strValueOf2).intValue());
                                aHEWidgetNode3 = aHEWidgetNode3;
                            }
                        } else {
                            aHEWidgetNode3 = aHEWidgetNode3;
                            boolean z11 = obj != null;
                            if (sC != s11) {
                                if (sC != s10) {
                                    if (sC != 4) {
                                        if (sC != 8) {
                                            if (sC == 16) {
                                                if (z11) {
                                                    try {
                                                        defaultValueForIntAttr = Color.parseColor(String.valueOf(obj));
                                                    } catch (Exception unused) {
                                                        String str3 = "AHETemplateParser [" + jKeyAt + "=" + obj + "] parse Color failed, use default value.exprNode.toString()" + gVarValueAt.toString();
                                                        b5.a.q(str3);
                                                        b5.b.a(str3);
                                                        if (AHEngine.y() || m4.a.n()) {
                                                            aHERuntimeContext.f().f5156c.add(new h.a(str, "Pipeline_Stage_Parse_Widget", 71007, " color obj " + obj + "  log " + str3));
                                                        }
                                                        defaultValueForIntAttr = aHEWidgetNode3.getDefaultValueForIntAttr(jKeyAt);
                                                    }
                                                } else {
                                                    defaultValueForIntAttr = aHEWidgetNode3.getDefaultValueForIntAttr(jKeyAt);
                                                }
                                                aHEWidgetNode3.setIntAttribute(jKeyAt, defaultValueForIntAttr);
                                            } else if (sC == 32 || sC == 64) {
                                                q0Var = this;
                                                aHEWidgetNode3 = aHEWidgetNode3;
                                                q0Var.c(aHERuntimeContext.q(), aHEWidgetNode3, jKeyAt, obj);
                                                aHEWidgetNode3 = aHEWidgetNode3;
                                            } else if (sC != 128) {
                                                if (sC != 256) {
                                                    if (sC != 512) {
                                                        if (sC == 1024) {
                                                            if (obj != null) {
                                                                aHEWidgetNode3.setObjAttribute(jKeyAt, obj);
                                                            } else {
                                                                aHEWidgetNode3.setObjAttribute(jKeyAt, aHEWidgetNode3.getDefaultValueForObjectAttr(jKeyAt));
                                                            }
                                                        }
                                                    } else if (obj instanceof String) {
                                                        String strValueOf3 = String.valueOf(obj);
                                                        if (aHEWidgetNode3.getEnumMap() == null || aHEWidgetNode3.getEnumMap().get(jKeyAt) == null || aHEWidgetNode3.getEnumMap().get(jKeyAt).get(strValueOf3) == null) {
                                                            aHEWidgetNode3.setIntAttribute(jKeyAt, aHEWidgetNode3.getDefaultValueForIntAttr(jKeyAt));
                                                        } else {
                                                            aHEWidgetNode3.setIntAttribute(jKeyAt, aHEWidgetNode3.getEnumMap().get(jKeyAt).get(strValueOf3).intValue());
                                                        }
                                                    } else {
                                                        aHEWidgetNode3.setIntAttribute(jKeyAt, aHEWidgetNode3.getDefaultValueForIntAttr(jKeyAt));
                                                    }
                                                } else if (z11 && (obj instanceof JSONObject)) {
                                                    try {
                                                        aHEWidgetNode3.setMapAttribute(jKeyAt, (JSONObject) obj);
                                                    } catch (Exception unused2) {
                                                        aHERuntimeContext.f().f5156c.add(new h.a(str, "Pipeline_Stage_Parse_Widget", 71009));
                                                        Objects.toString(obj);
                                                        m(aHEWidgetNode3, jKeyAt);
                                                    }
                                                } else {
                                                    m(aHEWidgetNode3, jKeyAt);
                                                }
                                            } else if (z11 && (obj instanceof JSONArray)) {
                                                try {
                                                    aHEWidgetNode3.setListAttribute(jKeyAt, (JSONArray) obj);
                                                } catch (Exception unused3) {
                                                    aHERuntimeContext.f().f5156c.add(new h.a(str, "Pipeline_Stage_Parse_Widget", 71008));
                                                    Objects.toString(obj);
                                                    k(aHEWidgetNode3, jKeyAt);
                                                }
                                            } else {
                                                k(aHEWidgetNode3, jKeyAt);
                                            }
                                        } else if (z11 && (obj instanceof String)) {
                                            aHEWidgetNode3.setStringAttribute(jKeyAt, (String) obj);
                                        } else {
                                            aHEWidgetNode3.setStringAttribute(jKeyAt, aHEWidgetNode3.getDefaultValueForStringAttr(jKeyAt));
                                        }
                                    } else if (z11) {
                                        try {
                                            aHEWidgetNode3.setDoubleAttribute(jKeyAt, Double.parseDouble(String.valueOf(obj)));
                                        } catch (Exception unused4) {
                                            aHERuntimeContext.f().f5156c.add(new h.a(str, "Pipeline_Stage_Parse_Widget", 71006));
                                            Objects.toString(obj);
                                            i(aHEWidgetNode3, jKeyAt);
                                        }
                                    } else {
                                        i(aHEWidgetNode3, jKeyAt);
                                    }
                                } else if (z11) {
                                    try {
                                        aHEWidgetNode3.setLongAttribute(jKeyAt, Long.parseLong(String.valueOf(obj)));
                                    } catch (Exception unused5) {
                                        aHERuntimeContext.f().f5156c.add(new h.a(str, "Pipeline_Stage_Parse_Widget", 71005));
                                        Objects.toString(obj);
                                        l(aHEWidgetNode3, jKeyAt);
                                    }
                                } else {
                                    l(aHEWidgetNode3, jKeyAt);
                                }
                            } else if (z11) {
                                try {
                                    aHEWidgetNode3.setIntAttribute(jKeyAt, Integer.parseInt(String.valueOf(obj)));
                                } catch (Exception e15) {
                                    String str4 = "AHETemplateParser [" + jKeyAt + "=" + obj + "] parse Integer failed, use default value." + gVarValueAt.toString();
                                    b5.a.q(str4);
                                    b5.b.a(str4);
                                    ArrayList arrayList = aHERuntimeContext.f().f5156c;
                                    StringBuilder sbA = androidx.appcompat.view.a.a("recursiveParseWT log:", str4, " stack: ");
                                    sbA.append(n4.a.a(e15));
                                    arrayList.add(new h.a(str, "Pipeline_Stage_Parse_Widget", 71004, sbA.toString()));
                                    j(aHEWidgetNode3, jKeyAt);
                                }
                            } else {
                                j(aHEWidgetNode3, jKeyAt);
                            }
                        }
                    }
                    aHEWidgetNode3 = aHEWidgetNode3;
                    str2 = str;
                    cVar2 = cVar;
                    s10 = 2;
                    s11 = 1;
                    j10 = 5802348655878590802L;
                    i10 = 71002;
                    i11++;
                }
                aHEWidgetNode3 = aHEWidgetNode3;
                str2 = str;
                cVar2 = cVar;
                s10 = 2;
                s11 = 1;
                j10 = 5802348655878590802L;
                i10 = 71002;
                i11++;
            }
            aHEWidgetNode2 = aHEWidgetNode3;
            aHEWidgetNode2.setStatFlag(4);
        } else {
            aHEWidgetNode2 = aHEWidgetNode3;
        }
        aHEWidgetNode2.unsetStatFlag(1);
        aHEWidgetNode2.setStatFlag(2);
        if (aHEWidgetNode2 instanceof AHETemplateWidgetNode) {
            ((AHETemplateWidgetNode) aHEWidgetNode2).onProcessRemoteTemplate(0);
        }
        if (aHEWidgetNode2.getAHERuntimeContext() == null || !aHEWidgetNode2.getAHERuntimeContext().h0()) {
            aHEWidgetNode2.setStatFlag(4096);
            aHEWidgetNode2.onBeforeBindChildData();
        } else if (z10 && !aHEWidgetNode2.getStatInPrivateFlags(4096)) {
            aHEWidgetNode2.setStatFlag(4096);
            aHEWidgetNode2.onBeforeBindChildData();
        }
        int direction = aHEWidgetNode2.getDirection();
        if (b(aHEWidgetNode)) {
            for (int i12 = 0; i12 < aHEWidgetNode2.getChildrenCount(); i12++) {
                AHEWidgetNode childAt = aHEWidgetNode2.getChildAt(i12);
                childAt.getAHERuntimeContext().A0(direction);
                f(childAt, childAt.getAHERuntimeContext());
            }
        }
        aHEWidgetNode2.endParser(z10);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x020e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0222  */
    /* JADX WARN: Code duplicated, block: B:129:0x023b  */
    /* JADX WARN: Code duplicated, block: B:131:0x0246  */
    /* JADX WARN: Code duplicated, block: B:139:0x028c  */
    /* JADX WARN: Code duplicated, block: B:141:0x0290  */
    /* JADX WARN: Code duplicated, block: B:142:0x0293  */
    /* JADX WARN: Code duplicated, block: B:145:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:147:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:149:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:151:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:153:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:196:0x0387  */
    /* JADX WARN: Code duplicated, block: B:197:0x0390 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:206:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:208:0x0400  */
    /* JADX WARN: Code duplicated, block: B:212:0x040e  */
    /* JADX WARN: Code duplicated, block: B:213:0x0417 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:214:0x0419  */
    /* JADX WARN: Code duplicated, block: B:218:0x0444 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:219:0x0446  */
    /* JADX WARN: Code duplicated, block: B:223:0x0471 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:224:0x0473  */
    /* JADX WARN: Code duplicated, block: B:244:0x0535  */
    /* JADX WARN: Code duplicated, block: B:311:0x041e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:317:0x044b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:0x0392 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:334:0x0478 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void g(AHEWidgetNode aHEWidgetNode, AHERuntimeContext aHERuntimeContext, n5.j jVar, ArrayList arrayList) {
        int i10;
        Object obj;
        Object objB;
        short sC;
        int i11;
        Object obj2;
        androidx.collection.e<n5.c.a> eVar;
        boolean z10;
        String str;
        androidx.collection.e<n5.c.a> eVar2;
        int defaultValueForIntAttr;
        Object obj3;
        Object objB2;
        q0 q0Var = this;
        AHERuntimeContext aHERuntimeContext2 = aHERuntimeContext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1267863736")) {
            iSurgeon.surgeon$dispatch("-1267863736", new Object[]{q0Var, aHEWidgetNode, aHERuntimeContext2, jVar, arrayList});
            return;
        }
        long j10 = 5802348655878590802L;
        if (aHEWidgetNode.getVisibility() == 2 && aHEWidgetNode.getDataParsersExprNode() != null && aHEWidgetNode.getDataParsersExprNode().get(5802348655878590802L) == null) {
            return;
        }
        arrayList.add(aHEWidgetNode);
        boolean z11 = aHERuntimeContext2 == null || !aHERuntimeContext2.h0() ? aHEWidgetNode.getDataParsersExprNode() != null : !(aHEWidgetNode.getDataParsersExprNode() == null || !aHEWidgetNode.getStatInPrivateFlags(1) || aHEWidgetNode.getStatInPrivateFlags(2));
        aHEWidgetNode.beginParser(z11);
        String className = aHEWidgetNode.getClassName();
        androidx.collection.e<n5.c.a> eVarA = !TextUtils.isEmpty(className) ? q0Var.a(aHEWidgetNode, jVar, arrayList) : null;
        if (z11) {
            int i12 = 71002;
            String str2 = "Pipeline_Stage_Load_Binary";
            if (aHEWidgetNode.getDataParsersExprNode().get(5802348655878590802L) != null) {
                o4.g gVar = aHEWidgetNode.getDataParsersExprNode().get(5802348655878590802L);
                try {
                    com.ahe.android.preview.c.e().b(gVar, aHERuntimeContext2);
                    objB2 = gVar.b(null, aHERuntimeContext2);
                    try {
                        com.ahe.android.preview.c.e().a(gVar, aHERuntimeContext2);
                    } catch (Exception e10) {
                        e = e10;
                        if (AHEngine.y()) {
                            e.printStackTrace();
                        }
                        q.b("Pipeline", "Pipeline_Stage_Load_Binary", 71002, aHERuntimeContext2.f().f5156c);
                    }
                } catch (Exception e11) {
                    e = e11;
                    objB2 = null;
                }
                try {
                    if (objB2 instanceof String) {
                        String strValueOf = String.valueOf(objB2);
                        if (aHEWidgetNode.getEnumMap() == null || aHEWidgetNode.getEnumMap().get(5802348655878590802L) == null || aHEWidgetNode.getEnumMap().get(5802348655878590802L).get(strValueOf) == null) {
                            aHEWidgetNode.setIntAttribute(5802348655878590802L, aHEWidgetNode.getDefaultValueForIntAttr(5802348655878590802L));
                        } else {
                            aHEWidgetNode.setIntAttribute(5802348655878590802L, aHEWidgetNode.getEnumMap().get(5802348655878590802L).get(strValueOf).intValue());
                            if (aHEWidgetNode.getVisibility() == 2) {
                                return;
                            }
                        }
                    } else {
                        aHEWidgetNode.setIntAttribute(5802348655878590802L, aHEWidgetNode.getDefaultValueForIntAttr(5802348655878590802L));
                    }
                } catch (Exception e12) {
                    if (AHEngine.y()) {
                        e12.printStackTrace();
                    }
                    q.b("Pipeline", "Pipeline_Stage_Load_Binary", 71003, aHERuntimeContext2.f().f5156c);
                }
            }
            long j11 = 5734714567980878496L;
            if (aHEWidgetNode.getDataParsersExprNode().get(5734714567980878496L) != null) {
                o4.g gVar2 = aHEWidgetNode.getDataParsersExprNode().get(5734714567980878496L);
                try {
                    com.ahe.android.preview.c.e().b(gVar2, aHERuntimeContext2);
                    Object objB3 = gVar2.b(null, aHERuntimeContext2);
                    try {
                        com.ahe.android.preview.c.e().a(gVar2, aHERuntimeContext2);
                        obj3 = objB3;
                    } catch (Exception e13) {
                        e = e13;
                        obj3 = objB3;
                        if (AHEngine.y()) {
                            e.printStackTrace();
                        }
                        q.b("Pipeline", "Pipeline_Stage_Load_Binary", 71002, aHERuntimeContext2.f().f5156c);
                    }
                } catch (Exception e14) {
                    e = e14;
                    obj3 = null;
                }
                try {
                    if (obj3 instanceof String) {
                        aHEWidgetNode.setStringAttribute(5734714567980878496L, String.valueOf(obj3));
                    }
                } catch (Exception e15) {
                    if (AHEngine.y()) {
                        e15.printStackTrace();
                    }
                    q.b("Pipeline", "Pipeline_Stage_Load_Binary", 71003, aHERuntimeContext2.f().f5156c);
                }
            }
            String className2 = aHEWidgetNode.getClassName();
            if (!TextUtils.isEmpty(className2)) {
                eVarA = q0Var.a(aHEWidgetNode, jVar, arrayList);
            }
            int i13 = 0;
            while (i13 < aHEWidgetNode.getDataParsersExprNode().size()) {
                long j12 = j10;
                long jKeyAt = aHEWidgetNode.getDataParsersExprNode().keyAt(i13);
                if (eVarA != null) {
                    eVarA.remove(jKeyAt);
                }
                if (jKeyAt == j12 || jKeyAt == j11) {
                    eVar2 = eVarA;
                    i11 = i13;
                    str = str2;
                } else {
                    o4.g gVarValueAt = aHEWidgetNode.getDataParsersExprNode().valueAt(i13);
                    try {
                        com.ahe.android.preview.c.e().b(gVarValueAt, aHERuntimeContext2);
                        obj = null;
                        try {
                            objB = gVarValueAt.b(null, aHERuntimeContext2);
                            try {
                                com.ahe.android.preview.c.e().a(gVarValueAt, aHERuntimeContext2);
                            } catch (Exception e16) {
                                e = e16;
                                if (AHEngine.y()) {
                                    e.printStackTrace();
                                }
                                q.b("Pipeline", str2, i12, aHERuntimeContext2.f().f5156c);
                            }
                        } catch (Exception e17) {
                            e = e17;
                            objB = obj;
                            if (AHEngine.y()) {
                                e.printStackTrace();
                            }
                            q.b("Pipeline", str2, i12, aHERuntimeContext2.f().f5156c);
                            sC = gVarValueAt.c();
                            if (sC == 96) {
                                eVar = eVarA;
                                i11 = i13;
                                q0Var.c(aHERuntimeContext2.q(), aHEWidgetNode, jKeyAt, objB);
                            } else {
                                i11 = i13;
                                obj2 = objB;
                                eVar = eVarA;
                                if (sC == 608) {
                                    String strValueOf2 = String.valueOf(obj2);
                                    if (aHEWidgetNode.getEnumMap() != null) {
                                    }
                                    q0Var = this;
                                    q0Var.c(aHERuntimeContext2.q(), aHEWidgetNode, jKeyAt, obj2);
                                    str = str2;
                                    eVar2 = eVar;
                                } else {
                                    q0Var = this;
                                    if (obj2 != null) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    str = str2;
                                    eVar2 = eVar;
                                    if (sC != 1) {
                                        if (sC != 2) {
                                            if (sC != 4) {
                                                if (sC != 8) {
                                                    if (sC != 16) {
                                                        if (z10) {
                                                            try {
                                                                defaultValueForIntAttr = Color.parseColor(String.valueOf(obj2));
                                                            } catch (Exception unused) {
                                                                String str3 = "AHETemplateParser [" + jKeyAt + "=" + obj2 + "] parse Color failed, use default value.exprNode.toString()" + gVarValueAt.toString();
                                                                b5.a.q(str3);
                                                                b5.b.a(str3);
                                                                if (AHEngine.y() || m4.a.n()) {
                                                                    aHERuntimeContext.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Parse_Widget", 71007, " color obj " + obj2 + "  log " + str3));
                                                                }
                                                                defaultValueForIntAttr = aHEWidgetNode.getDefaultValueForIntAttr(jKeyAt);
                                                            }
                                                        } else {
                                                            defaultValueForIntAttr = aHEWidgetNode.getDefaultValueForIntAttr(jKeyAt);
                                                        }
                                                        aHEWidgetNode.setIntAttribute(jKeyAt, defaultValueForIntAttr);
                                                    } else if (sC != 32) {
                                                        q0Var.c(aHERuntimeContext.q(), aHEWidgetNode, jKeyAt, obj2);
                                                    } else {
                                                        q0Var.c(aHERuntimeContext.q(), aHEWidgetNode, jKeyAt, obj2);
                                                    }
                                                } else if (z10) {
                                                    aHEWidgetNode.setStringAttribute(jKeyAt, aHEWidgetNode.getDefaultValueForStringAttr(jKeyAt));
                                                } else {
                                                    aHEWidgetNode.setStringAttribute(jKeyAt, aHEWidgetNode.getDefaultValueForStringAttr(jKeyAt));
                                                }
                                            } else if (z10) {
                                                try {
                                                    aHEWidgetNode.setDoubleAttribute(jKeyAt, Double.parseDouble(String.valueOf(obj2)));
                                                } catch (Exception unused2) {
                                                    aHERuntimeContext.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Parse_Widget", 71006));
                                                    Objects.toString(obj2);
                                                    q0Var.i(aHEWidgetNode, jKeyAt);
                                                }
                                            } else {
                                                q0Var.i(aHEWidgetNode, jKeyAt);
                                            }
                                        } else if (z10) {
                                            try {
                                                aHEWidgetNode.setLongAttribute(jKeyAt, Long.parseLong(String.valueOf(obj2)));
                                            } catch (Exception unused3) {
                                                aHERuntimeContext.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Parse_Widget", 71005));
                                                Objects.toString(obj2);
                                                q0Var.l(aHEWidgetNode, jKeyAt);
                                            }
                                        } else {
                                            q0Var.l(aHEWidgetNode, jKeyAt);
                                        }
                                    } else if (z10) {
                                        try {
                                            aHEWidgetNode.setIntAttribute(jKeyAt, Integer.parseInt(String.valueOf(obj2)));
                                        } catch (Exception e18) {
                                            String str4 = "AHETemplateParser [" + jKeyAt + "=" + obj2 + "] parse Integer failed, use default value." + gVarValueAt.toString();
                                            b5.a.q(str4);
                                            b5.b.a(str4);
                                            ArrayList arrayList2 = aHERuntimeContext.f().f5156c;
                                            StringBuilder sbA = androidx.appcompat.view.a.a("recursiveParseWT log:", str4, " stack: ");
                                            sbA.append(n4.a.a(e18));
                                            arrayList2.add(new h.a("Pipeline", "Pipeline_Stage_Parse_Widget", 71004, sbA.toString()));
                                            q0Var.j(aHEWidgetNode, jKeyAt);
                                        }
                                    } else {
                                        q0Var.j(aHEWidgetNode, jKeyAt);
                                    }
                                }
                                i13 = i11 + 1;
                                aHERuntimeContext2 = aHERuntimeContext;
                                j10 = j12;
                                str2 = str;
                                eVarA = eVar2;
                                i12 = 71002;
                                j11 = 5734714567980878496L;
                            }
                            q0Var = this;
                            str = str2;
                            eVar2 = eVar;
                            i13 = i11 + 1;
                            aHERuntimeContext2 = aHERuntimeContext;
                            j10 = j12;
                            str2 = str;
                            eVarA = eVar2;
                            i12 = 71002;
                            j11 = 5734714567980878496L;
                        }
                    } catch (Exception e19) {
                        e = e19;
                        obj = null;
                    }
                    sC = gVarValueAt.c();
                    if (sC == 96) {
                        eVar = eVarA;
                        i11 = i13;
                        q0Var.c(aHERuntimeContext2.q(), aHEWidgetNode, jKeyAt, objB);
                    } else {
                        i11 = i13;
                        obj2 = objB;
                        eVar = eVarA;
                        if (sC == 608) {
                            String strValueOf3 = String.valueOf(obj2);
                            if (aHEWidgetNode.getEnumMap() != null || aHEWidgetNode.getEnumMap().get(jKeyAt) == null || aHEWidgetNode.getEnumMap().get(jKeyAt).get(strValueOf3) == null) {
                                q0Var = this;
                                q0Var.c(aHERuntimeContext2.q(), aHEWidgetNode, jKeyAt, obj2);
                            } else {
                                aHEWidgetNode.setIntAttribute(jKeyAt, aHEWidgetNode.getEnumMap().get(jKeyAt).get(strValueOf3).intValue());
                            }
                            str = str2;
                            eVar2 = eVar;
                        } else {
                            q0Var = this;
                            if (obj2 != null) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            str = str2;
                            eVar2 = eVar;
                            if (sC != 1) {
                                if (sC != 2) {
                                    if (sC != 4) {
                                        if (sC != 8) {
                                            if (sC != 16) {
                                                if (z10) {
                                                    defaultValueForIntAttr = Color.parseColor(String.valueOf(obj2));
                                                } else {
                                                    defaultValueForIntAttr = aHEWidgetNode.getDefaultValueForIntAttr(jKeyAt);
                                                }
                                                aHEWidgetNode.setIntAttribute(jKeyAt, defaultValueForIntAttr);
                                            } else if (sC != 32 || sC == 64) {
                                                q0Var.c(aHERuntimeContext.q(), aHEWidgetNode, jKeyAt, obj2);
                                            } else if (sC != 128) {
                                                if (sC != 256) {
                                                    if (sC != 512) {
                                                        if (sC == 1024) {
                                                            if (obj2 != null) {
                                                                aHEWidgetNode.setObjAttribute(jKeyAt, obj2);
                                                            } else {
                                                                aHEWidgetNode.setObjAttribute(jKeyAt, aHEWidgetNode.getDefaultValueForObjectAttr(jKeyAt));
                                                            }
                                                        }
                                                    } else if (obj2 instanceof String) {
                                                        String strValueOf4 = String.valueOf(obj2);
                                                        if (aHEWidgetNode.getEnumMap() == null || aHEWidgetNode.getEnumMap().get(jKeyAt) == null || aHEWidgetNode.getEnumMap().get(jKeyAt).get(strValueOf4) == null) {
                                                            aHEWidgetNode.setIntAttribute(jKeyAt, aHEWidgetNode.getDefaultValueForIntAttr(jKeyAt));
                                                        } else {
                                                            aHEWidgetNode.setIntAttribute(jKeyAt, aHEWidgetNode.getEnumMap().get(jKeyAt).get(strValueOf4).intValue());
                                                        }
                                                    } else {
                                                        aHEWidgetNode.setIntAttribute(jKeyAt, aHEWidgetNode.getDefaultValueForIntAttr(jKeyAt));
                                                    }
                                                } else if (z10 && (obj2 instanceof JSONObject)) {
                                                    try {
                                                        aHEWidgetNode.setMapAttribute(jKeyAt, (JSONObject) obj2);
                                                    } catch (Exception unused4) {
                                                        aHERuntimeContext.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Parse_Widget", 71009));
                                                        Objects.toString(obj2);
                                                        q0Var.m(aHEWidgetNode, jKeyAt);
                                                    }
                                                } else {
                                                    q0Var.m(aHEWidgetNode, jKeyAt);
                                                }
                                            } else if (z10 && (obj2 instanceof JSONArray)) {
                                                try {
                                                    aHEWidgetNode.setListAttribute(jKeyAt, (JSONArray) obj2);
                                                } catch (Exception unused5) {
                                                    aHERuntimeContext.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Parse_Widget", 71008));
                                                    Objects.toString(obj2);
                                                    q0Var.k(aHEWidgetNode, jKeyAt);
                                                }
                                            } else {
                                                q0Var.k(aHEWidgetNode, jKeyAt);
                                            }
                                        } else if (z10 || !(obj2 instanceof String)) {
                                            aHEWidgetNode.setStringAttribute(jKeyAt, aHEWidgetNode.getDefaultValueForStringAttr(jKeyAt));
                                        } else {
                                            aHEWidgetNode.setStringAttribute(jKeyAt, (String) obj2);
                                        }
                                    } else if (z10) {
                                        q0Var.i(aHEWidgetNode, jKeyAt);
                                    } else {
                                        aHEWidgetNode.setDoubleAttribute(jKeyAt, Double.parseDouble(String.valueOf(obj2)));
                                    }
                                } else if (z10) {
                                    q0Var.l(aHEWidgetNode, jKeyAt);
                                } else {
                                    aHEWidgetNode.setLongAttribute(jKeyAt, Long.parseLong(String.valueOf(obj2)));
                                }
                            } else if (z10) {
                                q0Var.j(aHEWidgetNode, jKeyAt);
                            } else {
                                aHEWidgetNode.setIntAttribute(jKeyAt, Integer.parseInt(String.valueOf(obj2)));
                            }
                        }
                    }
                    q0Var = this;
                    str = str2;
                    eVar2 = eVar;
                }
                i13 = i11 + 1;
                aHERuntimeContext2 = aHERuntimeContext;
                j10 = j12;
                str2 = str;
                eVarA = eVar2;
                i12 = 71002;
                j11 = 5734714567980878496L;
            }
            aHEWidgetNode.setStatFlag(4);
            className = className2;
        }
        if (!TextUtils.isEmpty(className)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1348868261")) {
                iSurgeon2.surgeon$dispatch("1348868261", new Object[]{q0Var, eVarA, aHEWidgetNode});
            } else if (eVarA != null) {
                int size = eVarA.size();
                int i14 = 0;
                while (i14 < size) {
                    long jKeyAt2 = eVarA.keyAt(i14);
                    if (aHEWidgetNode.getNodeCSSConstPropertiesID() == null || !aHEWidgetNode.getNodeCSSConstPropertiesID().contains(Long.valueOf(jKeyAt2))) {
                        n5.c.a aVarValueAt = eVarA.valueAt(i14);
                        short sA = aVarValueAt.a();
                        Object objB4 = aVarValueAt.b();
                        if (objB4 == null) {
                            i10 = 1;
                        } else {
                            if (sA != 1) {
                                if (sA == 2) {
                                    aHEWidgetNode.setLongAttribute(jKeyAt2, ((Long) objB4).longValue());
                                } else if (sA == 4) {
                                    aHEWidgetNode.setDoubleAttribute(jKeyAt2, ((Double) objB4).doubleValue());
                                } else if (sA == 8) {
                                    aHEWidgetNode.setStringAttribute(jKeyAt2, (String) objB4);
                                } else if (sA != 16 && sA != 32 && sA != 64) {
                                    if (sA == 256) {
                                        try {
                                            q0Var.h(aHEWidgetNode, jKeyAt2, objB4);
                                        } catch (Throwable unused6) {
                                        }
                                    } else if (sA == 512 || sA == 2048) {
                                    }
                                }
                                i10 = 1;
                            }
                            aHEWidgetNode.setIntAttribute(jKeyAt2, ((Integer) objB4).intValue());
                            i10 = 1;
                        }
                    } else {
                        i10 = 1;
                    }
                    i14 += i10;
                }
            }
        }
        if (aHEWidgetNode.getVisibility() == 2) {
            if (arrayList.isEmpty()) {
                return;
            }
            arrayList.remove(arrayList.size() - 1);
            return;
        }
        aHEWidgetNode.unsetStatFlag(1);
        aHEWidgetNode.setStatFlag(2);
        if (aHEWidgetNode instanceof AHETemplateWidgetNode) {
            ((AHETemplateWidgetNode) aHEWidgetNode).onProcessRemoteTemplate(0);
        }
        if (aHEWidgetNode.getAHERuntimeContext() == null || !aHEWidgetNode.getAHERuntimeContext().h0()) {
            aHEWidgetNode.setStatFlag(4096);
            aHEWidgetNode.onBeforeBindChildData();
        } else if (z11 && !aHEWidgetNode.getStatInPrivateFlags(4096)) {
            aHEWidgetNode.setStatFlag(4096);
            aHEWidgetNode.onBeforeBindChildData();
        }
        int direction = aHEWidgetNode.getDirection();
        if (b(aHEWidgetNode)) {
            for (int i15 = 0; i15 < aHEWidgetNode.getChildrenCount(); i15++) {
                AHEWidgetNode childAt = aHEWidgetNode.getChildAt(i15);
                childAt.getAHERuntimeContext().A0(direction);
                q0Var.g(childAt, childAt.getAHERuntimeContext(), jVar, arrayList);
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.remove(arrayList.size() - 1);
        }
        aHEWidgetNode.endParser(z11);
    }

    public final void h(AHEWidgetNode aHEWidgetNode, long j10, Object obj) {
        n5.f fVar;
        n5.f fVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "12279946")) {
            iSurgeon.surgeon$dispatch("12279946", new Object[]{this, aHEWidgetNode, Long.valueOf(j10), obj});
            return;
        }
        if (j10 == 1220053796130205994L) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1713539550")) {
                fVar2 = (n5.f) iSurgeon2.surgeon$dispatch("1713539550", new Object[]{this});
            } else {
                if (this.f5309a == null) {
                    this.f5309a = new n5.a();
                }
                fVar2 = this.f5309a;
            }
            Object objA = fVar2.a(obj);
            if (objA != null) {
                aHEWidgetNode.setObjAttribute(j10, objA);
                return;
            }
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-334855749")) {
            fVar = (n5.f) iSurgeon3.surgeon$dispatch("-334855749", new Object[]{this});
        } else {
            if (this.f5310b == null) {
                this.f5310b = new n5.g();
            }
            fVar = this.f5310b;
        }
        Object objA2 = fVar.a(obj);
        if (objA2 != null) {
            aHEWidgetNode.setMapAttribute(j10, (JSONObject) objA2);
        }
    }

    public final void i(AHEWidgetNode aHEWidgetNode, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "91826418")) {
            iSurgeon.surgeon$dispatch("91826418", new Object[]{this, aHEWidgetNode, Long.valueOf(j10)});
        } else {
            aHEWidgetNode.setDoubleAttribute(j10, aHEWidgetNode.getDefaultValueForDoubleAttr(j10));
        }
    }

    public final void j(AHEWidgetNode aHEWidgetNode, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1151745405")) {
            iSurgeon.surgeon$dispatch("-1151745405", new Object[]{this, aHEWidgetNode, Long.valueOf(j10)});
        } else {
            aHEWidgetNode.setIntAttribute(j10, aHEWidgetNode.getDefaultValueForIntAttr(j10));
        }
    }

    public final void k(AHEWidgetNode aHEWidgetNode, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1626215937")) {
            iSurgeon.surgeon$dispatch("-1626215937", new Object[]{this, aHEWidgetNode, Long.valueOf(j10)});
        } else {
            aHEWidgetNode.setListAttribute(j10, aHEWidgetNode.getDefaultValueForListAttr(j10));
        }
    }

    public final void l(AHEWidgetNode aHEWidgetNode, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "268570717")) {
            iSurgeon.surgeon$dispatch("268570717", new Object[]{this, aHEWidgetNode, Long.valueOf(j10)});
        } else {
            aHEWidgetNode.setLongAttribute(j10, aHEWidgetNode.getDefaultValueForLongAttr(j10));
        }
    }

    public final void m(AHEWidgetNode aHEWidgetNode, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "571899937")) {
            iSurgeon.surgeon$dispatch("571899937", new Object[]{this, aHEWidgetNode, Long.valueOf(j10)});
        } else {
            aHEWidgetNode.setMapAttribute(j10, aHEWidgetNode.getDefaultValueForMapAttr(j10));
        }
    }
}
