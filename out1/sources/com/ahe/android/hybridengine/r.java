package com.ahe.android.hybridengine;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.monitor.AHETraceUtil;
import com.ahe.android.hybridengine.progressive.AHESuspenseView;
import com.ahe.android.hybridengine.progressive.AHESuspenseWidgetNode;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.widget.AHEFlowLayoutWidgetNode;
import com.ahe.android.hybridengine.widget.AHEOptimizeWrapperLayout;
import com.ahe.android.hybridengine.widget.AHEOptimizeWrapperWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.richtext.AHEGroupSpanWidgetNode;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class r extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q0 f5311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l0 f5312e;

    public r(@NonNull g gVar, l0 l0Var) {
        super(gVar);
        this.f5311d = new q0();
        this.f5312e = l0Var;
    }

    public final void d(View view, View view2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1573948234")) {
            iSurgeon.surgeon$dispatch("-1573948234", new Object[]{this, view, view2});
            return;
        }
        if (view instanceof ViewGroup) {
            e5.g gVarH = h(view);
            if (view instanceof e5.i) {
                ViewGroup viewGroup = (ViewGroup) view;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-905112738")) {
                    iSurgeon2.surgeon$dispatch("-905112738", new Object[]{this, viewGroup, view2, gVarH});
                } else if (view2.getParent() == null) {
                    viewGroup.addView(view2, gVarH.a());
                }
                gVarH.b();
                return;
            }
            if (!(view.getTag(AHEWidgetNode.TAG_WIDGET_NODE) instanceof AHEOptimizeWrapperWidgetNode)) {
                throw new RuntimeException("ViewGroup is incompatible");
            }
            ViewGroup viewGroup2 = (ViewGroup) view;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-905112738")) {
                iSurgeon3.surgeon$dispatch("-905112738", new Object[]{this, viewGroup2, view2, gVarH});
            } else if (view2.getParent() == null) {
                viewGroup2.addView(view2, gVarH.a());
            }
            gVarH.b();
        }
    }

    public final f0<AHERootView> e(Context context, AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1273343004")) {
            return (f0) iSurgeon.surgeon$dispatch("-1273343004", new Object[]{this, context, aHETemplateItem});
        }
        AHEOptimizeRootView aHEOptimizeRootView = new AHEOptimizeRootView(context);
        aHEOptimizeRootView.setAHETemplateItem(aHETemplateItem);
        aHEOptimizeRootView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        aHEOptimizeRootView.setBindingXManagerWeakReference(this.f4914c.e().f4894s);
        return new f0<>(aHEOptimizeRootView);
    }

    public final void f(AHERuntimeContext aHERuntimeContext) {
        l0 l0Var = this.f5312e;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1262415495")) {
            iSurgeon.surgeon$dispatch("1262415495", new Object[]{this, aHERuntimeContext});
            return;
        }
        if (aHERuntimeContext == null) {
            return;
        }
        try {
            AHETemplateItem aHETemplateItemK = aHERuntimeContext.k();
            AHEEngineConfig aHEEngineConfigC = c();
            if (aHEEngineConfigC == null || aHEEngineConfigC.q()) {
                return;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if ((InstrumentAPI.support(iSurgeon2, "-1885344888") ? (l0) iSurgeon2.surgeon$dispatch("-1885344888", new Object[]{this}) : l0Var) == null || aHETemplateItemK == null) {
                return;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1885344888")) {
                l0Var = (l0) iSurgeon3.surgeon$dispatch("-1885344888", new Object[]{this});
            }
            l0Var.d(aHETemplateItemK);
        } catch (Exception e10) {
            if (AHEngine.y()) {
                e10.printStackTrace();
            }
        }
    }

    public final void g(AHEWidgetNode aHEWidgetNode, LinkedList<AHEWidgetNode> linkedList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1782031889")) {
            iSurgeon.surgeon$dispatch("1782031889", new Object[]{this, aHEWidgetNode, linkedList});
        } else {
            if (aHEWidgetNode == null) {
                return;
            }
            linkedList.addFirst(aHEWidgetNode);
            g(aHEWidgetNode.getParentWidget(), linkedList);
        }
    }

    public final e5.g h(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-435623182")) {
            return (e5.g) iSurgeon.surgeon$dispatch("-435623182", new Object[]{this, view});
        }
        if (view instanceof e5.i) {
            return ((e5.i) view).getFlattenHolder();
        }
        Object tag = view.getTag(AHEWidgetNode.TAG_WIDGET_NODE);
        if (tag instanceof AHEOptimizeWrapperWidgetNode) {
            return ((AHEOptimizeWrapperLayout) tag).getFlattenHolder();
        }
        throw new RuntimeException("getFlattenHolder error ViewGroup is incompatible");
    }

    public final AHEWidgetNode i(AHERuntimeContext aHERuntimeContext, AHEOptimizeRootView aHEOptimizeRootView) {
        h hVarF;
        ArrayList arrayList;
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1273063108")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("1273063108", new Object[]{this, aHERuntimeContext, aHEOptimizeRootView});
        }
        AHEWidgetNode expandWidgetNode = aHEOptimizeRootView.getExpandWidgetNode();
        if (expandWidgetNode != null) {
            return expandWidgetNode;
        }
        AHETraceUtil.b("AHE-Optimize-BinaryLoader");
        AHEWidgetNode aHEWidgetNodeJ = this.f5312e.j(aHERuntimeContext);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-750250254")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-750250254", new Object[]{this, aHERuntimeContext})).booleanValue();
        } else if (aHERuntimeContext.e0() && (hVarF = aHERuntimeContext.f()) != null && (arrayList = hVarF.f5156c) != null && arrayList.size() > 0) {
            Iterator it = hVarF.f5156c.iterator();
            while (it.hasNext()) {
                if (((h.a) it.next()).f5162d == 70024) {
                    AHEAppMonitor.h(hVarF);
                    zBooleanValue = true;
                    break;
                }
            }
        }
        if (zBooleanValue) {
            aHEOptimizeRootView.setDowngradePipeline(true);
            u5.f fVar = u5.f.f16403a;
            if (fVar.d()) {
                fVar.g("AHEOptimizePipeline", "加载 load 报错，降级了");
                return null;
            }
        } else {
            if (aHEWidgetNodeJ != null) {
                AHEWidgetNode aHEWidgetNodeShallowOptimizeClone = aHEWidgetNodeJ.shallowOptimizeClone(aHERuntimeContext);
                aHEOptimizeRootView.setWidgetNode(aHEWidgetNodeShallowOptimizeClone);
                AHETraceUtil.c();
                return aHEWidgetNodeShallowOptimizeClone;
            }
            q(aHERuntimeContext.f(), 40002, "获取原型树失败");
            u5.f fVar2 = u5.f.f16403a;
            if (fVar2.d()) {
                fVar2.g("AHEOptimizePipeline", "加载 原型树失败");
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0201  */
    /* JADX WARN: Code duplicated, block: B:102:0x0205  */
    /* JADX WARN: Code duplicated, block: B:104:0x0209  */
    /* JADX WARN: Code duplicated, block: B:106:0x020d  */
    /* JADX WARN: Code duplicated, block: B:108:0x0211  */
    /* JADX WARN: Code duplicated, block: B:110:0x0215  */
    /* JADX WARN: Code duplicated, block: B:114:0x021f  */
    /* JADX WARN: Code duplicated, block: B:125:0x028d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0295  */
    /* JADX WARN: Code duplicated, block: B:136:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:137:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:138:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:139:0x030b  */
    /* JADX WARN: Code duplicated, block: B:142:0x034f  */
    /* JADX WARN: Code duplicated, block: B:143:0x0356  */
    /* JADX WARN: Code duplicated, block: B:144:0x0369  */
    /* JADX WARN: Code duplicated, block: B:145:0x0378  */
    /* JADX WARN: Code duplicated, block: B:150:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:156:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:160:0x03ca A[PHI: r24
      0x03ca: PHI (r24v18 com.ahe.android.hybridengine.AHERuntimeContext) = (r24v17 com.ahe.android.hybridengine.AHERuntimeContext), (r24v20 com.ahe.android.hybridengine.AHERuntimeContext) binds: [B:158:0x03c6, B:75:0x019c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:162:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:164:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:169:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:171:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:173:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:177:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:178:0x03ff A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:181:0x0408  */
    /* JADX WARN: Code duplicated, block: B:184:0x042d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:185:0x042f  */
    /* JADX WARN: Code duplicated, block: B:186:0x0434  */
    /* JADX WARN: Code duplicated, block: B:188:0x0445  */
    /* JADX WARN: Code duplicated, block: B:189:0x0458  */
    /* JADX WARN: Code duplicated, block: B:191:0x045d  */
    /* JADX WARN: Code duplicated, block: B:192:0x0460  */
    /* JADX WARN: Code duplicated, block: B:194:0x0464  */
    /* JADX WARN: Code duplicated, block: B:197:0x0473  */
    /* JADX WARN: Code duplicated, block: B:200:0x047c  */
    /* JADX WARN: Code duplicated, block: B:203:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:206:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:207:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:209:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:210:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:214:0x04da  */
    /* JADX WARN: Code duplicated, block: B:216:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:221:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:223:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:225:0x0506  */
    /* JADX WARN: Code duplicated, block: B:228:0x0518  */
    /* JADX WARN: Code duplicated, block: B:230:0x051f  */
    /* JADX WARN: Code duplicated, block: B:232:0x0525  */
    /* JADX WARN: Code duplicated, block: B:235:0x053e  */
    /* JADX WARN: Code duplicated, block: B:237:0x0547  */
    /* JADX WARN: Code duplicated, block: B:239:0x054d  */
    /* JADX WARN: Code duplicated, block: B:244:0x0560  */
    /* JADX WARN: Code duplicated, block: B:246:0x0567  */
    /* JADX WARN: Code duplicated, block: B:248:0x0571  */
    /* JADX WARN: Code duplicated, block: B:251:0x0585  */
    /* JADX WARN: Code duplicated, block: B:253:0x0594  */
    /* JADX WARN: Code duplicated, block: B:256:0x059e  */
    /* JADX WARN: Code duplicated, block: B:258:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:260:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:261:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:263:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:268:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:270:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:272:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:274:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:276:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:278:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:281:0x0603  */
    /* JADX WARN: Code duplicated, block: B:294:0x023c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:0x0509 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:301:0x0574 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:304:0x05e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:305:0x02ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:306:0x0315 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:307:0x01cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:308:0x0250 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:309:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:312:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:314:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:315:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0137  */
    /* JADX WARN: Code duplicated, block: B:71:0x0196  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ad A[PHI: r24
      0x01ad: PHI (r24v16 com.ahe.android.hybridengine.AHERuntimeContext) = (r24v15 com.ahe.android.hybridengine.AHERuntimeContext), (r24v17 com.ahe.android.hybridengine.AHERuntimeContext) binds: [B:80:0x01a8, B:158:0x03c6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:82:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:86:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:89:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:91:0x01de  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:98:0x01fd  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v132, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.ahe.android.hybridengine.r] */
    /* JADX WARN: Type inference failed for: r1v11, types: [com.ahe.android.hybridengine.r] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r25v0, types: [com.ahe.android.hybridengine.r] */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r2v28, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r3v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r4v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v38, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r8v39, types: [java.lang.Object[]] */
    public final void j(AHEWidgetNode aHEWidgetNode, View view, AHERenderOptions aHERenderOptions, n5.j jVar, List<AHEWidgetNode> list) {
        char c10;
        char c11;
        char c12;
        boolean z10;
        int i10;
        int status;
        ISurgeon iSurgeon;
        androidx.collection.e<e5.a> constAttributeMap;
        int size;
        int i11;
        e5.a aVarValueAt;
        short s10;
        int i12;
        androidx.collection.e<e5.a> eVar;
        String str;
        JSONArray array;
        JSONObject object;
        boolean zBooleanValue;
        int iIntValue;
        Object obj;
        Object objB;
        Integer num;
        boolean zBooleanValue2;
        e5.g gVarH;
        boolean z11;
        AHERuntimeContext aHERuntimeContext;
        ISurgeon iSurgeon2;
        boolean z12;
        boolean zBooleanValue3;
        ISurgeon iSurgeon3;
        boolean zBooleanValue4;
        View nativeView;
        com.ahe.android.hybridengine.widget.v vVar;
        ?? nativeView2;
        List<AHEWidgetNode> children;
        boolean zIsDisableDarkMode;
        int size2;
        int i13;
        ?? r6;
        AHEWidgetNode aHEWidgetNode2;
        List<AHEWidgetNode> children2;
        boolean zIsDisableDarkMode2;
        int size3;
        int i14;
        AHEWidgetNode aHEWidgetNode3;
        com.ahe.android.hybridengine.widget.v vVar2;
        List<AHEWidgetNode> children3;
        boolean zIsDisableDarkMode3;
        int size4;
        int i15;
        ?? r1;
        AHEWidgetNode aHEWidgetNode4;
        ?? r10 = this;
        View view2 = view;
        n5.j jVar2 = jVar;
        short s11 = 4;
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1175458825")) {
            iSurgeon4.surgeon$dispatch("1175458825", (Object[]) new Object[]{r10, aHEWidgetNode, view2, aHERenderOptions, jVar2, list});
            return;
        }
        boolean z13 = aHEWidgetNode.getDataParsersExprNode() != null;
        AHERuntimeContext aHERuntimeContext2 = aHEWidgetNode.getAHERuntimeContext();
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "438506168")) {
            zBooleanValue2 = ((Boolean) iSurgeon5.surgeon$dispatch("438506168", (Object[]) new Object[]{r10, aHEWidgetNode, view2, aHERenderOptions})).booleanValue();
            z10 = z13;
            aHERuntimeContext2 = aHERuntimeContext2;
            c12 = 0;
        } else {
            boolean z14 = aHEWidgetNode.getDataParsersExprNode() != null;
            AHERuntimeContext aHERuntimeContext3 = aHEWidgetNode.getAHERuntimeContext();
            if (AHETraceUtil.e()) {
                c11 = 5;
                c10 = 3;
                AHETraceUtil.b(aHEWidgetNode.getClass().getSimpleName().concat("handleNodeStatus"));
            } else {
                c10 = 3;
                c11 = 5;
            }
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-1375459036")) {
                Boolean boolValueOf = Boolean.valueOf(z14);
                ?? r11 = new Object[6];
                r11[0] = r10;
                r11[1] = aHEWidgetNode;
                r11[2] = view2;
                r11[c10] = boolValueOf;
                r11[4] = aHERuntimeContext3;
                r11[c11] = aHERenderOptions;
                zBooleanValue = ((Boolean) iSurgeon6.surgeon$dispatch("-1375459036", (Object[]) r11)).booleanValue();
                z10 = z13;
                aHERuntimeContext2 = aHERuntimeContext2;
                c12 = 0;
            } else {
                c12 = 0;
                z10 = z13;
                if (aHERenderOptions.f() != 2) {
                    ISurgeon iSurgeon7 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon7, "-55520171")) {
                        Boolean boolValueOf2 = Boolean.valueOf(z14);
                        ?? r12 = new Object[4];
                        r12[0] = r10;
                        r12[1] = aHEWidgetNode;
                        r12[2] = boolValueOf2;
                        r12[c10] = aHERuntimeContext3;
                        iIntValue = ((Integer) iSurgeon7.surgeon$dispatch("-55520171", (Object[]) r12)).intValue();
                    } else {
                        if (z14 && aHEWidgetNode.hasVisibilityExprNode()) {
                            o4.g gVar = aHEWidgetNode.getDataParsersExprNode().get(5802348655878590802L);
                            if (gVar == null) {
                                iIntValue = 0;
                            } else {
                                try {
                                    com.ahe.android.preview.c.e().b(gVar, aHERuntimeContext3);
                                    obj = null;
                                    try {
                                        objB = gVar.b(null, aHEWidgetNode.getAHERuntimeContext());
                                        try {
                                            com.ahe.android.preview.c.e().a(gVar, aHERuntimeContext3);
                                        } catch (Exception e10) {
                                            e = e10;
                                            if (AHEngine.y()) {
                                                e.printStackTrace();
                                            }
                                            q.b("Pipeline", "Pipeline_Stage_Load_Binary", 71002, aHERuntimeContext3.f().f5156c);
                                        }
                                    } catch (Exception e11) {
                                        e = e11;
                                        objB = obj;
                                        if (AHEngine.y()) {
                                            e.printStackTrace();
                                        }
                                        q.b("Pipeline", "Pipeline_Stage_Load_Binary", 71002, aHERuntimeContext3.f().f5156c);
                                        iIntValue = !(objB instanceof String) ? aHEWidgetNode.getDefaultValueForIntAttr(5802348655878590802L) : aHEWidgetNode.getDefaultValueForIntAttr(5802348655878590802L);
                                        i10 = iIntValue;
                                        status = aHEWidgetNode.getStatus();
                                        if (status == -1) {
                                            if (i10 == 2) {
                                                aHEWidgetNode.setIntAttribute(5802348655878590802L, i10);
                                                aHERuntimeContext2 = aHERuntimeContext2;
                                            } else {
                                                aHEWidgetNode.beginSetConstAttribute(view2.getContext());
                                                iSurgeon = $surgeonFlag;
                                                if (InstrumentAPI.support(iSurgeon, "856029570")) {
                                                    iSurgeon.surgeon$dispatch("856029570", (Object[]) new Object[]{r10, aHEWidgetNode});
                                                } else {
                                                    constAttributeMap = aHEWidgetNode.getConstAttributeMap();
                                                    if (constAttributeMap != null) {
                                                        break;
                                                    }
                                                    size = constAttributeMap.size();
                                                    i11 = 0;
                                                    while (true) {
                                                        if (i11 >= size) {
                                                            aVarValueAt = constAttributeMap.valueAt(i11);
                                                            s10 = aVarValueAt.f13034b;
                                                            if (s10 != 1) {
                                                                if (s10 != 2) {
                                                                    i12 = i11;
                                                                    aHERuntimeContext2 = aHERuntimeContext2;
                                                                    eVar = constAttributeMap;
                                                                    aHEWidgetNode.setLongAttribute(aVarValueAt.f13033a, aVarValueAt.f13036d);
                                                                } else if (s10 != s11) {
                                                                    i12 = i11;
                                                                    eVar = constAttributeMap;
                                                                    if (s10 != 8) {
                                                                        aHERuntimeContext2 = aHERuntimeContext2;
                                                                        str = aVarValueAt.f13037e;
                                                                        if (TextUtils.isEmpty(str)) {
                                                                            aHEWidgetNode.getAHERuntimeContext().f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70018, "className" + aHEWidgetNode.getClass().getName() + " key " + aVarValueAt.f13033a + " value " + aVarValueAt.f13036d));
                                                                            break;
                                                                        }
                                                                        aHEWidgetNode.setStringAttribute(aVarValueAt.f13033a, str);
                                                                    } else if (s10 != 16) {
                                                                        if (s10 != 32) {
                                                                            aHERuntimeContext2 = aHERuntimeContext2;
                                                                            aHEWidgetNode.setIntAttribute(aVarValueAt.f13033a, o6.d.b((float) Double.longBitsToDouble(aVarValueAt.f13036d), AHEngine.p()));
                                                                        } else if (s10 != 64) {
                                                                            aHERuntimeContext2 = aHERuntimeContext2;
                                                                            aHEWidgetNode.setIntAttribute(aVarValueAt.f13033a, o6.d.c(aHEWidgetNode.getAHERuntimeContext().q(), (float) Double.longBitsToDouble(aVarValueAt.f13036d)));
                                                                        } else if (s10 != 128) {
                                                                            aHERuntimeContext2 = aHERuntimeContext2;
                                                                            try {
                                                                                array = JSON.parseArray(aVarValueAt.f13037e);
                                                                            } catch (Exception e12) {
                                                                                if (AHEngine.y()) {
                                                                                    e12.printStackTrace();
                                                                                }
                                                                                array = null;
                                                                            }
                                                                            if (array == null) {
                                                                                aHEWidgetNode.getAHERuntimeContext().f().f5156c.add(new h.a("Render", "Pipeline_Stage_Load_Binary", 70019, "className".concat(aHEWidgetNode.getClass().getName())));
                                                                                break;
                                                                            }
                                                                            aHEWidgetNode.setListAttribute(aVarValueAt.f13033a, array);
                                                                        } else if (s10 != 256) {
                                                                            try {
                                                                                object = JSON.parseObject(aVarValueAt.f13037e);
                                                                            } catch (Exception e13) {
                                                                                if (AHEngine.y()) {
                                                                                    e13.printStackTrace();
                                                                                }
                                                                                object = null;
                                                                            }
                                                                            if (object == null) {
                                                                                ArrayList arrayList = aHEWidgetNode.getAHERuntimeContext().f().f5156c;
                                                                                StringBuilder sb2 = new StringBuilder("className");
                                                                                sb2.append(aHEWidgetNode.getClass().getName());
                                                                                sb2.append(" key ");
                                                                                aHERuntimeContext2 = aHERuntimeContext2;
                                                                                sb2.append(aVarValueAt.f13033a);
                                                                                sb2.append(" value ");
                                                                                sb2.append(aVarValueAt.f13036d);
                                                                                arrayList.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70020, sb2.toString()));
                                                                                break;
                                                                            }
                                                                            aHERuntimeContext2 = aHERuntimeContext2;
                                                                            aHEWidgetNode.setMapAttribute(aVarValueAt.f13033a, object);
                                                                        } else if (s10 != 512) {
                                                                            if (s10 == 2048) {
                                                                                aHEWidgetNode.setIntAttribute(aVarValueAt.f13033a, o6.d.o((float) Double.longBitsToDouble(aVarValueAt.f13036d), aHEWidgetNode.getAHERuntimeContext().q()));
                                                                            }
                                                                            aHERuntimeContext2 = aHERuntimeContext2;
                                                                        }
                                                                    }
                                                                } else {
                                                                    i12 = i11;
                                                                    aHERuntimeContext2 = aHERuntimeContext2;
                                                                    eVar = constAttributeMap;
                                                                    aHEWidgetNode.setDoubleAttribute(aVarValueAt.f13033a, Double.longBitsToDouble(aVarValueAt.f13036d));
                                                                }
                                                                i11 = i12 + 1;
                                                                constAttributeMap = eVar;
                                                                aHERuntimeContext2 = aHERuntimeContext2;
                                                                s11 = 4;
                                                            } else {
                                                                i12 = i11;
                                                                eVar = constAttributeMap;
                                                            }
                                                            aHEWidgetNode.setIntAttribute(aVarValueAt.f13033a, aVarValueAt.f13035c);
                                                            i11 = i12 + 1;
                                                            constAttributeMap = eVar;
                                                            aHERuntimeContext2 = aHERuntimeContext2;
                                                            s11 = 4;
                                                        }
                                                    }
                                                    aHEWidgetNode.endSetConstAttribute(view2.getContext());
                                                    if (aHEWidgetNode.getViewId() != null) {
                                                        aHEWidgetNode.getNativeView().setContentDescription(aHEWidgetNode.getViewId());
                                                    }
                                                    aHEWidgetNode.updateStatus(1);
                                                }
                                                aHERuntimeContext2 = aHERuntimeContext2;
                                                aHEWidgetNode.endSetConstAttribute(view2.getContext());
                                                if (aHEWidgetNode.getViewId() != null) {
                                                    aHEWidgetNode.getNativeView().setContentDescription(aHEWidgetNode.getViewId());
                                                }
                                                aHEWidgetNode.updateStatus(1);
                                            }
                                            zBooleanValue = true;
                                            if (zBooleanValue) {
                                                gVarH = r10.h(view2);
                                                if (aHEWidgetNode.getNativeView() != null) {
                                                    gVarH.b();
                                                }
                                                if (AHETraceUtil.e()) {
                                                    AHETraceUtil.c();
                                                }
                                                zBooleanValue2 = true;
                                            } else {
                                                if (AHETraceUtil.e()) {
                                                    AHETraceUtil.c();
                                                }
                                                zBooleanValue2 = false;
                                            }
                                            if (zBooleanValue2) {
                                                return;
                                            }
                                            if (list != null) {
                                                list.add(aHEWidgetNode);
                                                if (aHEWidgetNode instanceof n5.b) {
                                                    ((n5.b) aHEWidgetNode).setPath(new LinkedList(list));
                                                    aHEWidgetNode.setCssStyleSheet(jVar2.b());
                                                }
                                            }
                                            z11 = z10;
                                            aHEWidgetNode.beginParser(z11);
                                            aHERuntimeContext = aHERuntimeContext2;
                                            r10.f5311d.e(aHEWidgetNode, aHERuntimeContext, jVar2, list);
                                            if (aHEWidgetNode.getVisibility() == 2) {
                                                if (list != null) {
                                                    list.remove(aHEWidgetNode);
                                                    return;
                                                }
                                                return;
                                            }
                                            aHERuntimeContext.A0(aHEWidgetNode.getDirection());
                                            iSurgeon2 = $surgeonFlag;
                                            if (InstrumentAPI.support(iSurgeon2, "1089632829")) {
                                                ?? r13 = new Object[2];
                                                r13[c12] = r10;
                                                z12 = true;
                                                r13[1] = aHEWidgetNode;
                                                zBooleanValue3 = ((Boolean) iSurgeon2.surgeon$dispatch("1089632829", (Object[]) r13)).booleanValue();
                                            } else {
                                                z12 = true;
                                                if (aHEWidgetNode instanceof AHEFlowLayoutWidgetNode) {
                                                    zBooleanValue3 = true;
                                                } else {
                                                    zBooleanValue3 = false;
                                                }
                                            }
                                            if (zBooleanValue3) {
                                                aHERuntimeContext.r0(z12);
                                            }
                                            aHEWidgetNode.beforeBindChildData();
                                            aHEWidgetNode.endParser(z11);
                                            if (AHETraceUtil.e()) {
                                                AHETraceUtil.c();
                                            }
                                            if (AHETraceUtil.e()) {
                                                AHETraceUtil.b(aHEWidgetNode.getClass().getSimpleName().concat("render"));
                                            }
                                            aHEWidgetNode.setViewContainer(view);
                                            aHEWidgetNode.setRealViewLayoutParamWithOptimize(view);
                                            aHEWidgetNode.bindEvent(view2.getContext());
                                            aHEWidgetNode.renderViewWithOptimize(view2.getContext());
                                            if (AHETraceUtil.e()) {
                                                AHETraceUtil.c();
                                            }
                                            iSurgeon3 = $surgeonFlag;
                                            if (InstrumentAPI.support(iSurgeon3, "1237866646")) {
                                                ?? r14 = new Object[2];
                                                r14[c12] = r10;
                                                r14[1] = aHEWidgetNode;
                                                zBooleanValue4 = ((Boolean) iSurgeon3.surgeon$dispatch("1237866646", (Object[]) r14)).booleanValue();
                                            } else if (aHEWidgetNode instanceof com.ahe.android.hybridengine.widget.v) {
                                                zBooleanValue4 = true;
                                            } else {
                                                zBooleanValue4 = false;
                                            }
                                            if (zBooleanValue4) {
                                                vVar2 = (com.ahe.android.hybridengine.widget.v) aHEWidgetNode;
                                                if (aHEWidgetNode.getChildrenCount() == 0) {
                                                    vVar2.cloneChildNode(aHERuntimeContext);
                                                }
                                                children3 = aHEWidgetNode.getChildren();
                                                zIsDisableDarkMode3 = aHEWidgetNode.isDisableDarkMode();
                                                if (children3 != null) {
                                                    size4 = children3.size();
                                                    i15 = 0;
                                                    while (i15 < size4) {
                                                        aHEWidgetNode4 = children3.get(i15);
                                                        if (zIsDisableDarkMode3) {
                                                            r1 = r10;
                                                            aHEWidgetNode4.setDisableDarkMode(true);
                                                        } else {
                                                            r1 = r10;
                                                        }
                                                        r1.j(aHEWidgetNode4, view2, aHERenderOptions, jVar2, list);
                                                        i15++;
                                                        r1 = this;
                                                        view2 = view;
                                                        jVar2 = jVar;
                                                    }
                                                }
                                                if (list != null) {
                                                    r1 = r10;
                                                    list.remove(aHEWidgetNode);
                                                }
                                                r1 = r10;
                                                return;
                                            }
                                            if (AHETraceUtil.e()) {
                                                AHETraceUtil.b(aHEWidgetNode.getClass().getSimpleName().concat("addView + recursiveChild"));
                                            }
                                            if (aHEWidgetNode instanceof com.ahe.android.hybridengine.widget.v) {
                                                vVar = (com.ahe.android.hybridengine.widget.v) aHEWidgetNode;
                                                if (vVar.isLayoutFlat()) {
                                                    if (aHEWidgetNode.getChildrenCount() == 0) {
                                                        vVar.cloneChildNode(aHERuntimeContext);
                                                    }
                                                    children2 = aHEWidgetNode.getChildren();
                                                    zIsDisableDarkMode2 = aHEWidgetNode.isDisableDarkMode();
                                                    if (children2 != null) {
                                                        size3 = children2.size();
                                                        for (i14 = 0; i14 < size3; i14++) {
                                                            aHEWidgetNode3 = children2.get(i14);
                                                            if (zIsDisableDarkMode2) {
                                                                aHEWidgetNode3.setDisableDarkMode(true);
                                                            }
                                                            j(aHEWidgetNode3, view, aHERenderOptions, jVar, list);
                                                        }
                                                    }
                                                } else {
                                                    nativeView2 = aHEWidgetNode.getNativeView();
                                                    d(view, nativeView2);
                                                    if (nativeView2 instanceof e5.i) {
                                                        ((e5.i) nativeView2).setWidgetNode(aHEWidgetNode);
                                                    }
                                                    if (nativeView2 instanceof AHESuspenseView) {
                                                        if (aHEWidgetNode.getChildrenCount() == 0) {
                                                            vVar.cloneChildNode(aHERuntimeContext);
                                                        }
                                                        if (list != null) {
                                                            list.remove(aHEWidgetNode);
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    if (aHEWidgetNode.getChildrenCount() == 0) {
                                                        vVar.cloneChildNode(aHERuntimeContext);
                                                    }
                                                    h(nativeView2).c();
                                                    children = aHEWidgetNode.getChildren();
                                                    zIsDisableDarkMode = aHEWidgetNode.isDisableDarkMode();
                                                    if (children != null) {
                                                        size2 = children.size();
                                                        i13 = 0;
                                                        while (i13 < size2) {
                                                            aHEWidgetNode2 = children.get(i13);
                                                            if (zIsDisableDarkMode) {
                                                                r6 = nativeView2;
                                                                aHEWidgetNode2.setDisableDarkMode(true);
                                                            } else {
                                                                r6 = nativeView2;
                                                            }
                                                            ?? r15 = r6;
                                                            j(aHEWidgetNode2, r15, aHERenderOptions, jVar, list);
                                                            i13++;
                                                            r6 = r15;
                                                        }
                                                    }
                                                }
                                            } else {
                                                nativeView = aHEWidgetNode.getNativeView();
                                                if (nativeView != null) {
                                                    d(view, nativeView);
                                                }
                                            }
                                            if (list != null) {
                                                r6 = nativeView2;
                                                list.remove(aHEWidgetNode);
                                            }
                                            r6 = nativeView2;
                                            if (AHETraceUtil.e()) {
                                                AHETraceUtil.c();
                                            }
                                        }
                                        if (status != 1) {
                                        }
                                        aHERuntimeContext2 = aHERuntimeContext2;
                                        if (aHEWidgetNode.hasVisibilityExprNode()) {
                                            aHEWidgetNode.setIntAttribute(5802348655878590802L, i10);
                                        }
                                        if (i10 == 2) {
                                            zBooleanValue = true;
                                        } else {
                                            zBooleanValue = false;
                                        }
                                        if (zBooleanValue) {
                                            gVarH = r10.h(view2);
                                            if (aHEWidgetNode.getNativeView() != null) {
                                                gVarH.b();
                                            }
                                            if (AHETraceUtil.e()) {
                                                AHETraceUtil.c();
                                            }
                                            zBooleanValue2 = true;
                                        } else {
                                            if (AHETraceUtil.e()) {
                                                AHETraceUtil.c();
                                            }
                                            zBooleanValue2 = false;
                                        }
                                        if (zBooleanValue2) {
                                            return;
                                        }
                                        if (list != null) {
                                            list.add(aHEWidgetNode);
                                            if (aHEWidgetNode instanceof n5.b) {
                                                ((n5.b) aHEWidgetNode).setPath(new LinkedList(list));
                                                aHEWidgetNode.setCssStyleSheet(jVar2.b());
                                            }
                                        }
                                        z11 = z10;
                                        aHEWidgetNode.beginParser(z11);
                                        aHERuntimeContext = aHERuntimeContext2;
                                        r10.f5311d.e(aHEWidgetNode, aHERuntimeContext, jVar2, list);
                                        if (aHEWidgetNode.getVisibility() == 2) {
                                            if (list != null) {
                                                list.remove(aHEWidgetNode);
                                                return;
                                            }
                                            return;
                                        }
                                        aHERuntimeContext.A0(aHEWidgetNode.getDirection());
                                        iSurgeon2 = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon2, "1089632829")) {
                                            ?? r16 = new Object[2];
                                            r16[c12] = r10;
                                            z12 = true;
                                            r16[1] = aHEWidgetNode;
                                            zBooleanValue3 = ((Boolean) iSurgeon2.surgeon$dispatch("1089632829", (Object[]) r16)).booleanValue();
                                        } else {
                                            z12 = true;
                                            if (aHEWidgetNode instanceof AHEFlowLayoutWidgetNode) {
                                                zBooleanValue3 = true;
                                            } else {
                                                zBooleanValue3 = false;
                                            }
                                        }
                                        if (zBooleanValue3) {
                                            aHERuntimeContext.r0(z12);
                                        }
                                        aHEWidgetNode.beforeBindChildData();
                                        aHEWidgetNode.endParser(z11);
                                        if (AHETraceUtil.e()) {
                                            AHETraceUtil.c();
                                        }
                                        if (AHETraceUtil.e()) {
                                            AHETraceUtil.b(aHEWidgetNode.getClass().getSimpleName().concat("render"));
                                        }
                                        aHEWidgetNode.setViewContainer(view);
                                        aHEWidgetNode.setRealViewLayoutParamWithOptimize(view);
                                        aHEWidgetNode.bindEvent(view2.getContext());
                                        aHEWidgetNode.renderViewWithOptimize(view2.getContext());
                                        if (AHETraceUtil.e()) {
                                            AHETraceUtil.c();
                                        }
                                        iSurgeon3 = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon3, "1237866646")) {
                                            ?? r17 = new Object[2];
                                            r17[c12] = r10;
                                            r17[1] = aHEWidgetNode;
                                            zBooleanValue4 = ((Boolean) iSurgeon3.surgeon$dispatch("1237866646", (Object[]) r17)).booleanValue();
                                        } else if (aHEWidgetNode instanceof com.ahe.android.hybridengine.widget.v) {
                                            zBooleanValue4 = false;
                                        } else {
                                            zBooleanValue4 = true;
                                        }
                                        if (zBooleanValue4) {
                                            vVar2 = (com.ahe.android.hybridengine.widget.v) aHEWidgetNode;
                                            if (aHEWidgetNode.getChildrenCount() == 0) {
                                                vVar2.cloneChildNode(aHERuntimeContext);
                                            }
                                            children3 = aHEWidgetNode.getChildren();
                                            zIsDisableDarkMode3 = aHEWidgetNode.isDisableDarkMode();
                                            if (children3 != null) {
                                                size4 = children3.size();
                                                i15 = 0;
                                                while (i15 < size4) {
                                                    aHEWidgetNode4 = children3.get(i15);
                                                    if (zIsDisableDarkMode3) {
                                                        r1 = r10;
                                                        aHEWidgetNode4.setDisableDarkMode(true);
                                                    } else {
                                                        r1 = r10;
                                                    }
                                                    r1.j(aHEWidgetNode4, view2, aHERenderOptions, jVar2, list);
                                                    i15++;
                                                    r1 = this;
                                                    view2 = view;
                                                    jVar2 = jVar;
                                                }
                                            }
                                            if (list != null) {
                                                r1 = r10;
                                                list.remove(aHEWidgetNode);
                                            }
                                            r1 = r10;
                                            return;
                                        }
                                        if (AHETraceUtil.e()) {
                                            AHETraceUtil.b(aHEWidgetNode.getClass().getSimpleName().concat("addView + recursiveChild"));
                                        }
                                        if (aHEWidgetNode instanceof com.ahe.android.hybridengine.widget.v) {
                                            vVar = (com.ahe.android.hybridengine.widget.v) aHEWidgetNode;
                                            if (vVar.isLayoutFlat()) {
                                                if (aHEWidgetNode.getChildrenCount() == 0) {
                                                    vVar.cloneChildNode(aHERuntimeContext);
                                                }
                                                children2 = aHEWidgetNode.getChildren();
                                                zIsDisableDarkMode2 = aHEWidgetNode.isDisableDarkMode();
                                                if (children2 != null) {
                                                    size3 = children2.size();
                                                    while (i14 < size3) {
                                                        aHEWidgetNode3 = children2.get(i14);
                                                        if (zIsDisableDarkMode2) {
                                                            aHEWidgetNode3.setDisableDarkMode(true);
                                                        }
                                                        j(aHEWidgetNode3, view, aHERenderOptions, jVar, list);
                                                    }
                                                }
                                            } else {
                                                nativeView2 = aHEWidgetNode.getNativeView();
                                                d(view, nativeView2);
                                                if (nativeView2 instanceof e5.i) {
                                                    ((e5.i) nativeView2).setWidgetNode(aHEWidgetNode);
                                                }
                                                if (nativeView2 instanceof AHESuspenseView) {
                                                    if (aHEWidgetNode.getChildrenCount() == 0) {
                                                        vVar.cloneChildNode(aHERuntimeContext);
                                                    }
                                                    if (list != null) {
                                                        list.remove(aHEWidgetNode);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                if (aHEWidgetNode.getChildrenCount() == 0) {
                                                    vVar.cloneChildNode(aHERuntimeContext);
                                                }
                                                h(nativeView2).c();
                                                children = aHEWidgetNode.getChildren();
                                                zIsDisableDarkMode = aHEWidgetNode.isDisableDarkMode();
                                                if (children != null) {
                                                    size2 = children.size();
                                                    i13 = 0;
                                                    while (i13 < size2) {
                                                        aHEWidgetNode2 = children.get(i13);
                                                        if (zIsDisableDarkMode) {
                                                            r6 = nativeView2;
                                                            aHEWidgetNode2.setDisableDarkMode(true);
                                                        } else {
                                                            r6 = nativeView2;
                                                        }
                                                        ?? r18 = r6;
                                                        j(aHEWidgetNode2, r18, aHERenderOptions, jVar, list);
                                                        i13++;
                                                        r6 = r18;
                                                    }
                                                }
                                            }
                                        } else {
                                            nativeView = aHEWidgetNode.getNativeView();
                                            if (nativeView != null) {
                                                d(view, nativeView);
                                            }
                                        }
                                        if (list != null) {
                                            r6 = nativeView2;
                                            list.remove(aHEWidgetNode);
                                        }
                                        r6 = nativeView2;
                                        if (AHETraceUtil.e()) {
                                            AHETraceUtil.c();
                                        }
                                    }
                                } catch (Exception e14) {
                                    e = e14;
                                    obj = null;
                                }
                                try {
                                    if (!(objB instanceof String) && (num = aHEWidgetNode.getEnumMap().get(5802348655878590802L).get(String.valueOf(objB))) != null) {
                                        iIntValue = num.intValue();
                                    }
                                } catch (Exception e15) {
                                    if (AHEngine.y()) {
                                        e15.printStackTrace();
                                    }
                                    q.b("Pipeline", "Pipeline_Stage_Load_Binary", 71003, aHERuntimeContext3.f().f5156c);
                                    iIntValue = 0;
                                }
                            }
                            i10 = iIntValue;
                        }
                        iIntValue = 0;
                        i10 = iIntValue;
                    }
                    i10 = iIntValue;
                } else {
                    i10 = 0;
                }
                status = aHEWidgetNode.getStatus();
                if (status == -1) {
                    if (status != 1 || status == 2) {
                        aHERuntimeContext2 = aHERuntimeContext2;
                    } else {
                        aHERuntimeContext2 = aHERuntimeContext2;
                    }
                    zBooleanValue = false;
                } else {
                    if (i10 == 2) {
                        aHEWidgetNode.setIntAttribute(5802348655878590802L, i10);
                        aHERuntimeContext2 = aHERuntimeContext2;
                    } else {
                        aHEWidgetNode.beginSetConstAttribute(view2.getContext());
                        iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "856029570")) {
                            iSurgeon.surgeon$dispatch("856029570", (Object[]) new Object[]{r10, aHEWidgetNode});
                        } else {
                            constAttributeMap = aHEWidgetNode.getConstAttributeMap();
                            if (constAttributeMap != null) {
                                size = constAttributeMap.size();
                                i11 = 0;
                                while (true) {
                                    if (i11 >= size) {
                                        aVarValueAt = constAttributeMap.valueAt(i11);
                                        s10 = aVarValueAt.f13034b;
                                        if (s10 != 1) {
                                            if (s10 != 2) {
                                                i12 = i11;
                                                aHERuntimeContext2 = aHERuntimeContext2;
                                                eVar = constAttributeMap;
                                                aHEWidgetNode.setLongAttribute(aVarValueAt.f13033a, aVarValueAt.f13036d);
                                            } else if (s10 != s11) {
                                                i12 = i11;
                                                eVar = constAttributeMap;
                                                if (s10 != 8) {
                                                    aHERuntimeContext2 = aHERuntimeContext2;
                                                    str = aVarValueAt.f13037e;
                                                    if (TextUtils.isEmpty(str)) {
                                                        aHEWidgetNode.getAHERuntimeContext().f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70018, "className" + aHEWidgetNode.getClass().getName() + " key " + aVarValueAt.f13033a + " value " + aVarValueAt.f13036d));
                                                        break;
                                                    }
                                                    aHEWidgetNode.setStringAttribute(aVarValueAt.f13033a, str);
                                                } else if (s10 != 16) {
                                                    if (s10 != 32) {
                                                        aHERuntimeContext2 = aHERuntimeContext2;
                                                        aHEWidgetNode.setIntAttribute(aVarValueAt.f13033a, o6.d.b((float) Double.longBitsToDouble(aVarValueAt.f13036d), AHEngine.p()));
                                                    } else if (s10 != 64) {
                                                        aHERuntimeContext2 = aHERuntimeContext2;
                                                        aHEWidgetNode.setIntAttribute(aVarValueAt.f13033a, o6.d.c(aHEWidgetNode.getAHERuntimeContext().q(), (float) Double.longBitsToDouble(aVarValueAt.f13036d)));
                                                    } else if (s10 != 128) {
                                                        aHERuntimeContext2 = aHERuntimeContext2;
                                                        array = JSON.parseArray(aVarValueAt.f13037e);
                                                        if (array == null) {
                                                            aHEWidgetNode.getAHERuntimeContext().f().f5156c.add(new h.a("Render", "Pipeline_Stage_Load_Binary", 70019, "className".concat(aHEWidgetNode.getClass().getName())));
                                                            break;
                                                        }
                                                        aHEWidgetNode.setListAttribute(aVarValueAt.f13033a, array);
                                                    } else if (s10 != 256) {
                                                        object = JSON.parseObject(aVarValueAt.f13037e);
                                                        if (object == null) {
                                                            ArrayList arrayList2 = aHEWidgetNode.getAHERuntimeContext().f().f5156c;
                                                            StringBuilder sb3 = new StringBuilder("className");
                                                            sb3.append(aHEWidgetNode.getClass().getName());
                                                            sb3.append(" key ");
                                                            aHERuntimeContext2 = aHERuntimeContext2;
                                                            sb3.append(aVarValueAt.f13033a);
                                                            sb3.append(" value ");
                                                            sb3.append(aVarValueAt.f13036d);
                                                            arrayList2.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70020, sb3.toString()));
                                                            break;
                                                        }
                                                        aHERuntimeContext2 = aHERuntimeContext2;
                                                        aHEWidgetNode.setMapAttribute(aVarValueAt.f13033a, object);
                                                    } else if (s10 != 512) {
                                                        if (s10 == 2048) {
                                                            aHEWidgetNode.setIntAttribute(aVarValueAt.f13033a, o6.d.o((float) Double.longBitsToDouble(aVarValueAt.f13036d), aHEWidgetNode.getAHERuntimeContext().q()));
                                                        }
                                                        aHERuntimeContext2 = aHERuntimeContext2;
                                                    }
                                                }
                                            } else {
                                                i12 = i11;
                                                aHERuntimeContext2 = aHERuntimeContext2;
                                                eVar = constAttributeMap;
                                                aHEWidgetNode.setDoubleAttribute(aVarValueAt.f13033a, Double.longBitsToDouble(aVarValueAt.f13036d));
                                            }
                                            i11 = i12 + 1;
                                            constAttributeMap = eVar;
                                            aHERuntimeContext2 = aHERuntimeContext2;
                                            s11 = 4;
                                        } else {
                                            i12 = i11;
                                            eVar = constAttributeMap;
                                        }
                                        aHEWidgetNode.setIntAttribute(aVarValueAt.f13033a, aVarValueAt.f13035c);
                                        i11 = i12 + 1;
                                        constAttributeMap = eVar;
                                        aHERuntimeContext2 = aHERuntimeContext2;
                                        s11 = 4;
                                    }
                                }
                            }
                            aHEWidgetNode.endSetConstAttribute(view2.getContext());
                            if (aHEWidgetNode.getViewId() != null && aHEWidgetNode.getNativeView() != null) {
                                aHEWidgetNode.getNativeView().setContentDescription(aHEWidgetNode.getViewId());
                            }
                            aHEWidgetNode.updateStatus(1);
                        }
                        aHERuntimeContext2 = aHERuntimeContext2;
                        aHEWidgetNode.endSetConstAttribute(view2.getContext());
                        if (aHEWidgetNode.getViewId() != null) {
                            aHEWidgetNode.getNativeView().setContentDescription(aHEWidgetNode.getViewId());
                        }
                        aHEWidgetNode.updateStatus(1);
                    }
                    zBooleanValue = true;
                }
                if (aHEWidgetNode.hasVisibilityExprNode()) {
                    aHEWidgetNode.setIntAttribute(5802348655878590802L, i10);
                }
                if (i10 == 2) {
                    zBooleanValue = true;
                } else {
                    zBooleanValue = false;
                }
            }
            if (zBooleanValue) {
                gVarH = r10.h(view2);
                if (aHEWidgetNode.getNativeView() != null && aHEWidgetNode.getNativeView().getParent() != null) {
                    gVarH.b();
                }
                if (AHETraceUtil.e()) {
                    AHETraceUtil.c();
                }
                zBooleanValue2 = true;
            } else {
                if (AHETraceUtil.e()) {
                    AHETraceUtil.c();
                }
                zBooleanValue2 = false;
            }
        }
        if (zBooleanValue2) {
            return;
        }
        if (list != null && jVar2 != null) {
            list.add(aHEWidgetNode);
            if (aHEWidgetNode instanceof n5.b) {
                ((n5.b) aHEWidgetNode).setPath(new LinkedList(list));
                aHEWidgetNode.setCssStyleSheet(jVar2.b());
            }
        }
        z11 = z10;
        aHEWidgetNode.beginParser(z11);
        aHERuntimeContext = aHERuntimeContext2;
        r10.f5311d.e(aHEWidgetNode, aHERuntimeContext, jVar2, list);
        if (aHEWidgetNode.getVisibility() == 2) {
            if (list != null) {
                list.remove(aHEWidgetNode);
                return;
            }
            return;
        }
        aHERuntimeContext.A0(aHEWidgetNode.getDirection());
        iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1089632829")) {
            ?? r19 = new Object[2];
            r19[c12] = r10;
            z12 = true;
            r19[1] = aHEWidgetNode;
            zBooleanValue3 = ((Boolean) iSurgeon2.surgeon$dispatch("1089632829", (Object[]) r19)).booleanValue();
        } else {
            z12 = true;
            if (aHEWidgetNode instanceof AHEFlowLayoutWidgetNode) {
                zBooleanValue3 = true;
            } else {
                zBooleanValue3 = false;
            }
        }
        if (zBooleanValue3) {
            aHERuntimeContext.r0(z12);
        }
        aHEWidgetNode.beforeBindChildData();
        aHEWidgetNode.endParser(z11);
        if (AHETraceUtil.e()) {
            AHETraceUtil.c();
        }
        if (AHETraceUtil.e()) {
            AHETraceUtil.b(aHEWidgetNode.getClass().getSimpleName().concat("render"));
        }
        aHEWidgetNode.setViewContainer(view);
        aHEWidgetNode.setRealViewLayoutParamWithOptimize(view);
        aHEWidgetNode.bindEvent(view2.getContext());
        aHEWidgetNode.renderViewWithOptimize(view2.getContext());
        if (AHETraceUtil.e()) {
            AHETraceUtil.c();
        }
        iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1237866646")) {
            ?? r110 = new Object[2];
            r110[c12] = r10;
            r110[1] = aHEWidgetNode;
            zBooleanValue4 = ((Boolean) iSurgeon3.surgeon$dispatch("1237866646", (Object[]) r110)).booleanValue();
        } else if ((aHEWidgetNode instanceof com.ahe.android.hybridengine.widget.v) && (aHEWidgetNode instanceof AHEGroupSpanWidgetNode)) {
            zBooleanValue4 = true;
        } else {
            zBooleanValue4 = false;
        }
        if (zBooleanValue4) {
            vVar2 = (com.ahe.android.hybridengine.widget.v) aHEWidgetNode;
            if (aHEWidgetNode.getChildrenCount() == 0 && !vVar2.isHandleListData()) {
                vVar2.cloneChildNode(aHERuntimeContext);
            }
            children3 = aHEWidgetNode.getChildren();
            zIsDisableDarkMode3 = aHEWidgetNode.isDisableDarkMode();
            if (children3 != null) {
                size4 = children3.size();
                i15 = 0;
                while (i15 < size4) {
                    aHEWidgetNode4 = children3.get(i15);
                    if (zIsDisableDarkMode3) {
                        r1 = r10;
                        aHEWidgetNode4.setDisableDarkMode(true);
                    } else {
                        r1 = r10;
                    }
                    r1.j(aHEWidgetNode4, view2, aHERenderOptions, jVar2, list);
                    i15++;
                    r1 = this;
                    view2 = view;
                    jVar2 = jVar;
                }
            }
            if (list != null) {
                r1 = r10;
                list.remove(aHEWidgetNode);
            }
            r1 = r10;
            return;
        }
        if (AHETraceUtil.e()) {
            AHETraceUtil.b(aHEWidgetNode.getClass().getSimpleName().concat("addView + recursiveChild"));
        }
        if (aHEWidgetNode instanceof com.ahe.android.hybridengine.widget.v) {
            vVar = (com.ahe.android.hybridengine.widget.v) aHEWidgetNode;
            if (vVar.isLayoutFlat()) {
                if (aHEWidgetNode.getChildrenCount() == 0 && !vVar.isHandleListData()) {
                    vVar.cloneChildNode(aHERuntimeContext);
                }
                children2 = aHEWidgetNode.getChildren();
                zIsDisableDarkMode2 = aHEWidgetNode.isDisableDarkMode();
                if (children2 != null) {
                    size3 = children2.size();
                    while (i14 < size3) {
                        aHEWidgetNode3 = children2.get(i14);
                        if (zIsDisableDarkMode2) {
                            aHEWidgetNode3.setDisableDarkMode(true);
                        }
                        j(aHEWidgetNode3, view, aHERenderOptions, jVar, list);
                    }
                }
            } else {
                nativeView2 = aHEWidgetNode.getNativeView();
                d(view, nativeView2);
                if (nativeView2 instanceof e5.i) {
                    ((e5.i) nativeView2).setWidgetNode(aHEWidgetNode);
                }
                if (nativeView2 instanceof AHESuspenseView) {
                    if (aHEWidgetNode.getChildrenCount() == 0) {
                        vVar.cloneChildNode(aHERuntimeContext);
                    }
                    if (list != null) {
                        list.remove(aHEWidgetNode);
                        return;
                    }
                    return;
                }
                if (aHEWidgetNode.getChildrenCount() == 0 && !vVar.isHandleListData()) {
                    vVar.cloneChildNode(aHERuntimeContext);
                }
                h(nativeView2).c();
                children = aHEWidgetNode.getChildren();
                zIsDisableDarkMode = aHEWidgetNode.isDisableDarkMode();
                if (children != null) {
                    size2 = children.size();
                    i13 = 0;
                    while (i13 < size2) {
                        aHEWidgetNode2 = children.get(i13);
                        if (zIsDisableDarkMode) {
                            r6 = nativeView2;
                            aHEWidgetNode2.setDisableDarkMode(true);
                        } else {
                            r6 = nativeView2;
                        }
                        ?? r111 = r6;
                        j(aHEWidgetNode2, r111, aHERenderOptions, jVar, list);
                        i13++;
                        r6 = r111;
                    }
                }
            }
        } else {
            nativeView = aHEWidgetNode.getNativeView();
            if (nativeView != null) {
                d(view, nativeView);
            }
        }
        if (list != null) {
            r6 = nativeView2;
            list.remove(aHEWidgetNode);
        }
        r6 = nativeView2;
        if (AHETraceUtil.e()) {
            AHETraceUtil.c();
        }
    }

    public final void k(AHEWidgetNode aHEWidgetNode, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "210753894")) {
            iSurgeon.surgeon$dispatch("210753894", new Object[]{this, aHERuntimeContext, aHEWidgetNode});
            return;
        }
        Object objX = aHERuntimeContext.X();
        int iY = aHERuntimeContext.Y();
        aHEWidgetNode.getAHERuntimeContext().C0(objX);
        aHEWidgetNode.getAHERuntimeContext().D0(iY);
        aHEWidgetNode.setSourceWidget(aHEWidgetNode);
        List<AHEWidgetNode> children = aHEWidgetNode.getChildren();
        if (children == null || children.size() == 0) {
            return;
        }
        Iterator<AHEWidgetNode> it = children.iterator();
        while (it.hasNext()) {
            k(it.next(), aHERuntimeContext);
        }
    }

    /* JADX WARN: Code duplicated, block: B:89:0x02e9  */
    public final f0<AHERootView> l(AHEOptimizeRootView aHEOptimizeRootView, AHERuntimeContext aHERuntimeContext, int i10, AHERenderOptions aHERenderOptions) {
        char c10;
        View view;
        f0<AHERootView> f0Var;
        AHEOptimizeRootView aHEOptimizeRootView2 = aHEOptimizeRootView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-652815210")) {
            return (f0) iSurgeon.surgeon$dispatch("-652815210", new Object[]{this, aHEOptimizeRootView2, aHERuntimeContext, Integer.valueOf(i10), aHERenderOptions});
        }
        if (aHEOptimizeRootView2 == null) {
            return null;
        }
        u5.f fVar = u5.f.f16403a;
        if (fVar.d()) {
            fVar.g("AHEOptimizePipeline", "AHEOptimizePipeline renderInRootView template: " + aHERuntimeContext.k().name);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-363238507")) {
            iSurgeon2.surgeon$dispatch("-363238507", new Object[]{this, aHEOptimizeRootView2});
        } else {
            try {
                k4.a bindingXManager = aHEOptimizeRootView2.getBindingXManager();
                if (bindingXManager != null) {
                    bindingXManager.k(aHEOptimizeRootView2);
                }
            } catch (Exception e10) {
                n4.a.b(e10);
                h hVar = new h(b());
                hVar.f5158e = true;
                c10 = 3;
                hVar.f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Reset_Bindingx", 40008, n4.a.a(e10)));
                AHEAppMonitor.h(hVar);
            }
        }
        c10 = 3;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-300202634")) {
            iSurgeon3.surgeon$dispatch("-300202634", new Object[]{this, aHEOptimizeRootView2});
        } else {
            try {
                com.ahe.android.hybridengine.animation.a aHEAnimationManager = aHEOptimizeRootView2.getAHEAnimationManager();
                if (aHEAnimationManager != null) {
                    aHEAnimationManager.o(aHEOptimizeRootView2);
                }
            } catch (Exception e11) {
                n4.a.b(e11);
                h hVar2 = new h(b());
                hVar2.f5156c.add(new h.a("Pipeline", "AHE_Animation_W3C_Reset_Crash", 121007, n4.a.a(e11)));
                AHEAppMonitor.h(hVar2);
            }
        }
        aHEOptimizeRootView2.resetTrackState();
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1862037448")) {
            iSurgeon4.surgeon$dispatch("1862037448", new Object[]{this, aHEOptimizeRootView2});
        } else {
            aHEOptimizeRootView2.clearLazy();
        }
        aHEOptimizeRootView2.data = aHERuntimeContext.t();
        aHEOptimizeRootView2.setPosition(i10);
        aHEOptimizeRootView2.parentWidthSpec = aHERenderOptions.j();
        aHEOptimizeRootView2.parentHeightSpec = aHERenderOptions.b();
        aHEOptimizeRootView2.useSysMeasureSpec = aHERuntimeContext.p().z();
        aHEOptimizeRootView2.mTemplateItem = aHERuntimeContext.k();
        aHEOptimizeRootView.setAHERuntimeContext(aHERuntimeContext);
        if (aHERenderOptions.m() && aHEOptimizeRootView2.getChildCount() == 0 && aHERenderOptions.f() == 0) {
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-1181033547")) {
                Integer numValueOf = Integer.valueOf(i10);
                Object[] objArr = new Object[4];
                objArr[0] = this;
                objArr[1] = aHEOptimizeRootView2;
                objArr[2] = aHERuntimeContext;
                objArr[c10] = numValueOf;
                f0Var = (f0) iSurgeon5.surgeon$dispatch("-1181033547", objArr);
            } else {
                AHETemplateItem aHETemplateItemK = aHERuntimeContext.k();
                if (aHETemplateItemK == null) {
                    f0Var = null;
                } else {
                    AHERootView aHERootViewC = i4.d.d().c(aHERuntimeContext.q(), aHERuntimeContext.m(), aHETemplateItemK.getIdentifier());
                    aHEOptimizeRootView2.cloneWithCacheView(aHERootViewC);
                    AHERuntimeContext aHERuntimeContext2 = aHERootViewC.getWidgetNode().getAHERuntimeContext();
                    aHERuntimeContext2.f4874r.f5152v = new WeakReference<>(aHEOptimizeRootView2);
                    aHERuntimeContext2.f4874r.f5144n = new WeakReference<>(this);
                    aHERuntimeContext2.f4861e.f4876a = aHERuntimeContext.k();
                    aHERuntimeContext2.f4861e.f4878c = aHERuntimeContext.f();
                    aHERuntimeContext2.f4861e.f4877b = aHERuntimeContext.t();
                    aHERuntimeContext2.f4874r.f5146p = aHERuntimeContext.l();
                    aHERuntimeContext2.f4874r.f5147q = aHERuntimeContext.a0();
                    aHERuntimeContext2.f4874r.f5133c = aHERuntimeContext.R();
                    aHERuntimeContext2.f4874r.f5131a = aHERuntimeContext.U();
                    aHERuntimeContext2.f4874r.f5132b = aHERuntimeContext.S();
                    f0Var = new f0<>(aHEOptimizeRootView2);
                }
            }
            if (f0Var != null) {
                return f0Var;
            }
        }
        String str = this.f4913b;
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "1158038811")) {
            Object[] objArr2 = new Object[4];
            objArr2[0] = this;
            objArr2[1] = aHEOptimizeRootView2;
            objArr2[2] = aHERuntimeContext;
            objArr2[c10] = aHERenderOptions;
            view = (View) iSurgeon6.surgeon$dispatch("1158038811", objArr2);
        } else {
            try {
                AHEWidgetNode aHEWidgetNodeI = i(aHERuntimeContext, aHEOptimizeRootView2);
                if (aHEWidgetNodeI != null) {
                    aHERuntimeContext.i0("renderType", String.valueOf(aHERenderOptions.f()));
                    try {
                        n(aHEWidgetNodeI, aHEOptimizeRootView2, aHERenderOptions);
                        r(aHEOptimizeRootView2, aHEWidgetNodeI);
                        if (aHERenderOptions.f() != 0) {
                            u5.f fVar2 = u5.f.f16403a;
                            if (fVar2.d()) {
                                StringBuilder sb2 = new StringBuilder("其他线程渲染结束 renderType");
                                sb2.append(aHERenderOptions.f());
                                sb2.append(" ");
                                sb2.append(aHEOptimizeRootView2);
                                sb2.append("  tpl ");
                                sb2.append(aHERuntimeContext.k() == null ? "tplNull" : aHERuntimeContext.k().name);
                                fVar2.g("AHEOptimizePipeline", sb2.toString());
                            }
                        } else if (aHEOptimizeRootView2.getChildCount() == 0 && aHERuntimeContext.e0() && !aHEOptimizeRootView2.isDowngradePipeline()) {
                            h hVar3 = new h(str);
                            hVar3.f5158e = true;
                            hVar3.f5155b = aHERuntimeContext.k();
                            h.a aVar = new h.a("AHE_Monitor_Optimize", "Optimize_Render_Error_Downgrade", 90004);
                            aVar.f5163e = aHERuntimeContext.f().toString();
                            hVar3.f5156c.add(aVar);
                            AHEAppMonitor.h(hVar3);
                            f(aHERuntimeContext);
                        } else {
                            u5.f fVar3 = u5.f.f16403a;
                            if (fVar3.d()) {
                                StringBuilder sb3 = new StringBuilder("渲染结束 rootView");
                                sb3.append(Integer.valueOf(aHEOptimizeRootView2.getChildCount()));
                                sb3.append(" hasError ");
                                sb3.append(aHERuntimeContext.e0());
                                sb3.append(" tpl ");
                                sb3.append(aHERuntimeContext.k() == null ? "tplNull" : aHERuntimeContext.k().name);
                                fVar3.g("AHEOptimizePipeline", sb3.toString());
                            }
                        }
                        view = aHEOptimizeRootView2;
                        if (aHERuntimeContext.e0()) {
                            AHEAppMonitor.h(aHERuntimeContext.f());
                            view = aHEOptimizeRootView2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            n4.a.b(th);
                            q(aHERuntimeContext.f(), 40003, n4.a.a(th));
                            AHETraceUtil.c();
                            if (aHERenderOptions.f() != 0) {
                                u5.f fVar4 = u5.f.f16403a;
                                if (fVar4.d()) {
                                    StringBuilder sb4 = new StringBuilder("其他线程渲染结束 renderType");
                                    sb4.append(aHERenderOptions.f());
                                    sb4.append(" ");
                                    sb4.append(aHEOptimizeRootView2);
                                    sb4.append("  tpl ");
                                    sb4.append(aHERuntimeContext.k() == null ? "tplNull" : aHERuntimeContext.k().name);
                                    fVar4.g("AHEOptimizePipeline", sb4.toString());
                                }
                            } else if (aHEOptimizeRootView2.getChildCount() == 0 && aHERuntimeContext.e0() && !aHEOptimizeRootView2.isDowngradePipeline()) {
                                h hVar4 = new h(str);
                                hVar4.f5158e = true;
                                hVar4.f5155b = aHERuntimeContext.k();
                                h.a aVar2 = new h.a("AHE_Monitor_Optimize", "Optimize_Render_Error_Downgrade", 90004);
                                aVar2.f5163e = aHERuntimeContext.f().toString();
                                hVar4.f5156c.add(aVar2);
                                AHEAppMonitor.h(hVar4);
                                f(aHERuntimeContext);
                            } else {
                                u5.f fVar5 = u5.f.f16403a;
                                if (fVar5.d()) {
                                    StringBuilder sb5 = new StringBuilder("渲染结束 rootView");
                                    sb5.append(Integer.valueOf(aHEOptimizeRootView2.getChildCount()));
                                    sb5.append(" hasError ");
                                    sb5.append(aHERuntimeContext.e0());
                                    sb5.append(" tpl ");
                                    sb5.append(aHERuntimeContext.k() == null ? "tplNull" : aHERuntimeContext.k().name);
                                    fVar5.g("AHEOptimizePipeline", sb5.toString());
                                }
                            }
                            view = aHEOptimizeRootView2;
                            if (aHERuntimeContext.e0()) {
                                AHEAppMonitor.h(aHERuntimeContext.f());
                                view = aHEOptimizeRootView2;
                            }
                        } catch (Throwable th3) {
                            if (aHERenderOptions.f() != 0) {
                                u5.f fVar6 = u5.f.f16403a;
                                if (fVar6.d()) {
                                    StringBuilder sb6 = new StringBuilder("其他线程渲染结束 renderType");
                                    sb6.append(aHERenderOptions.f());
                                    sb6.append(" ");
                                    sb6.append(aHEOptimizeRootView2);
                                    sb6.append("  tpl ");
                                    sb6.append(aHERuntimeContext.k() == null ? "tplNull" : aHERuntimeContext.k().name);
                                    fVar6.g("AHEOptimizePipeline", sb6.toString());
                                }
                            } else if (aHEOptimizeRootView2.getChildCount() == 0 && aHERuntimeContext.e0() && !aHEOptimizeRootView2.isDowngradePipeline()) {
                                h hVar5 = new h(str);
                                hVar5.f5158e = true;
                                hVar5.f5155b = aHERuntimeContext.k();
                                h.a aVar3 = new h.a("AHE_Monitor_Optimize", "Optimize_Render_Error_Downgrade", 90004);
                                aVar3.f5163e = aHERuntimeContext.f().toString();
                                hVar5.f5156c.add(aVar3);
                                AHEAppMonitor.h(hVar5);
                                f(aHERuntimeContext);
                            } else {
                                u5.f fVar7 = u5.f.f16403a;
                                if (fVar7.d()) {
                                    StringBuilder sb7 = new StringBuilder("渲染结束 rootView");
                                    sb7.append(Integer.valueOf(aHEOptimizeRootView2.getChildCount()));
                                    sb7.append(" hasError ");
                                    sb7.append(aHERuntimeContext.e0());
                                    sb7.append(" tpl ");
                                    sb7.append(aHERuntimeContext.k() == null ? "tplNull" : aHERuntimeContext.k().name);
                                    fVar7.g("AHEOptimizePipeline", sb7.toString());
                                }
                            }
                            if (aHERuntimeContext.e0()) {
                                AHEAppMonitor.h(aHERuntimeContext.f());
                            }
                            throw th3;
                        }
                    }
                } else if (aHEOptimizeRootView2.isDowngradePipeline()) {
                    u5.f fVar8 = u5.f.f16403a;
                    if (fVar8.d()) {
                        fVar8.g("AHEOptimizePipeline", "AHEOptimizePipeline loadNode  is downgrade ");
                    }
                    if (aHERenderOptions.f() == 0) {
                        if (aHEOptimizeRootView2.getChildCount() == 0 && aHERuntimeContext.e0() && !aHEOptimizeRootView2.isDowngradePipeline()) {
                            h hVar6 = new h(str);
                            hVar6.f5158e = true;
                            hVar6.f5155b = aHERuntimeContext.k();
                            h.a aVar4 = new h.a("AHE_Monitor_Optimize", "Optimize_Render_Error_Downgrade", 90004);
                            aVar4.f5163e = aHERuntimeContext.f().toString();
                            hVar6.f5156c.add(aVar4);
                            AHEAppMonitor.h(hVar6);
                            f(aHERuntimeContext);
                        } else if (fVar8.d()) {
                            StringBuilder sb8 = new StringBuilder("渲染结束 rootView");
                            sb8.append(Integer.valueOf(aHEOptimizeRootView2.getChildCount()));
                            sb8.append(" hasError ");
                            sb8.append(aHERuntimeContext.e0());
                            sb8.append(" tpl ");
                            sb8.append(aHERuntimeContext.k() == null ? "tplNull" : aHERuntimeContext.k().name);
                            fVar8.g("AHEOptimizePipeline", sb8.toString());
                        }
                    } else if (fVar8.d()) {
                        StringBuilder sb9 = new StringBuilder("其他线程渲染结束 renderType");
                        sb9.append(aHERenderOptions.f());
                        sb9.append(" ");
                        sb9.append(aHEOptimizeRootView2);
                        sb9.append("  tpl ");
                        sb9.append(aHERuntimeContext.k() == null ? "tplNull" : aHERuntimeContext.k().name);
                        fVar8.g("AHEOptimizePipeline", sb9.toString());
                    }
                    view = aHEOptimizeRootView2;
                    if (aHERuntimeContext.e0()) {
                        AHEAppMonitor.h(aHERuntimeContext.f());
                        view = aHEOptimizeRootView2;
                    }
                } else {
                    if (aHERenderOptions.f() != 0) {
                        u5.f fVar9 = u5.f.f16403a;
                        if (fVar9.d()) {
                            StringBuilder sb10 = new StringBuilder("其他线程渲染结束 renderType");
                            sb10.append(aHERenderOptions.f());
                            sb10.append(" ");
                            sb10.append(aHEOptimizeRootView2);
                            sb10.append("  tpl ");
                            sb10.append(aHERuntimeContext.k() == null ? "tplNull" : aHERuntimeContext.k().name);
                            fVar9.g("AHEOptimizePipeline", sb10.toString());
                        }
                    } else if (aHEOptimizeRootView2.getChildCount() == 0 && aHERuntimeContext.e0() && !aHEOptimizeRootView2.isDowngradePipeline()) {
                        h hVar7 = new h(str);
                        hVar7.f5158e = true;
                        hVar7.f5155b = aHERuntimeContext.k();
                        h.a aVar5 = new h.a("AHE_Monitor_Optimize", "Optimize_Render_Error_Downgrade", 90004);
                        aVar5.f5163e = aHERuntimeContext.f().toString();
                        hVar7.f5156c.add(aVar5);
                        AHEAppMonitor.h(hVar7);
                        f(aHERuntimeContext);
                    } else {
                        u5.f fVar10 = u5.f.f16403a;
                        if (fVar10.d()) {
                            StringBuilder sb11 = new StringBuilder("渲染结束 rootView");
                            sb11.append(Integer.valueOf(aHEOptimizeRootView2.getChildCount()));
                            sb11.append(" hasError ");
                            sb11.append(aHERuntimeContext.e0());
                            sb11.append(" tpl ");
                            sb11.append(aHERuntimeContext.k() == null ? "tplNull" : aHERuntimeContext.k().name);
                            fVar10.g("AHEOptimizePipeline", sb11.toString());
                        }
                    }
                    if (aHERuntimeContext.e0()) {
                        AHEAppMonitor.h(aHERuntimeContext.f());
                    }
                    view = null;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        f0<AHERootView> f0Var2 = new f0<>();
        if (view instanceof AHERootView) {
            f0Var2.f((AHERootView) view);
        }
        f0Var2.d(aHERuntimeContext.f());
        return f0Var2;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0071  */
    public final void m(ViewGroup viewGroup, AHEWidgetNode aHEWidgetNode) {
        n5.j jVar;
        LinkedList<AHEWidgetNode> linkedList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-829147490")) {
            iSurgeon.surgeon$dispatch("-829147490", new Object[]{this, aHEWidgetNode, viewGroup});
            return;
        }
        if (AHETraceUtil.e()) {
            AHETraceUtil.b("AHE-Optimize-PROGRESSIVE-RENDER name=" + aHEWidgetNode.getAHERuntimeContext().k().name);
        }
        if (viewGroup != null) {
            h(viewGroup).c();
            if (aHEWidgetNode.getAHERuntimeContext() == null) {
                jVar = null;
                linkedList = null;
            } else {
                AHEWidgetNode aHEWidgetNodeQ = aHEWidgetNode.getAHERuntimeContext().Q();
                n5.e cssStyleSheet = aHEWidgetNodeQ != null ? aHEWidgetNodeQ.getCssStyleSheet() : null;
                if (cssStyleSheet != null) {
                    LinkedList<AHEWidgetNode> linkedList2 = new LinkedList<>();
                    g(aHEWidgetNode, linkedList2);
                    linkedList = linkedList2;
                    jVar = new n5.j(cssStyleSheet);
                } else {
                    jVar = null;
                    linkedList = null;
                }
            }
            j(aHEWidgetNode, viewGroup, AHERenderOptions.f4818l, jVar, linkedList);
        }
        if (AHETraceUtil.e()) {
            AHETraceUtil.c();
        }
    }

    public final void n(AHEWidgetNode aHEWidgetNode, AHEOptimizeRootView aHEOptimizeRootView, AHERenderOptions aHERenderOptions) {
        n5.j jVar;
        LinkedList linkedList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "90799239")) {
            iSurgeon.surgeon$dispatch("90799239", new Object[]{this, aHEWidgetNode, aHEOptimizeRootView, aHERenderOptions});
            return;
        }
        if (AHETraceUtil.e()) {
            AHETraceUtil.b("AHE-Optimize-PROGRESSIVE-RENDER name=" + aHEWidgetNode.getAHERuntimeContext().k().name);
        }
        if (androidx.fragment.app.g0.b(aHEOptimizeRootView)) {
            aHEOptimizeRootView.getFlattenHolder().c();
        }
        if (aHEWidgetNode.getCssStyleSheet() != null) {
            jVar = new n5.j(aHEWidgetNode.getCssStyleSheet());
            linkedList = new LinkedList();
        } else {
            jVar = null;
            linkedList = null;
        }
        j(aHEWidgetNode, aHEOptimizeRootView, aHERenderOptions, jVar, linkedList);
        if (AHETraceUtil.e()) {
            AHETraceUtil.c();
        }
    }

    public final void o(AHESuspenseWidgetNode aHESuspenseWidgetNode, AHEWidgetNode aHEWidgetNode, ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1810956687")) {
            iSurgeon.surgeon$dispatch("1810956687", new Object[]{this, aHESuspenseWidgetNode, aHEWidgetNode, viewGroup});
            return;
        }
        if (AHETraceUtil.e()) {
            AHETraceUtil.b("AHE-Optimize-PROGRESSIVE-RENDER name=" + aHEWidgetNode.getAHERuntimeContext().k().name);
        }
        if (viewGroup instanceof AHESuspenseView) {
            h(viewGroup).c();
            ((AHESuspenseView) viewGroup).setWidgetNode(aHESuspenseWidgetNode);
            j(aHEWidgetNode, viewGroup, AHERenderOptions.f4820n, new n5.j(aHESuspenseWidgetNode.getCssStyleSheet()), aHESuspenseWidgetNode.getPath());
        }
        if (AHETraceUtil.e()) {
            AHETraceUtil.c();
        }
    }

    public final AHEWidgetNode p(AHEWidgetNode aHEWidgetNode, ViewGroup viewGroup, int i10, List<AHEWidgetNode> list, n5.e eVar) {
        AHEWidgetNode aHEWidgetNodeShallowOptimizeClone;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1717348676")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1717348676", new Object[]{this, aHEWidgetNode, viewGroup, Integer.valueOf(i10), list, eVar});
        }
        if (AHETraceUtil.e()) {
            AHETraceUtil.b("AHE-Optimize-PROGRESSIVE-RENDER name=" + aHEWidgetNode.getAHERuntimeContext().k().name);
        }
        AHEWidgetNode aHEWidgetNode2 = null;
        jVar = null;
        n5.j jVar = null;
        if (viewGroup instanceof AHEOptimizeRootView) {
            h(viewGroup).c();
            AHEOptimizeRootView aHEOptimizeRootView = (AHEOptimizeRootView) viewGroup;
            aHEOptimizeRootView.setNeedRecordTrack(false);
            AHEWidgetNode widgetNode = aHEOptimizeRootView.getWidgetNode();
            if (widgetNode == null) {
                aHEWidgetNodeShallowOptimizeClone = aHEWidgetNode.shallowOptimizeClone(aHEWidgetNode.getAHERuntimeContext());
            } else {
                AHERuntimeContext aHERuntimeContext = widgetNode.getAHERuntimeContext();
                AHERuntimeContext aHERuntimeContext2 = aHEWidgetNode.getAHERuntimeContext();
                if (aHERuntimeContext2 == null || aHERuntimeContext == null) {
                    aHEWidgetNodeShallowOptimizeClone = aHEWidgetNode.shallowOptimizeClone(aHEWidgetNode.getAHERuntimeContext());
                } else {
                    if (aHERuntimeContext2.Y() == aHERuntimeContext.Y() && aHERuntimeContext2.X() == aHERuntimeContext.X()) {
                        return widgetNode;
                    }
                    aHEWidgetNodeShallowOptimizeClone = aHEOptimizeRootView.getWidgetNode();
                    k(aHEWidgetNodeShallowOptimizeClone, aHERuntimeContext2);
                }
            }
            AHEWidgetNode aHEWidgetNode3 = aHEWidgetNodeShallowOptimizeClone;
            aHEOptimizeRootView.setWidgetNode(aHEWidgetNode3);
            aHEOptimizeRootView.setUseSysMeasureSpec(true);
            aHEOptimizeRootView.setLayoutOrientation(i10);
            if (eVar != null && list != null) {
                jVar = new n5.j(eVar);
            }
            j(aHEWidgetNode3, viewGroup, AHERenderOptions.f4818l, jVar, list);
            aHEWidgetNode2 = aHEWidgetNode3;
        }
        if (AHETraceUtil.e()) {
            AHETraceUtil.c();
        }
        return aHEWidgetNode2;
    }

    public final void q(h hVar, int i10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1394573016")) {
            iSurgeon.surgeon$dispatch("1394573016", new Object[]{this, hVar, "Pipeline_Render", Integer.valueOf(i10), str, null, Boolean.FALSE});
        } else {
            if (hVar == null || hVar.f5156c == null) {
                return;
            }
            h.a aVar = new h.a("Pipeline", "Pipeline_Render", i10);
            aVar.f5163e = str;
            hVar.f5156c.add(aVar);
        }
    }

    public final void r(AHEOptimizeRootView aHEOptimizeRootView, AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1613669348")) {
            iSurgeon.surgeon$dispatch("-1613669348", new Object[]{this, aHEOptimizeRootView, aHEWidgetNode});
            return;
        }
        ViewGroup.LayoutParams layoutParams = aHEOptimizeRootView.getLayoutParams();
        if (layoutParams == null) {
            aHEOptimizeRootView.setLayoutParams(new ViewGroup.LayoutParams(aHEWidgetNode.getLayoutWidth(), aHEWidgetNode.getLayoutHeight()));
        } else {
            layoutParams.width = aHEWidgetNode.getLayoutWidth();
            layoutParams.height = aHEWidgetNode.getLayoutHeight();
        }
    }

    public r(@NonNull g gVar) {
        super(gVar);
        this.f5311d = new q0();
    }
}
