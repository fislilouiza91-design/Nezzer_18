package com.aliexpress.android.moduleaisku.ui.view;

import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.ui.n;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.aliexpress.module.product.service.pojo.ProductDetail;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.s;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/view/AISkuCountrySizeTypeFragment;", "Lcom/google/android/material/bottomsheet/i;", "<init>", "()V", "a", "CountryListItem", "b", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AISkuCountrySizeTypeFragment extends com.google.android.material.bottomsheet.i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a c = new a();

    @Nullable
    public JSONObject a;

    @Nullable
    public Lambda b;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final AISkuCountrySizeTypeFragment a(@NotNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "206307498")) {
                return (AISkuCountrySizeTypeFragment) iSurgeon.surgeon$dispatch("206307498", new Object[]{this, jSONObject});
            }
            Bundle bundle = new Bundle();
            bundle.putString("country_size_data_key", jSONObject.toString());
            AISkuCountrySizeTypeFragment aISkuCountrySizeTypeFragment = new AISkuCountrySizeTypeFragment();
            aISkuCountrySizeTypeFragment.setArguments(bundle);
            return aISkuCountrySizeTypeFragment;
        }
    }

    public final class b extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final TextView a;

        @NotNull
        public final View b;

        public b(@NotNull View view) {
            super(view);
            View viewFindViewById = view.findViewById(2131367224);
            kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.tv_country)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(2131363847);
            kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.id.ic_select)");
            this.b = viewFindViewById2;
        }

        public final void S(@NotNull CountryListItem countryListItem) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2062841799")) {
                iSurgeon.surgeon$dispatch("-2062841799", new Object[]{this, countryListItem});
                return;
            }
            kotlin.jvm.internal.i.f(countryListItem, "item");
            String str = countryListItem.getCountryItem().name;
            TextView textView = this.a;
            textView.setText(str);
            boolean check = countryListItem.getCheck();
            View view = this.b;
            if (check) {
                view.setVisibility(0);
                textView.setTypeface(Typeface.defaultFromStyle(1));
            } else {
                view.setVisibility(8);
                textView.setTypeface(Typeface.defaultFromStyle(0));
            }
        }
    }

    public static final class c extends BottomSheetBehavior.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ BottomSheetBehavior<FrameLayout> a;

        public c(BottomSheetBehavior<FrameLayout> bottomSheetBehavior) {
            this.a = bottomSheetBehavior;
        }

        public final void a(@NonNull @NotNull View view, float f) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1789934450")) {
                iSurgeon.surgeon$dispatch("1789934450", new Object[]{this, view, Float.valueOf(f)});
            } else {
                this.a.H(3);
            }
        }

        public final void b(@NonNull @NotNull View view, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1879643907")) {
                iSurgeon.surgeon$dispatch("1879643907", new Object[]{this, view, Integer.valueOf(i)});
            }
        }
    }

    public static final class d extends RecyclerView.Adapter<b> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final ArrayList a = new ArrayList();

        public d() {
        }

        public static void p(AISkuCountrySizeTypeFragment aISkuCountrySizeTypeFragment, CountryListItem countryListItem, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "73554283")) {
                iSurgeon.surgeon$dispatch("73554283", new Object[]{aISkuCountrySizeTypeFragment, countryListItem, view});
                return;
            }
            kotlin.jvm.internal.i.f(countryListItem, "$item");
            aISkuCountrySizeTypeFragment.dismiss();
            l<ProductDetail.CountryItem, kotlin.l> lVarG2 = aISkuCountrySizeTypeFragment.G2();
            if (lVarG2 != null) {
                lVarG2.invoke(countryListItem.getCountryItem());
            }
        }

        public final int getItemCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "935776139") ? ((Integer) iSurgeon.surgeon$dispatch("935776139", new Object[]{this})).intValue() : this.a.size();
        }

        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            b bVar = (b) viewHolder;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1087132647")) {
                iSurgeon.surgeon$dispatch("1087132647", new Object[]{this, bVar, Integer.valueOf(i)});
                return;
            }
            kotlin.jvm.internal.i.f(bVar, "holder");
            CountryListItem countryListItem = (CountryListItem) this.a.get(i);
            bVar.S(countryListItem);
            ((RecyclerView.ViewHolder) bVar).itemView.setOnClickListener(new n(AISkuCountrySizeTypeFragment.this, countryListItem, 1));
        }

        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-706790481")) {
                return (b) iSurgeon.surgeon$dispatch("-706790481", new Object[]{this, viewGroup, Integer.valueOf(i)});
            }
            View viewB = c8.a.b(2131559762, viewGroup, viewGroup, "parent", false);
            kotlin.jvm.internal.i.e(viewB, "itemView");
            return new b(viewB);
        }

        public final void q(@Nullable List<CountryListItem> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-848472271")) {
                iSurgeon.surgeon$dispatch("-848472271", new Object[]{this, list});
                return;
            }
            ArrayList arrayList = this.a;
            arrayList.clear();
            arrayList.addAll(list);
            notifyDataSetChanged();
        }
    }

    public static void F2(AISkuCountrySizeTypeFragment aISkuCountrySizeTypeFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "441274442")) {
            iSurgeon.surgeon$dispatch("441274442", new Object[]{aISkuCountrySizeTypeFragment, view});
        } else {
            aISkuCountrySizeTypeFragment.dismiss();
        }
    }

    @Nullable
    public final l<ProductDetail.CountryItem, kotlin.l> G2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "667186019") ? (l) iSurgeon.surgeon$dispatch("667186019", new Object[]{this}) : this.b;
    }

    public final void H2(@Nullable l<? super ProductDetail.CountryItem, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "936262931")) {
            iSurgeon.surgeon$dispatch("936262931", new Object[]{this, lVar});
        } else {
            this.b = (Lambda) lVar;
        }
    }

    public final void I2(@Nullable AppCompatActivity appCompatActivity, @NotNull FragmentManager fragmentManager) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1148401916")) {
            iSurgeon.surgeon$dispatch("-1148401916", new Object[]{this, appCompatActivity, fragmentManager, "country_size"});
            return;
        }
        if (appCompatActivity == null) {
            return;
        }
        try {
            if (!appCompatActivity.isFinishing() && !appCompatActivity.isDestroyed()) {
                show(fragmentManager, "country_size");
                obj = Result.constructor-impl(kotlin.l.a);
                Throwable th = Result.exceptionOrNull-impl(obj);
                if (th != null) {
                    com.aliexpress.service.utils.l.b("CountrySizeTypeFragment", "showSafely", th, new Object[0]);
                }
            }
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1966490837")) {
            return (View) iSurgeon.surgeon$dispatch("-1966490837", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        com.google.android.material.bottomsheet.h dialog = getDialog();
        com.google.android.material.bottomsheet.h hVar = dialog instanceof com.google.android.material.bottomsheet.h ? dialog : null;
        BottomSheetBehavior bottomSheetBehaviorC = hVar != null ? hVar.c() : null;
        if (bottomSheetBehaviorC != null) {
            bottomSheetBehaviorC.F(false);
            c cVar = new c(bottomSheetBehaviorC);
            ArrayList arrayList = bottomSheetBehaviorC.P;
            arrayList.clear();
            arrayList.add(cVar);
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.a = JSON.parseObject(arguments.getString("country_size_data_key"));
        }
        return layoutInflater.inflate(2131559072, viewGroup, false);
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "357404370")) {
            iSurgeon.surgeon$dispatch("357404370", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        JSONObject jSONObject = this.a;
        if (jSONObject == null) {
            return;
        }
        TextView textView = (TextView) view.findViewById(2131368062);
        TextView textView2 = (TextView) view.findViewById(2131367142);
        RecyclerView recyclerViewFindViewById = view.findViewById(2131366139);
        textView.setText(jSONObject.getString("title"));
        textView2.setText(jSONObject.getString("cancelText"));
        textView2.setOnClickListener(new be1.n(this, 2));
        d dVar = new d();
        recyclerViewFindViewById.setAdapter(dVar);
        try {
            List array = JSON.parseArray(jSONObject.getString("countryList"), ProductDetail.CountryItem.class);
            kotlin.jvm.internal.i.e(array, "parseArray(\n            …ss.java\n                )");
            List<ProductDetail.CountryItem> list = array;
            ArrayList arrayList = new ArrayList(s.m(list));
            for (ProductDetail.CountryItem countryItem : list) {
                kotlin.jvm.internal.i.e(countryItem, "it");
                arrayList.add(new CountryListItem(countryItem, kotlin.jvm.internal.i.a(jSONObject.getString("defaultCountry"), countryItem.name)));
            }
            dVar.q(arrayList);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/view/AISkuCountrySizeTypeFragment$CountryListItem;", "Ljava/io/Serializable;", "countryItem", "Lcom/aliexpress/module/product/service/pojo/ProductDetail$CountryItem;", "check", InitSecurityBridge.BLANK_STRING, "(Lcom/aliexpress/module/product/service/pojo/ProductDetail$CountryItem;Z)V", "getCheck", "()Z", "setCheck", "(Z)V", "getCountryItem", "()Lcom/aliexpress/module/product/service/pojo/ProductDetail$CountryItem;", "setCountryItem", "(Lcom/aliexpress/module/product/service/pojo/ProductDetail$CountryItem;)V", "component1", "component2", "copy", "equals", CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", InitSecurityBridge.BLANK_STRING, "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class CountryListItem implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private boolean check;

        @NotNull
        private ProductDetail.CountryItem countryItem;

        public CountryListItem(@NotNull ProductDetail.CountryItem countryItem, boolean z) {
            kotlin.jvm.internal.i.f(countryItem, "countryItem");
            this.countryItem = countryItem;
            this.check = z;
        }

        public static /* synthetic */ CountryListItem copy$default(CountryListItem countryListItem, ProductDetail.CountryItem countryItem, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                countryItem = countryListItem.countryItem;
            }
            if ((i & 2) != 0) {
                z = countryListItem.check;
            }
            return countryListItem.copy(countryItem, z);
        }

        @NotNull
        public final ProductDetail.CountryItem component1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-565611586") ? (ProductDetail.CountryItem) iSurgeon.surgeon$dispatch("-565611586", new Object[]{this}) : this.countryItem;
        }

        public final boolean component2() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "493243522") ? ((Boolean) iSurgeon.surgeon$dispatch("493243522", new Object[]{this})).booleanValue() : this.check;
        }

        @NotNull
        public final CountryListItem copy(@NotNull ProductDetail.CountryItem countryItem, boolean check) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1418348525")) {
                return (CountryListItem) iSurgeon.surgeon$dispatch("1418348525", new Object[]{this, countryItem, Boolean.valueOf(check)});
            }
            kotlin.jvm.internal.i.f(countryItem, "countryItem");
            return new CountryListItem(countryItem, check);
        }

        public boolean equals(@Nullable Object other) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "56058164")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("56058164", new Object[]{this, other})).booleanValue();
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof CountryListItem)) {
                return false;
            }
            CountryListItem countryListItem = (CountryListItem) other;
            return kotlin.jvm.internal.i.a(this.countryItem, countryListItem.countryItem) && this.check == countryListItem.check;
        }

        public final boolean getCheck() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "775487077") ? ((Boolean) iSurgeon.surgeon$dispatch("775487077", new Object[]{this})).booleanValue() : this.check;
        }

        @NotNull
        public final ProductDetail.CountryItem getCountryItem() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "991751037") ? (ProductDetail.CountryItem) iSurgeon.surgeon$dispatch("991751037", new Object[]{this}) : this.countryItem;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0 */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r1v4, types: [int] */
        public int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-854311701")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-854311701", new Object[]{this})).intValue();
            }
            int iHashCode = this.countryItem.hashCode() * 31;
            boolean z = this.check;
            return iHashCode + (z ? 1 : z);
        }

        public final void setCheck(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-180666105")) {
                iSurgeon.surgeon$dispatch("-180666105", new Object[]{this, Boolean.valueOf(z)});
            } else {
                this.check = z;
            }
        }

        public final void setCountryItem(@NotNull ProductDetail.CountryItem countryItem) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2091573747")) {
                iSurgeon.surgeon$dispatch("2091573747", new Object[]{this, countryItem});
            } else {
                kotlin.jvm.internal.i.f(countryItem, "<set-?>");
                this.countryItem = countryItem;
            }
        }

        @NotNull
        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1445488007")) {
                return (String) iSurgeon.surgeon$dispatch("-1445488007", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("CountryListItem(countryItem=");
            sb.append(this.countryItem);
            sb.append(", check=");
            return androidx.recyclerview.widget.c.c(sb, this.check, ')');
        }

        public /* synthetic */ CountryListItem(ProductDetail.CountryItem countryItem, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(countryItem, (i & 2) != 0 ? false : z);
        }
    }
}
