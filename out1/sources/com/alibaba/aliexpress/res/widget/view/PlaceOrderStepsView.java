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
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.aliexpress.android.ktx.arch.AppKtKt;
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
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0002)*B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R)\u0010\u001c\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u00160\u00160\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR)\u0010\u001f\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u00160\u00160\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR#\u0010$\u001a\n \u0017*\u0004\u0018\u00010 0 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0019\u001a\u0004\b\"\u0010#R!\u0010(\u001a\b\u0012\u0004\u0012\u00020\n0\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u0019\u001a\u0004\b&\u0010'¨\u0006+"}, d2 = {"Lcom/alibaba/aliexpress/res/widget/view/PlaceOrderStepsView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", CodeInputView.EMPTY_TEXT, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", CodeInputView.EMPTY_TEXT, "type", "Lkotlin/l;", "setCustomType", "(Ljava/lang/String;)V", "Lcom/alibaba/aliexpress/res/widget/view/PlaceOrderStepsView$StepMode;", "mode", "Lcom/alibaba/aliexpress/res/widget/view/PlaceOrderStepsView$Step;", "step", "setStep", "(Lcom/alibaba/aliexpress/res/widget/view/PlaceOrderStepsView$StepMode;Lcom/alibaba/aliexpress/res/widget/view/PlaceOrderStepsView$Step;)V", CodeInputView.EMPTY_TEXT, "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "f", "Lkotlin/e;", "getTitleTvs", "()[Landroid/widget/TextView;", "titleTvs", "g", "getSequenceTvs", "sequenceTvs", "Landroid/widget/ProgressBar;", AHESnapshotModel.KEY_H, "getStepProgress", "()Landroid/widget/ProgressBar;", "stepProgress", "i", "getTextFields", "()[Ljava/lang/String;", "textFields", "Step", "StepMode", "res-common_release"}, k = 1, mv = {1, 4, 2})
public final class PlaceOrderStepsView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public StepMode f8106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Step f8107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f8108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final e titleTvs;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final e sequenceTvs;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final e stepProgress;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final e textFields;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public HashMap f8113j;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/alibaba/aliexpress/res/widget/view/PlaceOrderStepsView$Step;", CodeInputView.EMPTY_TEXT, "(Ljava/lang/String;I)V", "STEP_ADD_ADDRESS", "STEP_CONFIRM_ORDER", "STEP_PAY", "res-common_release"}, k = 1, mv = {1, 4, 2})
    public enum Step {
        STEP_ADD_ADDRESS,
        STEP_CONFIRM_ORDER,
        STEP_PAY
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/alibaba/aliexpress/res/widget/view/PlaceOrderStepsView$StepMode;", CodeInputView.EMPTY_TEXT, "(Ljava/lang/String;I)V", "STEP_MODE_TWO", "STEP_MODE_THREE", "res-common_release"}, k = 1, mv = {1, 4, 2})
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
        HashMap map = this.f8113j;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i10) {
        if (this.f8113j == null) {
            this.f8113j = new HashMap();
        }
        View view = (View) this.f8113j.get(Integer.valueOf(i10));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i10);
        this.f8113j.put(Integer.valueOf(i10), viewFindViewById);
        return viewFindViewById;
    }

    public final void a(TextView textView, TextView textView2) {
        int iHashCode;
        textView.setText(CodeInputView.EMPTY_TEXT);
        Resources resources = getResources();
        String str = this.f8108e;
        textView.setBackground(resources.getDrawable((str != null && ((iHashCode = str.hashCode()) == 2718 ? str.equals("US") : iHashCode == 3742 && str.equals("us"))) ? 2131231307 : 2131231304));
        textView.setTextColor(getResources().getColor(2131101134));
        textView2.setTextColor(getResources().getColor(2131099910));
    }

    public final void b(TextView textView, TextView textView2) {
        int iHashCode;
        Resources resources = getResources();
        String str = this.f8108e;
        textView.setBackground(resources.getDrawable((str != null && ((iHashCode = str.hashCode()) == 2718 ? str.equals("US") : iHashCode == 3742 && str.equals("us"))) ? 2131231303 : 2131231299));
        textView.setTextColor(getResources().getColor(2131101134));
        textView2.setTextColor(getResources().getColor(2131099910));
    }

    public final void setCustomType(@Nullable String type) {
        if (i.a(type, this.f8108e)) {
            return;
        }
        this.f8108e = type;
        if ("us".equalsIgnoreCase(type)) {
            ProgressBar stepProgress = getStepProgress();
            i.e(stepProgress, "stepProgress");
            stepProgress.setProgressTintList(ColorStateList.valueOf(Color.parseColor("#D3031C")));
        }
        setStep(this.f8106c, this.f8107d);
    }

    public final void setStep(@NotNull StepMode mode, @NotNull Step step) {
        i.f(mode, "mode");
        i.f(step, "step");
        TextView[] titleTvs = getTitleTvs();
        int length = titleTvs.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            TextView textView = titleTvs[i10];
            i.e(textView, "it");
            textView.setVisibility(0);
            textView.setTextColor(getResources().getColor(2131099930));
            textView.setText(getTextFields()[i11]);
            i10++;
            i11++;
        }
        int i12 = 0;
        for (TextView textView2 : getSequenceTvs()) {
            i12++;
            i.e(textView2, "textView");
            textView2.setVisibility(0);
            textView2.setText(String.valueOf(i12));
            textView2.setBackground(getResources().getDrawable(2131231298));
        }
        ProgressBar stepProgress = getStepProgress();
        i.e(stepProgress, "stepProgress");
        stepProgress.setProgress(0);
        int i13 = a.f8122c[mode.ordinal()];
        int i14 = this.f8104a;
        int i15 = this.f8105b;
        if (i13 == 1) {
            getTitleTvs()[i15].setText(getTextFields()[i15]);
        } else if (i13 == 2) {
            getTitleTvs()[i15].setText(2131890253);
            TextView textView3 = getSequenceTvs()[i15];
            i.e(textView3, "sequenceTvs[RIGHT]");
            textView3.setText("2");
            TextView textView4 = getTitleTvs()[i14];
            i.e(textView4, "titleTvs[CENTER]");
            textView4.setVisibility(4);
            TextView textView5 = getSequenceTvs()[i14];
            i.e(textView5, "sequenceTvs[CENTER]");
            textView5.setVisibility(4);
        }
        this.f8106c = mode;
        if (StepMode.STEP_MODE_THREE == mode) {
            int i16 = a.f8120a[step.ordinal()];
            if (i16 == 1) {
                TextView textView6 = getSequenceTvs()[0];
                i.e(textView6, "sequenceTvs[LEFT]");
                TextView textView7 = getTitleTvs()[0];
                i.e(textView7, "titleTvs[LEFT]");
                b(textView6, textView7);
            } else if (i16 == 2) {
                TextView textView8 = getSequenceTvs()[0];
                i.e(textView8, "sequenceTvs[LEFT]");
                TextView textView9 = getTitleTvs()[0];
                i.e(textView9, "titleTvs[LEFT]");
                a(textView8, textView9);
                TextView textView10 = getSequenceTvs()[i14];
                i.e(textView10, "sequenceTvs[CENTER]");
                TextView textView11 = getTitleTvs()[i14];
                i.e(textView11, "titleTvs[CENTER]");
                b(textView10, textView11);
                ProgressBar stepProgress2 = getStepProgress();
                i.e(stepProgress2, "stepProgress");
                stepProgress2.setProgress(50);
            } else if (i16 == 3) {
                TextView textView12 = getSequenceTvs()[0];
                i.e(textView12, "sequenceTvs[LEFT]");
                TextView textView13 = getTitleTvs()[0];
                i.e(textView13, "titleTvs[LEFT]");
                a(textView12, textView13);
                TextView textView14 = getSequenceTvs()[i14];
                i.e(textView14, "sequenceTvs[CENTER]");
                TextView textView15 = getTitleTvs()[i14];
                i.e(textView15, "titleTvs[CENTER]");
                a(textView14, textView15);
                TextView textView16 = getSequenceTvs()[i15];
                i.e(textView16, "sequenceTvs[RIGHT]");
                TextView textView17 = getTitleTvs()[i15];
                i.e(textView17, "titleTvs[RIGHT]");
                b(textView16, textView17);
                ProgressBar stepProgress3 = getStepProgress();
                i.e(stepProgress3, "stepProgress");
                stepProgress3.setProgress(100);
            }
        } else {
            int i17 = a.f8121b[step.ordinal()];
            if (i17 == 1) {
                TextView textView18 = getSequenceTvs()[0];
                i.e(textView18, "sequenceTvs[LEFT]");
                TextView textView19 = getTitleTvs()[0];
                i.e(textView19, "titleTvs[LEFT]");
                b(textView18, textView19);
            } else if (i17 == 2) {
                TextView textView20 = getSequenceTvs()[0];
                i.e(textView20, "sequenceTvs[LEFT]");
                TextView textView21 = getTitleTvs()[0];
                i.e(textView21, "titleTvs[LEFT]");
                a(textView20, textView21);
                TextView textView22 = getSequenceTvs()[i15];
                i.e(textView22, "sequenceTvs[RIGHT]");
                TextView textView23 = getTitleTvs()[i15];
                i.e(textView23, "titleTvs[RIGHT]");
                b(textView22, textView23);
                ProgressBar stepProgress4 = getStepProgress();
                i.e(stepProgress4, "stepProgress");
                stepProgress4.setProgress(100);
            }
        }
        this.f8107d = step;
    }

    @JvmOverloads
    public PlaceOrderStepsView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ PlaceOrderStepsView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PlaceOrderStepsView(@NotNull final Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        i.f(context, "context");
        this.f8104a = 1;
        this.f8105b = 2;
        this.f8106c = StepMode.STEP_MODE_THREE;
        this.f8107d = Step.STEP_ADD_ADDRESS;
        this.titleTvs = AppKtKt.a(new kv1.a<TextView[]>() { // from class: com.alibaba.aliexpress.res.widget.view.PlaceOrderStepsView$titleTvs$2
            {
                super(0);
            }

            @NotNull
            public final TextView[] invoke() {
                return new TextView[]{(TextView) this.this$0.findViewById(2131368006), (TextView) this.this$0.findViewById(2131368007), (TextView) this.this$0.findViewById(2131368008)};
            }
        });
        this.sequenceTvs = AppKtKt.a(new kv1.a<TextView[]>() { // from class: com.alibaba.aliexpress.res.widget.view.PlaceOrderStepsView$sequenceTvs$2
            {
                super(0);
            }

            @NotNull
            public final TextView[] invoke() {
                return new TextView[]{(TextView) this.this$0.findViewById(2131368000), (TextView) this.this$0.findViewById(2131368001), (TextView) this.this$0.findViewById(2131368002)};
            }
        });
        this.stepProgress = AppKtKt.a(new kv1.a<ProgressBar>() { // from class: com.alibaba.aliexpress.res.widget.view.PlaceOrderStepsView$stepProgress$2
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ProgressBar m170invoke() {
                return (ProgressBar) this.this$0.findViewById(2131366538);
            }
        });
        View.inflate(context, 2131560475, this);
        this.textFields = AppKtKt.a(new kv1.a<String[]>() { // from class: com.alibaba.aliexpress.res.widget.view.PlaceOrderStepsView$textFields$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            public final String[] invoke() {
                String string;
                String string2;
                String string3;
                JSONObject jSONObject = s.a;
                if (jSONObject == null || (string = jSONObject.getString("step1Text")) == null) {
                    string = context.getString(2131890250);
                    i.e(string, "context.getString(R.stri…ceorder_step_add_address)");
                }
                JSONObject jSONObject2 = s.a;
                if (jSONObject2 == null || (string2 = jSONObject2.getString("step2Text")) == null) {
                    string2 = context.getString(2131890252);
                    i.e(string2, "context.getString(R.stri…order_step_confirm_order)");
                }
                JSONObject jSONObject3 = s.a;
                if (jSONObject3 == null || (string3 = jSONObject3.getString("step3Text")) == null) {
                    string3 = context.getString(2131890256);
                    i.e(string3, "context.getString(R.string.placeorder_step_pay)");
                }
                return new String[]{string, string2, string3};
            }
        });
    }
}
