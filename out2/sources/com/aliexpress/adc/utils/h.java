package com.aliexpress.adc.utils;

import android.text.TextUtils;
import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nComboUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComboUtil.kt\ncom/aliexpress/adc/utils/ComboUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,213:1\n1855#2,2:214\n1855#2,2:216\n1864#2,3:218\n1864#2,3:221\n1864#2,3:224\n*S KotlinDebug\n*F\n+ 1 ComboUtil.kt\ncom/aliexpress/adc/utils/ComboUtil\n*L\n104#1:214,2\n127#1:216,2\n156#1:218,3\n181#1:221,3\n197#1:224,3\n*E\n"})
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public interface a {
        void a(@NotNull List<String> list, @NotNull List<String> list2);
    }

    @JvmStatic
    @NotNull
    public static final List<String> a(@NotNull String str) {
        String strSubstring;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1003058267")) {
            return (List) iSurgeon.surgeon$dispatch("-1003058267", new Object[]{str});
        }
        kotlin.jvm.internal.i.f(str, "comboUrl");
        String strB = g.b(str);
        if (strB == null || strB.length() == 0 || !g.a.e(strB)) {
            return EmptyList.INSTANCE;
        }
        int iC = kotlin.text.w.C(str, "??", 0, false, 6);
        if (iC > strB.length()) {
            strSubstring = str.substring(strB.length(), iC);
            kotlin.jvm.internal.i.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        } else {
            strSubstring = InitSecurityBridge.BLANK_STRING;
        }
        String strSubstring2 = str.substring(iC + 2);
        kotlin.jvm.internal.i.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
        ArrayList<String> arrayListJ0 = kotlin.collections.y.j0(kotlin.text.w.M(strSubstring2, new String[]{","}, 0, 6));
        ArrayList arrayList = new ArrayList();
        try {
            if (arrayListJ0.size() == 1 && kotlin.text.t.t((String) arrayListJ0.get(0), "/", false)) {
                String strSubstring3 = ((String) arrayListJ0.get(0)).substring(1, ((String) arrayListJ0.get(0)).length());
                kotlin.jvm.internal.i.e(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                arrayListJ0.clear();
                arrayListJ0.add(strSubstring3);
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        for (String str2 : arrayListJ0) {
            if (!TextUtils.isEmpty(str2)) {
                arrayList.add(strB + strSubstring + str2);
            }
        }
        return arrayList;
    }

    @JvmStatic
    @Nullable
    public static final Map<String, String> b(@Nullable String str, @NotNull List<String> list, @NotNull String str2, @Nullable a aVar) {
        String strConcat;
        Object obj;
        String str3;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1076563504")) {
            return (Map) iSurgeon.surgeon$dispatch("-1076563504", new Object[]{str, list, str2, aVar});
        }
        kotlin.jvm.internal.i.f(list, "comboModules");
        kotlin.jvm.internal.i.f(str2, "source");
        int iF = AdcConfigManager.a.f(21, "cdn_download_combo_size");
        int size = list.size();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1903976292")) {
            strConcat = (String) iSurgeon2.surgeon$dispatch("1903976292", new Object[]{str});
        } else {
            String strB = g.b(str);
            if (strB == null) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1584321390")) {
                    strConcat = (String) iSurgeon3.surgeon$dispatch("1584321390", new Object[0]);
                } else if (j.a.g(false)) {
                    strConcat = "https://dev.g.alicdn.com/??";
                } else {
                    strConcat = "https://" + g.a.a() + "??";
                }
            } else {
                strConcat = strB.concat("??");
            }
        }
        String str4 = strConcat;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < size) {
            int i2 = i + iF;
            List<String> listSubList = list.subList(i, size >= i2 ? i2 : size);
            String str5 = str4;
            int i3 = 0;
            for (Object obj2 : listSubList) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    kotlin.collections.r.l();
                    throw null;
                }
                String str6 = (String) obj2;
                if (i3 == listSubList.size() - 1) {
                    StringBuilder sbA = m0.b.a(str5);
                    sbA.append(d(str6));
                    string = sbA.toString();
                    iF = iF;
                } else {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "243508054")) {
                        str3 = (String) iSurgeon4.surgeon$dispatch("243508054", new Object[]{str6, Integer.valueOf(i3)});
                    } else {
                        kotlin.jvm.internal.i.f(str6, DialogData.ActionBtn.ACTION_URL);
                        str3 = String.format(kotlin.text.t.l(str6, ".css", false) ? "gcom/sep/0.0.1/%s.css" : "gcom/sep/0.0.1/%s.js", Arrays.copyOf(new Object[]{Character.valueOf("abcdefghijklmnopqrstuvwxyz".charAt(i3 % 26))}, 1));
                    }
                    StringBuilder sbA2 = m0.b.a(str5);
                    sbA2.append(d(str6));
                    sbA2.append(',');
                    sbA2.append(str3);
                    sbA2.append(',');
                    string = sbA2.toString();
                }
                str5 = string;
                i3 = i4;
                iF = iF;
            }
            int i5 = iF;
            try {
                String str7 = str5;
                try {
                    String strH = or.c.h(4, str7, str2.equals("adc-runtime") ? "adc-runtime" : "adc-upr");
                    StringBuilder sb = new StringBuilder();
                    sb.append("[downloadComboResourceMap]: source = ");
                    sb.append(str2);
                    sb.append(", comboUrl: ");
                    sb.append(str7);
                    sb.append(" content isValid: ");
                    sb.append(strH != null);
                    d.w(sb.toString());
                    if (strH != null) {
                        List<String> listM = kotlin.text.w.M(strH, new String[]{"/*! ASSET_SEP */"}, 0, 6);
                        if (listM.size() == listSubList.size()) {
                            aVar.a(listSubList, listM);
                            int i6 = 0;
                            for (Object obj3 : listSubList) {
                                int i7 = i6 + 1;
                                if (i6 < 0) {
                                    kotlin.collections.r.l();
                                    throw null;
                                }
                                arrayList.add(listM.get(i6));
                                i6 = i7;
                            }
                        } else {
                            d.l("[downloadComboResourceMap]: " + str2 + ", size not match , comboUrl: " + str7 + ':' + listM.size() + '/' + (listSubList.size() + 1));
                        }
                    }
                    obj = Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th) {
                    th = th;
                    obj = Result.constructor-impl(kotlin.g.a(th));
                }
            } catch (Throwable th2) {
                th = th2;
            }
            Throwable th3 = Result.exceptionOrNull-impl(obj);
            if (th3 != null) {
                arrayList.add(null);
                com.aliexpress.service.utils.l.c("ComboUtil", String.valueOf(th3), new Object[0]);
            }
            i = i2;
            iF = i5;
        }
        if (arrayList.size() == 0 || arrayList.size() != list.size()) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i8 = 0;
        for (Object obj4 : arrayList) {
            int i9 = i8 + 1;
            if (i8 < 0) {
                kotlin.collections.r.l();
                throw null;
            }
            String str8 = (String) obj4;
            if (str8 == null) {
                return null;
            }
            linkedHashMap.put(list.get(i8), str8);
            i8 = i9;
        }
        return linkedHashMap;
    }

    @JvmStatic
    @NotNull
    public static final String c(@Nullable String str, @NotNull List<String> list) {
        String strB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1749843662")) {
            return (String) iSurgeon.surgeon$dispatch("1749843662", new Object[]{str, list});
        }
        kotlin.jvm.internal.i.f(list, "modules");
        if (list.isEmpty()) {
            return InitSecurityBridge.BLANK_STRING;
        }
        StringBuilder sb = new StringBuilder();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-655331064")) {
            strB = (String) iSurgeon2.surgeon$dispatch("-655331064", new Object[]{str});
        } else {
            strB = g.b(str);
            if (strB == null || strB.length() == 0) {
                strB = "https://" + g.a.a();
            }
        }
        String strB2 = a0.b(sb, strB, "??");
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            strB2 = strB2 + ((String) it.next()) + ',';
        }
        if (!kotlin.text.t.l(strB2, ",", false)) {
            return strB2;
        }
        String strSubstring = strB2.substring(0, strB2.length() - 1);
        kotlin.jvm.internal.i.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    @JvmStatic
    @NotNull
    public static final String d(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1315576261")) {
            return (String) iSurgeon.surgeon$dispatch("1315576261", new Object[]{str});
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        if (g.d(str)) {
            return g.c(str);
        }
        d.l("comboUrl failed: ".concat(str));
        return InitSecurityBridge.BLANK_STRING;
    }

    @JvmStatic
    public static final boolean e(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-219715546")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-219715546", new Object[]{str})).booleanValue();
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        String strB = g.b(str);
        if (strB == null) {
            return false;
        }
        return g.a.e(strB);
    }

    @JvmStatic
    public static final boolean f(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1241151362")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1241151362", new Object[]{str})).booleanValue();
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        return g.d(str);
    }
}
