package com.alibaba.aliexpress.android.search.image.viewmore;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.ahe.android.hybridengine.widget.AHERecyclerLayout;
import com.alibaba.aliexpress.android.search.image.presenter.ImageSearchV3Presenter$createView$2$4$1;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.ui.widgets.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.service.utils.x;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import st.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class ImageSearchViewMoreDelegate extends a<hb.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public ImageSearchV3Presenter$createView$2$4$1 f7339a;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/alibaba/aliexpress/android/search/image/viewmore/ImageSearchViewMoreDelegate$ISViewMoreHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Lhb/a;", "module-search-image_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nImageSearchViewMoreDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageSearchViewMoreDelegate.kt\ncom/alibaba/aliexpress/android/search/image/viewmore/ImageSearchViewMoreDelegate$ISViewMoreHolder\n+ 2 ViewEx.kt\ncom/alibaba/aliexpress/android/search/util/utils/ViewExKt\n*L\n1#1,124:1\n13#2:125\n13#2:126\n13#2:127\n13#2:128\n13#2:129\n*S KotlinDebug\n*F\n+ 1 ImageSearchViewMoreDelegate.kt\ncom/alibaba/aliexpress/android/search/image/viewmore/ImageSearchViewMoreDelegate$ISViewMoreHolder\n*L\n34#1:125\n35#1:126\n36#1:127\n37#1:128\n85#1:129\n*E\n"})
    public final class ISViewMoreHolder extends ANCHolder<hb.a> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final ViewGroup f7340a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final ViewGroup f7341b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final View f7342c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final TextView f7343d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f7344e;

        /* JADX WARN: Multi-variable type inference failed */
        public ISViewMoreHolder(View view) {
            super(view);
            View view2 = this.itemView;
            i.e(view2, "itemView");
            View viewFindViewById = view2.findViewById(2131362901);
            if (viewFindViewById == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
            }
            this.f7340a = (ViewGroup) viewFindViewById;
            View view3 = this.itemView;
            i.e(view3, "itemView");
            View viewFindViewById2 = view3.findViewById(2131368500);
            if (viewFindViewById2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
            }
            this.f7341b = (ViewGroup) viewFindViewById2;
            View view4 = this.itemView;
            i.e(view4, "itemView");
            View viewFindViewById3 = view4.findViewById(2131364921);
            if (viewFindViewById3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.View");
            }
            this.f7342c = viewFindViewById3;
            View view5 = this.itemView;
            i.e(view5, "itemView");
            View viewFindViewById4 = view5.findViewById(2131368134);
            if (viewFindViewById4 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
            }
            this.f7343d = (TextView) viewFindViewById4;
        }

        public static void S(ISViewMoreHolder iSViewMoreHolder, ImageSearchViewMoreBean imageSearchViewMoreBean, View view) {
            boolean zBooleanValue = true;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1135266497")) {
                iSurgeon.surgeon$dispatch("1135266497", new Object[]{iSViewMoreHolder, imageSearchViewMoreBean, view});
                return;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "141692050")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("141692050", new Object[]{iSViewMoreHolder})).booleanValue();
            } else {
                try {
                    kv1.a<l> aVarS = ImageSearchViewMoreDelegate.this.s();
                    if (aVarS != null) {
                        aVarS.invoke();
                    }
                } catch (Exception unused) {
                }
            }
            if (zBooleanValue) {
                imageSearchViewMoreBean.getData().put("requestStatus", AHERecyclerLayout.LOAD_MORE_LOADING_STRING);
                iSViewMoreHolder.U();
            }
        }

        public final void T() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "872187291")) {
                iSurgeon.surgeon$dispatch("872187291", new Object[]{this});
            } else {
                this.f7341b.setVisibility(0);
                this.f7342c.setVisibility(8);
            }
        }

        public final void U() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-854315551")) {
                iSurgeon.surgeon$dispatch("-854315551", new Object[]{this});
            } else {
                this.f7341b.setVisibility(8);
                this.f7342c.setVisibility(0);
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:52:0x013b  */
        public final void onBind(dt.a aVar) {
            ImageSearchViewMoreBean imageSearchViewMoreBeanN0;
            int i10 = 2;
            hb.a aVar2 = (hb.a) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "549468125")) {
                iSurgeon.surgeon$dispatch("549468125", new Object[]{this, aVar2});
                return;
            }
            if (aVar2 == null || (imageSearchViewMoreBeanN0 = aVar2.N0()) == null) {
                return;
            }
            String string = imageSearchViewMoreBeanN0.getData().getString("viewMoreTitle");
            if (string != null && string.length() != 0) {
                this.f7343d.setText(string);
            }
            ViewGroup viewGroup = this.f7340a;
            viewGroup.setVisibility(0);
            String string2 = imageSearchViewMoreBeanN0.getData().getString("requestStatus");
            if (string2 != null) {
                switch (string2) {
                    case "loaded":
                        T();
                        break;
                    case "finished":
                        viewGroup.setVisibility(8);
                        break;
                    case "error":
                        JSONObject data = imageSearchViewMoreBeanN0.getData();
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-515830863")) {
                            iSurgeon2.surgeon$dispatch("-515830863", new Object[]{this, data});
                        } else {
                            Context context = this.itemView.getContext();
                            i.d(context, "null cannot be cast to non-null type android.app.Activity");
                            LayoutInflater layoutInflater = ((Activity) context).getLayoutInflater();
                            i.e(layoutInflater, "itemView.context as Activity).layoutInflater");
                            View viewInflate = layoutInflater.inflate(2131559558, (ViewGroup) null);
                            i.e(viewInflate, "inflater.inflate(R.layou…rch_v3_error_toast, null)");
                            View viewFindViewById = viewInflate.findViewById(2131363270);
                            if (viewFindViewById == null) {
                                throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
                            }
                            TextView textView = (TextView) viewFindViewById;
                            String string3 = data.getString("viewMoreFailedTitle");
                            if (x.f(string3)) {
                                textView.setText(string3);
                            }
                            Toast toast = new Toast(this.itemView.getContext());
                            toast.setGravity(17, 0, 0);
                            toast.setDuration(0);
                            toast.setView(viewInflate);
                            toast.show();
                            if (!this.f7344e) {
                                this.f7344e = true;
                                HashMap map = new HashMap();
                                JSONObject jSONObject = data.getJSONObject("extInfo");
                                if ((jSONObject != null ? jSONObject.getJSONObject("utLogMap") : null) != null) {
                                    String string4 = jSONObject.getJSONObject("utLogMap").toString();
                                    i.e(string4, "extInfo.getJSONObject(\"utLogMap\").toString()");
                                    map.put("utLogMap", string4);
                                }
                                ke.i.g("FailedToast_Exposure_Event", map);
                            }
                        }
                        T();
                        imageSearchViewMoreBeanN0.getData().remove("requestStatus");
                        break;
                    case "loading":
                        U();
                        break;
                    default:
                        T();
                        break;
                }
            } else {
                T();
            }
            this.f7341b.setOnClickListener(new x0(this, imageSearchViewMoreBeanN0, i10));
            HashMap map2 = new HashMap();
            JSONObject jSONObject2 = imageSearchViewMoreBeanN0.getData().getJSONObject("extInfo");
            i.e(jSONObject2, "viewMoreBean.data.getJSONObject(\"extInfo\")");
            if (jSONObject2.getJSONObject("utLogMap") != null) {
                String string5 = jSONObject2.getJSONObject("utLogMap").toString();
                i.e(string5, "extInfo.getJSONObject(\"utLogMap\").toString()");
                map2.put("utLogMap", string5);
            }
            ke.i.g("View_Exposure_Event", map2);
        }
    }

    @NotNull
    public final ANCHolder<hb.a> create(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-994860210")) {
            return (ANCHolder) iSurgeon.surgeon$dispatch("-994860210", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131559559, viewGroup, viewGroup, "parent", false);
        i.e(viewB, "from(parent.context).inf…view_more, parent, false)");
        return new ISViewMoreHolder(viewB);
    }

    @Nullable
    public final kv1.a<l> s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-545473629") ? (kv1.a) iSurgeon.surgeon$dispatch("-545473629", new Object[]{this}) : this.f7339a;
    }

    public final void t(@Nullable ImageSearchV3Presenter$createView$2$4$1 imageSearchV3Presenter$createView$2$4$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-20064203")) {
            iSurgeon.surgeon$dispatch("-20064203", new Object[]{this, imageSearchV3Presenter$createView$2$4$1});
        } else {
            this.f7339a = imageSearchV3Presenter$createView$2$4$1;
        }
    }
}
