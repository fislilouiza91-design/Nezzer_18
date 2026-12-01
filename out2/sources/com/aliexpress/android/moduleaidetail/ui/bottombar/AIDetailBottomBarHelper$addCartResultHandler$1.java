package com.aliexpress.android.moduleaidetail.ui.bottombar;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.exception.AeResultException;
import com.aliexpress.common.io.net.akita.exception.AkException;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import com.aliexpress.module.shopcart.service.pojo.AddToShopcartResult;
import com.aliexpress.service.nav.Nav;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AIDetailBottomBarHelper$addCartResultHandler$1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AIDetailBottomBarHelper a;

    public AIDetailBottomBarHelper$addCartResultHandler$1(AIDetailBottomBarHelper aIDetailBottomBarHelper) {
        this.a = aIDetailBottomBarHelper;
    }

    public static void a(DialogInterface dialogInterface, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1863030769")) {
            iSurgeon.surgeon$dispatch("1863030769", new Object[]{dialogInterface, Integer.valueOf(i)});
        } else {
            dialogInterface.dismiss();
        }
    }

    public static void b(FragmentActivity fragmentActivity, DialogInterface dialogInterface, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "123603044")) {
            iSurgeon.surgeon$dispatch("123603044", new Object[]{fragmentActivity, dialogInterface, Integer.valueOf(i)});
            return;
        }
        kotlin.jvm.internal.i.f(fragmentActivity, "$act");
        if (fragmentActivity.isFinishing()) {
            return;
        }
        Nav.d(fragmentActivity).z("https://m.aliexpress.com/shopcart/detail.htm");
    }

    public static void c(DialogInterface dialogInterface, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1402577229")) {
            iSurgeon.surgeon$dispatch("-1402577229", new Object[]{dialogInterface, Integer.valueOf(i)});
        } else {
            dialogInterface.dismiss();
        }
    }

    public static void d(AIDetailBottomBarHelper aIDetailBottomBarHelper, FragmentActivity fragmentActivity, DialogInterface dialogInterface, int i) {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1164542171")) {
            iSurgeon.surgeon$dispatch("1164542171", new Object[]{aIDetailBottomBarHelper, fragmentActivity, dialogInterface, Integer.valueOf(i)});
            return;
        }
        kotlin.jvm.internal.i.f(aIDetailBottomBarHelper, "this$0");
        kotlin.jvm.internal.i.f(fragmentActivity, "$act");
        JSONObject jSONObject2 = (JSONObject) aIDetailBottomBarHelper.c.r2().d();
        String string = (jSONObject2 == null || (jSONObject = jSONObject2.getJSONObject("sellerInfo")) == null) ? null : jSONObject.getString("messageUrl");
        if (string == null || string.length() == 0) {
            return;
        }
        Nav.d(fragmentActivity).z(string);
    }

    @Nullable
    public final Activity e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1062188766") ? (Activity) iSurgeon.surgeon$dispatch("-1062188766", new Object[]{this}) : this.a.a;
    }

    @Nullable
    public final Map<String, String> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1783702876") ? (Map) iSurgeon.surgeon$dispatch("-1783702876", new Object[]{this}) : this.a.G();
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1180977474")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1180977474", new Object[]{this})).booleanValue();
        }
        JSONObject jSONObject = (JSONObject) this.a.c.r2().d();
        return kotlin.jvm.internal.i.a(jSONObject != null ? jSONObject.getString("customScene") : null, "choiceTab");
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "760212531")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("760212531", new Object[]{this})).booleanValue();
        }
        SelectedShippingInfo selectedShippingInfoJ2 = this.a.c.j2();
        return selectedShippingInfoJ2 != null && selectedShippingInfoJ2.getUnreachable();
    }

    public final void i(@NotNull AddToShopcartResult addToShopcartResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "885271552")) {
            iSurgeon.surgeon$dispatch("885271552", new Object[]{this, addToShopcartResult});
        } else {
            kotlin.jvm.internal.i.f(addToShopcartResult, "result");
        }
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1711872611")) {
            iSurgeon.surgeon$dispatch("1711872611", new Object[]{this});
            return;
        }
        FragmentActivity fragmentActivity = this.a.a;
        if (fragmentActivity != null) {
            fragmentActivity.finish();
        }
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-193153709")) {
            iSurgeon.surgeon$dispatch("-193153709", new Object[]{this, Boolean.TRUE});
        } else {
            this.a.e.i0();
        }
    }

    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-843404720")) {
            iSurgeon.surgeon$dispatch("-843404720", new Object[]{this});
        } else {
            this.a.o.b();
        }
    }

    public final void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2143886825")) {
            iSurgeon.surgeon$dispatch("-2143886825", new Object[]{this});
            return;
        }
        AIDetailBottomBarHelper aIDetailBottomBarHelper = this.a;
        FragmentActivity fragmentActivity = aIDetailBottomBarHelper.a;
        if (fragmentActivity == null) {
            return;
        }
        aIDetailBottomBarHelper.I(fragmentActivity, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$addCartResultHandler$1$onNeedLogin$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m700invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-146052310")) {
                    iSurgeon2.surgeon$dispatch("-146052310", new Object[]{this});
                }
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m700invoke();
                return kotlin.l.a;
            }
        });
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
    public final void n(@NotNull AkException akException) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1661821305")) {
            iSurgeon.surgeon$dispatch("1661821305", new Object[]{this, akException});
            return;
        }
        kotlin.jvm.internal.i.f(akException, "exception");
        final AIDetailBottomBarHelper aIDetailBottomBarHelper = this.a;
        final FragmentActivity fragmentActivity = aIDetailBottomBarHelper.a;
        if (fragmentActivity == null) {
            return;
        }
        AeResultException aeResultException = akException instanceof AeResultException ? (AeResultException) akException : null;
        if (aeResultException == null) {
            aIDetailBottomBarHelper.V(akException.getLocalizedMessage());
            return;
        }
        String str = aeResultException.serverErrorCode;
        if (kotlin.jvm.internal.i.a(str, "ADD_TO_CART_OVER_LIMIT")) {
            new AlertDialog.Builder(fragmentActivity).setMessage(aeResultException.getMessage()).setNegativeButton(R.string.cancel, new h()).setPositiveButton(2131890870, new DialogInterface.OnClickListener() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.i
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    AIDetailBottomBarHelper$addCartResultHandler$1.b(fragmentActivity, dialogInterface, i);
                }
            }).create().show();
            return;
        }
        if (kotlin.jvm.internal.i.a(str, "PRODUCT_CAN_NOT_BE_SHIPPED_TO_COUNTRY")) {
            new AlertDialog.Builder(fragmentActivity).setMessage(aeResultException.getMessage()).setNegativeButton(R.string.cancel, new j()).setPositiveButton(2131889438, new DialogInterface.OnClickListener() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.k
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    AIDetailBottomBarHelper$addCartResultHandler$1.d(aIDetailBottomBarHelper, fragmentActivity, dialogInterface, i);
                }
            }).create().show();
            return;
        }
        String message = aeResultException.getMessage();
        if (message == null || kotlin.text.w.E(message)) {
            aIDetailBottomBarHelper.V(fragmentActivity.getString(2131890823));
        } else {
            aIDetailBottomBarHelper.V(message);
        }
    }

    public final void o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1618344523")) {
            iSurgeon.surgeon$dispatch("1618344523", new Object[]{this});
        } else {
            this.a.o.c();
        }
    }

    public final boolean p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1921246820")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1921246820", new Object[]{this})).booleanValue();
        }
        return com.aliexpress.android.moduleaisku.util.z.a.e1() && !p.a.b((JSONObject) this.a.c.r2().d());
    }
}
