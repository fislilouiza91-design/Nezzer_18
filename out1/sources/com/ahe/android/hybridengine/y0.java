package com.ahe.android.hybridengine;

import com.ahe.android.hybridengine.widget.AHEScrollLayoutBase;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.richtext.AHERichTextWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class y0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f6172a;

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1156380380") ? ((Integer) iSurgeon.surgeon$dispatch("-1156380380", new Object[]{this})).intValue() : this.f6172a;
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2107789912")) {
                iSurgeon.surgeon$dispatch("-2107789912", new Object[]{this});
            } else {
                this.f6172a++;
            }
        }
    }

    public final AHEWidgetNode a(AHEScrollLayoutBase aHEScrollLayoutBase, AHEWidgetNode aHEWidgetNode, Map<Integer, AHEWidgetNode> map, a aVar) {
        List<AHEWidgetNode> itemWidgets;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-103153315")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("-103153315", new Object[]{this, aHEScrollLayoutBase, aHEWidgetNode, map, aVar});
        }
        if (aHEWidgetNode != null && !aHEWidgetNode.changed(aHEScrollLayoutBase) && (itemWidgets = aHEScrollLayoutBase.getItemWidgets()) != null) {
            int size = itemWidgets.size();
            for (int i10 = 0; i10 < size; i10++) {
                AHEWidgetNode aHEWidgetNode2 = itemWidgets.get(i10);
                AHEWidgetNode aHEWidgetNodeC = c(aHEWidgetNode2, map, aVar);
                if (aHEWidgetNodeC != null && aHEWidgetNodeC != aHEWidgetNode2 && aHEWidgetNode2.getWidthLayoutState() != 4 && aHEWidgetNode2.getHeightLayoutState() != 4) {
                    aVar.b();
                    itemWidgets.set(i10, aHEWidgetNodeC);
                    AHERuntimeContext aHERuntimeContext = aHEScrollLayoutBase.getAHERuntimeContext();
                    if (aHERuntimeContext != null) {
                        aHEWidgetNodeC.setAHERuntimeContext(aHERuntimeContext.l0(aHEWidgetNodeC, aHEWidgetNode2));
                    }
                }
            }
        }
        return aHEScrollLayoutBase;
    }

    public final AHEWidgetNode b(AHEWidgetNode aHEWidgetNode, AHEWidgetNode aHEWidgetNode2, AHERuntimeContext aHERuntimeContext) {
        Map<Integer, AHEWidgetNode> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1368949180")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("1368949180", new Object[]{this, aHEWidgetNode, aHEWidgetNode2, aHERuntimeContext});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-311959894")) {
            return (AHEWidgetNode) iSurgeon2.surgeon$dispatch("-311959894", new Object[]{this, aHEWidgetNode, aHEWidgetNode2, aHERuntimeContext});
        }
        u5.f fVar = u5.f.f16403a;
        if (fVar.d()) {
            fVar.g("ExpandNodeDiff", "----------------深度遍历开始----------");
        }
        if (aHEWidgetNode == aHEWidgetNode2) {
            return aHEWidgetNode2;
        }
        if (aHEWidgetNode2 == null) {
            return null;
        }
        if (aHEWidgetNode.getAutoId() != aHEWidgetNode2.getAutoId()) {
            return aHEWidgetNode2;
        }
        long jNanoTime = System.nanoTime();
        aHEWidgetNode2.updateLayoutState(17, 0);
        d(aHEWidgetNode2);
        long jNanoTime2 = System.nanoTime() - jNanoTime;
        if (fVar.d()) {
            fVar.g("ExpandNodeDiff", "Diff测试性能埋点：推测树的生成：" + String.valueOf(jNanoTime2 / 1000000.0f));
        }
        long jNanoTime3 = System.nanoTime();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1724952146")) {
            map = (Map) iSurgeon3.surgeon$dispatch("1724952146", new Object[]{this, aHEWidgetNode});
        } else {
            LinkedList linkedList = new LinkedList();
            HashMap map2 = new HashMap();
            linkedList.add(aHEWidgetNode);
            while (!linkedList.isEmpty()) {
                int size = linkedList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    AHEWidgetNode aHEWidgetNode3 = (AHEWidgetNode) linkedList.poll();
                    if (aHEWidgetNode3 != null) {
                        map2.put(Integer.valueOf(aHEWidgetNode3.getAutoId()), aHEWidgetNode3);
                        aHEWidgetNode3.setChanged(false);
                        List<AHEWidgetNode> itemWidgets = aHEWidgetNode3 instanceof AHEScrollLayoutBase ? ((AHEScrollLayoutBase) aHEWidgetNode3).getItemWidgets() : aHEWidgetNode3.getChildren();
                        if (itemWidgets != null) {
                            linkedList.addAll(itemWidgets);
                        }
                    }
                }
            }
            map = map2;
        }
        long jNanoTime4 = System.nanoTime() - jNanoTime3;
        u5.f fVar2 = u5.f.f16403a;
        if (fVar2.d()) {
            fVar2.g("ExpandNodeDiff", "Diff测试性能埋点：老树 map 的生成：" + String.valueOf(jNanoTime4 / 1000000.0f));
        }
        a aVar = new a();
        aVar.f6172a = 0;
        AHEWidgetNode aHEWidgetNodeC = c(aHEWidgetNode2, map, aVar);
        if (map.size() > 0) {
            float fA = aVar.a() / (map.size() * 1.0f);
            aHERuntimeContext.i0("expandDiffHitRate", String.valueOf(fA));
            if (fVar2.d()) {
                fVar2.g("ExpandNodeDiff", "Diff测试性能埋点：child复用率" + String.valueOf(fA));
            }
        }
        long jNanoTime5 = System.nanoTime() - jNanoTime;
        if (fVar2.d()) {
            fVar2.g("ExpandNodeDiff", "Diff测试性能埋点：算法总耗时" + String.valueOf(jNanoTime5 / 1000000.0f));
        }
        return aHEWidgetNodeC;
    }

    public final AHEWidgetNode c(AHEWidgetNode aHEWidgetNode, Map<Integer, AHEWidgetNode> map, a aVar) {
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1112993201")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("1112993201", new Object[]{this, aHEWidgetNode, map, aVar});
        }
        if (aHEWidgetNode == null) {
            return null;
        }
        AHEWidgetNode aHEWidgetNode2 = map.get(Integer.valueOf(aHEWidgetNode.getAutoId()));
        if (aHEWidgetNode2 != null) {
            if (aHEWidgetNode instanceof AHEScrollLayoutBase) {
                return a((AHEScrollLayoutBase) aHEWidgetNode, aHEWidgetNode2, map, aVar);
            }
            if (aHEWidgetNode2.changed(aHEWidgetNode)) {
                aHEWidgetNode2 = aHEWidgetNode;
            } else {
                int childrenCount = aHEWidgetNode.getChildrenCount();
                for (int i10 = 0; i10 < childrenCount; i10++) {
                    AHEWidgetNode childAt = aHEWidgetNode.getChildAt(i10);
                    if (childAt instanceof AHERichTextWidgetNode) {
                        AHEWidgetNode aHEWidgetNode3 = map.get(Integer.valueOf(childAt.getAutoId()));
                        if (aHEWidgetNode3 != null && !((AHERichTextWidgetNode) childAt).changed(aHEWidgetNode3, map)) {
                            aVar.b();
                            e(aHEWidgetNode3, i10, childAt);
                        }
                    } else if (childAt instanceof AHEScrollLayoutBase) {
                        a((AHEScrollLayoutBase) childAt, map.get(Integer.valueOf(childAt.getAutoId())), map, aVar);
                    } else {
                        AHEWidgetNode aHEWidgetNodeC = c(childAt, map, aVar);
                        if (aHEWidgetNodeC != null && aHEWidgetNodeC != childAt) {
                            aVar.b();
                            e(aHEWidgetNodeC, i10, childAt);
                        }
                    }
                }
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1602608073")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1602608073", new Object[]{this, aHEWidgetNode, aHEWidgetNode2})).booleanValue();
            } else if (aHEWidgetNode.getChildrenCount() == 0 && aHEWidgetNode2.getChildrenCount() == 0) {
                zBooleanValue = true;
            }
            if (zBooleanValue) {
                return aHEWidgetNode2;
            }
        }
        return aHEWidgetNode;
    }

    public final void d(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1619324329")) {
            iSurgeon.surgeon$dispatch("-1619324329", new Object[]{this, aHEWidgetNode});
            return;
        }
        if (aHEWidgetNode == null) {
            return;
        }
        aHEWidgetNode.setChanged(true);
        int childrenCount = aHEWidgetNode.getChildrenCount();
        for (int i10 = 0; i10 < childrenCount; i10++) {
            AHEWidgetNode childAt = aHEWidgetNode.getChildAt(i10);
            childAt.updateLayoutState(aHEWidgetNode.getLayoutState(), childAt.getChildrenCount());
            d(childAt);
        }
    }

    public final void e(AHEWidgetNode aHEWidgetNode, int i10, AHEWidgetNode aHEWidgetNode2) {
        AHEWidgetNode parentWidget;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2050794436")) {
            iSurgeon.surgeon$dispatch("-2050794436", new Object[]{this, aHEWidgetNode, aHEWidgetNode2, Integer.valueOf(i10)});
        } else {
            if (aHEWidgetNode2.getWidthLayoutState() == 4 || aHEWidgetNode2.getHeightLayoutState() == 4 || (parentWidget = aHEWidgetNode2.getParentWidget()) == null) {
                return;
            }
            parentWidget.replaceChild(aHEWidgetNode, i10, aHEWidgetNode2);
        }
    }
}
