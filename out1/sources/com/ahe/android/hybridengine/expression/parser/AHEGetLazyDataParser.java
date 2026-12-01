package com.ahe.android.hybridengine.expression.parser;

import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.h;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import n4.a;
import o4.g;
import p4.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEGetLazyDataParser extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DATA_PARSER_GET_LAZY = 1669126077659402122L;

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        Object objEvaluateLazyExpression;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "197910008")) {
            return iSurgeon.surgeon$dispatch("197910008", new Object[]{this, objArr, aHERuntimeContext});
        }
        Object lazyValue = null;
        if (aHERuntimeContext != null && objArr != null && objArr.length != 0) {
            Object obj = objArr[0];
            if (obj instanceof String) {
                String str = (String) obj;
                if (aHERuntimeContext.H() != null) {
                    return handlerAsyncLazy(str, aHERuntimeContext);
                }
                AHERootView aHERootViewT = aHERuntimeContext.T();
                if (aHERootViewT != null) {
                    try {
                        lazyValue = aHERootViewT.getLazyValue(str);
                        if (lazyValue != null) {
                            return lazyValue;
                        }
                        synchronized (this) {
                            try {
                                if (aHERootViewT.getLazyValue(str) != null) {
                                    lazyValue = aHERootViewT.getLazyValue(str);
                                } else {
                                    g declareLazy = aHERootViewT.getDeclareLazy(str);
                                    if (declareLazy == null) {
                                        h.a aVar = new h.a("ASTNode", "ASTNode_METHOD_NODE", 100006);
                                        aVar.f5163e = "no found lazy node, key is: " + str;
                                        h hVar = new h("AHE");
                                        hVar.f5156c.add(aVar);
                                        AHEAppMonitor.h(hVar);
                                    }
                                    if (declareLazy != null && (objEvaluateLazyExpression = evaluateLazyExpression(declareLazy, aHERuntimeContext)) != null) {
                                        aHERootViewT.saveLazyValue(str, objEvaluateLazyExpression);
                                        lazyValue = objEvaluateLazyExpression;
                                    }
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        return lazyValue;
                    } catch (Throwable th3) {
                        h.a aVar2 = new h.a("ASTNode", "ASTNode_METHOD_NODE", 100006);
                        aVar2.f5163e = a.a(th3);
                        h hVar2 = new h("AHE");
                        hVar2.f5156c.add(aVar2);
                        AHEAppMonitor.h(hVar2);
                    }
                }
            }
        }
        return lazyValue;
    }

    public Object evaluateLazyExpression(g gVar, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-583952622")) {
            return iSurgeon.surgeon$dispatch("-583952622", new Object[]{this, gVar, aHERuntimeContext});
        }
        ArrayList arrayList = gVar.f14998b;
        if (arrayList != null && arrayList.size() <= 1) {
            return ((g) arrayList.get(0)).b(new e(-6556197585829778010L), aHERuntimeContext);
        }
        return null;
    }

    public Object handlerAsyncLazy(String str, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-147175168")) {
            return iSurgeon.surgeon$dispatch("-147175168", new Object[]{this, str, aHERuntimeContext});
        }
        g gVar = aHERuntimeContext.H().get(str);
        if (gVar == null) {
            return null;
        }
        return evaluateLazyExpression(gVar, aHERuntimeContext);
    }
}
