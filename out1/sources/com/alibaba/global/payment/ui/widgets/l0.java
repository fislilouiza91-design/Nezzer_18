package com.alibaba.global.payment.ui.widgets;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.felin.optional.dialog.MaterialDialog;
import com.alibaba.global.payment.ui.pojo.RightTip;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.ui.component.AISkuQuantityModifyView;
import com.aliexpress.android.moduleaisku.ui.picview.AISkuNewPicViewFragment;
import com.aliexpress.module.addon.anc.biz.components.promotion_title.ANCPopupPromotionWithTitleVH;
import com.aliexpress.module.cart.biz.components.uni_productitem.TaxInfoDialog;
import com.aliexpress.module.qrcode.guide.QRGuideDialogFragment;
import com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/alibaba/global/payment/ui/widgets/l0;", "Lik/c;", "<init>", "()V", "a", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInstallmentFeeDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InstallmentFeeDialog.kt\ncom/alibaba/global/payment/ui/widgets/InstallmentFeeDialog\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Ui.kt\ncom/alibaba/global/payment/ui/utils/UiKt\n*L\n1#1,161:1\n1855#2,2:162\n59#3:164\n52#3:165\n47#3:166\n39#3,3:167\n38#3:170\n*S KotlinDebug\n*F\n+ 1 InstallmentFeeDialog.kt\ncom/alibaba/global/payment/ui/widgets/InstallmentFeeDialog\n*L\n132#1:162,2\n152#1:164\n155#1:165\n155#1:166\n155#1:167,3\n155#1:170\n*E\n"})
public final class l0 extends ik.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public static final a f12372l = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public RightTip f12373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f12374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f12375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f12376f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f12377g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextView f12378h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LinearLayout f12379i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f12380j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TextView f12381k;

    @SourceDebugExtension({"SMAP\nInstallmentFeeDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InstallmentFeeDialog.kt\ncom/alibaba/global/payment/ui/widgets/InstallmentFeeDialog$Companion\n+ 2 Context.kt\ncom/alibaba/global/payment/ui/utils/ContextKt\n*L\n1#1,161:1\n13#2,8:162\n*S KotlinDebug\n*F\n+ 1 InstallmentFeeDialog.kt\ncom/alibaba/global/payment/ui/widgets/InstallmentFeeDialog$Companion\n*L\n41#1:162,8\n*E\n"})
    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        public final void a(@NotNull Context context, @NotNull RightTip rightTip) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1680688795")) {
                iSurgeon.surgeon$dispatch("1680688795", new Object[]{this, context, rightTip});
                return;
            }
            kotlin.jvm.internal.i.f(context, "context");
            kotlin.jvm.internal.i.f(rightTip, AHEScrollableLayout.MSG_PROPERTY_data);
            while (!(context instanceof FragmentActivity)) {
                try {
                    context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
                    if (context == null) {
                        context = null;
                        break;
                    }
                } catch (Throwable th2) {
                    Result.constructor-impl(kotlin.g.a(th2));
                    return;
                }
            }
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            if (fragmentActivity != null && !fragmentActivity.isDestroyed() && !fragmentActivity.isFinishing()) {
                FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                kotlin.jvm.internal.i.e(supportFragmentManager, "activity.supportFragmentManager");
                Object objB = supportFragmentManager.B("bonusChannel");
                if (objB instanceof l0) {
                    ((l0) objB).dismiss();
                }
                com.google.android.material.bottomsheet.i l0Var = new l0();
                Bundle bundle = new Bundle();
                bundle.putSerializable("feeData", rightTip);
                l0Var.setArguments(bundle);
                l0Var.show(supportFragmentManager, "bonusChannel");
                Result.constructor-impl(kotlin.l.a);
            }
        }
    }

    public static void I2(l0 l0Var, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-913367511")) {
            iSurgeon.surgeon$dispatch("-913367511", new Object[]{l0Var, view});
        } else {
            l0Var.dismiss();
        }
    }

    public static void J2(l0 l0Var, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "571688040")) {
            iSurgeon.surgeon$dispatch("571688040", new Object[]{l0Var, view});
        } else {
            l0Var.dismiss();
        }
    }

    @Override // ik.c
    public final void dismiss() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "397444310")) {
            iSurgeon.surgeon$dispatch("397444310", new Object[]{this});
        } else {
            com.alibaba.global.payment.ui.utils.p.f11361a.c(getView());
            super.dismiss();
        }
    }

    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1650235035")) {
            iSurgeon.surgeon$dispatch("-1650235035", new Object[]{this, bundle});
        } else {
            super/*androidx.fragment.app.n*/.onCreate(bundle);
            setStyle(0, 2131952013);
        }
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1187384575")) {
            return (View) iSurgeon.surgeon$dispatch("1187384575", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        return layoutInflater.inflate(2131560348, (ViewGroup) null);
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        String str;
        CharSequence charSequence;
        int i10 = 3;
        final int i11 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "785593726")) {
            iSurgeon.surgeon$dispatch("785593726", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        View viewFindViewById = view.findViewById(2131361936);
        kotlin.jvm.internal.i.e(viewFindViewById, "view.findViewById(R.id.actionbar_flipper)");
        this.f12374d = viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131363583);
        kotlin.jvm.internal.i.e(viewFindViewById2, "view.findViewById(R.id.float_actionbar_back)");
        this.f12375e = viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131363584);
        kotlin.jvm.internal.i.e(viewFindViewById3, "view.findViewById(R.id.float_actionbar_close)");
        this.f12376f = viewFindViewById3;
        View viewFindViewById4 = view.findViewById(2131363586);
        kotlin.jvm.internal.i.e(viewFindViewById4, "view.findViewById(R.id.float_actionbar_title)");
        this.f12377g = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(2131366582);
        kotlin.jvm.internal.i.e(viewFindViewById5, "view.findViewById(R.id.submit_btn)");
        this.f12378h = (TextView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(2131364784);
        kotlin.jvm.internal.i.e(viewFindViewById6, "view.findViewById(R.id.ll_plan_detail_container)");
        this.f12379i = (LinearLayout) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(2131366804);
        kotlin.jvm.internal.i.e(viewFindViewById7, "view.findViewById(R.id.tip_layout)");
        this.f12380j = viewFindViewById7;
        View viewFindViewById8 = view.findViewById(2131366807);
        kotlin.jvm.internal.i.e(viewFindViewById8, "view.findViewById(R.id.tip_tv)");
        this.f12381k = (TextView) viewFindViewById8;
        View view2 = this.f12374d;
        if (view2 == null) {
            kotlin.jvm.internal.i.o("actionbarFlipper");
            throw null;
        }
        view2.setVisibility(8);
        View view3 = this.f12375e;
        if (view3 == null) {
            kotlin.jvm.internal.i.o("floatActionbarBack");
            throw null;
        }
        view3.setVisibility(8);
        View view4 = this.f12376f;
        if (view4 == null) {
            kotlin.jvm.internal.i.o("floatActionbarClose");
            throw null;
        }
        view4.setOnClickListener(new com.alibaba.aliexpress.android.search.image.presenter.f(this, 1));
        TextView textView = this.f12378h;
        if (textView == null) {
            kotlin.jvm.internal.i.o("submitBtn");
            throw null;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.global.payment.ui.widgets.k0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                switch (i11) {
                    case 0:
                        l0.I2((l0) this, view5);
                        break;
                    case 1:
                        com.aliexpress.android.moduleaidetail.ui.toolbar.c.a((com.aliexpress.android.moduleaidetail.ui.toolbar.c) this, view5);
                        break;
                    case 2:
                        AISkuQuantityModifyView aISkuQuantityModifyView = (AISkuQuantityModifyView) this;
                        AISkuQuantityModifyView.b bVar = aISkuQuantityModifyView.j;
                        if (bVar == null || !bVar.b()) {
                            RelativeLayout relativeLayout = (RelativeLayout) View.inflate(aISkuQuantityModifyView.f, 2131560598, null);
                            EditText editText = (EditText) relativeLayout.findViewById(2131363278);
                            editText.addTextChangedListener(new com.aliexpress.android.moduleaisku.ui.component.d(aISkuQuantityModifyView, editText));
                            com.alibaba.felin.optional.dialog.b bVar2 = new com.alibaba.felin.optional.dialog.b(aISkuQuantityModifyView.f);
                            MaterialDialog.b bVar3 = bVar2.f10536a;
                            bVar3.h(2131888819);
                            bVar3.I = new com.aliexpress.android.moduleaisku.ui.component.f(aISkuQuantityModifyView, editText);
                            bVar2.h(relativeLayout);
                            bVar2.f(R.string.ok, new com.aliexpress.android.moduleaisku.ui.component.e(aISkuQuantityModifyView, editText));
                            com.aliexpress.service.utils.a.w(bVar2.i());
                            String str2 = aISkuQuantityModifyView.i;
                            if (str2 != null) {
                                ke.i.F(str2, "QuantityDialog", new HashMap());
                            }
                        }
                        break;
                    case 3:
                        OpenWalletVerifySMSCodeFragment.n3((OpenWalletVerifySMSCodeFragment) this, view5);
                        break;
                    case 4:
                        TaxInfoDialog.G2((TaxInfoDialog) this, view5);
                        break;
                    case 5:
                        ANCPopupPromotionWithTitleVH.VH.T((ANCPopupPromotionWithTitleVH.VH) this, view5);
                        break;
                    case 6:
                        AISkuNewPicViewFragment.H2((AISkuNewPicViewFragment) this, view5);
                        break;
                    default:
                        QRGuideDialogFragment.F2((QRGuideDialogFragment) this, view5);
                        break;
                }
            }
        });
        Bundle arguments = getArguments();
        RightTip rightTip = (RightTip) (arguments != null ? arguments.getSerializable("feeData") : null);
        this.f12373c = rightTip;
        if (rightTip != null) {
            TextView textView2 = this.f12377g;
            if (textView2 == null) {
                kotlin.jvm.internal.i.o("floatActionbarTitle");
                throw null;
            }
            textView2.setText(rightTip.getTitle());
            TextView textView3 = this.f12378h;
            if (textView3 == null) {
                kotlin.jvm.internal.i.o("submitBtn");
                throw null;
            }
            textView3.setText(rightTip.getBtnText());
            String tip = rightTip.getTip();
            if (tip == null || kotlin.text.w.E(tip)) {
                View view5 = this.f12380j;
                if (view5 == null) {
                    kotlin.jvm.internal.i.o("tipLayout");
                    throw null;
                }
                view5.setVisibility(8);
            } else {
                TextView textView4 = this.f12381k;
                if (textView4 == null) {
                    kotlin.jvm.internal.i.o("tipTv");
                    throw null;
                }
                textView4.setText(rightTip.getTip());
                View view6 = this.f12380j;
                if (view6 == null) {
                    kotlin.jvm.internal.i.o("tipLayout");
                    throw null;
                }
                view6.setVisibility(0);
            }
        }
        Dialog dialogH2 = H2();
        if (dialogH2 != null) {
            dialogH2.setCanceledOnTouchOutside(false);
        }
        RightTip rightTip2 = this.f12373c;
        List<RightTip> contentList = rightTip2 != null ? rightTip2.getContentList() : null;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1327571287")) {
            iSurgeon2.surgeon$dispatch("-1327571287", new Object[]{this, contentList});
            return;
        }
        List<RightTip> list = contentList;
        if (list == null || list.isEmpty()) {
            return;
        }
        LinearLayout linearLayout = this.f12379i;
        if (linearLayout == null) {
            kotlin.jvm.internal.i.o("ll_plan_detail_container");
            throw null;
        }
        linearLayout.removeAllViews();
        for (RightTip rightTip3 : contentList) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            LinearLayout linearLayout2 = this.f12379i;
            if (linearLayout2 == null) {
                kotlin.jvm.internal.i.o("ll_plan_detail_container");
                throw null;
            }
            View viewInflate = layoutInflaterFrom.inflate(2131560349, (ViewGroup) linearLayout2, false);
            ((TextView) viewInflate.findViewById(2131365464)).setText(rightTip3.getTitle());
            TextView textView5 = (TextView) viewInflate.findViewById(2131365462);
            String originalContent = rightTip3.getOriginalContent();
            String content = rightTip3.getContent();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-966967559")) {
                str = content;
                Object[] objArr = new Object[i10];
                objArr[0] = this;
                objArr[1] = originalContent;
                objArr[2] = content;
                charSequence = (CharSequence) iSurgeon3.surgeon$dispatch("-966967559", objArr);
            } else {
                if (content == null) {
                    str = CodeInputView.EMPTY_TEXT;
                }
                Context context = getContext();
                charSequence = str;
                charSequence = str;
                if (context != null && originalContent != null && !kotlin.text.w.E(originalContent)) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    com.alibaba.global.payment.ui.utils.l.a(spannableStringBuilder, originalContent, new StrikethroughSpan(), new ForegroundColorSpan(ContextCompat.b(context, 2131100281)));
                    if (str.length() > 0) {
                        charSequence = str;
                        com.alibaba.global.payment.ui.utils.l.b(spannableStringBuilder, (int) (TypedValue.applyDimension(1, 4, context.getResources().getDisplayMetrics()) + 0.5f));
                        spannableStringBuilder.append((CharSequence) str);
                    }
                    charSequence = str;
                    charSequence = spannableStringBuilder;
                }
            }
            charSequence = str;
            textView5.setText(charSequence);
            LinearLayout linearLayout3 = this.f12379i;
            if (linearLayout3 == null) {
                kotlin.jvm.internal.i.o("ll_plan_detail_container");
                throw null;
            }
            linearLayout3.addView(viewInflate);
            i10 = 3;
        }
    }
}
