package com.aliexpress.module.view.im.card;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.p004lifecycle.i0;
import androidx.transition.Slide;
import androidx.transition.Transition;
import androidx.transition.e;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.ahe.AHEView;
import com.lazada.msg.ui.component.messageflow.message.ahe.MsgCardTemplateData;
import com.lazada.msg.ui.util.r0;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class FullStoreInfoCardView extends ConstraintLayout implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String STORE_INFO_TYPE_FOLLOW = "FANS_PRODUCT";
    public static final String STORE_INFO_TYPE_NEW_ARRIVE = "NEW_ARRIVALS";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public AHEView f38856m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final FrameLayout f38857n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ViewGroup f38858o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final JSONObject f38859p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final x0 f38860q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f38861r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public b f38862s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f38863t;

    public class a implements Transition.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // androidx.transition.Transition.d
        public final void a(@NonNull Transition transition) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-922362960")) {
                iSurgeon.surgeon$dispatch("-922362960", new Object[]{this, transition});
            }
        }

        @Override // androidx.transition.Transition.d
        public final void b(@NonNull Transition transition) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-295137641")) {
                iSurgeon.surgeon$dispatch("-295137641", new Object[]{this, transition});
            }
        }

        @Override // androidx.transition.Transition.d
        public final void c(@NonNull Transition transition) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-597416829")) {
                iSurgeon.surgeon$dispatch("-597416829", new Object[]{this, transition});
            }
        }

        @Override // androidx.transition.Transition.d
        public final void d(@NonNull Transition transition) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-75417858")) {
                iSurgeon.surgeon$dispatch("-75417858", new Object[]{this, transition});
                return;
            }
            FullStoreInfoCardView fullStoreInfoCardView = FullStoreInfoCardView.this;
            if (fullStoreInfoCardView.f38862s != null) {
                fullStoreInfoCardView.f38862s.onHidden();
            }
        }

        @Override // androidx.transition.Transition.d
        public final void e(@NonNull Transition transition) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-86791613")) {
                iSurgeon.surgeon$dispatch("-86791613", new Object[]{this, transition});
                return;
            }
            FullStoreInfoCardView fullStoreInfoCardView = FullStoreInfoCardView.this;
            if (fullStoreInfoCardView.f38862s != null) {
                fullStoreInfoCardView.f38862s.onHidden();
            }
        }
    }

    public interface b {
        void onHidden();

        void onLessClicked();
    }

    public FullStoreInfoCardView(Context context, x0 x0Var, JSONObject jSONObject) {
        super(context);
        this.f38863t = true;
        this.f38859p = jSONObject;
        this.f38860q = x0Var;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "447925609")) {
            iSurgeon.surgeon$dispatch("447925609", new Object[]{this});
            return;
        }
        View.inflate(getContext(), 2131560139, this);
        this.f38858o = (ViewGroup) findViewById(2131368550);
        this.f38857n = (FrameLayout) findViewById(2131363186);
        findViewById(2131367890).setOnClickListener(this);
        updateUiData();
    }

    public String getTagType() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "536417029")) {
            return (String) iSurgeon.surgeon$dispatch("536417029", new Object[]{this});
        }
        JSONObject jSONObject = this.f38859p;
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.getString("type");
    }

    public void hide() {
        ViewGroup viewGroup = this.f38858o;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-587788297")) {
            iSurgeon.surgeon$dispatch("-587788297", new Object[]{this});
            return;
        }
        Slide slide = new Slide();
        slide.f4014c = 500L;
        slide.a(new a());
        this.f38863t = false;
        this.f38861r = false;
        e.b((ViewGroup) viewGroup.getParent());
        e.a((ViewGroup) viewGroup.getParent(), slide);
        viewGroup.setVisibility(4);
    }

    public boolean isReady2Operate() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-229978742") ? ((Boolean) iSurgeon.surgeon$dispatch("-229978742", new Object[]{this})).booleanValue() : this.f38861r;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "474796715")) {
            iSurgeon.surgeon$dispatch("474796715", new Object[]{this});
            return;
        }
        super.onAttachedToWindow();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-363558928")) {
            iSurgeon2.surgeon$dispatch("-363558928", new Object[]{this});
        } else {
            post(new i0(this, 2));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "947905386")) {
            iSurgeon.surgeon$dispatch("947905386", new Object[]{this, view});
            return;
        }
        if (2131367890 == view.getId()) {
            b bVar = this.f38862s;
            if (bVar != null) {
                bVar.onLessClicked();
            }
            HashMap map = new HashMap();
            map.put("expand", "false");
            r0.a("Page_IM_ChatDetail_ShopStateExpand_Click_Event", map);
        }
    }

    public void setOnLessClickListener(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-600489076")) {
            iSurgeon.surgeon$dispatch("-600489076", new Object[]{this, bVar});
        } else {
            this.f38862s = bVar;
        }
    }

    public void show() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "566883420")) {
            iSurgeon.surgeon$dispatch("566883420", new Object[]{this});
            return;
        }
        if (this.f38863t) {
            return;
        }
        this.f38863t = true;
        if (isAttachedToWindow()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-363558928")) {
                iSurgeon2.surgeon$dispatch("-363558928", new Object[]{this});
            } else {
                post(new i0(this, 2));
            }
        }
    }

    public void updateUiData() {
        String str;
        MsgCardTemplateData msgCardTemplateDataH;
        ViewGroup.LayoutParams layoutParams;
        FrameLayout frameLayout = this.f38857n;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-631425902")) {
            iSurgeon.surgeon$dispatch("-631425902", new Object[]{this});
            return;
        }
        JSONObject jSONObject = this.f38859p;
        if (jSONObject == null || !jSONObject.containsKey("type")) {
            return;
        }
        String string = jSONObject.getString("type");
        x0 x0Var = this.f38860q;
        if (x0Var == null) {
            return;
        }
        if (!"FANS_PRODUCT".equalsIgnoreCase(string) || MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(jSONObject.getString("isFollow"))) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-328593576")) {
                iSurgeon2.surgeon$dispatch("-328593576", new Object[]{this});
            } else if (jSONObject.containsKey("lastUpdateDate")) {
                long jC = ps0.b.c(jSONObject.getString("lastUpdateDate"));
                if (jC > 0) {
                    jSONObject.put("lastUpdateDate", (Object) new SimpleDateFormat("HH:mm:ss yyyy-MM-dd", Locale.getDefault()).format(new Date(jC)));
                }
            }
            str = MsgCardTemplateData.AHE_STORE_INFO_NEW_ARRIVE_PRODUCTS;
        } else {
            str = MsgCardTemplateData.AHE_STORE_INFO_FOLLOW_STORE;
        }
        if (TextUtils.isEmpty(str) || (msgCardTemplateDataH = mn1.a.g().h(str)) == null || TextUtils.isEmpty(msgCardTemplateDataH.getUrl())) {
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1523707437")) {
            iSurgeon3.surgeon$dispatch("1523707437", new Object[]{this, msgCardTemplateDataH});
            return;
        }
        AHETemplateItem aHETemplateItemE = com.lazada.msg.ui.component.messageflow.message.ahe.b.e(msgCardTemplateDataH);
        AHETemplateItem aHETemplateItemF = x0Var.f(aHETemplateItemE);
        if (aHETemplateItemF == null) {
            if (com.aliexpress.service.utils.a.n(getContext())) {
                x0Var.e(Collections.singletonList(aHETemplateItemE));
                return;
            }
            return;
        }
        if (aHETemplateItemF.getVersion() < msgCardTemplateDataH.getVersion() && com.aliexpress.service.utils.a.n(getContext())) {
            x0Var.e(Collections.singletonList(aHETemplateItemE));
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "757348190")) {
            iSurgeon4.surgeon$dispatch("757348190", new Object[]{this});
        } else if (this.f38856m == null) {
            AHEView aHEView = new AHEView(getContext());
            this.f38856m = aHEView;
            aHEView.setRenderEngine(x0Var);
            this.f38856m.setRootLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            frameLayout.removeAllViews();
            AHEView aHEView2 = this.f38856m;
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-716269402")) {
                layoutParams = (ViewGroup.LayoutParams) iSurgeon5.surgeon$dispatch("-716269402", new Object[]{this});
            } else {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams2.gravity = 49;
                layoutParams = layoutParams2;
            }
            frameLayout.addView(aHEView2, layoutParams);
        }
        this.f38856m.setTemplateInfoSkipCheck(aHETemplateItemF);
        this.f38856m.renderView(jSONObject);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public ConstraintLayout.LayoutParams generateDefaultLayoutParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "549442668") ? (ConstraintLayout.LayoutParams) iSurgeon.surgeon$dispatch("549442668", new Object[]{this}) : new ConstraintLayout.LayoutParams(-1, -2);
    }
}
