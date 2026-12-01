package com.alibaba.aliexpress.android.search.activate.nav.activate;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.credentials.d1;
import androidx.fragment.app.FragmentActivity;
import bn0.r;
import com.alibaba.aliexpress.aeui.iconfont.AEFontType;
import com.alibaba.aliexpress.android.search.activate.bean.ActivateNativeCellBean;
import com.alibaba.aliexpress.android.search.activate.bean.HistoryBean;
import com.alibaba.aliexpress.android.search.activate.nav.view.FlowLayout;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.aliexpress.res.widget.rounded.RoundLinearLayout;
import com.alibaba.aliexpress.res.widget.rounded.RoundedImageView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.optional.dialog.MaterialDialog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaidetail.ui.description.DescriptionTitleProvider;
import com.aliexpress.module.home.debug.v;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.x;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/alibaba/aliexpress/android/search/activate/nav/activate/ActivateNativeViewHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Lcom/alibaba/aliexpress/android/search/activate/nav/activate/i;", "a", "b", "module-search-activate_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ActivateNativeViewHolder extends ANCHolder<i> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final FragmentActivity f6634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final TextView f6635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final RemoteImageView f6636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final FlowLayout f6637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final FrameLayout f6638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final View f6639f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public String f6640g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public i f6641h;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final List<JSONObject> f6642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final JSONObject f6643b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f6644c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final FlowLayout f6645d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public final ActivateNativeCellBean f6646e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull List<? extends JSONObject> list, @Nullable JSONObject jSONObject, boolean z10, @NotNull FlowLayout flowLayout, @NotNull ActivateNativeCellBean activateNativeCellBean) {
            kotlin.jvm.internal.i.f(flowLayout, "flowLayout");
            this.f6642a = list;
            this.f6643b = jSONObject;
            this.f6644c = z10;
            this.f6645d = flowLayout;
            this.f6646e = activateNativeCellBean;
        }

        /* JADX WARN: Code duplicated, block: B:51:0x01a4 A[Catch: all -> 0x0196, TRY_LEAVE, TryCatch #1 {all -> 0x0196, blocks: (B:38:0x0158, B:40:0x015e, B:42:0x0164, B:45:0x016c, B:47:0x0191, B:50:0x0198, B:69:0x01f5, B:51:0x01a4, B:58:0x01c7, B:60:0x01d0, B:62:0x01da, B:63:0x01dc, B:65:0x01e3, B:67:0x01ed, B:68:0x01ef), top: B:85:0x0158 }] */
        /* JADX WARN: Code duplicated, block: B:54:0x01c0  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0 */
        /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
        /* JADX WARN: Type inference failed for: r4v21 */
        public final void a() {
            char c10;
            char c11;
            boolean z10;
            b bVar;
            b bVar2;
            int intValue;
            String string;
            Object obj;
            char c12 = 2;
            int i10 = 3;
            ?? r6 = 0;
            char c13 = 1;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1594002033")) {
                iSurgeon.surgeon$dispatch("1594002033", new Object[]{this});
                return;
            }
            boolean z11 = this.f6644c;
            if (z11) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1549690859")) {
                    iSurgeon2.surgeon$dispatch("-1549690859", new Object[]{this});
                } else {
                    LinkedHashMap linkedHashMapC = d1.c("spm-cnt", "a1z65.search.searchhistory.0");
                    JSONObject jSONObject = this.f6643b;
                    if (jSONObject != null) {
                        try {
                            obj = Result.constructor-impl((String) linkedHashMapC.put("utLogMap", jSONObject.toJSONString()));
                        } catch (Throwable th2) {
                            obj = Result.constructor-impl(kotlin.g.a(th2));
                        }
                        Result.box-impl(obj);
                    }
                    ke.i.e("Page_Search", "Search_History_Card", "a1z65.search.searchhistory.0", linkedHashMapC);
                }
            }
            FlowLayout flowLayout = this.f6645d;
            flowLayout.removeAllViews();
            List<JSONObject> list = this.f6642a;
            int size = list.size();
            int i11 = 0;
            while (i11 < size) {
                JSONObject jSONObject2 = list.get(i11);
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1332847509")) {
                    Object[] objArr = new Object[i10];
                    objArr[r6] = this;
                    objArr[c13] = flowLayout;
                    objArr[c12] = jSONObject2;
                    bVar2 = (b) iSurgeon3.surgeon$dispatch("-1332847509", objArr);
                    z10 = z11;
                    c10 = 2;
                    c11 = 1;
                } else {
                    View viewInflate = LayoutInflater.from(flowLayout.getContext()).inflate(2131559888, flowLayout, (boolean) r6);
                    View viewFindViewById = viewInflate.findViewById(2131368152);
                    kotlin.jvm.internal.i.d(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
                    TextView textView = (TextView) viewFindViewById;
                    View viewFindViewById2 = viewInflate.findViewById(2131364238);
                    kotlin.jvm.internal.i.d(viewFindViewById2, "null cannot be cast to non-null type com.alibaba.aliexpress.res.widget.rounded.RoundedImageView");
                    RoundedImageView roundedImageView = (RoundedImageView) viewFindViewById2;
                    View viewFindViewById3 = viewInflate.findViewById(2131364115);
                    c10 = 2;
                    kotlin.jvm.internal.i.d(viewFindViewById3, "null cannot be cast to non-null type com.alibaba.aliexpress.painter.widget.RemoteImageView");
                    RemoteImageView remoteImageView = (RemoteImageView) viewFindViewById3;
                    View viewFindViewById4 = viewInflate.findViewById(2131364635);
                    c11 = 1;
                    kotlin.jvm.internal.i.d(viewFindViewById4, "null cannot be cast to non-null type com.alibaba.aliexpress.res.widget.rounded.RoundLinearLayout");
                    RoundLinearLayout roundLinearLayout = (RoundLinearLayout) viewFindViewById4;
                    int iA = com.aliexpress.service.utils.a.a(flowLayout.getContext(), 16.0f);
                    int iA2 = com.aliexpress.service.utils.a.a(flowLayout.getContext(), 8.0f);
                    int iA3 = com.aliexpress.service.utils.a.a(flowLayout.getContext(), 6.0f);
                    z10 = z11;
                    int iA4 = com.aliexpress.service.utils.a.a(flowLayout.getContext(), 28.0f);
                    ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                    if (marginLayoutParams != null) {
                        marginLayoutParams.setMarginEnd(iA2);
                        marginLayoutParams.bottomMargin = iA2;
                        roundLinearLayout.setPadding(iA3, iA3, iA3, iA3);
                        roundLinearLayout.setGravity(16);
                        roundLinearLayout.getLayoutParams().width = -2;
                        if (z10 && i8.d.f()) {
                            roundLinearLayout.getLayoutParams().height = iA4;
                        } else {
                            roundLinearLayout.getLayoutParams().height = -2;
                        }
                    }
                    roundedImageView.setVisibility(8);
                    if (z10) {
                        try {
                            if (i8.d.f()) {
                                String string2 = jSONObject2.getString("imageUrl");
                                if (string2 != null && string2.length() != 0) {
                                    roundLinearLayout.setPadding(iA3, 0, iA3, 0);
                                    roundLinearLayout.setGravity(16);
                                    int iA5 = com.aliexpress.service.utils.a.a(flowLayout.getContext(), 2.0f);
                                    int iA6 = com.aliexpress.service.utils.a.a(flowLayout.getContext(), 20.0f);
                                    roundedImageView.setVisibility(0);
                                    ViewGroup.LayoutParams layoutParams2 = roundedImageView.getLayoutParams();
                                    if (layoutParams2 != null) {
                                        layoutParams2.width = iA6;
                                        layoutParams2.height = iA6;
                                    }
                                    roundedImageView.setCornerRadius(iA5);
                                    roundedImageView.load(jSONObject2.getString("imageUrl"));
                                }
                            } else {
                                int intValue2 = jSONObject2.getIntValue("business_tag_height");
                                intValue = jSONObject2.getIntValue("business_tag_width");
                                String string3 = jSONObject2.getString("business_tag_url");
                                string = jSONObject2.getString("business_tag_position");
                                if (string == null) {
                                    string = "behind";
                                }
                                if (intValue <= 0 && intValue2 > 0 && string3 != null) {
                                    int i12 = (intValue2 / intValue) * iA;
                                    if ("behind".equals(string)) {
                                        remoteImageView.setVisibility(0);
                                        ViewGroup.LayoutParams layoutParams3 = remoteImageView.getLayoutParams();
                                        if (layoutParams3 != null) {
                                            layoutParams3.width = i12;
                                        }
                                        bVar = new b(viewInflate, textView, remoteImageView);
                                    } else {
                                        roundedImageView.setVisibility(0);
                                        ViewGroup.LayoutParams layoutParams4 = roundedImageView.getLayoutParams();
                                        if (layoutParams4 != null) {
                                            layoutParams4.width = i12;
                                        }
                                        bVar = new b(viewInflate, textView, roundedImageView);
                                    }
                                }
                            }
                            Result.constructor-impl(l.a);
                        } catch (Throwable th3) {
                            Result.constructor-impl(kotlin.g.a(th3));
                        }
                        bVar = new b(viewInflate, textView, null);
                    } else {
                        int intValue3 = jSONObject2.getIntValue("business_tag_height");
                        intValue = jSONObject2.getIntValue("business_tag_width");
                        String string4 = jSONObject2.getString("business_tag_url");
                        string = jSONObject2.getString("business_tag_position");
                        if (string == null) {
                            string = "behind";
                        }
                        if (intValue <= 0) {
                        }
                        Result.constructor-impl(l.a);
                        bVar = new b(viewInflate, textView, null);
                    }
                    bVar2 = bVar;
                }
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-959445827")) {
                    Integer numValueOf = Integer.valueOf(i11);
                    Object[] objArr2 = new Object[3];
                    objArr2[0] = this;
                    objArr2[c11] = bVar2;
                    objArr2[c10] = numValueOf;
                    iSurgeon4.surgeon$dispatch("-959445827", objArr2);
                } else {
                    try {
                        JSONObject jSONObject3 = list.get(i11);
                        JSONObject jSONObject4 = this.f6643b;
                        boolean z12 = this.f6644c;
                        ActivateNativeCellBean activateNativeCellBean = this.f6646e;
                        bVar2.c(jSONObject3, i11, jSONObject4, z12, activateNativeCellBean.tppTrace, activateNativeCellBean.guide_trace);
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                }
                flowLayout.addView(bVar2.d());
                i11++;
                z11 = z10;
                size = size;
                c12 = 2;
                i10 = 3;
                r6 = 0;
                c13 = 1;
            }
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final View f6647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final TextView f6648b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final RemoteImageView f6649c;

        public b(@NotNull View view, @NotNull TextView textView, @Nullable RemoteImageView remoteImageView) {
            this.f6647a = view;
            this.f6648b = textView;
            this.f6649c = remoteImageView;
        }

        public static void a(JSONObject jSONObject, b bVar, String str, String str2, String str3, LinkedHashMap linkedHashMap, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1205170416")) {
                iSurgeon.surgeon$dispatch("-1205170416", new Object[]{jSONObject, bVar, str, str2, "Page_Search", str3, linkedHashMap, view});
                return;
            }
            kotlin.jvm.internal.i.f(jSONObject, "$word");
            kotlin.jvm.internal.i.f(bVar, "this$0");
            kotlin.jvm.internal.i.f(str3, "$spm");
            String string = jSONObject.getString("search_action_url");
            boolean zIsEmpty = TextUtils.isEmpty(string);
            TextView textView = bVar.f6648b;
            if (zIsEmpty) {
                i8.b bVar2 = i8.b.f13995a;
                String str4 = (String) i8.b.f13995a.f(textView.getContext(), null).get("osf");
                i8.e eVar = i8.e.f14003a;
                i8.e.d(textView.getContext(), str4, str, null, null, str2, 24);
            } else {
                Nav navD = Nav.d(textView.getContext());
                i8.b bVar3 = i8.b.f13995a;
                String strB = i8.b.b(textView.getContext(), string);
                if (strB != null) {
                    string = strB;
                }
                navD.z(string);
            }
            ke.i.E("Page_Search", "Page_Search_Search_Discovery_Click", str3, linkedHashMap);
        }

        public static void b(b bVar, String str, JSONObject jSONObject, String str2, JSONObject jSONObject2, String str3, LinkedHashMap linkedHashMap, View view) {
            String str4;
            String str5;
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-447745364")) {
                iSurgeon.surgeon$dispatch("-447745364", new Object[]{bVar, str, jSONObject, "Page_Search", str2, jSONObject2, str3, linkedHashMap, view});
                return;
            }
            kotlin.jvm.internal.i.f(bVar, "this$0");
            kotlin.jvm.internal.i.f(jSONObject, "$word");
            kotlin.jvm.internal.i.f(str3, "$spm");
            boolean zD = ya.a.f17282a.d();
            i8.c cVar = i8.c.f14000a;
            TextView textView = bVar.f6648b;
            if (zD) {
                str4 = str;
                str5 = "catName";
                cVar.d(textView.getContext(), str4, jSONObject.getString("catName"), jSONObject.getString("catId"), jSONObject.getString("action"), jSONObject.getString("icon"), str2);
            } else {
                str4 = str;
                str5 = "catName";
            }
            if (str4 != null && jSONObject2 != null) {
                jSONObject2.put("display_keyword", (Object) str4);
            }
            if (jSONObject2 != null) {
                try {
                    String jSONString = jSONObject2.toJSONString();
                    kotlin.jvm.internal.i.e(jSONString, "it.toJSONString()");
                    obj = Result.constructor-impl((String) linkedHashMap.put("utLogMap", jSONString));
                } catch (Throwable th2) {
                    obj = Result.constructor-impl(kotlin.g.a(th2));
                }
                Result.box-impl(obj);
            }
            ke.i.E("Page_Search", "Search_History_Clk", str3, linkedHashMap);
            if (ya.a.f17282a.d()) {
                return;
            }
            cVar.d(textView.getContext(), str4, jSONObject.getString(str5), jSONObject.getString("catId"), jSONObject.getString("action"), jSONObject.getString("icon"), str2);
        }

        public final void c(@NotNull final JSONObject jSONObject, int i10, @Nullable final JSONObject jSONObject2, boolean z10, @Nullable String str, @Nullable final String str2) {
            String string;
            Object obj;
            Object obj2;
            RemoteImageView remoteImageView;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1075747294")) {
                iSurgeon.surgeon$dispatch("-1075747294", new Object[]{this, jSONObject, Integer.valueOf(i10), jSONObject2, Boolean.valueOf(z10), "Page_Search", str, str2});
                return;
            }
            kotlin.jvm.internal.i.f(jSONObject, "word");
            if (z10) {
                string = jSONObject.getString("query");
            } else {
                JSONObject jSONObject3 = jSONObject.getJSONObject("display_keyword");
                string = jSONObject3 != null ? jSONObject3.getString("content") : null;
            }
            String string2 = jSONObject.getString("business_tag_url");
            if (string2 != null && (remoteImageView = this.f6649c) != null) {
                remoteImageView.load(string2);
            }
            if (string != null) {
                this.f6648b.setText(string);
            }
            View view = this.f6647a;
            if (z10) {
                final LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (string != null) {
                    if (jSONObject2 != null) {
                        jSONObject2.put("display_keyword", (Object) string);
                    }
                    linkedHashMap.put("exposureKw", string);
                }
                if (w.u("Page_Search", "Search", false)) {
                    linkedHashMap.put("pageName", "Search");
                }
                final String strA = androidx.appcompat.view.menu.c.a(i10, "a1z65.search.searchhistory.");
                if (jSONObject2 != null) {
                    try {
                        String jSONString = jSONObject2.toJSONString();
                        kotlin.jvm.internal.i.e(jSONString, "it.toJSONString()");
                        obj2 = Result.constructor-impl((String) linkedHashMap.put("utLogMap", jSONString));
                    } catch (Throwable th2) {
                        obj2 = Result.constructor-impl(kotlin.g.a(th2));
                    }
                    Result.box-impl(obj2);
                }
                if (str != null) {
                    linkedHashMap.put("tpp_trace", str);
                }
                ke.i.e("Page_Search", "Search_History", strA, linkedHashMap);
                final String str3 = string;
                view.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.aliexpress.android.search.activate.nav.activate.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        LinkedHashMap linkedHashMap2 = linkedHashMap;
                        ActivateNativeViewHolder.b.b(this.f6663a, str3, jSONObject, str2, jSONObject2, strA, linkedHashMap2, view2);
                    }
                });
                return;
            }
            final String strA2 = androidx.appcompat.view.menu.c.a(i10, "a1z65.search.searchdiscovery.");
            final LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (string != null) {
            }
            if (str != null) {
                linkedHashMap2.put("tpp_trace", str);
            }
            if (w.u("Page_Search", "Search", false)) {
                linkedHashMap2.put("pageName", "Search");
            }
            JSONObject jSONObject4 = jSONObject.getJSONObject("utLogMap");
            if (jSONObject4 != null) {
                if (jSONObject2 != null) {
                    try {
                        String string3 = jSONObject2.getString("fromCache");
                        if (string3 != null) {
                            jSONObject4.put("fromCache", (Object) string3);
                        }
                    } catch (Throwable th3) {
                        obj = Result.constructor-impl(kotlin.g.a(th3));
                    }
                }
                String jSONString2 = jSONObject4.toJSONString();
                kotlin.jvm.internal.i.e(jSONString2, "it.toJSONString()");
                obj = Result.constructor-impl((String) linkedHashMap2.put("utLogMap", jSONString2));
                Result.box-impl(obj);
            }
            ke.i.e("Page_Search", "Search_Discovery", strA2, linkedHashMap2);
            final String str4 = string;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.aliexpress.android.search.activate.nav.activate.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LinkedHashMap linkedHashMap3 = linkedHashMap2;
                    ActivateNativeViewHolder.b.a(jSONObject, this, str4, str2, strA2, linkedHashMap3, view2);
                }
            });
        }

        @NotNull
        public final View d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "679331803") ? (View) iSurgeon.surgeon$dispatch("679331803", new Object[]{this}) : this.f6647a;
        }
    }

    public ActivateNativeViewHolder(@NotNull View view, @NotNull FragmentActivity fragmentActivity) {
        super(view);
        this.f6634a = fragmentActivity;
        View viewFindViewById = view.findViewById(2131368062);
        kotlin.jvm.internal.i.d(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        this.f6635b = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131363058);
        kotlin.jvm.internal.i.d(viewFindViewById2, "null cannot be cast to non-null type com.alibaba.aliexpress.painter.widget.RemoteImageView");
        this.f6636c = (RemoteImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131363603);
        kotlin.jvm.internal.i.d(viewFindViewById3, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.activate.nav.view.FlowLayout");
        this.f6637d = (FlowLayout) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(2131363057);
        kotlin.jvm.internal.i.d(viewFindViewById4, "null cannot be cast to non-null type android.widget.FrameLayout");
        this.f6638e = (FrameLayout) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(2131366116);
        kotlin.jvm.internal.i.d(viewFindViewById5, "null cannot be cast to non-null type android.view.View");
        this.f6639f = viewFindViewById5;
        String str = HistoryBean.TYPE_FOLD_COLLAPSE;
        kotlin.jvm.internal.i.e(str, "TYPE_FOLD_COLLAPSE");
        this.f6640g = str;
    }

    public static void S(final ActivateNativeViewHolder activateNativeViewHolder, View view) {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "481906394")) {
            iSurgeon.surgeon$dispatch("481906394", new Object[]{activateNativeViewHolder, view});
            return;
        }
        kotlin.jvm.internal.i.f(activateNativeViewHolder, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-1144962974");
        final FragmentActivity fragmentActivity = activateNativeViewHolder.f6634a;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("-1144962974", new Object[]{activateNativeViewHolder, fragmentActivity});
            return;
        }
        String string = fragmentActivity.getResources().getString(2131890511);
        String string2 = fragmentActivity.getResources().getString(2131890510);
        com.alibaba.felin.optional.dialog.b bVar = new com.alibaba.felin.optional.dialog.b(fragmentActivity);
        MaterialDialog.b bVar2 = bVar.f10536a;
        bVar2.f10501b = string;
        bVar2.f10509j = string2;
        bVar.d(2131889838, new DialogInterface.OnClickListener() { // from class: com.alibaba.aliexpress.android.search.activate.nav.activate.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                switch (i10) {
                    case 0:
                        ActivateNativeViewHolder.T(dialogInterface, i11);
                        break;
                    default:
                        v.e(dialogInterface, i11);
                        break;
                }
            }
        });
        bVar.f(2131891675, new DialogInterface.OnClickListener() { // from class: com.alibaba.aliexpress.android.search.activate.nav.activate.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                ActivateNativeViewHolder.U(fragmentActivity, activateNativeViewHolder, dialogInterface, i11);
            }
        });
        bVar.i();
    }

    public static void T(DialogInterface dialogInterface, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "238576091")) {
            iSurgeon.surgeon$dispatch("238576091", new Object[]{dialogInterface, Integer.valueOf(i10)});
        } else {
            dialogInterface.dismiss();
        }
    }

    public static void U(Activity activity, ActivateNativeViewHolder activateNativeViewHolder, DialogInterface dialogInterface, int i10) {
        ActivateNativeCellBean activateNativeCellBeanN0;
        ActivateNativeCellBean activateNativeCellBeanN1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1571945791")) {
            iSurgeon.surgeon$dispatch("-1571945791", new Object[]{activity, activateNativeViewHolder, dialogInterface, Integer.valueOf(i10)});
            return;
        }
        kotlin.jvm.internal.i.f(activity, "$activity");
        kotlin.jvm.internal.i.f(activateNativeViewHolder, "this$0");
        i iVar = activateNativeViewHolder.f6641h;
        String str = null;
        String str2 = (iVar == null || (activateNativeCellBeanN1 = iVar.N0()) == null) ? null : activateNativeCellBeanN1.sellerId;
        i iVar2 = activateNativeViewHolder.f6641h;
        if (iVar2 != null && (activateNativeCellBeanN0 = iVar2.N0()) != null) {
            str = activateNativeCellBeanN0.osf;
        }
        i8.d.a(activity, str2, str);
        activateNativeViewHolder.X();
        activateNativeViewHolder.f6639f.requestLayout();
        HashMap map = new HashMap();
        map.put("spm-cnt", "a1z65.search.searchhistorydelete.0");
        ke.i.F("Search", "Search_History_Delete_Click", map);
    }

    public static void V(ActivateNativeViewHolder activateNativeViewHolder, i iVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "988070053")) {
            iSurgeon.surgeon$dispatch("988070053", new Object[]{activateNativeViewHolder, iVar, view});
            return;
        }
        kotlin.jvm.internal.i.f(activateNativeViewHolder, "this$0");
        kotlin.jvm.internal.i.f(iVar, "$viewModel");
        String str = HistoryBean.TYPE_FOLD_EXPAND;
        kotlin.jvm.internal.i.e(str, "TYPE_FOLD_EXPAND");
        activateNativeViewHolder.f6640g = str;
        activateNativeViewHolder.onBind(iVar);
    }

    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public final void onBind(@Nullable final i iVar) {
        ActivateNativeCellBean activateNativeCellBeanN0;
        String str;
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1349509791")) {
            iSurgeon.surgeon$dispatch("-1349509791", new Object[]{this, iVar});
            return;
        }
        this.f6641h = iVar;
        if (iVar == null || (activateNativeCellBeanN0 = iVar.N0()) == null) {
            return;
        }
        boolean z10 = activateNativeCellBeanN0.needExtraTop;
        View view = this.f6639f;
        if (z10) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = com.aliexpress.service.utils.a.a(this.itemView.getContext(), 8.0f);
            }
        }
        List<JSONObject> list = activateNativeCellBeanN0.querys;
        if (list == null || list.isEmpty()) {
            view.getLayoutParams().height = 0;
            return;
        }
        view.getLayoutParams().height = -2;
        List<JSONObject> list2 = activateNativeCellBeanN0.querys;
        if (list2 == null) {
            return;
        }
        String str2 = activateNativeCellBeanN0.modName;
        boolean zEquals = "searchHistoryEntry".equals(str2);
        boolean zEquals2 = "searchDiscoveryEntry".equals(str2);
        RemoteImageView remoteImageView = this.f6636c;
        if (zEquals) {
            remoteImageView.load("https://ae-pic-a1.aliexpress-media.com/kf/S8ff271f87927435e83da52c41b46947ca/39x42.png");
            remoteImageView.setVisibility(0);
        } else {
            remoteImageView.setVisibility(8);
        }
        ActivateNativeCellBean.Action action = activateNativeCellBeanN0.action;
        TextView textView = this.f6635b;
        if (action != null && (str = action.content) != null) {
            textView.setText(str);
        }
        this.f6638e.setOnClickListener(new r(this, 1));
        if (activateNativeCellBeanN0.fromCache) {
            JSONObject jSONObject = activateNativeCellBeanN0.utLogMap;
            if (jSONObject != null) {
                jSONObject.put("fromCache", (Object) "true");
            }
        } else {
            activateNativeCellBeanN0.fromCache = true;
            JSONObject jSONObject2 = activateNativeCellBeanN0.utLogMap;
            if (jSONObject2 != null) {
                jSONObject2.put("fromCache", (Object) "false");
            }
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1609503093")) {
            iSurgeon2.surgeon$dispatch("-1609503093", new Object[]{this, textView, Float.valueOf(12.0f), Boolean.TRUE});
        } else {
            textView.setTextSize(0, o6.d.b(12.0f, textView.getContext()));
            v7.a.C0216a c0216a = v7.a.f16653c;
            Context context = this.itemView.getContext();
            kotlin.jvm.internal.i.e(context, "itemView.context");
            c0216a.getClass();
            Typeface typefaceD = v7.a.C0216a.d(context, 0, AEFontType.FONT_FAMILY_BOLD);
            if (typefaceD == null) {
                textView.setTypeface(Typeface.DEFAULT_BOLD);
            } else {
                textView.setTypeface(typefaceD);
            }
        }
        new a(list2, activateNativeCellBeanN0.utLogMap, zEquals, this.f6637d, activateNativeCellBeanN0).a();
        FlowLayout flowLayout = this.f6637d;
        if (zEquals && za.a.f17434a.r()) {
            if (activateNativeCellBeanN0.packUpMaxNumOfRow < 1) {
                activateNativeCellBeanN0.packUpMaxNumOfRow = 3;
            }
            int i11 = activateNativeCellBeanN0.packUpMaxNumOfRow;
            if (i11 > activateNativeCellBeanN0.expandMaxNumOfRow) {
                activateNativeCellBeanN0.expandMaxNumOfRow = i11;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-771647182")) {
                iSurgeon3.surgeon$dispatch("-771647182", new Object[]{this, iVar, activateNativeCellBeanN0, Boolean.valueOf(zEquals)});
            } else {
                View viewInflate = LayoutInflater.from(this.itemView.getContext()).inflate(2131559888, (ViewGroup) flowLayout, false);
                View viewFindViewById = viewInflate.findViewById(2131368152);
                kotlin.jvm.internal.i.d(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
                TextView textView2 = (TextView) viewFindViewById;
                View viewFindViewById2 = viewInflate.findViewById(2131364238);
                kotlin.jvm.internal.i.d(viewFindViewById2, "null cannot be cast to non-null type com.alibaba.aliexpress.painter.widget.RemoteImageView");
                RemoteImageView remoteImageView2 = (RemoteImageView) viewFindViewById2;
                View viewFindViewById3 = viewInflate.findViewById(2131364115);
                kotlin.jvm.internal.i.d(viewFindViewById3, "null cannot be cast to non-null type com.alibaba.aliexpress.painter.widget.RemoteImageView");
                RemoteImageView remoteImageView3 = (RemoteImageView) viewFindViewById3;
                int iA = com.aliexpress.service.utils.a.a(this.itemView.getContext(), 8.0f);
                viewInflate.setPadding(iA, iA, iA, iA);
                ViewGroup.LayoutParams layoutParams2 = remoteImageView3.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.setMarginStart(0);
                }
                remoteImageView3.setVisibility(0);
                remoteImageView2.setVisibility(8);
                textView2.setVisibility(8);
                if (x.a(this.f6640g, HistoryBean.TYPE_FOLD_EXPAND)) {
                    flowLayout.setMaxLines(activateNativeCellBeanN0.expandMaxNumOfRow);
                    flowLayout.removeTailView();
                } else {
                    if (zEquals && i8.d.f()) {
                        viewInflate.getLayoutParams().height = com.aliexpress.service.utils.a.a(viewInflate.getContext(), 28.0f);
                    } else {
                        viewInflate.getLayoutParams().height = -2;
                    }
                    remoteImageView3.setImageResource(2131233903);
                    viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.aliexpress.android.search.activate.nav.activate.c
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            switch (i10) {
                                case 0:
                                    ActivateNativeViewHolder.V((ActivateNativeViewHolder) this, (i) iVar, view2);
                                    break;
                                default:
                                    DescriptionTitleProvider.TitleHolder.b0(this, (String) iVar, view2);
                                    break;
                            }
                        }
                    });
                    flowLayout.setMaxLines(activateNativeCellBeanN0.packUpMaxNumOfRow);
                    flowLayout.setTailView(viewInflate);
                }
            }
        }
        if (zEquals2) {
            if (activateNativeCellBeanN0.expandMaxNumOfRow < 1) {
                activateNativeCellBeanN0.expandMaxNumOfRow = 10;
            }
            flowLayout.setMaxLines(activateNativeCellBeanN0.expandMaxNumOfRow);
        }
    }

    public final void X() {
        ActivateNativeCellBean activateNativeCellBeanN0;
        ActivateNativeCellBean activateNativeCellBeanN1;
        ActivateNativeCellBean activateNativeCellBeanN2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1594330287")) {
            iSurgeon.surgeon$dispatch("-1594330287", new Object[]{this});
            return;
        }
        i iVar = this.f6641h;
        if ("searchHistoryEntry".equals((iVar == null || (activateNativeCellBeanN2 = iVar.N0()) == null) ? null : activateNativeCellBeanN2.modName)) {
            i8.c cVar = i8.c.f14000a;
            i iVar2 = this.f6641h;
            String str = (iVar2 == null || (activateNativeCellBeanN1 = iVar2.N0()) == null) ? null : activateNativeCellBeanN1.sellerId;
            i iVar3 = this.f6641h;
            ActivateNativeCellBean activateNativeCellBeanB = cVar.b(str, (iVar3 == null || (activateNativeCellBeanN0 = iVar3.N0()) == null) ? null : activateNativeCellBeanN0.osf);
            i iVar4 = this.f6641h;
            ActivateNativeCellBean activateNativeCellBeanN3 = iVar4 != null ? iVar4.N0() : null;
            if (activateNativeCellBeanN3 != null) {
                activateNativeCellBeanN3.querys = activateNativeCellBeanB.querys;
            }
            try {
                onBind(this.f6641h);
                Result.constructor-impl(l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
        }
    }

    public final void onViewWillAppear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "941969407")) {
            iSurgeon.surgeon$dispatch("941969407", new Object[]{this});
        } else {
            super/*com.aliexpress.anc.adapter.multitype.BaseViewHolder*/.onViewWillAppear();
            X();
        }
    }
}
