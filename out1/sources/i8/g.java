package i8;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.aliexpress.android.search.core.net.datasource.constant.SearchPageParams;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.j;
import com.aliexpress.service.nav.Nav;
import kotlin.Result;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final g f14005a = new g();

    public final void a(@NotNull Context context, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1471092022")) {
            iSurgeon.surgeon$dispatch("1471092022", new Object[]{this, context, str, str2, str3});
            return;
        }
        i.f(context, "context");
        i.f(str2, "keyword");
        i.f(str3, "spm");
        String str4 = (String) b.f13995a.f(context, null).get("osf");
        if (TextUtils.isEmpty(str)) {
            e.d(context, str4, str2, null, null, null, 48);
            return;
        }
        if (!t.t(str, "aecmd://list?", false) && !t.t(str, "//list?", false) && !t.t(str, "https://m.aliexpress.com/search.htm", false) && !t.t(str, "m.aliexpress.com/search.htm", false)) {
            String strB = b.b(context, str);
            if (strB != null) {
                str = strB;
            }
            Bundle bundleA = androidx.recyclerview.widget.c.a("is_AutoSuggest_Word", "y");
            try {
                y9.d.a(j.h(str));
                Result.constructor-impl(l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
            Nav.d(context).F(true).C(bundleA).z(str);
            return;
        }
        Uri uri = Uri.parse(str);
        Bundle bundleH = j.h(str);
        Intent intent = new Intent("android.intent.action.SEARCH");
        intent.setData(uri);
        intent.putExtra("spm", str3);
        intent.addFlags(268435456);
        intent.setComponent(new ComponentName(context, "com.alibaba.aliexpress.android.search.ProductListActivity"));
        try {
            for (String str5 : bundleH.keySet()) {
                intent.putExtra(str5, bundleH.getString(str5));
            }
        } catch (Exception e10) {
            com.aliexpress.service.utils.l.c("AESearchViewV2", a8.a.a(CodeInputView.EMPTY_TEXT, e10), new Object[0]);
        }
        intent.putExtra("is_AutoSuggest_Word", "y");
        if (TextUtils.isEmpty(str2)) {
            String stringExtra = intent.getStringExtra(SearchPageParams.KEY_QUERY);
            if (!TextUtils.isEmpty(stringExtra)) {
                intent.putExtra("query", stringExtra);
            }
        } else {
            intent.putExtra("query", str2);
        }
        b.e(context, intent);
        try {
            y9.d.a(intent.getExtras());
            intent.putExtra("unify_override_pending_transition", true);
            context.startActivity(intent);
            if (com.aliexpress.service.nav.c.b()) {
                Activity activity = context instanceof Activity ? (Activity) context : null;
                if (activity != null) {
                    activity.overridePendingTransition(2130771993, 2130771994);
                }
            }
        } catch (RuntimeException unused) {
        }
    }
}
