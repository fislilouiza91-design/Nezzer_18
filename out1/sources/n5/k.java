package n5;

import android.text.TextUtils;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a(c cVar, List<AHEWidgetNode> list) {
        boolean zBooleanValue;
        short s10;
        Integer numValueOf;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "281587367")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("281587367", new Object[]{cVar, list})).booleanValue();
        }
        if (cVar != null) {
            ArrayList arrayList = cVar.f14855a;
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i10 = size - 1;
                int size2 = list.size() - 1;
                boolean[] zArr = new boolean[size];
                while (i10 >= 0 && size2 >= 0) {
                    i iVar = (i) arrayList.get(i10);
                    AHEWidgetNode aHEWidgetNode = list.get(size2);
                    if (zArr[i10] || b(iVar, aHEWidgetNode)) {
                        zArr[i10] = true;
                        if (i10 == 0) {
                            return true;
                        }
                        int i11 = i10 - 1;
                        i iVar2 = (i) arrayList.get(i11);
                        short s11 = iVar.f14867c;
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "258088675")) {
                            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("258088675", new Object[]{Short.valueOf(s11), iVar2})).booleanValue();
                        } else {
                            zBooleanValue = s11 != 2 && ((s10 = iVar2.f14865a) == 1 || s10 == 2);
                        }
                        if (zBooleanValue && !zArr[i11] && b(iVar2, aHEWidgetNode)) {
                            zArr[i11] = true;
                        } else {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (!InstrumentAPI.support(iSurgeon3, "-588998016")) {
                                if (s11 != 2) {
                                    int i12 = size2 - 1;
                                    while (true) {
                                        if (i12 < 0) {
                                            numValueOf = null;
                                            break;
                                        }
                                        if (b(iVar2, list.get(i12))) {
                                            numValueOf = Integer.valueOf(i12);
                                            break;
                                        }
                                        i12--;
                                    }
                                } else {
                                    int i13 = size2 - 1;
                                    if (i13 < 0 || !b(iVar2, list.get(i13))) {
                                        numValueOf = null;
                                        break;
                                    }
                                    numValueOf = Integer.valueOf(i13);
                                }
                            } else {
                                numValueOf = (Integer) iSurgeon3.surgeon$dispatch("-588998016", new Object[]{list, Integer.valueOf(size2), iVar2, Short.valueOf(s11)});
                            }
                            if (numValueOf != null) {
                                size2 = numValueOf.intValue();
                            }
                        }
                        i10--;
                    }
                }
                if (i10 < 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean b(i iVar, AHEWidgetNode aHEWidgetNode) {
        int iIndexOf;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "164061224")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("164061224", new Object[]{iVar, aHEWidgetNode})).booleanValue();
        }
        short s10 = iVar.f14865a;
        String str = iVar.f14866b;
        if (s10 == 1) {
            if (TextUtils.isEmpty(aHEWidgetNode.getClassName())) {
                return false;
            }
            return Arrays.asList(aHEWidgetNode.getClassName().split("\\s+")).contains(str);
        }
        if (s10 != 2) {
            return false;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1676209921")) {
            return ((Boolean) iSurgeon2.surgeon$dispatch("-1676209921", new Object[]{str, aHEWidgetNode})).booleanValue();
        }
        if (!TextUtils.isEmpty(str)) {
            AHEWidgetNode parentWidget = aHEWidgetNode.getParentWidget();
            if (parentWidget == null) {
                return true;
            }
            if ("first-child".equals(str)) {
                if (parentWidget.getChildAt(0) == aHEWidgetNode) {
                    return true;
                }
            } else if ("last-child".equals(str)) {
                int virtualChildCount = parentWidget.getVirtualChildCount();
                if (virtualChildCount > 0 && parentWidget.getChildAt(virtualChildCount - 1) == aHEWidgetNode) {
                    return true;
                }
            } else if (str.startsWith("nth-child(") && (iIndexOf = str.indexOf(")")) != -1 && iIndexOf > 10) {
                try {
                    int i10 = Integer.parseInt(str.substring(11, iIndexOf).trim()) - 1;
                    if (i10 >= 0 && parentWidget.getChildAt(i10) == aHEWidgetNode) {
                        return true;
                    }
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }
}
