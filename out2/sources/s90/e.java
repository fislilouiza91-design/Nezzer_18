package s90;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.optimize.startup.tasks.InitLegacyAEKernelLogic;
import com.aliexpress.common.apibase.exception.AeExceptionHandler;
import com.aliexpress.common.apibase.exception.AeResultException;
import com.aliexpress.common.io.net.akita.exception.AkInvokeException;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.framework.auth.ui.BaseAuthFragment;
import com.aliexpress.module.home.homev3.view.TouchRelativeLayout;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.shell.extra.GlobalChangeReceiver;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements qr0.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final e a = new e();
    public static final a b = new a();
    public static final b c = new b();
    public static final HashMap<String, String> d;
    public static final c e;

    public class a implements mb0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: s90.e$a$a, reason: collision with other inner class name */
        public class C0196a implements bg0.c {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ mb0.b.a a;

            public C0196a(mb0.b.a aVar) {
                this.a = aVar;
            }

            public final void onLoginCancel() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-497919168")) {
                    iSurgeon.surgeon$dispatch("-497919168", new Object[]{this});
                    return;
                }
                mb0.b.a aVar = this.a;
                if (aVar != null) {
                    aVar.e0();
                }
            }

            public final void onLoginSuccess() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-876572499")) {
                    iSurgeon.surgeon$dispatch("-876572499", new Object[]{this});
                    return;
                }
                mb0.b.a aVar = this.a;
                if (aVar != null) {
                    aVar.d1();
                }
            }
        }

        @Override // mb0.b
        public final void A(BaseAuthFragment baseAuthFragment, BaseAuthFragment baseAuthFragment2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1844516326")) {
                iSurgeon.surgeon$dispatch("1844516326", new Object[]{this, baseAuthFragment, baseAuthFragment2});
            } else {
                bg0.a.d(baseAuthFragment, new d(baseAuthFragment2));
            }
        }

        @Override // mb0.b
        public final void F(BaseAuthFragment baseAuthFragment) {
            EventCenter.b().f(baseAuthFragment);
        }

        @Override // mb0.b
        public final boolean b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-981415781") ? ((Boolean) iSurgeon.surgeon$dispatch("-981415781", new Object[]{this})).booleanValue() : j61.a.b().k();
        }

        @Override // mb0.b
        public final void d(BaseAuthFragment baseAuthFragment, EventBean eventBean, BaseAuthFragment baseAuthFragment2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "773362442")) {
                iSurgeon.surgeon$dispatch("773362442", new Object[]{this, baseAuthFragment, eventBean, baseAuthFragment2});
            } else if ("AccountEvent".equals(eventBean.getEventName()) && 103 == eventBean.getEventId()) {
                com.aliexpress.service.utils.l.e(InitLegacyAEKernelLogic.TAG, "%s showLoginView when token invalid", new Object[]{baseAuthFragment});
                bg0.a.d(baseAuthFragment, new s90.c(baseAuthFragment2));
            }
        }

        @Override // za0.c
        public final /* synthetic */ Context getApplication() {
            throw null;
        }

        @Override // mb0.b
        public final void k(Activity activity, mb0.b.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-17871028")) {
                iSurgeon.surgeon$dispatch("-17871028", new Object[]{this, activity, aVar});
            } else {
                bg0.a.b(activity, new C0196a(aVar));
            }
        }

        @Override // mb0.b
        public final void l(BaseAuthFragment baseAuthFragment) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-280278577")) {
                iSurgeon.surgeon$dispatch("-280278577", new Object[]{this, baseAuthFragment});
            } else {
                EventCenter.b().e(baseAuthFragment, new EventType[]{EventType.build("AccountEvent", 103)});
            }
        }
    }

    public class b implements mb0.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // mb0.c
        public final ug0.c.b a(TouchRelativeLayout touchRelativeLayout) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "300217032") ? (ug0.c.b) iSurgeon.surgeon$dispatch("300217032", new Object[]{this, touchRelativeLayout}) : new f(touchRelativeLayout);
        }

        @Override // mb0.c
        public final ug0.c.d b(TouchRelativeLayout touchRelativeLayout) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "793027756") ? (ug0.c.d) iSurgeon.surgeon$dispatch("793027756", new Object[]{this, touchRelativeLayout}) : new g(touchRelativeLayout);
        }
    }

    public class c implements ug0.f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public class a implements View.OnClickListener {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ Activity a;

            public a(Activity activity) {
                this.a = activity;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "183386102")) {
                    iSurgeon.surgeon$dispatch("183386102", new Object[]{this, view});
                } else {
                    this.a.startActivity(new Intent("android.settings.SETTINGS"));
                }
            }
        }

        public final boolean a(AeResultException aeResultException, Activity activity, String str) {
            String strA;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1099448677")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1099448677", new Object[]{this, aeResultException, activity, null, str})).booleanValue();
            }
            if (activity != null && !activity.isFinishing() && (strA = ug0.i.a(aeResultException.serverErrorCode)) != null) {
                if (strA.equals("toast")) {
                    ToastUtil.g(activity, aeResultException.getMessage(), ToastUtil.ToastType.INFO);
                    return true;
                }
                if (strA.equals("alert")) {
                    String string = activity.getString(2131889876);
                    h hVar = new h();
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-647003308")) {
                        iSurgeon2.surgeon$dispatch("-647003308", new Object[]{this, activity, null, str, null, null, string, hVar});
                        return true;
                    }
                    if (activity.isFinishing()) {
                        return true;
                    }
                    com.alibaba.felin.optional.dialog.b bVar = new com.alibaba.felin.optional.dialog.b(activity);
                    bVar.a.j = str;
                    if (string != null) {
                        bVar.g(string, hVar);
                    }
                    bVar.i();
                    return true;
                }
            }
            return false;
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
        public final boolean b(Exception exc, Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1245820434")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1245820434", new Object[]{this, exc, activity})).booleanValue();
            }
            if (activity == null || !(exc instanceof AkInvokeException) || Looper.myLooper() != Looper.getMainLooper() || ((AkInvokeException) exc).code != 65530) {
                return false;
            }
            ej.a.c(activity, activity.getString(2131889843), 0, activity.getString(2131889825), new a(activity));
            return true;
        }
    }

    static {
        HashMap<String, String> map = new HashMap<>();
        d = map;
        map.put("ADD_TO_CART_OVER_LIMIT", "alert_cus");
        map.put("PROMOTION_PURCHASE_LIMIT", "toast");
        map.put("PRODUCTCOUNT_ADJUSTED", "toast");
        map.put("NO_STOCK_ERROR", "toast");
        map.put("PROMOTION_NO_STOCK_ERROR", "toast");
        map.put("PROMOTION_STOCK_NOT_ENOUGH", "toast");
        map.put("PRODUCT_INVENTORY_NOT_ENOUGH", "toast");
        map.put("STOCK_NOT_ENOUGH", "toast");
        map.put("PRODUCT_CAN_NOT_BE_SHIPPED_TO_COUNTRY", "alert_cus");
        map.put("PRODUCT__BUYER_IN_BLACKLIST", "toast");
        map.put("PRODUCT_OFFSHELF", "toast");
        map.put("BLACKLIST_BUYER_IN_LIST", "toast");
        map.put("USER_ACCOUNT_DISABLED", "toast");
        map.put("USERINFO_SELLER_DISABLED_ERROR", "toast");
        map.put("ADD_TO_CART_FULL_FAILED", "toast");
        map.put("ADD_TO_CART_PART_FAILED", "toast");
        map.put("PRODUCT_NOT_FOUND_IN_SEARCH", "toast");
        map.put("PRODUCT_INVALID_IN_SEARCH", "toast");
        map.put("ADD_TO_CART_ERROR_WHEN_BUY_NOW", "toast");
        map.put("COIN_NOT_ENOUGH", "toast");
        map.put("error_msg_system_error", "toast");
        map.put("ORDERS_COST_GREATER_THAN_THRESHOLD", "alert");
        map.put("ORDERS_COST_GREATER_THAN_THRESHOLD_1W", "alert");
        map.put("SKU_NOT_FOUND", "alert_cus");
        map.put("GET_CART_NO_FAILED", "alert");
        map.put("DELETE_CART_PRODUCT_FAILED", "alert");
        map.put("UPDATE_CART_PROPERTIES_FAILED", "alert");
        map.put("UPDATE_CART_COUNTRY_FAILED", "alert");
        map.put("LIST_CART_PRODUCT_FAILED", "alert");
        map.put("ERROR_WHEN_UPDATE_SHOPCART", "alert");
        map.put("PRODUCT_PRICE_CHANGED", "alert");
        map.put("ADDRESS_INFO_SYS_ERROR", "alert");
        map.put("WASHINGTON_ADDRESS_NOT_AVAILABLE", "alert");
        map.put("RUSSION_ADDRESS_CONTACT_NAME_NOT_AVAILABLE", "alert");
        map.put("NO_ADDRESS_CONSISTENT_WITH_COUNTRY", "alert");
        map.put("CHANGE_COUNTRY_OF_ADDRESS", "alert");
        map.put("ACCOUNT_LOCKED", "alert");
        map.put("USER_ACCOUNT_NOT_BUYER", "alert");
        map.put("ERROR_WHEN_BUILD_FOR_CONFIRM_ORDER", "alert");
        map.put("REMOTE_CREATE_ORDER_RESULT_ERROR", "alert");
        map.put("ERROR_PARAM_FOR_CREATE_ORDER_INTERFACE", "alert");
        map.put("HAVE_HINT_WHEN_BUILD_ORDER_DETAIL_VIEW", "alert");
        map.put("PROMOTION_INPUTPARAM_ERROR", "alert");
        map.put("PRODUCTCOUNT_INPUTPARAM_ERROR", "alert");
        map.put("USERINFO_INPUTPARAM_ERROR", "alert");
        map.put("USERINFO_RESULT_ERROR", "alert");
        map.put("ESCROWFEERATE_RESULT_ERROR", "alert");
        map.put("COUPON_INVALID", "alert");
        map.put("NOTHING_TO_PLACE_ORDER", "alert");
        map.put("ERROR_WHEN_BUILD_FOR_PLACE_ORDER", "alert");
        map.put("ERROR_WHEN_BUILD_SHOPCARTDO_FOR_BUYNOW", "alert");
        map.put("ORDERMEMO_INPUTPARAM_ERROR", "alert");
        map.put("STOCK_UPDATE_STOCK_ERROR", "alert");
        map.put("PRODUCTPRICE_ERROR", "alert");
        map.put("PRODUCTPRICE_INPUTPARAM_ERROR", "alert");
        map.put("REPEATED_ORDER_ERROR", "toast");
        e = new c();
    }

    public final void init(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1156721322")) {
            iSurgeon.surgeon$dispatch("-1156721322", new Object[]{this, application});
            return;
        }
        AeResultException.setUnknownErrorResId(2131891225);
        AeExceptionHandler.setServerErrorResId(2131890696);
        ug0.i.d(d);
        ug0.g.a().c(e);
        mb0.a.b bVar = new mb0.a.b();
        bVar.a();
        bVar.c();
        mb0.a.a(bVar.b());
        GlobalChangeReceiver.b(application);
    }
}
