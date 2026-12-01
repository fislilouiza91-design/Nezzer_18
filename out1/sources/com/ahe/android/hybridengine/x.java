package com.ahe.android.hybridengine;

import android.os.Looper;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.expression.parser.AHEListDataDataParser;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.widget.AHELayout;
import com.ahe.android.hybridengine.widget.AHETemplateWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmRequestException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class x {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f6164a = new a();

    public class a extends ThreadLocal<Boolean> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.lang.ThreadLocal
        @Nullable
        public final Boolean initialValue() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1068133952") ? (Boolean) iSurgeon.surgeon$dispatch("1068133952", new Object[]{this}) : Boolean.FALSE;
        }
    }

    public static void a(x xVar, AHERuntimeContext aHERuntimeContext) {
        xVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1467337664")) {
            iSurgeon.surgeon$dispatch("1467337664", new Object[]{xVar, aHERuntimeContext});
            return;
        }
        d5.b bVar = aHERuntimeContext.v().e().f4891p;
        if (bVar != null) {
            d5.f fVar = new d5.f();
            fVar.f12788a = aHERuntimeContext.k();
            fVar.f12791d = aHERuntimeContext.l();
            fVar.f12789b = aHERuntimeContext.t();
            fVar.f12790c = GdmRequestException.CODE_JSONPROCESS_EXCEPTION;
            bVar.e(fVar);
        }
    }

    public final void b(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1267234866")) {
            iSurgeon.surgeon$dispatch("-1267234866", new Object[]{this, aHEWidgetNode});
            return;
        }
        if (aHEWidgetNode != null) {
            aHEWidgetNode.setSourceWidget(aHEWidgetNode);
        }
        if (!(aHEWidgetNode instanceof AHELayout) || aHEWidgetNode.getChildrenCount() <= 0) {
            return;
        }
        if (aHEWidgetNode.getDataParsersExprNode() == null || aHEWidgetNode.getDataParsersExprNode().indexOfKey(AHEListDataDataParser.AHE_PARSER_LISTDATA) <= -1) {
            Iterator<AHEWidgetNode> it = ((AHELayout) aHEWidgetNode).getChildren().iterator();
            while (it.hasNext()) {
                b(it.next());
            }
        }
    }

    public final synchronized boolean c(int i10, AHERuntimeContext aHERuntimeContext, l0 l0Var, AHETemplateItem aHETemplateItem, AHETemplateWidgetNode aHETemplateWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1208092734")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1208092734", new Object[]{this, l0Var, aHETemplateItem, aHERuntimeContext, aHETemplateWidgetNode, Integer.valueOf(i10)})).booleanValue();
        }
        AHEWidgetNode aHEWidgetNodeD = d(aHETemplateItem, aHERuntimeContext, l0Var, i10);
        if (aHEWidgetNodeD == null) {
            b5.b.a("createAndBindTree 失败");
            return false;
        }
        aHETemplateWidgetNode.addChild(aHEWidgetNodeD, false);
        new s0().e(aHEWidgetNodeD);
        return true;
    }

    public final AHEWidgetNode d(AHETemplateItem aHETemplateItem, AHERuntimeContext aHERuntimeContext, l0 l0Var, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1502331410")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("1502331410", new Object[]{this, aHETemplateItem, aHERuntimeContext, l0Var, Integer.valueOf(i10)});
        }
        if (l0Var == null || aHETemplateItem == null || aHERuntimeContext == null) {
            return null;
        }
        AHERuntimeContext aHERuntimeContextB = aHERuntimeContext.b(null);
        if (aHERuntimeContext.X() instanceof JSONObject) {
            b5.b.e("替换掉remote子template的数据");
            aHERuntimeContextB.q0((JSONObject) aHERuntimeContext.X());
        }
        aHERuntimeContextB.o0(aHETemplateItem);
        AHEWidgetNode aHEWidgetNodeJ = l0Var.j(aHERuntimeContextB);
        if (aHEWidgetNodeJ == null) {
            b5.b.a("AHERemoteChildTemplateManager createExpandWtSync manager.getTemplateWT(cloneRtx) == null");
            return null;
        }
        if (aHEWidgetNodeJ.getAHERuntimeContext() != null && aHEWidgetNodeJ.getAHERuntimeContext().e0()) {
            aHERuntimeContextB.f4867k.f5156c.addAll(aHEWidgetNodeJ.getAHERuntimeContext().f4867k.f5156c);
        }
        AHEWidgetNode aHEWidgetNodeDeepClone = aHEWidgetNodeJ.deepClone(aHERuntimeContextB);
        if (i10 == 1) {
            b(aHEWidgetNodeDeepClone);
        }
        return aHEWidgetNodeDeepClone;
    }

    public final void e(AHETemplateItem aHETemplateItem, AHERuntimeContext aHERuntimeContext, AHETemplateWidgetNode aHETemplateWidgetNode, l0 l0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2080138379")) {
            ((Boolean) iSurgeon.surgeon$dispatch("2080138379", new Object[]{this, aHETemplateItem, aHERuntimeContext, aHETemplateWidgetNode, l0Var})).getClass();
            return;
        }
        if (l0Var != null) {
            if (AHEngine.y()) {
                b5.a.a("AHERemoteChildTemplateManager 开始下载模版 " + aHETemplateItem.getIdentifier());
            }
            ArrayList arrayList = new ArrayList();
            aHETemplateItem.setTemplateType(1);
            arrayList.add(aHETemplateItem);
            l0Var.f(arrayList);
        }
    }

    public final AHETemplateItem f(l0 l0Var, AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1611213410") ? (AHETemplateItem) iSurgeon.surgeon$dispatch("1611213410", new Object[]{this, l0Var, aHETemplateItem}) : l0Var.h(aHETemplateItem);
    }

    public final l0 g(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1183199321")) {
            return (l0) iSurgeon.surgeon$dispatch("1183199321", new Object[]{this, aHERuntimeContext});
        }
        if (aHERuntimeContext == null || aHERuntimeContext.v() == null || aHERuntimeContext.v().e() == null) {
            return null;
        }
        return aHERuntimeContext.v().e().f4889n;
    }

    public final boolean h(AHETemplateItem aHETemplateItem, AHETemplateItem aHETemplateItem2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1349163118")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1349163118", new Object[]{this, aHETemplateItem, aHETemplateItem2})).booleanValue();
        }
        return aHETemplateItem != null && aHETemplateItem.version == aHETemplateItem2.version && aHETemplateItem.name.equals(aHETemplateItem2.name);
    }

    public final void i(int i10, AHERuntimeContext aHERuntimeContext, l0 l0Var, AHETemplateItem aHETemplateItem, AHETemplateWidgetNode aHETemplateWidgetNode) {
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-57448674")) {
            ((Boolean) iSurgeon.surgeon$dispatch("-57448674", new Object[]{this, aHETemplateItem, aHERuntimeContext, aHETemplateWidgetNode, l0Var, Integer.valueOf(i10)})).getClass();
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1581577665")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1581577665", new Object[]{this})).booleanValue();
        } else if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            s5.c.o(new y(this, aHETemplateItem, l0Var, aHERuntimeContext, aHETemplateWidgetNode, i10));
            return;
        }
        if (AHEngine.y()) {
            b5.a.b("AHERemoteChildLoadTask", "开始在当前线程处理的remote模版" + aHETemplateItem.getIdentifier());
        }
        j(i10, aHERuntimeContext, l0Var, aHETemplateItem, aHETemplateWidgetNode);
    }

    public final void j(int i10, AHERuntimeContext aHERuntimeContext, l0 l0Var, AHETemplateItem aHETemplateItem, AHETemplateWidgetNode aHETemplateWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "873967710")) {
            return;
        }
        AHETemplateItem aHETemplateItemH = l0Var.h(aHETemplateItem);
        if (aHETemplateItemH != null && aHETemplateItemH.getIdentifier().equals(aHETemplateItem.getIdentifier())) {
            c(i10, aHERuntimeContext, l0Var, aHETemplateItemH, aHETemplateWidgetNode);
            if (AHEngine.y()) {
                b5.a.b("AHERemoteChildTemplateManager", "模版" + aHETemplateItemH.getIdentifier() + "已经存在，直接构建构建完成");
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(aHETemplateItem);
        if (AHEngine.y()) {
            b5.a.b("AHERemoteChildTemplateManager", "模版" + aHETemplateItem.getIdentifier() + "不存在，开始下载");
        }
        l0Var.e(arrayList, new z(this, l0Var, aHERuntimeContext, aHETemplateWidgetNode, i10));
    }
}
