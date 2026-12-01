package com.alibaba.global.payment.ui.widgets;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import com.alibaba.global.payment.sdk.pojo.RegexItemData;
import com.alibaba.global.payment.ui.viewholder2.PaymentBonusAreaViewHolder$openEditDialog$1$1$1;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.recommend.AddOnGridAdapter;
import com.aliexpress.android.aesearch.recommend.module.waterfall.compliance.ComplianceFloorHolder;
import com.aliexpress.module.view.im.ConvListClearTipDialogFragment;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/alibaba/global/payment/ui/widgets/p;", "Lik/c;", "<init>", "()V", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBonusEditDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BonusEditDialog.kt\ncom/alibaba/global/payment/ui/widgets/BonusEditDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,174:1\n1#2:175\n*E\n"})
public final class p extends ik.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public BonusChannel f12417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public PaymentBonusAreaViewHolder$openEditDialog$1$1$1 f12418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f12419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f12420f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f12421g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextView f12422h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View f12423i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public EditText f12424j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TextView f12425k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public TextView f12426l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public TextView f12427m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public TextView f12428n;

    public static final class a implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@Nullable Editable editable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-719413877")) {
                iSurgeon.surgeon$dispatch("-719413877", new Object[]{this, editable});
            } else {
                p.this.O2(editable);
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1619189144")) {
                iSurgeon.surgeon$dispatch("1619189144", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "208346680")) {
                iSurgeon.surgeon$dispatch("208346680", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
            }
        }
    }

    public static void I2(p pVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2143524731")) {
            iSurgeon.surgeon$dispatch("2143524731", new Object[]{pVar, view});
            return;
        }
        EditText editText = pVar.f12424j;
        if (editText == null) {
            kotlin.jvm.internal.i.o("etInput");
            throw null;
        }
        Double dM2 = pVar.M2(editText.getText().toString());
        if (dM2 != null) {
            double dDoubleValue = dM2.doubleValue();
            PaymentBonusAreaViewHolder$openEditDialog$1$1$1 paymentBonusAreaViewHolder$openEditDialog$1$1$1 = pVar.f12418d;
            if (paymentBonusAreaViewHolder$openEditDialog$1$1$1 != null) {
                paymentBonusAreaViewHolder$openEditDialog$1$1$1.invoke(Double.valueOf(dDoubleValue));
            }
        }
        pVar.dismiss();
    }

    public static void J2(p pVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "45940576")) {
            iSurgeon.surgeon$dispatch("45940576", new Object[]{pVar, view});
        } else {
            pVar.dismiss();
        }
    }

    public static void K2(p pVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "465457407")) {
            iSurgeon.surgeon$dispatch("465457407", new Object[]{pVar, view});
            return;
        }
        EditText editText = pVar.f12424j;
        if (editText == null) {
            kotlin.jvm.internal.i.o("etInput");
            throw null;
        }
        editText.setText(CodeInputView.EMPTY_TEXT);
        View view2 = pVar.f12423i;
        if (view2 == null) {
            kotlin.jvm.internal.i.o("editEmpty");
            throw null;
        }
        view2.setVisibility(8);
        TextView textView = pVar.f12425k;
        if (textView != null) {
            textView.setVisibility(4);
        } else {
            kotlin.jvm.internal.i.o("tvErrorTips");
            throw null;
        }
    }

    public static void L2(p pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-335540824")) {
            iSurgeon.surgeon$dispatch("-335540824", new Object[]{pVar});
            return;
        }
        EditText editText = pVar.f12424j;
        if (editText == null) {
            kotlin.jvm.internal.i.o("etInput");
            throw null;
        }
        editText.setSelection(editText.getText().length());
        com.alibaba.global.payment.ui.utils.p pVar2 = com.alibaba.global.payment.ui.utils.p.f11361a;
        EditText editText2 = pVar.f12424j;
        if (editText2 != null) {
            pVar2.d(editText2);
        } else {
            kotlin.jvm.internal.i.o("etInput");
            throw null;
        }
    }

    public final Double M2(String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1960070127")) {
            return (Double) iSurgeon.surgeon$dispatch("1960070127", new Object[]{this, str});
        }
        try {
            obj = Result.constructor-impl(Double.valueOf(Double.parseDouble(kotlin.text.w.X(str).toString())));
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        return (Double) obj;
    }

    public final void N2(@NotNull PaymentBonusAreaViewHolder$openEditDialog$1$1$1 paymentBonusAreaViewHolder$openEditDialog$1$1$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-856784160")) {
            iSurgeon.surgeon$dispatch("-856784160", new Object[]{this, paymentBonusAreaViewHolder$openEditDialog$1$1$1});
        } else {
            this.f12418d = paymentBonusAreaViewHolder$openEditDialog$1$1$1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f4  */
    public final void O2(Editable editable) {
        Pair pair;
        Context context;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1601845191")) {
            iSurgeon.surgeon$dispatch("-1601845191", new Object[]{this, editable});
            return;
        }
        if (editable == null || editable.length() == 0) {
            View view = this.f12423i;
            if (view == null) {
                kotlin.jvm.internal.i.o("editEmpty");
                throw null;
            }
            view.setVisibility(8);
            TextView textView = this.f12428n;
            if (textView != null) {
                textView.setEnabled(false);
                return;
            } else {
                kotlin.jvm.internal.i.o("submitBtn");
                throw null;
            }
        }
        View view2 = this.f12423i;
        if (view2 == null) {
            kotlin.jvm.internal.i.o("editEmpty");
            throw null;
        }
        view2.setVisibility(0);
        String string2 = editable.toString();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1740119717")) {
            pair = (Pair) iSurgeon2.surgeon$dispatch("1740119717", new Object[]{this, string2});
        } else {
            Double dM2 = M2(string2);
            BonusChannel bonusChannel = this.f12417c;
            if (bonusChannel == null || dM2 == null) {
                Boolean bool = Boolean.FALSE;
                context = getContext();
                if (context != null) {
                    string = context.getString(2131891225);
                } else {
                    string = null;
                }
                pair = new Pair(bool, string);
            } else {
                RegexItemData regexItemDataB = com.alibaba.global.payment.sdk.util.t.b(string2, bonusChannel.moneyFormatValidate);
                if (regexItemDataB != null) {
                    pair = new Pair(Boolean.FALSE, regexItemDataB.msg);
                } else {
                    BonusChannel bonusChannel2 = this.f12417c;
                    kotlin.jvm.internal.i.c(bonusChannel2);
                    BonusChannel.MoneyVO moneyVO = bonusChannel2.maxAmount;
                    Double d10 = moneyVO != null ? moneyVO.amount : null;
                    BonusChannel bonusChannel3 = this.f12417c;
                    kotlin.jvm.internal.i.c(bonusChannel3);
                    BonusChannel.MoneyVO moneyVO2 = bonusChannel3.minAmount;
                    Double d11 = moneyVO2 != null ? moneyVO2.amount : null;
                    if (d10 == null || d11 == null) {
                        Boolean bool2 = Boolean.FALSE;
                        context = getContext();
                        if (context != null) {
                            string = context.getString(2131891225);
                        } else {
                            string = null;
                        }
                        pair = new Pair(bool2, string);
                    } else if (dM2.doubleValue() < d11.doubleValue()) {
                        Boolean bool3 = Boolean.FALSE;
                        BonusChannel bonusChannel4 = this.f12417c;
                        kotlin.jvm.internal.i.c(bonusChannel4);
                        String string3 = bonusChannel4.amountRangeIllegalMinAmountMsg;
                        if (string3 == null) {
                            Context context2 = getContext();
                            string3 = context2 != null ? context2.getString(2131891225) : null;
                        }
                        pair = new Pair(bool3, string3);
                    } else if (dM2.doubleValue() > d10.doubleValue()) {
                        Boolean bool4 = Boolean.FALSE;
                        BonusChannel bonusChannel5 = this.f12417c;
                        kotlin.jvm.internal.i.c(bonusChannel5);
                        String string4 = bonusChannel5.amountRangeIllegalMaxAmountMsg;
                        if (string4 == null) {
                            Context context3 = getContext();
                            string4 = context3 != null ? context3.getString(2131891225) : null;
                        }
                        pair = new Pair(bool4, string4);
                    } else {
                        pair = new Pair(Boolean.TRUE, CodeInputView.EMPTY_TEXT);
                    }
                }
            }
        }
        if (((Boolean) pair.getFirst()).booleanValue()) {
            TextView textView2 = this.f12428n;
            if (textView2 == null) {
                kotlin.jvm.internal.i.o("submitBtn");
                throw null;
            }
            textView2.setEnabled(true);
            TextView textView3 = this.f12425k;
            if (textView3 != null) {
                textView3.setVisibility(4);
                return;
            } else {
                kotlin.jvm.internal.i.o("tvErrorTips");
                throw null;
            }
        }
        TextView textView4 = this.f12428n;
        if (textView4 == null) {
            kotlin.jvm.internal.i.o("submitBtn");
            throw null;
        }
        textView4.setEnabled(false);
        TextView textView5 = this.f12425k;
        if (textView5 == null) {
            kotlin.jvm.internal.i.o("tvErrorTips");
            throw null;
        }
        textView5.setText((CharSequence) pair.getSecond());
        TextView textView6 = this.f12425k;
        if (textView6 != null) {
            textView6.setVisibility(0);
        } else {
            kotlin.jvm.internal.i.o("tvErrorTips");
            throw null;
        }
    }

    @Override // ik.c
    public final void dismiss() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-92864088")) {
            iSurgeon.surgeon$dispatch("-92864088", new Object[]{this});
        } else {
            com.alibaba.global.payment.ui.utils.p.f11361a.c(getView());
            super.dismiss();
        }
    }

    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-842184393")) {
            iSurgeon.surgeon$dispatch("-842184393", new Object[]{this, bundle});
        } else {
            super/*androidx.fragment.app.n*/.onCreate(bundle);
            setStyle(0, 2131952013);
        }
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1031404051")) {
            return (View) iSurgeon.surgeon$dispatch("-1031404051", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        return layoutInflater.inflate(2131560347, (ViewGroup) null);
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "917454672")) {
            iSurgeon.surgeon$dispatch("917454672", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        View viewFindViewById = view.findViewById(2131361936);
        kotlin.jvm.internal.i.e(viewFindViewById, "view.findViewById(R.id.actionbar_flipper)");
        this.f12419e = viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131363583);
        kotlin.jvm.internal.i.e(viewFindViewById2, "view.findViewById(R.id.float_actionbar_back)");
        this.f12420f = viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131363584);
        kotlin.jvm.internal.i.e(viewFindViewById3, "view.findViewById(R.id.float_actionbar_close)");
        this.f12421g = viewFindViewById3;
        View viewFindViewById4 = view.findViewById(2131363586);
        kotlin.jvm.internal.i.e(viewFindViewById4, "view.findViewById(R.id.float_actionbar_title)");
        this.f12422h = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(2131363204);
        kotlin.jvm.internal.i.e(viewFindViewById5, "view.findViewById(R.id.edit_empty)");
        this.f12423i = viewFindViewById5;
        View viewFindViewById6 = view.findViewById(2131363288);
        kotlin.jvm.internal.i.e(viewFindViewById6, "view.findViewById(R.id.et_input)");
        this.f12424j = (EditText) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(2131367353);
        kotlin.jvm.internal.i.e(viewFindViewById7, "view.findViewById(R.id.tv_error_tips)");
        this.f12425k = (TextView) viewFindViewById7;
        View viewFindViewById8 = view.findViewById(2131368059);
        kotlin.jvm.internal.i.e(viewFindViewById8, "view.findViewById(R.id.tv_tips)");
        this.f12426l = (TextView) viewFindViewById8;
        View viewFindViewById9 = view.findViewById(2131362216);
        kotlin.jvm.internal.i.e(viewFindViewById9, "view.findViewById(R.id.amount_currency)");
        this.f12427m = (TextView) viewFindViewById9;
        View viewFindViewById10 = view.findViewById(2131366582);
        kotlin.jvm.internal.i.e(viewFindViewById10, "view.findViewById(R.id.submit_btn)");
        this.f12428n = (TextView) viewFindViewById10;
        View view2 = this.f12419e;
        if (view2 == null) {
            kotlin.jvm.internal.i.o("actionbarFlipper");
            throw null;
        }
        view2.setVisibility(8);
        View view3 = this.f12420f;
        if (view3 == null) {
            kotlin.jvm.internal.i.o("floatActionbarBack");
            throw null;
        }
        view3.setVisibility(8);
        View view4 = this.f12421g;
        if (view4 == null) {
            kotlin.jvm.internal.i.o("floatActionbarClose");
            throw null;
        }
        view4.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.global.payment.ui.widgets.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                switch (i10) {
                    case 0:
                        p.J2((p) this, view5);
                        break;
                    case 1:
                        ConvListClearTipDialogFragment.F2((ConvListClearTipDialogFragment) this, view5);
                        break;
                    case 2:
                        ru.a.S((AddOnGridAdapter.onBindViewHolder.1) this, view5);
                        break;
                    default:
                        ComplianceFloorHolder.T((ComplianceFloorHolder) this, view5);
                        break;
                }
            }
        });
        View view5 = this.f12423i;
        if (view5 == null) {
            kotlin.jvm.internal.i.o("editEmpty");
            throw null;
        }
        view5.setOnClickListener(new o(this, 0));
        Bundle arguments = getArguments();
        BonusChannel bonusChannel = (BonusChannel) (arguments != null ? arguments.getSerializable("bonusChannel") : null);
        this.f12417c = bonusChannel;
        if (bonusChannel != null) {
            TextView textView = this.f12422h;
            if (textView == null) {
                kotlin.jvm.internal.i.o("floatActionbarTitle");
                throw null;
            }
            textView.setText(bonusChannel.title);
            TextView textView2 = this.f12427m;
            if (textView2 == null) {
                kotlin.jvm.internal.i.o("amountCurrency");
                throw null;
            }
            BonusChannel.StringMoneyVO stringMoneyVO = bonusChannel.amount;
            textView2.setText(stringMoneyVO != null ? stringMoneyVO.currencySymbol : null);
            TextView textView3 = this.f12426l;
            if (textView3 == null) {
                kotlin.jvm.internal.i.o("tvTips");
                throw null;
            }
            textView3.setText(bonusChannel.useBonusDialogTip);
            EditText editText = this.f12424j;
            if (editText == null) {
                kotlin.jvm.internal.i.o("etInput");
                throw null;
            }
            BonusChannel.StringMoneyVO stringMoneyVO2 = bonusChannel.amount;
            editText.setText(stringMoneyVO2 != null ? stringMoneyVO2.amount : null);
            EditText editText2 = this.f12424j;
            if (editText2 == null) {
                kotlin.jvm.internal.i.o("etInput");
                throw null;
            }
            editText2.postDelayed(new com.alibaba.aliexpress.android.search.core.pop.feedback.h(this, 1), 300L);
            TextView textView4 = this.f12428n;
            if (textView4 == null) {
                kotlin.jvm.internal.i.o("submitBtn");
                throw null;
            }
            textView4.setText(bonusChannel.useBonusDialogButton);
            EditText editText3 = this.f12424j;
            if (editText3 == null) {
                kotlin.jvm.internal.i.o("etInput");
                throw null;
            }
            O2(editText3.getText());
            EditText editText4 = this.f12424j;
            if (editText4 == null) {
                kotlin.jvm.internal.i.o("etInput");
                throw null;
            }
            editText4.addTextChangedListener(new a());
        }
        TextView textView5 = this.f12428n;
        if (textView5 == null) {
            kotlin.jvm.internal.i.o("submitBtn");
            throw null;
        }
        textView5.setOnClickListener(new com.alibaba.aliexpresshd.home.splash.x(this, 1));
        Dialog dialogH2 = H2();
        if (dialogH2 != null) {
            dialogH2.setCanceledOnTouchOutside(false);
        }
    }
}
