package q5;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.model.AHELongSparseArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import n5.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Code duplicated, block: B:53:0x0137  */
    /* JADX WARN: Code duplicated, block: B:54:0x0139  */
    /* JADX WARN: Code duplicated, block: B:69:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d3 A[LOOP:0: B:70:0x01cd->B:72:0x01d3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    public final n5.e a(b bVar, AHERuntimeContext aHERuntimeContext) {
        n5.e eVar;
        List list;
        n5.c cVar;
        Object objValueOf;
        n5.e eVar2;
        Iterator it;
        int i10 = 4;
        char c10 = 3;
        char c11 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1945119720")) {
            return (n5.e) iSurgeon.surgeon$dispatch("1945119720", new Object[]{this, bVar, aHERuntimeContext});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        n5.d dVarB = InstrumentAPI.support(iSurgeon2, "-47119953") ? (n5.d) iSurgeon2.surgeon$dispatch("-47119953", new Object[]{this, bVar}) : n5.d.b(bVar);
        if (dVarB == null) {
            return null;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon3, "310498322")) {
            ArrayList arrayList = new ArrayList();
            short sH = bVar.h();
            if (sH == 0) {
                list = null;
            } else {
                int i11 = 0;
                while (i11 < sH) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-32501462")) {
                        Object[] objArr = new Object[i10];
                        objArr[c11] = this;
                        objArr[1] = bVar;
                        objArr[2] = dVarB;
                        objArr[c10] = aHERuntimeContext;
                        cVar = (n5.c) iSurgeon4.surgeon$dispatch("-32501462", objArr);
                    } else {
                        short sH2 = bVar.h();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i12 = 0; i12 < sH2; i12++) {
                            short sH3 = bVar.h();
                            String strA = dVarB.a(bVar.g());
                            short sH4 = bVar.h();
                            i iVar = new i();
                            iVar.f14865a = sH3;
                            iVar.f14866b = strA;
                            iVar.f14867c = sH4;
                            arrayList2.add(iVar);
                        }
                        AHELongSparseArray aHELongSparseArray = new AHELongSparseArray();
                        int i13 = 0;
                        for (short sH5 = bVar.h(); i13 < sH5; sH5 = sH5) {
                            long jG = bVar.g();
                            short sH6 = bVar.h();
                            ISurgeon iSurgeon5 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon5, "-140444560")) {
                                objValueOf = iSurgeon5.surgeon$dispatch("-140444560", new Object[]{this, bVar, Short.valueOf(sH6), dVarB, aHERuntimeContext});
                            } else if (sH6 == 1) {
                                objValueOf = Integer.valueOf(bVar.f());
                            } else if (sH6 == 2) {
                                objValueOf = Long.valueOf(bVar.g());
                            } else if (sH6 == 4) {
                                objValueOf = Double.valueOf(bVar.e());
                            } else if (sH6 == 8) {
                                objValueOf = dVarB.a(bVar.g());
                            } else if (sH6 == 16) {
                                objValueOf = Integer.valueOf(bVar.f());
                            } else if (sH6 == 32) {
                                objValueOf = Integer.valueOf(o6.d.b((float) bVar.e(), aHERuntimeContext.q()));
                            } else if (sH6 == 64) {
                                objValueOf = Integer.valueOf(o6.d.c(aHERuntimeContext.q(), (float) bVar.e()));
                            } else if (sH6 == 256) {
                                objValueOf = dVarB.a(bVar.g());
                            } else if (sH6 != 512) {
                                objValueOf = sH6 != 2048 ? null : Integer.valueOf(o6.d.o((float) bVar.e(), aHERuntimeContext.q()));
                            } else {
                                objValueOf = Integer.valueOf(bVar.f());
                            }
                            if (objValueOf != null) {
                                n5.c.a aVar = new n5.c.a();
                                aVar.f14858a = sH6;
                                aVar.f14859b = objValueOf;
                                aHELongSparseArray.put(jG, aVar);
                            }
                            i13++;
                        }
                        int iF = bVar.f();
                        n5.c cVar2 = new n5.c();
                        c11 = 0;
                        cVar2.f14857c = 0;
                        cVar2.f14855a = new ArrayList(arrayList2);
                        cVar2.f14856b = aHELongSparseArray;
                        cVar2.f14857c = iF;
                        cVar = cVar2;
                    }
                    arrayList.add(cVar);
                    i11++;
                    i10 = 4;
                    c10 = 3;
                }
                eVar = null;
                list = arrayList;
            }
            if (list == null) {
                return eVar;
            }
            eVar2 = new n5.e();
            it = list.iterator();
            while (it.hasNext()) {
                eVar2.a((n5.c) it.next());
            }
            return eVar2;
        }
        list = (List) iSurgeon3.surgeon$dispatch("310498322", new Object[]{this, bVar, dVarB, aHERuntimeContext});
        eVar = null;
        if (list == null) {
            return eVar;
        }
        eVar2 = new n5.e();
        it = list.iterator();
        while (it.hasNext()) {
            eVar2.a((n5.c) it.next());
        }
        return eVar2;
    }
}
