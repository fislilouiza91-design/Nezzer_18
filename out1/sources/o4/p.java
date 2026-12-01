package o4;

import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p extends g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Code duplicated, block: B:15:0x0031  */
    /* JADX WARN: Code duplicated, block: B:16:0x0033 A[Catch: all -> 0x0100, TryCatch #0 {all -> 0x0100, blocks: (B:13:0x002b, B:19:0x003f, B:23:0x0050, B:37:0x0096, B:42:0x00aa, B:45:0x00b3, B:22:0x0047, B:16:0x0033), top: B:59:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:18:0x003e  */
    /* JADX WARN: Code duplicated, block: B:19:0x003f A[Catch: all -> 0x0100, TryCatch #0 {all -> 0x0100, blocks: (B:13:0x002b, B:19:0x003f, B:23:0x0050, B:37:0x0096, B:42:0x00aa, B:45:0x00b3, B:22:0x0047, B:16:0x0033), top: B:59:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0045  */
    /* JADX WARN: Code duplicated, block: B:22:0x0047 A[Catch: all -> 0x0100, TryCatch #0 {all -> 0x0100, blocks: (B:13:0x002b, B:19:0x003f, B:23:0x0050, B:37:0x0096, B:42:0x00aa, B:45:0x00b3, B:22:0x0047, B:16:0x0033), top: B:59:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0056 A[Catch: all -> 0x0026, TRY_ENTER, TryCatch #2 {all -> 0x0026, blocks: (B:8:0x001e, B:25:0x0056, B:27:0x005c, B:29:0x0071, B:31:0x0077, B:33:0x008c, B:36:0x0093, B:39:0x009d, B:41:0x00a3, B:44:0x00b0), top: B:62:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:27:0x005c A[Catch: all -> 0x0026, TryCatch #2 {all -> 0x0026, blocks: (B:8:0x001e, B:25:0x0056, B:27:0x005c, B:29:0x0071, B:31:0x0077, B:33:0x008c, B:36:0x0093, B:39:0x009d, B:41:0x00a3, B:44:0x00b0), top: B:62:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0071 A[Catch: all -> 0x0026, TryCatch #2 {all -> 0x0026, blocks: (B:8:0x001e, B:25:0x0056, B:27:0x005c, B:29:0x0071, B:31:0x0077, B:33:0x008c, B:36:0x0093, B:39:0x009d, B:41:0x00a3, B:44:0x00b0), top: B:62:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0077 A[Catch: all -> 0x0026, TryCatch #2 {all -> 0x0026, blocks: (B:8:0x001e, B:25:0x0056, B:27:0x005c, B:29:0x0071, B:31:0x0077, B:33:0x008c, B:36:0x0093, B:39:0x009d, B:41:0x00a3, B:44:0x00b0), top: B:62:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:33:0x008c A[Catch: all -> 0x0026, TryCatch #2 {all -> 0x0026, blocks: (B:8:0x001e, B:25:0x0056, B:27:0x005c, B:29:0x0071, B:31:0x0077, B:33:0x008c, B:36:0x0093, B:39:0x009d, B:41:0x00a3, B:44:0x00b0), top: B:62:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0093 A[Catch: all -> 0x0026, TRY_LEAVE, TryCatch #2 {all -> 0x0026, blocks: (B:8:0x001e, B:25:0x0056, B:27:0x005c, B:29:0x0071, B:31:0x0077, B:33:0x008c, B:36:0x0093, B:39:0x009d, B:41:0x00a3, B:44:0x00b0), top: B:62:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00b0 A[Catch: all -> 0x0026, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0026, blocks: (B:8:0x001e, B:25:0x0056, B:27:0x005c, B:29:0x0071, B:31:0x0077, B:33:0x008c, B:36:0x0093, B:39:0x009d, B:41:0x00a3, B:44:0x00b0), top: B:62:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00dc A[Catch: all -> 0x00e3, TryCatch #1 {all -> 0x00e3, blocks: (B:47:0x00d4, B:49:0x00dc, B:53:0x00e6), top: B:61:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00e6 A[Catch: all -> 0x00e3, TRY_LEAVE, TryCatch #1 {all -> 0x00e3, blocks: (B:47:0x00d4, B:49:0x00dc, B:53:0x00e6), top: B:61:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x002b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:27:0x005c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:31:0x0077, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:53:0x00e6, please report this as an issue */
    @Override // o4.g
    public final Object b(@Nullable p4.c cVar, AHERuntimeContext aHERuntimeContext) {
        Throwable th2;
        AHERuntimeContext aHERuntimeContext2;
        s4.b bVarB;
        String identifier;
        HashMap map;
        Map<String, s4.d> mapW;
        s4.b.a aVarF;
        AHEWidgetNode aHEWidgetNodeB0;
        AHEWidgetNode aHEWidgetNodeQueryRootWidgetNode;
        byte[] aHEExprBytes;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1175471371")) {
            return iSurgeon.surgeon$dispatch("1175471371", new Object[]{this, cVar, aHERuntimeContext});
        }
        if (cVar != null) {
            try {
                if (!cVar.c()) {
                    try {
                        if (aHERuntimeContext.v() == null) {
                            bVarB = null;
                        } else {
                            bVarB = aHERuntimeContext.v().b();
                        }
                        if (bVarB != null) {
                            if (aHERuntimeContext.k() == null) {
                                identifier = null;
                            } else {
                                identifier = aHERuntimeContext.k().getIdentifier();
                            }
                            if (!bVarB.a(identifier)) {
                                aHEWidgetNodeB0 = aHERuntimeContext.b0();
                                if (aHEWidgetNodeB0 == null) {
                                    b5.a.h(identifier + " 执行表达式失败: thisNode == null");
                                    return null;
                                }
                                aHEWidgetNodeQueryRootWidgetNode = aHEWidgetNodeB0.queryRootWidgetNode();
                                if (aHEWidgetNodeQueryRootWidgetNode == null) {
                                    b5.a.h(identifier + " 执行表达式失败: rootNode == null)");
                                    return null;
                                }
                                aHEExprBytes = aHEWidgetNodeQueryRootWidgetNode.getAHEExprBytes();
                                if (aHEExprBytes != null) {
                                    bVarB.b(identifier, aHEExprBytes);
                                }
                            }
                            map = new HashMap();
                            if (cVar != null && cVar.a() != null) {
                                map.putAll(cVar.a());
                            }
                            mapW = aHERuntimeContext.w();
                            if (mapW != null) {
                                map.putAll(mapW);
                            }
                            aHERuntimeContext2 = aHERuntimeContext;
                            try {
                                aVarF = bVarB.f(aHERuntimeContext2, cVar, identifier, (int) this.f14999c, aHERuntimeContext.t(), map, aHERuntimeContext.v().c(), aHERuntimeContext.v().c(), aHERuntimeContext.v().c());
                                if (aVarF.f15754a) {
                                    return s4.d.L(aVarF.f15756c);
                                }
                                b5.a.h(identifier + " 模板中执行表达式失败: " + aVarF.f15755b);
                                return null;
                            } catch (Throwable th3) {
                                th = th3;
                                th2 = th;
                                n4.a.b(th2);
                                AHEAppMonitor.j(aHERuntimeContext2, 124009, n4.a.a(th2));
                                return null;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        aHERuntimeContext2 = aHERuntimeContext;
                    }
                }
            } catch (Throwable th5) {
                th2 = th5;
                aHERuntimeContext2 = aHERuntimeContext;
                n4.a.b(th2);
                AHEAppMonitor.j(aHERuntimeContext2, 124009, n4.a.a(th2));
                return null;
            }
        } else {
            if (aHERuntimeContext.v() == null) {
                bVarB = null;
            } else {
                bVarB = aHERuntimeContext.v().b();
            }
            if (bVarB != null) {
                if (aHERuntimeContext.k() == null) {
                    identifier = null;
                } else {
                    identifier = aHERuntimeContext.k().getIdentifier();
                }
                if (!bVarB.a(identifier)) {
                    aHEWidgetNodeB0 = aHERuntimeContext.b0();
                    if (aHEWidgetNodeB0 == null) {
                        b5.a.h(identifier + " 执行表达式失败: thisNode == null");
                        return null;
                    }
                    aHEWidgetNodeQueryRootWidgetNode = aHEWidgetNodeB0.queryRootWidgetNode();
                    if (aHEWidgetNodeQueryRootWidgetNode == null) {
                        b5.a.h(identifier + " 执行表达式失败: rootNode == null)");
                        return null;
                    }
                    aHEExprBytes = aHEWidgetNodeQueryRootWidgetNode.getAHEExprBytes();
                    if (aHEExprBytes != null) {
                        bVarB.b(identifier, aHEExprBytes);
                    }
                }
                map = new HashMap();
                if (cVar != null) {
                    map.putAll(cVar.a());
                }
                mapW = aHERuntimeContext.w();
                if (mapW != null) {
                    map.putAll(mapW);
                }
                aHERuntimeContext2 = aHERuntimeContext;
                aVarF = bVarB.f(aHERuntimeContext2, cVar, identifier, (int) this.f14999c, aHERuntimeContext.t(), map, aHERuntimeContext.v().c(), aHERuntimeContext.v().c(), aHERuntimeContext.v().c());
                if (aVarF.f15754a) {
                    return s4.d.L(aVarF.f15756c);
                }
                b5.a.h(identifier + " 模板中执行表达式失败: " + aVarF.f15755b);
                return null;
            }
        }
        return null;
    }
}
