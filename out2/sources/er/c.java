package er;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.j;
import com.aliexpress.android.aeaicart.ui.widget.choicebar.CartChoiceBarView;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface c {

    @SourceDebugExtension({"SMAP\nIRouterLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IRouterLogger.kt\ncom/aliexpress/adc/router/process/IRouterLogger$DefaultImpls\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,88:1\n1855#2,2:89\n1855#2,2:91\n1855#2,2:93\n*S KotlinDebug\n*F\n+ 1 IRouterLogger.kt\ncom/aliexpress/adc/router/process/IRouterLogger$DefaultImpls\n*L\n48#1:89,2\n59#1:91,2\n70#1:93,2\n*E\n"})
    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static void a(@NotNull c cVar, @NotNull String str, @NotNull String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1858526346")) {
                iSurgeon.surgeon$dispatch("-1858526346", new Object[]{cVar, str, str2});
                return;
            }
            i.f(str2, "msg");
            com.aliexpress.adc.utils.d.h("[" + str + "]: " + str2);
        }

        public static void b(@NotNull dr.a aVar, @NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-186364259")) {
                iSurgeon.surgeon$dispatch("-186364259", new Object[]{aVar, str});
            } else {
                i.f(str, "msg");
                com.aliexpress.adc.utils.d.s(str);
            }
        }

        public static void c(@NotNull c cVar, @NotNull String str, @NotNull String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1846547673")) {
                iSurgeon.surgeon$dispatch("-1846547673", new Object[]{cVar, str, str2});
                return;
            }
            i.f(str2, "msg");
            if (TextUtils.isEmpty(str)) {
                com.aliexpress.adc.utils.d.c("router", str2);
                return;
            }
            com.aliexpress.adc.utils.d.c("router", "[" + str + "]:" + str2);
        }

        public static void d(@NotNull fr.a aVar, @NotNull String str, @NotNull Uri uri, @NotNull Uri uri2, @NotNull String str2, boolean z) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "793140776")) {
                iSurgeon.surgeon$dispatch("793140776", new Object[]{aVar, str, uri, uri2, str2, Boolean.valueOf(z)});
                return;
            }
            i.f(str, "msg");
            i.f(uri, "before");
            i.f(uri2, "after");
            if (j.a.f()) {
                try {
                    Set<String> queryParameterNames = uri.getQueryParameterNames();
                    Set<String> queryParameterNames2 = uri2.getQueryParameterNames();
                    LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                    LinkedHashSet<String> linkedHashSet2 = new LinkedHashSet();
                    i.e(queryParameterNames2, "afterQueryList");
                    for (String str3 : queryParameterNames2) {
                        if (!queryParameterNames.contains(str3)) {
                            i.e(str3, "it");
                            linkedHashSet.add(str3);
                        } else if (!i.a(uri.getQueryParameter(str3), uri2.getQueryParameter(str3))) {
                            i.e(str3, "it");
                            linkedHashSet2.add(str3);
                        }
                    }
                    StringBuilder sb = new StringBuilder();
                    if (!linkedHashSet.isEmpty()) {
                        sb.append("add query:");
                        for (String str4 : linkedHashSet) {
                            sb.append('&' + str4 + '=' + uri2.getQueryParameter(str4));
                        }
                    }
                    if (!linkedHashSet.isEmpty() && !linkedHashSet2.isEmpty()) {
                        sb.append(" | ");
                    }
                    if (!linkedHashSet2.isEmpty()) {
                        sb.append("change query:");
                        for (String str5 : linkedHashSet2) {
                            sb.append(str5 + '=' + uri.getQueryParameter(str5) + " => " + str5 + '=' + uri2.getQueryParameter(str5));
                        }
                    }
                    String string = sb.toString();
                    i.e(string, "builder.toString()");
                    if (z) {
                        aVar.e(str2, str + " execute");
                    } else if (TextUtils.isEmpty(string)) {
                        aVar.e(str2, str + " execute");
                    } else {
                        aVar.e(str2, str + CartChoiceBarView.spaceAfterAmount + string);
                    }
                    obj = Result.constructor-impl(l.a);
                } catch (Throwable th) {
                    obj = Result.constructor-impl(g.a(th));
                }
                Throwable th2 = Result.exceptionOrNull-impl(obj);
                if (th2 != null) {
                    aVar.d("router", String.valueOf(th2));
                }
            }
        }
    }
}
