package com.aliexpress.android.moduleaidetail.ui.description;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.aeui.iconfont.AEIconFontView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.htmlspannable.HtmlSpannable;
import com.aliexpress.module.cart.anc.biz.components.header.UniHeaderVH;
import com.aliexpress.module.cart.us.header.UniHeaderVM;
import com.aliexpress.module.placeorder.biz.components_half.semi_order_total.galaxy.SemiOrderTotalViewHolder;
import com.aliexpress.module.placeorder.biz.pojo.Title;
import com.aliexpress.service.nav.Nav;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class DescriptionTitleProvider extends st.a<jt.b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final j50.a a;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/description/DescriptionTitleProvider$TitleHolder;", "Lcom/aliexpress/android/moduleaidetail/ui/base/AIDetailBaseHolder;", "Ljt/b;", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class TitleHolder extends AIDetailBaseHolder<jt.b> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final LinearLayout A;

        @NotNull
        public final AppCompatTextView B;

        @Nullable
        public final j50.a e;

        @NotNull
        public final AppCompatTextView f;

        @NotNull
        public final AppCompatTextView g;

        @NotNull
        public final AIGuideView h;

        @NotNull
        public final LinearLayout i;

        @NotNull
        public final AEIconFontView j;

        @NotNull
        public final LinearLayout k;

        @NotNull
        public final LinearLayout l;

        @NotNull
        public final AppCompatTextView m;

        @NotNull
        public final LinearLayout n;

        @NotNull
        public final LinearLayout o;

        @NotNull
        public final AppCompatTextView p;

        @NotNull
        public final LinearLayout q;

        @NotNull
        public final AppCompatTextView r;

        @NotNull
        public final View s;

        @NotNull
        public final BrandStoryView t;

        @NotNull
        public final MainPicBlurTool u;
        public boolean v;

        @NotNull
        public final LinearLayout w;

        @NotNull
        public final AppCompatTextView x;

        @NotNull
        public final AppCompatTextView y;

        @NotNull
        public final LinearLayout z;

        public TitleHolder(@NotNull View view, @Nullable j50.a aVar) {
            super(view, aVar);
            this.e = aVar;
            AppCompatTextView appCompatTextViewFindViewById = view.findViewById(2131362162);
            kotlin.jvm.internal.i.e(appCompatTextViewFindViewById, "itemView.findViewById(R.id.ai_desc_title_text)");
            this.f = appCompatTextViewFindViewById;
            AppCompatTextView appCompatTextViewFindViewById2 = view.findViewById(2131362145);
            kotlin.jvm.internal.i.e(appCompatTextViewFindViewById2, "itemView.findViewById(R.id.ai_desc_report_text)");
            this.g = appCompatTextViewFindViewById2;
            View viewFindViewById = view.findViewById(2131362136);
            kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.ai_desc_ai_guide)");
            this.h = (AIGuideView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(2131362152);
            kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.id.ai_desc_spec_area)");
            this.i = (LinearLayout) viewFindViewById2;
            AEIconFontView aEIconFontViewFindViewById = view.findViewById(2131362153);
            kotlin.jvm.internal.i.e(aEIconFontViewFindViewById, "itemView.findViewById(R.id.ai_desc_spec_arrow)");
            this.j = aEIconFontViewFindViewById;
            View viewFindViewById3 = view.findViewById(2131362154);
            kotlin.jvm.internal.i.e(viewFindViewById3, "itemView.findViewById(R.id.ai_desc_spec_container)");
            this.k = (LinearLayout) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(2131362147);
            kotlin.jvm.internal.i.e(viewFindViewById4, "itemView.findViewById(R.….ai_desc_sheet_container)");
            this.l = (LinearLayout) viewFindViewById4;
            AppCompatTextView appCompatTextViewFindViewById3 = view.findViewById(2131362149);
            kotlin.jvm.internal.i.e(appCompatTextViewFindViewById3, "itemView.findViewById(R.id.ai_desc_sheet_title)");
            this.m = appCompatTextViewFindViewById3;
            View viewFindViewById5 = view.findViewById(2131362148);
            kotlin.jvm.internal.i.e(viewFindViewById5, "itemView.findViewById(R.…esc_sheet_item_container)");
            this.n = (LinearLayout) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(2131362150);
            kotlin.jvm.internal.i.e(viewFindViewById6, "itemView.findViewById(R.…esc_size_chart_container)");
            this.o = (LinearLayout) viewFindViewById6;
            AppCompatTextView appCompatTextViewFindViewById4 = view.findViewById(2131362151);
            kotlin.jvm.internal.i.e(appCompatTextViewFindViewById4, "itemView.findViewById(R.….ai_desc_size_chart_text)");
            this.p = appCompatTextViewFindViewById4;
            View viewFindViewById7 = view.findViewById(2131362138);
            kotlin.jvm.internal.i.e(viewFindViewById7, "itemView.findViewById(R.…esc_brand_card_container)");
            this.q = (LinearLayout) viewFindViewById7;
            AppCompatTextView appCompatTextViewFindViewById5 = view.findViewById(2131362139);
            kotlin.jvm.internal.i.e(appCompatTextViewFindViewById5, "itemView.findViewById(R.…and_card_container_title)");
            this.r = appCompatTextViewFindViewById5;
            View viewFindViewById8 = view.findViewById(2131362137);
            kotlin.jvm.internal.i.e(viewFindViewById8, "itemView.findViewById(R.id.ai_desc_brand_card)");
            this.s = viewFindViewById8;
            Object objFindViewById = view.findViewById(2131362140);
            kotlin.jvm.internal.i.e(objFindViewById, "itemView.findViewById(R.…ai_desc_brand_story_view)");
            this.t = (BrandStoryView) objFindViewById;
            this.u = new MainPicBlurTool();
            View viewFindViewById9 = view.findViewById(2131362157);
            kotlin.jvm.internal.i.e(viewFindViewById9, "itemView.findViewById(R.…c_summary_card_container)");
            this.w = (LinearLayout) viewFindViewById9;
            AppCompatTextView appCompatTextViewFindViewById6 = view.findViewById(2131362159);
            kotlin.jvm.internal.i.e(appCompatTextViewFindViewById6, "itemView.findViewById(R.…_desc_summary_card_title)");
            this.x = appCompatTextViewFindViewById6;
            AppCompatTextView appCompatTextViewFindViewById7 = view.findViewById(2131362158);
            kotlin.jvm.internal.i.e(appCompatTextViewFindViewById7, "itemView.findViewById(R.…esc_summary_card_content)");
            this.y = appCompatTextViewFindViewById7;
            View viewFindViewById10 = view.findViewById(2131362146);
            kotlin.jvm.internal.i.e(viewFindViewById10, "itemView.findViewById(R.…sc_sell_points_container)");
            this.z = (LinearLayout) viewFindViewById10;
            View viewFindViewById11 = view.findViewById(2131362164);
            kotlin.jvm.internal.i.e(viewFindViewById11, "itemView.findViewById(R.…desc_view_more_container)");
            this.A = (LinearLayout) viewFindViewById11;
            AppCompatTextView appCompatTextViewFindViewById8 = view.findViewById(2131362165);
            kotlin.jvm.internal.i.e(appCompatTextViewFindViewById8, "itemView.findViewById(R.id.ai_desc_view_more_text)");
            this.B = appCompatTextViewFindViewById8;
        }

        public static void X(TitleHolder titleHolder, JSONObject jSONObject, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2044677783")) {
                iSurgeon.surgeon$dispatch("2044677783", new Object[]{titleHolder, jSONObject, view});
                return;
            }
            kotlin.jvm.internal.i.f(titleHolder, "this$0");
            Context context = ((RecyclerView.ViewHolder) titleHolder).itemView.getContext();
            kotlin.jvm.internal.i.e(context, "itemView.context");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-617927740")) {
                iSurgeon2.surgeon$dispatch("-617927740", new Object[]{titleHolder, jSONObject, context});
                return;
            }
            try {
                Bundle bundle = new Bundle();
                bundle.putString("sellingPointInfo", JSON.toJSONString(jSONObject));
                bundle.putBoolean("showSellPointsPopLayer", true);
                Result.constructor-impl(Boolean.valueOf(Nav.d(context).C(bundle).z("https://m.aliexpress.com/app/tips_overlay.htm")));
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }

        public static void Y(TitleHolder titleHolder, String str, n nVar, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1130929179")) {
                iSurgeon.surgeon$dispatch("-1130929179", new Object[]{titleHolder, str, nVar, view});
                return;
            }
            kotlin.jvm.internal.i.f(titleHolder, "this$0");
            Bundle bundle = new Bundle();
            bundle.putString(DialogData.ActionBtn.ACTION_URL, str);
            bundle.putString("productId", nVar.Z0());
            j50.a aVar = titleHolder.e;
            if (aVar != null) {
                j50.a.f(aVar, "SizeChart_Info_Clk", "0", null, null, 28);
            }
            Nav.d(((RecyclerView.ViewHolder) titleHolder).itemView.getContext()).C(bundle).z("https://m.aliexpress.com/app/web_view.htm");
        }

        public static void Z(TitleHolder titleHolder, JSONObject jSONObject, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1623923178")) {
                iSurgeon.surgeon$dispatch("1623923178", new Object[]{titleHolder, jSONObject, view});
                return;
            }
            kotlin.jvm.internal.i.f(titleHolder, "this$0");
            j50.a aVar = titleHolder.e;
            if (aVar != null) {
                j50.a.f(aVar, "BDG_Product_Sheet_Click", "certification", "energy", null, 24);
            }
            if (!kotlin.jvm.internal.i.a(jSONObject.getString("popType"), "popHalfH5")) {
                String string = jSONObject.getString(DialogData.ActionBtn.ACTION_URL);
                if (string != null) {
                    androidx.recyclerview.widget.a.c(((RecyclerView.ViewHolder) titleHolder).itemView, string);
                    return;
                }
                return;
            }
            try {
                Bundle bundle = new Bundle();
                bundle.putString(DialogData.ActionBtn.ACTION_URL, jSONObject.getString(DialogData.ActionBtn.ACTION_URL));
                bundle.putBoolean("showH5Overlay", true);
                bundle.putString("_title", jSONObject.getString("popTitle"));
                Double d = jSONObject.getDouble("maxHeight");
                if (d != null) {
                    bundle.putDouble("heightFactor", d.doubleValue());
                }
                Result.constructor-impl(Boolean.valueOf(Nav.d(((RecyclerView.ViewHolder) titleHolder).itemView.getContext()).C(bundle).z("https://m.aliexpress.com/app/tips_overlay.htm")));
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }

        public static void a0(TitleHolder titleHolder, n nVar, View view) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1997433979")) {
                iSurgeon.surgeon$dispatch("1997433979", new Object[]{titleHolder, nVar, view});
                return;
            }
            kotlin.jvm.internal.i.f(titleHolder, "this$0");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1587567109")) {
                iSurgeon2.surgeon$dispatch("1587567109", new Object[]{titleHolder, nVar});
                return;
            }
            try {
                if (nVar.f1()) {
                    if (!TextUtils.isEmpty(nVar.b1())) {
                        Bundle bundle = new Bundle();
                        bundle.putString("propGroups", nVar.b1());
                        bundle.putBoolean("isGalaxy", true);
                        bundle.putBoolean("showSpec", true);
                        Nav.d(((RecyclerView.ViewHolder) titleHolder).itemView.getContext()).C(bundle).z("https://m.aliexpress.com/app/tips_overlay.htm");
                    }
                } else if (!TextUtils.isEmpty(nVar.U0())) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("title", ((RecyclerView.ViewHolder) titleHolder).itemView.getContext().getString(2131887569));
                    bundle2.putString("props", nVar.U0());
                    bundle2.putBoolean("isGalaxy", true);
                    Nav.d(((RecyclerView.ViewHolder) titleHolder).itemView.getContext()).C(bundle2).z("https://m.aliexpress.com/app/tips_overlay.htm");
                }
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("itemId", nVar.Z0());
                linkedHashMap.put("errMsg", th2.toString());
                ke.i.t("Page_Detail", "goToItemSpecError", linkedHashMap);
            }
        }

        public static void b0(TitleHolder titleHolder, String str, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-277232341")) {
                iSurgeon.surgeon$dispatch("-277232341", new Object[]{titleHolder, str, view});
            } else {
                kotlin.jvm.internal.i.f(titleHolder, "this$0");
                androidx.recyclerview.widget.a.c(((RecyclerView.ViewHolder) titleHolder).itemView, str);
            }
        }

        public static final void c0(TitleHolder titleHolder, ImageView imageView, List list, int i) {
            int iHeight;
            int iWidth;
            titleHolder.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1725060633")) {
                iSurgeon.surgeon$dispatch("1725060633", new Object[]{titleHolder, imageView, list, Integer.valueOf(i)});
                return;
            }
            int[] iArr = new int[2];
            imageView.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            int i2 = iArr[0];
            rect.left = i2;
            rect.top = iArr[1];
            rect.right = imageView.getWidth() + i2;
            rect.bottom = imageView.getHeight() + iArr[1];
            Drawable drawable = imageView.getDrawable();
            if (drawable == null || drawable.getIntrinsicHeight() <= 0 || drawable.getIntrinsicWidth() <= 0) {
                iHeight = rect.height();
                iWidth = rect.width();
            } else {
                iHeight = drawable.getIntrinsicHeight();
                iWidth = drawable.getIntrinsicWidth();
                qe.c.c().d((String) list.get(i), drawable);
            }
            Bundle bundle = new Bundle();
            bundle.putInt("imageHeight", iHeight);
            bundle.putInt("imageWidth", iWidth);
            bundle.putStringArray("imgUrls", (String[]) list.toArray(new String[0]));
            bundle.putBoolean("needTrack", true);
            bundle.putString("page", "ProductFullImg");
            bundle.putInt("position", i);
            bundle.putBoolean("fromDetailUseDrawablePicView", z.a.T());
            Context context = ((RecyclerView.ViewHolder) titleHolder).itemView.getContext();
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null) {
                Nav.d(activity).C(bundle).D(67108864).E(rect).c(9001).z("https://m.aliexpress.com/app/pic_view.html");
                activity.overridePendingTransition(0, 0);
            }
        }

        /* JADX WARN: Code duplicated, block: B:112:0x02f2  */
        /* JADX WARN: Code duplicated, block: B:113:0x0302  */
        /* JADX WARN: Code duplicated, block: B:124:0x033e  */
        /* JADX WARN: Code duplicated, block: B:127:0x0351  */
        /* JADX WARN: Code duplicated, block: B:128:0x0359  */
        /* JADX WARN: Code duplicated, block: B:132:0x0363  */
        /* JADX WARN: Code duplicated, block: B:137:0x0386  */
        /* JADX WARN: Code duplicated, block: B:138:0x0396  */
        /* JADX WARN: Code duplicated, block: B:142:0x03a5  */
        /* JADX WARN: Code duplicated, block: B:147:0x03d9  */
        /* JADX WARN: Code duplicated, block: B:149:0x03ea  */
        /* JADX WARN: Code duplicated, block: B:151:0x03f7  */
        /* JADX WARN: Code duplicated, block: B:152:0x03fd  */
        /* JADX WARN: Code duplicated, block: B:156:0x040c  */
        /* JADX WARN: Code duplicated, block: B:188:0x04e9  */
        /* JADX WARN: Code duplicated, block: B:189:0x04f8  */
        /* JADX WARN: Code duplicated, block: B:191:0x0501  */
        /* JADX WARN: Code duplicated, block: B:192:0x0508  */
        /* JADX WARN: Code duplicated, block: B:195:0x0512  */
        /* JADX WARN: Code duplicated, block: B:199:0x052a  */
        /* JADX WARN: Code duplicated, block: B:203:0x05ec  */
        /* JADX WARN: Code duplicated, block: B:206:0x05f7  */
        /* JADX WARN: Code duplicated, block: B:208:0x0600  */
        /* JADX WARN: Code duplicated, block: B:210:0x0604  */
        /* JADX WARN: Code duplicated, block: B:211:0x0607  */
        /* JADX WARN: Code duplicated, block: B:214:0x060b  */
        /* JADX WARN: Code duplicated, block: B:217:0x061d  */
        /* JADX WARN: Code duplicated, block: B:221:0x062d  */
        /* JADX WARN: Code duplicated, block: B:226:0x063f  */
        /* JADX WARN: Code duplicated, block: B:227:0x064e  */
        /* JADX WARN: Code duplicated, block: B:229:0x0654  */
        /* JADX WARN: Code duplicated, block: B:231:0x0662  */
        /* JADX WARN: Code duplicated, block: B:237:0x0698  */
        /* JADX WARN: Code duplicated, block: B:238:0x06a6  */
        /* JADX WARN: Code duplicated, block: B:240:0x06af  */
        /* JADX WARN: Code duplicated, block: B:241:0x06b5  */
        /* JADX WARN: Code duplicated, block: B:248:0x06e6  */
        /* JADX WARN: Code duplicated, block: B:251:0x06ed  */
        /* JADX WARN: Code duplicated, block: B:254:0x06f7  */
        /* JADX WARN: Code duplicated, block: B:258:0x0705  */
        /* JADX WARN: Code duplicated, block: B:259:0x0715  */
        /* JADX WARN: Code duplicated, block: B:261:0x072a  */
        /* JADX WARN: Code duplicated, block: B:262:0x0734  */
        /* JADX WARN: Code duplicated, block: B:264:0x073d  */
        /* JADX WARN: Code duplicated, block: B:310:0x0635 A[EDGE_INSN: B:310:0x0635->B:224:0x0635 BREAK  A[LOOP:1: B:204:0x05f1->B:223:0x0631], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:312:0x0631 A[SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v138 */
        /* JADX WARN: Type inference failed for: r0v56, types: [android.text.SpannableStringBuilder] */
        /* JADX WARN: Type inference failed for: r0v57, types: [java.lang.CharSequence] */
        /* JADX WARN: Type inference failed for: r0v59, types: [java.lang.CharSequence] */
        /* JADX WARN: Type inference failed for: r0v76 */
        /* JADX WARN: Type inference failed for: r0v77, types: [java.lang.Object, java.lang.String] */
        /* JADX WARN: Type inference failed for: r13v1, types: [android.widget.TextView, androidx.appcompat.widget.AppCompatTextView] */
        @Override // com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder
        public final void V(dt.a aVar) {
            View.OnClickListener onClickListener;
            char c;
            int i;
            Object obj;
            View view;
            n nVar;
            String str;
            JSONArray jSONArray;
            int i2;
            Object obj2;
            Object obj3;
            ?? spannableStringBuilder;
            ISurgeon iSurgeon;
            boolean zIsEmpty;
            final TitleHolder titleHolder;
            AppCompatTextView appCompatTextView;
            JSONObject jSONObject;
            ?? r0;
            String string;
            Object obj4;
            ISurgeon iSurgeon2;
            final String strG1;
            LinearLayout linearLayout;
            final n nVar2;
            ISurgeon iSurgeon3;
            boolean zSupport;
            j50.a aVar2;
            JSONObject jSONObjectA1;
            LinearLayout linearLayout2;
            JSONArray jSONArray2;
            j50.a aVar3;
            ISurgeon iSurgeon4;
            JSONObject jSONObjectV0;
            LinearLayout linearLayout3;
            String strY0;
            String string2;
            RemoteImageView[] remoteImageViewArr;
            TextView[] textViewArr;
            TextView[] textViewArr2;
            JSONArray jSONArray3;
            int i3;
            int i4;
            JSONObject jSONObject2;
            String string3;
            String string4;
            ISurgeon iSurgeon5;
            boolean z;
            MainPicBlurTool mainPicBlurTool;
            x xVarA;
            Lifecycle lifecycle;
            AppCompatTextView appCompatTextView2;
            AppCompatTextView appCompatTextView3;
            ISurgeon iSurgeon6;
            JSONObject jSONObjectD1;
            LinearLayout linearLayout4;
            Object obj5;
            String string5;
            String string6;
            ISurgeon iSurgeon7;
            JSONObject jSONObjectE1;
            LinearLayout linearLayout5;
            LinearLayout linearLayout6;
            JSONArray jSONArray4;
            Integer numH;
            final TitleHolder titleHolder2 = this;
            boolean z2 = false;
            jt.b bVar = (jt.b) aVar;
            ISurgeon iSurgeon8 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon8, "1011143177")) {
                iSurgeon8.surgeon$dispatch("1011143177", new Object[]{titleHolder2, bVar});
                return;
            }
            final n nVar3 = bVar instanceof n ? (n) bVar : null;
            if (nVar3 == null) {
                return;
            }
            ((RecyclerView.ViewHolder) titleHolder2).itemView.setVisibility(0);
            String title = nVar3.getTitle();
            titleHolder2.f.setText((title == null || title.length() == 0) ? ((RecyclerView.ViewHolder) titleHolder2).itemView.getContext().getString(2131887522) : nVar3.getTitle());
            titleHolder2.j.setRotation(com.aliexpress.service.utils.a.p(((RecyclerView.ViewHolder) titleHolder2).itemView.getContext()) ? 180.0f : CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
            titleHolder2.h.bind(nVar3.T0());
            String str2 = "name";
            ISurgeon iSurgeon9 = $surgeonFlag;
            boolean zSupport2 = InstrumentAPI.support(iSurgeon9, "-433475204");
            String str3 = InitSecurityBridge.BLANK_STRING;
            if (!zSupport2) {
                LinearLayout linearLayout7 = titleHolder2.i;
                linearLayout7.setVisibility(0);
                linearLayout7.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaidetail.ui.description.p
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        DescriptionTitleProvider.TitleHolder.a0(this.a, nVar3, view2);
                    }
                });
                JSONArray jSONArrayX0 = nVar3.X0();
                LinearLayout linearLayout8 = titleHolder2.k;
                linearLayout8.removeAllViews();
                if (jSONArrayX0 == null) {
                    onClickListener = null;
                    c = 1;
                    i = 8;
                } else if (jSONArrayX0.isEmpty()) {
                    onClickListener = null;
                    i = 8;
                    c = 1;
                } else {
                    linearLayout8.setVisibility(0);
                    int size = jSONArrayX0.size();
                    int i5 = 0;
                    while (i5 < size) {
                        JSONObject jSONObject3 = jSONArrayX0.getJSONObject(i5);
                        if (jSONObject3 == null) {
                            nVar = nVar3;
                            str = str2;
                            jSONArray = jSONArrayX0;
                            i2 = size;
                        } else {
                            View viewInflate = LayoutInflater.from(((RecyclerView.ViewHolder) titleHolder2).itemView.getContext()).inflate(2131558678, linearLayout8, z2);
                            AppCompatTextView appCompatTextViewFindViewById = viewInflate.findViewById(2131362174);
                            ?? r13 = (AppCompatTextView) viewInflate.findViewById(2131362175);
                            View viewFindViewById = viewInflate.findViewById(2131362176);
                            try {
                                appCompatTextViewFindViewById.setText(HtmlSpannable.a.d(appCompatTextViewFindViewById, jSONObject3.getString(str2)));
                                obj = Result.constructor-impl(kotlin.l.a);
                            } catch (Throwable th) {
                                obj = Result.constructor-impl(kotlin.g.a(th));
                            }
                            if (Result.exceptionOrNull-impl(obj) != null) {
                                String string7 = jSONObject3.getString(str2);
                                if (string7 == null) {
                                    string7 = InitSecurityBridge.BLANK_STRING;
                                }
                                appCompatTextViewFindViewById.setText(string7);
                            }
                            String string8 = jSONObject3.getString("attrValues");
                            if (string8 == null || string8.length() == 0) {
                                view = viewInflate;
                                nVar = nVar3;
                                str = str2;
                                jSONArray = jSONArrayX0;
                                i2 = size;
                                try {
                                    r13.setText(HtmlSpannable.a.d((TextView) r13, jSONObject3.getString("value")));
                                    obj2 = Result.constructor-impl(kotlin.l.a);
                                } catch (Throwable th2) {
                                    obj2 = Result.constructor-impl(kotlin.g.a(th2));
                                }
                                if (Result.exceptionOrNull-impl(obj2) != null) {
                                    String string9 = jSONObject3.getString("value");
                                    if (string9 == null) {
                                        string9 = InitSecurityBridge.BLANK_STRING;
                                    }
                                    r13.setText(string9);
                                }
                            } else {
                                try {
                                    obj3 = Result.constructor-impl(JSON.parseArray(string8, a.class));
                                } catch (Throwable th3) {
                                    obj3 = Result.constructor-impl(kotlin.g.a(th3));
                                }
                                if (Result.isFailure-impl(obj3)) {
                                    obj3 = null;
                                }
                                List list = (List) obj3;
                                List list2 = list;
                                if (list2 == null || list2.isEmpty()) {
                                    view = viewInflate;
                                    nVar = nVar3;
                                    str = str2;
                                    jSONArray = jSONArrayX0;
                                    i2 = size;
                                    r13.setText(InitSecurityBridge.BLANK_STRING);
                                } else {
                                    r13.setMovementMethod(LinkMovementMethod.getInstance());
                                    r13.setHighlightColor(0);
                                    Context context = ((RecyclerView.ViewHolder) titleHolder2).itemView.getContext();
                                    String str4 = "itemView.context";
                                    kotlin.jvm.internal.i.e(context, "itemView.context");
                                    ISurgeon iSurgeon10 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon10, "834854980")) {
                                        spannableStringBuilder = (CharSequence) iSurgeon10.surgeon$dispatch("834854980", new Object[]{titleHolder2, context, list});
                                    } else {
                                        spannableStringBuilder = new SpannableStringBuilder();
                                        Iterator it = list.iterator();
                                        int i6 = 0;
                                        while (it.hasNext()) {
                                            Object next = it.next();
                                            int i7 = i6 + 1;
                                            if (i6 < 0) {
                                                kotlin.collections.r.l();
                                                throw null;
                                            }
                                            a aVar4 = (a) next;
                                            Iterator it2 = it;
                                            int length = spannableStringBuilder.length();
                                            String strA = aVar4.a();
                                            String str5 = str2;
                                            spannableStringBuilder.append(strA == null ? InitSecurityBridge.BLANK_STRING : strA);
                                            int length2 = spannableStringBuilder.length();
                                            JSONArray jSONArray5 = jSONArrayX0;
                                            String strB = aVar4.b();
                                            int i8 = size;
                                            Context context2 = ((RecyclerView.ViewHolder) titleHolder2).itemView.getContext();
                                            kotlin.jvm.internal.i.e(context2, str4);
                                            String str6 = str4;
                                            ISurgeon iSurgeon11 = $surgeonFlag;
                                            n nVar4 = nVar3;
                                            spannableStringBuilder.setSpan(InstrumentAPI.support(iSurgeon11, "-890599189") ? (ClickableSpan) iSurgeon11.surgeon$dispatch("-890599189", new Object[]{this, strB, context2}) : new t(context2, strB), length, length2, 33);
                                            spannableStringBuilder.setSpan(new ForegroundColorSpan(context.getResources().getColor(2131099793)), length, length2, 33);
                                            if (i6 != list.size() - 1) {
                                                spannableStringBuilder.append("\n");
                                            }
                                            titleHolder2 = this;
                                            size = i8;
                                            i6 = i7;
                                            it = it2;
                                            jSONArrayX0 = jSONArray5;
                                            str2 = str5;
                                            str4 = str6;
                                            nVar3 = nVar4;
                                            viewInflate = viewInflate;
                                        }
                                    }
                                    view = viewInflate;
                                    nVar = nVar3;
                                    str = str2;
                                    jSONArray = jSONArrayX0;
                                    i2 = size;
                                    r13.setText(spannableStringBuilder);
                                }
                            }
                            viewFindViewById.setVisibility(i5 == jSONArray.size() + (-1) ? 0 : 4);
                            linearLayout8.addView(view);
                        }
                        i5++;
                        size = i2;
                        jSONArrayX0 = jSONArray;
                        str2 = str;
                        nVar3 = nVar;
                        z2 = false;
                        titleHolder2 = this;
                    }
                }
                linearLayout8.setVisibility(i);
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "80042962")) {
                    Object[] objArr = new Object[2];
                    objArr[0] = this;
                    objArr[c] = nVar3;
                    iSurgeon.surgeon$dispatch("80042962", objArr);
                    titleHolder = this;
                } else {
                    String strC1 = nVar3.c1();
                    zIsEmpty = TextUtils.isEmpty(strC1);
                    titleHolder = this;
                    appCompatTextView = titleHolder.g;
                    if (zIsEmpty && z.a.b1()) {
                        try {
                            appCompatTextView.setText(HtmlSpannable.a.d(appCompatTextView, strC1));
                            obj4 = Result.constructor-impl(kotlin.l.a);
                        } catch (Throwable th4) {
                            obj4 = Result.constructor-impl(kotlin.g.a(th4));
                        }
                        if (Result.exceptionOrNull-impl(obj4) != null) {
                            appCompatTextView.setText(2131890557);
                        }
                    } else {
                        appCompatTextView.setText(2131890557);
                    }
                    jSONObject = (JSONObject) nVar3.N0().r2().d();
                    if (jSONObject != null) {
                        string = jSONObject.getString("complaintUrl");
                    } else {
                        r0 = onClickListener;
                    }
                    if (r0 != 0 || r0.length() == 0) {
                        r0 = string;
                        r0 = string;
                        appCompatTextView.setVisibility(8);
                        appCompatTextView.setOnClickListener(onClickListener);
                    } else {
                        r0 = string;
                        appCompatTextView.setVisibility(0);
                        appCompatTextView.setOnClickListener(new com.alibaba.aliexpress.android.search.activate.nav.activate.c(titleHolder, (Object) r0, 1));
                    }
                }
                iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1585880278")) {
                    iSurgeon2.surgeon$dispatch("1585880278", new Object[]{titleHolder, nVar3});
                    nVar2 = nVar3;
                } else {
                    final int i9 = 0;
                    strG1 = nVar3.g1();
                    linearLayout = titleHolder.o;
                    if (strG1 != null || strG1.length() == 0) {
                        nVar2 = nVar3;
                        linearLayout.setVisibility(8);
                        linearLayout.setOnClickListener(null);
                    } else {
                        linearLayout.setVisibility(0);
                        nVar2 = nVar3;
                        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaidetail.ui.description.o
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                switch (i9) {
                                    case 0:
                                        DescriptionTitleProvider.TitleHolder.Y((DescriptionTitleProvider.TitleHolder) titleHolder, (String) strG1, (n) nVar2, view2);
                                        break;
                                    case 1:
                                        UniHeaderVH.VH.b0(view2, (UniHeaderVH.VH) nVar2, (UniHeaderVH) strG1, (UniHeaderVM) titleHolder);
                                        break;
                                    default:
                                        SemiOrderTotalViewHolder.create.1.a.a((Title) titleHolder, (com.aliexpress.module.placeorder.biz.components_half.semi_order_total.galaxy.a) strG1, (TextView) nVar2, view2);
                                        break;
                                }
                            }
                        });
                        titleHolder.p.setText(2131891462);
                    }
                }
                iSurgeon3 = $surgeonFlag;
                zSupport = InstrumentAPI.support(iSurgeon3, "538187009");
                aVar2 = titleHolder.e;
                if (zSupport) {
                    iSurgeon3.surgeon$dispatch("538187009", new Object[]{titleHolder, nVar2});
                } else {
                    jSONObjectA1 = nVar2.a1();
                    LinearLayout linearLayout9 = titleHolder.n;
                    linearLayout9.removeAllViews();
                    linearLayout2 = titleHolder.l;
                    if (jSONObjectA1 == null) {
                        jSONArray2 = jSONObjectA1.getJSONArray("items");
                        if (jSONArray2 != null || jSONArray2.isEmpty()) {
                            aVar3 = aVar2;
                            linearLayout2.setVisibility(8);
                        } else {
                            linearLayout2.setVisibility(0);
                            String string10 = jSONObjectA1.getString("title");
                            if (string10 == null) {
                                string10 = InitSecurityBridge.BLANK_STRING;
                            }
                            titleHolder.m.setText(string10);
                            int size2 = jSONArray2.size();
                            int i11 = 0;
                            while (i11 < size2) {
                                final JSONObject jSONObject4 = jSONArray2.getJSONObject(i11);
                                if (jSONObject4 == null) {
                                    size2 = size2;
                                } else {
                                    View viewInflate2 = LayoutInflater.from(((RecyclerView.ViewHolder) titleHolder).itemView.getContext()).inflate(2131558676, (ViewGroup) linearLayout9, false);
                                    RemoteImageView remoteImageViewFindViewById = viewInflate2.findViewById(2131362171);
                                    AppCompatTextView appCompatTextViewFindViewById2 = viewInflate2.findViewById(2131362172);
                                    View viewFindViewById2 = viewInflate2.findViewById(2131362173);
                                    String string11 = jSONObject4.getString(AEDetailRichTextBannerItem.TYPE_ICON);
                                    if (string11 != null && string11.length() != 0) {
                                        remoteImageViewFindViewById.setImageLoadListener(new s(viewInflate2, remoteImageViewFindViewById));
                                        remoteImageViewFindViewById.load(string11);
                                    }
                                    String string12 = jSONObject4.getString(AEDetailRichTextBannerItem.TYPE_TEXT);
                                    if (string12 == null) {
                                        string12 = InitSecurityBridge.BLANK_STRING;
                                    }
                                    appCompatTextViewFindViewById2.setText(string12);
                                    viewInflate2.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaidetail.ui.description.q
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view2) {
                                            DescriptionTitleProvider.TitleHolder.Z(this.a, jSONObject4, view2);
                                        }
                                    });
                                    viewFindViewById2.setVisibility(i11 == jSONArray2.size() + (-1) ? 8 : 0);
                                    linearLayout9.addView(viewInflate2, new LinearLayout.LayoutParams(-1, com.aliexpress.service.utils.a.a(((RecyclerView.ViewHolder) titleHolder).itemView.getContext(), 30.0f)));
                                }
                                i11++;
                                size2 = size2;
                            }
                            if (aVar2 != null) {
                                j50.a.b(aVar2, "Page_Detail_BDG_Product_Sheet_Exposure", "certification", "energy", null, null, 24);
                                aVar3 = aVar2;
                            }
                        }
                        iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "-1596351056")) {
                            jSONObjectV0 = nVar2.V0();
                            linearLayout3 = titleHolder.q;
                            if (jSONObjectV0 == null) {
                                linearLayout3.setVisibility(0);
                                strY0 = nVar2.Y0();
                                if (strY0 == null) {
                                    strY0 = InitSecurityBridge.BLANK_STRING;
                                }
                                titleHolder.r.setText(strY0);
                                View view2 = titleHolder.s;
                                AppCompatTextView appCompatTextViewFindViewById3 = view2.findViewById(2131362132);
                                string2 = jSONObjectV0.getString("title");
                                if (string2 == null) {
                                    string2 = InitSecurityBridge.BLANK_STRING;
                                }
                                appCompatTextViewFindViewById3.setText(string2);
                                RemoteImageView remoteImageViewFindViewById2 = view2.findViewById(2131362126);
                                kotlin.jvm.internal.i.e(remoteImageViewFindViewById2, "cardView.findViewById(R.id.ai_brand_card_icon1)");
                                RemoteImageView remoteImageViewFindViewById3 = view2.findViewById(2131362127);
                                kotlin.jvm.internal.i.e(remoteImageViewFindViewById3, "cardView.findViewById(R.id.ai_brand_card_icon2)");
                                RemoteImageView remoteImageViewFindViewById4 = view2.findViewById(2131362128);
                                kotlin.jvm.internal.i.e(remoteImageViewFindViewById4, "cardView.findViewById(R.id.ai_brand_card_icon3)");
                                remoteImageViewArr = new RemoteImageView[]{remoteImageViewFindViewById2, remoteImageViewFindViewById3, remoteImageViewFindViewById4};
                                AppCompatTextView appCompatTextViewFindViewById4 = view2.findViewById(2131362133);
                                kotlin.jvm.internal.i.e(appCompatTextViewFindViewById4, "cardView.findViewById(R.id.ai_brand_card_title1)");
                                AppCompatTextView appCompatTextViewFindViewById5 = view2.findViewById(2131362134);
                                kotlin.jvm.internal.i.e(appCompatTextViewFindViewById5, "cardView.findViewById(R.id.ai_brand_card_title2)");
                                AppCompatTextView appCompatTextViewFindViewById6 = view2.findViewById(2131362135);
                                kotlin.jvm.internal.i.e(appCompatTextViewFindViewById6, "cardView.findViewById(R.id.ai_brand_card_title3)");
                                textViewArr = new AppCompatTextView[]{appCompatTextViewFindViewById4, appCompatTextViewFindViewById5, appCompatTextViewFindViewById6};
                                AppCompatTextView appCompatTextViewFindViewById7 = view2.findViewById(2131362129);
                                kotlin.jvm.internal.i.e(appCompatTextViewFindViewById7, "cardView.findViewById(R.…ai_brand_card_sub_title1)");
                                AppCompatTextView appCompatTextViewFindViewById8 = view2.findViewById(2131362130);
                                kotlin.jvm.internal.i.e(appCompatTextViewFindViewById8, "cardView.findViewById(R.…ai_brand_card_sub_title2)");
                                AppCompatTextView appCompatTextViewFindViewById9 = view2.findViewById(2131362131);
                                kotlin.jvm.internal.i.e(appCompatTextViewFindViewById9, "cardView.findViewById(R.…ai_brand_card_sub_title3)");
                                textViewArr2 = new AppCompatTextView[]{appCompatTextViewFindViewById7, appCompatTextViewFindViewById8, appCompatTextViewFindViewById9};
                                jSONArray3 = jSONObjectV0.getJSONArray("elements");
                                if (jSONArray3 != null) {
                                    i3 = 0;
                                    for (Object obj6 : jSONArray3) {
                                        i4 = i3 + 1;
                                        if (i3 < 3) {
                                            break;
                                        }
                                        if (obj6 instanceof JSONObject) {
                                            jSONObject2 = (JSONObject) obj6;
                                        } else {
                                            jSONObject2 = null;
                                        }
                                        if (jSONObject2 == null) {
                                            remoteImageViewArr[i3].load(jSONObject2.getString(AEDetailRichTextBannerItem.TYPE_ICON));
                                            TextView textView = textViewArr[i3];
                                            string3 = jSONObject2.getString("content");
                                            if (string3 == null) {
                                                string3 = InitSecurityBridge.BLANK_STRING;
                                            }
                                            textView.setText(string3);
                                            TextView textView2 = textViewArr2[i3];
                                            string4 = jSONObject2.getString("subContent");
                                            if (string4 == null) {
                                                string4 = InitSecurityBridge.BLANK_STRING;
                                            }
                                            textView2.setText(string4);
                                        }
                                        i3 = i4;
                                    }
                                }
                            } else {
                                linearLayout3.setVisibility(8);
                            }
                        } else {
                            iSurgeon4.surgeon$dispatch("-1596351056", new Object[]{titleHolder, nVar2});
                        }
                        iSurgeon5 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon5, "-1767865857")) {
                            iSurgeon5.surgeon$dispatch("-1767865857", new Object[]{titleHolder, nVar2});
                        } else {
                            z = titleHolder.v;
                            mainPicBlurTool = titleHolder.u;
                            if (!z) {
                                View view3 = ((RecyclerView.ViewHolder) titleHolder).itemView;
                                kotlin.jvm.internal.i.e(view3, "itemView");
                                xVarA = ViewTreeLifecycleOwner.a(view3);
                                if (xVarA != null && (lifecycle = xVarA.getLifecycle()) != null) {
                                    lifecycle.a(mainPicBlurTool);
                                    titleHolder.v = true;
                                }
                            }
                            JSONObject jSONObjectW0 = nVar2.W0();
                            BrandStoryView brandStoryView = titleHolder.t;
                            brandStoryView.bind(jSONObjectW0, mainPicBlurTool);
                            brandStoryView.setDetailTracker(aVar3);
                            brandStoryView.setOnImageClick(new kv1.q<ImageView, List<? extends String>, Integer, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.description.DescriptionTitleProvider$TitleHolder$bindBrandStory$2
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                {
                                    super(3);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj7, Object obj8, Object obj9) {
                                    invoke((ImageView) obj7, (List<String>) obj8, ((Number) obj9).intValue());
                                    return kotlin.l.a;
                                }

                                public final void invoke(@NotNull ImageView imageView, @NotNull List<String> list3, int i12) {
                                    ISurgeon iSurgeon12 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon12, "-1516091285")) {
                                        iSurgeon12.surgeon$dispatch("-1516091285", new Object[]{this, imageView, list3, Integer.valueOf(i12)});
                                        return;
                                    }
                                    kotlin.jvm.internal.i.f(imageView, "imageView");
                                    kotlin.jvm.internal.i.f(list3, "imageUrls");
                                    j50.a aVar5 = this.this$0.e;
                                    if (aVar5 != null) {
                                        j50.a.f(aVar5, "DetailtapDetailItemImage", "0", null, null, 28);
                                    }
                                    j50.a aVar6 = this.this$0.e;
                                    if (aVar6 != null) {
                                        j50.a.f(aVar6, "BDG_Description_Click", "description", "0", com.alibaba.global.payment.cards.d.a("spm-cnt", "a1z65.detail.description.0"), 16);
                                    }
                                    DescriptionTitleProvider.TitleHolder.c0(this.this$0, imageView, list3, i12);
                                }
                            });
                            brandStoryView.setOnVideoClick(new kv1.p<String, String, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.description.DescriptionTitleProvider$TitleHolder$bindBrandStory$3
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj7, Object obj8) {
                                    invoke((String) obj7, (String) obj8);
                                    return kotlin.l.a;
                                }

                                public final void invoke(@NotNull String str7, @Nullable String str8) {
                                    ISurgeon iSurgeon12 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon12, "103597472")) {
                                        iSurgeon12.surgeon$dispatch("103597472", new Object[]{this, str7, str8});
                                        return;
                                    }
                                    kotlin.jvm.internal.i.f(str7, "coverUrl");
                                    if (str8 != null) {
                                        androidx.recyclerview.widget.a.c(((RecyclerView.ViewHolder) this.this$0).itemView, android.taobao.windvane.extra.uc.m.a("aecmd://video/videoviewer?videoUrl=", str8, "&coverUrl=", str7, "&source=detail"));
                                    }
                                }
                            });
                        }
                        appCompatTextView2 = titleHolder.y;
                        appCompatTextView3 = titleHolder.x;
                        iSurgeon6 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon6, "-1852372913")) {
                            iSurgeon6.surgeon$dispatch("-1852372913", new Object[]{titleHolder, nVar2});
                        } else {
                            jSONObjectD1 = nVar2.d1();
                            linearLayout4 = titleHolder.w;
                            if (jSONObjectD1 == null) {
                                linearLayout4.setVisibility(8);
                            } else {
                                linearLayout4.setVisibility(0);
                                try {
                                    HtmlSpannable htmlSpannable = HtmlSpannable.a;
                                    appCompatTextView3.setText(htmlSpannable.d(appCompatTextView3, jSONObjectD1.getString("title")));
                                    appCompatTextView2.setText(htmlSpannable.d(appCompatTextView2, jSONObjectD1.getString("content")));
                                    obj5 = Result.constructor-impl(kotlin.l.a);
                                } catch (Throwable th5) {
                                    obj5 = Result.constructor-impl(kotlin.g.a(th5));
                                }
                                if (Result.exceptionOrNull-impl(obj5) != null) {
                                    string5 = jSONObjectD1.getString("title");
                                    if (string5 == null) {
                                        string5 = InitSecurityBridge.BLANK_STRING;
                                    }
                                    appCompatTextView3.setText(string5);
                                    string6 = jSONObjectD1.getString("content");
                                    if (string6 != null) {
                                        str3 = string6;
                                    }
                                    appCompatTextView2.setText(str3);
                                }
                            }
                        }
                        iSurgeon7 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon7, "-635929050")) {
                            iSurgeon7.surgeon$dispatch("-635929050", new Object[]{titleHolder, nVar2});
                            return;
                        }
                        int iIntValue = 2;
                        jSONObjectE1 = nVar2.e1();
                        linearLayout5 = titleHolder.z;
                        linearLayout5.removeAllViews();
                        linearLayout5.setOnClickListener(null);
                        linearLayout6 = titleHolder.A;
                        linearLayout6.setOnClickListener(null);
                        if (jSONObjectE1 == null) {
                            linearLayout5.setVisibility(8);
                            linearLayout6.setVisibility(8);
                        }
                        jSONArray4 = jSONObjectE1.getJSONArray("sellingPointList");
                        if (jSONArray4 != null || jSONArray4.isEmpty()) {
                            linearLayout5.setVisibility(8);
                            linearLayout6.setVisibility(8);
                        }
                        String string13 = jSONObjectE1.getString("limitCnt");
                        if (string13 != null && (numH = kotlin.text.s.h(string13)) != null) {
                            iIntValue = numH.intValue();
                        }
                        linearLayout5.setVisibility(0);
                        int i12 = 0;
                        for (Object obj7 : jSONArray4) {
                            int i13 = i12 + 1;
                            if (i12 < 0) {
                                kotlin.collections.r.l();
                                throw null;
                            }
                            if (i12 < iIntValue && obj7 != null && !TextUtils.isEmpty(obj7.toString())) {
                                View viewInflate3 = LayoutInflater.from(((RecyclerView.ViewHolder) titleHolder).itemView.getContext()).inflate(2131558677, (ViewGroup) linearLayout5, false);
                                AppCompatTextView appCompatTextViewFindViewById10 = viewInflate3.findViewById(2131362178);
                                appCompatTextViewFindViewById10.setMaxLines(3);
                                appCompatTextViewFindViewById10.setEllipsize(TextUtils.TruncateAt.END);
                                appCompatTextViewFindViewById10.setText(obj7.toString());
                                linearLayout5.addView(viewInflate3);
                            }
                            i12 = i13;
                        }
                        if (jSONArray4.size() <= iIntValue) {
                            linearLayout6.setVisibility(8);
                            return;
                        }
                        linearLayout6.setVisibility(0);
                        String string14 = jSONObjectE1.getString("viewMoreText");
                        if (!TextUtils.isEmpty(string14)) {
                            titleHolder.B.setText(string14);
                        }
                        r rVar = new r(titleHolder, jSONObjectE1, 0);
                        linearLayout5.setOnClickListener(rVar);
                        linearLayout6.setOnClickListener(rVar);
                        return;
                    }
                    linearLayout2.setVisibility(8);
                }
                aVar3 = aVar2;
                iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-1596351056")) {
                    jSONObjectV0 = nVar2.V0();
                    linearLayout3 = titleHolder.q;
                    if (jSONObjectV0 == null) {
                        linearLayout3.setVisibility(0);
                        strY0 = nVar2.Y0();
                        if (strY0 == null) {
                            strY0 = InitSecurityBridge.BLANK_STRING;
                        }
                        titleHolder.r.setText(strY0);
                        View view4 = titleHolder.s;
                        AppCompatTextView appCompatTextViewFindViewById11 = view4.findViewById(2131362132);
                        string2 = jSONObjectV0.getString("title");
                        if (string2 == null) {
                            string2 = InitSecurityBridge.BLANK_STRING;
                        }
                        appCompatTextViewFindViewById11.setText(string2);
                        RemoteImageView remoteImageViewFindViewById5 = view4.findViewById(2131362126);
                        kotlin.jvm.internal.i.e(remoteImageViewFindViewById5, "cardView.findViewById(R.id.ai_brand_card_icon1)");
                        RemoteImageView remoteImageViewFindViewById6 = view4.findViewById(2131362127);
                        kotlin.jvm.internal.i.e(remoteImageViewFindViewById6, "cardView.findViewById(R.id.ai_brand_card_icon2)");
                        RemoteImageView remoteImageViewFindViewById7 = view4.findViewById(2131362128);
                        kotlin.jvm.internal.i.e(remoteImageViewFindViewById7, "cardView.findViewById(R.id.ai_brand_card_icon3)");
                        remoteImageViewArr = new RemoteImageView[]{remoteImageViewFindViewById5, remoteImageViewFindViewById6, remoteImageViewFindViewById7};
                        AppCompatTextView appCompatTextViewFindViewById12 = view4.findViewById(2131362133);
                        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById12, "cardView.findViewById(R.id.ai_brand_card_title1)");
                        AppCompatTextView appCompatTextViewFindViewById13 = view4.findViewById(2131362134);
                        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById13, "cardView.findViewById(R.id.ai_brand_card_title2)");
                        AppCompatTextView appCompatTextViewFindViewById14 = view4.findViewById(2131362135);
                        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById14, "cardView.findViewById(R.id.ai_brand_card_title3)");
                        textViewArr = new AppCompatTextView[]{appCompatTextViewFindViewById12, appCompatTextViewFindViewById13, appCompatTextViewFindViewById14};
                        AppCompatTextView appCompatTextViewFindViewById15 = view4.findViewById(2131362129);
                        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById15, "cardView.findViewById(R.…ai_brand_card_sub_title1)");
                        AppCompatTextView appCompatTextViewFindViewById16 = view4.findViewById(2131362130);
                        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById16, "cardView.findViewById(R.…ai_brand_card_sub_title2)");
                        AppCompatTextView appCompatTextViewFindViewById17 = view4.findViewById(2131362131);
                        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById17, "cardView.findViewById(R.…ai_brand_card_sub_title3)");
                        textViewArr2 = new AppCompatTextView[]{appCompatTextViewFindViewById15, appCompatTextViewFindViewById16, appCompatTextViewFindViewById17};
                        jSONArray3 = jSONObjectV0.getJSONArray("elements");
                        if (jSONArray3 != null) {
                            i3 = 0;
                            while (r1.hasNext()) {
                                i4 = i3 + 1;
                                if (i3 < 3) {
                                    break;
                                    break;
                                }
                                if (obj6 instanceof JSONObject) {
                                    jSONObject2 = (JSONObject) obj6;
                                } else {
                                    jSONObject2 = null;
                                }
                                if (jSONObject2 == null) {
                                    remoteImageViewArr[i3].load(jSONObject2.getString(AEDetailRichTextBannerItem.TYPE_ICON));
                                    TextView textView3 = textViewArr[i3];
                                    string3 = jSONObject2.getString("content");
                                    if (string3 == null) {
                                        string3 = InitSecurityBridge.BLANK_STRING;
                                    }
                                    textView3.setText(string3);
                                    TextView textView4 = textViewArr2[i3];
                                    string4 = jSONObject2.getString("subContent");
                                    if (string4 == null) {
                                        string4 = InitSecurityBridge.BLANK_STRING;
                                    }
                                    textView4.setText(string4);
                                }
                                i3 = i4;
                            }
                        }
                    } else {
                        linearLayout3.setVisibility(8);
                    }
                } else {
                    iSurgeon4.surgeon$dispatch("-1596351056", new Object[]{titleHolder, nVar2});
                }
                iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-1767865857")) {
                    iSurgeon5.surgeon$dispatch("-1767865857", new Object[]{titleHolder, nVar2});
                } else {
                    z = titleHolder.v;
                    mainPicBlurTool = titleHolder.u;
                    if (!z) {
                        View view5 = ((RecyclerView.ViewHolder) titleHolder).itemView;
                        kotlin.jvm.internal.i.e(view5, "itemView");
                        xVarA = ViewTreeLifecycleOwner.a(view5);
                        if (xVarA != null) {
                            lifecycle.a(mainPicBlurTool);
                            titleHolder.v = true;
                        }
                    }
                    JSONObject jSONObjectW1 = nVar2.W0();
                    BrandStoryView brandStoryView2 = titleHolder.t;
                    brandStoryView2.bind(jSONObjectW1, mainPicBlurTool);
                    brandStoryView2.setDetailTracker(aVar3);
                    brandStoryView2.setOnImageClick(new kv1.q<ImageView, List<? extends String>, Integer, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.description.DescriptionTitleProvider$TitleHolder$bindBrandStory$2
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(3);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj8, Object obj9, Object obj10) {
                            invoke((ImageView) obj8, (List<String>) obj9, ((Number) obj10).intValue());
                            return kotlin.l.a;
                        }

                        public final void invoke(@NotNull ImageView imageView, @NotNull List<String> list3, int i14) {
                            ISurgeon iSurgeon12 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon12, "-1516091285")) {
                                iSurgeon12.surgeon$dispatch("-1516091285", new Object[]{this, imageView, list3, Integer.valueOf(i14)});
                                return;
                            }
                            kotlin.jvm.internal.i.f(imageView, "imageView");
                            kotlin.jvm.internal.i.f(list3, "imageUrls");
                            j50.a aVar5 = this.this$0.e;
                            if (aVar5 != null) {
                                j50.a.f(aVar5, "DetailtapDetailItemImage", "0", null, null, 28);
                            }
                            j50.a aVar6 = this.this$0.e;
                            if (aVar6 != null) {
                                j50.a.f(aVar6, "BDG_Description_Click", "description", "0", com.alibaba.global.payment.cards.d.a("spm-cnt", "a1z65.detail.description.0"), 16);
                            }
                            DescriptionTitleProvider.TitleHolder.c0(this.this$0, imageView, list3, i14);
                        }
                    });
                    brandStoryView2.setOnVideoClick(new kv1.p<String, String, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.description.DescriptionTitleProvider$TitleHolder$bindBrandStory$3
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj8, Object obj9) {
                            invoke((String) obj8, (String) obj9);
                            return kotlin.l.a;
                        }

                        public final void invoke(@NotNull String str7, @Nullable String str8) {
                            ISurgeon iSurgeon12 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon12, "103597472")) {
                                iSurgeon12.surgeon$dispatch("103597472", new Object[]{this, str7, str8});
                                return;
                            }
                            kotlin.jvm.internal.i.f(str7, "coverUrl");
                            if (str8 != null) {
                                androidx.recyclerview.widget.a.c(((RecyclerView.ViewHolder) this.this$0).itemView, android.taobao.windvane.extra.uc.m.a("aecmd://video/videoviewer?videoUrl=", str8, "&coverUrl=", str7, "&source=detail"));
                            }
                        }
                    });
                }
                appCompatTextView2 = titleHolder.y;
                appCompatTextView3 = titleHolder.x;
                iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "-1852372913")) {
                    iSurgeon6.surgeon$dispatch("-1852372913", new Object[]{titleHolder, nVar2});
                } else {
                    jSONObjectD1 = nVar2.d1();
                    linearLayout4 = titleHolder.w;
                    if (jSONObjectD1 == null) {
                        linearLayout4.setVisibility(8);
                    } else {
                        linearLayout4.setVisibility(0);
                        HtmlSpannable htmlSpannable2 = HtmlSpannable.a;
                        appCompatTextView3.setText(htmlSpannable2.d(appCompatTextView3, jSONObjectD1.getString("title")));
                        appCompatTextView2.setText(htmlSpannable2.d(appCompatTextView2, jSONObjectD1.getString("content")));
                        obj5 = Result.constructor-impl(kotlin.l.a);
                        if (Result.exceptionOrNull-impl(obj5) != null) {
                            string5 = jSONObjectD1.getString("title");
                            if (string5 == null) {
                                string5 = InitSecurityBridge.BLANK_STRING;
                            }
                            appCompatTextView3.setText(string5);
                            string6 = jSONObjectD1.getString("content");
                            if (string6 != null) {
                                str3 = string6;
                            }
                            appCompatTextView2.setText(str3);
                        }
                    }
                }
                iSurgeon7 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon7, "-635929050")) {
                    iSurgeon7.surgeon$dispatch("-635929050", new Object[]{titleHolder, nVar2});
                    return;
                }
                int iIntValue2 = 2;
                jSONObjectE1 = nVar2.e1();
                linearLayout5 = titleHolder.z;
                linearLayout5.removeAllViews();
                linearLayout5.setOnClickListener(null);
                linearLayout6 = titleHolder.A;
                linearLayout6.setOnClickListener(null);
                if (jSONObjectE1 == null) {
                    linearLayout5.setVisibility(8);
                    linearLayout6.setVisibility(8);
                } else {
                    jSONArray4 = jSONObjectE1.getJSONArray("sellingPointList");
                    if (jSONArray4 != null) {
                    }
                    linearLayout5.setVisibility(8);
                    linearLayout6.setVisibility(8);
                }
            }
            iSurgeon9.surgeon$dispatch("-433475204", new Object[]{titleHolder2, nVar3});
            nVar3 = nVar3;
            onClickListener = null;
            c = 1;
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "80042962")) {
                Object[] objArr2 = new Object[2];
                objArr2[0] = this;
                objArr2[c] = nVar3;
                iSurgeon.surgeon$dispatch("80042962", objArr2);
                titleHolder = this;
            } else {
                String strC2 = nVar3.c1();
                zIsEmpty = TextUtils.isEmpty(strC2);
                titleHolder = this;
                appCompatTextView = titleHolder.g;
                if (zIsEmpty) {
                    appCompatTextView.setText(2131890557);
                } else {
                    appCompatTextView.setText(2131890557);
                }
                jSONObject = (JSONObject) nVar3.N0().r2().d();
                if (jSONObject != null) {
                    string = jSONObject.getString("complaintUrl");
                } else {
                    r0 = onClickListener;
                }
                if (r0 != 0) {
                    r0 = string;
                    r0 = string;
                    appCompatTextView.setVisibility(8);
                    appCompatTextView.setOnClickListener(onClickListener);
                } else {
                    r0 = string;
                    r0 = string;
                    appCompatTextView.setVisibility(8);
                    appCompatTextView.setOnClickListener(onClickListener);
                }
            }
            iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1585880278")) {
                iSurgeon2.surgeon$dispatch("1585880278", new Object[]{titleHolder, nVar3});
                nVar2 = nVar3;
            } else {
                final int i14 = 0;
                strG1 = nVar3.g1();
                linearLayout = titleHolder.o;
                if (strG1 != null) {
                    nVar2 = nVar3;
                    linearLayout.setVisibility(8);
                    linearLayout.setOnClickListener(null);
                } else {
                    nVar2 = nVar3;
                    linearLayout.setVisibility(8);
                    linearLayout.setOnClickListener(null);
                }
            }
            iSurgeon3 = $surgeonFlag;
            zSupport = InstrumentAPI.support(iSurgeon3, "538187009");
            aVar2 = titleHolder.e;
            if (zSupport) {
                iSurgeon3.surgeon$dispatch("538187009", new Object[]{titleHolder, nVar2});
            } else {
                jSONObjectA1 = nVar2.a1();
                LinearLayout linearLayout10 = titleHolder.n;
                linearLayout10.removeAllViews();
                linearLayout2 = titleHolder.l;
                if (jSONObjectA1 == null) {
                    jSONArray2 = jSONObjectA1.getJSONArray("items");
                    if (jSONArray2 != null) {
                        aVar3 = aVar2;
                        linearLayout2.setVisibility(8);
                    } else {
                        aVar3 = aVar2;
                        linearLayout2.setVisibility(8);
                    }
                    iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-1596351056")) {
                        jSONObjectV0 = nVar2.V0();
                        linearLayout3 = titleHolder.q;
                        if (jSONObjectV0 == null) {
                            linearLayout3.setVisibility(0);
                            strY0 = nVar2.Y0();
                            if (strY0 == null) {
                                strY0 = InitSecurityBridge.BLANK_STRING;
                            }
                            titleHolder.r.setText(strY0);
                            View view6 = titleHolder.s;
                            AppCompatTextView appCompatTextViewFindViewById18 = view6.findViewById(2131362132);
                            string2 = jSONObjectV0.getString("title");
                            if (string2 == null) {
                                string2 = InitSecurityBridge.BLANK_STRING;
                            }
                            appCompatTextViewFindViewById18.setText(string2);
                            RemoteImageView remoteImageViewFindViewById8 = view6.findViewById(2131362126);
                            kotlin.jvm.internal.i.e(remoteImageViewFindViewById8, "cardView.findViewById(R.id.ai_brand_card_icon1)");
                            RemoteImageView remoteImageViewFindViewById9 = view6.findViewById(2131362127);
                            kotlin.jvm.internal.i.e(remoteImageViewFindViewById9, "cardView.findViewById(R.id.ai_brand_card_icon2)");
                            RemoteImageView remoteImageViewFindViewById10 = view6.findViewById(2131362128);
                            kotlin.jvm.internal.i.e(remoteImageViewFindViewById10, "cardView.findViewById(R.id.ai_brand_card_icon3)");
                            remoteImageViewArr = new RemoteImageView[]{remoteImageViewFindViewById8, remoteImageViewFindViewById9, remoteImageViewFindViewById10};
                            AppCompatTextView appCompatTextViewFindViewById19 = view6.findViewById(2131362133);
                            kotlin.jvm.internal.i.e(appCompatTextViewFindViewById19, "cardView.findViewById(R.id.ai_brand_card_title1)");
                            AppCompatTextView appCompatTextViewFindViewById110 = view6.findViewById(2131362134);
                            kotlin.jvm.internal.i.e(appCompatTextViewFindViewById110, "cardView.findViewById(R.id.ai_brand_card_title2)");
                            AppCompatTextView appCompatTextViewFindViewById111 = view6.findViewById(2131362135);
                            kotlin.jvm.internal.i.e(appCompatTextViewFindViewById111, "cardView.findViewById(R.id.ai_brand_card_title3)");
                            textViewArr = new AppCompatTextView[]{appCompatTextViewFindViewById19, appCompatTextViewFindViewById110, appCompatTextViewFindViewById111};
                            AppCompatTextView appCompatTextViewFindViewById112 = view6.findViewById(2131362129);
                            kotlin.jvm.internal.i.e(appCompatTextViewFindViewById112, "cardView.findViewById(R.…ai_brand_card_sub_title1)");
                            AppCompatTextView appCompatTextViewFindViewById113 = view6.findViewById(2131362130);
                            kotlin.jvm.internal.i.e(appCompatTextViewFindViewById113, "cardView.findViewById(R.…ai_brand_card_sub_title2)");
                            AppCompatTextView appCompatTextViewFindViewById114 = view6.findViewById(2131362131);
                            kotlin.jvm.internal.i.e(appCompatTextViewFindViewById114, "cardView.findViewById(R.…ai_brand_card_sub_title3)");
                            textViewArr2 = new AppCompatTextView[]{appCompatTextViewFindViewById112, appCompatTextViewFindViewById113, appCompatTextViewFindViewById114};
                            jSONArray3 = jSONObjectV0.getJSONArray("elements");
                            if (jSONArray3 != null) {
                                i3 = 0;
                                while (r1.hasNext()) {
                                    i4 = i3 + 1;
                                    if (i3 < 3) {
                                        break;
                                        break;
                                    }
                                    if (obj6 instanceof JSONObject) {
                                        jSONObject2 = (JSONObject) obj6;
                                    } else {
                                        jSONObject2 = null;
                                    }
                                    if (jSONObject2 == null) {
                                        remoteImageViewArr[i3].load(jSONObject2.getString(AEDetailRichTextBannerItem.TYPE_ICON));
                                        TextView textView5 = textViewArr[i3];
                                        string3 = jSONObject2.getString("content");
                                        if (string3 == null) {
                                            string3 = InitSecurityBridge.BLANK_STRING;
                                        }
                                        textView5.setText(string3);
                                        TextView textView6 = textViewArr2[i3];
                                        string4 = jSONObject2.getString("subContent");
                                        if (string4 == null) {
                                            string4 = InitSecurityBridge.BLANK_STRING;
                                        }
                                        textView6.setText(string4);
                                    }
                                    i3 = i4;
                                }
                            }
                        } else {
                            linearLayout3.setVisibility(8);
                        }
                    } else {
                        iSurgeon4.surgeon$dispatch("-1596351056", new Object[]{titleHolder, nVar2});
                    }
                    iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "-1767865857")) {
                        iSurgeon5.surgeon$dispatch("-1767865857", new Object[]{titleHolder, nVar2});
                    } else {
                        z = titleHolder.v;
                        mainPicBlurTool = titleHolder.u;
                        if (!z) {
                            View view7 = ((RecyclerView.ViewHolder) titleHolder).itemView;
                            kotlin.jvm.internal.i.e(view7, "itemView");
                            xVarA = ViewTreeLifecycleOwner.a(view7);
                            if (xVarA != null) {
                                lifecycle.a(mainPicBlurTool);
                                titleHolder.v = true;
                            }
                        }
                        JSONObject jSONObjectW2 = nVar2.W0();
                        BrandStoryView brandStoryView3 = titleHolder.t;
                        brandStoryView3.bind(jSONObjectW2, mainPicBlurTool);
                        brandStoryView3.setDetailTracker(aVar3);
                        brandStoryView3.setOnImageClick(new kv1.q<ImageView, List<? extends String>, Integer, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.description.DescriptionTitleProvider$TitleHolder$bindBrandStory$2
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            {
                                super(3);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj8, Object obj9, Object obj10) {
                                invoke((ImageView) obj8, (List<String>) obj9, ((Number) obj10).intValue());
                                return kotlin.l.a;
                            }

                            public final void invoke(@NotNull ImageView imageView, @NotNull List<String> list3, int i15) {
                                ISurgeon iSurgeon12 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon12, "-1516091285")) {
                                    iSurgeon12.surgeon$dispatch("-1516091285", new Object[]{this, imageView, list3, Integer.valueOf(i15)});
                                    return;
                                }
                                kotlin.jvm.internal.i.f(imageView, "imageView");
                                kotlin.jvm.internal.i.f(list3, "imageUrls");
                                j50.a aVar5 = this.this$0.e;
                                if (aVar5 != null) {
                                    j50.a.f(aVar5, "DetailtapDetailItemImage", "0", null, null, 28);
                                }
                                j50.a aVar6 = this.this$0.e;
                                if (aVar6 != null) {
                                    j50.a.f(aVar6, "BDG_Description_Click", "description", "0", com.alibaba.global.payment.cards.d.a("spm-cnt", "a1z65.detail.description.0"), 16);
                                }
                                DescriptionTitleProvider.TitleHolder.c0(this.this$0, imageView, list3, i15);
                            }
                        });
                        brandStoryView3.setOnVideoClick(new kv1.p<String, String, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.description.DescriptionTitleProvider$TitleHolder$bindBrandStory$3
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj8, Object obj9) {
                                invoke((String) obj8, (String) obj9);
                                return kotlin.l.a;
                            }

                            public final void invoke(@NotNull String str7, @Nullable String str8) {
                                ISurgeon iSurgeon12 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon12, "103597472")) {
                                    iSurgeon12.surgeon$dispatch("103597472", new Object[]{this, str7, str8});
                                    return;
                                }
                                kotlin.jvm.internal.i.f(str7, "coverUrl");
                                if (str8 != null) {
                                    androidx.recyclerview.widget.a.c(((RecyclerView.ViewHolder) this.this$0).itemView, android.taobao.windvane.extra.uc.m.a("aecmd://video/videoviewer?videoUrl=", str8, "&coverUrl=", str7, "&source=detail"));
                                }
                            }
                        });
                    }
                    appCompatTextView2 = titleHolder.y;
                    appCompatTextView3 = titleHolder.x;
                    iSurgeon6 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon6, "-1852372913")) {
                        iSurgeon6.surgeon$dispatch("-1852372913", new Object[]{titleHolder, nVar2});
                    } else {
                        jSONObjectD1 = nVar2.d1();
                        linearLayout4 = titleHolder.w;
                        if (jSONObjectD1 == null) {
                            linearLayout4.setVisibility(8);
                        } else {
                            linearLayout4.setVisibility(0);
                            HtmlSpannable htmlSpannable3 = HtmlSpannable.a;
                            appCompatTextView3.setText(htmlSpannable3.d(appCompatTextView3, jSONObjectD1.getString("title")));
                            appCompatTextView2.setText(htmlSpannable3.d(appCompatTextView2, jSONObjectD1.getString("content")));
                            obj5 = Result.constructor-impl(kotlin.l.a);
                            if (Result.exceptionOrNull-impl(obj5) != null) {
                                string5 = jSONObjectD1.getString("title");
                                if (string5 == null) {
                                    string5 = InitSecurityBridge.BLANK_STRING;
                                }
                                appCompatTextView3.setText(string5);
                                string6 = jSONObjectD1.getString("content");
                                if (string6 != null) {
                                    str3 = string6;
                                }
                                appCompatTextView2.setText(str3);
                            }
                        }
                    }
                    iSurgeon7 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon7, "-635929050")) {
                        iSurgeon7.surgeon$dispatch("-635929050", new Object[]{titleHolder, nVar2});
                        return;
                    }
                    int iIntValue3 = 2;
                    jSONObjectE1 = nVar2.e1();
                    linearLayout5 = titleHolder.z;
                    linearLayout5.removeAllViews();
                    linearLayout5.setOnClickListener(null);
                    linearLayout6 = titleHolder.A;
                    linearLayout6.setOnClickListener(null);
                    if (jSONObjectE1 == null) {
                        linearLayout5.setVisibility(8);
                        linearLayout6.setVisibility(8);
                    } else {
                        jSONArray4 = jSONObjectE1.getJSONArray("sellingPointList");
                        if (jSONArray4 != null) {
                        }
                        linearLayout5.setVisibility(8);
                        linearLayout6.setVisibility(8);
                    }
                }
                linearLayout2.setVisibility(8);
            }
            aVar3 = aVar2;
            iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1596351056")) {
                jSONObjectV0 = nVar2.V0();
                linearLayout3 = titleHolder.q;
                if (jSONObjectV0 == null) {
                    linearLayout3.setVisibility(0);
                    strY0 = nVar2.Y0();
                    if (strY0 == null) {
                        strY0 = InitSecurityBridge.BLANK_STRING;
                    }
                    titleHolder.r.setText(strY0);
                    View view8 = titleHolder.s;
                    AppCompatTextView appCompatTextViewFindViewById115 = view8.findViewById(2131362132);
                    string2 = jSONObjectV0.getString("title");
                    if (string2 == null) {
                        string2 = InitSecurityBridge.BLANK_STRING;
                    }
                    appCompatTextViewFindViewById115.setText(string2);
                    RemoteImageView remoteImageViewFindViewById11 = view8.findViewById(2131362126);
                    kotlin.jvm.internal.i.e(remoteImageViewFindViewById11, "cardView.findViewById(R.id.ai_brand_card_icon1)");
                    RemoteImageView remoteImageViewFindViewById12 = view8.findViewById(2131362127);
                    kotlin.jvm.internal.i.e(remoteImageViewFindViewById12, "cardView.findViewById(R.id.ai_brand_card_icon2)");
                    RemoteImageView remoteImageViewFindViewById13 = view8.findViewById(2131362128);
                    kotlin.jvm.internal.i.e(remoteImageViewFindViewById13, "cardView.findViewById(R.id.ai_brand_card_icon3)");
                    remoteImageViewArr = new RemoteImageView[]{remoteImageViewFindViewById11, remoteImageViewFindViewById12, remoteImageViewFindViewById13};
                    AppCompatTextView appCompatTextViewFindViewById116 = view8.findViewById(2131362133);
                    kotlin.jvm.internal.i.e(appCompatTextViewFindViewById116, "cardView.findViewById(R.id.ai_brand_card_title1)");
                    AppCompatTextView appCompatTextViewFindViewById117 = view8.findViewById(2131362134);
                    kotlin.jvm.internal.i.e(appCompatTextViewFindViewById117, "cardView.findViewById(R.id.ai_brand_card_title2)");
                    AppCompatTextView appCompatTextViewFindViewById118 = view8.findViewById(2131362135);
                    kotlin.jvm.internal.i.e(appCompatTextViewFindViewById118, "cardView.findViewById(R.id.ai_brand_card_title3)");
                    textViewArr = new AppCompatTextView[]{appCompatTextViewFindViewById116, appCompatTextViewFindViewById117, appCompatTextViewFindViewById118};
                    AppCompatTextView appCompatTextViewFindViewById119 = view8.findViewById(2131362129);
                    kotlin.jvm.internal.i.e(appCompatTextViewFindViewById119, "cardView.findViewById(R.…ai_brand_card_sub_title1)");
                    AppCompatTextView appCompatTextViewFindViewById1110 = view8.findViewById(2131362130);
                    kotlin.jvm.internal.i.e(appCompatTextViewFindViewById1110, "cardView.findViewById(R.…ai_brand_card_sub_title2)");
                    AppCompatTextView appCompatTextViewFindViewById1111 = view8.findViewById(2131362131);
                    kotlin.jvm.internal.i.e(appCompatTextViewFindViewById1111, "cardView.findViewById(R.…ai_brand_card_sub_title3)");
                    textViewArr2 = new AppCompatTextView[]{appCompatTextViewFindViewById119, appCompatTextViewFindViewById1110, appCompatTextViewFindViewById1111};
                    jSONArray3 = jSONObjectV0.getJSONArray("elements");
                    if (jSONArray3 != null) {
                        i3 = 0;
                        while (r1.hasNext()) {
                            i4 = i3 + 1;
                            if (i3 < 3) {
                                break;
                                break;
                            }
                            if (obj6 instanceof JSONObject) {
                                jSONObject2 = (JSONObject) obj6;
                            } else {
                                jSONObject2 = null;
                            }
                            if (jSONObject2 == null) {
                                remoteImageViewArr[i3].load(jSONObject2.getString(AEDetailRichTextBannerItem.TYPE_ICON));
                                TextView textView7 = textViewArr[i3];
                                string3 = jSONObject2.getString("content");
                                if (string3 == null) {
                                    string3 = InitSecurityBridge.BLANK_STRING;
                                }
                                textView7.setText(string3);
                                TextView textView8 = textViewArr2[i3];
                                string4 = jSONObject2.getString("subContent");
                                if (string4 == null) {
                                    string4 = InitSecurityBridge.BLANK_STRING;
                                }
                                textView8.setText(string4);
                            }
                            i3 = i4;
                        }
                    }
                } else {
                    linearLayout3.setVisibility(8);
                }
            } else {
                iSurgeon4.surgeon$dispatch("-1596351056", new Object[]{titleHolder, nVar2});
            }
            iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-1767865857")) {
                iSurgeon5.surgeon$dispatch("-1767865857", new Object[]{titleHolder, nVar2});
            } else {
                z = titleHolder.v;
                mainPicBlurTool = titleHolder.u;
                if (!z) {
                    View view9 = ((RecyclerView.ViewHolder) titleHolder).itemView;
                    kotlin.jvm.internal.i.e(view9, "itemView");
                    xVarA = ViewTreeLifecycleOwner.a(view9);
                    if (xVarA != null) {
                        lifecycle.a(mainPicBlurTool);
                        titleHolder.v = true;
                    }
                }
                JSONObject jSONObjectW3 = nVar2.W0();
                BrandStoryView brandStoryView4 = titleHolder.t;
                brandStoryView4.bind(jSONObjectW3, mainPicBlurTool);
                brandStoryView4.setDetailTracker(aVar3);
                brandStoryView4.setOnImageClick(new kv1.q<ImageView, List<? extends String>, Integer, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.description.DescriptionTitleProvider$TitleHolder$bindBrandStory$2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(3);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj8, Object obj9, Object obj10) {
                        invoke((ImageView) obj8, (List<String>) obj9, ((Number) obj10).intValue());
                        return kotlin.l.a;
                    }

                    public final void invoke(@NotNull ImageView imageView, @NotNull List<String> list3, int i15) {
                        ISurgeon iSurgeon12 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon12, "-1516091285")) {
                            iSurgeon12.surgeon$dispatch("-1516091285", new Object[]{this, imageView, list3, Integer.valueOf(i15)});
                            return;
                        }
                        kotlin.jvm.internal.i.f(imageView, "imageView");
                        kotlin.jvm.internal.i.f(list3, "imageUrls");
                        j50.a aVar5 = this.this$0.e;
                        if (aVar5 != null) {
                            j50.a.f(aVar5, "DetailtapDetailItemImage", "0", null, null, 28);
                        }
                        j50.a aVar6 = this.this$0.e;
                        if (aVar6 != null) {
                            j50.a.f(aVar6, "BDG_Description_Click", "description", "0", com.alibaba.global.payment.cards.d.a("spm-cnt", "a1z65.detail.description.0"), 16);
                        }
                        DescriptionTitleProvider.TitleHolder.c0(this.this$0, imageView, list3, i15);
                    }
                });
                brandStoryView4.setOnVideoClick(new kv1.p<String, String, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.description.DescriptionTitleProvider$TitleHolder$bindBrandStory$3
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj8, Object obj9) {
                        invoke((String) obj8, (String) obj9);
                        return kotlin.l.a;
                    }

                    public final void invoke(@NotNull String str7, @Nullable String str8) {
                        ISurgeon iSurgeon12 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon12, "103597472")) {
                            iSurgeon12.surgeon$dispatch("103597472", new Object[]{this, str7, str8});
                            return;
                        }
                        kotlin.jvm.internal.i.f(str7, "coverUrl");
                        if (str8 != null) {
                            androidx.recyclerview.widget.a.c(((RecyclerView.ViewHolder) this.this$0).itemView, android.taobao.windvane.extra.uc.m.a("aecmd://video/videoviewer?videoUrl=", str8, "&coverUrl=", str7, "&source=detail"));
                        }
                    }
                });
            }
            appCompatTextView2 = titleHolder.y;
            appCompatTextView3 = titleHolder.x;
            iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-1852372913")) {
                iSurgeon6.surgeon$dispatch("-1852372913", new Object[]{titleHolder, nVar2});
            } else {
                jSONObjectD1 = nVar2.d1();
                linearLayout4 = titleHolder.w;
                if (jSONObjectD1 == null) {
                    linearLayout4.setVisibility(8);
                } else {
                    linearLayout4.setVisibility(0);
                    HtmlSpannable htmlSpannable4 = HtmlSpannable.a;
                    appCompatTextView3.setText(htmlSpannable4.d(appCompatTextView3, jSONObjectD1.getString("title")));
                    appCompatTextView2.setText(htmlSpannable4.d(appCompatTextView2, jSONObjectD1.getString("content")));
                    obj5 = Result.constructor-impl(kotlin.l.a);
                    if (Result.exceptionOrNull-impl(obj5) != null) {
                        string5 = jSONObjectD1.getString("title");
                        if (string5 == null) {
                            string5 = InitSecurityBridge.BLANK_STRING;
                        }
                        appCompatTextView3.setText(string5);
                        string6 = jSONObjectD1.getString("content");
                        if (string6 != null) {
                            str3 = string6;
                        }
                        appCompatTextView2.setText(str3);
                    }
                }
            }
            iSurgeon7 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon7, "-635929050")) {
                iSurgeon7.surgeon$dispatch("-635929050", new Object[]{titleHolder, nVar2});
                return;
            }
            int iIntValue4 = 2;
            jSONObjectE1 = nVar2.e1();
            linearLayout5 = titleHolder.z;
            linearLayout5.removeAllViews();
            linearLayout5.setOnClickListener(null);
            linearLayout6 = titleHolder.A;
            linearLayout6.setOnClickListener(null);
            if (jSONObjectE1 == null) {
                linearLayout5.setVisibility(8);
                linearLayout6.setVisibility(8);
            } else {
                jSONArray4 = jSONObjectE1.getJSONArray("sellingPointList");
                if (jSONArray4 != null) {
                }
                linearLayout5.setVisibility(8);
                linearLayout6.setVisibility(8);
            }
        }

        @Override // com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder
        public final void W(dt.a aVar) {
            jt.b bVar = (jt.b) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-582372631")) {
                iSurgeon.surgeon$dispatch("-582372631", new Object[]{this, bVar});
                return;
            }
            super.W(bVar);
            j50.a aVar2 = this.e;
            if (aVar2 != null) {
                aVar2.c();
            }
        }
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-856819916")) {
                return (String) iSurgeon.surgeon$dispatch("-856819916", new Object[]{this});
            }
            return null;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1989291550")) {
                return (String) iSurgeon.surgeon$dispatch("1989291550", new Object[]{this});
            }
            return null;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-247979362")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-247979362", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (!(obj instanceof a)) {
                    return false;
                }
                ((a) obj).getClass();
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "652808789")) {
                return ((Integer) iSurgeon.surgeon$dispatch("652808789", new Object[]{this})).intValue();
            }
            return 0;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2014250575") ? (String) iSurgeon.surgeon$dispatch("2014250575", new Object[]{this}) : "PropsValue(name=null, value=null)";
        }
    }

    public DescriptionTitleProvider(@Nullable j50.a aVar) {
        this.a = aVar;
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1635906938")) {
            return (TitleHolder) iSurgeon.surgeon$dispatch("1635906938", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131558681, viewGroup, viewGroup, "parent", false);
        kotlin.jvm.internal.i.e(viewB, "view");
        return new TitleHolder(viewB, this.a);
    }
}
