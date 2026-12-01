package com.aliexpress.android.order.ui.toolbar;

import aa0.z0;
import ah1.d;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.alibaba.aliexpress.android.search.image.presenter.e;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.floor.k;
import com.aliexpress.android.order.ui.OrderListActivity;
import com.aliexpress.android.order.ui.OrderListFragment$initToolbar$1;
import com.aliexpress.android.order.ui.OrderSearchActivity;
import com.aliexpress.android.order.ui.widget.h;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.service.nav.Nav;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ke.f;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x70.j;
import x70.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class OrderListToolbarManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a n = new a();

    @NotNull
    public final AppCompatActivity a;
    public final boolean b;

    @Nullable
    public final View c;

    @Nullable
    public final View d;

    @Nullable
    public final LinearLayout e;

    @Nullable
    public final View f;

    @Nullable
    public final TextView g;

    @Nullable
    public final TextView h;

    @Nullable
    public final TextView i;

    @Nullable
    public final TextView j;

    @Nullable
    public final TextView k;

    @Nullable
    public j l;
    public boolean m;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final b a(@Nullable j jVar, @NotNull String str, @NotNull OrderListToolbarManager$dispatchSearchAction$action$1 orderListToolbarManager$dispatchSearchAction$action$1) {
            String str2;
            String str3;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1220286694")) {
                return (b) iSurgeon.surgeon$dispatch("-1220286694", new Object[]{this, jVar, str, orderListToolbarManager$dispatchSearchAction$action$1});
            }
            i.f(orderListToolbarManager$dispatchSearchAction$action$1, "experimentEnabled");
            if (jVar != null && jVar.b()) {
                String strC = jVar.c();
                if (strC != null) {
                    str3 = w.E(strC) ? null : strC;
                    if (str3 != null) {
                        str = str3;
                    }
                }
                return new b.a(str);
            }
            if (!((Boolean) orderListToolbarManager$dispatchSearchAction$action$1.invoke()).booleanValue()) {
                return new b.C0071b(jVar != null ? jVar.f() : null, jVar != null ? jVar.e() : null, jVar != null ? jVar.h() : null);
            }
            String strF = jVar != null ? jVar.f() : null;
            String strE = jVar != null ? jVar.e() : null;
            String strH = jVar != null ? jVar.h() : null;
            String str4 = (jVar == null || !jVar.d()) ? "false" : "true";
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1030179200")) {
                str2 = (String) iSurgeon2.surgeon$dispatch("1030179200", new Object[]{this, strF, strE, strH, str4});
            } else {
                LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("osf", "orderList")});
                if (strF != null) {
                    if (w.E(strF)) {
                        strF = null;
                    }
                    if (strF != null) {
                        linkedHashMapK.put("q", strF);
                    }
                }
                if (strE != null) {
                    if (w.E(strE)) {
                        strE = null;
                    }
                    if (strE != null) {
                        linkedHashMapK.put("shadingKeyword", strE);
                    }
                }
                StringBuilder sb = new StringBuilder("{");
                if (strH != null) {
                    str3 = w.E(strH) ? null : strH;
                    if (str3 != null) {
                        ah0.a.a("\"filterTime\":\"", str3, "\",", sb);
                    }
                }
                sb.append("\"BAR_ONLY_TITLE\":\"");
                sb.append(str4);
                sb.append("\"}");
                String string = sb.toString();
                i.e(string, "StringBuilder().apply(builderAction).toString()");
                linkedHashMapK.put("orderSearchClientParams", string);
                str2 = "https://m.aliexpress.com/app/search.htm?" + y.N(linkedHashMapK.entrySet(), "&", (String) null, (String) null, new l<Map.Entry<String, String>, CharSequence>() { // from class: com.aliexpress.android.order.ui.toolbar.OrderListToolbarManager$Companion$buildNewSearchUrl$5
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @NotNull
                    public final CharSequence invoke(@NotNull Map.Entry<String, String> entry) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-1396743418")) {
                            return (CharSequence) iSurgeon3.surgeon$dispatch("-1396743418", new Object[]{this, entry});
                        }
                        i.f(entry, "it");
                        return entry.getKey() + '=' + URLEncoder.encode(entry.getValue(), "UTF-8");
                    }
                }, 30);
            }
            return new b.c(str2);
        }
    }

    public static abstract class b {

        public static final class a extends b {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final String a;

            public a(@NotNull String str) {
                this.a = str;
            }

            @NotNull
            public final String a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1622449425") ? (String) iSurgeon.surgeon$dispatch("1622449425", new Object[]{this}) : this.a;
            }

            public final boolean equals(@Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1952481249")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("1952481249", new Object[]{this, obj})).booleanValue();
                }
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && i.a(this.a, ((a) obj).a);
            }

            public final int hashCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1786926488") ? ((Integer) iSurgeon.surgeon$dispatch("1786926488", new Object[]{this})).intValue() : this.a.hashCode();
            }

            @NotNull
            public final String toString() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1509052780") ? (String) iSurgeon.surgeon$dispatch("1509052780", new Object[]{this}) : z0.b(new StringBuilder("Disabled(message="), this.a, ')');
            }
        }

        /* JADX INFO: renamed from: com.aliexpress.android.order.ui.toolbar.OrderListToolbarManager$b$b, reason: collision with other inner class name */
        public static final class C0071b extends b {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final String a;

            @Nullable
            public final String b;

            @Nullable
            public final String c;

            public C0071b(@Nullable String str, @Nullable String str2, @Nullable String str3) {
                this.a = str;
                this.b = str2;
                this.c = str3;
            }

            @Nullable
            public final String a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "312940446") ? (String) iSurgeon.surgeon$dispatch("312940446", new Object[]{this}) : this.b;
            }

            @Nullable
            public final String b() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1911477016") ? (String) iSurgeon.surgeon$dispatch("-1911477016", new Object[]{this}) : this.a;
            }

            @Nullable
            public final String c() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "688754233") ? (String) iSurgeon.surgeon$dispatch("688754233", new Object[]{this}) : this.c;
            }

            public final boolean equals(@Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1980648180")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-1980648180", new Object[]{this, obj})).booleanValue();
                }
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0071b)) {
                    return false;
                }
                C0071b c0071b = (C0071b) obj;
                return i.a(this.a, c0071b.a) && i.a(this.b, c0071b.b) && i.a(this.c, c0071b.c);
            }

            public final int hashCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1086406851")) {
                    return ((Integer) iSurgeon.surgeon$dispatch("1086406851", new Object[]{this})).intValue();
                }
                String str = this.a;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.b;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.c;
                return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
            }

            @NotNull
            public final String toString() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-158875231")) {
                    return (String) iSurgeon.surgeon$dispatch("-158875231", new Object[]{this});
                }
                StringBuilder sb = new StringBuilder("Navigate(keyword=");
                sb.append(this.a);
                sb.append(", hint=");
                sb.append(this.b);
                sb.append(", timeOption=");
                return z0.b(sb, this.c, ')');
            }
        }

        public static final class c extends b {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final String a;

            public c(@NotNull String str) {
                i.f(str, DialogData.ActionBtn.ACTION_URL);
                this.a = str;
            }

            @NotNull
            public final String a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "116631798") ? (String) iSurgeon.surgeon$dispatch("116631798", new Object[]{this}) : this.a;
            }

            public final boolean equals(@Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "386927748")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("386927748", new Object[]{this, obj})).booleanValue();
                }
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && i.a(this.a, ((c) obj).a);
            }

            public final int hashCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "967673915") ? ((Integer) iSurgeon.surgeon$dispatch("967673915", new Object[]{this})).intValue() : this.a.hashCode();
            }

            @NotNull
            public final String toString() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "221534505") ? (String) iSurgeon.surgeon$dispatch("221534505", new Object[]{this}) : z0.b(new StringBuilder("NavigateNewLink(url="), this.a, ')');
            }
        }
    }

    public OrderListToolbarManager(boolean z, @NotNull AppCompatActivity appCompatActivity) {
        this.a = appCompatActivity;
        this.b = z;
        View viewFindViewById = appCompatActivity.findViewById(2131362024);
        this.c = viewFindViewById;
        ViewGroup viewGroup = viewFindViewById instanceof ViewGroup ? (ViewGroup) viewFindViewById : null;
        this.d = viewGroup != null ? viewGroup.getChildAt(0) : null;
        this.e = (LinearLayout) appCompatActivity.findViewById(2131361985);
        this.f = appCompatActivity.findViewById(2131361986);
        this.g = (TextView) appCompatActivity.findViewById(2131361988);
        this.h = (TextView) appCompatActivity.findViewById(2131361982);
        this.i = (TextView) appCompatActivity.findViewById(2131361983);
        this.j = (TextView) appCompatActivity.findViewById(2131361989);
        this.k = (TextView) appCompatActivity.findViewById(2131361984);
    }

    public static void a(OrderListToolbarManager orderListToolbarManager, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "346985909")) {
            iSurgeon.surgeon$dispatch("346985909", new Object[]{orderListToolbarManager, view});
            return;
        }
        i.f(orderListToolbarManager, "this$0");
        orderListToolbarManager.j(OrderListSearchTracking.ClickSource.BAR);
        orderListToolbarManager.i();
    }

    public static void b(OrderListToolbarManager orderListToolbarManager, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1997122708")) {
            iSurgeon.surgeon$dispatch("1997122708", new Object[]{orderListToolbarManager, view});
            return;
        }
        i.f(orderListToolbarManager, "this$0");
        orderListToolbarManager.j(OrderListSearchTracking.ClickSource.BUTTON);
        orderListToolbarManager.i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.aliexpress.android.order.ui.toolbar.OrderListToolbarManager$bindFilterClick$2$1] */
    public static void c(OrderListToolbarManager orderListToolbarManager, final OrderListFragment$initToolbar$1 orderListFragment$initToolbar$1, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1369450868")) {
            iSurgeon.surgeon$dispatch("1369450868", new Object[]{orderListToolbarManager, orderListFragment$initToolbar$1, view});
            return;
        }
        i.f(orderListToolbarManager, "this$0");
        j jVar = orderListToolbarManager.l;
        if (jVar == null) {
            return;
        }
        List<n> listI = jVar.i();
        List<n> list = listI;
        if (list == null || list.isEmpty()) {
            return;
        }
        h hVar = new h();
        hVar.setWidth(-1);
        hVar.setHeight(-1);
        hVar.setBackgroundDrawable(new ColorDrawable(0));
        View view2 = orderListToolbarManager.d;
        if (view2 == null && (view2 = orderListToolbarManager.c) == null) {
            return;
        }
        hVar.e(orderListToolbarManager.a, view2, listI, jVar.h());
        hVar.f(new l<String, kotlin.l>() { // from class: com.aliexpress.android.order.ui.toolbar.OrderListToolbarManager$bindFilterClick$2$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable String str) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1490805453")) {
                    iSurgeon2.surgeon$dispatch("1490805453", new Object[]{this, str});
                    return;
                }
                l<String, kotlin.l> lVar = orderListFragment$initToolbar$1;
                if (str == null) {
                    str = InitSecurityBridge.BLANK_STRING;
                }
                lVar.invoke(str);
            }
        });
        hVar.showAsDropDown(view2);
    }

    public static void d(OrderListToolbarManager orderListToolbarManager, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-42643253")) {
            iSurgeon.surgeon$dispatch("-42643253", new Object[]{orderListToolbarManager, view});
            return;
        }
        i.f(orderListToolbarManager, "this$0");
        j jVar = orderListToolbarManager.l;
        String strA = jVar != null ? jVar.a() : null;
        if (strA == null || w.E(strA)) {
            return;
        }
        try {
            String strConcat = "https://m.aliexpress.com/orderList/orderList_2022.htm?BAR_ONLY_TITLE=true&ORDERLIST_TYPE=".concat(strA);
            Bundle bundle = new Bundle();
            bundle.putString("currentOrderStatus", strA);
            String strF = jVar.f();
            if (strF != null) {
                if (w.E(strF)) {
                    strF = null;
                }
                if (strF != null) {
                    bundle.putString("searchKeywords", strF);
                }
            }
            String strH = jVar.h();
            if (strH != null) {
                String str = w.E(strH) ? null : strH;
                if (str != null) {
                    bundle.putString("filterTime", str);
                }
            }
            Nav.d(orderListToolbarManager.a).C(bundle).z(strConcat);
        } catch (Exception e) {
            com.aliexpress.service.utils.l.c("OrderListToolbar", d.a(e, new StringBuilder("bindTrashClick failed: ")), new Object[0]);
        }
    }

    public static void e(OrderListToolbarManager orderListToolbarManager, View view) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1266581791")) {
            iSurgeon.surgeon$dispatch("1266581791", new Object[]{orderListToolbarManager, view});
            return;
        }
        i.f(orderListToolbarManager, "this$0");
        AppCompatActivity appCompatActivity = orderListToolbarManager.a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-808791502")) {
            iSurgeon2.surgeon$dispatch("-808791502", new Object[]{orderListToolbarManager});
        } else {
            try {
                ke.i.E(OrderListActivity.PAGE_NAME, "Help_Icon_Click", InitSecurityBridge.BLANK_STRING, new LinkedHashMap());
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                com.aliexpress.service.utils.l.b("OrderListToolbar", "reportHelpClick failed", th2, new Object[0]);
            }
        }
        String str = "https://so.aliexpress.com/s/ByrOrdls?fromCode=ByrOrdls";
        try {
            try {
                String appLanguage = tg0.i.e().getAppLanguage();
                i.e(appLanguage, "getInstance().appLanguage");
                str = "https://so.aliexpress.com/s/ByrOrdls?fromCode=ByrOrdls&language=" + ((String[]) w.M(appLanguage, new String[]{"_"}, 0, 6).toArray(new String[0]))[0];
            } catch (Exception e) {
                com.aliexpress.service.utils.l.c("OrderListToolbar", "language parse error: " + e.getMessage(), new Object[0]);
            }
            Bundle bundle = new Bundle();
            bundle.putString(DialogData.ActionBtn.ACTION_URL, str + "&from=orderlist");
            bundle.putString("_title", appCompatActivity.getString(2131891120));
            bundle.putBoolean("extra_hide_search_menu", true);
            Nav.d(appCompatActivity).C(bundle).z("https://m.aliexpress.com/app/web_view.htm");
        } catch (Exception e2) {
            com.aliexpress.service.utils.l.c("OrderListToolbar", d.a(e2, new StringBuilder("setHelpBtn failed: ")), new Object[0]);
        }
    }

    public final void f(@Nullable String str, @Nullable j jVar) {
        String strF;
        Object obj;
        String strE;
        List<n> listI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "159220380")) {
            iSurgeon.surgeon$dispatch("159220380", new Object[]{this, str, jVar});
            return;
        }
        this.l = jVar;
        boolean z = this.b || (jVar != null && jVar.d());
        boolean z2 = !z;
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "556889360");
        String str2 = InitSecurityBridge.BLANK_STRING;
        TextView textView = this.h;
        TextView textView2 = this.j;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("556889360", new Object[]{this, str, Boolean.valueOf(z2)});
        } else {
            TextView textView3 = this.i;
            LinearLayout linearLayout = this.e;
            TextView textView4 = this.g;
            if (z) {
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                if (textView4 != null) {
                    textView4.setVisibility(0);
                }
                if (textView4 != null) {
                    if (str == null) {
                        str = InitSecurityBridge.BLANK_STRING;
                    }
                    textView4.setText(str);
                }
                if (textView != null) {
                    textView.setVisibility(8);
                }
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                if (textView3 != null) {
                    textView3.setVisibility(8);
                }
            } else {
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                }
                if (textView4 != null) {
                    textView4.setVisibility(8);
                }
                if (textView != null) {
                    textView.setVisibility(0);
                }
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                if (textView3 != null) {
                    textView3.setVisibility(0);
                }
            }
        }
        if (z) {
            return;
        }
        if (textView != null) {
            textView.setVisibility((jVar == null || (listI = jVar.i()) == null || !(listI.isEmpty() ^ true)) ? 8 : 0);
        }
        if (textView2 != null) {
            String strA = jVar != null ? jVar.a() : null;
            textView2.setVisibility((strA == null || w.E(strA)) ? 8 : 0);
        }
        if (jVar == null || (strF = jVar.f()) == null || w.E(strF)) {
            strF = null;
        }
        f fVar = this.a;
        TextView textView5 = this.k;
        if (textView5 != null) {
            if (strF != null) {
                textView5.setText(strF);
                textView5.setTextColor(ContextCompat.b(fVar, 2131099833));
            } else {
                if (jVar == null || (strE = jVar.e()) == null || w.E(strE)) {
                    strE = null;
                }
                if (strE != null) {
                    str2 = strE;
                }
                textView5.setText(str2);
                textView5.setTextColor(ContextCompat.b(fVar, 2131099832));
            }
        }
        View view = this.f;
        if (view != null) {
            view.setVisibility(strF == null ? 0 : 8);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-131035553")) {
            iSurgeon3.surgeon$dispatch("-131035553", new Object[]{this, Boolean.TRUE});
            return;
        }
        OrderListSearchTracking orderListSearchTracking = OrderListSearchTracking.a;
        if (orderListSearchTracking.d(this.m)) {
            this.m = true;
            try {
                OrderListSearchTracking.a aVarC = orderListSearchTracking.c();
                ke.i.e(OrderListActivity.PAGE_NAME, aVarC.b(), ke.i.j(fVar instanceof f ? fVar : null, (String) null, aVarC.c(), (String) null), i0.s(aVarC.a()));
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                com.aliexpress.service.utils.l.c("OrderListToolbar", i.a.a(th2, new StringBuilder("searchBarExposure failed: ")), new Object[0]);
            }
        }
    }

    public final void g(@NotNull OrderListFragment$initToolbar$1 orderListFragment$initToolbar$1) {
        int i = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1736576136")) {
            iSurgeon.surgeon$dispatch("-1736576136", new Object[]{this, orderListFragment$initToolbar$1});
            return;
        }
        TextView textView = this.h;
        if (textView != null) {
            textView.setOnClickListener(new com.aliexpress.android.aeaicart.ui.floor.j(this, orderListFragment$initToolbar$1, i));
        }
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1548443272")) {
            iSurgeon.surgeon$dispatch("-1548443272", new Object[]{this});
            return;
        }
        TextView textView = this.j;
        if (textView != null) {
            textView.setOnClickListener(new k(this, 3));
        }
    }

    public final void i() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-149717171")) {
            iSurgeon.surgeon$dispatch("-149717171", new Object[]{this});
            return;
        }
        AppCompatActivity appCompatActivity = this.a;
        String string = appCompatActivity.getString(2131886724);
        a aVar = n;
        j jVar = this.l;
        i.e(string, "fallback");
        b bVarA = aVar.a(jVar, string, OrderListToolbarManager$dispatchSearchAction$action$1.INSTANCE);
        if (bVarA instanceof b.a) {
            ToastUtil.b(appCompatActivity, 0, ((b.a) bVarA).a());
            return;
        }
        if (bVarA instanceof b.c) {
            try {
                obj = Result.constructor-impl(Boolean.valueOf(Nav.d(appCompatActivity).z(((b.c) bVarA).a())));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                com.aliexpress.service.utils.l.c("OrderListToolbar", i.a.a(th2, new StringBuilder("navNewLink failed: ")), new Object[0]);
                return;
            }
            return;
        }
        if (bVarA instanceof b.C0071b) {
            Intent intent = new Intent((Context) appCompatActivity, (Class<?>) OrderSearchActivity.class);
            b.C0071b c0071b = (b.C0071b) bVarA;
            String strB = c0071b.b();
            if (strB != null) {
                intent.putExtra("SEARCH_KEYWORD", strB);
            }
            String strA = c0071b.a();
            if (strA != null) {
                intent.putExtra("SEARCH_HINT", strA);
            }
            String strC = c0071b.c();
            if (strC != null) {
                intent.putExtra("TIME_OPTION", strC);
            }
            appCompatActivity.startActivity(intent);
        }
    }

    public final void j(OrderListSearchTracking.ClickSource clickSource) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1017968099")) {
            iSurgeon.surgeon$dispatch("-1017968099", new Object[]{this, clickSource});
            return;
        }
        try {
            OrderListSearchTracking.a aVarB = OrderListSearchTracking.a.b(clickSource);
            f fVar = this.a;
            ke.i.E(OrderListActivity.PAGE_NAME, aVarB.b(), ke.i.j(fVar instanceof f ? fVar : null, (String) null, aVarB.c(), (String) null), i0.s(aVarB.a()));
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.aliexpress.service.utils.l.c("OrderListToolbar", i.a.a(th2, new StringBuilder("reportSearchClick failed: ")), new Object[0]);
        }
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1688381780")) {
            iSurgeon.surgeon$dispatch("-1688381780", new Object[]{this});
            return;
        }
        TextView textView = this.i;
        if (textView != null) {
            textView.setOnClickListener(new com.alibaba.aliexpress.android.search.image.presenter.f(this, 4));
        }
    }

    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-329930074")) {
            iSurgeon.surgeon$dispatch("-329930074", new Object[]{this});
            return;
        }
        LinearLayout linearLayout = this.e;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new com.aliexpress.android.moduleaidetail.ui.sku.widget.a(this, 1));
        }
        View view = this.f;
        if (view != null) {
            view.setOnClickListener(new e(this, 4));
        }
    }
}
