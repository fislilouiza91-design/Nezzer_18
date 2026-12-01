package u90;

import android.content.Context;
import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.nav.End2EndMonitorReportInterceptor;
import com.aliexpress.app.init.nav.FoldAdaptInterceptor;
import com.aliexpress.global.arch.navigation.service.NavExpandInterceptor;
import com.aliexpress.service.nav.Nav;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.collections.s;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nHighPriorityNavInterceptorManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HighPriorityNavInterceptorManager.kt\ncom/aliexpress/app/init/nav/HighPriorityNavInterceptorManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,57:1\n1563#2:58\n1634#2,3:59\n*S KotlinDebug\n*F\n+ 1 HighPriorityNavInterceptorManager.kt\ncom/aliexpress/app/init/nav/HighPriorityNavInterceptorManager\n*L\n39#1:58\n39#1:59,3\n*E\n"})
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final g a = new g();

    @NotNull
    public static final ArrayList<gh0.a> b;

    static {
        ArrayList<gh0.a> arrayList = new ArrayList<>();
        b = arrayList;
        arrayList.add(FoldAdaptInterceptor.a);
        arrayList.add(End2EndMonitorReportInterceptor.a);
    }

    public final boolean a(@Nullable Context context, @Nullable android.taobao.windvane.webview.h hVar, @Nullable String str, @Nullable Nav.b bVar) {
        Context context2;
        android.taobao.windvane.webview.h hVar2;
        String str2;
        Nav.b bVar2;
        Object obj;
        boolean zA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-235502340")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-235502340", new Object[]{this, context, hVar, str, bVar})).booleanValue();
        }
        ArrayList<gh0.a> arrayList = b;
        if (!arrayList.isEmpty() && context != null && str != null) {
            Uri uri = Uri.parse(str);
            ArrayList arrayList2 = new ArrayList(s.m(arrayList));
            Iterator<gh0.a> it = arrayList.iterator();
            while (it.hasNext()) {
                NavExpandInterceptor navExpandInterceptor = (gh0.a) it.next();
                try {
                    if (navExpandInterceptor instanceof NavExpandInterceptor) {
                        context2 = context;
                        hVar2 = hVar;
                        str2 = str;
                        bVar2 = bVar;
                        try {
                            zA = navExpandInterceptor.b(context2, hVar2, str2, uri, bVar2);
                        } catch (Throwable th) {
                            th = th;
                            obj = Result.constructor-impl(kotlin.g.a(th));
                        }
                    } else {
                        context2 = context;
                        hVar2 = hVar;
                        str2 = str;
                        bVar2 = bVar;
                        zA = navExpandInterceptor.a(context2, hVar2, str2, uri);
                    }
                    if (zA) {
                        return true;
                    }
                    obj = Result.constructor-impl(kotlin.l.a);
                    Throwable th2 = Result.exceptionOrNull-impl(obj);
                    if (th2 != null) {
                        th2.printStackTrace();
                    }
                    arrayList2.add(Result.box-impl(obj));
                    context = context2;
                    hVar = hVar2;
                    str = str2;
                    bVar = bVar2;
                } catch (Throwable th3) {
                    th = th3;
                    context2 = context;
                    hVar2 = hVar;
                    str2 = str;
                    bVar2 = bVar;
                }
            }
        }
        return false;
    }
}
