package com.aliexpress.component.countrypickerv3.weight;

import ah1.c;
import android.widget.ListView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import lc0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(ArrayList arrayList, List list, ArrayList arrayList2, ListView listView, String str) {
        int size = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1535800654")) {
            size = ((Integer) iSurgeon.surgeon$dispatch("-1535800654", new Object[]{str, arrayList, list, arrayList2})).intValue();
        } else if (arrayList != null && !arrayList.isEmpty() && !"*".equals(str)) {
            int size2 = arrayList2 != null ? arrayList2.size() : 0;
            if (!"#".equals(str)) {
                int size3 = arrayList.size() - size2;
                for (int size4 = list != null ? list.size() : 0; size4 < size3; size4++) {
                    RegionListView.c cVar = (RegionListView.c) arrayList.get(size4);
                    if (cVar != null && cVar.getN() != null && !cVar.getN().isEmpty() && str.equals(c(cVar.getN().substring(0, 1)))) {
                        size = size4;
                        break;
                    }
                }
            } else {
                size = arrayList.size() - size2;
            }
        }
        if (listView != null) {
            listView.setSelection(size);
            listView.smoothScrollToPosition(size);
        }
    }

    public static String b(int i, int i2, int i3, ArrayList arrayList, List list, ArrayList arrayList2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1573328985")) {
            return (String) iSurgeon.surgeon$dispatch("1573328985", new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), arrayList, list, arrayList2});
        }
        String strD = d(Math.max(0, Math.min(Math.max(0, i2 / 4) + i, i3 - 1)), arrayList, list, arrayList2);
        if (strD == null || strD.isEmpty()) {
            strD = d(i, arrayList, list, arrayList2);
        }
        return (strD == null || (strD.isEmpty() && i + 1 < i3)) ? d(i + 1, arrayList, list, arrayList2) : strD;
    }

    public static String c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2144252258")) {
            return (String) iSurgeon.surgeon$dispatch("-2144252258", new Object[]{str});
        }
        if (str == null || str.trim().isEmpty()) {
            return "#";
        }
        char cCharAt = str.trim().substring(0, 1).charAt(0);
        if (!Pattern.compile("^\\w+$", 64).matcher(cCharAt + InitSecurityBridge.BLANK_STRING).matches()) {
            return "#";
        }
        return (cCharAt + InitSecurityBridge.BLANK_STRING).toUpperCase(Locale.getDefault());
    }

    public static String d(int i, ArrayList arrayList, List list, ArrayList arrayList2) {
        RegionListView.c cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1094306654")) {
            return (String) iSurgeon.surgeon$dispatch("1094306654", new Object[]{Integer.valueOf(i), arrayList, list, arrayList2});
        }
        if (arrayList == null || arrayList.isEmpty() || i < 0) {
            return null;
        }
        int size = list != null ? list.size() : 0;
        int size2 = arrayList2 != null ? arrayList2.size() : 0;
        if (size > 0 && i < size) {
            return "*";
        }
        if (size2 > 0 && i >= arrayList.size() - size2) {
            return "#";
        }
        if (i >= arrayList.size()) {
            if (arrayList.isEmpty() || (cVar = (RegionListView.c) c.a(1, arrayList)) == null || cVar.getN() == null || cVar.getN().isEmpty()) {
                return null;
            }
            return c(cVar.getN().substring(0, 1));
        }
        RegionListView.c cVar2 = (RegionListView.c) arrayList.get(i);
        if (cVar2 == null || cVar2.getN() == null || cVar2.getN().isEmpty()) {
            return null;
        }
        String strC = c(cVar2.getN().substring(0, 1));
        if (strC.isEmpty() && i > 0) {
            for (int i2 = i - 1; i2 >= 0; i2--) {
                RegionListView.c cVar3 = (RegionListView.c) arrayList.get(i2);
                if (cVar3 != null && cVar3.getN() != null && !cVar3.getN().isEmpty()) {
                    String strC2 = c(cVar3.getN().substring(0, 1));
                    if (!strC2.isEmpty()) {
                        return strC2;
                    }
                }
            }
        }
        return strC;
    }

    public static void e(AlphabetIndexView alphabetIndexView, ListView listView, ArrayList arrayList, List list, ArrayList arrayList2) {
        String[] strArr;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-187476705")) {
            iSurgeon.surgeon$dispatch("-187476705", new Object[]{alphabetIndexView, listView, arrayList, list, arrayList2});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1441101290")) {
            strArr = (String[]) iSurgeon2.surgeon$dispatch("-1441101290", new Object[]{arrayList, list, arrayList2});
        } else if (arrayList == null || arrayList.isEmpty()) {
            strArr = new String[0];
        } else {
            ArrayList arrayList3 = new ArrayList();
            if (list != null && !list.isEmpty()) {
                arrayList3.add("*");
            }
            int size = arrayList.size() - (arrayList2 != null ? arrayList2.size() : 0);
            String str = InitSecurityBridge.BLANK_STRING;
            for (int size2 = list != null ? list.size() : 0; size2 < size; size2++) {
                RegionListView.c cVar = (RegionListView.c) arrayList.get(size2);
                if (cVar != null && cVar.getN() != null && !cVar.getN().isEmpty()) {
                    String strC = c(cVar.getN().substring(0, 1));
                    if (!strC.equals(str) && !strC.isEmpty()) {
                        arrayList3.add(strC);
                        str = strC;
                    }
                }
            }
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                arrayList3.add("#");
            }
            strArr = (String[]) arrayList3.toArray(new String[0]);
        }
        alphabetIndexView.setIndexes(strArr);
        alphabetIndexView.setOnIndexSelectedListener(new lc0.a(arrayList, list, arrayList2, listView));
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "2130377805")) {
            iSurgeon3.surgeon$dispatch("2130377805", new Object[]{alphabetIndexView, listView, arrayList, list, arrayList2});
        } else if (listView != null) {
            listView.setOnScrollListener(new b(arrayList, list, arrayList2, alphabetIndexView));
        }
    }
}
