package com.alibaba.aliexpress.android.search.core.tab;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.credentials.d1;
import com.alibaba.aliexpress.android.search.core.p4p.ProductTag;
import com.alibaba.aliexpress.android.search.util.event.SearchEventType;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.material.tabs.TabLayout;
import ia.c;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rb.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final C0065a f7192d = new C0065a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final TabLayout f7193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public l<? super d, kotlin.l> f7194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public List<RcmdTabData.TabItems> f7195c;

    /* JADX INFO: renamed from: com.alibaba.aliexpress.android.search.core.tab.a$a, reason: collision with other inner class name */
    public static final class C0065a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final HashMap<String, String> a(int i10, @Nullable RcmdTabBean rcmdTabBean) {
            JSONObject object;
            JSONArray jSONArray;
            JSONObject jSONObject;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "273220079")) {
                return (HashMap) iSurgeon.surgeon$dispatch("273220079", new Object[]{this, Integer.valueOf(i10), rcmdTabBean});
            }
            JSONObject jSONObject2 = (rcmdTabBean == null || (object = rcmdTabBean.getObject()) == null || (jSONArray = object.getJSONArray("items")) == null || (jSONObject = jSONArray.getJSONObject(i10)) == null) ? null : jSONObject.getJSONObject("param");
            HashMap<String, String> map = new HashMap<>();
            if (jSONObject2 == null) {
                return map;
            }
            Iterator<Map.Entry<String, Object>> it = jSONObject2.entrySet().iterator();
            while (it.hasNext()) {
                String key = it.next().getKey();
                i.e(key, "key");
                String string = jSONObject2.getString(key);
                i.e(string, "obj.getString(key)");
                map.put(key, string);
            }
            map.putAll(zd0.a.a.a());
            return map;
        }
    }

    public static final class b implements TabLayout.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ua.d f7196a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ a f7197b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ c f7198c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f7199d;

        public b(ua.d dVar, a aVar, c cVar, String str) {
            this.f7196a = dVar;
            this.f7197b = aVar;
            this.f7198c = cVar;
            this.f7199d = str;
        }

        public final void onTabReselected(@Nullable TabLayout.h hVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1918293621")) {
                iSurgeon.surgeon$dispatch("1918293621", new Object[]{this, hVar});
            }
        }

        public final void onTabSelected(@Nullable TabLayout.h hVar) {
            String str;
            List<RcmdTabData.TabItems> list;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "56485896")) {
                iSurgeon.surgeon$dispatch("56485896", new Object[]{this, hVar});
                return;
            }
            int i10 = hVar.e;
            C0065a c0065a = a.f7192d;
            ua.d dVar = this.f7196a;
            HashMap<String, String> mapA = c0065a.a(i10, dVar != null ? dVar.N0() : null);
            a aVar = this.f7197b;
            aVar.e(hVar, true, i10, mapA);
            c cVar = this.f7198c;
            String strB0 = cVar != null ? cVar.b0() : null;
            String str2 = cVar != null ? cVar.E : null;
            if (strB0 == null || str2 == null || (str = this.f7199d) == null || (list = aVar.f7195c) == null || i10 >= list.size()) {
                return;
            }
            RcmdTabData.TabItems tabItems = list.get(i10);
            String str3 = "a1z65." + str2 + ".rcmdtab." + i10;
            LinkedHashMap linkedHashMapC = d1.c("pvid", str);
            try {
                if (tabItems.getUtlogMap() != null) {
                    String jSONString = tabItems.getUtlogMap().toJSONString();
                    i.e(jSONString, "data.utlogMap.toJSONString()");
                    linkedHashMapC.put("utLogMap", jSONString);
                }
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(g.a(th2));
            }
            ke.i.E(strB0, "XRcmd-TabClick", str3, linkedHashMapC);
        }

        public final void onTabUnselected(@Nullable TabLayout.h hVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-673587633")) {
                iSurgeon.surgeon$dispatch("-673587633", new Object[]{this, hVar});
            } else if (hVar != null) {
                this.f7197b.e(hVar, false, hVar.e, null);
            }
        }
    }

    public a(@Nullable TabLayout tabLayout, @Nullable l<? super d, kotlin.l> lVar) {
        this.f7193a = tabLayout;
        this.f7194b = lVar;
    }

    public final void a(ProductTag productTag, RemoteImageView remoteImageView, TextView textView, View view, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-774067069")) {
            iSurgeon.surgeon$dispatch("-774067069", new Object[]{this, productTag, remoteImageView, textView, view, str});
            return;
        }
        TabLayout tabLayout = this.f7193a;
        if (tabLayout == null) {
            return;
        }
        view.setVisibility(8);
        remoteImageView.setVisibility(8);
        textView.setVisibility(8);
        if (productTag == null || str == null) {
            return;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -1442777711) {
            if (str.equals(ProductTag.TAG_IMAGE_TEXT) && productTag.tagImgUrl != null && productTag.tagImgWidth > 0 && productTag.tagImgHeight > 0 && productTag.tagText != null) {
                c(productTag, com.aliexpress.service.utils.a.a(tabLayout.getContext(), 16.0f), remoteImageView);
                d(productTag, textView);
                view.setVisibility(0);
                remoteImageView.setVisibility(0);
                textView.setVisibility(0);
                return;
            }
            return;
        }
        if (iHashCode == 3556653) {
            if (!str.equals("text") || productTag.tagText == null) {
                return;
            }
            d(productTag, textView);
            textView.setVisibility(0);
            return;
        }
        if (iHashCode == 100313435 && str.equals(ProductTag.TAG_IMAGE) && productTag.tagImgUrl != null && productTag.tagImgWidth > 0 && productTag.tagImgHeight > 0) {
            c(productTag, com.aliexpress.service.utils.a.a(tabLayout.getContext(), 19.0f), remoteImageView);
            remoteImageView.setVisibility(0);
        }
    }

    public final void b(@Nullable RcmdTabBean rcmdTabBean) {
        ProductTag productTag;
        String str;
        RcmdTabData data;
        a aVar = this;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-674308406")) {
            iSurgeon.surgeon$dispatch("-674308406", new Object[]{aVar, rcmdTabBean});
            return;
        }
        TabLayout tabLayout = aVar.f7193a;
        if (tabLayout == null) {
            return;
        }
        List<RcmdTabData.TabItems> list = (rcmdTabBean == null || (data = rcmdTabBean.getData()) == null) ? null : data.items;
        if (list == null) {
            return;
        }
        aVar.f7195c = list;
        if (tabLayout.getTabCount() > 0) {
            tabLayout.removeAllTabs();
        }
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            RcmdTabData.TabType tabType = list.get(i10).tabType;
            ProductTag productTag2 = tabType.selected;
            if (productTag2 == null || (productTag = tabType.unSelected) == null || (str = tabType.materialType) == null) {
                return;
            }
            TabLayout.h hVarNewTab = tabLayout.newTab();
            hVarNewTab.b(2131560623);
            View view = hVarNewTab.f;
            if (view == null) {
                return;
            }
            View viewFindViewById = view.findViewById(2131364429);
            RemoteImageView remoteImageView = viewFindViewById instanceof RemoteImageView ? (RemoteImageView) viewFindViewById : null;
            if (remoteImageView == null) {
                return;
            }
            View viewFindViewById2 = view.findViewById(2131368411);
            if (viewFindViewById2 == null) {
                viewFindViewById2 = null;
            }
            if (viewFindViewById2 == null) {
                return;
            }
            View viewFindViewById3 = view.findViewById(2131366770);
            TextView textView = viewFindViewById3 instanceof TextView ? (TextView) viewFindViewById3 : null;
            if (textView == null) {
                return;
            }
            View viewFindViewById4 = view.findViewById(2131368374);
            if (viewFindViewById4 == null) {
                viewFindViewById4 = null;
            }
            if (viewFindViewById4 == null) {
                return;
            }
            if (i10 == 0) {
                viewFindViewById4.setVisibility(0);
                Context context = tabLayout.getContext();
                i.e(context, "tabLayout.context");
                aVar.f(textView, true, context);
                aVar.a(productTag2, remoteImageView, textView, viewFindViewById2, str);
            } else {
                TextView textView2 = textView;
                viewFindViewById4.setVisibility(4);
                Context context2 = tabLayout.getContext();
                i.e(context2, "tabLayout.context");
                aVar.f(textView2, false, context2);
                aVar.a(productTag, remoteImageView, textView2, viewFindViewById2, str);
            }
            tabLayout.addTab(hVarNewTab);
            i10++;
            aVar = this;
        }
        f7192d.a(0, rcmdTabBean);
    }

    public final void c(ProductTag productTag, int i10, RemoteImageView remoteImageView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1606724878")) {
            iSurgeon.surgeon$dispatch("-1606724878", new Object[]{this, productTag, Integer.valueOf(i10), remoteImageView});
            return;
        }
        int i11 = (int) (((productTag.tagImgWidth * 1.0f) / productTag.tagImgHeight) * i10);
        ViewGroup.LayoutParams layoutParams = remoteImageView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i11;
            layoutParams.height = i10;
        }
        String str = productTag.tagImgUrl;
        if (str != null) {
            remoteImageView.load(str);
        }
    }

    public final void d(ProductTag productTag, TextView textView) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1235121289")) {
            iSurgeon.surgeon$dispatch("1235121289", new Object[]{this, productTag, textView});
            return;
        }
        textView.setText(productTag.tagText);
        String str = productTag.textColor;
        if (str != null) {
            try {
                textView.setTextColor(Color.parseColor(str));
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                obj = Result.constructor-impl(g.a(th2));
            }
            Result.box-impl(obj);
        }
    }

    public final void e(@Nullable TabLayout.h hVar, boolean z10, int i10, @Nullable HashMap<String, String> map) {
        List<RcmdTabData.TabItems> list;
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1104586332")) {
            iSurgeon.surgeon$dispatch("1104586332", new Object[]{this, hVar, Boolean.valueOf(z10), Integer.valueOf(i10), map});
            return;
        }
        TabLayout tabLayout = this.f7193a;
        if (tabLayout == null || (list = this.f7195c) == null || i10 >= list.size()) {
            return;
        }
        RcmdTabData.TabItems tabItems = list.get(i10);
        if (hVar == null || (view = hVar.f) == null) {
            return;
        }
        View viewFindViewById = view.findViewById(2131364429);
        RemoteImageView remoteImageView = viewFindViewById instanceof RemoteImageView ? (RemoteImageView) viewFindViewById : null;
        if (remoteImageView == null) {
            return;
        }
        View viewFindViewById2 = view.findViewById(2131368411);
        if (viewFindViewById2 == null) {
            viewFindViewById2 = null;
        }
        if (viewFindViewById2 == null) {
            return;
        }
        View viewFindViewById3 = view.findViewById(2131366770);
        TextView textView = viewFindViewById3 instanceof TextView ? (TextView) viewFindViewById3 : null;
        if (textView == null) {
            return;
        }
        View viewFindViewById4 = view.findViewById(2131368374);
        if (viewFindViewById4 == null) {
            viewFindViewById4 = null;
        }
        if (viewFindViewById4 == null) {
            return;
        }
        if (!z10) {
            RemoteImageView remoteImageView2 = remoteImageView;
            View view2 = viewFindViewById2;
            viewFindViewById4.setVisibility(4);
            Context context = tabLayout.getContext();
            i.e(context, "tabLayout.context");
            f(textView, false, context);
            RcmdTabData.TabType tabType = tabItems.tabType;
            a(tabType != null ? tabType.unSelected : null, remoteImageView2, textView, view2, tabType != null ? tabType.materialType : null);
            return;
        }
        l<? super d, kotlin.l> lVar = this.f7194b;
        if (lVar != null) {
            lVar.invoke(new d(SearchEventType.SEARCH_TAB_CLICK, null, null, new Object[]{Integer.valueOf(i10), map}, 6));
        }
        viewFindViewById4.setVisibility(0);
        Context context2 = tabLayout.getContext();
        i.e(context2, "tabLayout.context");
        f(textView, true, context2);
        RcmdTabData.TabType tabType2 = tabItems.tabType;
        a(tabType2 != null ? tabType2.selected : null, remoteImageView, textView, viewFindViewById2, tabType2 != null ? tabType2.materialType : null);
    }

    public final void f(TextView textView, boolean z10, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "853421854")) {
            iSurgeon.surgeon$dispatch("853421854", new Object[]{this, textView, Boolean.valueOf(z10), context});
            return;
        }
        if (z10) {
            v7.a.f16653c.getClass();
            Typeface typefaceB = v7.a.C0216a.b(1, context);
            if (typefaceB != null) {
                textView.setTypeface(typefaceB);
                return;
            } else {
                textView.setTypeface(Typeface.DEFAULT_BOLD);
                return;
            }
        }
        v7.a.f16653c.getClass();
        Typeface typefaceB2 = v7.a.C0216a.b(0, context);
        if (typefaceB2 != null) {
            textView.setTypeface(typefaceB2);
        } else {
            textView.setTypeface(Typeface.DEFAULT);
        }
    }

    public final void g(@Nullable ua.d dVar, @Nullable c cVar, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-674556869")) {
            iSurgeon.surgeon$dispatch("-674556869", new Object[]{this, dVar, cVar, str});
            return;
        }
        this.f7194b = dVar != null ? dVar.getFormat() : null;
        TabLayout tabLayout = this.f7193a;
        if (tabLayout != null) {
            tabLayout.addOnTabSelectedListener(new b(dVar, this, cVar, str));
        }
    }
}
