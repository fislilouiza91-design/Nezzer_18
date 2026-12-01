package xg0;

import android.app.Dialog;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.module.gdpr.pojo.CookieRenderResult;
import com.aliexpress.service.nav.Nav;
import dh0.x;
import java.util.HashMap;
import ke.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a extends Dialog {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f72994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f72995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f72996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Boolean f72997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Boolean f72998e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Boolean f72999f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Integer f73000g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Integer f73001h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Integer f73002i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CookieRenderResult f73003j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public LinearLayout f73004k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public LinearLayout f73005l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public LinearLayout f73006m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public TextView f73007n;

    /* JADX INFO: renamed from: xg0.a$a, reason: collision with other inner class name */
    public class ViewOnClickListenerC1061a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public ViewOnClickListenerC1061a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1406009422")) {
                iSurgeon.surgeon$dispatch("-1406009422", new Object[]{this, view});
            } else {
                i.F("Page_Home", "Gdpr_Cookie_Dialog_More_Click", vg0.d.i().l());
                Nav.d(a.this.getContext()).z(vg0.d.i().h(false));
            }
        }
    }

    public class b implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "878854033")) {
                iSurgeon.surgeon$dispatch("878854033", new Object[]{this, view});
                return;
            }
            a aVar = a.this;
            aVar.dismiss();
            vg0.d.i().d("1|1|1|1");
            ib0.a.c().w("gdprFatigueDays", aVar.f73000g.intValue());
            ib0.a.c().w("gdprClickCount", 0);
            i.F("Page_Home", "Gdpr_Cookie_Dialog_Accept_Click", vg0.d.i().l());
        }
    }

    public class c implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1131249808")) {
                iSurgeon.surgeon$dispatch("-1131249808", new Object[]{this, view});
                return;
            }
            a aVar = a.this;
            aVar.dismiss();
            vg0.d.i().d("0|0|0|0");
            ib0.a.c().w("gdprFatigueDays", aVar.f73001h.intValue());
            ib0.a.c().w("gdprClickCount", 0);
            i.F("Page_Home", "Gdpr_Cookie_Dialog_Reject_Click", vg0.d.i().l());
        }
    }

    public class d implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1153613647")) {
                iSurgeon.surgeon$dispatch("1153613647", new Object[]{this, view});
                return;
            }
            a aVar = a.this;
            aVar.dismiss();
            vg0.d.i().d("0|0|0|0");
            ib0.a.c().w("gdprFatigueDays", aVar.f73002i.intValue());
            ib0.a.c().w("gdprClickCount", ib0.a.c().f("gdprClickCount", 0) + 1);
            i.F("Page_Home", "Gdpr_Cookie_Dialog_Later_Click", vg0.d.i().l());
        }
    }

    public a(FragmentActivity fragmentActivity, CookieRenderResult cookieRenderResult) {
        super(fragmentActivity, 2131952146);
        this.f72995b = false;
        Boolean bool = Boolean.TRUE;
        this.f72996c = bool;
        Boolean bool2 = Boolean.FALSE;
        this.f72997d = bool2;
        this.f72998e = bool;
        this.f72999f = bool2;
        this.f73000g = 180;
        this.f73001h = 90;
        this.f73002i = 90;
        this.f73003j = cookieRenderResult;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "837258368")) {
            iSurgeon.surgeon$dispatch("837258368", new Object[]{this});
            return;
        }
        if (this.f72994a == null) {
            return;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(translateAnimation);
        animationSet.addAnimation(alphaAnimation);
        animationSet.setInterpolator(new DecelerateInterpolator());
        animationSet.setDuration(200L);
        animationSet.setFillAfter(true);
        this.f72994a.startAnimation(animationSet);
    }

    public final void c(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1415792392")) {
            iSurgeon.surgeon$dispatch("1415792392", new Object[]{this, view});
            return;
        }
        this.f73004k = (LinearLayout) view.findViewById(2131364561);
        this.f73005l = (LinearLayout) view.findViewById(2131364807);
        this.f73006m = (LinearLayout) view.findViewById(2131364642);
        this.f73007n = (TextView) view.findViewById(2131367533);
        d(this.f73004k, this.f72996c.booleanValue());
        d(this.f73005l, this.f72997d.booleanValue());
        d(this.f73006m, this.f72998e.booleanValue());
        d(this.f73007n, this.f72999f.booleanValue());
        TextView textView = (TextView) view.findViewById(2131367585);
        TextView textView2 = (TextView) view.findViewById(2131367218);
        textView.setText(x.f51355a.a(getContext().getString(2131886168), textView, getContext()));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView2.setPaintFlags(textView2.getPaintFlags() | 8);
    }

    public final void d(View view, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "5724645")) {
            iSurgeon.surgeon$dispatch("5724645", new Object[]{this, view, Boolean.valueOf(z12)});
        } else {
            view.setVisibility(z12 ? 0 : 8);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1939473838")) {
            iSurgeon.surgeon$dispatch("-1939473838", new Object[]{this});
            return;
        }
        if (this.f72995b) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-709911655")) {
            iSurgeon2.surgeon$dispatch("-709911655", new Object[]{this});
            return;
        }
        if (this.f72994a == null) {
            return;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(translateAnimation);
        animationSet.addAnimation(alphaAnimation);
        animationSet.setInterpolator(new DecelerateInterpolator());
        animationSet.setDuration(200L);
        animationSet.setFillAfter(true);
        animationSet.setAnimationListener(new xg0.b(this));
        this.f72994a.startAnimation(animationSet);
    }

    public final void e(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-998986966")) {
            iSurgeon.surgeon$dispatch("-998986966", new Object[]{this, view});
            return;
        }
        this.f73006m.setOnClickListener(new ViewOnClickListenerC1061a());
        this.f73004k.setOnClickListener(new b());
        this.f73005l.setOnClickListener(new c());
        this.f73007n.setOnClickListener(new d());
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1474082591")) {
            iSurgeon.surgeon$dispatch("-1474082591", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        getWindow().getDecorView().setPadding(0, 0, 0, 0);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.height = -2;
        attributes.gravity = 81;
        attributes.width = wa0.c.h() ? Math.min(wa0.c.d(), wa0.c.a()) : -1;
        getWindow().setAttributes(attributes);
        setContentView(2131559423);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.app.Dialog
    public final void setContentView(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1226825775")) {
            iSurgeon.surgeon$dispatch("-1226825775", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(i12, (ViewGroup) null);
        this.f72994a = viewInflate;
        super.setContentView(viewInflate);
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "2132209305");
        CookieRenderResult cookieRenderResult = this.f73003j;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("2132209305", new Object[]{this, cookieRenderResult});
        } else {
            Boolean bool = cookieRenderResult.acceptCookies;
            this.f72996c = Boolean.valueOf(bool != null ? bool.booleanValue() : true);
            Boolean bool2 = cookieRenderResult.rejectCookies;
            this.f72997d = Boolean.valueOf(bool2 != null ? bool2.booleanValue() : true);
            Boolean bool3 = cookieRenderResult.personalizeCookies;
            this.f72998e = Boolean.valueOf(bool3 != null ? bool3.booleanValue() : true);
            Boolean bool4 = cookieRenderResult.later;
            this.f72999f = Boolean.valueOf(bool4 != null ? bool4.booleanValue() : true);
            Integer num = cookieRenderResult.acceptCookiesFatigue;
            this.f73000g = Integer.valueOf(num != null ? num.intValue() : 180);
            Integer num2 = cookieRenderResult.rejectCookiesFatigue;
            this.f73001h = Integer.valueOf(num2 != null ? num2.intValue() : 90);
            Integer num3 = cookieRenderResult.laterFatigue;
            this.f73002i = Integer.valueOf(num3 != null ? num3.intValue() : 90);
        }
        c(this.f72994a);
        e(this.f72994a);
    }

    @Override // android.app.Dialog
    public final void show() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1489315601")) {
            iSurgeon.surgeon$dispatch("1489315601", new Object[]{this});
            return;
        }
        try {
            super.show();
            b();
        } catch (Exception e12) {
            HashMap map = new HashMap();
            map.put("errorMsg", e12.getMessage());
            i.u("Gdpr2025Dialog_show", map);
        }
    }

    @Override // android.app.Dialog
    public final void setContentView(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1067847200")) {
            iSurgeon.surgeon$dispatch("1067847200", new Object[]{this, view});
            return;
        }
        this.f72994a = view;
        super.setContentView(view);
        c(this.f72994a);
        e(this.f72994a);
    }

    @Override // android.app.Dialog
    public final void setContentView(@NonNull View view, ViewGroup.LayoutParams layoutParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1386088573")) {
            iSurgeon.surgeon$dispatch("1386088573", new Object[]{this, view, layoutParams});
            return;
        }
        this.f72994a = view;
        super.setContentView(view, layoutParams);
        c(this.f72994a);
        e(this.f72994a);
    }
}
