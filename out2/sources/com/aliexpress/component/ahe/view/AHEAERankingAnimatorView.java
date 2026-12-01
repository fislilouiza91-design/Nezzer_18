package com.aliexpress.component.ahe.view;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.component.floorV1.base.widget.MarqueeLayout;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAERankingAnimatorView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final /* synthetic */ int d = 0;
    public final a a;

    @Nullable
    public JSONArray b;
    public int c;
    FrameLayout fl_container;
    boolean isAnimated;
    public int mTimeInterval;

    public static class a extends Handler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public WeakReference<AHEAERankingAnimatorView> a;

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1751549341")) {
                iSurgeon.surgeon$dispatch("1751549341", new Object[]{this, message});
                return;
            }
            AHEAERankingAnimatorView aHEAERankingAnimatorView = this.a.get();
            if (aHEAERankingAnimatorView != null && message.what == 4000) {
                AHEAERankingAnimatorView.access$400(aHEAERankingAnimatorView);
                aHEAERankingAnimatorView.setSwitch(true);
            }
        }
    }

    public AHEAERankingAnimatorView(Context context) {
        this(context, null);
    }

    public static int access$200(AHEAERankingAnimatorView aHEAERankingAnimatorView, int i, int i2) {
        aHEAERankingAnimatorView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-426868366")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-426868366", new Object[]{aHEAERankingAnimatorView, Integer.valueOf(i), Integer.valueOf(i2)})).intValue();
        }
        return i >= i2 ? i % 2 : i;
    }

    public static void access$400(AHEAERankingAnimatorView aHEAERankingAnimatorView) {
        aHEAERankingAnimatorView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "814648491")) {
            iSurgeon.surgeon$dispatch("814648491", new Object[]{aHEAERankingAnimatorView});
            return;
        }
        JSONArray jSONArray = aHEAERankingAnimatorView.b;
        if (jSONArray == null || jSONArray.size() <= 1 || !aHEAERankingAnimatorView.isAnimated) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) aHEAERankingAnimatorView.fl_container.getChildAt(0);
        LinearLayout linearLayout2 = (LinearLayout) aHEAERankingAnimatorView.fl_container.getChildAt(1);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayout, "translationY", (int) (((double) (-aHEAERankingAnimatorView.getMeasuredHeight())) / 2.0d));
        objectAnimatorOfFloat.setDuration(1200L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(linearLayout, "alpha", CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
        objectAnimatorOfFloat2.setDuration(800L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(linearLayout2, "translationY", CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
        objectAnimatorOfFloat3.setDuration(1000L);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(linearLayout2, "alpha", 1.0f);
        objectAnimatorOfFloat4.setDuration(200L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4);
        animatorSet.addListener(new f(aHEAERankingAnimatorView, linearLayout, linearLayout2));
        animatorSet.start();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a(int i, int i2, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "864380592")) {
            iSurgeon.surgeon$dispatch("864380592", new Object[]{this, view, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        if (view instanceof LinearLayout) {
            view.setLayoutParams(c(i, i2, view));
            View childAt = ((LinearLayout) view).getChildAt(0);
            childAt.setLayoutParams(c(i, i, childAt));
            int iC = ug0.m.c(getContext(), 2.0f);
            TextView textView = (TextView) view.findViewById(2131366812);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) c(i, ug0.m.c(getContext(), 24.0f), textView);
            layoutParams.gravity = 17;
            layoutParams.setMargins(iC, 0, iC, iC);
            textView.setGravity(17);
            textView.setLayoutParams(layoutParams);
            TextView textView2 = (TextView) view.findViewById(2131365253);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) c(i, -2, textView2);
            layoutParams2.gravity = 17;
            layoutParams2.setMargins(iC, 0, iC, 0);
            textView2.setGravity(17);
            textView2.setLayoutParams(layoutParams2);
        }
    }

    public final void b(LinearLayout linearLayout, @NonNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1980096110")) {
            iSurgeon.surgeon$dispatch("1980096110", new Object[]{this, linearLayout, jSONObject});
            return;
        }
        if (jSONObject.equals(linearLayout.getTag())) {
            return;
        }
        if (!TextUtils.isEmpty(jSONObject.getString("title"))) {
            ((TextView) linearLayout.findViewById(2131366812)).setText(jSONObject.getString("title"));
        }
        if (!TextUtils.isEmpty(jSONObject.getString("totalMetrics")) || !TextUtils.isEmpty(jSONObject.getString("totalMetricsText"))) {
            TextView textView = (TextView) linearLayout.findViewById(2131365253);
            if (TextUtils.isEmpty(jSONObject.getString("totalMetricsText"))) {
                textView.setText(jSONObject.getString("totalMetrics"));
            } else {
                textView.setText(jSONObject.getString("totalMetricsText"));
            }
        }
        if (jSONObject.getJSONArray("productDetails") != null) {
            JSONArray jSONArray = jSONObject.getJSONArray("productDetails");
            if (jSONArray.size() > 0 && (jSONArray.get(0) instanceof JSONObject)) {
                String string = ((JSONObject) jSONArray.get(0)).getString("image");
                if (!TextUtils.isEmpty(string)) {
                    linearLayout.findViewById(2131363901).load(string);
                }
            }
        }
        if (!TextUtils.isEmpty(jSONObject.getString(DialogData.ActionBtn.ACTION_URL))) {
            linearLayout.setOnClickListener(new ae1.e(this, jSONObject, 2));
        }
        linearLayout.setTag(jSONObject);
    }

    public void bindItems(JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1737973252")) {
            iSurgeon.surgeon$dispatch("1737973252", new Object[]{this, jSONArray});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "558635664")) {
            iSurgeon2.surgeon$dispatch("558635664", new Object[]{this});
        } else {
            this.isAnimated = true;
            this.b = null;
            this.a.removeMessages(4000);
            this.c = 0;
        }
        if (jSONArray == null || jSONArray.size() == 0) {
            return;
        }
        Iterator it = jSONArray.iterator();
        while (it.hasNext()) {
            if (!(it.next() instanceof JSONObject)) {
                return;
            }
        }
        this.b = jSONArray;
        if (jSONArray.size() == 1) {
            this.isAnimated = false;
            this.fl_container.getChildAt(1).setVisibility(8);
            b((LinearLayout) this.fl_container.getChildAt(0), jSONArray.getJSONObject(0));
        } else {
            b((LinearLayout) this.fl_container.getChildAt(0), jSONArray.getJSONObject(0));
            b((LinearLayout) this.fl_container.getChildAt(1), jSONArray.getJSONObject(1));
            this.c = 1;
            setSwitch(true);
        }
    }

    public final ViewGroup.LayoutParams c(int i, int i2, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "27412746")) {
            return (ViewGroup.LayoutParams) iSurgeon.surgeon$dispatch("27412746", new Object[]{this, view, Integer.valueOf(i), Integer.valueOf(i2)});
        }
        if (view.getLayoutParams() == null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon2, "644168757") ? (ViewGroup.LayoutParams) iSurgeon2.surgeon$dispatch("644168757", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)}) : new ViewGroup.LayoutParams(i, i2);
        }
        view.getLayoutParams().width = i;
        view.getLayoutParams().height = i2;
        return view.getLayoutParams();
    }

    public void doPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1810245556")) {
            iSurgeon.surgeon$dispatch("1810245556", new Object[]{this});
            return;
        }
        setSwitch(false);
        View childAt = this.fl_container.getChildAt(0);
        View childAt2 = this.fl_container.getChildAt(1);
        childAt.animate().cancel();
        childAt2.animate().cancel();
    }

    public void doResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1930823891")) {
            iSurgeon.surgeon$dispatch("1930823891", new Object[]{this});
        } else {
            setSwitch(true);
        }
    }

    public void setChildLayoutParams(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1476165377")) {
            iSurgeon.surgeon$dispatch("1476165377", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        a(i, i2, this.fl_container.getChildAt(0));
        a(i, i2, this.fl_container.getChildAt(1));
        this.fl_container.getChildAt(1).setTranslationY(i2 / 2.0f);
    }

    public void setSwitch(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "815064235")) {
            iSurgeon.surgeon$dispatch("815064235", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        a aVar = this.a;
        if (aVar == null || !this.isAnimated || this.b == null) {
            return;
        }
        if (!z) {
            aVar.removeMessages(4000);
        } else {
            if (aVar.hasMessages(4000)) {
                return;
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 4000;
            aVar.sendMessageDelayed(messageObtain, this.mTimeInterval);
        }
    }

    public AHEAERankingAnimatorView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a aVar = new a(Looper.getMainLooper());
        aVar.a = new WeakReference<>(this);
        this.a = aVar;
        this.isAnimated = true;
        this.mTimeInterval = MarqueeLayout.AUTOSWITCH_MSG;
        this.c = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1063186483")) {
            iSurgeon.surgeon$dispatch("-1063186483", new Object[]{this, context});
            return;
        }
        FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(2131558662, (ViewGroup) this, true);
        this.fl_container = frameLayout;
        frameLayout.getChildAt(1).setAlpha(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
    }
}
