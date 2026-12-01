package com.aliexpress.android.aesearch.srp.module.waterfall.noresult;

import aa0.e0;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.BaseViewHolder;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import com.aliexpress.service.nav.Nav;
import com.taobao.monitor.procedure.ViewToken;
import dt.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p10.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/waterfall/noresult/NoResultFloorViewHolder;", "Lcom/aliexpress/anc/adapter/multitype/BaseViewHolder;", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class NoResultFloorViewHolder extends BaseViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final LinearLayout a;

    @Nullable
    public final TextView b;

    @Nullable
    public final View c;

    @Nullable
    public final LinearLayout d;

    @Nullable
    public final View e;

    public NoResultFloorViewHolder(@NotNull View view) {
        super(view);
        View viewFindViewById = view.findViewById(2131364637);
        this.a = viewFindViewById instanceof LinearLayout ? (LinearLayout) viewFindViewById : null;
        View viewFindViewById2 = view.findViewById(2131368017);
        this.b = viewFindViewById2 instanceof TextView ? (TextView) viewFindViewById2 : null;
        this.c = view.findViewById(2131363136);
        View viewFindViewById3 = view.findViewById(2131364710);
        this.d = viewFindViewById3 instanceof LinearLayout ? (LinearLayout) viewFindViewById3 : null;
        this.e = view.findViewById(2131364617);
    }

    public static void S(NoResultFloorViewHolder noResultFloorViewHolder, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1187589149")) {
            iSurgeon.surgeon$dispatch("1187589149", new Object[]{noResultFloorViewHolder, view});
            return;
        }
        Context context = ((RecyclerView.ViewHolder) noResultFloorViewHolder).itemView.getContext();
        i.e(context, "itemView.context");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1489493693")) {
            iSurgeon2.surgeon$dispatch("1489493693", new Object[]{noResultFloorViewHolder, context});
            return;
        }
        if (context instanceof Activity) {
            ke.i.D((String) null, "PhotoSearchClk");
            Bundle bundle = new Bundle();
            bundle.putBoolean(PhotoPickerActivity.IS_CHOOSE_ONE, true);
            bundle.putBoolean(PhotoPickerActivity.IS_TAKE_PHOTO, true);
            bundle.putBoolean(PhotoPickerActivity.IS_SHOW_QUESTION, true);
            bundle.putBoolean(PhotoPickerActivity.IS_TAKE_ONE_PHOTO_SAVE, true);
            Nav.d(context).C(bundle).y(Uri.parse("https://m.aliexpress.com/app/search/imageSearch.html").buildUpon().appendQueryParameter("cf", "list_middle").build());
        }
    }

    @Override // com.aliexpress.anc.adapter.base.AbstractANCViewHolder
    public final void bind(@Nullable a aVar, int i, @Nullable List<? extends Object> list) {
        q10.a aVarT0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1660785045")) {
            iSurgeon.surgeon$dispatch("-1660785045", new Object[]{this, aVar, Integer.valueOf(i), list});
            return;
        }
        super.bind(aVar, i, list);
        if ((aVar instanceof b) && (aVarT0 = ((b) aVar).T0()) != null) {
            View view = ((RecyclerView.ViewHolder) this).itemView;
            int i2 = ViewToken.APM_VIEW_TOKEN;
            view.setTag(i2, "ignore_view");
            Object parent = ((RecyclerView.ViewHolder) this).itemView.getParent();
            ViewGroup.LayoutParams layoutParams = null;
            View view2 = parent instanceof View ? (View) parent : null;
            if (view2 != null) {
                view2.setTag(i2, "ignore_view");
            }
            int i3 = com.alibaba.felin.core.popup.a.c(((RecyclerView.ViewHolder) this).itemView).heightPixels;
            LinearLayout linearLayout = this.a;
            if (linearLayout != null) {
                ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = (i3 * 2) / 3;
                    layoutParams = layoutParams2;
                }
                linearLayout.setLayoutParams(layoutParams);
            }
            TextView textView = this.b;
            if (textView != null) {
                textView.setText(aVarT0.b());
            }
            boolean zA = aVarT0.a();
            View view3 = this.c;
            if (view3 != null) {
                view3.setVisibility(zA ? 0 : 8);
            }
            LinearLayout linearLayout2 = this.d;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(zA ? 0 : 8);
            }
            View view4 = this.e;
            if (view4 != null) {
                view4.setOnClickListener(new e0(this, 5));
            }
        }
    }
}
