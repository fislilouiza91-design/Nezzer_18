package com.aliexpress.android.moduleaisku.ui.component.desc;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.d0;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.util.g;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.moduleaidetail.ui.description.r;
import com.aliexpress.android.moduleaisku.ui.AISkuNativeViewHolder;
import com.aliexpress.android.moduleaisku.ui.component.desc.AISkuEUUSDescImageCreator;
import com.aliexpress.android.moduleaisku.util.w;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.framework.widget.ForegroundRemoteImageView;
import com.aliexpress.module.productdesc.service.pojo.ProductDesc;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.sky.user.ui.fragments.SkyLoginRegisterGuideFragmentV3;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.q;
import kotlin.l;
import kotlin.text.Regex;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qe.c;
import u70.i;
import we.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AISkuEUUSDescImageCreator extends st.a<i.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a b = new a();

    @NotNull
    public static final g.a c = new g.a("detail");

    @NotNull
    public final w a;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/component/desc/AISkuEUUSDescImageCreator$AISkuAncDescImageViewHolder;", "Lcom/aliexpress/android/moduleaisku/ui/AISkuNativeViewHolder;", "Lu70/i$a;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class AISkuAncDescImageViewHolder extends AISkuNativeViewHolder<i.a> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String b;

        @NotNull
        public final String c;

        @NotNull
        public String d;

        @NotNull
        public final w e;
        public final TextView f;
        public final ForegroundRemoteImageView g;
        public final ViewGroup h;

        public static final class a implements h<Drawable> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ int b;

            public a(int i) {
                this.b = i;
            }

            public final boolean a(ImageView imageView, Object obj) {
                ViewGroup.LayoutParams layoutParams;
                Drawable drawable = (Drawable) obj;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-505534177")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-505534177", new Object[]{this, imageView, drawable})).booleanValue();
                }
                float intrinsicHeight = drawable.getIntrinsicHeight();
                int intrinsicWidth = drawable.getIntrinsicWidth();
                z zVar = z.a;
                boolean zM = zVar.m();
                AISkuAncDescImageViewHolder aISkuAncDescImageViewHolder = AISkuAncDescImageViewHolder.this;
                if (!zM || intrinsicWidth >= zVar.l()) {
                    ForegroundRemoteImageView foregroundRemoteImageViewW = aISkuAncDescImageViewHolder.W();
                    ViewGroup.LayoutParams layoutParams2 = foregroundRemoteImageViewW != null ? foregroundRemoteImageViewW.getLayoutParams() : null;
                    int i = this.b;
                    if (layoutParams2 != null) {
                        layoutParams2.width = i;
                    }
                    ForegroundRemoteImageView foregroundRemoteImageViewW2 = aISkuAncDescImageViewHolder.W();
                    layoutParams = foregroundRemoteImageViewW2 != null ? foregroundRemoteImageViewW2.getLayoutParams() : null;
                    if (layoutParams != null) {
                        layoutParams.height = (int) ((intrinsicHeight / intrinsicWidth) * i);
                    }
                } else {
                    ForegroundRemoteImageView foregroundRemoteImageViewW3 = aISkuAncDescImageViewHolder.W();
                    ViewGroup.LayoutParams layoutParams3 = foregroundRemoteImageViewW3 != null ? foregroundRemoteImageViewW3.getLayoutParams() : null;
                    if (layoutParams3 != null) {
                        layoutParams3.width = intrinsicWidth;
                    }
                    ForegroundRemoteImageView foregroundRemoteImageViewW4 = aISkuAncDescImageViewHolder.W();
                    layoutParams = foregroundRemoteImageViewW4 != null ? foregroundRemoteImageViewW4.getLayoutParams() : null;
                    if (layoutParams != null) {
                        layoutParams.height = (int) intrinsicHeight;
                    }
                }
                ForegroundRemoteImageView foregroundRemoteImageViewW5 = aISkuAncDescImageViewHolder.W();
                if (foregroundRemoteImageViewW5 != null) {
                    foregroundRemoteImageViewW5.setImageDrawable(drawable);
                }
                return true;
            }

            public final boolean b(@Nullable ImageView imageView) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-244680301")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-244680301", new Object[]{this, imageView})).booleanValue();
                }
                return false;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AISkuAncDescImageViewHolder(@NotNull View view, @NotNull w wVar) {
            super(view, wVar);
            kotlin.jvm.internal.i.f(wVar, "skuTracker");
            this.b = "type_open_image";
            this.c = "type_open_desc";
            this.d = "type_open_desc";
            this.e = new w(null, 3);
            this.f = (TextView) view.findViewById(2131362469);
            ForegroundRemoteImageView foregroundRemoteImageViewFindViewById = view.findViewById(2131363065);
            this.g = foregroundRemoteImageViewFindViewById;
            this.h = (ViewGroup) view.findViewById(2131368499);
            foregroundRemoteImageViewFindViewById.setOnClickListener(new r(this, view, 1));
        }

        public static void T(AISkuAncDescImageViewHolder aISkuAncDescImageViewHolder, View view, View view2) {
            int iHeight;
            int iWidth;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1630781513")) {
                iSurgeon.surgeon$dispatch("-1630781513", new Object[]{aISkuAncDescImageViewHolder, view, view2});
                return;
            }
            kotlin.jvm.internal.i.f(aISkuAncDescImageViewHolder, "this$0");
            if ((view2 != null ? view2.getTag() : null) == null || !(view2.getTag() instanceof String)) {
                return;
            }
            Object tag = view2.getTag();
            kotlin.jvm.internal.i.d(tag, "null cannot be cast to non-null type kotlin.String");
            String str = (String) tag;
            if (kotlin.jvm.internal.i.a(aISkuAncDescImageViewHolder.d, aISkuAncDescImageViewHolder.c)) {
                androidx.recyclerview.widget.a.c(view, str);
                return;
            }
            if (kotlin.jvm.internal.i.a(aISkuAncDescImageViewHolder.d, aISkuAncDescImageViewHolder.b) && (view2 instanceof ForegroundRemoteImageView)) {
                List listB = q.b(str);
                RemoteImageView remoteImageView = (RemoteImageView) view2;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "337920181")) {
                    iSurgeon2.surgeon$dispatch("337920181", new Object[]{aISkuAncDescImageViewHolder, listB, remoteImageView});
                    return;
                }
                w.c(aISkuAncDescImageViewHolder.e, "DetailtapDetailItemImage", null, null, null, SecExceptionCode.SEC_ERROR_INIT_TARGET_FILE_ERROR);
                w.c(aISkuAncDescImageViewHolder.e, "BDG_Description_Click", "description", null, null, SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA);
                int[] iArr = new int[2];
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
                    c.c().d((String) listB.get(0), drawable);
                }
                Bundle bundle = new Bundle();
                bundle.putInt("imageHeight", iHeight);
                bundle.putInt("imageWidth", iWidth);
                bundle.putStringArray("imgUrls", (String[]) listB.toArray(new String[0]));
                bundle.putBoolean("needTrack", true);
                bundle.putString("page", "ProductFullImg");
                AEBasicActivity context = ((RecyclerView.ViewHolder) aISkuAncDescImageViewHolder).itemView.getContext();
                Activity activity = context instanceof Activity ? (Activity) context : null;
                if (activity == null) {
                    return;
                }
                Nav.d(activity).C(bundle).D(67108864).E(rect).c(10).z("https://m.aliexpress.com/app/pic_view.html");
                activity.overridePendingTransition(0, 0);
                Toolbar actionBarToolbar = ((AEBasicActivity) activity).getActionBarToolbar();
                if (actionBarToolbar != null) {
                    actionBarToolbar.clearAnimation();
                    WeakHashMap weakHashMap = ViewCompat.a;
                    actionBarToolbar.setAlpha(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                }
            }
        }

        public static void U(i.a aVar, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "16326549")) {
                iSurgeon.surgeon$dispatch("16326549", new Object[]{aVar, view});
            } else {
                kotlin.jvm.internal.i.f(aVar, "$viewModel");
                aVar.W0();
            }
        }

        public final int V(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2016826716")) {
                return ((Integer) iSurgeon.surgeon$dispatch("2016826716", new Object[]{this, Integer.valueOf(i)})).intValue();
            }
            pe0.a aVar = pe0.a.a;
            Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
            kotlin.jvm.internal.i.e(context, "itemView.context");
            return aVar.a(context, 0, String.valueOf(i));
        }

        public final ForegroundRemoteImageView W() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1155136798") ? (ForegroundRemoteImageView) iSurgeon.surgeon$dispatch("1155136798", new Object[]{this}) : this.g;
        }

        /* JADX WARN: Code duplicated, block: B:101:0x016d  */
        /* JADX WARN: Code duplicated, block: B:106:0x017c  */
        /* JADX WARN: Code duplicated, block: B:110:0x01a2  */
        /* JADX WARN: Code duplicated, block: B:172:0x026a  */
        /* JADX WARN: Code duplicated, block: B:183:0x011f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:67:0x010a  */
        /* JADX WARN: Code duplicated, block: B:75:0x0122 A[LOOP:0: B:55:0x00dd->B:75:0x0122, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:79:0x012a A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:81:0x012d  */
        /* JADX WARN: Code duplicated, block: B:83:0x0137 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:85:0x013a  */
        /* JADX WARN: Code duplicated, block: B:92:0x014e  */
        /* JADX WARN: Code duplicated, block: B:94:0x0153  */
        /* JADX WARN: Code duplicated, block: B:97:0x0161  */
        /* JADX WARN: Code duplicated, block: B:98:0x0169  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.aliexpress.android.moduleaisku.ui.AISkuNativeViewHolder
        /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
        public final void onBind(@Nullable final i.a aVar) {
            IGalaxyComponent data;
            String str;
            JSONObject fields;
            Boolean bool;
            int i;
            int i2;
            RemoteImageView loadOriginal;
            int i3;
            ViewGroup.LayoutParams layoutParams;
            RemoteImageView loadOriginal2;
            String str2;
            boolean z;
            boolean zContainsMatchIn;
            Object[] objArr = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2093125645")) {
                iSurgeon.surgeon$dispatch("2093125645", new Object[]{this, aVar});
                return;
            }
            if (aVar == null || (data = aVar.getData()) == null) {
                return;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1684867576")) {
                iSurgeon2.surgeon$dispatch("-1684867576", new Object[]{this, aVar});
            } else {
                String strP0 = aVar.P0();
                ViewGroup viewGroup = this.h;
                if (strP0 == null || strP0.length() <= 0 || !aVar.T0()) {
                    viewGroup.setVisibility(8);
                } else {
                    this.f.setText(aVar.P0());
                    viewGroup.setVisibility(0);
                }
                final Object[] objArr2 = objArr == true ? 1 : 0;
                viewGroup.setOnClickListener(new View.OnClickListener() { // from class: l70.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        switch (objArr2) {
                            case 0:
                                AISkuEUUSDescImageCreator.AISkuAncDescImageViewHolder.U((i.a) aVar, view);
                                break;
                            default:
                                SkyLoginRegisterGuideFragmentV3.Y2((SkyLoginRegisterGuideFragmentV3) aVar, view);
                                break;
                        }
                    }
                });
            }
            JSONObject fields2 = data.getFields();
            Object obj = fields2 != null ? fields2.get("imageInfo") : null;
            ProductDesc.ImageInfo imageInfo = obj instanceof ProductDesc.ImageInfo ? (ProductDesc.ImageInfo) obj : null;
            if (imageInfo == null || (str = imageInfo.imgUrl) == null || str.length() <= 0) {
                return;
            }
            boolean zX0 = z.a.X0((String) aVar.N0().F2().d());
            ForegroundRemoteImageView foregroundRemoteImageView = this.g;
            if (zX0) {
                String str3 = imageInfo.imgUrl;
                kotlin.jvm.internal.i.e(str3, "imageInfo.imgUrl");
                if (t.l(str3, ".gif", false)) {
                    if (foregroundRemoteImageView == null) {
                        return;
                    }
                    foregroundRemoteImageView.setVisibility(8);
                    return;
                } else if (foregroundRemoteImageView != null) {
                    foregroundRemoteImageView.setVisibility(0);
                }
            } else if (foregroundRemoteImageView != null) {
                foregroundRemoteImageView.setVisibility(0);
            }
            String str4 = imageInfo.targetUrl;
            String str5 = this.b;
            if (str4 == null || str4.length() <= 0) {
                if (foregroundRemoteImageView != null) {
                    foregroundRemoteImageView.setTag(imageInfo.imgUrl);
                }
                this.d = str5;
            } else {
                if (aVar.S0() != null) {
                    int size = aVar.S0().size();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= size) {
                            str2 = null;
                            break;
                        }
                        Object obj2 = aVar.S0().get(i4);
                        String str6 = obj2 instanceof String ? (String) obj2 : null;
                        if (str6 != null) {
                            try {
                                if (imageInfo.targetUrl != null) {
                                    Regex regex = new Regex(str6);
                                    String str7 = imageInfo.targetUrl;
                                    kotlin.jvm.internal.i.e(str7, "imageInfo.targetUrl");
                                    zContainsMatchIn = regex.containsMatchIn(str7);
                                } else {
                                    zContainsMatchIn = false;
                                }
                            } catch (Throwable th) {
                                th = th;
                                z = false;
                                Result.constructor-impl(kotlin.g.a(th));
                                zContainsMatchIn = z;
                                if (zContainsMatchIn) {
                                    str2 = imageInfo.targetUrl;
                                    if (str2 != null) {
                                        if (foregroundRemoteImageView != null) {
                                            foregroundRemoteImageView.setTag(imageInfo.targetUrl);
                                        }
                                        this.d = this.c;
                                    } else {
                                        if (foregroundRemoteImageView != null) {
                                            foregroundRemoteImageView.setTag(imageInfo.imgUrl);
                                        }
                                        this.d = str5;
                                    }
                                    if (foregroundRemoteImageView != null) {
                                        foregroundRemoteImageView.setFadeIn(false);
                                    }
                                    if (foregroundRemoteImageView != null) {
                                        foregroundRemoteImageView.addtrackInfo("place", "DescImage");
                                    }
                                    fields = data.getFields();
                                    if (fields != null) {
                                        bool = fields.getBoolean("rgb565");
                                    } else {
                                        bool = null;
                                    }
                                    if (bool != null ? bool.booleanValue() : false) {
                                        foregroundRemoteImageView.setBitmapConfig(Bitmap.Config.RGB_565);
                                    }
                                    if (foregroundRemoteImageView != null) {
                                        foregroundRemoteImageView.setPadding(V(imageInfo.paddingLeft), V(imageInfo.paddingTop), V(imageInfo.paddingRight), V(imageInfo.paddingBottom));
                                    }
                                    i = com.alibaba.felin.core.popup.a.c(((RecyclerView.ViewHolder) this).itemView).widthPixels;
                                    if (foregroundRemoteImageView != null) {
                                        foregroundRemoteImageView.setArea(AISkuEUUSDescImageCreator.b.a());
                                    }
                                    i2 = imageInfo.height;
                                    if (i2 > 0) {
                                    }
                                    if (foregroundRemoteImageView != null) {
                                        foregroundRemoteImageView.setImageLoadListener(new a(i));
                                    }
                                    Y(foregroundRemoteImageView, aVar);
                                    if (foregroundRemoteImageView != null) {
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                i4++;
                            }
                        } else {
                            zContainsMatchIn = false;
                        }
                        try {
                            Result.constructor-impl(l.a);
                        } catch (Throwable th2) {
                            z = zContainsMatchIn;
                            th = th2;
                            Result.constructor-impl(kotlin.g.a(th));
                            zContainsMatchIn = z;
                        }
                        if (zContainsMatchIn) {
                            str2 = imageInfo.targetUrl;
                            break;
                        }
                        i4++;
                    }
                } else {
                    str2 = imageInfo.targetUrl;
                }
                if (str2 != null) {
                    if (foregroundRemoteImageView != null) {
                        foregroundRemoteImageView.setTag(imageInfo.targetUrl);
                    }
                    this.d = this.c;
                } else {
                    if (foregroundRemoteImageView != null) {
                        foregroundRemoteImageView.setTag(imageInfo.imgUrl);
                    }
                    this.d = str5;
                }
            }
            if (foregroundRemoteImageView != null) {
                foregroundRemoteImageView.setFadeIn(false);
            }
            if (foregroundRemoteImageView != null) {
                foregroundRemoteImageView.addtrackInfo("place", "DescImage");
            }
            fields = data.getFields();
            if (fields != null) {
                bool = fields.getBoolean("rgb565");
            } else {
                bool = null;
            }
            if ((bool != null ? bool.booleanValue() : false) && foregroundRemoteImageView != null) {
                foregroundRemoteImageView.setBitmapConfig(Bitmap.Config.RGB_565);
            }
            if (foregroundRemoteImageView != null) {
                foregroundRemoteImageView.setPadding(V(imageInfo.paddingLeft), V(imageInfo.paddingTop), V(imageInfo.paddingRight), V(imageInfo.paddingBottom));
            }
            i = com.alibaba.felin.core.popup.a.c(((RecyclerView.ViewHolder) this).itemView).widthPixels;
            if (foregroundRemoteImageView != null) {
                foregroundRemoteImageView.setArea(AISkuEUUSDescImageCreator.b.a());
            }
            i2 = imageInfo.height;
            if (i2 > 0 || (i3 = imageInfo.width) <= 0) {
                if (foregroundRemoteImageView != null) {
                    foregroundRemoteImageView.setImageLoadListener(new a(i));
                }
                Y(foregroundRemoteImageView, aVar);
                if (foregroundRemoteImageView != null || (loadOriginal = foregroundRemoteImageView.setLoadOriginal(true)) == null) {
                    return;
                }
                loadOriginal.load(imageInfo.imgUrl);
                return;
            }
            float f = i2 / i3;
            z zVar = z.a;
            if (zVar.s() && (f > zVar.j() || f < 1 / zVar.j())) {
                int i5 = (int) ((imageInfo.height / imageInfo.width) * i);
                ViewGroup.LayoutParams layoutParams2 = foregroundRemoteImageView != null ? foregroundRemoteImageView.getLayoutParams() : null;
                if (layoutParams2 != null) {
                    layoutParams2.width = i;
                }
                layoutParams = foregroundRemoteImageView != null ? foregroundRemoteImageView.getLayoutParams() : null;
                if (layoutParams != null) {
                    layoutParams.height = i5;
                }
                Y(foregroundRemoteImageView, aVar);
                if (foregroundRemoteImageView == null || (loadOriginal2 = foregroundRemoteImageView.setLoadOriginal(true)) == null) {
                    return;
                }
                loadOriginal2.load(imageInfo.imgUrl);
                return;
            }
            if (zVar.m() && imageInfo.width < zVar.l()) {
                ViewGroup.LayoutParams layoutParams3 = foregroundRemoteImageView != null ? foregroundRemoteImageView.getLayoutParams() : null;
                if (layoutParams3 != null) {
                    layoutParams3.width = imageInfo.width;
                }
                layoutParams = foregroundRemoteImageView != null ? foregroundRemoteImageView.getLayoutParams() : null;
                if (layoutParams != null) {
                    layoutParams.height = imageInfo.height;
                }
                Y(foregroundRemoteImageView, aVar);
                if (foregroundRemoteImageView != null) {
                    foregroundRemoteImageView.load(imageInfo.imgUrl);
                    return;
                }
                return;
            }
            int i6 = (int) ((imageInfo.height / imageInfo.width) * i);
            ViewGroup.LayoutParams layoutParams4 = foregroundRemoteImageView != null ? foregroundRemoteImageView.getLayoutParams() : null;
            if (layoutParams4 != null) {
                layoutParams4.width = i;
            }
            layoutParams = foregroundRemoteImageView != null ? foregroundRemoteImageView.getLayoutParams() : null;
            if (layoutParams != null) {
                layoutParams.height = i6;
            }
            Y(foregroundRemoteImageView, aVar);
            if (foregroundRemoteImageView != null) {
                foregroundRemoteImageView.load(imageInfo.imgUrl);
            }
        }

        public final void Y(RemoteImageView remoteImageView, i.a aVar) {
            AISkuPanelViewModel aISkuPanelViewModelN0;
            d0<String> d0VarF2;
            AISkuPanelViewModel aISkuPanelViewModelN1;
            IGalaxyComponent data;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1191223180")) {
                iSurgeon.surgeon$dispatch("-1191223180", new Object[]{this, remoteImageView, aVar});
                return;
            }
            if (remoteImageView != null) {
                String str = null;
                remoteImageView.addtrackInfo("floor_spm", (aVar == null || (data = aVar.getData()) == null) ? null : data.getCompName());
                remoteImageView.addtrackInfo("pre_spm_url", (aVar == null || (aISkuPanelViewModelN1 = aVar.N0()) == null) ? null : aISkuPanelViewModelN1.j3());
                if (aVar != null && (aISkuPanelViewModelN0 = aVar.N0()) != null && (d0VarF2 = aISkuPanelViewModelN0.F2()) != null) {
                    str = (String) d0VarF2.d();
                }
                remoteImageView.addtrackInfo("productId", str);
            }
        }
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final g.a a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "241673795") ? (g.a) iSurgeon.surgeon$dispatch("241673795", new Object[]{this}) : AISkuEUUSDescImageCreator.c;
        }
    }

    public AISkuEUUSDescImageCreator(@NotNull w wVar) {
        this.a = wVar;
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1449725929")) {
            return (AISkuAncDescImageViewHolder) iSurgeon.surgeon$dispatch("1449725929", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131558732, viewGroup, viewGroup, "parent", false);
        kotlin.jvm.internal.i.e(viewB, "itemView");
        return new AISkuAncDescImageViewHolder(viewB, this.a);
    }
}
