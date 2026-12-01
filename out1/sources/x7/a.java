package x7;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.b;
import com.alibaba.aliexpress.android.search.ProductListActivity;
import com.alibaba.aliexpress.android.search.core.net.datasource.constant.SearchPageParams;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.page.SearchResultFragment;
import com.aliexpress.framework.base.AEBaseOverFlowActivity;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import java.util.HashMap;
import kotlin.jvm.internal.i;
import oi.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xa.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements xb.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ProductListActivity f16872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f16873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f16874c;

    public a(@NotNull ProductListActivity productListActivity) {
        i.f(productListActivity, "activity");
        this.f16872a = productListActivity;
    }

    @Override // xb.a
    public final void a(@Nullable Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-182303831")) {
            iSurgeon.surgeon$dispatch("-182303831", new Object[]{this, intent});
        } else {
            this.f16872a.setIntent(intent);
            this.f16874c = true;
        }
    }

    public final void b(Intent intent) {
        String stringExtra;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-310505862")) {
            iSurgeon.surgeon$dispatch("-310505862", new Object[]{this, intent});
            return;
        }
        String stringExtra2 = intent.getStringExtra("keywords");
        if (stringExtra2 == null || stringExtra2.length() == 0) {
            String stringExtra3 = intent.getStringExtra(SearchPageParams.KEY_QUERY);
            if (stringExtra3 == null || stringExtra3.length() == 0) {
                String stringExtra4 = intent.getStringExtra("query");
                stringExtra = (stringExtra4 == null || stringExtra4.length() == 0) ? CodeInputView.EMPTY_TEXT : intent.getStringExtra("query");
            } else {
                stringExtra = intent.getStringExtra(SearchPageParams.KEY_QUERY);
            }
        } else {
            stringExtra = intent.getStringExtra("keywords");
        }
        if (x.a(intent.getStringExtra("needhistory"), "false")) {
            return;
        }
        if (stringExtra == null) {
            stringExtra = CodeInputView.EMPTY_TEXT;
        }
        String stringExtra5 = intent.getStringExtra("sellerId");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1464377520")) {
            iSurgeon2.surgeon$dispatch("-1464377520", new Object[]{this, stringExtra, stringExtra5});
            return;
        }
        if (x.f(stringExtra)) {
            try {
                String strA = j.a(stringExtra);
                if (strA == null) {
                    return;
                }
                String strConcat = (stringExtra5 == null || stringExtra5.length() == 0) ? "CACHE_RECENTLY_SEARCH" : "CACHE_RECENTLY_SEARCH_shop_".concat(stringExtra5);
                String strConcat2 = (stringExtra5 == null || stringExtra5.length() == 0) ? "CACHE_RECENTLY_SEARCH_FOR_SEARCH" : "CACHE_RECENTLY_SEARCH_FOR_SEARCH_shop_".concat(stringExtra5);
                HashMap map = new HashMap();
                map.put(strA, strA);
                ib0.a.c().y(strConcat, strA, map);
                HashMap map2 = new HashMap();
                map2.put(strA, strA);
                map2.put("query", strA);
                ib0.a.c().y(strConcat2, strA, map2);
            } catch (Exception e10) {
                l.d(CodeInputView.EMPTY_TEXT, e10, new Object[0]);
            }
        }
    }

    public final void c(int i10, int i11, @Nullable Intent intent) {
        Fragment fragmentB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2065332717")) {
            iSurgeon.surgeon$dispatch("-2065332717", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), intent});
        } else {
            if (i10 != 100 || intent == null || (fragmentB = this.f16872a.getSupportFragmentManager().B("SrpPageFragment")) == null) {
                return;
            }
            fragmentB.onActivityResult(i10, i11, intent);
        }
    }

    @Override // xb.a
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "91373454")) {
            iSurgeon.surgeon$dispatch("91373454", new Object[]{this, bundle});
            return;
        }
        AEBaseOverFlowActivity aEBaseOverFlowActivity = this.f16872a;
        aEBaseOverFlowActivity.setRequestedOrientation(1);
        aEBaseOverFlowActivity.setContentView(2131558473);
        if (Build.VERSION.SDK_INT >= 23) {
            d.e(aEBaseOverFlowActivity.getResources().getColor(2131101134), 0, aEBaseOverFlowActivity);
        } else {
            d.e(aEBaseOverFlowActivity.getResources().getColor(2131099903), 112, aEBaseOverFlowActivity);
        }
        if (bundle != null) {
            this.f16873b = true;
        } else {
            this.f16873b = false;
            Intent intent = aEBaseOverFlowActivity.getIntent();
            i.e(intent, "activity.intent");
            b(intent);
        }
        Fragment searchResultFragment = new SearchResultFragment();
        Intent intent2 = aEBaseOverFlowActivity.getIntent();
        if ((intent2 != null ? intent2.getExtras() : null) != null) {
            Bundle bundle2 = new Bundle();
            Intent intent3 = aEBaseOverFlowActivity.getIntent();
            bundle2.putAll(intent3 != null ? intent3.getExtras() : null);
            searchResultFragment.setArguments(bundle2);
        }
        FragmentManager supportFragmentManager = aEBaseOverFlowActivity.getSupportFragmentManager();
        supportFragmentManager.getClass();
        b bVar = new b(supportFragmentManager);
        bVar.j(2131366267, searchResultFragment, "SrpPageFragment");
        bVar.o(true);
        d.d(aEBaseOverFlowActivity, aEBaseOverFlowActivity.findViewById(2131366267));
        d.g(aEBaseOverFlowActivity);
    }

    @Override // xb.a
    public final void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-403686731")) {
            iSurgeon.surgeon$dispatch("-403686731", new Object[]{this});
            return;
        }
        boolean z10 = this.f16874c;
        AEBaseOverFlowActivity aEBaseOverFlowActivity = this.f16872a;
        if (z10) {
            Intent intent = aEBaseOverFlowActivity.getIntent();
            i.e(intent, "activity.intent");
            b(intent);
            this.f16874c = false;
            return;
        }
        if (this.f16873b) {
            Intent intent2 = aEBaseOverFlowActivity.getIntent();
            i.e(intent2, "activity.intent");
            b(intent2);
            this.f16873b = false;
        }
    }
}
