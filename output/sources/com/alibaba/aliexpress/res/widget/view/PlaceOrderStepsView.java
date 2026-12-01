package com.alibaba.aliexpress.res.widget.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.ktx.arch.AppKtKt;
import com.aliexpress.android.placeorder.ui.header.PlaceOrderHeaderView;
import com.aliexpress.service.utils.s;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.e;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0002)*B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R)\u0010\u001c\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u00160\u00160\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR)\u0010\u001f\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u00160\u00160\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR#\u0010$\u001a\n \u0017*\u0004\u0018\u00010 0 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0019\u001a\u0004\b\"\u0010#R!\u0010(\u001a\b\u0012\u0004\u0012\u00020\n0\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u0019\u001a\u0004\b&\u0010'¨\u0006+"}, d2 = {"Lcom/alibaba/aliexpress/res/widget/view/PlaceOrderStepsView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "type", "Lkotlin/l;", "setCustomType", "(Ljava/lang/String;)V", "Lcom/alibaba/aliexpress/res/widget/view/PlaceOrderStepsView$StepMode;", "mode", "Lcom/alibaba/aliexpress/res/widget/view/PlaceOrderStepsView$Step;", "step", "setStep", "(Lcom/alibaba/aliexpress/res/widget/view/PlaceOrderStepsView$StepMode;Lcom/alibaba/aliexpress/res/widget/view/PlaceOrderStepsView$Step;)V", "", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "f", "Lkotlin/e;", "getTitleTvs", "()[Landroid/widget/TextView;", "titleTvs", "g", "getSequenceTvs", "sequenceTvs", "Landroid/widget/ProgressBar;", "h", "getStepProgress", "()Landroid/widget/ProgressBar;", "stepProgress", "i", "getTextFields", "()[Ljava/lang/String;", "textFields", "Step", "StepMode", "res-common_release"}, k = 1, mv = {1, 4, 2})
public final class PlaceOrderStepsView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public StepMode f10213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Step f10214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f10215e;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final e titleTvs;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final e sequenceTvs;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final e stepProgress;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final e textFields;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public HashMap f10220j;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/alibaba/aliexpress/res/widget/view/PlaceOrderStepsView$Step;", "", "(Ljava/lang/String;I)V", "STEP_ADD_ADDRESS", "STEP_CONFIRM_ORDER", "STEP_PAY", "res-common_release"}, k = 1, mv = {1, 4, 2})
    public enum Step {
        STEP_ADD_ADDRESS,
        STEP_CONFIRM_ORDER,
        STEP_PAY
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/alibaba/aliexpress/res/widget/view/PlaceOrderStepsView$StepMode;", "", "(Ljava/lang/String;I)V", PlaceOrderHeaderView.STEP_MODE_TWO, PlaceOrderHeaderView.STEP_MODE_THREE, "res-common_release"}, k = 1, mv = {1, 4, 2})
    public enum StepMode {
        STEP_MODE_TWO,
        STEP_MODE_THREE
    }

    @JvmOverloads
    public PlaceOrderStepsView(@NotNull Context context) {
        this(context, null, 0, 6, null);
    }

    private final TextView[] getSequenceTvs() {
        return (TextView[]) this.sequenceTvs.getValue();
    }

    private final ProgressBar getStepProgress() {
        return (ProgressBar) this.stepProgress.getValue();
    }

    private final String[] getTextFields() {
        return (String[]) this.textFields.getValue();
    }

    private final TextView[] getTitleTvs() {
        return (TextView[]) this.titleTvs.getValue();
    }

    public void _$_clearFindViewByIdCache() {
        HashMap map = this.f10220j;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i12) {
        if (this.f10220j == null) {
            this.f10220j = new HashMap();
        }
        View view = (View) this.f10220j.get(Integer.valueOf(i12));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i12);
        this.f10220j.put(Integer.valueOf(i12), viewFindViewById);
        return viewFindViewById;
    }

    public final void a(TextView textView, TextView textView2) {
        int iHashCode;
        textView.setText("");
        Resources resources = getResources();
        String str = this.f10215e;
        textView.setBackground(resources.getDrawable((str != null && ((iHashCode = str.hashCode()) == 2718 ? str.equals("US") : iHashCode == 3742 && str.equals("us"))) ? 2131231307 : 2131231304));
        textView.setTextColor(getResources().getColor(2131101134));
        textView2.setTextColor(getResources().getColor(2131099910));
    }

    public final void b(TextView textView, TextView textView2) {
        int iHashCode;
        Resources resources = getResources();
        String str = this.f10215e;
        textView.setBackground(resources.getDrawable((str != null && ((iHashCode = str.hashCode()) == 2718 ? str.equals("US") : iHashCode == 3742 && str.equals("us"))) ? 2131231303 : 2131231299));
        textView.setTextColor(getResources().getColor(2131101134));
        textView2.setTextColor(getResources().getColor(2131099910));
    }

    public final void setCustomType(@Nullable String type) {
        if (i.a(type, this.f10215e)) {
            return;
        }
        this.f10215e = type;
        if ("us".equalsIgnoreCase(type)) {
            ProgressBar stepProgress = getStepProgress();
            i.e(stepProgress, "stepProgress");
            stepProgress.setProgressTintList(ColorStateList.valueOf(Color.parseColor("#D3031C")));
        }
        setStep(this.f10213c, this.f10214d);
    }

    public final void setStep(@NotNull StepMode mode, @NotNull Step step) {
        i.f(mode, "mode");
        i.f(step, "step");
        TextView[] titleTvs = getTitleTvs();
        int length = titleTvs.length;
        int i12 = 0;
        int i13 = 0;
        while (i12 < length) {
            TextView it = titleTvs[i12];
            i.e(it, "it");
            it.setVisibility(0);
            it.setTextColor(getResources().getColor(2131099930));
            it.setText(getTextFields()[i13]);
            i12++;
            i13++;
        }
        int i14 = 0;
        for (TextView textView : getSequenceTvs()) {
            i14++;
            i.e(textView, "textView");
            textView.setVisibility(0);
            textView.setText(String.valueOf(i14));
            textView.setBackground(getResources().getDrawable(2131231298));
        }
        ProgressBar stepProgress = getStepProgress();
        i.e(stepProgress, "stepProgress");
        stepProgress.setProgress(0);
        int i15 = a.f10229c[mode.ordinal()];
        int i16 = this.f10211a;
        int i17 = this.f10212b;
        if (i15 == 1) {
            getTitleTvs()[i17].setText(getTextFields()[i17]);
        } else if (i15 == 2) {
            getTitleTvs()[i17].setText(2131890253);
            TextView textView2 = getSequenceTvs()[i17];
            i.e(textView2, "sequenceTvs[RIGHT]");
            textView2.setText("2");
            TextView textView3 = getTitleTvs()[i16];
            i.e(textView3, "titleTvs[CENTER]");
            textView3.setVisibility(4);
            TextView textView4 = getSequenceTvs()[i16];
            i.e(textView4, "sequenceTvs[CENTER]");
            textView4.setVisibility(4);
        }
        this.f10213c = mode;
        if (StepMode.STEP_MODE_THREE == mode) {
            int i18 = a.f10227a[step.ordinal()];
            if (i18 == 1) {
                TextView textView5 = getSequenceTvs()[0];
                i.e(textView5, "sequenceTvs[LEFT]");
                TextView textView6 = getTitleTvs()[0];
                i.e(textView6, "titleTvs[LEFT]");
                b(textView5, textView6);
            } else if (i18 == 2) {
                TextView textView7 = getSequenceTvs()[0];
                i.e(textView7, "sequenceTvs[LEFT]");
                TextView textView8 = getTitleTvs()[0];
                i.e(textView8, "titleTvs[LEFT]");
                a(textView7, textView8);
                TextView textView9 = getSequenceTvs()[i16];
                i.e(textView9, "sequenceTvs[CENTER]");
                TextView textView10 = getTitleTvs()[i16];
                i.e(textView10, "titleTvs[CENTER]");
                b(textView9, textView10);
                ProgressBar stepProgress2 = getStepProgress();
                i.e(stepProgress2, "stepProgress");
                stepProgress2.setProgress(50);
            } else if (i18 == 3) {
                TextView textView11 = getSequenceTvs()[0];
                i.e(textView11, "sequenceTvs[LEFT]");
                TextView textView12 = getTitleTvs()[0];
                i.e(textView12, "titleTvs[LEFT]");
                a(textView11, textView12);
                TextView textView13 = getSequenceTvs()[i16];
                i.e(textView13, "sequenceTvs[CENTER]");
                TextView textView14 = getTitleTvs()[i16];
                i.e(textView14, "titleTvs[CENTER]");
                a(textView13, textView14);
                TextView textView15 = getSequenceTvs()[i17];
                i.e(textView15, "sequenceTvs[RIGHT]");
                TextView textView16 = getTitleTvs()[i17];
                i.e(textView16, "titleTvs[RIGHT]");
                b(textView15, textView16);
                ProgressBar stepProgress3 = getStepProgress();
                i.e(stepProgress3, "stepProgress");
                stepProgress3.setProgress(100);
            }
        } else {
            int i19 = a.f10228b[step.ordinal()];
            if (i19 == 1) {
                TextView textView17 = getSequenceTvs()[0];
                i.e(textView17, "sequenceTvs[LEFT]");
                TextView textView18 = getTitleTvs()[0];
                i.e(textView18, "titleTvs[LEFT]");
                b(textView17, textView18);
            } else if (i19 == 2) {
                TextView textView19 = getSequenceTvs()[0];
                i.e(textView19, "sequenceTvs[LEFT]");
                TextView textView20 = getTitleTvs()[0];
                i.e(textView20, "titleTvs[LEFT]");
                a(textView19, textView20);
                TextView textView21 = getSequenceTvs()[i17];
                i.e(textView21, "sequenceTvs[RIGHT]");
                TextView textView22 = getTitleTvs()[i17];
                i.e(textView22, "titleTvs[RIGHT]");
                b(textView21, textView22);
                ProgressBar stepProgress4 = getStepProgress();
                i.e(stepProgress4, "stepProgress");
                stepProgress4.setProgress(100);
            }
        }
        this.f10214d = step;
    }

    @JvmOverloads
    public PlaceOrderStepsView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ PlaceOrderStepsView(Context context, AttributeSet attributeSet, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PlaceOrderStepsView(@NotNull final Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        i.f(context, "context");
        this.f10211a = 1;
        this.f10212b = 2;
        this.f10213c = StepMode.STEP_MODE_THREE;
        this.f10214d = Step.STEP_ADD_ADDRESS;
        this.titleTvs = AppKtKt.a(new kv1.a<TextView[]>() { // from class: com.alibaba.aliexpress.res.widget.view.PlaceOrderStepsView$titleTvs$2
            {
                super(0);
            }

            @Override // kv1.a
            @NotNull
            public final TextView[] invoke() {
                return new TextView[]{(TextView) this.this$0.findViewById(2131368006), (TextView) this.this$0.findViewById(2131368007), (TextView) this.this$0.findViewById(2131368008)};
            }
        });
        this.sequenceTvs = AppKtKt.a(new kv1.a<TextView[]>() { // from class: com.alibaba.aliexpress.res.widget.view.PlaceOrderStepsView$sequenceTvs$2
            {
                super(0);
            }

            @Override // kv1.a
            @NotNull
            public final TextView[] invoke() {
                return new TextView[]{(TextView) this.this$0.findViewById(2131368000), (TextView) this.this$0.findViewById(2131368001), (TextView) this.this$0.findViewById(2131368002)};
            }
        });
        this.stepProgress = AppKtKt.a(new kv1.a<ProgressBar>() { // from class: com.alibaba.aliexpress.res.widget.view.PlaceOrderStepsView$stepProgress$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kv1.a
            public final ProgressBar invoke() {
                return (ProgressBar) this.this$0.findViewById(2131366538);
            }
        });
        View.inflate(context, 2131560475, this);
        this.textFields = AppKtKt.a(new kv1.a<String[]>() { // from class: com.alibaba.aliexpress.res.widget.view.PlaceOrderStepsView$textFields$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kv1.a
            @NotNull
            public final String[] invoke() {
                String string;
                String string2;
                String string3;
                JSONObject jSONObject = s.f39301a;
                if (jSONObject == null || (string = jSONObject.getString("step1Text")) == null) {
                    string = context.getString(2131890250);
                    i.e(string, "context.getString(R.stri…ceorder_step_add_address)");
                }
                JSONObject jSONObject2 = s.f39301a;
                if (jSONObject2 == null || (string2 = jSONObject2.getString("step2Text")) == null) {
                    string2 = context.getString(2131890252);
                    i.e(string2, "context.getString(R.stri…order_step_confirm_order)");
                }
                JSONObject jSONObject3 = s.f39301a;
                if (jSONObject3 == null || (string3 = jSONObject3.getString("step3Text")) == null) {
                    string3 = context.getString(2131890256);
                    i.e(string3, "context.getString(R.string.placeorder_step_pay)");
                }
                return new String[]{string, string2, string3};
            }
        });
    }
}
