package ng1;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.RestrictTo;
import com.facebook.d0;
import com.facebook.internal.p0;
import com.taobao.analysis.v3.Constants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.h0;
import kotlin.jvm.JvmStatic;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class r {

    @NotNull
    public final l a;

    public static final class a {
        @JvmStatic
        @RestrictTo({RestrictTo.Scope.GROUP_ID})
        public static void a(@NotNull HashMap map) {
            List listSplit;
            t tVar = t.a;
            if (dh1.a.b(t.class)) {
                return;
            }
            try {
                boolean z = t.c.get();
                t tVar2 = t.a;
                if (!z) {
                    tVar2.b();
                }
                Iterator it = map.entrySet().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    ConcurrentHashMap<String, String> concurrentHashMap = t.e;
                    if (!zHasNext) {
                        String strE = p0.E(concurrentHashMap);
                        tVar2.getClass();
                        if (dh1.a.b(tVar2)) {
                            return;
                        }
                        try {
                            com.facebook.p.d().execute(new com.alibaba.aliexpress.android.search.core.pop.feedback.k(strE, 4));
                            return;
                        } catch (Throwable th) {
                            dh1.a.a(tVar2, th);
                            return;
                        }
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    p0 p0Var = p0.a;
                    int length = str2.length() - 1;
                    int i = 0;
                    boolean z2 = false;
                    while (i <= length) {
                        boolean z3 = kotlin.jvm.internal.i.h(str2.charAt(!z2 ? i : length), 32) <= 0;
                        if (z2) {
                            if (!z3) {
                                break;
                            } else {
                                length--;
                            }
                        } else if (z3) {
                            i++;
                        } else {
                            z2 = true;
                        }
                    }
                    String strN = p0.N(tVar2.c(str, str2.subSequence(i, length + 1).toString()));
                    if (concurrentHashMap.containsKey(str)) {
                        String str3 = concurrentHashMap.get(str);
                        String[] strArr = null;
                        if (str3 != null && (listSplit = new Regex(Constants.Symbol.COMMA).split(str3, 0)) != null) {
                            Object[] array = listSplit.toArray(new String[0]);
                            if (array == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                            }
                            strArr = (String[]) array;
                        }
                        if (strArr == null) {
                            strArr = new String[0];
                        }
                        Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length);
                        kotlin.jvm.internal.i.f(objArrCopyOf, "elements");
                        LinkedHashSet linkedHashSet = new LinkedHashSet(h0.a(objArrCopyOf.length));
                        kotlin.collections.o.y(objArrCopyOf, linkedHashSet);
                        if (linkedHashSet.contains(strN)) {
                            return;
                        }
                        StringBuilder sb = new StringBuilder();
                        if (strArr.length == 0) {
                            sb.append(strN);
                        } else if (strArr.length < 5) {
                            sb.append(str3);
                            sb.append(Constants.Symbol.COMMA);
                            sb.append(strN);
                        } else {
                            int i2 = 1;
                            while (true) {
                                int i3 = i2 + 1;
                                sb.append(strArr[i2]);
                                sb.append(Constants.Symbol.COMMA);
                                if (i3 >= 5) {
                                    break;
                                } else {
                                    i2 = i3;
                                }
                            }
                            sb.append(strN);
                            linkedHashSet.remove(strArr[0]);
                        }
                        concurrentHashMap.put(str, sb.toString());
                    } else {
                        concurrentHashMap.put(str, strN);
                    }
                }
            } catch (Throwable th2) {
                dh1.a.a(t.class, th2);
            }
        }
    }

    public r(@Nullable Context context) {
        this.a = new l(context, (String) null);
    }

    public final void a(@Nullable Bundle bundle, @Nullable String str) {
        com.facebook.p pVar = com.facebook.p.a;
        if (d0.c()) {
            this.a.f(bundle, str);
        }
    }

    public r(@Nullable Context context, @Nullable String str) {
        this.a = new l(context, str);
    }
}
