package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Iterator;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\npropertiesConventionUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 propertiesConventionUtil.kt\norg/jetbrains/kotlin/load/java/PropertiesConventionUtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,102:1\n774#2:103\n865#2,2:104\n*S KotlinDebug\n*F\n+ 1 propertiesConventionUtil.kt\norg/jetbrains/kotlin/load/java/PropertiesConventionUtilKt\n*L\n90#1:103\n90#1:104,2\n*E\n"})
public final class e0 {
    public static kotlin.reflect.jvm.internal.impl.name.f a(kotlin.reflect.jvm.internal.impl.name.f fVar, String str, String str2, int i) {
        char cCharAt;
        char cCharAt2;
        Integer next;
        boolean z = (i & 4) != 0;
        if ((i & 8) != 0) {
            str2 = null;
        }
        if (!fVar.b) {
            String strD = fVar.d();
            if (kotlin.text.t.t(strD, str, false) && strD.length() != str.length() && ('a' > (cCharAt = strD.charAt(str.length())) || cCharAt >= '{')) {
                if (str2 != null) {
                    return kotlin.reflect.jvm.internal.impl.name.f.i(str2.concat(kotlin.text.w.I(strD, str)));
                }
                if (!z) {
                    return fVar;
                }
                String strI = kotlin.text.w.I(strD, str);
                if (strI.length() != 0 && vw1.a.b(0, strI)) {
                    if (strI.length() != 1 && vw1.a.b(1, strI)) {
                        Iterator<Integer> it = new IntRange(0, strI.length() - 1).iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (vw1.a.b(next.intValue(), strI));
                        Integer num = next;
                        if (num != null) {
                            int iIntValue = num.intValue() - 1;
                            String strSubstring = strI.substring(0, iIntValue);
                            kotlin.jvm.internal.i.e(strSubstring, "substring(...)");
                            String strC = vw1.a.c(strSubstring);
                            String strSubstring2 = strI.substring(iIntValue);
                            kotlin.jvm.internal.i.e(strSubstring2, "substring(...)");
                            strI = strC.concat(strSubstring2);
                        } else {
                            strI = vw1.a.c(strI);
                        }
                    } else if (strI.length() != 0 && 'A' <= (cCharAt2 = strI.charAt(0)) && cCharAt2 < '[') {
                        char lowerCase = Character.toLowerCase(cCharAt2);
                        String strSubstring3 = strI.substring(1);
                        kotlin.jvm.internal.i.e(strSubstring3, "substring(...)");
                        strI = lowerCase + strSubstring3;
                    }
                }
                if (kotlin.reflect.jvm.internal.impl.name.f.j(strI)) {
                    return kotlin.reflect.jvm.internal.impl.name.f.i(strI);
                }
            }
        }
        return null;
    }
}
