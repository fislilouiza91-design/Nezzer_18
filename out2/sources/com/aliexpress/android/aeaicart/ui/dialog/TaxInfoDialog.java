package com.aliexpress.android.aeaicart.ui.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.dialog.base.CartBaseDialogFragment;
import com.aliexpress.android.aeaicart.ui.dialog.beans.ContentItem;
import com.aliexpress.android.aeaicart.ui.dialog.beans.DialogBean;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/dialog/TaxInfoDialog;", "Lcom/aliexpress/android/aeaicart/ui/dialog/base/CartBaseDialogFragment;", "<init>", "()V", "a", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TaxInfoDialog extends CartBaseDialogFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public DialogBean g;

    public static final class a extends RecyclerView.Adapter<C0029a> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final List<ContentItem> a;

        /* JADX INFO: renamed from: com.aliexpress.android.aeaicart.ui.dialog.TaxInfoDialog$a$a, reason: collision with other inner class name */
        public static final class C0029a extends RecyclerView.ViewHolder {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final TextView a;

            @NotNull
            public final TextView b;

            @NotNull
            public final View c;

            public C0029a(@NotNull View view) {
                super(view);
                View viewFindViewById = view.findViewById(2131366812);
                kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.title)");
                this.a = (TextView) viewFindViewById;
                View viewFindViewById2 = view.findViewById(2131362924);
                kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.id.content)");
                this.b = (TextView) viewFindViewById2;
                View viewFindViewById3 = view.findViewById(2131366905);
                kotlin.jvm.internal.i.e(viewFindViewById3, "itemView.findViewById(R.id.top_divider)");
                this.c = viewFindViewById3;
            }

            public final void S(@Nullable ContentItem contentItem, boolean z) {
                String str;
                String str2;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-942227779")) {
                    iSurgeon.surgeon$dispatch("-942227779", new Object[]{this, contentItem, Boolean.valueOf(z)});
                    return;
                }
                this.c.setVisibility(z ? 0 : 8);
                CharSequence charSequenceA = null;
                TextView textView = this.a;
                textView.setText((contentItem == null || (str2 = contentItem.title) == null) ? null : com.aliexpress.htmlspannable.a.a(textView, str2));
                TextView textView2 = this.b;
                if (contentItem != null && (str = contentItem.content) != null) {
                    charSequenceA = com.aliexpress.htmlspannable.a.a(textView2, str);
                }
                textView2.setText(charSequenceA);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull List<? extends ContentItem> list) {
            kotlin.jvm.internal.i.f(list, "priceLines");
            this.a = list;
        }

        public final int getItemCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-900784712") ? ((Integer) iSurgeon.surgeon$dispatch("-900784712", new Object[]{this})).intValue() : this.a.size();
        }

        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            C0029a c0029a = (C0029a) viewHolder;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "110043485")) {
                iSurgeon.surgeon$dispatch("110043485", new Object[]{this, c0029a, Integer.valueOf(i)});
            } else {
                kotlin.jvm.internal.i.f(c0029a, "holder");
                c0029a.S(this.a.get(i), i != 0);
            }
        }

        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-125708423")) {
                return (C0029a) iSurgeon.surgeon$dispatch("-125708423", new Object[]{this, viewGroup, Integer.valueOf(i)});
            }
            View viewB = c8.a.b(2131559484, viewGroup, viewGroup, "parent", false);
            kotlin.jvm.internal.i.e(viewB, "view");
            return new C0029a(viewB);
        }
    }

    public static void E2(TaxInfoDialog taxInfoDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1771742311")) {
            iSurgeon.surgeon$dispatch("1771742311", new Object[]{taxInfoDialog, view});
        } else {
            taxInfoDialog.dismissAllowingStateLoss();
        }
    }

    public static void F2(TaxInfoDialog taxInfoDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1951973752")) {
            iSurgeon.surgeon$dispatch("-1951973752", new Object[]{taxInfoDialog, view});
        } else {
            taxInfoDialog.dismissAllowingStateLoss();
        }
    }

    public static void G2(TaxInfoDialog taxInfoDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1380722519")) {
            iSurgeon.surgeon$dispatch("-1380722519", new Object[]{taxInfoDialog, view});
        } else {
            taxInfoDialog.dismissAllowingStateLoss();
        }
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1818443422") ? (String) iSurgeon.surgeon$dispatch("1818443422", new Object[]{this}) : "Cart";
    }

    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-310754182") ? (String) iSurgeon.surgeon$dispatch("-310754182", new Object[]{this}) : "cart";
    }

    public final void onCreate(@Nullable Bundle bundle) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-753620052")) {
            iSurgeon.surgeon$dispatch("-753620052", new Object[]{this, bundle});
            return;
        }
        super/*tf0.a*/.onCreate(bundle);
        setStyle(1, 2131952158);
        Bundle arguments = getArguments();
        if (arguments != null) {
            try {
                Serializable serializable = arguments.getSerializable("dialogData");
                obj = Result.constructor-impl(serializable instanceof DialogBean ? (DialogBean) serializable : null);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            this.g = (DialogBean) (Result.isFailure-impl(obj) ? null : obj);
        }
    }

    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1815721147")) {
            return (Dialog) iSurgeon.surgeon$dispatch("1815721147", new Object[]{this, bundle});
        }
        Dialog dialogOnCreateDialog = super/*androidx.fragment.app.n*/.onCreateDialog(bundle);
        kotlin.jvm.internal.i.e(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setWindowAnimations(2131952152);
        }
        return dialogOnCreateDialog;
    }

    @NotNull
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1188372568")) {
            return (View) iSurgeon.surgeon$dispatch("1188372568", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131559485, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(2131367294);
        DialogBean dialogBean = this.g;
        textView.setText((dialogBean == null || (str = dialogBean.tittle) == null) ? null : com.aliexpress.htmlspannable.a.a(textView, str));
        viewInflate.findViewById(2131362576).setOnClickListener(new com.alibaba.aliexpresshd.home.splash.x(this, 2));
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(2131363077);
        DialogBean dialogBean2 = this.g;
        List<ContentItem> list = dialogBean2 != null ? dialogBean2.content : null;
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        recyclerViewFindViewById.setAdapter(new a(list));
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext()));
        TextView textView2 = (TextView) viewInflate.findViewById(2131367733);
        DialogBean dialogBean3 = this.g;
        textView2.setText(dialogBean3 != null ? dialogBean3.buttonText : null);
        textView2.setOnClickListener(new com.alibaba.global.payment.ui.widgets.q(this, 1));
        viewInflate.findViewById(2131365268).setOnClickListener(new com.alibaba.global.payment.ui.widgets.r(this, 1));
        return viewInflate;
    }
}
