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
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAERankingAnimatorView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f25433d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f25434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public JSONArray f25435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25436c;
    FrameLayout fl_container;
    boolean isAnimated;
    public int mTimeInterval;

    public static class a extends Handler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<AHEAERankingAnimatorView> f25437a;

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1751549341")) {
                iSurgeon.surgeon$dispatch("1751549341", new Object[]{this, message});
                return;
            }
            AHEAERankingAnimatorView aHEAERankingAnimatorView = this.f25437a.get();
            if (aHEAERankingAnimatorView != null && message.what == 4000) {
                AHEAERankingAnimatorView.access$400(aHEAERankingAnimatorView);
                aHEAERankingAnimatorView.setSwitch(true);
            }
        }
    }

    public AHEAERankingAnimatorView(Context context) {
        this(context, null);
    }

    public static int access$200(AHEAERankingAnimatorView aHEAERankingAnimatorView, int i12, int i13) {
        aHEAERankingAnimatorView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-426868366")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-426868366", new Object[]{aHEAERankingAnimatorView, Integer.valueOf(i12), Integer.valueOf(i13)})).intValue();
        }
        return i12 >= i13 ? i12 % 2 : i12;
    }

    public static void access$400(AHEAERankingAnimatorView aHEAERankingAnimatorView) {
        aHEAERankingAnimatorView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "814648491")) {
            iSurgeon.surgeon$dispatch("814648491", new Object[]{aHEAERankingAnimatorView});
            return;
        }
        JSONArray jSONArray = aHEAERankingAnimatorView.f25435b;
        if (jSONArray == null || jSONArray.size() <= 1 || !aHEAERankingAnimatorView.isAnimated) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) aHEAERankingAnimatorView.fl_container.getChildAt(0);
        LinearLayout linearLayout2 = (LinearLayout) aHEAERankingAnimatorView.fl_container.getChildAt(1);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayout, "translationY", (int) (((double) (-aHEAERankingAnimatorView.getMeasuredHeight())) / 2.0d));
        objectAnimatorOfFloat.setDuration(1200L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(linearLayout, "alpha", 0.0f);
        objectAnimatorOfFloat2.setDuration(800L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(linearLayout2, "translationY", 0.0f);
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
    public final void a(int i12, int i13, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "864380592")) {
            iSurgeon.surgeon$dispatch("864380592", new Object[]{this, view, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        if (view instanceof LinearLayout) {
            view.setLayoutParams(c(i12, i13, view));
            View childAt = ((LinearLayout) view).getChildAt(0);
            childAt.setLayoutParams(c(i12, i12, childAt));
            int iC = ug0.m.c(getContext(), 2.0f);
            TextView textView = (TextView) view.findViewById(2131366812);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) c(i12, ug0.m.c(getContext(), 24.0f), textView);
            layoutParams.gravity = 17;
            layoutParams.setMargins(iC, 0, iC, iC);
            textView.setGravity(17);
            textView.setLayoutParams(layoutParams);
            TextView textView2 = (TextView) view.findViewById(2131365253);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) c(i12, -2, textView2);
            layoutParams2.gravity = 17;
            layoutParams2.setMargins(iC, 0, iC, 0);
            textView2.setGravity(17);
            textView2.setLayoutParams(layoutParams2);
        }
    }

    public final void b(LinearLayout linearLayout, @NonNull JSONObject jSONObject) {
        int i12 = 2;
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
                    ((RemoteImageView) linearLayout.findViewById(2131363901)).load(string);
                }
            }
        }
        if (!TextUtils.isEmpty(jSONObject.getString("url"))) {
            linearLayout.setOnClickListener(new ae1.e(this, jSONObject, i12));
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
            this.f25435b = null;
            this.f25434a.removeMessages(4000);
            this.f25436c = 0;
        }
        if (jSONArray == null || jSONArray.size() == 0) {
            return;
        }
        Iterator<Object> it = jSONArray.iterator();
        while (it.hasNext()) {
            if (!(it.next() instanceof JSONObject)) {
                return;
            }
        }
        this.f25435b = jSONArray;
        if (jSONArray.size() == 1) {
            this.isAnimated = false;
            this.fl_container.getChildAt(1).setVisibility(8);
            b((LinearLayout) this.fl_container.getChildAt(0), jSONArray.getJSONObject(0));
        } else {
            b((LinearLayout) this.fl_container.getChildAt(0), jSONArray.getJSONObject(0));
            b((LinearLayout) this.fl_container.getChildAt(1), jSONArray.getJSONObject(1));
            this.f25436c = 1;
            setSwitch(true);
        }
    }

    public final ViewGroup.LayoutParams c(int i12, int i13, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "27412746")) {
            return (ViewGroup.LayoutParams) iSurgeon.surgeon$dispatch("27412746", new Object[]{this, view, Integer.valueOf(i12), Integer.valueOf(i13)});
        }
        if (view.getLayoutParams() == null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon2, "644168757") ? (ViewGroup.LayoutParams) iSurgeon2.surgeon$dispatch("644168757", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)}) : new ViewGroup.LayoutParams(i12, i13);
        }
        view.getLayoutParams().width = i12;
        view.getLayoutParams().height = i13;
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

    public void setChildLayoutParams(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1476165377")) {
            iSurgeon.surgeon$dispatch("1476165377", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        a(i12, i13, this.fl_container.getChildAt(0));
        a(i12, i13, this.fl_container.getChildAt(1));
        this.fl_container.getChildAt(1).setTranslationY(i13 / 2.0f);
    }

    public void setSwitch(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "815064235")) {
            iSurgeon.surgeon$dispatch("815064235", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        a aVar = this.f25434a;
        if (aVar == null || !this.isAnimated || this.f25435b == null) {
            return;
        }
        if (!z12) {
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
        aVar.f25437a = new WeakReference<>(this);
        this.f25434a = aVar;
        this.isAnimated = true;
        this.mTimeInterval = 5000;
        this.f25436c = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1063186483")) {
            iSurgeon.surgeon$dispatch("-1063186483", new Object[]{this, context});
            return;
        }
        FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(2131558662, (ViewGroup) this, true);
        this.fl_container = frameLayout;
        frameLayout.getChildAt(1).setAlpha(0.0f);
    }
}
