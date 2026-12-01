package com.alibaba.global.payment.ui.viewholder2;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.pojo.IconTextData;
import com.alibaba.global.payment.ui.widgets.IconTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aeaicart.ui.CartPageFragment;
import com.aliexpress.android.aeaicart.ui.widget.BagsPopupManager;
import com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment;
import com.aliexpress.android.aesearch.srp.page.SearchResultFragment;
import com.aliexpress.android.aesearch.srp.share.SearchListCoordinator;
import com.aliexpress.android.aesearch.srp.share.viewmodel.SearchListViewModel;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.moduleaisku.ui.AISkuAHEAdapterDelegate;
import com.aliexpress.component.photopicker.pop.PhotoPickerDialogFragment;
import com.aliexpress.module.global.payment.floor.viewhoder2.AEPaymentBillingAddressViewHolder;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/FastPaymentMethodListViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewmodel/b;", "a", "b", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFastPaymentMethodListViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FastPaymentMethodListViewHolder.kt\ncom/alibaba/global/payment/ui/viewholder2/FastPaymentMethodListViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Context.kt\ncom/alibaba/global/payment/ui/utils/ContextKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,115:1\n1855#2,2:116\n13#3,8:118\n1#4:126\n*S KotlinDebug\n*F\n+ 1 FastPaymentMethodListViewHolder.kt\ncom/alibaba/global/payment/ui/viewholder2/FastPaymentMethodListViewHolder\n*L\n83#1:116,2\n52#1:118,8\n*E\n"})
public final class FastPaymentMethodListViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<com.alibaba.global.payment.ui.viewmodel.b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final TextView f11362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final TextView f11363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final TextView f11364e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final LinearLayout f11365f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final ImageButton f11366g;

    public static final class a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1243532731")) {
                return (hk.a) iSurgeon.surgeon$dispatch("-1243532731", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "fastPaymentMethodList")) {
                return new com.alibaba.global.payment.ui.viewmodel.b(iDMComponent);
            }
            return null;
        }
    }

    public static final class b extends PaymentBaseComponent<com.alibaba.global.payment.ui.viewmodel.b> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "688244342")) {
                return (FastPaymentMethodListViewHolder) iSurgeon.surgeon$dispatch("688244342", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new FastPaymentMethodListViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131559157, viewGroup, viewGroup, "from(parent.context)\n   …iewholder, parent, false)", false));
        }
    }

    public FastPaymentMethodListViewHolder(@NotNull View view) {
        super(view, 0);
        View viewFindViewById = view.findViewById(2131363361);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.…ayment_method_list_title)");
        this.f11362c = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131363359);
        kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.…nt_method_list_sub_title)");
        this.f11363d = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131363356);
        kotlin.jvm.internal.i.e(viewFindViewById3, "itemView.findViewById(R.…_method_list_description)");
        this.f11364e = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(2131363360);
        kotlin.jvm.internal.i.e(viewFindViewById4, "itemView.findViewById(R.…thod_list_tips_container)");
        this.f11365f = (LinearLayout) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(2131363357);
        kotlin.jvm.internal.i.e(viewFindViewById5, "itemView.findViewById(R.…t_method_list_paypal_btn)");
        this.f11366g = (ImageButton) viewFindViewById5;
    }

    public static void U(FastPaymentMethodListViewHolder fastPaymentMethodListViewHolder, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "261847762")) {
            iSurgeon.surgeon$dispatch("261847762", new Object[]{fastPaymentMethodListViewHolder, view});
            return;
        }
        com.alibaba.global.payment.ui.viewmodel.b bVar = (com.alibaba.global.payment.ui.viewmodel.b) fastPaymentMethodListViewHolder.f11179b;
        if (bVar != null) {
            Context context = fastPaymentMethodListViewHolder.itemView.getContext();
            kotlin.jvm.internal.i.e(context, "itemView.context");
            while (!(context instanceof FragmentActivity)) {
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
                if (context == null) {
                    context = null;
                    break;
                }
            }
            bVar.a1((Activity) context);
        }
    }

    public static void V(FastPaymentMethodListViewHolder fastPaymentMethodListViewHolder, com.alibaba.global.payment.ui.viewmodel.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "64403033")) {
            iSurgeon.surgeon$dispatch("64403033", new Object[]{fastPaymentMethodListViewHolder, aVar});
            return;
        }
        if (aVar != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "445256106")) {
                iSurgeon2.surgeon$dispatch("445256106", new Object[]{fastPaymentMethodListViewHolder, aVar});
                return;
            }
            String strE = aVar.e();
            int i10 = (strE == null || strE.length() == 0) ? 8 : 0;
            TextView textView = fastPaymentMethodListViewHolder.f11362c;
            textView.setVisibility(i10);
            textView.setText(aVar.e());
            String strC = aVar.c();
            int i11 = (strC == null || strC.length() == 0) ? 8 : 0;
            TextView textView2 = fastPaymentMethodListViewHolder.f11363d;
            textView2.setVisibility(i11);
            textView2.setText(aVar.c());
            String strA = aVar.a();
            int i12 = (strA == null || strA.length() == 0) ? 8 : 0;
            TextView textView3 = fastPaymentMethodListViewHolder.f11364e;
            textView3.setVisibility(i12);
            textView3.setText(aVar.a());
            List<com.alibaba.global.payment.ui.viewmodel.c> listD = aVar.d();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "911558464")) {
                iSurgeon3.surgeon$dispatch("911558464", new Object[]{fastPaymentMethodListViewHolder, listD});
            } else {
                LinearLayout linearLayout = fastPaymentMethodListViewHolder.f11365f;
                linearLayout.removeAllViews();
                linearLayout.setVisibility(listD.isEmpty() ? 8 : 0);
                for (com.alibaba.global.payment.ui.viewmodel.c cVar : listD) {
                    Context context = fastPaymentMethodListViewHolder.itemView.getContext();
                    kotlin.jvm.internal.i.e(context, "itemView.context");
                    IconTextView iconTextView = new IconTextView(context, null, 0, 6, null);
                    IconTextData iconTextData = new IconTextData();
                    iconTextData.iconUrl = cVar.a();
                    iconTextData.text = cVar.b();
                    iconTextData.textSize = 12.0d;
                    iconTextData.textColor = cVar.c();
                    iconTextData.iconWidth = 16;
                    iconTextData.iconHeight = 16;
                    IconTextView.bindData$default(iconTextView, iconTextData, null, 2, null);
                    linearLayout.addView(iconTextView);
                }
            }
            fastPaymentMethodListViewHolder.f11366g.setVisibility(aVar.b() ? 0 : 8);
        }
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        final int i10 = 0;
        com.alibaba.global.payment.ui.viewmodel.b bVar = (com.alibaba.global.payment.ui.viewmodel.b) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "974719385")) {
            iSurgeon.surgeon$dispatch("974719385", new Object[]{this, bVar});
            return;
        }
        kotlin.jvm.internal.i.f(bVar, "viewModel");
        bVar.Z0();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "956444652")) {
            iSurgeon2.surgeon$dispatch("956444652", new Object[]{this, bVar});
        } else {
            androidx.p002lifecycle.x owner = getOwner();
            if (owner != null) {
                bVar.Y0().f(owner, new androidx.p002lifecycle.f0() { // from class: com.alibaba.global.payment.ui.viewholder2.b
                    @Override // androidx.p002lifecycle.f0
                    public final void onChanged(Object obj) {
                        switch (i10) {
                            case 0:
                                FastPaymentMethodListViewHolder.V((FastPaymentMethodListViewHolder) this, (com.alibaba.global.payment.ui.viewmodel.a) obj);
                                break;
                            case 1:
                                CategoryFeedFragment.J2((CategoryFeedFragment) this, (kotlin.l) obj);
                                break;
                            case 2:
                                SearchListCoordinator.e((SearchListCoordinator) this, (SearchListViewModel.c) obj);
                                break;
                            default:
                                AEPaymentBillingAddressViewHolder.X((AEPaymentBillingAddressViewHolder) this, (Boolean) obj);
                                break;
                        }
                    }
                });
            }
        }
        this.f11366g.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.global.payment.ui.viewholder2.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i10) {
                    case 0:
                        FastPaymentMethodListViewHolder.U((FastPaymentMethodListViewHolder) this, view);
                        break;
                    case 1:
                        BagsPopupManager.c((CartPageFragment.showGuideStep.bubbleView.1) this, view);
                        break;
                    case 2:
                        SearchResultFragment.G2(view, (FragmentActivity) this);
                        break;
                    case 3:
                        AISkuAHEAdapterDelegate.AncSkuAHEViewHolder.r0((IGalaxyComponent) this, view);
                        break;
                    case 4:
                        com.aliexpress.android.order.ui.widget.v.E2((com.aliexpress.android.order.ui.widget.v) this, view);
                        break;
                    default:
                        ((PhotoPickerDialogFragment) this).E2(true);
                        break;
                }
            }
        });
        bVar.c1();
    }
}
