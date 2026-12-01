package com.ahe.android.hybridengine;

import android.content.Context;
import android.graphics.Color;
import com.ahe.android.hybridengine.widget.AHETemplateWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class s0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-104588108")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-104588108", new Object[]{aHEWidgetNode})).booleanValue();
        }
        if (aHEWidgetNode.getVisibility() == 2 && aHEWidgetNode.getDataParsersExprNode() != null && aHEWidgetNode.getDataParsersExprNode().get(5802348655878590802L) == null) {
            return true;
        }
        if (aHEWidgetNode.getDataParsersExprNode() == null) {
            return false;
        }
        if (!aHEWidgetNode.getStatInPrivateFlags(2048)) {
            if (aHEWidgetNode.getDataParsersExprNode().get(5802348655878590802L) != null) {
                o4.g gVar = aHEWidgetNode.getDataParsersExprNode().get(5802348655878590802L);
                Object objB = null;
                try {
                    AHERuntimeContext aHERuntimeContext = aHEWidgetNode.getAHERuntimeContext();
                    com.ahe.android.preview.c.e().b(gVar, aHERuntimeContext);
                    objB = gVar.b(null, aHERuntimeContext);
                    com.ahe.android.preview.c.e().a(gVar, aHERuntimeContext);
                } catch (Exception e10) {
                    if (AHEngine.y()) {
                        e10.printStackTrace();
                    }
                    q.b("Pipeline", "Pipeline_Stage_Load_Binary", 71002, aHEWidgetNode.getAHERuntimeContext().f().f5156c);
                }
                try {
                    if (objB instanceof String) {
                        String strValueOf = String.valueOf(objB);
                        if (aHEWidgetNode.getEnumMap() == null || aHEWidgetNode.getEnumMap().get(5802348655878590802L) == null || aHEWidgetNode.getEnumMap().get(5802348655878590802L).get(strValueOf) == null) {
                            aHEWidgetNode.setIntAttribute(5802348655878590802L, aHEWidgetNode.getDefaultValueForIntAttr(5802348655878590802L));
                        } else {
                            aHEWidgetNode.setIntAttribute(5802348655878590802L, aHEWidgetNode.getEnumMap().get(5802348655878590802L).get(strValueOf).intValue());
                        }
                    } else {
                        aHEWidgetNode.setIntAttribute(5802348655878590802L, aHEWidgetNode.getDefaultValueForIntAttr(5802348655878590802L));
                    }
                } catch (Exception e11) {
                    if (AHEngine.y()) {
                        e11.printStackTrace();
                    }
                    q.b("Pipeline", "Pipeline_Stage_Load_Binary", 71003, aHEWidgetNode.getAHERuntimeContext().f().f5156c);
                }
            }
            aHEWidgetNode.setStatFlag(2048);
        }
        return aHEWidgetNode.getVisibility() == 2;
    }

    public final void b(AHEWidgetNode aHEWidgetNode) {
        int defaultValueForIntAttr;
        char c10 = 0;
        short s10 = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-420969669")) {
            iSurgeon.surgeon$dispatch("-420969669", new Object[]{this, aHEWidgetNode});
            return;
        }
        if (aHEWidgetNode.getDataParsersExprNode() == null) {
            return;
        }
        AHERuntimeContext aHERuntimeContext = aHEWidgetNode.getAHERuntimeContext();
        int i10 = 0;
        while (i10 < aHEWidgetNode.getDataParsersExprNode().size()) {
            long jKeyAt = aHEWidgetNode.getDataParsersExprNode().keyAt(i10);
            if (jKeyAt != 5802348655878590802L) {
                o4.g gVarValueAt = aHEWidgetNode.getDataParsersExprNode().valueAt(i10);
                Object objB = null;
                try {
                    com.ahe.android.preview.c.e().b(gVarValueAt, aHERuntimeContext);
                    objB = gVarValueAt.b(null, aHERuntimeContext);
                    com.ahe.android.preview.c.e().a(gVarValueAt, aHERuntimeContext);
                } catch (Exception e10) {
                    if (AHEngine.y()) {
                        e10.printStackTrace();
                    }
                    q.b("Pipeline", "Pipeline_Stage_Load_Binary", 71002, aHERuntimeContext.f().f5156c);
                }
                Object obj = objB;
                short sC = gVarValueAt.c();
                if (sC == 96) {
                    d(aHERuntimeContext.q(), aHEWidgetNode, jKeyAt, obj);
                } else if (sC == 608) {
                    String strValueOf = String.valueOf(obj);
                    if (aHEWidgetNode.getEnumMap() == null || aHEWidgetNode.getEnumMap().get(jKeyAt) == null || aHEWidgetNode.getEnumMap().get(jKeyAt).get(strValueOf) == null) {
                        d(aHERuntimeContext.q(), aHEWidgetNode, jKeyAt, obj);
                    } else {
                        aHEWidgetNode.setIntAttribute(jKeyAt, aHEWidgetNode.getEnumMap().get(jKeyAt).get(strValueOf).intValue());
                    }
                } else {
                    boolean z10 = obj != null;
                    if (sC != 1) {
                        if (sC != s10) {
                            if (sC != 4) {
                                if (sC != 8) {
                                    if (sC == 16) {
                                        if (z10) {
                                            try {
                                                defaultValueForIntAttr = Color.parseColor(String.valueOf(obj));
                                            } catch (Exception unused) {
                                                if (AHEngine.y() || m4.a.n()) {
                                                    q.b("Pipeline", "Pipeline_Stage_Parse_Widget", 71007, aHERuntimeContext.f().f5156c);
                                                }
                                                Objects.toString(obj);
                                                defaultValueForIntAttr = aHEWidgetNode.getDefaultValueForIntAttr(jKeyAt);
                                            }
                                        } else {
                                            defaultValueForIntAttr = aHEWidgetNode.getDefaultValueForIntAttr(jKeyAt);
                                        }
                                        aHEWidgetNode.setIntAttribute(jKeyAt, defaultValueForIntAttr);
                                    } else if (sC == 32 || sC == 64) {
                                        d(aHERuntimeContext.q(), aHEWidgetNode, jKeyAt, obj);
                                    } else if (sC != 128) {
                                        if (sC != 256) {
                                            if (sC != 512) {
                                                if (sC == 1024) {
                                                    if (obj != null) {
                                                        aHEWidgetNode.setObjAttribute(jKeyAt, obj);
                                                    } else {
                                                        aHEWidgetNode.setObjAttribute(jKeyAt, aHEWidgetNode.getDefaultValueForObjectAttr(jKeyAt));
                                                    }
                                                }
                                            } else if (obj instanceof String) {
                                                String strValueOf2 = String.valueOf(obj);
                                                if (aHEWidgetNode.getEnumMap() == null || aHEWidgetNode.getEnumMap().get(jKeyAt) == null || aHEWidgetNode.getEnumMap().get(jKeyAt).get(strValueOf2) == null) {
                                                    aHEWidgetNode.setIntAttribute(jKeyAt, aHEWidgetNode.getDefaultValueForIntAttr(jKeyAt));
                                                } else {
                                                    aHEWidgetNode.setIntAttribute(jKeyAt, aHEWidgetNode.getEnumMap().get(jKeyAt).get(strValueOf2).intValue());
                                                }
                                            } else {
                                                aHEWidgetNode.setIntAttribute(jKeyAt, aHEWidgetNode.getDefaultValueForIntAttr(jKeyAt));
                                            }
                                        } else if (z10 && (obj instanceof JSONObject)) {
                                            try {
                                                aHEWidgetNode.setMapAttribute(jKeyAt, (JSONObject) obj);
                                            } catch (Exception unused2) {
                                                aHERuntimeContext.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Parse_Widget", 71009));
                                                Objects.toString(obj);
                                                ISurgeon iSurgeon2 = $surgeonFlag;
                                                if (InstrumentAPI.support(iSurgeon2, "1125962637")) {
                                                    Long lValueOf = Long.valueOf(jKeyAt);
                                                    Object[] objArr = new Object[3];
                                                    objArr[c10] = this;
                                                    objArr[1] = aHEWidgetNode;
                                                    objArr[s10] = lValueOf;
                                                    iSurgeon2.surgeon$dispatch("1125962637", objArr);
                                                } else {
                                                    aHEWidgetNode.setMapAttribute(jKeyAt, aHEWidgetNode.getDefaultValueForMapAttr(jKeyAt));
                                                }
                                            }
                                        } else {
                                            ISurgeon iSurgeon3 = $surgeonFlag;
                                            if (InstrumentAPI.support(iSurgeon3, "1125962637")) {
                                                Long lValueOf2 = Long.valueOf(jKeyAt);
                                                Object[] objArr2 = new Object[3];
                                                objArr2[c10] = this;
                                                objArr2[1] = aHEWidgetNode;
                                                objArr2[s10] = lValueOf2;
                                                iSurgeon3.surgeon$dispatch("1125962637", objArr2);
                                            } else {
                                                aHEWidgetNode.setMapAttribute(jKeyAt, aHEWidgetNode.getDefaultValueForMapAttr(jKeyAt));
                                            }
                                        }
                                    } else if (z10 && (obj instanceof JSONArray)) {
                                        try {
                                            aHEWidgetNode.setListAttribute(jKeyAt, (JSONArray) obj);
                                        } catch (Exception unused3) {
                                            aHERuntimeContext.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Parse_Widget", 71008));
                                            Objects.toString(obj);
                                            ISurgeon iSurgeon4 = $surgeonFlag;
                                            if (InstrumentAPI.support(iSurgeon4, "-1630141421")) {
                                                Long lValueOf3 = Long.valueOf(jKeyAt);
                                                Object[] objArr3 = new Object[3];
                                                objArr3[c10] = this;
                                                objArr3[1] = aHEWidgetNode;
                                                objArr3[s10] = lValueOf3;
                                                iSurgeon4.surgeon$dispatch("-1630141421", objArr3);
                                            } else {
                                                aHEWidgetNode.setListAttribute(jKeyAt, aHEWidgetNode.getDefaultValueForListAttr(jKeyAt));
                                            }
                                        }
                                    } else {
                                        ISurgeon iSurgeon5 = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon5, "-1630141421")) {
                                            Long lValueOf4 = Long.valueOf(jKeyAt);
                                            Object[] objArr4 = new Object[3];
                                            objArr4[c10] = this;
                                            objArr4[1] = aHEWidgetNode;
                                            objArr4[s10] = lValueOf4;
                                            iSurgeon5.surgeon$dispatch("-1630141421", objArr4);
                                        } else {
                                            aHEWidgetNode.setListAttribute(jKeyAt, aHEWidgetNode.getDefaultValueForListAttr(jKeyAt));
                                        }
                                    }
                                } else if (z10 && (obj instanceof String)) {
                                    aHEWidgetNode.setStringAttribute(jKeyAt, (String) obj);
                                } else {
                                    aHEWidgetNode.setStringAttribute(jKeyAt, aHEWidgetNode.getDefaultValueForStringAttr(jKeyAt));
                                }
                            } else if (z10) {
                                try {
                                    aHEWidgetNode.setDoubleAttribute(jKeyAt, Double.parseDouble(String.valueOf(obj)));
                                } catch (Exception unused4) {
                                    aHERuntimeContext.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Parse_Widget", 71006));
                                    Objects.toString(obj);
                                    ISurgeon iSurgeon6 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon6, "614403590")) {
                                        Long lValueOf5 = Long.valueOf(jKeyAt);
                                        Object[] objArr5 = new Object[3];
                                        objArr5[c10] = this;
                                        objArr5[1] = aHEWidgetNode;
                                        objArr5[s10] = lValueOf5;
                                        iSurgeon6.surgeon$dispatch("614403590", objArr5);
                                    } else {
                                        aHEWidgetNode.setDoubleAttribute(jKeyAt, aHEWidgetNode.getDefaultValueForDoubleAttr(jKeyAt));
                                    }
                                }
                            } else {
                                ISurgeon iSurgeon7 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon7, "614403590")) {
                                    Long lValueOf6 = Long.valueOf(jKeyAt);
                                    Object[] objArr6 = new Object[3];
                                    objArr6[c10] = this;
                                    objArr6[1] = aHEWidgetNode;
                                    objArr6[s10] = lValueOf6;
                                    iSurgeon7.surgeon$dispatch("614403590", objArr6);
                                } else {
                                    aHEWidgetNode.setDoubleAttribute(jKeyAt, aHEWidgetNode.getDefaultValueForDoubleAttr(jKeyAt));
                                }
                            }
                        } else if (z10) {
                            try {
                                aHEWidgetNode.setLongAttribute(jKeyAt, Long.parseLong(String.valueOf(obj)));
                            } catch (Exception unused5) {
                                aHERuntimeContext.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Parse_Widget", 71005));
                                Objects.toString(obj);
                                ISurgeon iSurgeon8 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon8, "264645233")) {
                                    Long lValueOf7 = Long.valueOf(jKeyAt);
                                    Object[] objArr7 = new Object[3];
                                    objArr7[c10] = this;
                                    objArr7[1] = aHEWidgetNode;
                                    objArr7[s10] = lValueOf7;
                                    iSurgeon8.surgeon$dispatch("264645233", objArr7);
                                } else {
                                    aHEWidgetNode.setLongAttribute(jKeyAt, aHEWidgetNode.getDefaultValueForLongAttr(jKeyAt));
                                }
                            }
                        } else {
                            ISurgeon iSurgeon9 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon9, "264645233")) {
                                Long lValueOf8 = Long.valueOf(jKeyAt);
                                Object[] objArr8 = new Object[3];
                                objArr8[c10] = this;
                                objArr8[1] = aHEWidgetNode;
                                objArr8[s10] = lValueOf8;
                                iSurgeon9.surgeon$dispatch("264645233", objArr8);
                            } else {
                                aHEWidgetNode.setLongAttribute(jKeyAt, aHEWidgetNode.getDefaultValueForLongAttr(jKeyAt));
                            }
                        }
                    } else if (z10) {
                        try {
                            aHEWidgetNode.setIntAttribute(jKeyAt, Integer.parseInt(String.valueOf(obj)));
                        } catch (Exception e11) {
                            aHERuntimeContext.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Parse_Widget", 71004, "parseAttrsInWidgetNode" + n4.a.a(e11)));
                            Objects.toString(obj);
                            ISurgeon iSurgeon10 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon10, "-2131722257")) {
                                iSurgeon10.surgeon$dispatch("-2131722257", new Object[]{this, aHEWidgetNode, Long.valueOf(jKeyAt)});
                            } else {
                                aHEWidgetNode.setIntAttribute(jKeyAt, aHEWidgetNode.getDefaultValueForIntAttr(jKeyAt));
                            }
                        }
                    } else {
                        ISurgeon iSurgeon11 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon11, "-2131722257")) {
                            Long lValueOf9 = Long.valueOf(jKeyAt);
                            Object[] objArr9 = new Object[3];
                            objArr9[c10] = this;
                            objArr9[1] = aHEWidgetNode;
                            objArr9[s10] = lValueOf9;
                            iSurgeon11.surgeon$dispatch("-2131722257", objArr9);
                        } else {
                            aHEWidgetNode.setIntAttribute(jKeyAt, aHEWidgetNode.getDefaultValueForIntAttr(jKeyAt));
                        }
                    }
                }
            }
            i10++;
            c10 = 0;
            s10 = 2;
        }
    }

    public final void c(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-461844199")) {
            iSurgeon.surgeon$dispatch("-461844199", new Object[]{this, aHEWidgetNode});
        } else if (!aHEWidgetNode.getStatInPrivateFlags(2) || aHEWidgetNode.getStatInPrivateFlags(1)) {
            b(aHEWidgetNode);
            aHEWidgetNode.setStatFlag(2);
        }
    }

    public final void d(Context context, AHEWidgetNode aHEWidgetNode, long j10, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "118152426")) {
            iSurgeon.surgeon$dispatch("118152426", new Object[]{this, context, aHEWidgetNode, Long.valueOf(j10), obj});
        } else {
            aHEWidgetNode.setIntAttribute(j10, o6.d.i(context, aHEWidgetNode.getDefaultValueForIntAttr(j10), String.valueOf(obj)));
        }
    }

    public final void e(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-745699369")) {
            return;
        }
        try {
            g(aHEWidgetNode);
        } catch (Exception e10) {
            if (AHEngine.y()) {
                e10.printStackTrace();
            }
            if (aHEWidgetNode == null || aHEWidgetNode.getAHERuntimeContext() == null) {
                return;
            }
            q.b("Pipeline", "Pipeline_Stage_Load_Binary", 710010, aHEWidgetNode.getAHERuntimeContext().f().f5156c);
        }
    }

    public final void f(AHETemplateWidgetNode aHETemplateWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1148824285")) {
            iSurgeon.surgeon$dispatch("1148824285", new Object[]{this, aHETemplateWidgetNode, Boolean.TRUE});
        } else {
            if (aHETemplateWidgetNode == null || a(aHETemplateWidgetNode)) {
                return;
            }
            c(aHETemplateWidgetNode);
            h(aHETemplateWidgetNode);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0040  */
    public final void g(AHEWidgetNode aHEWidgetNode) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "682333119")) {
            iSurgeon.surgeon$dispatch("682333119", new Object[]{this, aHEWidgetNode});
            return;
        }
        aHEWidgetNode.beginParser(true);
        aHEWidgetNode.unsetStatFlag(1024);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1679376958")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1679376958", new Object[]{this, aHEWidgetNode})).booleanValue();
        } else if (a(aHEWidgetNode)) {
            zBooleanValue = false;
        } else {
            if (aHEWidgetNode.getStatInPrivateFlags(1024)) {
                if (aHEWidgetNode.getLayoutWidth() == 0 || aHEWidgetNode.getLayoutHeight() == 0) {
                    b(aHEWidgetNode);
                    aHEWidgetNode.setStatFlag(2);
                }
                if (aHEWidgetNode.getLayoutWidth() != -2 && aHEWidgetNode.getLayoutHeight() != -2) {
                    zBooleanValue = false;
                }
            }
            c(aHEWidgetNode);
            if (aHEWidgetNode instanceof AHETemplateWidgetNode) {
                ((AHETemplateWidgetNode) aHEWidgetNode).onProcessRemoteTemplate(1);
            }
            if (!aHEWidgetNode.getStatInPrivateFlags(4096)) {
                aHEWidgetNode.setStatFlag(4096);
                if (aHEWidgetNode.getChildrenCount() > 0) {
                    aHEWidgetNode.onBeforeBindChildData();
                }
            }
            zBooleanValue = true;
        }
        if (zBooleanValue) {
            int direction = aHEWidgetNode.getDirection();
            for (int i10 = 0; i10 < aHEWidgetNode.getChildrenCount(); i10++) {
                AHEWidgetNode childAt = aHEWidgetNode.getChildAt(i10);
                childAt.getAHERuntimeContext().A0(direction);
                g(childAt);
            }
            h(aHEWidgetNode);
            aHEWidgetNode.endParser(true);
        }
    }

    public final void h(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1923919520")) {
            iSurgeon.surgeon$dispatch("-1923919520", new Object[]{this, aHEWidgetNode});
            return;
        }
        aHEWidgetNode.unsetStatFlag(1);
        aHEWidgetNode.setStatFlag(32768);
        aHEWidgetNode.setStatFlag(4);
    }
}
