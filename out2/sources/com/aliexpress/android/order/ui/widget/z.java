package com.aliexpress.android.order.ui.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.types.AmountItem;
import com.aliexpress.android.order.types.SummaryData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/android/order/ui/widget/z;", "Lcom/aliexpress/android/order/ui/widget/v;", "<init>", "()V", "a", "b", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class z extends v {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a f = new a();

    @NotNull
    public SummaryData a = new SummaryData();

    @NotNull
    public final ArrayList b = new ArrayList();

    @NotNull
    public String c = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public String d = InitSecurityBridge.BLANK_STRING;
    public boolean e;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(@NotNull TextView textView, @NotNull TextView textView2, @Nullable Boolean bool) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-74312356")) {
                iSurgeon.surgeon$dispatch("-74312356", new Object[]{this, textView, textView2, bool});
                return;
            }
            kotlin.jvm.internal.i.f(textView, "titleView");
            kotlin.jvm.internal.i.f(textView2, "valueView");
            Typeface typeface = kotlin.jvm.internal.i.a(bool, Boolean.TRUE) ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT;
            textView.setTypeface(typeface);
            textView2.setTypeface(typeface);
        }

        public final void b(@Nullable TextView textView, @Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1783666892")) {
                iSurgeon.surgeon$dispatch("1783666892", new Object[]{this, textView, str});
                return;
            }
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            if (str == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
            textView.setText(Build.VERSION.SDK_INT >= 24 ? Html.fromHtml(str, 0) : Html.fromHtml(str));
        }

        @NotNull
        public final z c(@NotNull Bundle bundle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2136479436")) {
                return (z) iSurgeon.surgeon$dispatch("2136479436", new Object[]{this, bundle});
            }
            z zVar = new z();
            zVar.setArguments(bundle);
            return zVar;
        }

        @NotNull
        public final SummaryData d(@Nullable String str) {
            Object summaryData;
            String content;
            List<AmountItem> items;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1760309577")) {
                return (SummaryData) iSurgeon.surgeon$dispatch("-1760309577", new Object[]{this, str});
            }
            if (str == null || str.length() == 0) {
                com.aliexpress.service.utils.l.j("VatFeeDialog", "parseSummaryData json is null or empty", new Object[0]);
                return new SummaryData();
            }
            try {
                SummaryData summaryData2 = (SummaryData) JSON.parseObject(str, SummaryData.class);
                StringBuilder sb = new StringBuilder("parseSummaryData success: title=");
                String strC0 = null;
                sb.append(summaryData2 != null ? summaryData2.getTitle() : null);
                sb.append(", items=");
                sb.append((summaryData2 == null || (items = summaryData2.getItems()) == null) ? null : Integer.valueOf(items.size()));
                sb.append(", content=");
                if (summaryData2 != null && (content = summaryData2.getContent()) != null) {
                    strC0 = kotlin.text.x.c0(20, content);
                }
                sb.append(strC0);
                com.aliexpress.service.utils.l.a("VatFeeDialog", sb.toString(), new Object[0]);
                if (summaryData2 == null) {
                    summaryData2 = new SummaryData();
                }
                summaryData = Result.constructor-impl(summaryData2);
            } catch (Throwable th) {
                summaryData = Result.constructor-impl(kotlin.g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(summaryData);
            if (th2 != null) {
                a aVar = z.f;
                try {
                    com.aliexpress.service.utils.l.c("VatFeeDialog", "parseSummaryData FAILED: " + th2.getMessage(), new Object[0]);
                    HashMap map = new HashMap();
                    map.put("print", th2.toString());
                    map.put("tag", "VatFee_parseSummaryData");
                    ke.i.u("OrderJSONParseError", map);
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th3) {
                    Result.constructor-impl(kotlin.g.a(th3));
                }
                summaryData = new SummaryData();
            }
            return (SummaryData) summaryData;
        }

        @NotNull
        public final String e(@NotNull AmountItem amountItem) {
            String strA;
            String currency;
            Double value;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1660399275")) {
                return (String) iSurgeon.surgeon$dispatch("-1660399275", new Object[]{this, amountItem});
            }
            String value2 = amountItem.getValue();
            if (value2 != null && !kotlin.text.w.E(value2)) {
                return value2;
            }
            AmountItem.Amount amount = amountItem.getAmount();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-173453350")) {
                strA = (String) iSurgeon2.surgeon$dispatch("-173453350", new Object[]{this, amount});
            } else {
                double dDoubleValue = (amount == null || (value = amount.getValue()) == null) ? 0.0d : value.doubleValue();
                String string = (amount == null || (currency = amount.getCurrency()) == null) ? null : kotlin.text.w.X(currency).toString();
                if (string == null) {
                    string = InitSecurityBridge.BLANK_STRING;
                }
                String str = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
                strA = string.length() == 0 ? str : ah1.e.a(' ', string, str);
            }
            return amountItem.getReduce() ? android.taobao.windvane.embed.a.c("- ", strA) : strA;
        }

        public final boolean f(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1777745603")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1777745603", new Object[]{this, str})).booleanValue();
            }
            return !(str == null || str.length() == 0);
        }
    }

    public static final class b extends RecyclerView.Adapter<a> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final LayoutInflater a;

        @NotNull
        public final ArrayList b;

        public static final class a extends RecyclerView.ViewHolder {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final TextView a;

            @NotNull
            public final TextView b;

            public a(@NotNull View view) {
                super(view);
                View viewFindViewById = view.findViewById(2131362048);
                kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.aeai_title)");
                this.a = (TextView) viewFindViewById;
                View viewFindViewById2 = view.findViewById(2131362071);
                kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.id.aeai_value)");
                this.b = (TextView) viewFindViewById2;
            }

            @NotNull
            public final TextView S() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "832188847") ? (TextView) iSurgeon.surgeon$dispatch("832188847", new Object[]{this}) : this.a;
            }

            @NotNull
            public final TextView T() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "152967926") ? (TextView) iSurgeon.surgeon$dispatch("152967926", new Object[]{this}) : this.b;
            }
        }

        public b(@NotNull LayoutInflater layoutInflater, @NotNull ArrayList arrayList) {
            kotlin.jvm.internal.i.f(arrayList, AHEWrapperView.DATA);
            this.a = layoutInflater;
            this.b = arrayList;
        }

        public final int getItemCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1146426941") ? ((Integer) iSurgeon.surgeon$dispatch("-1146426941", new Object[]{this})).intValue() : this.b.size();
        }

        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            a aVar = (a) viewHolder;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1764251120")) {
                iSurgeon.surgeon$dispatch("-1764251120", new Object[]{this, aVar, Integer.valueOf(i)});
                return;
            }
            kotlin.jvm.internal.i.f(aVar, "holder");
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return;
            }
            AmountItem amountItem = (AmountItem) arrayList.get(i);
            aVar.S().setText(amountItem.getTitle());
            TextView textViewT = aVar.T();
            a aVar2 = z.f;
            textViewT.setText(aVar2.e(amountItem));
            aVar2.a(aVar.S(), aVar.T(), amountItem.getHighlight());
        }

        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-764839706")) {
                return (a) iSurgeon.surgeon$dispatch("-764839706", new Object[]{this, viewGroup, Integer.valueOf(i)});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            View viewInflate = this.a.inflate(2131558616, viewGroup, false);
            kotlin.jvm.internal.i.e(viewInflate, "inflater.inflate(R.layou…list_item, parent, false)");
            return new a(viewInflate);
        }
    }

    public static void K2(z zVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2112318666")) {
            iSurgeon.surgeon$dispatch("2112318666", new Object[]{zVar, view});
        } else {
            kotlin.jvm.internal.i.f(zVar, "this$0");
            zVar.dismissAllowingStateLoss();
        }
    }

    @Override // com.aliexpress.android.order.ui.widget.v
    @Nullable
    public final View H2(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1561294613")) {
            return (View) iSurgeon.surgeon$dispatch("-1561294613", new Object[]{this, context});
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        View viewInflate = layoutInflaterFrom.inflate(2131558615, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(2131362047);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(2131362033);
        TextView textView2 = (TextView) viewInflate.findViewById(2131361996);
        if (textView != null) {
            String str = this.d;
            a aVar = f;
            if (aVar.f(str)) {
                aVar.b(textView, this.d);
                textView.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
        }
        if (recyclerViewFindViewById != null) {
            recyclerViewFindViewById.setAdapter(new b(layoutInflaterFrom, this.b));
        }
        if (textView2 != null) {
            textView2.setOnClickListener(new cm0.c(this, 3));
        }
        return viewInflate;
    }

    @Override // com.aliexpress.android.order.ui.widget.v
    @Nullable
    public final CharSequence J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1932819914") ? (CharSequence) iSurgeon.surgeon$dispatch("1932819914", new Object[]{this}) : this.c;
    }

    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1453825104")) {
            iSurgeon.surgeon$dispatch("-1453825104", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        SummaryData summaryDataD = f.d(arguments != null ? arguments.getString("om_data_for_dialog") : null);
        this.a = summaryDataD;
        String title = summaryDataD.getTitle();
        String str = InitSecurityBridge.BLANK_STRING;
        if (title == null) {
            title = InitSecurityBridge.BLANK_STRING;
        }
        this.c = title;
        String content = this.a.getContent();
        if (content != null) {
            str = content;
        }
        this.d = str;
        ArrayList arrayList = this.b;
        arrayList.clear();
        List<AmountItem> items = this.a.getItems();
        if (items != null) {
            arrayList.addAll(items);
        }
    }

    public final void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1836930515")) {
            iSurgeon.surgeon$dispatch("1836930515", new Object[]{this});
            return;
        }
        super/*androidx.fragment.app.Fragment*/.onResume();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-739342204")) {
            iSurgeon2.surgeon$dispatch("-739342204", new Object[]{this});
            return;
        }
        if (this.e) {
            return;
        }
        this.e = true;
        try {
            ke.f activity = getActivity();
            ke.f fVar = activity instanceof ke.f ? activity : null;
            String page = fVar != null ? fVar.getPage() : null;
            if (page == null) {
                page = "AEOrderMgrPriceInfoDialog";
            }
            ke.i.e(page, "AEOrderMgrPriceInfoDialog", "a1z65." + page + ".0.0", new HashMap());
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
