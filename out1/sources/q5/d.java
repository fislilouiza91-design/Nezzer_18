package q5;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.model.AHELongSparseArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Stack;
import o4.i;
import o4.j;
import o4.k;
import o4.l;
import o4.m;
import o4.n;
import o4.p;
import o4.q;
import o4.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AHELongSparseArray<o4.g> f15411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Stack<o4.g> f15412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f15413c;

    public final o4.g a(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1090795924")) {
            return (o4.g) iSurgeon.surgeon$dispatch("1090795924", new Object[]{this, Long.valueOf(j10)});
        }
        AHELongSparseArray<o4.g> aHELongSparseArray = this.f15411a;
        if (aHELongSparseArray != null) {
            return aHELongSparseArray.get(j10);
        }
        return null;
    }

    public final boolean b(int i10, b bVar, AHERuntimeContext aHERuntimeContext) {
        o4.g dVar;
        o4.g pVar;
        byte b10 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-983571256")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-983571256", new Object[]{this, Integer.valueOf(i10), bVar, aHERuntimeContext})).booleanValue();
        }
        if (i10 == 0) {
            return true;
        }
        bVar.b();
        short sH = bVar.h();
        if (sH < 0) {
            aHERuntimeContext.f().f5156c.add(new com.ahe.android.hybridengine.h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70009, "count < 0"));
            return false;
        }
        this.f15411a = new AHELongSparseArray<>(sH);
        int i11 = 0;
        boolean z10 = true;
        while (i11 < sH) {
            long jG = bVar.g();
            bVar.h();
            Stack<o4.g> stack = this.f15412b;
            stack.clear();
            byte bD = bVar.d();
            o4.g gVar = null;
            char c10 = 0;
            while (true) {
                if (bD == 0) {
                    if (gVar != null) {
                        stack.push(gVar);
                    }
                    byte bD2 = bVar.d();
                    if (bD2 == b10) {
                        dVar = new n();
                    } else if (bD2 == 3) {
                        dVar = new o4.c();
                    } else if (bD2 == 5) {
                        dVar = new o4.b();
                        dVar.f15001e = "branch";
                    } else if (bD2 == 4) {
                        dVar = new q();
                        dVar.f15001e = "branch";
                    } else {
                        if (bD2 == 2) {
                            pVar = new r();
                        } else if (bD2 == 6) {
                            pVar = new o4.f();
                        } else if (bD2 == 7) {
                            pVar = new p();
                        } else if (bD2 == 8) {
                            dVar = new o4.a();
                        } else if (bD2 == 9) {
                            dVar = new l();
                        } else if (bD2 == 10) {
                            dVar = new i();
                        } else if (bD2 == 11) {
                            dVar = new o4.h();
                        } else if (bD2 == 12) {
                            dVar = new m();
                        } else if (bD2 == 13) {
                            dVar = new j();
                        } else if (bD2 == 14) {
                            dVar = new k();
                        } else if (bD2 == 15) {
                            dVar = new o4.e();
                        } else {
                            if (bD2 != 16) {
                                return false;
                            }
                            dVar = new o4.d();
                        }
                        dVar = pVar;
                    }
                    long jG2 = bVar.g();
                    dVar.f14999c = jG2;
                    String strA = this.f15413c.a(jG2);
                    dVar.f15001e = strA;
                    if (strA == null && bD2 != 6 && bD2 != 1 && bD2 != 7) {
                        aHERuntimeContext.f().f5156c.add(new com.ahe.android.hybridengine.h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70025, "exprNode.name == null && type != AHEExprNode.Event && type != AHEExprNode.Method exprid" + dVar.f14999c));
                        return false;
                    }
                    gVar = dVar;
                } else if (bD != b10) {
                    aHERuntimeContext.f().f5156c.add(new com.ahe.android.hybridengine.h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70025, androidx.appcompat.view.menu.c.a(bD, "load expr invalidate tag type:")));
                    z10 = false;
                    c10 = 2;
                } else if (stack.size() > 0) {
                    o4.g gVarPop = stack.pop();
                    gVarPop.a(gVar);
                    gVar = gVarPop;
                } else {
                    c10 = 1;
                }
                if (c10 != 0) {
                    break;
                }
                bD = bVar.d();
                b10 = 1;
            }
            this.f15411a.put(jG, gVar);
            i11++;
            b10 = 1;
        }
        if (!z10) {
            com.ahe.android.hybridengine.q.b("Pipeline", "Pipeline_Stage_Load_Binary", 70008, aHERuntimeContext.f().f5156c);
        }
        return z10;
    }
}
