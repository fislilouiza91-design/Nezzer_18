package com.aliexpress.android.placeorder.ui.popup;

import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpresshd.home.manager.r0;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.apibase.pojo.Amount;
import com.aliexpress.common.util.CurrencyConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/popup/AmountSummaryDialogFragment;", "Lcom/aliexpress/android/placeorder/ui/popup/UseCouponDialogFragment;", "<init>", "()V", "AmountItem", "a", "SummaryData", "b", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class AmountSummaryDialogFragment extends UseCouponDialogFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public a l;

    @NotNull
    public final ArrayList m = new ArrayList();

    @NotNull
    public String n = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public String o = InitSecurityBridge.BLANK_STRING;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/popup/AmountSummaryDialogFragment$AmountItem;", "Ljava/io/Serializable;", "title", InitSecurityBridge.BLANK_STRING, "amount", "Lcom/aliexpress/common/apibase/pojo/Amount;", "reduce", InitSecurityBridge.BLANK_STRING, "highlight", "value", "(Ljava/lang/String;Lcom/aliexpress/common/apibase/pojo/Amount;ZLjava/lang/Boolean;Ljava/lang/String;)V", "getAmount", "()Lcom/aliexpress/common/apibase/pojo/Amount;", "setAmount", "(Lcom/aliexpress/common/apibase/pojo/Amount;)V", "getHighlight", "()Ljava/lang/Boolean;", "setHighlight", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getReduce", "()Z", "setReduce", "(Z)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getValue", "setValue", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class AmountItem implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private Amount amount;

        @Nullable
        private Boolean highlight;
        private boolean reduce;

        @Nullable
        private String title;

        @Nullable
        private String value;

        public AmountItem() {
            this(null, null, false, null, null, 31, null);
        }

        @Nullable
        public final Amount getAmount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1819202581") ? (Amount) iSurgeon.surgeon$dispatch("-1819202581", new Object[]{this}) : this.amount;
        }

        @Nullable
        public final Boolean getHighlight() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1626343465") ? (Boolean) iSurgeon.surgeon$dispatch("-1626343465", new Object[]{this}) : this.highlight;
        }

        public final boolean getReduce() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "173657178") ? ((Boolean) iSurgeon.surgeon$dispatch("173657178", new Object[]{this})).booleanValue() : this.reduce;
        }

        @Nullable
        public final String getTitle() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "37327402") ? (String) iSurgeon.surgeon$dispatch("37327402", new Object[]{this}) : this.title;
        }

        @Nullable
        public final String getValue() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1816888637") ? (String) iSurgeon.surgeon$dispatch("-1816888637", new Object[]{this}) : this.value;
        }

        public final void setAmount(@Nullable Amount amount) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1764934785")) {
                iSurgeon.surgeon$dispatch("-1764934785", new Object[]{this, amount});
            } else {
                this.amount = amount;
            }
        }

        public final void setHighlight(@Nullable Boolean bool) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-956111449")) {
                iSurgeon.surgeon$dispatch("-956111449", new Object[]{this, bool});
            } else {
                this.highlight = bool;
            }
        }

        public final void setReduce(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1862582090")) {
                iSurgeon.surgeon$dispatch("1862582090", new Object[]{this, Boolean.valueOf(z)});
            } else {
                this.reduce = z;
            }
        }

        public final void setTitle(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-646450292")) {
                iSurgeon.surgeon$dispatch("-646450292", new Object[]{this, str});
            } else {
                this.title = str;
            }
        }

        public final void setValue(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2002394643")) {
                iSurgeon.surgeon$dispatch("2002394643", new Object[]{this, str});
            } else {
                this.value = str;
            }
        }

        public AmountItem(@Nullable String str, @Nullable Amount amount, boolean z, @Nullable Boolean bool, @Nullable String str2) {
            this.title = str;
            this.amount = amount;
            this.reduce = z;
            this.highlight = bool;
            this.value = str2;
        }

        public /* synthetic */ AmountItem(String str, Amount amount, boolean z, Boolean bool, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : amount, (i & 4) != 0 ? false : z, (i & 8) != 0 ? Boolean.FALSE : bool, (i & 16) != 0 ? null : str2);
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/popup/AmountSummaryDialogFragment$SummaryData;", "Ljava/io/Serializable;", "title", InitSecurityBridge.BLANK_STRING, "content", "items", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/placeorder/ui/popup/AmountSummaryDialogFragment$AmountItem;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "getTitle", "setTitle", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class SummaryData implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private String content;

        @Nullable
        private List<AmountItem> items;

        @Nullable
        private String title;

        public SummaryData() {
            this(null, null, null, 7, null);
        }

        @Nullable
        public final String getContent() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-131889906") ? (String) iSurgeon.surgeon$dispatch("-131889906", new Object[]{this}) : this.content;
        }

        @Nullable
        public final List<AmountItem> getItems() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1340547132") ? (List) iSurgeon.surgeon$dispatch("1340547132", new Object[]{this}) : this.items;
        }

        @Nullable
        public final String getTitle() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "25597933") ? (String) iSurgeon.surgeon$dispatch("25597933", new Object[]{this}) : this.title;
        }

        public final void setContent(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1409873368")) {
                iSurgeon.surgeon$dispatch("-1409873368", new Object[]{this, str});
            } else {
                this.content = str;
            }
        }

        public final void setItems(@Nullable List<AmountItem> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "931382952")) {
                iSurgeon.surgeon$dispatch("931382952", new Object[]{this, list});
            } else {
                this.items = list;
            }
        }

        public final void setTitle(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1010063831")) {
                iSurgeon.surgeon$dispatch("-1010063831", new Object[]{this, str});
            } else {
                this.title = str;
            }
        }

        public SummaryData(@Nullable String str, @Nullable String str2, @Nullable List<AmountItem> list) {
            this.title = str;
            this.content = str2;
            this.items = list;
        }

        public /* synthetic */ SummaryData(String str, String str2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : list);
        }
    }

    public final class a extends RecyclerView.Adapter<b> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final LayoutInflater a;
        public final /* synthetic */ AmountSummaryDialogFragment b;

        public a(@NotNull AmountSummaryDialogFragment amountSummaryDialogFragment, LayoutInflater layoutInflater) {
            kotlin.jvm.internal.i.f(layoutInflater, "mInflater");
            this.b = amountSummaryDialogFragment;
            this.a = layoutInflater;
        }

        public final int getItemCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "570118049") ? ((Integer) iSurgeon.surgeon$dispatch("570118049", new Object[]{this})).intValue() : this.b.R2().size();
        }

        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            String localPriceViewNullZero;
            b bVar = (b) viewHolder;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-230523939")) {
                iSurgeon.surgeon$dispatch("-230523939", new Object[]{this, bVar, Integer.valueOf(i)});
                return;
            }
            kotlin.jvm.internal.i.f(bVar, "vh");
            AmountItem amountItem = this.b.R2().get(i);
            bVar.S().setText(amountItem.getTitle());
            if (TextUtils.isEmpty(amountItem.getValue())) {
                TextView textViewT = bVar.T();
                if (amountItem.getReduce()) {
                    localPriceViewNullZero = "- " + CurrencyConstants.getLocalPriceViewNullZero(amountItem.getAmount());
                } else {
                    localPriceViewNullZero = CurrencyConstants.getLocalPriceViewNullZero(amountItem.getAmount());
                }
                textViewT.setText(localPriceViewNullZero);
            } else {
                bVar.T().setText(amountItem.getValue());
            }
            boolean zA = kotlin.jvm.internal.i.a(amountItem.getHighlight(), Boolean.TRUE);
            bVar.S().setTypeface(zA ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
            bVar.T().setTypeface(zA ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        }

        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-631552903")) {
                return (b) iSurgeon.surgeon$dispatch("-631552903", new Object[]{this, viewGroup, Integer.valueOf(i)});
            }
            kotlin.jvm.internal.i.f(viewGroup, "root");
            View viewInflate = this.a.inflate(2131559515, viewGroup, false);
            kotlin.jvm.internal.i.e(viewInflate, "mInflater.inflate(R.layo…item_amount, root, false)");
            return new b(viewInflate);
        }
    }

    public static final class b extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final TextView a;

        @NotNull
        public final TextView b;

        public b(@NotNull View view) {
            super(view);
            View viewFindViewById = view.findViewById(2131366812);
            kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.title)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(2131368263);
            kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.id.value)");
            this.b = (TextView) viewFindViewById2;
        }

        @NotNull
        public final TextView S() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "96217668") ? (TextView) iSurgeon.surgeon$dispatch("96217668", new Object[]{this}) : this.a;
        }

        @NotNull
        public final TextView T() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-583003253") ? (TextView) iSurgeon.surgeon$dispatch("-583003253", new Object[]{this}) : this.b;
        }
    }

    public static void Q2(AmountSummaryDialogFragment amountSummaryDialogFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "975414981")) {
            iSurgeon.surgeon$dispatch("975414981", new Object[]{amountSummaryDialogFragment, view});
        } else {
            kotlin.jvm.internal.i.f(amountSummaryDialogFragment, "this$0");
            amountSummaryDialogFragment.dismiss();
        }
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.UseCouponDialogFragment
    @NotNull
    public final View N2(@NotNull LayoutInflater layoutInflater) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-664481369")) {
            return (View) iSurgeon.surgeon$dispatch("-664481369", new Object[]{this, layoutInflater});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "mInflater");
        View viewInflate = layoutInflater.inflate(2131559514, (ViewGroup) null);
        this.l = new a(this, layoutInflater);
        View viewFindViewById = viewInflate.findViewById(2131366583);
        kotlin.jvm.internal.i.e(viewFindViewById, "view.findViewById(R.id.subtitle)");
        TextView textView = (TextView) viewFindViewById;
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(2131365530);
        kotlin.jvm.internal.i.e(recyclerViewFindViewById, "view.findViewById(R.id.product_recyclerview)");
        RecyclerView recyclerView = recyclerViewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(2131362500);
        kotlin.jvm.internal.i.e(viewFindViewById2, "view.findViewById(R.id.btn_done)");
        if (this.o.length() > 0) {
            textView.setText(this.o);
            textView.setVisibility(0);
        }
        a aVar = this.l;
        if (aVar == null) {
            kotlin.jvm.internal.i.o("mAdapter");
            throw null;
        }
        recyclerView.setAdapter(aVar);
        viewFindViewById2.setOnClickListener(new r0(this, 1));
        return viewInflate;
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.UseCouponDialogFragment
    @NotNull
    public final String P2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "75380673") ? (String) iSurgeon.surgeon$dispatch("75380673", new Object[]{this}) : this.n;
    }

    @NotNull
    public final List<AmountItem> R2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1793995591") ? (List) iSurgeon.surgeon$dispatch("1793995591", new Object[]{this}) : this.m;
    }

    public void S2() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "89117498")) {
            iSurgeon.surgeon$dispatch("89117498", new Object[]{this});
            return;
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            ArrayList arrayList = this.m;
            arrayList.clear();
            try {
                SummaryData summaryData = (SummaryData) JSON.parseObject(arguments.getString("floatFragDataKey"), SummaryData.class);
                List<AmountItem> items = summaryData.getItems();
                if (items != null) {
                    arrayList.addAll(items);
                }
                String title = summaryData.getTitle();
                String str = InitSecurityBridge.BLANK_STRING;
                if (title == null) {
                    title = InitSecurityBridge.BLANK_STRING;
                }
                this.n = title;
                String content = summaryData.getContent();
                if (content != null) {
                    str = content;
                }
                this.o = str;
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Result.box-impl(obj);
        }
    }

    public final void T2(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-491246936")) {
            iSurgeon.surgeon$dispatch("-491246936", new Object[]{this, str});
        } else {
            this.o = str;
        }
    }

    public final void U2(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1752494214")) {
            iSurgeon.surgeon$dispatch("1752494214", new Object[]{this, str});
        } else {
            this.n = str;
        }
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.UseCouponDialogFragment, com.aliexpress.android.placeorder.ui.popup.POBaseDialogFragment
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1121531378")) {
            iSurgeon.surgeon$dispatch("-1121531378", new Object[]{this, bundle});
        } else {
            super.onCreate(bundle);
            S2();
        }
    }
}
