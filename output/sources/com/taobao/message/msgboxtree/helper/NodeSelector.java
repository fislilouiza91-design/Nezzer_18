package com.taobao.message.msgboxtree.helper;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.tree.Tree;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NodeSelector {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class SelectLine {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private CallContext callContext;
        private Map<Class, Selector> instanceCache = new ConcurrentHashMap();
        private List<Node> list;
        private Tree tree;

        public SelectLine(Tree tree, List<Node> list, CallContext callContext) {
            this.tree = tree;
            this.list = list;
        }

        public List<Node> result() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1135117409") ? (List) iSurgeon.surgeon$dispatch("-1135117409", new Object[]{this}) : this.list;
        }

        public SelectLine select(Class<? extends Selector> cls) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-845487533")) {
                return (SelectLine) iSurgeon.surgeon$dispatch("-845487533", new Object[]{this, cls});
            }
            selectBatch(cls);
            return this;
        }

        public SelectLine selectBatch(Class<? extends Selector>... clsArr) {
            Selector selector;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1407019272")) {
                return (SelectLine) iSurgeon.surgeon$dispatch("-1407019272", new Object[]{this, clsArr});
            }
            if (clsArr != null) {
                for (Class<? extends Selector> cls : clsArr) {
                    if (this.instanceCache.containsKey(cls)) {
                        selector = this.instanceCache.get(cls);
                    } else {
                        Selector selector2 = null;
                        try {
                            Selector selectorNewInstance = cls.newInstance();
                            try {
                                this.instanceCache.put(cls, selectorNewInstance);
                                selector = selectorNewInstance;
                            } catch (IllegalAccessException e12) {
                                e = e12;
                                selector2 = selectorNewInstance;
                                e.printStackTrace();
                                selector = selector2;
                            } catch (InstantiationException e13) {
                                e = e13;
                                selector2 = selectorNewInstance;
                                e.printStackTrace();
                                selector = selector2;
                            }
                        } catch (IllegalAccessException e14) {
                            e = e14;
                        } catch (InstantiationException e15) {
                            e = e15;
                        }
                    }
                    if (selector != null) {
                        this.list = selector.select(this.tree, this.list, this.callContext);
                    }
                }
            }
            return this;
        }
    }

    public static class Source {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private CallContext callContext;
        private Tree tree;

        public Source(Tree tree, CallContext callContext) {
            this.tree = tree;
            this.callContext = callContext;
        }

        public SelectLine find(int i12, Code code) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-49805202")) {
                return (SelectLine) iSurgeon.surgeon$dispatch("-49805202", new Object[]{this, Integer.valueOf(i12), code});
            }
            Tree tree = this.tree;
            return new SelectLine(tree, tree.listLinkNode(i12, code), this.callContext);
        }

        public SelectLine from(Code code) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-317098244")) {
                return (SelectLine) iSurgeon.surgeon$dispatch("-317098244", new Object[]{this, code});
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.tree.getNode(code));
            return new SelectLine(this.tree, arrayList, this.callContext);
        }
    }

    public static Source create(Tree tree, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1528662267") ? (Source) iSurgeon.surgeon$dispatch("1528662267", new Object[]{tree, callContext}) : new Source(tree, callContext);
    }
}
