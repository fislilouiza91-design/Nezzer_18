package com.aliexpress.android.moduleaidetail.ui.description;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.ui.viewholder2.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder;
import com.aliexpress.android.moduleaidetail.ui.c0;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.module.addon.anc.biz.components.tbc.ANCTbcVH;
import com.aliexpress.module.cart.anc.biz.components.header.UniHeaderVH;
import com.aliexpress.module.cart.us.header.UniHeaderVM;
import com.aliexpress.module.shippingmethod.v2.widget.AHEShippingTagsView;
import com.aliexpress.service.nav.Nav;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class DescImageProvider extends st.a<jt.b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/description/DescImageProvider$ImageHolder;", "Lcom/aliexpress/android/moduleaidetail/ui/base/AIDetailBaseHolder;", "Ljt/b;", "a", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class ImageHolder extends AIDetailBaseHolder<jt.b> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final RemoteImageView e;

        @NotNull
        public final FrameLayout f;

        @NotNull
        public final AppCompatTextView g;
        public int h;
        public int i;
        public boolean j;

        public static final class a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final String a;
            public final boolean b;

            public a(@NotNull String str, boolean z) {
                this.a = str;
                this.b = z;
            }

            public final boolean a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1135657318") ? ((Boolean) iSurgeon.surgeon$dispatch("1135657318", new Object[]{this})).booleanValue() : this.b;
            }

            @NotNull
            public final String b() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1275336252") ? (String) iSurgeon.surgeon$dispatch("1275336252", new Object[]{this}) : this.a;
            }

            public final boolean equals(@Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1947027454")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("1947027454", new Object[]{this, obj})).booleanValue();
                }
                if (this != obj) {
                    if (obj instanceof a) {
                        a aVar = (a) obj;
                        if (this.a.equals(aVar.a) && this.b == aVar.b) {
                        }
                    }
                    return false;
                }
                return true;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v0 */
            /* JADX WARN: Type inference failed for: r0v1, types: [int] */
            /* JADX WARN: Type inference failed for: r0v2 */
            /* JADX WARN: Type inference failed for: r1v4, types: [int] */
            public final int hashCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-327878731")) {
                    return ((Integer) iSurgeon.surgeon$dispatch("-327878731", new Object[]{this})).intValue();
                }
                int iHashCode = this.a.hashCode() * 31;
                boolean z = this.b;
                return iHashCode + (z ? 1 : z);
            }

            @NotNull
            public final String toString() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1339985135")) {
                    return (String) iSurgeon.surgeon$dispatch("1339985135", new Object[]{this});
                }
                StringBuilder sb = new StringBuilder("ClickAction(url=");
                sb.append(this.a);
                sb.append(", openImage=");
                return androidx.recyclerview.widget.c.c(sb, this.b, ')');
            }
        }

        public ImageHolder(@NotNull View view) {
            super(view, null);
            RemoteImageView remoteImageViewFindViewById = view.findViewById(2131362142);
            kotlin.jvm.internal.i.e(remoteImageViewFindViewById, "itemView.findViewById(R.id.ai_desc_image)");
            this.e = remoteImageViewFindViewById;
            View viewFindViewById = view.findViewById(2131362166);
            kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.ai_desc_viewmore)");
            this.f = (FrameLayout) viewFindViewById;
            AppCompatTextView appCompatTextViewFindViewById = view.findViewById(2131362141);
            kotlin.jvm.internal.i.e(appCompatTextViewFindViewById, "itemView.findViewById(R.id.ai_desc_bt_viewmore)");
            this.g = appCompatTextViewFindViewById;
        }

        public static void X(ImageHolder imageHolder, a aVar, View view) {
            kotlin.l lVarValueOf;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "394902650")) {
                iSurgeon.surgeon$dispatch("394902650", new Object[]{imageHolder, aVar, view});
                return;
            }
            kotlin.jvm.internal.i.f(imageHolder, "this$0");
            kotlin.jvm.internal.i.f(aVar, "$clickAction");
            try {
                if (aVar.a()) {
                    imageHolder.a0(aVar.b());
                    lVarValueOf = kotlin.l.a;
                } else {
                    lVarValueOf = Boolean.valueOf(Nav.d(((RecyclerView.ViewHolder) imageHolder).itemView.getContext()).z(aVar.b()));
                }
                Result.constructor-impl(lVarValueOf);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }

        public static void Y(j jVar, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "285184572")) {
                iSurgeon.surgeon$dispatch("285184572", new Object[]{jVar, view});
            } else {
                ke.i.t("Page_AIDetail", "Page_Detail_BDG_Description_ViewMore_Click", i0.e());
                jVar.Y0();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r14v15, types: [com.aliexpress.android.moduleaidetail.ui.description.DescImageProvider$ImageHolder$a] */
        /* JADX WARN: Type inference failed for: r14v16, types: [java.lang.CharSequence, java.lang.String] */
        /* JADX WARN: Type inference failed for: r14v17, types: [com.aliexpress.android.moduleaidetail.ui.description.DescImageProvider$ImageHolder$a] */
        /* JADX WARN: Type inference failed for: r14v18 */
        /* JADX WARN: Type inference failed for: r14v19 */
        /* JADX WARN: Type inference failed for: r14v20 */
        /* JADX WARN: Type inference failed for: r14v21 */
        /* JADX WARN: Type inference failed for: r14v22, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r14v25, types: [com.aliexpress.android.moduleaidetail.ui.description.DescImageProvider$ImageHolder$a] */
        /* JADX WARN: Type inference failed for: r14v37 */
        /* JADX WARN: Type inference failed for: r14v38 */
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
        @Override // com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder
        public final void V(dt.a aVar) {
            JSONObject fields;
            JSONObject jSONObject;
            int iIntValue;
            Integer numH;
            int iIntValue2;
            Integer numH2;
            final ?? aVar2;
            String string;
            Integer numH3;
            String string2;
            Integer numH4;
            String string3;
            Integer numH5;
            String string4;
            Integer numH6;
            String string5;
            Integer numH7;
            String string6;
            Integer numH8;
            final int i = 0;
            jt.b bVar = (jt.b) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "738663066")) {
                iSurgeon.surgeon$dispatch("738663066", new Object[]{this, bVar});
                return;
            }
            c0 c0Var = bVar instanceof c0 ? (c0) bVar : null;
            if (c0Var == null || (fields = c0Var.getData().getFields()) == null || (jSONObject = fields.getJSONObject("imageInfo")) == null) {
                return;
            }
            String string7 = jSONObject.getString(DialogData.ActionBtn.ACTION_URL);
            if (string7 == null) {
                string7 = jSONObject.getString("imgUrl");
            }
            if (string7 == null) {
                return;
            }
            this.h = 0;
            this.i = 0;
            this.j = false;
            ((RecyclerView.ViewHolder) this).itemView.setVisibility(0);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1279550873")) {
                iSurgeon2.surgeon$dispatch("1279550873", new Object[]{this, c0Var});
            } else {
                j jVar = c0Var instanceof j ? (j) c0Var : null;
                String strU0 = jVar != null ? jVar.U0() : null;
                FrameLayout frameLayout = this.f;
                if (jVar == null || strU0 == null || strU0.length() == 0 || !jVar.V0()) {
                    frameLayout.setVisibility(8);
                    frameLayout.setOnClickListener(null);
                } else {
                    this.g.setText(strU0);
                    frameLayout.setVisibility(0);
                    frameLayout.setOnClickListener(new x0(jVar, 1));
                    if (x50.a.a.b()) {
                        ke.i.t("Page_AIDetail", "Page_Detail_BDG_Description_ViewMore_Exposure", i0.e());
                    }
                }
            }
            z zVar = z.a;
            if (zVar.Y0()) {
                String lowerCase = string7.toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.i.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                if (kotlin.text.t.l(lowerCase, ".gif", false)) {
                    ((RecyclerView.ViewHolder) this).itemView.setVisibility(8);
                    return;
                }
            }
            boolean zA = kotlin.jvm.internal.i.a(fields.getString("rgb565"), "true");
            this.j = zA;
            RemoteImageView remoteImageView = this.e;
            if (zA) {
                remoteImageView.setBitmapConfig(Bitmap.Config.RGB_565);
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("style");
            remoteImageView.setPadding(Z((jSONObject2 == null || (string6 = jSONObject2.getString("paddingLeft")) == null || (numH8 = kotlin.text.s.h(string6)) == null) ? 0 : numH8.intValue()), Z((jSONObject2 == null || (string5 = jSONObject2.getString("paddingTop")) == null || (numH7 = kotlin.text.s.h(string5)) == null) ? 0 : numH7.intValue()), Z((jSONObject2 == null || (string4 = jSONObject2.getString("paddingRight")) == null || (numH6 = kotlin.text.s.h(string4)) == null) ? 0 : numH6.intValue()), Z((jSONObject2 == null || (string3 = jSONObject2.getString("paddingBottom")) == null || (numH5 = kotlin.text.s.h(string3)) == null) ? 0 : numH5.intValue()));
            if (jSONObject2 == null || (string2 = jSONObject2.getString("width")) == null || (numH4 = kotlin.text.s.h(string2)) == null) {
                String string8 = jSONObject.getString("width");
                iIntValue = (string8 == null || (numH = kotlin.text.s.h(string8)) == null) ? 0 : numH.intValue();
            } else {
                iIntValue = numH4.intValue();
            }
            if (jSONObject2 == null || (string = jSONObject2.getString("height")) == null || (numH3 = kotlin.text.s.h(string)) == null) {
                String string9 = jSONObject.getString("height");
                iIntValue2 = (string9 == null || (numH2 = kotlin.text.s.h(string9)) == null) ? 0 : numH2.intValue();
            } else {
                iIntValue2 = numH3.intValue();
            }
            int i2 = com.alibaba.felin.core.popup.a.c(((RecyclerView.ViewHolder) this).itemView).widthPixels;
            if (iIntValue <= 0 || iIntValue2 <= 0) {
                ViewGroup.LayoutParams layoutParams = remoteImageView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = -1;
                }
                ViewGroup.LayoutParams layoutParams2 = remoteImageView.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = -2;
                }
                remoteImageView.setAdjustViewBounds(true);
            } else {
                float f = iIntValue2;
                float f2 = iIntValue;
                float f3 = f / f2;
                float fK = zVar.k();
                if (f3 > fK || f3 < 1.0f / fK) {
                    remoteImageView.setLoadOriginal(true);
                }
                if (iIntValue < 100) {
                    float f4 = com.alibaba.felin.core.popup.a.c(((RecyclerView.ViewHolder) this).itemView).density;
                    int i3 = (int) (f2 * f4);
                    int i4 = (int) (f * f4);
                    ViewGroup.LayoutParams layoutParams3 = remoteImageView.getLayoutParams();
                    if (layoutParams3 != null) {
                        layoutParams3.width = i3;
                    }
                    ViewGroup.LayoutParams layoutParams4 = remoteImageView.getLayoutParams();
                    if (layoutParams4 != null) {
                        layoutParams4.height = i4;
                    }
                    remoteImageView.setAdjustViewBounds(false);
                    this.h = i3;
                    this.i = i4;
                } else {
                    int i5 = (int) (f3 * i2);
                    ViewGroup.LayoutParams layoutParams5 = remoteImageView.getLayoutParams();
                    if (layoutParams5 != null) {
                        layoutParams5.width = i2;
                    }
                    ViewGroup.LayoutParams layoutParams6 = remoteImageView.getLayoutParams();
                    if (layoutParams6 != null) {
                        layoutParams6.height = i5;
                    }
                    remoteImageView.setAdjustViewBounds(false);
                    this.h = i2;
                    this.i = i5;
                }
            }
            remoteImageView.load(string7);
            String string10 = jSONObject.getString("targetUrl");
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1459708171")) {
                aVar2 = (a) iSurgeon3.surgeon$dispatch("-1459708171", new Object[]{this, string10, fields, string7});
            } else if (string10 == null || string10.length() == 0) {
                aVar2 = new a(string7, true);
            } else {
                JSONArray jSONArray = fields.getJSONArray("urlMatchList");
                if (jSONArray == null) {
                    aVar2 = new a(string10, false);
                } else {
                    int size = jSONArray.size();
                    int i6 = 0;
                    while (i6 < size) {
                        String string11 = jSONArray.getString(i6);
                        if (string11 == null) {
                            aVar2 = string10;
                        } else {
                            try {
                                aVar2 = string10;
                                if (new Regex(string11).containsMatchIn((CharSequence) aVar2)) {
                                    aVar2 = new a(aVar2, false);
                                } else {
                                    Result.constructor-impl(kotlin.l.a);
                                }
                            } catch (Throwable th) {
                                Result.constructor-impl(kotlin.g.a(th));
                            }
                        }
                        i6++;
                        aVar2 = aVar2;
                    }
                    aVar2 = string10;
                    aVar2 = new a(string7, true);
                }
            }
            remoteImageView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaidetail.ui.description.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i) {
                        case 0:
                            DescImageProvider.ImageHolder.X((DescImageProvider.ImageHolder) this, (DescImageProvider.ImageHolder.a) aVar2, view);
                            break;
                        case 1:
                            UniHeaderVH.VH.g0((UniHeaderVH) this, (UniHeaderVM) aVar2, view);
                            break;
                        case 2:
                            AHEShippingTagsView.a((AHEShippingTagsView) this, (String) aVar2, view);
                            break;
                        default:
                            ANCTbcVH.VH.W((ANCTbcVH) this, (JSONObject) aVar2, view);
                            break;
                    }
                }
            });
        }

        public final int Z(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1350788274")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1350788274", new Object[]{this, Integer.valueOf(i)})).intValue();
            }
            if (i <= 0) {
                return 0;
            }
            return (int) ((i * com.alibaba.felin.core.popup.a.c(((RecyclerView.ViewHolder) this).itemView).density) + 0.5f);
        }

        public final void a0(String str) {
            int iHeight;
            int iWidth;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1314034049")) {
                iSurgeon.surgeon$dispatch("-1314034049", new Object[]{this, str});
                return;
            }
            ke.i.E("Page_Detail", "DetailtapDetailItemImage", "a1z65.detail.0.0", (Map) null);
            ke.i.E("Page_Detail", "BDG_Description_Click", "a1z65.detail.description.0", h0.b(new Pair("spm-cnt", "a1z65.detail.description.0")));
            int[] iArr = new int[2];
            RemoteImageView remoteImageView = this.e;
            remoteImageView.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            int i = iArr[0];
            rect.left = i;
            rect.top = iArr[1];
            rect.right = remoteImageView.getWidth() + i;
            rect.bottom = remoteImageView.getHeight() + iArr[1];
            Drawable drawable = remoteImageView.getDrawable();
            if (drawable == null || drawable.getIntrinsicHeight() <= 0 || drawable.getIntrinsicWidth() <= 0) {
                iHeight = rect.height();
                iWidth = rect.width();
            } else {
                iHeight = drawable.getIntrinsicHeight();
                iWidth = drawable.getIntrinsicWidth();
                qe.c.c().d(str, drawable);
            }
            Bundle bundle = new Bundle();
            bundle.putInt("imageHeight", iHeight);
            bundle.putInt("imageWidth", iWidth);
            bundle.putStringArray("imgUrls", new String[]{str});
            bundle.putBoolean("needTrack", true);
            bundle.putString("page", "ProductFullImg");
            bundle.putBoolean("fromDetailUseDrawablePicView", z.a.T());
            bundle.putBoolean("pdpDescUseRgb565", this.j);
            bundle.putInt("pdpDescFirstPicWidth", this.h);
            bundle.putInt("pdpDescFirstPicHeight", this.i);
            Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null) {
                Nav.d(activity).C(bundle).D(67108864).E(rect).c(9001).z("https://m.aliexpress.com/app/pic_view.html");
                activity.overridePendingTransition(0, 0);
            }
        }
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "605633021")) {
            return (ImageHolder) iSurgeon.surgeon$dispatch("605633021", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131558674, viewGroup, viewGroup, "parent", false);
        kotlin.jvm.internal.i.e(viewB, "view");
        return new ImageHolder(viewB);
    }
}
