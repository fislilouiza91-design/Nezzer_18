package kotlin.text;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.y;
import kotlin.internal.IntrinsicConstEvaluation;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nIndent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Indent.kt\nkotlin/text/StringsKt__IndentKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,129:1\n119#1,2:131\n121#1,4:146\n126#1,2:159\n119#1,2:168\n121#1,4:183\n126#1,2:190\n1#2:130\n1#2:156\n1#2:187\n1#2:211\n1583#3,11:133\n1878#3,2:144\n1880#3:157\n1594#3:158\n774#3:161\n865#3,2:162\n1563#3:164\n1634#3,3:165\n1583#3,11:170\n1878#3,2:181\n1880#3:188\n1594#3:189\n1583#3,11:198\n1878#3,2:209\n1880#3:212\n1594#3:213\n158#4,6:150\n158#4,6:192\n*S KotlinDebug\n*F\n+ 1 Indent.kt\nkotlin/text/StringsKt__IndentKt\n*L\n42#1:131,2\n42#1:146,4\n42#1:159,2\n83#1:168,2\n83#1:183,4\n83#1:190,2\n42#1:156\n83#1:187\n120#1:211\n42#1:133,11\n42#1:144,2\n42#1:157\n42#1:158\n79#1:161\n79#1:162,2\n80#1:164\n80#1:165,3\n83#1:170,11\n83#1:181,2\n83#1:188\n83#1:189\n120#1:198,11\n120#1:209,2\n120#1:212\n120#1:213\n43#1:150,6\n107#1:192,6\n*E\n"})
public class p extends o {
    @IntrinsicConstEvaluation
    @NotNull
    public static String b(@NotNull String str) {
        List listB;
        int length;
        kotlin.jvm.internal.i.f(str, "<this>");
        h hVar = new h(str);
        if (hVar.hasNext()) {
            Object next = hVar.next();
            if (hVar.hasNext()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (hVar.hasNext()) {
                    arrayList.add(hVar.next());
                }
                listB = arrayList;
            } else {
                listB = kotlin.collections.q.b(next);
            }
        } else {
            listB = EmptyList.INSTANCE;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listB) {
            if (!w.E((String) obj)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(kotlin.collections.s.m(arrayList2));
        Iterator it = arrayList2.iterator();
        while (true) {
            length = 0;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            int length2 = str2.length();
            while (true) {
                if (length >= length2) {
                    length = -1;
                    break;
                }
                if (!c.b(str2.charAt(length))) {
                    break;
                }
                length++;
            }
            if (length == -1) {
                length = str2.length();
            }
            arrayList3.add(Integer.valueOf(length));
        }
        Integer num = (Integer) y.S(arrayList3);
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listB.size();
        int iF = kotlin.collections.r.f(listB);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : listB) {
            int i = length + 1;
            String strSubstring = null;
            if (length < 0) {
                kotlin.collections.r.l();
                throw null;
            }
            String str3 = (String) obj2;
            if ((length != 0 && length != iF) || !w.E(str3)) {
                kotlin.jvm.internal.i.f(str3, "<this>");
                if (iIntValue < 0) {
                    throw new IllegalArgumentException(androidx.core.os.l.c(iIntValue, "Requested character count ", " is less than zero.").toString());
                }
                int length4 = str3.length();
                if (iIntValue <= length4) {
                    length4 = iIntValue;
                }
                strSubstring = str3.substring(length4);
                kotlin.jvm.internal.i.e(strSubstring, "substring(...)");
            }
            if (strSubstring != null) {
                arrayList4.add(strSubstring);
            }
            length = i;
        }
        StringBuilder sb = new StringBuilder(length3);
        y.M(arrayList4, sb, "\n", null, null, null, 124);
        return sb.toString();
    }

    public static String c(String str) {
        List listB;
        kotlin.jvm.internal.i.f(str, "<this>");
        if (w.E("|")) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        h hVar = new h(str);
        if (hVar.hasNext()) {
            Object next = hVar.next();
            if (hVar.hasNext()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (hVar.hasNext()) {
                    arrayList.add(hVar.next());
                }
                listB = arrayList;
            } else {
                listB = kotlin.collections.q.b(next);
            }
        } else {
            listB = EmptyList.INSTANCE;
        }
        int length = str.length();
        listB.size();
        int iF = kotlin.collections.r.f(listB);
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        for (Object obj : listB) {
            int i2 = i + 1;
            String strSubstring = null;
            if (i < 0) {
                kotlin.collections.r.l();
                throw null;
            }
            String str2 = (String) obj;
            if ((i != 0 && i != iF) || !w.E(str2)) {
                int length2 = str2.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        i3 = -1;
                        break;
                    }
                    if (!c.b(str2.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                if (i3 != -1 && t.s(str2, i3, "|", false)) {
                    strSubstring = str2.substring("|".length() + i3);
                    kotlin.jvm.internal.i.e(strSubstring, "substring(...)");
                }
                if (strSubstring == null) {
                    strSubstring = str2;
                }
            }
            if (strSubstring != null) {
                arrayList2.add(strSubstring);
            }
            i = i2;
        }
        StringBuilder sb = new StringBuilder(length);
        y.M(arrayList2, sb, "\n", null, null, null, 124);
        return sb.toString();
    }
}
