package com.alibaba.aliexpress.res.widget.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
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
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002&'B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R)\u0010\u0018\u001a\u0010\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\u00120\u00120\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R)\u0010\u001b\u001a\u0010\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\u00120\u00120\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R!\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001c0\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0015\u001a\u0004\b\u001e\u0010\u001fR#\u0010%\u001a\n \u0013*\u0004\u0018\u00010!0!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0015\u001a\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/alibaba/aliexpress/res/widget/view/PlaceOrderStepsViewNew;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/alibaba/aliexpress/res/widget/view/PlaceOrderStepsViewNew$StepMode;", "mode", "Lcom/alibaba/aliexpress/res/widget/view/PlaceOrderStepsViewNew$Step;", "step", "Lkotlin/l;", "setStep", "(Lcom/alibaba/aliexpress/res/widget/view/PlaceOrderStepsViewNew$StepMode;Lcom/alibaba/aliexpress/res/widget/view/PlaceOrderStepsViewNew$Step;)V", "", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "b", "Lkotlin/e;", "getTitleTvs", "()[Landroid/widget/TextView;", "titleTvs", "c", "getSequenceTvs", "sequenceTvs", "", "d", "getTextFields", "()[Ljava/lang/String;", "textFields", "Landroid/view/View;", "e", "getStepProgress", "()Landroid/view/View;", "stepProgress", "Step", "StepMode", "res-common_release"}, k = 1, mv = {1, 4, 2})
public final class PlaceOrderStepsViewNew extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final e titleTvs;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final e sequenceTvs;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final e textFields;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final e stepProgress;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public HashMap f10226f;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/alibaba/aliexpress/res/widget/view/PlaceOrderStepsViewNew$Step;", "", "(Ljava/lang/String;I)V", "STEP_ADD_ADDRESS", "STEP_CONFIRM_ORDER", "res-common_release"}, k = 1, mv = {1, 4, 2})
    public enum Step {
        STEP_ADD_ADDRESS,
        STEP_CONFIRM_ORDER
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lcom/alibaba/aliexpress/res/widget/view/PlaceOrderStepsViewNew$StepMode;", "", "(Ljava/lang/String;I)V", PlaceOrderHeaderView.STEP_MODE_TWO, "res-common_release"}, k = 1, mv = {1, 4, 2})
    public enum StepMode {
        STEP_MODE_TWO
    }

    @JvmOverloads
    public PlaceOrderStepsViewNew(@NotNull Context context) {
        this(context, null, 0, 6, null);
    }

    private final TextView[] getSequenceTvs() {
        return (TextView[]) this.sequenceTvs.getValue();
    }

    private final View getStepProgress() {
        return (View) this.stepProgress.getValue();
    }

    private final String[] getTextFields() {
        return (String[]) this.textFields.getValue();
    }

    private final TextView[] getTitleTvs() {
        return (TextView[]) this.titleTvs.getValue();
    }

    public void _$_clearFindViewByIdCache() {
        HashMap map = this.f10226f;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i12) {
        if (this.f10226f == null) {
            this.f10226f = new HashMap();
        }
        View view = (View) this.f10226f.get(Integer.valueOf(i12));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i12);
        this.f10226f.put(Integer.valueOf(i12), viewFindViewById);
        return viewFindViewById;
    }

    public final void a(TextView textView, TextView textView2) {
        textView.setBackground(getResources().getDrawable(2131230932));
        textView.setTextColor(getResources().getColor(2131101134));
        textView2.setTextColor(getResources().getColor(2131099910));
        textView2.setTypeface(textView2.getTypeface(), 1);
        textView.getLayoutParams().height = com.aliexpress.service.utils.a.a(getContext(), 21.0f);
        textView.getLayoutParams().width = com.aliexpress.service.utils.a.a(getContext(), 21.0f);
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
            it.setTextColor(getResources().getColor(2131099928));
            it.setTypeface(it.getTypeface(), 0);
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
            textView.setTextColor(getResources().getColor(2131099928));
            textView.setBackground(getResources().getDrawable(2131230933));
            textView.getLayoutParams().height = com.aliexpress.service.utils.a.a(getContext(), 16.0f);
            textView.getLayoutParams().width = com.aliexpress.service.utils.a.a(getContext(), 16.0f);
        }
        getStepProgress().setBackgroundResource(2131230934);
        int i15 = b.f10231b[mode.ordinal()];
        int i16 = this.f10221a;
        if (i15 == 1) {
            getTitleTvs()[i16].setText(getTextFields()[i16]);
            TextView textView2 = getSequenceTvs()[i16];
            i.e(textView2, "sequenceTvs[RIGHT]");
            textView2.setText("2");
        }
        int i17 = b.f10230a[step.ordinal()];
        if (i17 == 1) {
            TextView textView3 = getSequenceTvs()[0];
            i.e(textView3, "sequenceTvs[LEFT]");
            TextView textView4 = getTitleTvs()[0];
            i.e(textView4, "titleTvs[LEFT]");
            a(textView3, textView4);
            return;
        }
        if (i17 != 2) {
            return;
        }
        TextView textView5 = getSequenceTvs()[0];
        i.e(textView5, "sequenceTvs[LEFT]");
        TextView textView6 = getTitleTvs()[0];
        i.e(textView6, "titleTvs[LEFT]");
        textView5.setText("");
        textView5.setBackground(getResources().getDrawable(2131231305));
        textView5.setTextColor(getResources().getColor(2131101134));
        textView6.setTextColor(getResources().getColor(2131099928));
        textView6.setTypeface(null, 0);
        TextView textView7 = getSequenceTvs()[i16];
        i.e(textView7, "sequenceTvs[RIGHT]");
        TextView textView8 = getTitleTvs()[i16];
        i.e(textView8, "titleTvs[RIGHT]");
        a(textView7, textView8);
        getStepProgress().setBackgroundResource(2131230935);
    }

    @JvmOverloads
    public PlaceOrderStepsViewNew(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ PlaceOrderStepsViewNew(Context context, AttributeSet attributeSet, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PlaceOrderStepsViewNew(@NotNull final Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        i.f(context, "context");
        this.f10221a = 1;
        StepMode stepMode = StepMode.STEP_MODE_TWO;
        Step step = Step.STEP_ADD_ADDRESS;
        this.titleTvs = AppKtKt.a(new kv1.a<TextView[]>() { // from class: com.alibaba.aliexpress.res.widget.view.PlaceOrderStepsViewNew$titleTvs$2
            {
                super(0);
            }

            @Override // kv1.a
            @NotNull
            public final TextView[] invoke() {
                return new TextView[]{(TextView) this.this$0.findViewById(2131368006), (TextView) this.this$0.findViewById(2131368007)};
            }
        });
        this.sequenceTvs = AppKtKt.a(new kv1.a<TextView[]>() { // from class: com.alibaba.aliexpress.res.widget.view.PlaceOrderStepsViewNew$sequenceTvs$2
            {
                super(0);
            }

            @Override // kv1.a
            @NotNull
            public final TextView[] invoke() {
                return new TextView[]{(TextView) this.this$0.findViewById(2131368000), (TextView) this.this$0.findViewById(2131368001)};
            }
        });
        this.textFields = AppKtKt.a(new kv1.a<String[]>() { // from class: com.alibaba.aliexpress.res.widget.view.PlaceOrderStepsViewNew$textFields$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kv1.a
            @NotNull
            public final String[] invoke() {
                String string;
                String string2;
                JSONObject jSONObject = s.f39301a;
                if (jSONObject == null || (string = jSONObject.getString("step1Text")) == null) {
                    string = context.getString(2131890251);
                    i.e(string, "context.getString(R.stri…rder_step_add_address_kr)");
                }
                JSONObject jSONObject2 = s.f39301a;
                if (jSONObject2 == null || (string2 = jSONObject2.getString("step2Text")) == null) {
                    string2 = context.getString(2131890254);
                    i.e(string2, "context.getString(R.stri…p_confirm_order_a_pay_kr)");
                }
                return new String[]{string, string2};
            }
        });
        this.stepProgress = AppKtKt.a(new kv1.a<View>() { // from class: com.alibaba.aliexpress.res.widget.view.PlaceOrderStepsViewNew$stepProgress$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kv1.a
            public final View invoke() {
                return this.this$0.findViewById(2131366538);
            }
        });
        View.inflate(context, 2131560476, this);
    }
}
