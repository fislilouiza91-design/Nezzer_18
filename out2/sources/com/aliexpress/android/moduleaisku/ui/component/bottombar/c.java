package com.aliexpress.android.moduleaisku.ui.component.bottombar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.q;
import kotlin.collections.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    @NotNull
    public static final List<String> b = r.g(new String[]{"addToCart", "buyNow", "remindMe"});

    @NotNull
    public static final List<String> c = r.g(new String[]{"buyNow", "groupBuyNow", "groupBuyShare", "remindMe"});

    /* JADX WARN: Code duplicated, block: B:37:0x00e6  */
    public final boolean a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable ArrayList arrayList, boolean z, boolean z2) {
        Object obj;
        boolean zBooleanValue;
        List<String> listB;
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1482351176")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1482351176", new Object[]{this, str, arrayList, str2, Boolean.valueOf(z), Boolean.valueOf(z2), str3})).booleanValue();
        }
        if (!kotlin.jvm.internal.i.a(str2, "merged") && !z) {
            return false;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1634385720")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1634385720", new Object[]{this})).booleanValue();
        } else {
            try {
                obj = Result.constructor-impl(Boolean.valueOf(!"false".equalsIgnoreCase(OrangeConfig.getInstance().getConfig("ae_detail_switches", "bottomBarHalfRadiusVisibleCountEnable", "true"))));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Boolean bool = Boolean.TRUE;
            if (Result.isFailure-impl(obj)) {
                obj = bool;
            }
            zBooleanValue = ((Boolean) obj).booleanValue();
        }
        if (zBooleanValue) {
            if (arrayList == null) {
                arrayList = EmptyList.INSTANCE;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-864942845")) {
                listB = (List) iSurgeon3.surgeon$dispatch("-864942845", new Object[]{this, str, Boolean.valueOf(z2), arrayList});
            } else if (arrayList.contains("skipPage")) {
                listB = q.b("skipPage");
            } else if (arrayList.contains("findSimilar")) {
                listB = q.b("findSimilar");
            } else {
                List<String> list = b;
                if (!z2) {
                    listB = list;
                } else if (kotlin.jvm.internal.i.a(str, "from_add_to_shopcart")) {
                    listB = q.b("addToCart");
                } else if (kotlin.jvm.internal.i.a(str, "from_buy_now")) {
                    listB = q.b("buyNow");
                } else if (kotlin.jvm.internal.i.a(str, "from_group_buy")) {
                    listB = c;
                } else {
                    listB = list;
                }
            }
            List<String> list2 = listB;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                i = 0;
            } else {
                Iterator<T> it = list2.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (arrayList.contains((String) it.next()) && (i = i + 1) < 0) {
                        r.k();
                        throw null;
                    }
                }
            }
            if (i < 2) {
                return false;
            }
        } else {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "330662119")) {
                return ((Boolean) iSurgeon4.surgeon$dispatch("330662119", new Object[]{this, str, arrayList, str3})).booleanValue();
            }
            if ((arrayList != null ? arrayList.size() : 0) <= 1) {
                return false;
            }
            if (kotlin.jvm.internal.i.a(str3, "addToCart")) {
                if (kotlin.jvm.internal.i.a(str, "from_add_to_shopcart")) {
                    return false;
                }
            } else if (kotlin.jvm.internal.i.a(str3, "buyNow") && kotlin.jvm.internal.i.a(str, "from_buy_now")) {
                return false;
            }
        }
        return true;
    }
}
