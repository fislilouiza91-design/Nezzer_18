package u3;

import anet.channel.entity.ConnType;
import anet.channel.strategy.ConnProtocol;
import anet.channel.strategy.IPConnStrategy;
import anet.channel.util.ALog;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    public static ArrayList a(anet.channel.k kVar, List list, int i10) {
        anet.channel.strategy.d dVar;
        if (i10 == 1) {
            ArrayList arrayList = new ArrayList();
            if (kVar != null) {
                try {
                    boolean zC = kVar.getConnType().c();
                    if (list != null && list.size() != 0) {
                        ListIterator listIterator = list.listIterator();
                        while (listIterator.hasNext()) {
                            e3.a aVar = (e3.a) listIterator.next();
                            if (s3.b.c(aVar.b()) && !(aVar.a().c() ^ zC)) {
                                arrayList.add(new e3.a(aVar.f13017b, "COMPLEX_DEGRADE-" + aVar.f13018c, aVar.f13016a));
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        List listO = anet.channel.strategy.n.a().o(kVar.getConnType().a(), kVar.getRealHost(), kVar.getHost().startsWith("https"));
                        if (!listO.isEmpty()) {
                            int i11 = 0;
                            for (int i12 = 0; i12 < listO.size(); i12++) {
                                anet.channel.strategy.d dVar2 = (anet.channel.strategy.d) listO.get(i12);
                                if (!(ConnType.e(dVar2.getProtocol()).c() ^ zC)) {
                                    int retryTimes = dVar2.getRetryTimes();
                                    for (int i13 = 0; i13 <= retryTimes; i13++) {
                                        i11++;
                                        e3.a aVar2 = new e3.a(kVar.getHost(), "COMPLEX-" + kVar.mSeq + "_" + i11, dVar2);
                                        aVar2.f13019d = i13;
                                        aVar2.f13020e = retryTimes;
                                        arrayList.add(aVar2);
                                    }
                                }
                            }
                            ALog.c("awcn.ComplexUtils", "getIpDegradeList" + arrayList.toString(), null, new Object[0]);
                        }
                    } else {
                        ALog.c("awcn.ComplexUtils", "getIpDegradeList" + arrayList.toString(), null, new Object[0]);
                    }
                } catch (Exception e10) {
                    ALog.d("awcn.ComplexUtils", "getIpDegradeList failed", null, e10, new Object[0]);
                }
            }
            return arrayList;
        }
        if (i10 == 3) {
            ArrayList arrayList2 = new ArrayList();
            if (kVar != null) {
                try {
                    anet.channel.strategy.d connStrategy = kVar.getConnStrategy();
                    ArrayList arrayList3 = new ArrayList();
                    if (list != null && list.size() != 0) {
                        ListIterator listIterator2 = list.listIterator();
                        while (listIterator2.hasNext()) {
                            e3.a aVar3 = (e3.a) listIterator2.next();
                            anet.channel.strategy.d dVar3 = aVar3.f13016a;
                            int iHashCode = dVar3.hashCode();
                            if (!arrayList3.contains(Integer.valueOf(iHashCode)) && !connStrategy.equals(dVar3) && dVar3.getProtocol().name.contains("http2")) {
                                arrayList3.add(Integer.valueOf(iHashCode));
                                e3.a aVar4 = new e3.a(aVar3.f13017b, "COMPLEX_VPN-" + aVar3.f13018c, dVar3);
                                aVar4.f13021f = anet.channel.b.m() * 1000;
                                arrayList2.add(aVar4);
                            }
                        }
                    }
                } catch (Exception e11) {
                    ALog.d("awcn.ComplexUtils", "getComplexVPNIpList failed", null, e11, new Object[0]);
                }
                ALog.f("awcn.ComplexUtils", "getComplexVPNIpList" + arrayList2.toString(), null, new Object[0]);
            }
            return arrayList2;
        }
        if (i10 != 2) {
            return null;
        }
        ArrayList arrayList4 = new ArrayList();
        if (kVar != null) {
            try {
                anet.channel.strategy.d connStrategy2 = kVar.getConnStrategy();
                ArrayList arrayList5 = new ArrayList();
                if (list != null && list.size() != 0) {
                    ListIterator listIterator3 = list.listIterator();
                    while (listIterator3.hasNext()) {
                        e3.a aVar5 = (e3.a) listIterator3.next();
                        if (aVar5 != null && (dVar = aVar5.f13016a) != null) {
                            int iHashCode2 = dVar.hashCode();
                            if (!arrayList5.contains(Integer.valueOf(iHashCode2)) && !connStrategy2.equals(dVar)) {
                                arrayList5.add(Integer.valueOf(iHashCode2));
                                IPConnStrategy iPConnStrategyM96clone = (IPConnStrategy) dVar;
                                if (aVar5.a().b()) {
                                    iPConnStrategyM96clone = iPConnStrategyM96clone.m96clone();
                                    iPConnStrategyM96clone.changeProtocol(ConnProtocol.valueOf("http3_1rtt", CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT));
                                }
                                e3.a aVar6 = new e3.a(aVar5.f13017b, "COMPLEX_STANDBY-" + aVar5.f13018c, iPConnStrategyM96clone);
                                aVar6.f13021f = anet.channel.b.m() * 1000;
                                arrayList4.add(aVar6);
                            }
                        }
                    }
                }
            } catch (Exception e12) {
                ALog.d("awcn.ComplexUtils", "getComplexStandbyList failed", null, e12, new Object[0]);
            }
            ALog.f("awcn.ComplexUtils", "getComplexStandbyList" + arrayList4.toString(), null, new Object[0]);
        }
        return arrayList4;
    }
}
