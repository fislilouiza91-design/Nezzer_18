package i8;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nSearchOsfConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchOsfConfig.kt\ncom/alibaba/aliexpress/android/search/activate/utils/SearchOsfConfig\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,90:1\n1#2:91\n*E\n"})
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final e f14003a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Object f14004b = i0.i(new Pair[]{new Pair("mycart", "https://m.aliexpress.com/p/shoppingcart/index.html"), new Pair("orderList", "https://m.aliexpress.com/orderList/orderList.htm")});

    public static void a(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1241372753")) {
            iSurgeon.surgeon$dispatch("-1241372753", new Object[]{activity});
        } else {
            if (activity.isFinishing()) {
                return;
            }
            activity.finish();
        }
    }

    public static /* synthetic */ boolean d(Context context, String str, String str2, String str3, String str4, String str5, int i10) {
        String str6 = str3;
        e eVar = f14003a;
        if ((i10 & 8) != 0) {
            str6 = null;
        }
        if ((i10 & 16) != 0) {
            str4 = null;
        }
        return eVar.c(context, str, str2, str6, str4, (i10 & 32) != 0 ? null : str5);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.Map] */
    public final boolean b(@Nullable String str) {
        CharSequence charSequence;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1564531249")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1564531249", new Object[]{this, str})).booleanValue();
        }
        return (str == null || (charSequence = (CharSequence) f14004b.get(str)) == null || charSequence.length() == 0) ? false : true;
    }

    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.Object, java.util.Map] */
    public final boolean c(@Nullable Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        String str6;
        Map<String, String> map;
        Window window;
        View decorView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1351262442")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1351262442", new Object[]{this, context, str, str2, str3, str4, str5})).booleanValue();
        }
        if (b(str)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "988095580")) {
                str6 = (String) iSurgeon2.surgeon$dispatch("988095580", new Object[]{this, str});
            } else {
                str6 = str != null ? (String) f14004b.get(str) : null;
            }
            if (!TextUtils.isEmpty(str6)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                b bVar = b.f13995a;
                linkedHashMap.putAll(b.f13995a.f(context, null));
                linkedHashMap.putAll(b.j(context));
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-723355558")) {
                    map = (Map) iSurgeon3.surgeon$dispatch("-723355558", new Object[]{this, str2, linkedHashMap, str4, str5});
                } else {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
                    if (str2 != null && !w.E(str2)) {
                        linkedHashMap2.put("searchKeywords", str2);
                    }
                    if (str4 != null && !w.E(str4)) {
                        linkedHashMap2.put("guideModule", str4);
                    }
                    if (str5 != null && !w.E(str5)) {
                        linkedHashMap2.put("guide_trace", str5);
                    }
                    map = linkedHashMap2;
                }
                Bundle bundle = new Bundle();
                bVar.c(map, bundle);
                Nav navC = Nav.d(context).F(true).C(bundle);
                String strA = bVar.a(str6, map);
                if (strA != null) {
                    str6 = strA;
                }
                navC.z(str6);
                if (i.a(str, "mycart")) {
                    Activity activity = context instanceof Activity ? (Activity) context : null;
                    if (activity != null && (window = activity.getWindow()) != null && (decorView = window.getDecorView()) != null) {
                        decorView.postDelayed(new b40.e(activity, 4), 500L);
                    }
                }
                c.f14000a.a(str2, CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, str3, str);
                return true;
            }
        }
        return false;
    }
}
