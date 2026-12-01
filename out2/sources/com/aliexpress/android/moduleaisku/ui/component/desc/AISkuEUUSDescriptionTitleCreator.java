package com.aliexpress.android.moduleaisku.ui.component.desc;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.e0;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.aeui.iconfont.AEIconFontView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxyProductDetail;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxyProductUltronDetail;
import com.aliexpress.android.moduleaisku.ui.AISkuNativeViewHolder;
import com.aliexpress.android.moduleaisku.ui.component.desc.AISkuEUUSDescriptionTitleCreator;
import com.aliexpress.android.moduleaisku.ui.w0;
import com.aliexpress.android.moduleaisku.util.w;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.htmlspannable.HtmlSpannable;
import com.aliexpress.module.cart.biz.components.beans.Content;
import com.aliexpress.module.cart.widget.TagView;
import com.aliexpress.service.nav.Nav;
import com.lazada.msg.ui.mtop.pojo.Action;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.g;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u70.k;
import we.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AISkuEUUSDescriptionTitleCreator extends st.a<k> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final w a;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/component/desc/AISkuEUUSDescriptionTitleCreator$AISkuAncEUUSItemDescriptionViewHolder;", "Lcom/aliexpress/android/moduleaisku/ui/AISkuNativeViewHolder;", "Lu70/k;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class AISkuAncEUUSItemDescriptionViewHolder extends AISkuNativeViewHolder<k> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final AEIconFontView b;

        @NotNull
        public final LinearLayout c;

        @NotNull
        public final AppCompatTextView d;

        @NotNull
        public final LinearLayout e;

        @NotNull
        public final AppCompatTextView f;

        @NotNull
        public final AppCompatTextView g;

        @NotNull
        public final LinearLayout h;

        @NotNull
        public final LinearLayout i;

        @NotNull
        public final LinearLayout j;

        @NotNull
        public final AppCompatTextView k;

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
        public final View q;

        public static final class a implements h<Drawable> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ View a;
            public final /* synthetic */ RemoteImageView b;

            public a(View view, RemoteImageView remoteImageView) {
                this.a = view;
                this.b = remoteImageView;
            }

            public final boolean a(ImageView imageView, Object obj) {
                Drawable drawable = (Drawable) obj;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1337079470")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("1337079470", new Object[]{this, imageView, drawable})).booleanValue();
                }
                float intrinsicHeight = drawable.getIntrinsicHeight();
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int iA = com.aliexpress.service.utils.a.a(this.a.getContext(), 15.0f);
                RemoteImageView remoteImageView = this.b;
                ViewGroup.LayoutParams layoutParams = remoteImageView != null ? remoteImageView.getLayoutParams() : null;
                if (layoutParams != null) {
                    layoutParams.height = iA;
                }
                ViewGroup.LayoutParams layoutParams2 = remoteImageView != null ? remoteImageView.getLayoutParams() : null;
                if (layoutParams2 != null) {
                    layoutParams2.width = (int) ((intrinsicWidth / intrinsicHeight) * iA);
                }
                if (remoteImageView != null) {
                    remoteImageView.setImageDrawable(drawable);
                }
                return true;
            }

            public final boolean b(@Nullable ImageView imageView) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "518488804")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("518488804", new Object[]{this, imageView})).booleanValue();
                }
                return false;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AISkuAncEUUSItemDescriptionViewHolder(@NotNull View view, @NotNull w wVar) {
            super(view, wVar);
            i.f(wVar, "skuTracker");
            AEIconFontView aEIconFontViewFindViewById = view.findViewById(2131364438);
            i.e(aEIconFontViewFindViewById, "itemView.findViewById(R.id.iv_title_arrow)");
            this.b = aEIconFontViewFindViewById;
            View viewFindViewById = view.findViewById(2131364865);
            i.e(viewFindViewById, "itemView.findViewById(R.id.ll_spec_area)");
            this.c = (LinearLayout) viewFindViewById;
            AppCompatTextView appCompatTextViewFindViewById = view.findViewById(2131366480);
            i.e(appCompatTextViewFindViewById, "itemView.findViewById(R.id.specification_title)");
            this.d = appCompatTextViewFindViewById;
            View viewFindViewById2 = view.findViewById(2131366479);
            i.e(viewFindViewById2, "itemView.findViewById(R.…ation_outprops_container)");
            this.e = (LinearLayout) viewFindViewById2;
            AppCompatTextView appCompatTextViewFindViewById2 = view.findViewById(2131367506);
            i.e(appCompatTextViewFindViewById2, "itemView.findViewById(R.…tv_item_desc_title_label)");
            this.f = appCompatTextViewFindViewById2;
            AppCompatTextView appCompatTextViewFindViewById3 = view.findViewById(2131367833);
            i.e(appCompatTextViewFindViewById3, "itemView.findViewById(R.id.tv_report)");
            this.g = appCompatTextViewFindViewById3;
            View viewFindViewById3 = view.findViewById(2131364849);
            i.e(viewFindViewById3, "itemView.findViewById(R.id.ll_size_chart_area)");
            this.h = (LinearLayout) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(2131364826);
            i.e(viewFindViewById4, "itemView.findViewById(R.id.ll_sell_points)");
            this.i = (LinearLayout) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(2131364900);
            i.e(viewFindViewById5, "itemView.findViewById(R.id.ll_view_more)");
            this.j = (LinearLayout) viewFindViewById5;
            AppCompatTextView appCompatTextViewFindViewById4 = view.findViewById(2131368132);
            i.e(appCompatTextViewFindViewById4, "itemView.findViewById(R.id.tv_view_more_text)");
            this.k = appCompatTextViewFindViewById4;
            View viewFindViewById6 = view.findViewById(2131364835);
            i.e(viewFindViewById6, "itemView.findViewById(R.id.ll_sheet_container)");
            this.l = (LinearLayout) viewFindViewById6;
            AppCompatTextView appCompatTextViewFindViewById5 = view.findViewById(2131367909);
            i.e(appCompatTextViewFindViewById5, "itemView.findViewById(R.id.tv_sheet_title)");
            this.m = appCompatTextViewFindViewById5;
            View viewFindViewById7 = view.findViewById(2131364836);
            i.e(viewFindViewById7, "itemView.findViewById(R.….ll_sheet_item_container)");
            this.n = (LinearLayout) viewFindViewById7;
            View viewFindViewById8 = view.findViewById(2131364609);
            i.e(viewFindViewById8, "itemView.findViewById(R.….ll_brand_card_container)");
            this.o = (LinearLayout) viewFindViewById8;
            AppCompatTextView appCompatTextViewFindViewById6 = view.findViewById(2131367108);
            i.e(appCompatTextViewFindViewById6, "itemView.findViewById(R.…and_card_container_title)");
            this.p = appCompatTextViewFindViewById6;
            View viewFindViewById9 = view.findViewById(2131363064);
            i.e(viewFindViewById9, "itemView.findViewById(R.id.desc_brand_card)");
            this.q = viewFindViewById9;
        }

        public static void T(AISkuAncEUUSItemDescriptionViewHolder aISkuAncEUUSItemDescriptionViewHolder, String str, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1964609938")) {
                iSurgeon.surgeon$dispatch("-1964609938", new Object[]{aISkuAncEUUSItemDescriptionViewHolder, str, view});
                return;
            }
            i.f(aISkuAncEUUSItemDescriptionViewHolder, "this$0");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1232221007")) {
                iSurgeon2.surgeon$dispatch("1232221007", new Object[]{aISkuAncEUUSItemDescriptionViewHolder, str});
            } else if (str != null) {
                androidx.recyclerview.widget.a.c(((RecyclerView.ViewHolder) aISkuAncEUUSItemDescriptionViewHolder).itemView, str);
            }
        }

        public static void U(AISkuAncEUUSItemDescriptionViewHolder aISkuAncEUUSItemDescriptionViewHolder, k kVar, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2003609825")) {
                iSurgeon.surgeon$dispatch("-2003609825", new Object[]{aISkuAncEUUSItemDescriptionViewHolder, kVar, view});
                return;
            }
            i.f(aISkuAncEUUSItemDescriptionViewHolder, "this$0");
            Context context = ((RecyclerView.ViewHolder) aISkuAncEUUSItemDescriptionViewHolder).itemView.getContext();
            i.e(context, "itemView.context");
            aISkuAncEUUSItemDescriptionViewHolder.c0(kVar, context);
        }

        public static void V(AISkuAncEUUSItemDescriptionViewHolder aISkuAncEUUSItemDescriptionViewHolder, k kVar, View view) {
            Object obj;
            boolean z;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2014311193")) {
                iSurgeon.surgeon$dispatch("-2014311193", new Object[]{aISkuAncEUUSItemDescriptionViewHolder, kVar, view});
                return;
            }
            i.f(aISkuAncEUUSItemDescriptionViewHolder, "this$0");
            i.f(kVar, "$vm");
            boolean zZ0 = kVar.Z0();
            String strW0 = kVar.W0();
            String strO0 = kVar.O0();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1141518048")) {
                iSurgeon2.surgeon$dispatch("1141518048", new Object[]{aISkuAncEUUSItemDescriptionViewHolder, Boolean.valueOf(zZ0), strW0, strO0, kVar});
                return;
            }
            try {
                if (zZ0) {
                    if (TextUtils.isEmpty(strW0)) {
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("propGroups", strW0);
                    bundle.putBoolean("isGalaxy", true);
                    bundle.putBoolean("showSpec", true);
                    z = Nav.d(((RecyclerView.ViewHolder) aISkuAncEUUSItemDescriptionViewHolder).itemView.getContext()).C(bundle).z("https://m.aliexpress.com/app/tips_overlay.htm");
                } else {
                    if (TextUtils.isEmpty(strO0)) {
                        return;
                    }
                    Bundle bundle2 = new Bundle();
                    Context context = ((RecyclerView.ViewHolder) aISkuAncEUUSItemDescriptionViewHolder).itemView.getContext();
                    bundle2.putString("title", context != null ? context.getString(2131887569) : null);
                    bundle2.putString("props", strO0);
                    bundle2.putBoolean("isGalaxy", true);
                    z = Nav.d(((RecyclerView.ViewHolder) aISkuAncEUUSItemDescriptionViewHolder).itemView.getContext()).C(bundle2).z("https://m.aliexpress.com/app/tips_overlay.htm");
                }
                obj = Result.constructor-impl(Boolean.valueOf(z));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("itemId", kVar.U0());
                linkedHashMap.put("errMsg", th2.toString());
                ke.i.t("Page_Detail", "goToItemSpecError", linkedHashMap);
            }
        }

        public static void W(Ref.ObjectRef objectRef, k kVar, AISkuAncEUUSItemDescriptionViewHolder aISkuAncEUUSItemDescriptionViewHolder, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1525718651")) {
                iSurgeon.surgeon$dispatch("-1525718651", new Object[]{objectRef, kVar, aISkuAncEUUSItemDescriptionViewHolder, view});
                return;
            }
            i.f(kVar, "$vm");
            i.f(aISkuAncEUUSItemDescriptionViewHolder, "this$0");
            Bundle bundle = new Bundle();
            bundle.putString(DialogData.ActionBtn.ACTION_URL, (String) objectRef.element);
            bundle.putString("productId", kVar.U0());
            w wVarS = aISkuAncEUUSItemDescriptionViewHolder.S();
            if (wVarS != null) {
                w.c(wVarS, "SizeChart_Info_Clk", null, null, null, SecExceptionCode.SEC_ERROR_INIT_TARGET_FILE_ERROR);
            }
            Nav.d(((RecyclerView.ViewHolder) aISkuAncEUUSItemDescriptionViewHolder).itemView.getContext()).C(bundle).z("https://m.aliexpress.com/app/web_view.htm");
        }

        public static void X(AISkuAncEUUSItemDescriptionViewHolder aISkuAncEUUSItemDescriptionViewHolder, JSONObject jSONObject, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2123716140")) {
                iSurgeon.surgeon$dispatch("2123716140", new Object[]{aISkuAncEUUSItemDescriptionViewHolder, jSONObject, view});
                return;
            }
            i.f(aISkuAncEUUSItemDescriptionViewHolder, "this$0");
            w wVarS = aISkuAncEUUSItemDescriptionViewHolder.S();
            if (wVarS != null) {
                w.c(wVarS, "BDG_Product_Sheet_Click", "certification", "energy", null, 120);
            }
            if (!i.a(jSONObject.getString("popType"), "popHalfH5")) {
                String string = jSONObject.getString(DialogData.ActionBtn.ACTION_URL);
                if (string != null) {
                    androidx.recyclerview.widget.a.c(((RecyclerView.ViewHolder) aISkuAncEUUSItemDescriptionViewHolder).itemView, string);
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
                i.e(d, "data.getDouble(\"maxHeight\")");
                bundle.putDouble("heightFactor", d.doubleValue());
                Result.constructor-impl(Boolean.valueOf(Nav.d(((RecyclerView.ViewHolder) aISkuAncEUUSItemDescriptionViewHolder).itemView.getContext()).C(bundle).z("https://m.aliexpress.com/app/tips_overlay.htm")));
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }

        public static void Y(AISkuAncEUUSItemDescriptionViewHolder aISkuAncEUUSItemDescriptionViewHolder, k kVar, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1885973056")) {
                iSurgeon.surgeon$dispatch("-1885973056", new Object[]{aISkuAncEUUSItemDescriptionViewHolder, kVar, view});
                return;
            }
            i.f(aISkuAncEUUSItemDescriptionViewHolder, "this$0");
            Context context = ((RecyclerView.ViewHolder) aISkuAncEUUSItemDescriptionViewHolder).itemView.getContext();
            i.e(context, "itemView.context");
            aISkuAncEUUSItemDescriptionViewHolder.c0(kVar, context);
        }

        public final CharSequence Z(Context context, List<GalaxyProductUltronDetail.PropGroups.PropsValue> list) {
            int i = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1071822623")) {
                return (CharSequence) iSurgeon.surgeon$dispatch("1071822623", new Object[]{this, context, list});
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    r.l();
                    throw null;
                }
                GalaxyProductUltronDetail.PropGroups.PropsValue propsValue = (GalaxyProductUltronDetail.PropGroups.PropsValue) obj;
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) propsValue.getName());
                int length2 = spannableStringBuilder.length();
                spannableStringBuilder.setSpan(new b(context, propsValue), length, length2, 33);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(context.getResources().getColor(2131099793)), length, length2, 33);
                if (i != list.size() - 1) {
                    spannableStringBuilder.append((CharSequence) "\n");
                }
                i = i2;
            }
            return spannableStringBuilder;
        }

        public final void a0(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-624975120")) {
                iSurgeon.surgeon$dispatch("-624975120", new Object[]{this, Boolean.valueOf(z)});
                return;
            }
            w wVarS = S();
            if (wVarS != null) {
                w.a(wVarS, "Detail_Description_Exposure", null, null, null, false, 62);
            }
        }

        /* JADX WARN: Code duplicated, block: B:102:0x023e  */
        /* JADX WARN: Code duplicated, block: B:104:0x0241  */
        /* JADX WARN: Code duplicated, block: B:106:0x0249  */
        /* JADX WARN: Code duplicated, block: B:107:0x0251  */
        /* JADX WARN: Code duplicated, block: B:116:0x0272  */
        /* JADX WARN: Code duplicated, block: B:126:0x0290 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:128:0x0293  */
        /* JADX WARN: Code duplicated, block: B:131:0x029e A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:133:0x02a1  */
        /* JADX WARN: Code duplicated, block: B:135:0x02a7  */
        /* JADX WARN: Code duplicated, block: B:136:0x02b2 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:138:0x02b5  */
        /* JADX WARN: Code duplicated, block: B:141:0x02c0  */
        /* JADX WARN: Code duplicated, block: B:146:0x02e3  */
        /* JADX WARN: Code duplicated, block: B:148:0x02e6  */
        /* JADX WARN: Code duplicated, block: B:151:0x02f6  */
        /* JADX WARN: Code duplicated, block: B:153:0x0300  */
        /* JADX WARN: Code duplicated, block: B:163:0x0350  */
        /* JADX WARN: Code duplicated, block: B:165:0x0365  */
        /* JADX WARN: Code duplicated, block: B:167:0x037c  */
        /* JADX WARN: Code duplicated, block: B:170:0x038f  */
        /* JADX WARN: Code duplicated, block: B:172:0x03b2  */
        /* JADX WARN: Code duplicated, block: B:175:0x03bd  */
        /* JADX WARN: Code duplicated, block: B:177:0x03c7  */
        /* JADX WARN: Code duplicated, block: B:179:0x03cb  */
        /* JADX WARN: Code duplicated, block: B:186:0x0434  */
        /* JADX WARN: Code duplicated, block: B:187:0x043a  */
        /* JADX WARN: Code duplicated, block: B:195:0x0466  */
        /* JADX WARN: Code duplicated, block: B:196:0x0479  */
        /* JADX WARN: Code duplicated, block: B:199:0x0486  */
        /* JADX WARN: Code duplicated, block: B:202:0x04f6  */
        /* JADX WARN: Code duplicated, block: B:206:0x050f  */
        /* JADX WARN: Code duplicated, block: B:208:0x051a  */
        /* JADX WARN: Code duplicated, block: B:210:0x0524  */
        /* JADX WARN: Code duplicated, block: B:212:0x0527  */
        /* JADX WARN: Code duplicated, block: B:215:0x052c A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:216:0x052e  */
        /* JADX WARN: Code duplicated, block: B:219:0x053d  */
        /* JADX WARN: Code duplicated, block: B:222:0x054a  */
        /* JADX WARN: Code duplicated, block: B:223:0x0554  */
        /* JADX WARN: Code duplicated, block: B:225:0x0557  */
        /* JADX WARN: Code duplicated, block: B:228:0x0566  */
        /* JADX WARN: Code duplicated, block: B:231:0x0573  */
        /* JADX WARN: Code duplicated, block: B:232:0x057d  */
        /* JADX WARN: Code duplicated, block: B:234:0x0580  */
        /* JADX WARN: Code duplicated, block: B:237:0x058f  */
        /* JADX WARN: Code duplicated, block: B:240:0x059c  */
        /* JADX WARN: Code duplicated, block: B:241:0x05a6  */
        /* JADX WARN: Code duplicated, block: B:243:0x05b0  */
        /* JADX WARN: Code duplicated, block: B:270:0x0342 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:276:0x0458 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:278:0x0453 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:284:0x05a9 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:285:0x05a9 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:286:0x05a9 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:287:0x05a9 A[SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v102 */
        /* JADX WARN: Type inference failed for: r0v103, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r0v11 */
        /* JADX WARN: Type inference failed for: r0v119 */
        /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.CharSequence] */
        /* JADX WARN: Type inference failed for: r0v120 */
        /* JADX WARN: Type inference failed for: r0v121 */
        /* JADX WARN: Type inference failed for: r0v15 */
        /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object, java.lang.String] */
        /* JADX WARN: Type inference failed for: r17v9, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r4v1, types: [android.view.View, android.widget.TextView, androidx.appcompat.widget.AppCompatTextView] */
        /* JADX WARN: Type inference failed for: r4v39 */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.aliexpress.android.moduleaisku.ui.AISkuNativeViewHolder
        /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
        public final void onBind(@Nullable final k kVar) {
            ViewGroup viewGroup;
            String title;
            boolean zIsEmpty;
            ?? r4;
            Context context;
            ?? string;
            AISkuPanelViewModel aISkuPanelViewModelN0;
            final ?? r0;
            Object obj;
            LinearLayout linearLayout;
            JSONObject jSONObjectV0;
            LinearLayout linearLayout2;
            JSONObject jSONObjectP0;
            LinearLayout linearLayout3;
            JSONObject jSONObjectP1;
            TextView textView;
            RemoteImageView remoteImageViewFindViewById;
            TextView textView2;
            TextView textView3;
            RemoteImageView remoteImageViewFindViewById2;
            TextView textView4;
            TextView textView5;
            RemoteImageView remoteImageViewFindViewById3;
            TextView textView6;
            TextView textView7;
            Iterator it;
            int i;
            Object next;
            Iterator it2;
            LinearLayout linearLayout4;
            JSONArray jSONArray;
            w wVarS;
            int i2;
            int i3;
            View viewInflate;
            RemoteImageView remoteImageViewFindViewById4;
            View viewFindViewById;
            String string2;
            JSONArray jSONArray2;
            String string3;
            int iIntValue;
            LinearLayout linearLayout5;
            int i4;
            int size;
            LinearLayout linearLayout6;
            String string4;
            int i5;
            Integer numH;
            e0<JSONObject> e0VarO2;
            JSONObject jSONObject;
            String string5;
            AppCompatTextView appCompatTextView;
            Object obj2;
            Object obj3;
            ?? r1;
            String str;
            boolean z = false;
            LinearLayout linearLayout7 = this.e;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "222893025")) {
                iSurgeon.surgeon$dispatch("222893025", new Object[]{this, kVar});
                return;
            }
            if (kVar != null) {
                boolean zP = com.aliexpress.service.utils.a.p(((RecyclerView.ViewHolder) this).itemView.getContext());
                AEIconFontView aEIconFontView = this.b;
                if (zP) {
                    aEIconFontView.setRotation(180.0f);
                } else {
                    aEIconFontView.setRotation(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                }
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                if (kVar.a1() != null) {
                    ArrayList<GalaxyProductDetail.GalaxySkuProperty> arrayListA1 = kVar.a1();
                    i.c(arrayListA1);
                    Iterator<GalaxyProductDetail.GalaxySkuProperty> it3 = arrayListA1.iterator();
                    while (it3.hasNext()) {
                        GalaxyProductDetail.GalaxySizeInfo galaxySizeInfo = it3.next().sizeInfo;
                        if (galaxySizeInfo != null && galaxySizeInfo.hasSizeInfo && (str = galaxySizeInfo.url) != null && str.length() > 0) {
                            objectRef.element = galaxySizeInfo.url;
                            break;
                        }
                    }
                }
                JSONArray jSONArrayS0 = kVar.S0();
                ViewGroup viewGroup2 = null;
                LinearLayout linearLayout8 = this.c;
                if (jSONArrayS0 == null || kVar.S0().size() <= 0) {
                    viewGroup = null;
                    linearLayout8.setVisibility(8);
                } else {
                    try {
                        linearLayout8.setVisibility(0);
                        linearLayout8.setOnClickListener(new w0(this, kVar, 1));
                        AppCompatTextView appCompatTextView2 = this.d;
                        Context context2 = ((RecyclerView.ViewHolder) this).itemView.getContext();
                        appCompatTextView2.setText(context2 != null ? context2.getString(2131887569) : null);
                        linearLayout7.removeAllViews();
                        int i6 = 0;
                        for (Object obj4 : kVar.S0()) {
                            int i7 = i6 + 1;
                            if (i6 < 0) {
                                ?? r17 = viewGroup2;
                                r.l();
                                throw r17;
                            }
                            if (obj4 instanceof JSONObject) {
                                View viewInflate2 = LayoutInflater.from(((RecyclerView.ViewHolder) this).itemView.getContext()).inflate(2131558747, viewGroup2, z);
                                viewGroup = viewGroup2;
                                try {
                                    AppCompatTextView appCompatTextViewFindViewById = viewInflate2.findViewById(2131367068);
                                    AppCompatTextView appCompatTextViewFindViewById2 = viewInflate2.findViewById(2131367069);
                                    View viewFindViewById2 = viewInflate2.findViewById(2131368349);
                                    try {
                                        appCompatTextViewFindViewById.setText(HtmlSpannable.a.d(appCompatTextViewFindViewById, ((JSONObject) obj4).getString("name")));
                                        obj2 = Result.constructor-impl(l.a);
                                    } catch (Throwable th) {
                                        obj2 = Result.constructor-impl(g.a(th));
                                    }
                                    if (Result.exceptionOrNull-impl(obj2) != null) {
                                        appCompatTextViewFindViewById.setText(((JSONObject) obj4).getString("name"));
                                        l lVar = l.a;
                                    }
                                    String string6 = ((JSONObject) obj4).getString("attrValues");
                                    if (string6 == null || string6.length() <= 0) {
                                        try {
                                            appCompatTextViewFindViewById2.setText(HtmlSpannable.a.d(appCompatTextViewFindViewById2, ((JSONObject) obj4).getString("value")));
                                            obj3 = Result.constructor-impl(l.a);
                                        } catch (Throwable th2) {
                                            obj3 = Result.constructor-impl(g.a(th2));
                                        }
                                        if (Result.exceptionOrNull-impl(obj3) != null) {
                                            appCompatTextViewFindViewById2.setText(((JSONObject) obj4).getString("value"));
                                            l lVar2 = l.a;
                                        }
                                    } else {
                                        try {
                                            r1 = (List) JSON.parseObject(((JSONObject) obj4).getString("attrValues"), new TypeReference<List<? extends GalaxyProductUltronDetail.PropGroups.PropsValue>>() { // from class: com.aliexpress.android.moduleaisku.ui.component.desc.AISkuEUUSDescriptionTitleCreator$AISkuAncEUUSItemDescriptionViewHolder$onBind$1$1$2$attrValues$1
                                            }, new Feature[0]);
                                        } catch (Exception unused) {
                                            r1 = viewGroup;
                                        }
                                        if (r1 != 0 && (!((Collection) r1).isEmpty())) {
                                            appCompatTextViewFindViewById2.setMovementMethod(LinkMovementMethod.getInstance());
                                            appCompatTextViewFindViewById2.setHighlightColor(0);
                                            Context context3 = ((RecyclerView.ViewHolder) this).itemView.getContext();
                                            i.e(context3, "itemView.context");
                                            appCompatTextViewFindViewById2.setText(Z(context3, r1));
                                        }
                                    }
                                    if (i6 == kVar.S0().size() - 1) {
                                        viewFindViewById2.setVisibility(0);
                                    } else {
                                        viewFindViewById2.setVisibility(4);
                                    }
                                    linearLayout7.addView(viewInflate2);
                                } catch (Throwable th3) {
                                    th = th3;
                                    Result.constructor-impl(g.a(th));
                                    title = kVar.getTitle();
                                    if (title != null) {
                                        appCompatTextView.setText(kVar.getTitle());
                                    }
                                    String strX0 = kVar.X0();
                                    zIsEmpty = TextUtils.isEmpty(strX0);
                                    r4 = this.g;
                                    if (!zIsEmpty) {
                                        if (r4 != 0) {
                                            context = ((RecyclerView.ViewHolder) this).itemView.getContext();
                                            if (context != null) {
                                                string = context.getString(2131890557);
                                            } else {
                                                string = viewGroup;
                                            }
                                            r4.setText(string);
                                        }
                                    } else if (r4 != 0) {
                                        context = ((RecyclerView.ViewHolder) this).itemView.getContext();
                                        if (context != null) {
                                            string = context.getString(2131890557);
                                        } else {
                                            string = viewGroup;
                                        }
                                        r4.setText(string);
                                    }
                                    aISkuPanelViewModelN0 = kVar.N0();
                                    if (aISkuPanelViewModelN0 != null) {
                                        r0 = viewGroup;
                                    } else {
                                        r0 = viewGroup;
                                    }
                                    if (r0 == 0) {
                                        if (r4 != 0) {
                                            r4.setVisibility(8);
                                        }
                                    } else if (r4 != 0) {
                                        r4.setVisibility(8);
                                    }
                                    obj = objectRef.element;
                                    linearLayout = this.h;
                                    if (obj != null) {
                                        if (linearLayout != null) {
                                            linearLayout.setVisibility(0);
                                        }
                                        if (linearLayout != null) {
                                            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: l70.d
                                                @Override // android.view.View.OnClickListener
                                                public final void onClick(View view) {
                                                    AISkuEUUSDescriptionTitleCreator.AISkuAncEUUSItemDescriptionViewHolder.W(objectRef, kVar, this, view);
                                                }
                                            });
                                            l lVar3 = l.a;
                                        }
                                    } else if (linearLayout != null) {
                                        linearLayout.setVisibility(8);
                                    }
                                    if (kVar.Y0() != null) {
                                        jSONArray2 = kVar.Y0().getJSONArray("sellingPointList");
                                        string3 = kVar.Y0().getString("limitCnt");
                                        if (string3 != null) {
                                            iIntValue = 2;
                                        } else {
                                            iIntValue = 2;
                                        }
                                        if (jSONArray2 != null) {
                                            linearLayout5 = this.i;
                                            linearLayout5.removeAllViews();
                                            i4 = 0;
                                            while (r5.hasNext()) {
                                                i5 = i4 + 1;
                                                if (i4 >= 0) {
                                                    r.l();
                                                    throw null;
                                                }
                                                if (i4 >= iIntValue) {
                                                }
                                                i4 = i5;
                                                viewGroup = null;
                                            }
                                            size = jSONArray2.size();
                                            linearLayout6 = this.j;
                                            if (size > iIntValue) {
                                                string4 = kVar.Y0().getString("viewMoreText");
                                                final int i8 = 0;
                                                linearLayout6.setVisibility(0);
                                                if (!TextUtils.isEmpty(string4)) {
                                                    this.k.setText(string4);
                                                }
                                                linearLayout5.setOnClickListener(new com.aliexpress.module.home.v4.viewholder.k(this, kVar, 1));
                                                linearLayout6.setOnClickListener(new View.OnClickListener() { // from class: l70.e
                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view) {
                                                        switch (i8) {
                                                            case 0:
                                                                AISkuEUUSDescriptionTitleCreator.AISkuAncEUUSItemDescriptionViewHolder.U((AISkuEUUSDescriptionTitleCreator.AISkuAncEUUSItemDescriptionViewHolder) this, (k) kVar, view);
                                                                break;
                                                            default:
                                                                ol0.g.a((TagView) this, (Content) kVar, view);
                                                                break;
                                                        }
                                                    }
                                                });
                                            } else {
                                                linearLayout6.setVisibility(8);
                                            }
                                        }
                                    }
                                    jSONObjectV0 = kVar.V0();
                                    linearLayout2 = this.l;
                                    if (jSONObjectV0 != null) {
                                        linearLayout2.setVisibility(0);
                                        this.m.setText(kVar.V0().getString("title"));
                                        linearLayout4 = this.n;
                                        linearLayout4.removeAllViews();
                                        jSONArray = kVar.V0().getJSONArray("items");
                                        if (jSONArray != null) {
                                            i2 = 0;
                                            for (Object obj5 : jSONArray) {
                                                i3 = i2 + 1;
                                                if (i2 >= 0) {
                                                    r.l();
                                                    throw null;
                                                }
                                                if (obj5 instanceof JSONObject) {
                                                    viewInflate = LayoutInflater.from(((RecyclerView.ViewHolder) this).itemView.getContext()).inflate(2131558725, (ViewGroup) null);
                                                    remoteImageViewFindViewById4 = viewInflate.findViewById(2131364263);
                                                    AppCompatTextView appCompatTextViewFindViewById3 = viewInflate.findViewById(2131368044);
                                                    viewFindViewById = viewInflate.findViewById(2131368348);
                                                    JSONObject jSONObject2 = (JSONObject) obj5;
                                                    string2 = jSONObject2.getString(AEDetailRichTextBannerItem.TYPE_ICON);
                                                    if (string2 != null) {
                                                        remoteImageViewFindViewById4.setImageLoadListener(new a(viewInflate, remoteImageViewFindViewById4));
                                                        remoteImageViewFindViewById4.load(string2);
                                                    }
                                                    appCompatTextViewFindViewById3.setText(jSONObject2.getString(AEDetailRichTextBannerItem.TYPE_TEXT));
                                                    viewInflate.setOnClickListener(new k61.a(this, (JSONObject) obj5, 1));
                                                    if (i2 == kVar.V0().getJSONArray("items").size() - 1) {
                                                        viewFindViewById.setVisibility(8);
                                                    } else {
                                                        viewFindViewById.setVisibility(0);
                                                    }
                                                    linearLayout4.addView(viewInflate, new LinearLayout.LayoutParams(-1, com.aliexpress.service.utils.a.a(((RecyclerView.ViewHolder) this).itemView.getContext(), 30.0f)));
                                                }
                                                i2 = i3;
                                            }
                                            l lVar4 = l.a;
                                        }
                                        wVarS = S();
                                        if (wVarS != null) {
                                            w.a(wVarS, "Page_Detail_BDG_Product_Sheet_Exposure", "certification", "energy", null, false, 56);
                                            l lVar5 = l.a;
                                        }
                                    } else {
                                        linearLayout2.setVisibility(8);
                                    }
                                    jSONObjectP0 = kVar.P0();
                                    linearLayout3 = this.o;
                                    if (jSONObjectP0 != null) {
                                        linearLayout3.setVisibility(0);
                                        this.p.setText(kVar.T0());
                                        jSONObjectP1 = kVar.P0();
                                        View view = this.q;
                                        textView = (TextView) view.findViewById(2131367109);
                                        remoteImageViewFindViewById = view.findViewById(2131364264);
                                        textView2 = (TextView) view.findViewById(2131368063);
                                        textView3 = (TextView) view.findViewById(2131368019);
                                        remoteImageViewFindViewById2 = view.findViewById(2131364265);
                                        textView4 = (TextView) view.findViewById(2131368064);
                                        textView5 = (TextView) view.findViewById(2131368020);
                                        remoteImageViewFindViewById3 = view.findViewById(2131364266);
                                        textView6 = (TextView) view.findViewById(2131368065);
                                        textView7 = (TextView) view.findViewById(2131368021);
                                        if (textView != null) {
                                            textView.setText(jSONObjectP1.getString("title"));
                                        }
                                        it = jSONObjectP1.getJSONArray("elements").iterator();
                                        i = 0;
                                        while (it.hasNext()) {
                                            int i9 = i + 1;
                                            next = it.next();
                                            if (next instanceof JSONObject) {
                                                it2 = it;
                                                if (i != 0) {
                                                    if (remoteImageViewFindViewById != null) {
                                                        remoteImageViewFindViewById.load(((JSONObject) next).getString(AEDetailRichTextBannerItem.TYPE_ICON));
                                                        l lVar6 = l.a;
                                                    }
                                                    if (textView2 != null) {
                                                        textView2.setText(((JSONObject) next).getString("content"));
                                                    }
                                                    if (textView3 == null) {
                                                        textView3.setText(((JSONObject) next).getString("subContent"));
                                                    }
                                                } else if (i != 1) {
                                                    if (remoteImageViewFindViewById2 != null) {
                                                        remoteImageViewFindViewById2.load(((JSONObject) next).getString(AEDetailRichTextBannerItem.TYPE_ICON));
                                                        l lVar7 = l.a;
                                                    }
                                                    if (textView4 != null) {
                                                        textView4.setText(((JSONObject) next).getString("content"));
                                                    }
                                                    if (textView5 == null) {
                                                        textView5.setText(((JSONObject) next).getString("subContent"));
                                                    }
                                                } else if (i == 2) {
                                                    if (remoteImageViewFindViewById3 != null) {
                                                        remoteImageViewFindViewById3.load(((JSONObject) next).getString(AEDetailRichTextBannerItem.TYPE_ICON));
                                                        l lVar8 = l.a;
                                                    }
                                                    if (textView6 != null) {
                                                        textView6.setText(((JSONObject) next).getString("content"));
                                                    }
                                                    if (textView7 == null) {
                                                        textView7.setText(((JSONObject) next).getString("subContent"));
                                                    }
                                                }
                                            } else {
                                                it2 = it;
                                            }
                                            it = it2;
                                            i = i9;
                                        }
                                    } else {
                                        linearLayout3.setVisibility(8);
                                    }
                                    l lVar9 = l.a;
                                }
                            } else {
                                viewGroup = viewGroup2;
                            }
                            i6 = i7;
                            viewGroup2 = viewGroup;
                            z = false;
                        }
                        viewGroup = viewGroup2;
                        Result.constructor-impl(l.a);
                    } catch (Throwable th4) {
                        th = th4;
                        viewGroup = viewGroup2;
                    }
                }
                title = kVar.getTitle();
                if (title != null && title.length() > 0 && (appCompatTextView = this.f) != null) {
                    appCompatTextView.setText(kVar.getTitle());
                }
                String strX1 = kVar.X0();
                zIsEmpty = TextUtils.isEmpty(strX1);
                r4 = this.g;
                if (!zIsEmpty && z.a.b1()) {
                    CharSequence charSequenceD = HtmlSpannable.a.d((TextView) r4, strX1);
                    i.d(charSequenceD, "null cannot be cast to non-null type android.text.SpannableStringBuilder");
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequenceD;
                    if (r4 != 0) {
                        r4.setText(spannableStringBuilder);
                    }
                } else if (r4 != 0) {
                    context = ((RecyclerView.ViewHolder) this).itemView.getContext();
                    if (context != null) {
                        string = context.getString(2131890557);
                    } else {
                        string = viewGroup;
                    }
                    r4.setText(string);
                }
                aISkuPanelViewModelN0 = kVar.N0();
                if (aISkuPanelViewModelN0 != null || (e0VarO2 = aISkuPanelViewModelN0.o2()) == null || (jSONObject = (JSONObject) e0VarO2.d()) == null) {
                    r0 = viewGroup;
                } else {
                    string5 = jSONObject.getString("complaintUrl");
                }
                if (r0 == 0 && r0.length() > 0) {
                    final int i11 = 0;
                    if (r4 != 0) {
                        r0 = string5;
                        r4.setVisibility(0);
                    }
                    if (r4 != 0) {
                        r4.setOnClickListener(new View.OnClickListener() { // from class: l70.c
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                switch (i11) {
                                    case 0:
                                        AISkuEUUSDescriptionTitleCreator.AISkuAncEUUSItemDescriptionViewHolder.T((AISkuEUUSDescriptionTitleCreator.AISkuAncEUUSItemDescriptionViewHolder) this, (String) r0, view2);
                                        break;
                                    default:
                                        ym1.a.f((ym1.a) this, (Action) r0, view2);
                                        break;
                                }
                            }
                        });
                        l lVar10 = l.a;
                    }
                } else if (r4 != 0) {
                    r4.setVisibility(8);
                }
                obj = objectRef.element;
                linearLayout = this.h;
                if (obj != null) {
                    if (linearLayout != null) {
                        linearLayout.setVisibility(0);
                    }
                    if (linearLayout != null) {
                        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: l70.d
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                AISkuEUUSDescriptionTitleCreator.AISkuAncEUUSItemDescriptionViewHolder.W(objectRef, kVar, this, view2);
                            }
                        });
                        l lVar11 = l.a;
                    }
                } else if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                if (kVar.Y0() != null) {
                    jSONArray2 = kVar.Y0().getJSONArray("sellingPointList");
                    string3 = kVar.Y0().getString("limitCnt");
                    if (string3 != null || (numH = s.h(string3)) == null) {
                        iIntValue = 2;
                    } else {
                        iIntValue = numH.intValue();
                    }
                    if (jSONArray2 != null) {
                        linearLayout5 = this.i;
                        linearLayout5.removeAllViews();
                        i4 = 0;
                        for (Object obj6 : jSONArray2) {
                            i5 = i4 + 1;
                            if (i4 >= 0) {
                                r.l();
                                throw null;
                            }
                            if (i4 >= iIntValue && obj6 != null && !TextUtils.isEmpty(obj6.toString())) {
                                View viewInflate3 = LayoutInflater.from(((RecyclerView.ViewHolder) this).itemView.getContext()).inflate(2131558742, viewGroup, false);
                                AppCompatTextView appCompatTextViewFindViewById4 = viewInflate3.findViewById(2131367882);
                                appCompatTextViewFindViewById4.setMaxLines(3);
                                appCompatTextViewFindViewById4.setEllipsize(TextUtils.TruncateAt.END);
                                appCompatTextViewFindViewById4.setText(obj6.toString());
                                linearLayout5.addView(viewInflate3);
                            }
                            i4 = i5;
                            viewGroup = null;
                        }
                        size = jSONArray2.size();
                        linearLayout6 = this.j;
                        if (size > iIntValue) {
                            string4 = kVar.Y0().getString("viewMoreText");
                            final int i12 = 0;
                            linearLayout6.setVisibility(0);
                            if (!TextUtils.isEmpty(string4)) {
                                this.k.setText(string4);
                            }
                            linearLayout5.setOnClickListener(new com.aliexpress.module.home.v4.viewholder.k(this, kVar, 1));
                            linearLayout6.setOnClickListener(new View.OnClickListener() { // from class: l70.e
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    switch (i12) {
                                        case 0:
                                            AISkuEUUSDescriptionTitleCreator.AISkuAncEUUSItemDescriptionViewHolder.U((AISkuEUUSDescriptionTitleCreator.AISkuAncEUUSItemDescriptionViewHolder) this, (k) kVar, view2);
                                            break;
                                        default:
                                            ol0.g.a((TagView) this, (Content) kVar, view2);
                                            break;
                                    }
                                }
                            });
                        } else {
                            linearLayout6.setVisibility(8);
                        }
                    }
                }
                jSONObjectV0 = kVar.V0();
                linearLayout2 = this.l;
                if (jSONObjectV0 != null) {
                    linearLayout2.setVisibility(0);
                    this.m.setText(kVar.V0().getString("title"));
                    linearLayout4 = this.n;
                    linearLayout4.removeAllViews();
                    jSONArray = kVar.V0().getJSONArray("items");
                    if (jSONArray != null) {
                        i2 = 0;
                        while (r4.hasNext()) {
                            i3 = i2 + 1;
                            if (i2 >= 0) {
                                r.l();
                                throw null;
                            }
                            if (obj5 instanceof JSONObject) {
                                viewInflate = LayoutInflater.from(((RecyclerView.ViewHolder) this).itemView.getContext()).inflate(2131558725, (ViewGroup) null);
                                remoteImageViewFindViewById4 = viewInflate.findViewById(2131364263);
                                AppCompatTextView appCompatTextViewFindViewById5 = viewInflate.findViewById(2131368044);
                                viewFindViewById = viewInflate.findViewById(2131368348);
                                JSONObject jSONObject3 = (JSONObject) obj5;
                                string2 = jSONObject3.getString(AEDetailRichTextBannerItem.TYPE_ICON);
                                if (string2 != null && string2.length() > 0) {
                                    remoteImageViewFindViewById4.setImageLoadListener(new a(viewInflate, remoteImageViewFindViewById4));
                                    remoteImageViewFindViewById4.load(string2);
                                }
                                appCompatTextViewFindViewById5.setText(jSONObject3.getString(AEDetailRichTextBannerItem.TYPE_TEXT));
                                viewInflate.setOnClickListener(new k61.a(this, (JSONObject) obj5, 1));
                                if (i2 == kVar.V0().getJSONArray("items").size() - 1) {
                                    viewFindViewById.setVisibility(8);
                                } else {
                                    viewFindViewById.setVisibility(0);
                                }
                                linearLayout4.addView(viewInflate, new LinearLayout.LayoutParams(-1, com.aliexpress.service.utils.a.a(((RecyclerView.ViewHolder) this).itemView.getContext(), 30.0f)));
                            }
                            i2 = i3;
                        }
                        l lVar12 = l.a;
                    }
                    wVarS = S();
                    if (wVarS != null) {
                        w.a(wVarS, "Page_Detail_BDG_Product_Sheet_Exposure", "certification", "energy", null, false, 56);
                        l lVar13 = l.a;
                    }
                } else {
                    linearLayout2.setVisibility(8);
                }
                jSONObjectP0 = kVar.P0();
                linearLayout3 = this.o;
                if (jSONObjectP0 != null) {
                    linearLayout3.setVisibility(0);
                    this.p.setText(kVar.T0());
                    jSONObjectP1 = kVar.P0();
                    View view2 = this.q;
                    textView = (TextView) view2.findViewById(2131367109);
                    remoteImageViewFindViewById = view2.findViewById(2131364264);
                    textView2 = (TextView) view2.findViewById(2131368063);
                    textView3 = (TextView) view2.findViewById(2131368019);
                    remoteImageViewFindViewById2 = view2.findViewById(2131364265);
                    textView4 = (TextView) view2.findViewById(2131368064);
                    textView5 = (TextView) view2.findViewById(2131368020);
                    remoteImageViewFindViewById3 = view2.findViewById(2131364266);
                    textView6 = (TextView) view2.findViewById(2131368065);
                    textView7 = (TextView) view2.findViewById(2131368021);
                    if (textView != null) {
                        textView.setText(jSONObjectP1.getString("title"));
                    }
                    it = jSONObjectP1.getJSONArray("elements").iterator();
                    i = 0;
                    while (it.hasNext()) {
                        int i13 = i + 1;
                        next = it.next();
                        if (next instanceof JSONObject) {
                            it2 = it;
                            if (i != 0) {
                                if (remoteImageViewFindViewById != null) {
                                    remoteImageViewFindViewById.load(((JSONObject) next).getString(AEDetailRichTextBannerItem.TYPE_ICON));
                                    l lVar14 = l.a;
                                }
                                if (textView2 != null) {
                                    textView2.setText(((JSONObject) next).getString("content"));
                                }
                                if (textView3 == null) {
                                    textView3.setText(((JSONObject) next).getString("subContent"));
                                }
                            } else if (i != 1) {
                                if (remoteImageViewFindViewById2 != null) {
                                    remoteImageViewFindViewById2.load(((JSONObject) next).getString(AEDetailRichTextBannerItem.TYPE_ICON));
                                    l lVar15 = l.a;
                                }
                                if (textView4 != null) {
                                    textView4.setText(((JSONObject) next).getString("content"));
                                }
                                if (textView5 == null) {
                                    textView5.setText(((JSONObject) next).getString("subContent"));
                                }
                            } else if (i == 2) {
                                if (remoteImageViewFindViewById3 != null) {
                                    remoteImageViewFindViewById3.load(((JSONObject) next).getString(AEDetailRichTextBannerItem.TYPE_ICON));
                                    l lVar16 = l.a;
                                }
                                if (textView6 != null) {
                                    textView6.setText(((JSONObject) next).getString("content"));
                                }
                                if (textView7 == null) {
                                    textView7.setText(((JSONObject) next).getString("subContent"));
                                }
                            }
                        } else {
                            it2 = it;
                        }
                        it = it2;
                        i = i13;
                    }
                } else {
                    linearLayout3.setVisibility(8);
                }
                l lVar17 = l.a;
            }
        }

        public final void c0(k kVar, Context context) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2048122843")) {
                iSurgeon.surgeon$dispatch("2048122843", new Object[]{this, kVar, context});
                return;
            }
            try {
                Bundle bundle = new Bundle();
                bundle.putString("sellingPointInfo", JSON.toJSONString(kVar.Y0()));
                bundle.putBoolean("showSellPointsPopLayer", true);
                Result.constructor-impl(Boolean.valueOf(Nav.d(context).C(bundle).z("https://m.aliexpress.com/app/tips_overlay.htm")));
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }

        @Override // com.aliexpress.anc.adapter.multitype.BaseViewHolder, com.aliexpress.anc.adapter.base.AbstractANCViewHolder, com.aliexpress.anc.adapter.base.AbstractVH
        public final void onVisibleChanged(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-477041526")) {
                iSurgeon.surgeon$dispatch("-477041526", new Object[]{this, Boolean.valueOf(z)});
                return;
            }
            super.onVisibleChanged(z);
            if (z) {
                a0(true);
            } else {
                a0(false);
            }
        }
    }

    public AISkuEUUSDescriptionTitleCreator(@NotNull w wVar) {
        this.a = wVar;
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "932221644")) {
            return (AISkuAncEUUSItemDescriptionViewHolder) iSurgeon.surgeon$dispatch("932221644", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131558734, viewGroup, viewGroup, "parent", false);
        i.e(viewB, "itemView");
        return new AISkuAncEUUSItemDescriptionViewHolder(viewB, this.a);
    }
}
