package wg;

import aj1.j;
import android.app.Dialog;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.g0;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpress.android.search.core.pop.feedback.o;
import com.alibaba.aliexpresshd.push.dialog.NotificationDialogActivity;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.ui.widgets.z;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.module.push.service.INotificationService;
import com.aliexpress.module.push.service.IPushService;
import com.aliexpress.module.push.service.subscribe.NotificationStatusCallback;
import com.aliexpress.sky.user.ui.newloginandregister.view.v;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.g;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends Dialog {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final NotificationDialogActivity f16810a;

    public static final class a implements NotificationStatusCallback {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void onStatusGet(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-864283969")) {
                iSurgeon.surgeon$dispatch("-864283969", new Object[]{this, Boolean.valueOf(z10)});
                return;
            }
            sf.a.a("NotificationDialog", i.l(Boolean.valueOf(z10), "gotoPushPermissionAlert onStatusGet,isEnabled:"));
            HashMap map = new HashMap();
            map.put("isEnabled", String.valueOf(z10));
            map.put("type", "gotoPushPermissionAlert");
            j.d("Page_Login_Push_Guide", "Push_Permission_Callback", map);
        }
    }

    /* JADX INFO: renamed from: wg.b$b, reason: collision with other inner class name */
    public static final class C0223b implements NotificationStatusCallback {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void onStatusGet(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1861356322")) {
                iSurgeon.surgeon$dispatch("-1861356322", new Object[]{this, Boolean.valueOf(z10)});
                return;
            }
            sf.a.a("NotificationDialog", i.l(Boolean.valueOf(z10), "gotoSystemPushSettingPage onStatusGet,isEnabled:"));
            HashMap map = new HashMap();
            map.put("isEnabled", String.valueOf(z10));
            map.put("type", "gotoSystemPushSettingPage");
            j.d("Page_Login_Push_Guide", "Push_Permission_Callback", map);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull NotificationDialogActivity notificationDialogActivity) {
        super(notificationDialogActivity, 2131952045);
        this.f16810a = notificationDialogActivity;
    }

    public static void a(b bVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1315151412")) {
            iSurgeon.surgeon$dispatch("-1315151412", new Object[]{bVar, view});
            return;
        }
        j.c("Page_Login_Push_Guide", "get_order_button_click", (Map) null);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "654170173")) {
            iSurgeon2.surgeon$dispatch("654170173", new Object[]{bVar});
        } else {
            IPushService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IPushService.class);
            JSONArray jSONArray = new JSONArray();
            Pair pair = new Pair("channelId", "04");
            Boolean bool = Boolean.FALSE;
            jSONArray.add(new JSONObject((Map<String, Object>) i0.i(new Pair[]{pair, new Pair("needNotice", bool)})));
            jSONArray.add(new JSONObject((Map<String, Object>) i0.i(new Pair[]{new Pair("channelId", "05"), new Pair("needNotice", Boolean.TRUE)})));
            jSONArray.add(new JSONObject((Map<String, Object>) i0.i(new Pair[]{new Pair("channelId", "999"), new Pair("needNotice", bool)})));
            jSONArray.add(new JSONObject((Map<String, Object>) i0.i(new Pair[]{new Pair("channelId", "900"), new Pair("needNotice", bool)})));
            jSONArray.add(new JSONObject((Map<String, Object>) i0.i(new Pair[]{new Pair("channelId", "55"), new Pair("needNotice", bool)})));
            if (serviceInstance != null) {
                serviceInstance.batchUpdatePushReceiveSetting(jSONArray);
            }
        }
        bVar.e();
        bVar.dismiss();
    }

    public static void b(b bVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "398602287")) {
            iSurgeon.surgeon$dispatch("398602287", new Object[]{bVar, view});
        } else {
            j.c("Page_Login_Push_Guide", "push_guide_close_click", (Map) null);
            bVar.dismiss();
        }
    }

    public static void c(b bVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-743900179")) {
            iSurgeon.surgeon$dispatch("-743900179", new Object[]{bVar, view});
            return;
        }
        j.c("Page_Login_Push_Guide", "enable_all_button_click", (Map) null);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1526888845")) {
            iSurgeon2.surgeon$dispatch("-1526888845", new Object[]{bVar});
        } else {
            IPushService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IPushService.class);
            JSONArray jSONArray = new JSONArray();
            Pair pair = new Pair("channelId", "04");
            Boolean bool = Boolean.TRUE;
            jSONArray.add(new JSONObject((Map<String, Object>) i0.i(new Pair[]{pair, new Pair("needNotice", bool)})));
            jSONArray.add(new JSONObject((Map<String, Object>) i0.i(new Pair[]{new Pair("channelId", "05"), new Pair("needNotice", bool)})));
            jSONArray.add(new JSONObject((Map<String, Object>) i0.i(new Pair[]{new Pair("channelId", "999"), new Pair("needNotice", bool)})));
            jSONArray.add(new JSONObject((Map<String, Object>) i0.i(new Pair[]{new Pair("channelId", "900"), new Pair("needNotice", bool)})));
            jSONArray.add(new JSONObject((Map<String, Object>) i0.i(new Pair[]{new Pair("channelId", "55"), new Pair("needNotice", bool)})));
            if (serviceInstance != null) {
                serviceInstance.batchUpdatePushReceiveSetting(jSONArray);
            }
        }
        bVar.e();
        bVar.dismiss();
    }

    public static void d(b bVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-172648946")) {
            iSurgeon.surgeon$dispatch("-172648946", new Object[]{bVar, view});
        } else {
            j.c("Page_Login_Push_Guide", "push_guide_close_click", (Map) null);
            bVar.dismiss();
        }
    }

    public final void e() {
        AEBasicActivity aEBasicActivity = this.f16810a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "826703700")) {
            iSurgeon.surgeon$dispatch("826703700", new Object[]{this});
            return;
        }
        try {
            IPushService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IPushService.class);
            INotificationService serviceInstance2 = com.alibaba.droid.ripper.c.getServiceInstance(INotificationService.class);
            sf.a.a("NotificationDialog", "enableAllPushReceive,pushService:" + serviceInstance + ",notificationService:" + serviceInstance2 + ",mContext:" + aEBasicActivity);
            if (serviceInstance2 != null && serviceInstance2.isSystemPushEnabled(aEBasicActivity)) {
                sf.a.a("NotificationDialog", "requestPushPermission,isSystemPushEnabled:true");
                return;
            }
            if (!g0.b(aEBasicActivity)) {
                aEBasicActivity = null;
            }
            if (aEBasicActivity == null) {
                return;
            }
            if (serviceInstance != null && serviceInstance.shouldShowRequestPermissionRationale(aEBasicActivity)) {
                j.i("Page_Login_Push_Guide", "permission_alert_guide_second_show", (Map) null);
                if (serviceInstance2 == null) {
                    return;
                }
                serviceInstance2.gotoPushPermissionAlert(aEBasicActivity, new a());
                return;
            }
            if (serviceInstance2 == null) {
                return;
            }
            serviceInstance2.gotoSystemPushSettingPage(aEBasicActivity, new C0223b());
        } catch (Exception e10) {
            HashMap map = new HashMap();
            map.put(AHESnapshotModel.KEY_ERROR_MSG, i.l(CodeInputView.EMPTY_TEXT, e10.getMessage()));
            j.f("Page_Push", "RequestPushPermission_Error", map);
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(@Nullable Bundle bundle) {
        int i10 = 6;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1027868497")) {
            iSurgeon.surgeon$dispatch("1027868497", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setContentView(2131560584);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1765919101")) {
            iSurgeon2.surgeon$dispatch("-1765919101", new Object[]{this});
        } else {
            Window window = getWindow();
            if (window != null) {
                window.setGravity(80);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = -1;
                DisplayMetrics displayMetrics = new DisplayMetrics();
                Object systemService = getContext().getSystemService("window");
                if (systemService == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.WindowManager");
                }
                ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(displayMetrics);
                int i11 = displayMetrics.widthPixels;
                int i12 = displayMetrics.heightPixels;
                int i13 = (int) (((double) i12) * 0.9d);
                StringBuilder sbB = androidx.recyclerview.widget.b.b(i11, "setWindowAttributes: screenWidthPx:", i12, ",screenHeightPx=", ", dialogHeightPx=");
                sbB.append(i13);
                sf.a.a("NotificationDialog", sbB.toString());
                attributes.height = i13;
                window.setAttributes(attributes);
                window.setWindowAnimations(2131952045);
            }
        }
        HashMap map = new HashMap();
        AEBasicActivity aEBasicActivity = this.f16810a;
        map.put("context", aEBasicActivity.toString());
        j.i("Page_Login_Push_Guide", "Page_Login_Push_Guide", map);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1837264408")) {
            iSurgeon3.surgeon$dispatch("1837264408", new Object[]{this});
        } else {
            ImageView imageView = (ImageView) findViewById(2131364441);
            g gVarL = new g().L(new f((int) aEBasicActivity.getResources().getDimension(2131166254)), true);
            i.e(gVarL, "RequestOptions()\n       …transform(transformation)");
            Glide.with(aEBasicActivity.getApplicationContext()).r("https://ae-pic-a1.aliexpress-media.com/kf/Sa4423481e3c04b95af291912d05d2d77O.gif").P(gVarL).W(new wg.a(this)).U(imageView);
        }
        ((ImageView) findViewById(2131362810)).setOnClickListener(new o(this, i10));
        findViewById(2131362808).setOnClickListener(new com.aliexpress.module.cart.biz.components.combine_order.widget.b(this, 5));
        ((TextView) findViewById(2131363246)).setOnClickListener(new z(this, 6));
        ((TextView) findViewById(2131365255)).setOnClickListener(new v(this, 4));
    }
}
