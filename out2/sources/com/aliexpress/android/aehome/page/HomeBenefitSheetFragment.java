package com.aliexpress.android.aehome.page;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.image.scale.PainterScaleType;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.aliexpress.res.widget.rounded.RoundedImageView;
import com.alibaba.aliexpress.res.widget.rounded.RoundedTextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/android/aehome/page/HomeBenefitSheetFragment;", "Lcom/aliexpress/framework/base/AEBasicFragment;", "<init>", "()V", "a", "b", "ae-home-harness_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HomeBenefitSheetFragment extends AEBasicFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public String a = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public String b = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public String c = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public JSONArray d = new JSONArray();

    @NotNull
    public String e = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public String f = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public String g = InitSecurityBridge.BLANK_STRING;
    public TextView h;
    public TextView i;
    public RecyclerView j;
    public RoundedTextView k;
    public RoundedImageView l;
    public AppCompatTextView m;

    public static final class a extends RecyclerView.Adapter<b> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public JSONArray a;

        public final int getItemCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1463288704") ? ((Integer) iSurgeon.surgeon$dispatch("1463288704", new Object[]{this})).intValue() : this.a.size();
        }

        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            b bVar = (b) viewHolder;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "199285116")) {
                iSurgeon.surgeon$dispatch("199285116", new Object[]{this, bVar, Integer.valueOf(i)});
                return;
            }
            kotlin.jvm.internal.i.f(bVar, "holder");
            JSONArray jSONArray = this.a;
            bVar.S((JSONObject) jSONArray.get(i), i == jSONArray.size() - 1);
        }

        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-500032646")) {
                return (b) iSurgeon.surgeon$dispatch("-500032646", new Object[]{this, viewGroup, Integer.valueOf(i)});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new b(com.alibaba.aliexpress.android.search.widget.j.a(2131559506, viewGroup, viewGroup, "from(parent.context)\n   …cler_item, parent, false)", false));
        }
    }

    public static final class b extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final TextView a;

        @NotNull
        public final TextView b;

        @NotNull
        public final RemoteImageView c;

        @NotNull
        public final View d;

        public b(@NotNull View view) {
            super(view);
            View viewFindViewById = view.findViewById(2131368062);
            kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.tv_title)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(2131368026);
            kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.id.tv_subtitle)");
            this.b = (TextView) viewFindViewById2;
            RemoteImageView remoteImageViewFindViewById = view.findViewById(2131364263);
            kotlin.jvm.internal.i.e(remoteImageViewFindViewById, "itemView.findViewById(R.id.iv_icon)");
            this.c = remoteImageViewFindViewById;
            View viewFindViewById3 = view.findViewById(2131364538);
            kotlin.jvm.internal.i.e(viewFindViewById3, "itemView.findViewById(R.id.line)");
            this.d = viewFindViewById3;
        }

        public final void S(@Nullable JSONObject jSONObject, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1993678414")) {
                iSurgeon.surgeon$dispatch("-1993678414", new Object[]{this, jSONObject, Boolean.valueOf(z)});
                return;
            }
            String string = jSONObject != null ? jSONObject.getString("title") : null;
            TextView textView = this.a;
            textView.setText(string);
            String string2 = jSONObject != null ? jSONObject.getString("subTitle") : null;
            TextView textView2 = this.b;
            textView2.setText(string2);
            if (com.aliexpress.service.utils.a.p(com.aidc.immortal.a.a)) {
                textView.setTextDirection(4);
                textView2.setTextDirection(4);
            } else {
                textView.setTextDirection(3);
                textView2.setTextDirection(3);
            }
            String string3 = jSONObject != null ? jSONObject.getString(AEDetailRichTextBannerItem.TYPE_ICON) : null;
            RemoteImageView remoteImageView = this.c;
            if (string3 == null || string3.length() == 0) {
                remoteImageView.setVisibility(8);
            } else {
                remoteImageView.setVisibility(0);
                remoteImageView.load(string3);
            }
            View view = this.d;
            if (z) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
            }
        }
    }

    public static void E2(HomeBenefitSheetFragment homeBenefitSheetFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2000318578")) {
            iSurgeon.surgeon$dispatch("2000318578", new Object[]{homeBenefitSheetFragment, view});
        } else {
            homeBenefitSheetFragment.finishActivity();
        }
    }

    public static void F2(HomeBenefitSheetFragment homeBenefitSheetFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "792400403")) {
            iSurgeon.surgeon$dispatch("792400403", new Object[]{homeBenefitSheetFragment, view});
            return;
        }
        homeBenefitSheetFragment.finishActivity();
        if (kotlin.text.w.E(homeBenefitSheetFragment.g)) {
            return;
        }
        Nav.d(kb0.a.c().f()).z(homeBenefitSheetFragment.g);
    }

    @NotNull
    public final RecyclerView G2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1746561292")) {
            return (RecyclerView) iSurgeon.surgeon$dispatch("1746561292", new Object[]{this});
        }
        RecyclerView recyclerView = this.j;
        if (recyclerView != null) {
            return recyclerView;
        }
        kotlin.jvm.internal.i.o("recyclerView");
        throw null;
    }

    @NotNull
    public final TextView H2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1029964168")) {
            return (TextView) iSurgeon.surgeon$dispatch("-1029964168", new Object[]{this});
        }
        TextView textView = this.h;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.i.o("titleView");
        throw null;
    }

    public final void onCreate(@Nullable Bundle bundle) {
        String string;
        JSONObject object;
        JSONObject object2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1712950180")) {
            iSurgeon.surgeon$dispatch("1712950180", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        try {
            Bundle arguments = getArguments();
            kotlin.l lVar = null;
            if (arguments != null && (string = arguments.getString(AHEWrapperView.DATA)) != null && (object = JSON.parseObject(string)) != null && (object2 = JSON.parseObject(object.getString("popup"))) != null) {
                this.a = zq0.h.e(object2, "backgroundImage", InitSecurityBridge.BLANK_STRING);
                this.b = zq0.h.e(object2, "buttonColor", "#191919");
                this.e = zq0.h.e(object2, "title", InitSecurityBridge.BLANK_STRING);
                this.f = zq0.h.e(object2, "subTitle", InitSecurityBridge.BLANK_STRING);
                this.c = zq0.h.e(object2, "buttonText", InitSecurityBridge.BLANK_STRING);
                JSONArray array = JSON.parseArray(zq0.h.e(object2, "lines", InitSecurityBridge.BLANK_STRING));
                kotlin.jvm.internal.i.e(array, "parseArray(jsonObject.ge…ingOrDefault(\"lines\",\"\"))");
                this.d = array;
                this.g = zq0.h.e(object2, "learnMoreUrl", InitSecurityBridge.BLANK_STRING);
                lVar = kotlin.l.a;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1068837536")) {
            return (View) iSurgeon.surgeon$dispatch("-1068837536", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        return layoutInflater.inflate(2131559376, viewGroup, false);
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1734757053")) {
            iSurgeon.surgeon$dispatch("1734757053", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        super/*tf0.b*/.onViewCreated(view, bundle);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1178103102")) {
            iSurgeon2.surgeon$dispatch("-1178103102", new Object[]{this, view});
            return;
        }
        View viewFindViewById = view.findViewById(2131366812);
        kotlin.jvm.internal.i.e(viewFindViewById, "view.findViewById(R.id.title)");
        TextView textView = (TextView) viewFindViewById;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1274878772")) {
            iSurgeon3.surgeon$dispatch("1274878772", new Object[]{this, textView});
        } else {
            this.h = textView;
        }
        View viewFindViewById2 = view.findViewById(2131366583);
        kotlin.jvm.internal.i.e(viewFindViewById2, "view.findViewById(R.id.subtitle)");
        this.i = (TextView) viewFindViewById2;
        RecyclerView recyclerViewFindViewById = view.findViewById(2131365753);
        kotlin.jvm.internal.i.e(recyclerViewFindViewById, "view.findViewById(R.id.recyclerview)");
        RecyclerView recyclerView = recyclerViewFindViewById;
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1490460734")) {
            iSurgeon4.surgeon$dispatch("1490460734", new Object[]{this, recyclerView});
        } else {
            this.j = recyclerView;
        }
        RoundedTextView roundedTextViewFindViewById = view.findViewById(2131362489);
        kotlin.jvm.internal.i.e(roundedTextViewFindViewById, "view.findViewById(R.id.btn_confirm)");
        this.k = roundedTextViewFindViewById;
        RoundedImageView roundedImageViewFindViewById = view.findViewById(2131363902);
        kotlin.jvm.internal.i.e(roundedImageViewFindViewById, "view.findViewById(R.id.image_background)");
        this.l = roundedImageViewFindViewById;
        AppCompatTextView appCompatTextViewFindViewById = view.findViewById(2131361977);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById, "view.findViewById(R.id.ae_icon_close)");
        this.m = appCompatTextViewFindViewById;
        RoundedTextView roundedTextView = this.k;
        if (roundedTextView == null) {
            kotlin.jvm.internal.i.o("confirmBtn");
            throw null;
        }
        roundedTextView.setText(this.c);
        RoundedTextView roundedTextView2 = this.k;
        if (roundedTextView2 == null) {
            kotlin.jvm.internal.i.o("confirmBtn");
            throw null;
        }
        roundedTextView2.setBackgroundColor(vw.d.a(this.b));
        RoundedTextView roundedTextView3 = this.k;
        if (roundedTextView3 == null) {
            kotlin.jvm.internal.i.o("confirmBtn");
            throw null;
        }
        roundedTextView3.setOnClickListener(new com.alibaba.aliexpresshd.home.splash.x(this, 3));
        AppCompatTextView appCompatTextView = this.m;
        if (appCompatTextView == null) {
            kotlin.jvm.internal.i.o("iconClose");
            throw null;
        }
        appCompatTextView.setOnClickListener(new com.alibaba.global.payment.ui.widgets.q(this, 2));
        H2().setText(this.e);
        TextView textView2 = this.i;
        if (textView2 == null) {
            kotlin.jvm.internal.i.o("subtitleView");
            throw null;
        }
        textView2.setText(this.f);
        if (com.aliexpress.service.utils.a.p(com.aidc.immortal.a.a)) {
            H2().setTextDirection(4);
            TextView textView3 = this.i;
            if (textView3 == null) {
                kotlin.jvm.internal.i.o("subtitleView");
                throw null;
            }
            textView3.setTextDirection(4);
        } else {
            H2().setTextDirection(3);
            TextView textView4 = this.i;
            if (textView4 == null) {
                kotlin.jvm.internal.i.o("subtitleView");
                throw null;
            }
            textView4.setTextDirection(3);
        }
        te.g gVarN = te.g.n();
        RoundedImageView roundedImageView = this.l;
        if (roundedImageView == null) {
            kotlin.jvm.internal.i.o("backgroundImageView");
            throw null;
        }
        RequestParams requestParamsW0 = RequestParams.p().O0(this.a).w0(PainterScaleType.FIT_XY);
        RoundedImageView roundedImageView2 = this.l;
        if (roundedImageView2 == null) {
            kotlin.jvm.internal.i.o("backgroundImageView");
            throw null;
        }
        RequestParams requestParamsS0 = requestParamsW0.S0(roundedImageView2.getWidth());
        RoundedImageView roundedImageView3 = this.l;
        if (roundedImageView3 == null) {
            kotlin.jvm.internal.i.o("backgroundImageView");
            throw null;
        }
        gVarN.q(roundedImageView, requestParamsS0.P(roundedImageView3.getHeight()));
        G2().setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView recyclerViewG2 = G2();
        JSONArray jSONArray = this.d;
        kotlin.jvm.internal.i.f(jSONArray, PhotoPickerActivity.PHOTO_PICKER_LIST);
        a aVar = new a();
        aVar.a = jSONArray;
        recyclerViewG2.setAdapter(aVar);
    }
}
