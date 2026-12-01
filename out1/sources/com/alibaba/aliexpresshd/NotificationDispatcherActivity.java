package com.alibaba.aliexpresshd;

import ah.n;
import aj1.j;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.taobao.windvane.extra.uc.v;
import android.text.TextUtils;
import android.view.MenuItem;
import androidx.fragment.app.g0;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.module.navigation.s;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.l;
import dh.p;
import eu0.i;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import rg.c;
import xg.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class NotificationDispatcherActivity extends AEBasicActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f8127a = new Handler();

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-229601238")) {
                iSurgeon.surgeon$dispatch("-229601238", new Object[]{this});
                return;
            }
            AEBasicActivity aEBasicActivity = NotificationDispatcherActivity.this;
            aEBasicActivity.finish();
            aEBasicActivity.overridePendingTransition(0, 0);
        }
    }

    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    public final void n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1127980545")) {
            iSurgeon.surgeon$dispatch("1127980545", new Object[]{this});
            return;
        }
        try {
            l.j("Route.NotificationDispatcherActivity", "unsafe push url, degrade to main", new Object[0]);
            Nav.d(this).D(67108864).z("https://m.aliexpress.com/home.htm");
        } catch (Throwable th2) {
            i.b("NotificationDispatcherActivity_handleUnsafePushUrl", th2);
            l.d("Route.NotificationDispatcherActivity", th2, new Object[0]);
        }
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public boolean needReportTrafficLandingStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-629301936")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-629301936", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public void onCreate(Bundle bundle) {
        String str;
        String stringExtra;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1354210253")) {
            iSurgeon.surgeon$dispatch("1354210253", new Object[]{this, bundle});
            return;
        }
        l.e("Route.NotificationDispatcherActivity", "====onCreate start====", new Object[0]);
        getWindow().setBackgroundDrawable(null);
        super.onCreate(bundle);
        setContentView(2131558454);
        ib0.a.c().u("notificationStopped", false);
        Intent intent = getIntent();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "195654584")) {
            iSurgeon2.surgeon$dispatch("195654584", new Object[]{this, intent});
        } else {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                for (String str2 : extras.keySet()) {
                    StringBuilder sbB = v.b(str2, " : ");
                    sbB.append(extras.get(str2) != null ? extras.get(str2) : "NULL");
                    l.a("Route.NotificationDispatcherActivity", sbB.toString(), new Object[0]);
                }
            }
        }
        if (intent != null) {
            s.I(System.currentTimeMillis());
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "40267899")) {
                iSurgeon3.surgeon$dispatch("40267899", new Object[]{this, intent});
            } else {
                String stringExtra2 = intent.getStringExtra("key_message_id");
                c.b(intent);
                c.c(this, stringExtra2);
                vf.a.f().a();
            }
            boolean booleanExtra = intent.getBooleanExtra("custom", false);
            String stringExtra3 = intent.getStringExtra("type");
            String stringExtra4 = intent.getStringExtra("from");
            xg.a.a("Route.NotificationDispatcherActivity", "NotificationDispatcherActivity onCreate");
            g.k(this, intent);
            boolean zEquals = "icbu_ae_web".equals(stringExtra3);
            n nVar = n.f118a;
            if (zEquals || "icbu_ae_ugc".equals(stringExtra3)) {
                str = "Route.NotificationDispatcherActivity";
                String stringExtra5 = intent.getStringExtra("url");
                if (TextUtils.isEmpty(stringExtra5)) {
                    return;
                }
                if (!nVar.b(stringExtra5, stringExtra3)) {
                    n();
                    return;
                }
                com.aliexpress.module.navigation.l.q().f(stringExtra5);
                if (!stringExtra5.startsWith("http") || stringExtra5.contains("gotoNative=true")) {
                    String strTrim = stringExtra5.trim();
                    if (strTrim.startsWith("aecmd://app/poplayer")) {
                        String strB = "aliexpress://coupon";
                        try {
                            strB = com.aliexpress.common.util.s.b("aliexpress://coupon", "popCmdUrl", URLEncoder.encode(strTrim, "UTF-8"));
                        } catch (UnsupportedEncodingException e10) {
                            i.a("NotificationDispatcherActivity_onCreate", e10);
                            l.d(CodeInputView.EMPTY_TEXT, e10, new Object[0]);
                        }
                        s.b(Nav.d(this)).z(strB);
                    } else {
                        s.b(Nav.d(this)).z(strTrim);
                    }
                    stringExtra = stringExtra5;
                } else {
                    String strB2 = com.aliexpress.common.util.s.b(com.aliexpress.common.util.s.b(stringExtra5, "from", stringExtra4), "type", "icbu_ae_web");
                    s.b(Nav.d(this)).D(268435456).z(strB2);
                    stringExtra = strB2;
                }
            } else {
                stringExtra = "https://m.aliexpress.com/home.htm";
                if ("start".equals(stringExtra3)) {
                    com.aliexpress.module.navigation.l.q().f("https://m.aliexpress.com/home.htm");
                    s.b(Nav.d(this)).D(268435456).z("https://m.aliexpress.com/home.htm");
                } else if ("icbu_ae_wishlist".equals(stringExtra3)) {
                    stringExtra = "https://my.aliexpress.com/wishlist/wish_list_product_list.htm";
                    com.aliexpress.module.navigation.l.q().f("https://my.aliexpress.com/wishlist/wish_list_product_list.htm");
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("WISHLIST_ID", 2);
                    bundle2.putString("from", "push");
                    s.b(Nav.d(this)).C(bundle2).D(268435456).z("https://my.aliexpress.com/wishlist/wish_list_product_list.htm");
                } else if ("icbu_ae_order".equals(stringExtra3)) {
                    stringExtra = "https://trade.aliexpress.com/order_detail.htm";
                    com.aliexpress.module.navigation.l.q().f("https://trade.aliexpress.com/order_detail.htm");
                    Bundle bundle3 = new Bundle();
                    bundle3.putString("orderId", intent.getStringExtra("orderId"));
                    bundle3.putString("from", "push");
                    s.b(Nav.d(this)).C(bundle3).z("https://trade.aliexpress.com/order_detail.htm");
                } else if ("msg".equals(stringExtra3) || "icbu_ae_order_msg".equals(stringExtra3)) {
                    stringExtra = "https://msg.aliexpress.com/buyerMsgList.htm";
                    com.aliexpress.module.navigation.l.q().f("https://msg.aliexpress.com/buyerMsgList.htm");
                    Bundle bundle4 = new Bundle();
                    bundle4.putString("MSG_SOURCE", intent.getStringExtra("MSG_SOURCE"));
                    str = "Route.NotificationDispatcherActivity";
                    bundle4.putLong("RELATION_ID", intent.getLongExtra("RELATION_ID", -1L));
                    bundle4.putLong("SELLER_ADMIN_SEQ", intent.getLongExtra("SELLER_ADMIN_SEQ", -1L));
                    bundle4.putLong("SELLER_SEQ", intent.getLongExtra("SELLER_SEQ", -1L));
                    bundle4.putString("SELLER_NAME", intent.getStringExtra("SELLER_NAME"));
                    s.b(Nav.d(this).D(268435456)).C(bundle4).z("https://msg.aliexpress.com/buyerMsgList.htm");
                } else if ("icbu_ae_trends_alert".equals(stringExtra3)) {
                    stringExtra = intent.getStringExtra("url");
                    if (!nVar.b(stringExtra, stringExtra3)) {
                        n();
                        return;
                    }
                    com.aliexpress.module.navigation.l.q().f(stringExtra);
                    Bundle bundle5 = new Bundle();
                    bundle5.putString("url", stringExtra);
                    bundle5.putString("from", stringExtra4);
                    bundle5.putString("type", "icbu_ae_trends_alert");
                    s.b(Nav.d(this).D(268435456)).z(stringExtra);
                } else if ("icbu_ae_gdpr".equals(stringExtra3) || "icbu_ae_gdpr_ge".equals(stringExtra3)) {
                    stringExtra = "https://home.aliexpress.com/index.htm";
                    com.aliexpress.module.navigation.l.q().f("https://home.aliexpress.com/index.htm");
                    Bundle bundle6 = new Bundle();
                    bundle6.putString("type", "icbu_ae_gdpr");
                    bundle6.putString("isGem", intent.getStringExtra("isGem"));
                    s.b(Nav.d(this).D(268435456)).C(bundle6).z("https://home.aliexpress.com/index.htm");
                } else {
                    String stringExtra6 = intent.getStringExtra("url");
                    com.aliexpress.module.navigation.l.q().f(stringExtra6);
                    if (!booleanExtra || stringExtra6 == null) {
                        com.aliexpress.module.navigation.l.q().f("https://m.aliexpress.com/home.htm");
                        s.b(Nav.d(this).D(67108864)).z("https://m.aliexpress.com/home.htm");
                    } else {
                        if (!nVar.b(stringExtra6, stringExtra3)) {
                            n();
                            return;
                        }
                        String stringExtra7 = intent.getStringExtra("ddlUrl");
                        if (stringExtra7 != null) {
                            HashMap map = new HashMap();
                            map.put("ddlUrl", stringExtra7);
                            j.e("AETrafficAccsLocalNotification", map);
                        }
                        s.b(Nav.d(this)).z(stringExtra6);
                        stringExtra = stringExtra6;
                    }
                }
                str = "Route.NotificationDispatcherActivity";
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1376583814")) {
                iSurgeon4.surgeon$dispatch("-1376583814", new Object[]{this, intent, stringExtra});
            } else {
                String stringExtra8 = intent.getStringExtra("NotificationDispatcherActivity_intent_key_data_type");
                String stringExtra9 = intent.getStringExtra("seid");
                String stringExtra10 = intent.getStringExtra("task_uuid");
                String stringExtra11 = intent.getStringExtra("is_recall_message");
                boolean booleanExtra2 = intent.getBooleanExtra("isCustomUIType", false);
                String stringExtra12 = intent.getStringExtra("customUIType");
                s.G("push");
                s.y(stringExtra);
                HashMap map2 = new HashMap();
                if (stringExtra9 != null) {
                    map2.put("pushmsgid", stringExtra9);
                }
                if (stringExtra10 != null) {
                    map2.put("task_uuid", stringExtra10);
                }
                map2.put("pushClickSource", "app");
                AEApp aEApp = com.aidc.immortal.a.f6247a;
                if (g0.b(aEApp)) {
                    if (aEApp.isApplicationForground()) {
                        map2.put("appStatus", "active");
                    } else {
                        map2.put("appStatus", "inactive");
                    }
                }
                map2.put("is_messagebox", "false");
                if ("1".equals(stringExtra11)) {
                    map2.put("isRecallMsg", "1");
                }
                HashMap<String, String> mapA = dh.g.a();
                map2.putAll(mapA);
                ke.i.f14432g = map2;
                HashMap map3 = new HashMap(map2);
                map3.put("dataType", stringExtra8 != null ? stringExtra8 : "NULL");
                map3.put("url", stringExtra);
                map3.put("isCustomUIType", booleanExtra2 + CodeInputView.EMPTY_TEXT);
                map3.put("customUIType", stringExtra12);
                map3.putAll(mapA);
                p.a("Event_Push_Open", map3);
                j.e("Event_Push_Open", map3);
            }
        } else {
            str = "Route.NotificationDispatcherActivity";
        }
        l.e(str, "====onCreate end====", new Object[0]);
    }

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1047125581")) {
            iSurgeon.surgeon$dispatch("1047125581", new Object[]{this});
            return;
        }
        super.onDestroy();
        l.e("Route.NotificationDispatcherActivity", "====onDestroy start====", new Object[0]);
        ib0.a.c().u("notificationStopped", false);
        l.e("Route.NotificationDispatcherActivity", "====onDestroy start====", new Object[0]);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "701539310")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("701539310", new Object[]{this, menuItem})).booleanValue();
        }
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    public void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1599464273")) {
            iSurgeon.surgeon$dispatch("1599464273", new Object[]{this});
            return;
        }
        super.onPause();
        l.e("Route.NotificationDispatcherActivity", "====onStop start====", new Object[0]);
        ib0.a.c().u("notificationStopped", true);
        l.e("Route.NotificationDispatcherActivity", "====oonStop start====", new Object[0]);
    }

    public void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-308428586")) {
            iSurgeon.surgeon$dispatch("-308428586", new Object[]{this});
            return;
        }
        l.e("Route.NotificationDispatcherActivity", "====onResume start====", new Object[0]);
        super.onResume();
        if (ib0.a.c().a("notificationStopped", false)) {
            if (isTaskRoot()) {
                Nav.d(this).z("https://m.aliexpress.com/home.htm");
                j.d("Page_Push", "Dispatcher_Nav_Main_Url", (Map) null);
            }
            this.f8127a.postDelayed(new a(), 300L);
        }
        l.e("Route.NotificationDispatcherActivity", "====onResume end====", new Object[0]);
    }

    public void onResumeFragments() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1141258159")) {
            iSurgeon.surgeon$dispatch("-1141258159", new Object[]{this});
            return;
        }
        l.e("Route.NotificationDispatcherActivity", "====onResumeFragments start====", new Object[0]);
        super/*androidx.fragment.app.FragmentActivity*/.onResumeFragments();
        l.e("Route.NotificationDispatcherActivity", "====onResumeFragments end====", new Object[0]);
    }

    public void onStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1642569061")) {
            iSurgeon.surgeon$dispatch("1642569061", new Object[]{this});
            return;
        }
        l.e("Route.NotificationDispatcherActivity", "====onStart end====", new Object[0]);
        super/*com.aliexpress.framework.base.BaseSupervisorActivity*/.onStart();
        l.e("Route.NotificationDispatcherActivity", "====onStart end====", new Object[0]);
    }

    public void onStop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1174161505")) {
            iSurgeon.surgeon$dispatch("1174161505", new Object[]{this});
            return;
        }
        super/*com.aliexpress.framework.base.BaseSupervisorActivity*/.onStop();
        l.e("Route.NotificationDispatcherActivity", "====onStop start====", new Object[0]);
        ib0.a.c().u("notificationStopped", true);
        l.e("Route.NotificationDispatcherActivity", "====oonStop start====", new Object[0]);
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
