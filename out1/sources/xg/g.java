package xg;

import ah.l;
import aj1.j;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.core.app.v;
import androidx.core.app.z;
import androidx.core.content.ContextCompat;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpresshd.NotificationDispatcherActivity;
import com.alibaba.aliexpresshd.TaobaoIntentService;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.aliexpresshd.notification.PushMessageExt;
import com.alibaba.aliexpresshd.push.pojo.NotificationCustomResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.api.pojo.PushMessage;
import com.aliexpress.service.utils.u;
import com.aliexpress.service.utils.x;
import com.taobao.orange.OrangeConfig;
import dh.q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.i;
import kotlin.text.s;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public static Integer f16911c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final g f16909a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final ArrayList<String> f16910b = r.c(new String[]{"618staticfullScreen"});

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f16912d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final ConcurrentHashMap<Integer, Long> f16913e = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static String f16914f = CodeInputView.EMPTY_TEXT;

    public static void a(String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1915044276")) {
            iSurgeon.surgeon$dispatch("-1915044276", new Object[]{str, map});
            return;
        }
        if ("push_config".equals(str)) {
            f16912d = "true".equals(OrangeConfig.getInstance().getConfig("push_config", "enable_full_screen_notify", "true"));
            f16914f = androidx.recyclerview.widget.b.a("push_config", "full_screen_notify_blacklist", CodeInputView.EMPTY_TEXT, "getInstance().getConfig(…                        )");
            a.a("FullScreenNotificationManager", "enableFullScreenNotify:" + f16912d + ", blacklist:" + f16914f);
        }
    }

    public static int b(StatusBarNotification statusBarNotification, StatusBarNotification statusBarNotification2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1509280960") ? ((Integer) iSurgeon.surgeon$dispatch("-1509280960", new Object[]{statusBarNotification, statusBarNotification2})).intValue() : i.i(statusBarNotification2.getNotification().when, statusBarNotification.getNotification().when);
    }

    @JvmStatic
    public static final void g(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1720578293")) {
            iSurgeon.surgeon$dispatch("-1720578293", new Object[]{context});
            return;
        }
        i.f(context, "context");
        StringBuilder sb2 = new StringBuilder("cancelFullScreenNotification: process:");
        sb2.append((Object) u.c(context));
        sb2.append(",thread:");
        Thread threadCurrentThread = Thread.currentThread();
        sb2.append((Object) (threadCurrentThread == null ? null : threadCurrentThread.getName()));
        a.a("FullScreenNotificationManager", sb2.toString());
        Integer num = f16911c;
        if (num != null) {
            new z(context).b(num.intValue());
        }
        p(null, 0L);
    }

    @JvmStatic
    @Nullable
    public static final String i(@Nullable PushMessageExt pushMessageExt) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "568372443")) {
            return (String) iSurgeon.surgeon$dispatch("568372443", new Object[]{pushMessageExt});
        }
        Map<String, String> map = pushMessageExt.exts;
        if (map != null) {
            String str = map.get("fullScreenNotify");
            if (!TextUtils.isEmpty(str)) {
                try {
                    return ((NotificationCustomResult) JSON.parseObject(str, NotificationCustomResult.class)).getType();
                } catch (Exception e10) {
                    a.b("FullScreenNotificationManager", i.l(e10.getMessage(), "ParseFullScreenUIError:"));
                    HashMap map2 = new HashMap();
                    map2.put(AHESnapshotModel.KEY_ERROR_MSG, e10.getMessage());
                    j.f("Page_Push", "ParseFullScreenUIError", map2);
                    return CodeInputView.EMPTY_TEXT;
                }
            }
        }
        return CodeInputView.EMPTY_TEXT;
    }

    @JvmStatic
    public static final void j(@NotNull Context context, @Nullable Integer num, boolean z10, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1687457438")) {
            iSurgeon.surgeon$dispatch("1687457438", new Object[]{context, num, Boolean.valueOf(z10), str});
            return;
        }
        i.f(context, "context");
        StringBuilder sb2 = new StringBuilder("handleDeleteNotificationEvent,notifyId:");
        sb2.append(num);
        sb2.append(",isFullScreenNotify:");
        sb2.append(z10);
        sb2.append(",process:");
        sb2.append((Object) u.c(context));
        sb2.append(",thread:");
        Thread threadCurrentThread = Thread.currentThread();
        sb2.append((Object) (threadCurrentThread == null ? null : threadCurrentThread.getName()));
        a.a("FullScreenNotificationManager", sb2.toString());
        g gVar = f16909a;
        try {
            if (!z10) {
                z zVar = new z(context);
                int iIntValue = num.intValue();
                ISurgeon iSurgeon2 = $surgeonFlag;
                zVar.b(InstrumentAPI.support(iSurgeon2, "-297975234") ? ((Integer) iSurgeon2.surgeon$dispatch("-297975234", new Object[]{gVar, num})).intValue() : iIntValue + 1);
                p(null, 0L);
                return;
            }
            if ("click".equals(str)) {
                z zVar2 = new z(context);
                int iIntValue2 = num.intValue();
                ISurgeon iSurgeon3 = $surgeonFlag;
                zVar2.b(InstrumentAPI.support(iSurgeon3, "-420002742") ? ((Integer) iSurgeon3.surgeon$dispatch("-420002742", new Object[]{gVar, num})).intValue() : iIntValue2 - 1);
                return;
            }
            ConcurrentHashMap<Integer, Long> concurrentHashMap = f16913e;
            Long l10 = concurrentHashMap.get(num);
            if (l10 != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis >= l10.longValue()) {
                    a.a("FullScreenNotificationManager", "system delete,notifyId:" + num + ",scheduledTimeout:" + l10 + ",currentTimeMillis:" + jCurrentTimeMillis);
                    HashMap map = new HashMap();
                    map.put("type", "fullScreentimeout");
                    map.put("notifyId", num.toString());
                    j.d("Page_Push", "DeleteNotificationEvent", map);
                } else {
                    z zVar3 = new z(context);
                    int iIntValue3 = num.intValue();
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    zVar3.b(InstrumentAPI.support(iSurgeon4, "-420002742") ? ((Integer) iSurgeon4.surgeon$dispatch("-420002742", new Object[]{gVar, num})).intValue() : iIntValue3 - 1);
                    a.a("FullScreenNotificationManager", i.l(num, "user delete,notifyId:"));
                }
                concurrentHashMap.remove(num);
            }
        } catch (Exception e10) {
            HashMap map2 = new HashMap();
            map2.put(AHESnapshotModel.KEY_ERROR_MSG, i.l(CodeInputView.EMPTY_TEXT, e10.getMessage()));
            j.f("Page_Push", "FullScreenHandleDeleteNotificationEvent_Error", map2);
        }
    }

    @JvmStatic
    public static final void k(@NotNull NotificationDispatcherActivity notificationDispatcherActivity, @NotNull Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1135798701")) {
            iSurgeon.surgeon$dispatch("1135798701", new Object[]{notificationDispatcherActivity, intent});
            return;
        }
        int intExtra = intent.getIntExtra("agoo_notify_id", -1);
        boolean booleanExtra = intent.getBooleanExtra("isFullScreenNotify", false);
        String stringExtra = intent.getStringExtra("url");
        a.a("FullScreenNotificationManager", "handleNotificationClick isFullScreenNotify:" + booleanExtra + ",notifyId:" + intExtra);
        j(notificationDispatcherActivity, Integer.valueOf(intExtra), booleanExtra, "click");
        if (booleanExtra) {
            j.c("Page_Push", "FullScreenNotify_Click", android.taobao.windvane.jsbridge.c.a("type", "618staticfullScreen", "url", stringExtra));
        }
    }

    @JvmStatic
    public static final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "862374733")) {
            iSurgeon.surgeon$dispatch("862374733", new Object[0]);
            return;
        }
        f16912d = "true".equals(OrangeConfig.getInstance().getConfig("push_config", "enable_full_screen_notify", "true"));
        f16914f = androidx.recyclerview.widget.b.a("push_config", "full_screen_notify_blacklist", CodeInputView.EMPTY_TEXT, "getInstance().getConfig(…\n            \"\"\n        )");
        a.a("FullScreenNotificationManager", i.l(Boolean.valueOf(f16912d), "enableFullScreenNotify enableFullScreenNotify:"));
        OrangeConfig.getInstance().registerListener(new String[]{"push_config"}, new d(), true);
    }

    @JvmStatic
    public static final boolean n(@Nullable PushMessageExt pushMessageExt) {
        Map<String, String> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1706713048")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1706713048", new Object[]{pushMessageExt})).booleanValue();
        }
        if (pushMessageExt != null && (map = pushMessageExt.exts) != null) {
            String str = map.get("fullScreenNotify");
            if (!TextUtils.isEmpty(str)) {
                try {
                    Object object = JSON.parseObject(str, (Class<Object>) NotificationCustomResult.class);
                    i.e(object, "parseObject(\n           …:class.java\n            )");
                    return f16910b.contains(((NotificationCustomResult) object).getType());
                } catch (Exception e10) {
                    a.b("FullScreenNotificationManager", i.l(e10.getMessage(), "ParseFullScreenUIError:"));
                    HashMap map2 = new HashMap();
                    map2.put(AHESnapshotModel.KEY_ERROR_MSG, e10.getMessage());
                    j.f("Page_Push", "ParseFullScreenUIError", map2);
                }
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-298690478")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-298690478", new Object[0])).booleanValue();
        }
        boolean z10 = f16911c != null;
        a.a("FullScreenNotificationManager", i.l(Boolean.valueOf(z10), "isShowingFullScreenNotification: "));
        return z10;
    }

    @JvmStatic
    public static final void p(@Nullable Integer num, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-434700888")) {
            iSurgeon.surgeon$dispatch("-434700888", new Object[]{num, Long.valueOf(j10)});
            return;
        }
        a.a("FullScreenNotificationManager", i.l(num, "setShowingFullScreenNotifyId: "));
        f16911c = num;
        if (num == null) {
            return;
        }
        f16913e.put(num, Long.valueOf(System.currentTimeMillis() + j10));
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0380  */
    /* JADX WARN: Code duplicated, block: B:106:0x038a  */
    /* JADX WARN: Code duplicated, block: B:109:0x03a9 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:110:0x03aa A[Catch: Exception -> 0x03b6, TryCatch #8 {Exception -> 0x03b6, blocks: (B:107:0x03a1, B:110:0x03aa, B:113:0x03b1), top: B:264:0x03a1 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x0406  */
    /* JADX WARN: Code duplicated, block: B:120:0x0418  */
    /* JADX WARN: Code duplicated, block: B:123:0x0423  */
    /* JADX WARN: Code duplicated, block: B:124:0x0425  */
    /* JADX WARN: Code duplicated, block: B:128:0x0437  */
    /* JADX WARN: Code duplicated, block: B:132:0x0444  */
    /* JADX WARN: Code duplicated, block: B:134:0x045f  */
    /* JADX WARN: Code duplicated, block: B:137:0x048b  */
    /* JADX WARN: Code duplicated, block: B:138:0x048d  */
    /* JADX WARN: Code duplicated, block: B:141:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:142:0x04c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:146:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:147:0x04eb A[Catch: Exception -> 0x058b, TryCatch #3 {Exception -> 0x058b, blocks: (B:144:0x04cc, B:148:0x04ef, B:150:0x0506, B:152:0x053a, B:153:0x053e, B:156:0x0553, B:158:0x057a, B:165:0x05a2, B:177:0x0627, B:179:0x062f, B:180:0x0633, B:188:0x065c, B:190:0x0664, B:191:0x0667, B:193:0x0676, B:197:0x06a4, B:199:0x06ac, B:208:0x06e9, B:210:0x06ed, B:212:0x0713, B:214:0x0723, B:220:0x074e, B:222:0x0756, B:216:0x0735, B:218:0x073d, B:200:0x06b1, B:202:0x06b5, B:204:0x06c0, B:205:0x06dd, B:207:0x06e5, B:194:0x0689, B:196:0x06a2, B:184:0x0647, B:187:0x0654, B:168:0x05f2, B:173:0x0612, B:176:0x061f, B:164:0x058f, B:147:0x04eb, B:181:0x063c, B:170:0x05fc), top: B:254:0x04cc, inners: #9, #12 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x053a A[Catch: Exception -> 0x058b, TryCatch #3 {Exception -> 0x058b, blocks: (B:144:0x04cc, B:148:0x04ef, B:150:0x0506, B:152:0x053a, B:153:0x053e, B:156:0x0553, B:158:0x057a, B:165:0x05a2, B:177:0x0627, B:179:0x062f, B:180:0x0633, B:188:0x065c, B:190:0x0664, B:191:0x0667, B:193:0x0676, B:197:0x06a4, B:199:0x06ac, B:208:0x06e9, B:210:0x06ed, B:212:0x0713, B:214:0x0723, B:220:0x074e, B:222:0x0756, B:216:0x0735, B:218:0x073d, B:200:0x06b1, B:202:0x06b5, B:204:0x06c0, B:205:0x06dd, B:207:0x06e5, B:194:0x0689, B:196:0x06a2, B:184:0x0647, B:187:0x0654, B:168:0x05f2, B:173:0x0612, B:176:0x061f, B:164:0x058f, B:147:0x04eb, B:181:0x063c, B:170:0x05fc), top: B:254:0x04cc, inners: #9, #12 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x0551  */
    /* JADX WARN: Code duplicated, block: B:156:0x0553 A[Catch: Exception -> 0x058b, TryCatch #3 {Exception -> 0x058b, blocks: (B:144:0x04cc, B:148:0x04ef, B:150:0x0506, B:152:0x053a, B:153:0x053e, B:156:0x0553, B:158:0x057a, B:165:0x05a2, B:177:0x0627, B:179:0x062f, B:180:0x0633, B:188:0x065c, B:190:0x0664, B:191:0x0667, B:193:0x0676, B:197:0x06a4, B:199:0x06ac, B:208:0x06e9, B:210:0x06ed, B:212:0x0713, B:214:0x0723, B:220:0x074e, B:222:0x0756, B:216:0x0735, B:218:0x073d, B:200:0x06b1, B:202:0x06b5, B:204:0x06c0, B:205:0x06dd, B:207:0x06e5, B:194:0x0689, B:196:0x06a2, B:184:0x0647, B:187:0x0654, B:168:0x05f2, B:173:0x0612, B:176:0x061f, B:164:0x058f, B:147:0x04eb, B:181:0x063c, B:170:0x05fc), top: B:254:0x04cc, inners: #9, #12 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x057a A[Catch: Exception -> 0x058b, TryCatch #3 {Exception -> 0x058b, blocks: (B:144:0x04cc, B:148:0x04ef, B:150:0x0506, B:152:0x053a, B:153:0x053e, B:156:0x0553, B:158:0x057a, B:165:0x05a2, B:177:0x0627, B:179:0x062f, B:180:0x0633, B:188:0x065c, B:190:0x0664, B:191:0x0667, B:193:0x0676, B:197:0x06a4, B:199:0x06ac, B:208:0x06e9, B:210:0x06ed, B:212:0x0713, B:214:0x0723, B:220:0x074e, B:222:0x0756, B:216:0x0735, B:218:0x073d, B:200:0x06b1, B:202:0x06b5, B:204:0x06c0, B:205:0x06dd, B:207:0x06e5, B:194:0x0689, B:196:0x06a2, B:184:0x0647, B:187:0x0654, B:168:0x05f2, B:173:0x0612, B:176:0x061f, B:164:0x058f, B:147:0x04eb, B:181:0x063c, B:170:0x05fc), top: B:254:0x04cc, inners: #9, #12 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x058f A[Catch: Exception -> 0x058b, TryCatch #3 {Exception -> 0x058b, blocks: (B:144:0x04cc, B:148:0x04ef, B:150:0x0506, B:152:0x053a, B:153:0x053e, B:156:0x0553, B:158:0x057a, B:165:0x05a2, B:177:0x0627, B:179:0x062f, B:180:0x0633, B:188:0x065c, B:190:0x0664, B:191:0x0667, B:193:0x0676, B:197:0x06a4, B:199:0x06ac, B:208:0x06e9, B:210:0x06ed, B:212:0x0713, B:214:0x0723, B:220:0x074e, B:222:0x0756, B:216:0x0735, B:218:0x073d, B:200:0x06b1, B:202:0x06b5, B:204:0x06c0, B:205:0x06dd, B:207:0x06e5, B:194:0x0689, B:196:0x06a2, B:184:0x0647, B:187:0x0654, B:168:0x05f2, B:173:0x0612, B:176:0x061f, B:164:0x058f, B:147:0x04eb, B:181:0x063c, B:170:0x05fc), top: B:254:0x04cc, inners: #9, #12 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x05f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:168:0x05f2 A[Catch: Exception -> 0x058b, TRY_LEAVE, TryCatch #3 {Exception -> 0x058b, blocks: (B:144:0x04cc, B:148:0x04ef, B:150:0x0506, B:152:0x053a, B:153:0x053e, B:156:0x0553, B:158:0x057a, B:165:0x05a2, B:177:0x0627, B:179:0x062f, B:180:0x0633, B:188:0x065c, B:190:0x0664, B:191:0x0667, B:193:0x0676, B:197:0x06a4, B:199:0x06ac, B:208:0x06e9, B:210:0x06ed, B:212:0x0713, B:214:0x0723, B:220:0x074e, B:222:0x0756, B:216:0x0735, B:218:0x073d, B:200:0x06b1, B:202:0x06b5, B:204:0x06c0, B:205:0x06dd, B:207:0x06e5, B:194:0x0689, B:196:0x06a2, B:184:0x0647, B:187:0x0654, B:168:0x05f2, B:173:0x0612, B:176:0x061f, B:164:0x058f, B:147:0x04eb, B:181:0x063c, B:170:0x05fc), top: B:254:0x04cc, inners: #9, #12 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x062f A[Catch: Exception -> 0x058b, TryCatch #3 {Exception -> 0x058b, blocks: (B:144:0x04cc, B:148:0x04ef, B:150:0x0506, B:152:0x053a, B:153:0x053e, B:156:0x0553, B:158:0x057a, B:165:0x05a2, B:177:0x0627, B:179:0x062f, B:180:0x0633, B:188:0x065c, B:190:0x0664, B:191:0x0667, B:193:0x0676, B:197:0x06a4, B:199:0x06ac, B:208:0x06e9, B:210:0x06ed, B:212:0x0713, B:214:0x0723, B:220:0x074e, B:222:0x0756, B:216:0x0735, B:218:0x073d, B:200:0x06b1, B:202:0x06b5, B:204:0x06c0, B:205:0x06dd, B:207:0x06e5, B:194:0x0689, B:196:0x06a2, B:184:0x0647, B:187:0x0654, B:168:0x05f2, B:173:0x0612, B:176:0x061f, B:164:0x058f, B:147:0x04eb, B:181:0x063c, B:170:0x05fc), top: B:254:0x04cc, inners: #9, #12 }] */
    /* JADX WARN: Code duplicated, block: B:190:0x0664 A[Catch: Exception -> 0x058b, TryCatch #3 {Exception -> 0x058b, blocks: (B:144:0x04cc, B:148:0x04ef, B:150:0x0506, B:152:0x053a, B:153:0x053e, B:156:0x0553, B:158:0x057a, B:165:0x05a2, B:177:0x0627, B:179:0x062f, B:180:0x0633, B:188:0x065c, B:190:0x0664, B:191:0x0667, B:193:0x0676, B:197:0x06a4, B:199:0x06ac, B:208:0x06e9, B:210:0x06ed, B:212:0x0713, B:214:0x0723, B:220:0x074e, B:222:0x0756, B:216:0x0735, B:218:0x073d, B:200:0x06b1, B:202:0x06b5, B:204:0x06c0, B:205:0x06dd, B:207:0x06e5, B:194:0x0689, B:196:0x06a2, B:184:0x0647, B:187:0x0654, B:168:0x05f2, B:173:0x0612, B:176:0x061f, B:164:0x058f, B:147:0x04eb, B:181:0x063c, B:170:0x05fc), top: B:254:0x04cc, inners: #9, #12 }] */
    /* JADX WARN: Code duplicated, block: B:193:0x0676 A[Catch: Exception -> 0x058b, TryCatch #3 {Exception -> 0x058b, blocks: (B:144:0x04cc, B:148:0x04ef, B:150:0x0506, B:152:0x053a, B:153:0x053e, B:156:0x0553, B:158:0x057a, B:165:0x05a2, B:177:0x0627, B:179:0x062f, B:180:0x0633, B:188:0x065c, B:190:0x0664, B:191:0x0667, B:193:0x0676, B:197:0x06a4, B:199:0x06ac, B:208:0x06e9, B:210:0x06ed, B:212:0x0713, B:214:0x0723, B:220:0x074e, B:222:0x0756, B:216:0x0735, B:218:0x073d, B:200:0x06b1, B:202:0x06b5, B:204:0x06c0, B:205:0x06dd, B:207:0x06e5, B:194:0x0689, B:196:0x06a2, B:184:0x0647, B:187:0x0654, B:168:0x05f2, B:173:0x0612, B:176:0x061f, B:164:0x058f, B:147:0x04eb, B:181:0x063c, B:170:0x05fc), top: B:254:0x04cc, inners: #9, #12 }] */
    /* JADX WARN: Code duplicated, block: B:194:0x0689 A[Catch: Exception -> 0x058b, TryCatch #3 {Exception -> 0x058b, blocks: (B:144:0x04cc, B:148:0x04ef, B:150:0x0506, B:152:0x053a, B:153:0x053e, B:156:0x0553, B:158:0x057a, B:165:0x05a2, B:177:0x0627, B:179:0x062f, B:180:0x0633, B:188:0x065c, B:190:0x0664, B:191:0x0667, B:193:0x0676, B:197:0x06a4, B:199:0x06ac, B:208:0x06e9, B:210:0x06ed, B:212:0x0713, B:214:0x0723, B:220:0x074e, B:222:0x0756, B:216:0x0735, B:218:0x073d, B:200:0x06b1, B:202:0x06b5, B:204:0x06c0, B:205:0x06dd, B:207:0x06e5, B:194:0x0689, B:196:0x06a2, B:184:0x0647, B:187:0x0654, B:168:0x05f2, B:173:0x0612, B:176:0x061f, B:164:0x058f, B:147:0x04eb, B:181:0x063c, B:170:0x05fc), top: B:254:0x04cc, inners: #9, #12 }] */
    /* JADX WARN: Code duplicated, block: B:196:0x06a2 A[Catch: Exception -> 0x058b, TryCatch #3 {Exception -> 0x058b, blocks: (B:144:0x04cc, B:148:0x04ef, B:150:0x0506, B:152:0x053a, B:153:0x053e, B:156:0x0553, B:158:0x057a, B:165:0x05a2, B:177:0x0627, B:179:0x062f, B:180:0x0633, B:188:0x065c, B:190:0x0664, B:191:0x0667, B:193:0x0676, B:197:0x06a4, B:199:0x06ac, B:208:0x06e9, B:210:0x06ed, B:212:0x0713, B:214:0x0723, B:220:0x074e, B:222:0x0756, B:216:0x0735, B:218:0x073d, B:200:0x06b1, B:202:0x06b5, B:204:0x06c0, B:205:0x06dd, B:207:0x06e5, B:194:0x0689, B:196:0x06a2, B:184:0x0647, B:187:0x0654, B:168:0x05f2, B:173:0x0612, B:176:0x061f, B:164:0x058f, B:147:0x04eb, B:181:0x063c, B:170:0x05fc), top: B:254:0x04cc, inners: #9, #12 }] */
    /* JADX WARN: Code duplicated, block: B:199:0x06ac A[Catch: Exception -> 0x058b, TryCatch #3 {Exception -> 0x058b, blocks: (B:144:0x04cc, B:148:0x04ef, B:150:0x0506, B:152:0x053a, B:153:0x053e, B:156:0x0553, B:158:0x057a, B:165:0x05a2, B:177:0x0627, B:179:0x062f, B:180:0x0633, B:188:0x065c, B:190:0x0664, B:191:0x0667, B:193:0x0676, B:197:0x06a4, B:199:0x06ac, B:208:0x06e9, B:210:0x06ed, B:212:0x0713, B:214:0x0723, B:220:0x074e, B:222:0x0756, B:216:0x0735, B:218:0x073d, B:200:0x06b1, B:202:0x06b5, B:204:0x06c0, B:205:0x06dd, B:207:0x06e5, B:194:0x0689, B:196:0x06a2, B:184:0x0647, B:187:0x0654, B:168:0x05f2, B:173:0x0612, B:176:0x061f, B:164:0x058f, B:147:0x04eb, B:181:0x063c, B:170:0x05fc), top: B:254:0x04cc, inners: #9, #12 }] */
    /* JADX WARN: Code duplicated, block: B:200:0x06b1 A[Catch: Exception -> 0x058b, TryCatch #3 {Exception -> 0x058b, blocks: (B:144:0x04cc, B:148:0x04ef, B:150:0x0506, B:152:0x053a, B:153:0x053e, B:156:0x0553, B:158:0x057a, B:165:0x05a2, B:177:0x0627, B:179:0x062f, B:180:0x0633, B:188:0x065c, B:190:0x0664, B:191:0x0667, B:193:0x0676, B:197:0x06a4, B:199:0x06ac, B:208:0x06e9, B:210:0x06ed, B:212:0x0713, B:214:0x0723, B:220:0x074e, B:222:0x0756, B:216:0x0735, B:218:0x073d, B:200:0x06b1, B:202:0x06b5, B:204:0x06c0, B:205:0x06dd, B:207:0x06e5, B:194:0x0689, B:196:0x06a2, B:184:0x0647, B:187:0x0654, B:168:0x05f2, B:173:0x0612, B:176:0x061f, B:164:0x058f, B:147:0x04eb, B:181:0x063c, B:170:0x05fc), top: B:254:0x04cc, inners: #9, #12 }] */
    /* JADX WARN: Code duplicated, block: B:202:0x06b5 A[Catch: Exception -> 0x058b, TryCatch #3 {Exception -> 0x058b, blocks: (B:144:0x04cc, B:148:0x04ef, B:150:0x0506, B:152:0x053a, B:153:0x053e, B:156:0x0553, B:158:0x057a, B:165:0x05a2, B:177:0x0627, B:179:0x062f, B:180:0x0633, B:188:0x065c, B:190:0x0664, B:191:0x0667, B:193:0x0676, B:197:0x06a4, B:199:0x06ac, B:208:0x06e9, B:210:0x06ed, B:212:0x0713, B:214:0x0723, B:220:0x074e, B:222:0x0756, B:216:0x0735, B:218:0x073d, B:200:0x06b1, B:202:0x06b5, B:204:0x06c0, B:205:0x06dd, B:207:0x06e5, B:194:0x0689, B:196:0x06a2, B:184:0x0647, B:187:0x0654, B:168:0x05f2, B:173:0x0612, B:176:0x061f, B:164:0x058f, B:147:0x04eb, B:181:0x063c, B:170:0x05fc), top: B:254:0x04cc, inners: #9, #12 }] */
    /* JADX WARN: Code duplicated, block: B:204:0x06c0 A[Catch: Exception -> 0x058b, TryCatch #3 {Exception -> 0x058b, blocks: (B:144:0x04cc, B:148:0x04ef, B:150:0x0506, B:152:0x053a, B:153:0x053e, B:156:0x0553, B:158:0x057a, B:165:0x05a2, B:177:0x0627, B:179:0x062f, B:180:0x0633, B:188:0x065c, B:190:0x0664, B:191:0x0667, B:193:0x0676, B:197:0x06a4, B:199:0x06ac, B:208:0x06e9, B:210:0x06ed, B:212:0x0713, B:214:0x0723, B:220:0x074e, B:222:0x0756, B:216:0x0735, B:218:0x073d, B:200:0x06b1, B:202:0x06b5, B:204:0x06c0, B:205:0x06dd, B:207:0x06e5, B:194:0x0689, B:196:0x06a2, B:184:0x0647, B:187:0x0654, B:168:0x05f2, B:173:0x0612, B:176:0x061f, B:164:0x058f, B:147:0x04eb, B:181:0x063c, B:170:0x05fc), top: B:254:0x04cc, inners: #9, #12 }] */
    /* JADX WARN: Code duplicated, block: B:205:0x06dd A[Catch: Exception -> 0x058b, TryCatch #3 {Exception -> 0x058b, blocks: (B:144:0x04cc, B:148:0x04ef, B:150:0x0506, B:152:0x053a, B:153:0x053e, B:156:0x0553, B:158:0x057a, B:165:0x05a2, B:177:0x0627, B:179:0x062f, B:180:0x0633, B:188:0x065c, B:190:0x0664, B:191:0x0667, B:193:0x0676, B:197:0x06a4, B:199:0x06ac, B:208:0x06e9, B:210:0x06ed, B:212:0x0713, B:214:0x0723, B:220:0x074e, B:222:0x0756, B:216:0x0735, B:218:0x073d, B:200:0x06b1, B:202:0x06b5, B:204:0x06c0, B:205:0x06dd, B:207:0x06e5, B:194:0x0689, B:196:0x06a2, B:184:0x0647, B:187:0x0654, B:168:0x05f2, B:173:0x0612, B:176:0x061f, B:164:0x058f, B:147:0x04eb, B:181:0x063c, B:170:0x05fc), top: B:254:0x04cc, inners: #9, #12 }] */
    /* JADX WARN: Code duplicated, block: B:207:0x06e5 A[Catch: Exception -> 0x058b, TryCatch #3 {Exception -> 0x058b, blocks: (B:144:0x04cc, B:148:0x04ef, B:150:0x0506, B:152:0x053a, B:153:0x053e, B:156:0x0553, B:158:0x057a, B:165:0x05a2, B:177:0x0627, B:179:0x062f, B:180:0x0633, B:188:0x065c, B:190:0x0664, B:191:0x0667, B:193:0x0676, B:197:0x06a4, B:199:0x06ac, B:208:0x06e9, B:210:0x06ed, B:212:0x0713, B:214:0x0723, B:220:0x074e, B:222:0x0756, B:216:0x0735, B:218:0x073d, B:200:0x06b1, B:202:0x06b5, B:204:0x06c0, B:205:0x06dd, B:207:0x06e5, B:194:0x0689, B:196:0x06a2, B:184:0x0647, B:187:0x0654, B:168:0x05f2, B:173:0x0612, B:176:0x061f, B:164:0x058f, B:147:0x04eb, B:181:0x063c, B:170:0x05fc), top: B:254:0x04cc, inners: #9, #12 }] */
    /* JADX WARN: Code duplicated, block: B:210:0x06ed A[Catch: Exception -> 0x058b, TryCatch #3 {Exception -> 0x058b, blocks: (B:144:0x04cc, B:148:0x04ef, B:150:0x0506, B:152:0x053a, B:153:0x053e, B:156:0x0553, B:158:0x057a, B:165:0x05a2, B:177:0x0627, B:179:0x062f, B:180:0x0633, B:188:0x065c, B:190:0x0664, B:191:0x0667, B:193:0x0676, B:197:0x06a4, B:199:0x06ac, B:208:0x06e9, B:210:0x06ed, B:212:0x0713, B:214:0x0723, B:220:0x074e, B:222:0x0756, B:216:0x0735, B:218:0x073d, B:200:0x06b1, B:202:0x06b5, B:204:0x06c0, B:205:0x06dd, B:207:0x06e5, B:194:0x0689, B:196:0x06a2, B:184:0x0647, B:187:0x0654, B:168:0x05f2, B:173:0x0612, B:176:0x061f, B:164:0x058f, B:147:0x04eb, B:181:0x063c, B:170:0x05fc), top: B:254:0x04cc, inners: #9, #12 }] */
    /* JADX WARN: Code duplicated, block: B:212:0x0713 A[Catch: Exception -> 0x058b, TryCatch #3 {Exception -> 0x058b, blocks: (B:144:0x04cc, B:148:0x04ef, B:150:0x0506, B:152:0x053a, B:153:0x053e, B:156:0x0553, B:158:0x057a, B:165:0x05a2, B:177:0x0627, B:179:0x062f, B:180:0x0633, B:188:0x065c, B:190:0x0664, B:191:0x0667, B:193:0x0676, B:197:0x06a4, B:199:0x06ac, B:208:0x06e9, B:210:0x06ed, B:212:0x0713, B:214:0x0723, B:220:0x074e, B:222:0x0756, B:216:0x0735, B:218:0x073d, B:200:0x06b1, B:202:0x06b5, B:204:0x06c0, B:205:0x06dd, B:207:0x06e5, B:194:0x0689, B:196:0x06a2, B:184:0x0647, B:187:0x0654, B:168:0x05f2, B:173:0x0612, B:176:0x061f, B:164:0x058f, B:147:0x04eb, B:181:0x063c, B:170:0x05fc), top: B:254:0x04cc, inners: #9, #12 }] */
    /* JADX WARN: Code duplicated, block: B:214:0x0723 A[Catch: Exception -> 0x058b, TryCatch #3 {Exception -> 0x058b, blocks: (B:144:0x04cc, B:148:0x04ef, B:150:0x0506, B:152:0x053a, B:153:0x053e, B:156:0x0553, B:158:0x057a, B:165:0x05a2, B:177:0x0627, B:179:0x062f, B:180:0x0633, B:188:0x065c, B:190:0x0664, B:191:0x0667, B:193:0x0676, B:197:0x06a4, B:199:0x06ac, B:208:0x06e9, B:210:0x06ed, B:212:0x0713, B:214:0x0723, B:220:0x074e, B:222:0x0756, B:216:0x0735, B:218:0x073d, B:200:0x06b1, B:202:0x06b5, B:204:0x06c0, B:205:0x06dd, B:207:0x06e5, B:194:0x0689, B:196:0x06a2, B:184:0x0647, B:187:0x0654, B:168:0x05f2, B:173:0x0612, B:176:0x061f, B:164:0x058f, B:147:0x04eb, B:181:0x063c, B:170:0x05fc), top: B:254:0x04cc, inners: #9, #12 }] */
    /* JADX WARN: Code duplicated, block: B:216:0x0735 A[Catch: Exception -> 0x058b, TryCatch #3 {Exception -> 0x058b, blocks: (B:144:0x04cc, B:148:0x04ef, B:150:0x0506, B:152:0x053a, B:153:0x053e, B:156:0x0553, B:158:0x057a, B:165:0x05a2, B:177:0x0627, B:179:0x062f, B:180:0x0633, B:188:0x065c, B:190:0x0664, B:191:0x0667, B:193:0x0676, B:197:0x06a4, B:199:0x06ac, B:208:0x06e9, B:210:0x06ed, B:212:0x0713, B:214:0x0723, B:220:0x074e, B:222:0x0756, B:216:0x0735, B:218:0x073d, B:200:0x06b1, B:202:0x06b5, B:204:0x06c0, B:205:0x06dd, B:207:0x06e5, B:194:0x0689, B:196:0x06a2, B:184:0x0647, B:187:0x0654, B:168:0x05f2, B:173:0x0612, B:176:0x061f, B:164:0x058f, B:147:0x04eb, B:181:0x063c, B:170:0x05fc), top: B:254:0x04cc, inners: #9, #12 }] */
    /* JADX WARN: Code duplicated, block: B:218:0x073d A[Catch: Exception -> 0x058b, TryCatch #3 {Exception -> 0x058b, blocks: (B:144:0x04cc, B:148:0x04ef, B:150:0x0506, B:152:0x053a, B:153:0x053e, B:156:0x0553, B:158:0x057a, B:165:0x05a2, B:177:0x0627, B:179:0x062f, B:180:0x0633, B:188:0x065c, B:190:0x0664, B:191:0x0667, B:193:0x0676, B:197:0x06a4, B:199:0x06ac, B:208:0x06e9, B:210:0x06ed, B:212:0x0713, B:214:0x0723, B:220:0x074e, B:222:0x0756, B:216:0x0735, B:218:0x073d, B:200:0x06b1, B:202:0x06b5, B:204:0x06c0, B:205:0x06dd, B:207:0x06e5, B:194:0x0689, B:196:0x06a2, B:184:0x0647, B:187:0x0654, B:168:0x05f2, B:173:0x0612, B:176:0x061f, B:164:0x058f, B:147:0x04eb, B:181:0x063c, B:170:0x05fc), top: B:254:0x04cc, inners: #9, #12 }] */
    /* JADX WARN: Code duplicated, block: B:219:0x074c  */
    /* JADX WARN: Code duplicated, block: B:222:0x0756 A[Catch: Exception -> 0x058b, TRY_LEAVE, TryCatch #3 {Exception -> 0x058b, blocks: (B:144:0x04cc, B:148:0x04ef, B:150:0x0506, B:152:0x053a, B:153:0x053e, B:156:0x0553, B:158:0x057a, B:165:0x05a2, B:177:0x0627, B:179:0x062f, B:180:0x0633, B:188:0x065c, B:190:0x0664, B:191:0x0667, B:193:0x0676, B:197:0x06a4, B:199:0x06ac, B:208:0x06e9, B:210:0x06ed, B:212:0x0713, B:214:0x0723, B:220:0x074e, B:222:0x0756, B:216:0x0735, B:218:0x073d, B:200:0x06b1, B:202:0x06b5, B:204:0x06c0, B:205:0x06dd, B:207:0x06e5, B:194:0x0689, B:196:0x06a2, B:184:0x0647, B:187:0x0654, B:168:0x05f2, B:173:0x0612, B:176:0x061f, B:164:0x058f, B:147:0x04eb, B:181:0x063c, B:170:0x05fc), top: B:254:0x04cc, inners: #9, #12 }] */
    /* JADX WARN: Code duplicated, block: B:225:0x0766  */
    /* JADX WARN: Code duplicated, block: B:227:0x076d A[Catch: Exception -> 0x077b, TryCatch #2 {Exception -> 0x077b, blocks: (B:224:0x0761, B:230:0x077d, B:232:0x0795, B:233:0x07aa, B:227:0x076d), top: B:253:0x06eb }] */
    /* JADX WARN: Code duplicated, block: B:232:0x0795 A[Catch: Exception -> 0x077b, TryCatch #2 {Exception -> 0x077b, blocks: (B:224:0x0761, B:230:0x077d, B:232:0x0795, B:233:0x07aa, B:227:0x076d), top: B:253:0x06eb }] */
    /* JADX WARN: Code duplicated, block: B:233:0x07aa A[Catch: Exception -> 0x077b, TRY_LEAVE, TryCatch #2 {Exception -> 0x077b, blocks: (B:224:0x0761, B:230:0x077d, B:232:0x0795, B:233:0x07aa, B:227:0x076d), top: B:253:0x06eb }] */
    /* JADX WARN: Code duplicated, block: B:237:0x07c9  */
    /* JADX WARN: Code duplicated, block: B:238:0x07cc  */
    /* JADX WARN: Code duplicated, block: B:240:0x07d7  */
    /* JADX WARN: Code duplicated, block: B:254:0x04cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x03a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:0x043a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:284:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x01fe A[PHI: r25 r27 r28 r29 r30 r31 r32
      0x01fe: PHI (r25v10 java.lang.String) = (r25v8 java.lang.String), (r25v8 java.lang.String), (r25v11 java.lang.String) binds: [B:102:0x037c, B:126:0x0433, B:60:0x01f0] A[DONT_GENERATE, DONT_INLINE]
      0x01fe: PHI (r27v10 java.util.HashMap) = (r27v8 java.util.HashMap), (r27v8 java.util.HashMap), (r27v11 java.util.HashMap) binds: [B:102:0x037c, B:126:0x0433, B:60:0x01f0] A[DONT_GENERATE, DONT_INLINE]
      0x01fe: PHI (r28v9 java.lang.String) = (r28v7 java.lang.String), (r28v7 java.lang.String), (r28v10 java.lang.String) binds: [B:102:0x037c, B:126:0x0433, B:60:0x01f0] A[DONT_GENERATE, DONT_INLINE]
      0x01fe: PHI (r29v11 com.alibaba.aliexpresshd.notification.PushMessageExt) = 
      (r29v9 com.alibaba.aliexpresshd.notification.PushMessageExt)
      (r29v9 com.alibaba.aliexpresshd.notification.PushMessageExt)
      (r29v12 com.alibaba.aliexpresshd.notification.PushMessageExt)
     binds: [B:102:0x037c, B:126:0x0433, B:60:0x01f0] A[DONT_GENERATE, DONT_INLINE]
      0x01fe: PHI (r30v6 xg.g) = (r30v4 xg.g), (r30v4 xg.g), (r30v7 xg.g) binds: [B:102:0x037c, B:126:0x0433, B:60:0x01f0] A[DONT_GENERATE, DONT_INLINE]
      0x01fe: PHI (r31v10 java.lang.String) = (r31v8 java.lang.String), (r31v8 java.lang.String), (r31v11 java.lang.String) binds: [B:102:0x037c, B:126:0x0433, B:60:0x01f0] A[DONT_GENERATE, DONT_INLINE]
      0x01fe: PHI (r32v9 long) = (r32v7 long), (r32v7 long), (r32v10 long) binds: [B:102:0x037c, B:126:0x0433, B:60:0x01f0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Instruction removed from duplicated block: B:204:0x06c0, please report this as an issue */
    @JvmStatic
    public static final void q(@NotNull Context context) {
        String name;
        char c10;
        StatusBarNotification[] activeNotifications;
        int i10;
        HashMap map;
        String str;
        int i11;
        HashMap map2;
        long j10;
        String str2;
        boolean zCanUseFullScreenIntent;
        NotificationCustomResult notificationCustomResultH;
        NotificationCustomResult notificationCustomResult;
        PushMessageExt pushMessageExt;
        String str3;
        g gVar;
        boolean zBooleanValue;
        ISurgeon iSurgeon;
        double dDoubleValue;
        long jRound;
        long jCurrentTimeMillis;
        ISurgeon iSurgeon2;
        long jB;
        boolean zBooleanValue2;
        String fatigueControl;
        Double dF;
        boolean zBooleanValue3;
        ISurgeon iSurgeon3;
        int iIntValue;
        int i12;
        String str4;
        Thread threadCurrentThread;
        String name2;
        String str5;
        ISurgeon iSurgeon4;
        String message;
        String str6;
        Thread threadCurrentThread2;
        String name3;
        zi.b bVarA;
        String detail;
        PushMessageExt pushMessageExt2;
        g gVar2;
        NotificationCustomResult notificationCustomResultH2;
        v vVar;
        Ref.LongRef longRef;
        NotificationCustomResult notificationCustomResultH3;
        Map<String, String> map3;
        ISurgeon iSurgeon5;
        String str7;
        int i13;
        v vVar2;
        Context context2;
        String strL;
        String string;
        String string2;
        Map<String, String> map4;
        String str8;
        String str9;
        String str10;
        String string3;
        String string4;
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-2144715744")) {
            iSurgeon6.surgeon$dispatch("-2144715744", new Object[]{context});
            return;
        }
        i.f(context, "context");
        String strC = u.c(context);
        Thread threadCurrentThread3 = Thread.currentThread();
        if (threadCurrentThread3 == null || (name = threadCurrentThread3.getName()) == null) {
            name = CodeInputView.EMPTY_TEXT;
        }
        StringBuilder sb2 = new StringBuilder("showFullScreenNotificationIfNeeded,process:");
        sb2.append((Object) strC);
        String str11 = ",thread:";
        sb2.append(",thread:");
        sb2.append(name);
        sb2.append(",enableFullScreenNotify:");
        sb2.append(f16912d);
        a.a("FullScreenNotificationManager", sb2.toString());
        HashMap map5 = new HashMap();
        char c11 = 3;
        String str12 = "Page_Push";
        if (!f16912d) {
            map5.put("enable", SplashScreen.track.spmD);
            map5.put("enableFullScreenNotify", "false");
            j.d("Page_Push", "FullScreenNotifySwitch", map5);
            return;
        }
        if (TextUtils.isEmpty(f16914f)) {
            c10 = 1;
        } else {
            String str13 = f16914f;
            c10 = 1;
            String str14 = Build.MANUFACTURER;
            i.e(str14, "MANUFACTURER");
            Locale locale = Locale.getDefault();
            i.e(locale, "getDefault()");
            String lowerCase = str14.toLowerCase(locale);
            i.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            if (w.u(str13, lowerCase, false)) {
                map5.put("enable", SplashScreen.track.spmD);
                map5.put("blacklist", f16914f);
                Locale locale2 = Locale.getDefault();
                i.e(locale2, "getDefault()");
                String lowerCase2 = str14.toLowerCase(locale2);
                i.e(lowerCase2, "(this as java.lang.String).toLowerCase(locale)");
                map5.put("brand", lowerCase2);
                j.d("Page_Push", "FullScreenNotifySwitch", map5);
                return;
            }
        }
        map5.put("enable", "1");
        map5.put("threadName", name);
        map5.put("processName", strC);
        j.d("Page_Push", "FullScreenNotifySwitch", map5);
        Object systemService = com.aidc.immortal.a.f6247a.getSystemService("notification");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.app.NotificationManager");
        }
        NotificationManager notificationManager = (NotificationManager) systemService;
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                activeNotifications = notificationManager.getActiveNotifications();
            } catch (Exception e10) {
                HashMap map6 = new HashMap();
                String message2 = e10.getMessage();
                if (message2 == null) {
                    message2 = r11;
                }
                map6.put(AHESnapshotModel.KEY_ERROR_MSG, message2);
                j.f("Page_Push", "getActiveNotifications_error", map6);
                activeNotifications = null;
            }
            if (activeNotifications == null) {
                return;
            }
            Arrays.sort(activeNotifications, new c());
            int length = activeNotifications.length;
            int i14 = 0;
            while (i14 < length) {
                StatusBarNotification statusBarNotification = activeNotifications[i14];
                int i15 = i14 + 1;
                int id = statusBarNotification.getId();
                long j11 = statusBarNotification.getNotification().when;
                a.a("FullScreenNotificationManager", "activeNotification,id:" + id + ",when:" + j11);
                if (id != Integer.MAX_VALUE) {
                    Bundle bundle = statusBarNotification.getNotification().extras;
                    String string5 = bundle == null ? null : bundle.getString("pushMessage");
                    try {
                        PushMessageExt pushMessageExt3 = (PushMessageExt) JSON.parseObject(string5, PushMessageExt.class);
                        a.a("FullScreenNotificationManager", i.l(string5, "activeNotification,pushMessageString:"));
                        if (n(pushMessageExt3)) {
                            g gVar3 = f16909a;
                            ISurgeon iSurgeon7 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon7, "619773493")) {
                                i10 = length;
                                i11 = i15;
                                Object[] objArr = new Object[2];
                                objArr[0] = gVar3;
                                objArr[c10] = pushMessageExt3;
                                zBooleanValue3 = ((Boolean) iSurgeon7.surgeon$dispatch("619773493", objArr)).booleanValue();
                                pushMessageExt = pushMessageExt3;
                                str3 = "pushMessage";
                                map2 = map5;
                                str11 = str11;
                                j11 = j11;
                                str2 = ",when:";
                                gVar = gVar3;
                            } else {
                                i10 = length;
                                i11 = i15;
                                ISurgeon iSurgeon8 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon8, "-1712475802")) {
                                    zCanUseFullScreenIntent = ((Boolean) iSurgeon8.surgeon$dispatch("-1712475802", new Object[]{gVar3})).booleanValue();
                                } else {
                                    NotificationManager notificationManager2 = (NotificationManager) ContextCompat.d(com.aidc.immortal.a.f6247a, NotificationManager.class);
                                    zCanUseFullScreenIntent = (Build.VERSION.SDK_INT < 34 || notificationManager2 == null) ? true : notificationManager2.canUseFullScreenIntent();
                                }
                                a.a("FullScreenNotificationManager", i.l(Boolean.valueOf(zCanUseFullScreenIntent), "canShowFullScreenNotification systemFullScreenNotifyAllowed:"));
                                if (!zCanUseFullScreenIntent || pushMessageExt3 == null || (notificationCustomResultH = gVar3.h(pushMessageExt3)) == null) {
                                    pushMessageExt = pushMessageExt3;
                                    str3 = "pushMessage";
                                    map2 = map5;
                                    str11 = str11;
                                    j11 = j11;
                                    str2 = ",when:";
                                    gVar = gVar3;
                                } else {
                                    ISurgeon iSurgeon9 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon9, "-1676519461")) {
                                        notificationCustomResult = notificationCustomResultH;
                                        zBooleanValue = ((Boolean) iSurgeon9.surgeon$dispatch("-1676519461", new Object[]{gVar3, notificationCustomResult})).booleanValue();
                                        pushMessageExt = pushMessageExt3;
                                        str3 = "pushMessage";
                                        map2 = map5;
                                        str11 = str11;
                                        j11 = j11;
                                        str2 = ",when:";
                                        gVar = gVar3;
                                    } else {
                                        notificationCustomResult = notificationCustomResultH;
                                        String fsTimeStart = notificationCustomResult.getFsTimeStart();
                                        String fsTimeEnd = notificationCustomResult.getFsTimeEnd();
                                        try {
                                            i.e(fsTimeStart, "fsTimeStart");
                                            map2 = map5;
                                            str2 = ",when:";
                                            try {
                                                List listM = w.M(fsTimeStart, new String[]{":"}, 0, 6);
                                                int i16 = Integer.parseInt((String) listM.get(0));
                                                int i17 = Integer.parseInt((String) listM.get(1));
                                                int i18 = Integer.parseInt((String) listM.get(2));
                                                i.e(fsTimeEnd, "fsTimeEnd");
                                                pushMessageExt = pushMessageExt3;
                                                str3 = "pushMessage";
                                                try {
                                                    List listM2 = w.M(fsTimeEnd, new String[]{":"}, 0, 6);
                                                    int i19 = Integer.parseInt((String) listM2.get(0));
                                                    int i20 = Integer.parseInt((String) listM2.get(1));
                                                    int i21 = Integer.parseInt((String) listM2.get(2));
                                                    Calendar calendar = Calendar.getInstance();
                                                    gVar = gVar3;
                                                    try {
                                                        int i22 = calendar.get(11);
                                                        str11 = str11;
                                                        try {
                                                            int i23 = calendar.get(12);
                                                            j11 = j11;
                                                            try {
                                                                int i24 = calendar.get(13);
                                                                a.a("FullScreenNotificationManager", "isDeviceCurrentTimeAllowed,startHour:" + i16 + ",startMin:" + i17 + ",startSec:" + i18 + ",endHour:" + i19 + ",endMin:" + i20 + ",endSec:" + i21 + ",currentHour:" + i22 + ",currentMin:" + i23 + ",currentSec:" + i24);
                                                                int i25 = (i23 * 60) + (i22 * 3600) + i24;
                                                                zBooleanValue = ((i17 * 60) + (i16 * 3600)) + i18 <= i25 && i25 <= ((i20 * 60) + (i19 * 3600)) + i21;
                                                            } catch (Exception e11) {
                                                                e = e11;
                                                                HashMap map7 = new HashMap();
                                                                map7.put(AHESnapshotModel.KEY_ERROR_MSG, e.getMessage());
                                                                j.f(str12, "isDeviceCurrentTimeAllowed_Error", map7);
                                                            }
                                                        } catch (Exception e12) {
                                                            e = e12;
                                                            j11 = j11;
                                                            HashMap map8 = new HashMap();
                                                            map8.put(AHESnapshotModel.KEY_ERROR_MSG, e.getMessage());
                                                            j.f(str12, "isDeviceCurrentTimeAllowed_Error", map8);
                                                            a.a("FullScreenNotificationManager", i.l(Boolean.valueOf(zBooleanValue), "canShowFullScreenNotification deviceCurrentTimeAllowed:"));
                                                            if (!zBooleanValue) {
                                                                iSurgeon = $surgeonFlag;
                                                                if (InstrumentAPI.support(iSurgeon, "918478692")) {
                                                                    zBooleanValue2 = ((Boolean) iSurgeon.surgeon$dispatch("918478692", new Object[]{gVar, notificationCustomResult})).booleanValue();
                                                                } else {
                                                                    try {
                                                                        fatigueControl = notificationCustomResult.getFatigueControl();
                                                                        dDoubleValue = 0.0d;
                                                                        if (fatigueControl == null) {
                                                                            dDoubleValue = dF.doubleValue();
                                                                        }
                                                                    } catch (Exception e13) {
                                                                        a.b("FullScreenNotificationManager", i.l(e13.getMessage(), "ParseFullScreenUIError:"));
                                                                        HashMap map9 = new HashMap();
                                                                        map9.put(AHESnapshotModel.KEY_ERROR_MSG, e13.getMessage());
                                                                        j.f(str12, "isFatigueAllowed_Error", map9);
                                                                        dDoubleValue = 24.0d;
                                                                    }
                                                                    jRound = Math.round(dDoubleValue * 3600000.0d);
                                                                    StringBuilder sbA = androidx.concurrent.futures.a.a(jRound, "isFatigueAllowed, fatigueControl: ", ", server fatigueControl: ");
                                                                    sbA.append((Object) notificationCustomResult.getFatigueControl());
                                                                    a.a("FullScreenNotificationManager", sbA.toString());
                                                                    jCurrentTimeMillis = System.currentTimeMillis();
                                                                    iSurgeon2 = $surgeonFlag;
                                                                    if (InstrumentAPI.support(iSurgeon2, "206675435")) {
                                                                        jB = ((Long) iSurgeon2.surgeon$dispatch("206675435", new Object[]{gVar})).longValue();
                                                                    } else {
                                                                        jB = h.f16915a.b();
                                                                    }
                                                                    if (jCurrentTimeMillis - jB > jRound) {
                                                                        zBooleanValue2 = true;
                                                                    } else {
                                                                        zBooleanValue2 = false;
                                                                    }
                                                                }
                                                                a.a("FullScreenNotificationManager", i.l(Boolean.valueOf(zBooleanValue2), "canShowFullScreenNotification fatigueAllowed:"));
                                                                if (!zBooleanValue2) {
                                                                    zBooleanValue3 = true;
                                                                } else {
                                                                    zBooleanValue3 = false;
                                                                }
                                                            } else {
                                                                zBooleanValue3 = false;
                                                            }
                                                            if (zBooleanValue3) {
                                                                iSurgeon3 = $surgeonFlag;
                                                                if (InstrumentAPI.support(iSurgeon3, "-297975234")) {
                                                                    iIntValue = ((Integer) iSurgeon3.surgeon$dispatch("-297975234", new Object[]{gVar, Integer.valueOf(id)})).intValue();
                                                                } else {
                                                                    iIntValue = id + 1;
                                                                }
                                                                i12 = iIntValue;
                                                                StringBuilder sbB = androidx.recyclerview.widget.b.b(id, "showFullScreenNotificationIfNeeded notifyId:", i12, ",fullScreenNotifyId:", ",showTime:");
                                                                sbB.append(j11);
                                                                sbB.append(",process:");
                                                                sbB.append((Object) u.c(context));
                                                                str4 = str11;
                                                                sbB.append(str4);
                                                                threadCurrentThread = Thread.currentThread();
                                                                if (threadCurrentThread == null) {
                                                                    name2 = null;
                                                                } else {
                                                                    name2 = threadCurrentThread.getName();
                                                                }
                                                                sbB.append((Object) name2);
                                                                a.a("FullScreenNotificationManager", sbB.toString());
                                                                str5 = "/2131820551";
                                                                iSurgeon4 = $surgeonFlag;
                                                                if (InstrumentAPI.support(iSurgeon4, "-1383947187")) {
                                                                    Integer numValueOf = Integer.valueOf(i12);
                                                                    Object[] objArr2 = new Object[4];
                                                                    objArr2[0] = gVar;
                                                                    objArr2[1] = context;
                                                                    objArr2[2] = numValueOf;
                                                                    objArr2[c11] = pushMessageExt;
                                                                    iSurgeon4.surgeon$dispatch("-1383947187", objArr2);
                                                                    return;
                                                                }
                                                                if (pushMessageExt == null) {
                                                                    return;
                                                                }
                                                                try {
                                                                    StringBuilder sb3 = new StringBuilder("createFullScreenNotification,fullScreenNotifyId:");
                                                                    sb3.append(i12);
                                                                    sb3.append(',');
                                                                    sb3.append((Object) u.c(context));
                                                                    sb3.append(str4);
                                                                    threadCurrentThread2 = Thread.currentThread();
                                                                    if (threadCurrentThread2 == null) {
                                                                        name3 = null;
                                                                    } else {
                                                                        name3 = threadCurrentThread2.getName();
                                                                    }
                                                                    sb3.append((Object) name3);
                                                                    a.a("FullScreenNotificationManager", sb3.toString());
                                                                    zi.d.b(context).getClass();
                                                                    bVarA = zi.d.a();
                                                                    v vVar3 = bVarA.f17476a;
                                                                    bVarA.f17476a.f1759z.icon = TaobaoIntentService.getNotificationIcon();
                                                                    vVar3.c(true);
                                                                    bVarA.f17476a.f1744k = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
                                                                    vVar3.h(BitmapFactory.decodeResource(context.getResources(), 2131232401));
                                                                    bVarA.c(pushMessageExt.getSubject());
                                                                    detail = pushMessageExt.getDetail();
                                                                    if (TextUtils.isEmpty(detail)) {
                                                                        detail = zi.b.b();
                                                                    }
                                                                    bVarA.f17476a.d(detail);
                                                                    vVar3.f(-1);
                                                                    pushMessageExt2 = pushMessageExt;
                                                                    gVar2 = gVar;
                                                                    notificationCustomResultH2 = gVar2.h(pushMessageExt2);
                                                                    if (notificationCustomResultH2 == null) {
                                                                        return;
                                                                    }
                                                                    PendingIntent broadcast = PendingIntent.getBroadcast(context, vg.f.f16674b.incrementAndGet(), gVar2.d(context, pushMessageExt2, i12), 201326592);
                                                                    vVar = new v(context, null);
                                                                    Notification notification = vVar.f1759z;
                                                                    notification.icon = 2131232394;
                                                                    if (gVar2.m(notificationCustomResultH2)) {
                                                                        vVar.h(BitmapFactory.decodeResource(context.getResources(), 2131232401));
                                                                    } else {
                                                                        vVar.h(BitmapFactory.decodeResource(context.getResources(), 2131232401));
                                                                    }
                                                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                                                    a.a("FullScreenNotificationManager", "createFullScreenNotification,fullScreenNotifyId:" + i12 + ",currentTimeMillis:" + jCurrentTimeMillis2);
                                                                    vVar.f1738e = v.b(pushMessageExt2.getSubject());
                                                                    vVar.f1739f = v.b(pushMessageExt2.getDetail());
                                                                    vVar.f1740g = null;
                                                                    notification.deleteIntent = broadcast;
                                                                    vVar.f1744k = 2;
                                                                    notification.when = jCurrentTimeMillis2;
                                                                    vVar.c(true);
                                                                    dh.e.g(vVar, pushMessageExt2);
                                                                    longRef = new Ref.LongRef();
                                                                    longRef.element = 5000L;
                                                                    notificationCustomResultH3 = gVar2.h(pushMessageExt2);
                                                                    if (notificationCustomResultH3 == null) {
                                                                        try {
                                                                            String disappearTime = notificationCustomResultH3.getDisappearTime();
                                                                            i.e(disappearTime, "it.disappearTime");
                                                                            longRef.element = Long.parseLong(disappearTime) * ((long) 1000);
                                                                        } catch (Exception e14) {
                                                                            HashMap map10 = new HashMap();
                                                                            String message3 = e14.getMessage();
                                                                            if (message3 == null) {
                                                                                message3 = r11;
                                                                            }
                                                                            map10.put(AHESnapshotModel.KEY_ERROR_MSG, message3);
                                                                            j.f(str12, "ParseFullScreenDisappearError", map10);
                                                                        }
                                                                    }
                                                                    if (longRef.element <= 0) {
                                                                        longRef.element = 5000L;
                                                                    }
                                                                    vVar.f1757x = longRef.element;
                                                                    Bundle bundle2 = new Bundle();
                                                                    try {
                                                                        bundle2.putString(str3, JSON.toJSONString(pushMessageExt2));
                                                                    } catch (Exception e15) {
                                                                        HashMap map11 = new HashMap();
                                                                        String message4 = e15.getMessage();
                                                                        if (message4 == null) {
                                                                            message4 = CodeInputView.EMPTY_TEXT;
                                                                        }
                                                                        map11.put(AHESnapshotModel.KEY_ERROR_MSG, message4);
                                                                        j.f(str12, "PushMessageToJSONError", map11);
                                                                    }
                                                                    vVar.f1750q = bundle2;
                                                                    if (dh.v.a()) {
                                                                        vVar.f1752s = 1;
                                                                    }
                                                                    map3 = pushMessageExt2.exts;
                                                                    i.e(map3, "push.exts");
                                                                    iSurgeon5 = $surgeonFlag;
                                                                    if (InstrumentAPI.support(iSurgeon5, "63101227")) {
                                                                        iSurgeon5.surgeon$dispatch("63101227", new Object[]{gVar2, vVar, map3});
                                                                    } else {
                                                                        str7 = map3.get(TaobaoIntentService.THREAD_ID);
                                                                        a.a("FullScreenNotificationManager", i.l(str7, "setGroup(threadId);threadId: "));
                                                                        if (!TextUtils.isEmpty(str7)) {
                                                                            vVar.f1747n = str7;
                                                                        }
                                                                    }
                                                                    if (q.a()) {
                                                                        q.e(context, vVar, null);
                                                                    } else if (Build.VERSION.SDK_INT < 26) {
                                                                        if (TaobaoIntentService.PUSH_CUSTOM_AUDIO.equals(pushMessageExt2.sound)) {
                                                                            vVar.i(Uri.parse("android.resource://" + ((Object) context.getPackageName()) + str5));
                                                                        } else if (q.c(pushMessageExt2.sound)) {
                                                                            q.e(context, vVar, null);
                                                                        }
                                                                    }
                                                                    i13 = Build.VERSION.SDK_INT;
                                                                    try {
                                                                        if (i13 >= 26) {
                                                                            strL = "ae.channel.id";
                                                                            string = context.getString(2131889284);
                                                                            string2 = context.getString(2131889281);
                                                                            map4 = pushMessageExt2.exts;
                                                                            i.e(map4, "push.exts");
                                                                            if (x.a(map4.get(TaobaoIntentService.INTERRUPTION_LEVEL), TaobaoIntentService.TIME_SENSITIVE)) {
                                                                                str10 = map4.get(TaobaoIntentService.CHANNEL_ID);
                                                                                if (x.a(str10, TaobaoIntentService.ALIEXPRESS_TRANSACTION_REMINDER_CHANNEL_ID)) {
                                                                                    string3 = context.getString(2131889286);
                                                                                    string4 = context.getString(2131889285);
                                                                                } else if (x.a(str10, TaobaoIntentService.ALIEXPRESS_LOGISTICS_REMINDER_CHANNEL_ID)) {
                                                                                    string3 = context.getString(2131889283);
                                                                                    string4 = context.getString(2131889282);
                                                                                } else {
                                                                                    str8 = string;
                                                                                    str9 = string2;
                                                                                }
                                                                                strL = str10;
                                                                                str9 = string4;
                                                                                str8 = string3;
                                                                            } else {
                                                                                str8 = string;
                                                                                str9 = string2;
                                                                            }
                                                                            if (q.d(pushMessageExt2.sound)) {
                                                                                strL = i.l(".sound", strL);
                                                                            }
                                                                            context2 = context;
                                                                            l.a(context2, strL, str8, 4, str9, pushMessageExt2, vVar);
                                                                            vVar2 = vVar;
                                                                        } else {
                                                                            vVar2 = vVar;
                                                                            context2 = context;
                                                                            if (i13 < 24) {
                                                                                bVarA.a(pushMessageExt2.getSubject(), pushMessageExt2.getDetail());
                                                                            }
                                                                        }
                                                                        vVar2.f1749p = "alarm";
                                                                        vVar2.f1741h = gVar2.f(context2, pushMessageExt2, i12);
                                                                        vVar2.g(128, true);
                                                                        if (gVar2.m(notificationCustomResultH2)) {
                                                                            gVar2.c(context2, vVar2, pushMessageExt2, i12, notificationCustomResultH2, longRef.element, new f(vVar2, pushMessageExt2, i12, longRef));
                                                                            return;
                                                                        } else {
                                                                            gVar2.e(vVar2, pushMessageExt2, i12, longRef.element);
                                                                            return;
                                                                        }
                                                                    } catch (Exception e16) {
                                                                        e = e16;
                                                                    }
                                                                } catch (Exception e17) {
                                                                    e = e17;
                                                                    str5 = str12;
                                                                }
                                                                HashMap map12 = new HashMap();
                                                                message = e.getMessage();
                                                                if (message == null) {
                                                                    str6 = r11;
                                                                } else {
                                                                    str6 = message;
                                                                }
                                                                map12.put(AHESnapshotModel.KEY_ERROR_MSG, str6);
                                                                j.f(str5, "CreateFullScreenNotificationError", map12);
                                                                return;
                                                            }
                                                            str = str11;
                                                            j10 = j11;
                                                            a.a("FullScreenNotificationManager", "none fullScreenNotification,notifyId:" + id + str2 + j10);
                                                            map = map2;
                                                            str11 = str;
                                                            map5 = map;
                                                            str12 = str12;
                                                            activeNotifications = activeNotifications;
                                                            length = i10;
                                                            i14 = i11;
                                                            c11 = 3;
                                                            c10 = 1;
                                                        }
                                                    } catch (Exception e18) {
                                                        e = e18;
                                                        str11 = str11;
                                                    }
                                                } catch (Exception e19) {
                                                    e = e19;
                                                    gVar = gVar3;
                                                    HashMap map13 = new HashMap();
                                                    map13.put(AHESnapshotModel.KEY_ERROR_MSG, e.getMessage());
                                                    j.f(str12, "isDeviceCurrentTimeAllowed_Error", map13);
                                                    a.a("FullScreenNotificationManager", i.l(Boolean.valueOf(zBooleanValue), "canShowFullScreenNotification deviceCurrentTimeAllowed:"));
                                                    if (!zBooleanValue) {
                                                        zBooleanValue3 = false;
                                                    } else {
                                                        iSurgeon = $surgeonFlag;
                                                        if (InstrumentAPI.support(iSurgeon, "918478692")) {
                                                            zBooleanValue2 = ((Boolean) iSurgeon.surgeon$dispatch("918478692", new Object[]{gVar, notificationCustomResult})).booleanValue();
                                                        } else {
                                                            fatigueControl = notificationCustomResult.getFatigueControl();
                                                            dDoubleValue = 0.0d;
                                                            if (fatigueControl == null) {
                                                                dDoubleValue = dF.doubleValue();
                                                            }
                                                            jRound = Math.round(dDoubleValue * 3600000.0d);
                                                            StringBuilder sbA2 = androidx.concurrent.futures.a.a(jRound, "isFatigueAllowed, fatigueControl: ", ", server fatigueControl: ");
                                                            sbA2.append((Object) notificationCustomResult.getFatigueControl());
                                                            a.a("FullScreenNotificationManager", sbA2.toString());
                                                            jCurrentTimeMillis = System.currentTimeMillis();
                                                            iSurgeon2 = $surgeonFlag;
                                                            if (InstrumentAPI.support(iSurgeon2, "206675435")) {
                                                                jB = ((Long) iSurgeon2.surgeon$dispatch("206675435", new Object[]{gVar})).longValue();
                                                            } else {
                                                                jB = h.f16915a.b();
                                                            }
                                                            if (jCurrentTimeMillis - jB > jRound) {
                                                                zBooleanValue2 = true;
                                                            } else {
                                                                zBooleanValue2 = false;
                                                            }
                                                        }
                                                        a.a("FullScreenNotificationManager", i.l(Boolean.valueOf(zBooleanValue2), "canShowFullScreenNotification fatigueAllowed:"));
                                                        if (!zBooleanValue2) {
                                                            zBooleanValue3 = false;
                                                        } else {
                                                            zBooleanValue3 = true;
                                                        }
                                                    }
                                                    if (zBooleanValue3) {
                                                        iSurgeon3 = $surgeonFlag;
                                                        if (InstrumentAPI.support(iSurgeon3, "-297975234")) {
                                                            iIntValue = ((Integer) iSurgeon3.surgeon$dispatch("-297975234", new Object[]{gVar, Integer.valueOf(id)})).intValue();
                                                        } else {
                                                            iIntValue = id + 1;
                                                        }
                                                        i12 = iIntValue;
                                                        StringBuilder sbB2 = androidx.recyclerview.widget.b.b(id, "showFullScreenNotificationIfNeeded notifyId:", i12, ",fullScreenNotifyId:", ",showTime:");
                                                        sbB2.append(j11);
                                                        sbB2.append(",process:");
                                                        sbB2.append((Object) u.c(context));
                                                        str4 = str11;
                                                        sbB2.append(str4);
                                                        threadCurrentThread = Thread.currentThread();
                                                        if (threadCurrentThread == null) {
                                                            name2 = null;
                                                        } else {
                                                            name2 = threadCurrentThread.getName();
                                                        }
                                                        sbB2.append((Object) name2);
                                                        a.a("FullScreenNotificationManager", sbB2.toString());
                                                        str5 = "/2131820551";
                                                        iSurgeon4 = $surgeonFlag;
                                                        if (InstrumentAPI.support(iSurgeon4, "-1383947187")) {
                                                            Integer numValueOf2 = Integer.valueOf(i12);
                                                            Object[] objArr3 = new Object[4];
                                                            objArr3[0] = gVar;
                                                            objArr3[1] = context;
                                                            objArr3[2] = numValueOf2;
                                                            objArr3[c11] = pushMessageExt;
                                                            iSurgeon4.surgeon$dispatch("-1383947187", objArr3);
                                                            return;
                                                        }
                                                        if (pushMessageExt == null) {
                                                            return;
                                                        }
                                                        StringBuilder sb4 = new StringBuilder("createFullScreenNotification,fullScreenNotifyId:");
                                                        sb4.append(i12);
                                                        sb4.append(',');
                                                        sb4.append((Object) u.c(context));
                                                        sb4.append(str4);
                                                        threadCurrentThread2 = Thread.currentThread();
                                                        if (threadCurrentThread2 == null) {
                                                            name3 = null;
                                                        } else {
                                                            name3 = threadCurrentThread2.getName();
                                                        }
                                                        sb4.append((Object) name3);
                                                        a.a("FullScreenNotificationManager", sb4.toString());
                                                        zi.d.b(context).getClass();
                                                        bVarA = zi.d.a();
                                                        v vVar4 = bVarA.f17476a;
                                                        bVarA.f17476a.f1759z.icon = TaobaoIntentService.getNotificationIcon();
                                                        vVar4.c(true);
                                                        bVarA.f17476a.f1744k = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
                                                        vVar4.h(BitmapFactory.decodeResource(context.getResources(), 2131232401));
                                                        bVarA.c(pushMessageExt.getSubject());
                                                        detail = pushMessageExt.getDetail();
                                                        if (TextUtils.isEmpty(detail)) {
                                                            detail = zi.b.b();
                                                        }
                                                        bVarA.f17476a.d(detail);
                                                        vVar4.f(-1);
                                                        pushMessageExt2 = pushMessageExt;
                                                        gVar2 = gVar;
                                                        notificationCustomResultH2 = gVar2.h(pushMessageExt2);
                                                        if (notificationCustomResultH2 == null) {
                                                            return;
                                                        }
                                                        PendingIntent broadcast2 = PendingIntent.getBroadcast(context, vg.f.f16674b.incrementAndGet(), gVar2.d(context, pushMessageExt2, i12), 201326592);
                                                        vVar = new v(context, null);
                                                        Notification notification2 = vVar.f1759z;
                                                        notification2.icon = 2131232394;
                                                        if (gVar2.m(notificationCustomResultH2)) {
                                                            vVar.h(BitmapFactory.decodeResource(context.getResources(), 2131232401));
                                                        } else {
                                                            vVar.h(BitmapFactory.decodeResource(context.getResources(), 2131232401));
                                                        }
                                                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                                                        a.a("FullScreenNotificationManager", "createFullScreenNotification,fullScreenNotifyId:" + i12 + ",currentTimeMillis:" + jCurrentTimeMillis3);
                                                        vVar.f1738e = v.b(pushMessageExt2.getSubject());
                                                        vVar.f1739f = v.b(pushMessageExt2.getDetail());
                                                        vVar.f1740g = null;
                                                        notification2.deleteIntent = broadcast2;
                                                        vVar.f1744k = 2;
                                                        notification2.when = jCurrentTimeMillis3;
                                                        vVar.c(true);
                                                        dh.e.g(vVar, pushMessageExt2);
                                                        longRef = new Ref.LongRef();
                                                        longRef.element = 5000L;
                                                        notificationCustomResultH3 = gVar2.h(pushMessageExt2);
                                                        if (notificationCustomResultH3 == null) {
                                                            String disappearTime2 = notificationCustomResultH3.getDisappearTime();
                                                            i.e(disappearTime2, "it.disappearTime");
                                                            longRef.element = Long.parseLong(disappearTime2) * ((long) 1000);
                                                        }
                                                        if (longRef.element <= 0) {
                                                            longRef.element = 5000L;
                                                        }
                                                        vVar.f1757x = longRef.element;
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putString(str3, JSON.toJSONString(pushMessageExt2));
                                                        vVar.f1750q = bundle3;
                                                        if (dh.v.a()) {
                                                            vVar.f1752s = 1;
                                                        }
                                                        map3 = pushMessageExt2.exts;
                                                        i.e(map3, "push.exts");
                                                        iSurgeon5 = $surgeonFlag;
                                                        if (InstrumentAPI.support(iSurgeon5, "63101227")) {
                                                            iSurgeon5.surgeon$dispatch("63101227", new Object[]{gVar2, vVar, map3});
                                                        } else {
                                                            str7 = map3.get(TaobaoIntentService.THREAD_ID);
                                                            a.a("FullScreenNotificationManager", i.l(str7, "setGroup(threadId);threadId: "));
                                                            if (!TextUtils.isEmpty(str7)) {
                                                                vVar.f1747n = str7;
                                                            }
                                                        }
                                                        if (q.a()) {
                                                            q.e(context, vVar, null);
                                                        } else if (Build.VERSION.SDK_INT < 26) {
                                                            if (TaobaoIntentService.PUSH_CUSTOM_AUDIO.equals(pushMessageExt2.sound)) {
                                                                vVar.i(Uri.parse("android.resource://" + ((Object) context.getPackageName()) + str5));
                                                            } else if (q.c(pushMessageExt2.sound)) {
                                                                q.e(context, vVar, null);
                                                            }
                                                        }
                                                        i13 = Build.VERSION.SDK_INT;
                                                        if (i13 >= 26) {
                                                            strL = "ae.channel.id";
                                                            string = context.getString(2131889284);
                                                            string2 = context.getString(2131889281);
                                                            map4 = pushMessageExt2.exts;
                                                            i.e(map4, "push.exts");
                                                            if (x.a(map4.get(TaobaoIntentService.INTERRUPTION_LEVEL), TaobaoIntentService.TIME_SENSITIVE)) {
                                                                str10 = map4.get(TaobaoIntentService.CHANNEL_ID);
                                                                if (x.a(str10, TaobaoIntentService.ALIEXPRESS_TRANSACTION_REMINDER_CHANNEL_ID)) {
                                                                    string3 = context.getString(2131889286);
                                                                    string4 = context.getString(2131889285);
                                                                } else if (x.a(str10, TaobaoIntentService.ALIEXPRESS_LOGISTICS_REMINDER_CHANNEL_ID)) {
                                                                    string3 = context.getString(2131889283);
                                                                    string4 = context.getString(2131889282);
                                                                } else {
                                                                    str8 = string;
                                                                    str9 = string2;
                                                                }
                                                                strL = str10;
                                                                str9 = string4;
                                                                str8 = string3;
                                                            } else {
                                                                str8 = string;
                                                                str9 = string2;
                                                            }
                                                            if (q.d(pushMessageExt2.sound)) {
                                                                strL = i.l(".sound", strL);
                                                            }
                                                            context2 = context;
                                                            l.a(context2, strL, str8, 4, str9, pushMessageExt2, vVar);
                                                            vVar2 = vVar;
                                                        } else {
                                                            vVar2 = vVar;
                                                            context2 = context;
                                                            if (i13 < 24) {
                                                                bVarA.a(pushMessageExt2.getSubject(), pushMessageExt2.getDetail());
                                                            }
                                                        }
                                                        vVar2.f1749p = "alarm";
                                                        vVar2.f1741h = gVar2.f(context2, pushMessageExt2, i12);
                                                        vVar2.g(128, true);
                                                        if (gVar2.m(notificationCustomResultH2)) {
                                                            gVar2.c(context2, vVar2, pushMessageExt2, i12, notificationCustomResultH2, longRef.element, new f(vVar2, pushMessageExt2, i12, longRef));
                                                            return;
                                                        } else {
                                                            gVar2.e(vVar2, pushMessageExt2, i12, longRef.element);
                                                            return;
                                                        }
                                                        HashMap map14 = new HashMap();
                                                        message = e.getMessage();
                                                        if (message == null) {
                                                            str6 = r11;
                                                        } else {
                                                            str6 = message;
                                                        }
                                                        map14.put(AHESnapshotModel.KEY_ERROR_MSG, str6);
                                                        j.f(str5, "CreateFullScreenNotificationError", map14);
                                                        return;
                                                    }
                                                    str = str11;
                                                    j10 = j11;
                                                    a.a("FullScreenNotificationManager", "none fullScreenNotification,notifyId:" + id + str2 + j10);
                                                    map = map2;
                                                    str11 = str;
                                                    map5 = map;
                                                    str12 = str12;
                                                    activeNotifications = activeNotifications;
                                                    length = i10;
                                                    i14 = i11;
                                                    c11 = 3;
                                                    c10 = 1;
                                                }
                                            } catch (Exception e20) {
                                                e = e20;
                                                pushMessageExt = pushMessageExt3;
                                                str3 = "pushMessage";
                                            }
                                        } catch (Exception e21) {
                                            e = e21;
                                            pushMessageExt = pushMessageExt3;
                                            str3 = "pushMessage";
                                            map2 = map5;
                                            str2 = ",when:";
                                        }
                                    }
                                    a.a("FullScreenNotificationManager", i.l(Boolean.valueOf(zBooleanValue), "canShowFullScreenNotification deviceCurrentTimeAllowed:"));
                                    if (!zBooleanValue) {
                                        iSurgeon = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon, "918478692")) {
                                            zBooleanValue2 = ((Boolean) iSurgeon.surgeon$dispatch("918478692", new Object[]{gVar, notificationCustomResult})).booleanValue();
                                        } else {
                                            fatigueControl = notificationCustomResult.getFatigueControl();
                                            dDoubleValue = 0.0d;
                                            if (fatigueControl == null && (dF = s.f(fatigueControl)) != null) {
                                                dDoubleValue = dF.doubleValue();
                                            }
                                            jRound = Math.round(dDoubleValue * 3600000.0d);
                                            StringBuilder sbA3 = androidx.concurrent.futures.a.a(jRound, "isFatigueAllowed, fatigueControl: ", ", server fatigueControl: ");
                                            sbA3.append((Object) notificationCustomResult.getFatigueControl());
                                            a.a("FullScreenNotificationManager", sbA3.toString());
                                            jCurrentTimeMillis = System.currentTimeMillis();
                                            iSurgeon2 = $surgeonFlag;
                                            if (InstrumentAPI.support(iSurgeon2, "206675435")) {
                                                jB = ((Long) iSurgeon2.surgeon$dispatch("206675435", new Object[]{gVar})).longValue();
                                            } else {
                                                jB = h.f16915a.b();
                                            }
                                            if (jCurrentTimeMillis - jB > jRound) {
                                                zBooleanValue2 = true;
                                            } else {
                                                zBooleanValue2 = false;
                                            }
                                        }
                                        a.a("FullScreenNotificationManager", i.l(Boolean.valueOf(zBooleanValue2), "canShowFullScreenNotification fatigueAllowed:"));
                                        if (!zBooleanValue2) {
                                            zBooleanValue3 = true;
                                        }
                                    }
                                }
                                zBooleanValue3 = false;
                            }
                            if (zBooleanValue3) {
                                iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-297975234")) {
                                    iIntValue = ((Integer) iSurgeon3.surgeon$dispatch("-297975234", new Object[]{gVar, Integer.valueOf(id)})).intValue();
                                } else {
                                    iIntValue = id + 1;
                                }
                                i12 = iIntValue;
                                StringBuilder sbB3 = androidx.recyclerview.widget.b.b(id, "showFullScreenNotificationIfNeeded notifyId:", i12, ",fullScreenNotifyId:", ",showTime:");
                                sbB3.append(j11);
                                sbB3.append(",process:");
                                sbB3.append((Object) u.c(context));
                                str4 = str11;
                                sbB3.append(str4);
                                threadCurrentThread = Thread.currentThread();
                                if (threadCurrentThread == null) {
                                    name2 = null;
                                } else {
                                    name2 = threadCurrentThread.getName();
                                }
                                sbB3.append((Object) name2);
                                a.a("FullScreenNotificationManager", sbB3.toString());
                                str5 = "/2131820551";
                                iSurgeon4 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon4, "-1383947187")) {
                                    Integer numValueOf3 = Integer.valueOf(i12);
                                    Object[] objArr4 = new Object[4];
                                    objArr4[0] = gVar;
                                    objArr4[1] = context;
                                    objArr4[2] = numValueOf3;
                                    objArr4[c11] = pushMessageExt;
                                    iSurgeon4.surgeon$dispatch("-1383947187", objArr4);
                                    return;
                                }
                                if (pushMessageExt == null) {
                                    return;
                                }
                                StringBuilder sb5 = new StringBuilder("createFullScreenNotification,fullScreenNotifyId:");
                                sb5.append(i12);
                                sb5.append(',');
                                sb5.append((Object) u.c(context));
                                sb5.append(str4);
                                threadCurrentThread2 = Thread.currentThread();
                                if (threadCurrentThread2 == null) {
                                    name3 = null;
                                } else {
                                    name3 = threadCurrentThread2.getName();
                                }
                                sb5.append((Object) name3);
                                a.a("FullScreenNotificationManager", sb5.toString());
                                zi.d.b(context).getClass();
                                bVarA = zi.d.a();
                                v vVar5 = bVarA.f17476a;
                                bVarA.f17476a.f1759z.icon = TaobaoIntentService.getNotificationIcon();
                                vVar5.c(true);
                                bVarA.f17476a.f1744k = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
                                vVar5.h(BitmapFactory.decodeResource(context.getResources(), 2131232401));
                                bVarA.c(pushMessageExt.getSubject());
                                detail = pushMessageExt.getDetail();
                                if (TextUtils.isEmpty(detail)) {
                                    detail = zi.b.b();
                                }
                                bVarA.f17476a.d(detail);
                                vVar5.f(-1);
                                pushMessageExt2 = pushMessageExt;
                                gVar2 = gVar;
                                notificationCustomResultH2 = gVar2.h(pushMessageExt2);
                                if (notificationCustomResultH2 == null) {
                                    return;
                                }
                                PendingIntent broadcast3 = PendingIntent.getBroadcast(context, vg.f.f16674b.incrementAndGet(), gVar2.d(context, pushMessageExt2, i12), 201326592);
                                vVar = new v(context, null);
                                Notification notification3 = vVar.f1759z;
                                notification3.icon = 2131232394;
                                if (gVar2.m(notificationCustomResultH2) || !ug.a.g().l()) {
                                    vVar.h(BitmapFactory.decodeResource(context.getResources(), 2131232401));
                                }
                                long jCurrentTimeMillis4 = System.currentTimeMillis();
                                a.a("FullScreenNotificationManager", "createFullScreenNotification,fullScreenNotifyId:" + i12 + ",currentTimeMillis:" + jCurrentTimeMillis4);
                                vVar.f1738e = v.b(pushMessageExt2.getSubject());
                                vVar.f1739f = v.b(pushMessageExt2.getDetail());
                                vVar.f1740g = null;
                                notification3.deleteIntent = broadcast3;
                                vVar.f1744k = 2;
                                notification3.when = jCurrentTimeMillis4;
                                vVar.c(true);
                                dh.e.g(vVar, pushMessageExt2);
                                longRef = new Ref.LongRef();
                                longRef.element = 5000L;
                                notificationCustomResultH3 = gVar2.h(pushMessageExt2);
                                if (notificationCustomResultH3 == null && !TextUtils.isEmpty(notificationCustomResultH3.getDisappearTime())) {
                                    String disappearTime3 = notificationCustomResultH3.getDisappearTime();
                                    i.e(disappearTime3, "it.disappearTime");
                                    longRef.element = Long.parseLong(disappearTime3) * ((long) 1000);
                                }
                                if (longRef.element <= 0) {
                                    longRef.element = 5000L;
                                }
                                vVar.f1757x = longRef.element;
                                Bundle bundle4 = new Bundle();
                                bundle4.putString(str3, JSON.toJSONString(pushMessageExt2));
                                vVar.f1750q = bundle4;
                                if (dh.v.a()) {
                                    vVar.f1752s = 1;
                                }
                                map3 = pushMessageExt2.exts;
                                i.e(map3, "push.exts");
                                iSurgeon5 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon5, "63101227")) {
                                    iSurgeon5.surgeon$dispatch("63101227", new Object[]{gVar2, vVar, map3});
                                } else {
                                    str7 = map3.get(TaobaoIntentService.THREAD_ID);
                                    a.a("FullScreenNotificationManager", i.l(str7, "setGroup(threadId);threadId: "));
                                    if (!TextUtils.isEmpty(str7)) {
                                        vVar.f1747n = str7;
                                    }
                                }
                                if (q.a()) {
                                    q.e(context, vVar, null);
                                } else if (Build.VERSION.SDK_INT < 26) {
                                    if (TaobaoIntentService.PUSH_CUSTOM_AUDIO.equals(pushMessageExt2.sound)) {
                                        vVar.i(Uri.parse("android.resource://" + ((Object) context.getPackageName()) + str5));
                                    } else if (q.c(pushMessageExt2.sound)) {
                                        q.e(context, vVar, null);
                                    }
                                }
                                i13 = Build.VERSION.SDK_INT;
                                if (i13 >= 26) {
                                    strL = "ae.channel.id";
                                    string = context.getString(2131889284);
                                    string2 = context.getString(2131889281);
                                    map4 = pushMessageExt2.exts;
                                    i.e(map4, "push.exts");
                                    if (x.a(map4.get(TaobaoIntentService.INTERRUPTION_LEVEL), TaobaoIntentService.TIME_SENSITIVE)) {
                                        str10 = map4.get(TaobaoIntentService.CHANNEL_ID);
                                        if (x.a(str10, TaobaoIntentService.ALIEXPRESS_TRANSACTION_REMINDER_CHANNEL_ID)) {
                                            string3 = context.getString(2131889286);
                                            string4 = context.getString(2131889285);
                                        } else if (x.a(str10, TaobaoIntentService.ALIEXPRESS_LOGISTICS_REMINDER_CHANNEL_ID)) {
                                            string3 = context.getString(2131889283);
                                            string4 = context.getString(2131889282);
                                        } else {
                                            str8 = string;
                                            str9 = string2;
                                        }
                                        strL = str10;
                                        str9 = string4;
                                        str8 = string3;
                                    } else {
                                        str8 = string;
                                        str9 = string2;
                                    }
                                    if (q.d(pushMessageExt2.sound)) {
                                        strL = i.l(".sound", strL);
                                    }
                                    context2 = context;
                                    l.a(context2, strL, str8, 4, str9, pushMessageExt2, vVar);
                                    vVar2 = vVar;
                                } else {
                                    vVar2 = vVar;
                                    context2 = context;
                                    if (i13 < 24) {
                                        bVarA.a(pushMessageExt2.getSubject(), pushMessageExt2.getDetail());
                                    }
                                }
                                vVar2.f1749p = "alarm";
                                vVar2.f1741h = gVar2.f(context2, pushMessageExt2, i12);
                                vVar2.g(128, true);
                                if (gVar2.m(notificationCustomResultH2)) {
                                    gVar2.c(context2, vVar2, pushMessageExt2, i12, notificationCustomResultH2, longRef.element, new f(vVar2, pushMessageExt2, i12, longRef));
                                    return;
                                } else {
                                    gVar2.e(vVar2, pushMessageExt2, i12, longRef.element);
                                    return;
                                }
                                HashMap map15 = new HashMap();
                                message = e.getMessage();
                                if (message == null) {
                                    str6 = r11;
                                } else {
                                    str6 = message;
                                }
                                map15.put(AHESnapshotModel.KEY_ERROR_MSG, str6);
                                j.f(str5, "CreateFullScreenNotificationError", map15);
                                return;
                            }
                            str = str11;
                            j10 = j11;
                        } else {
                            i10 = length;
                            map2 = map5;
                            str = str11;
                            i11 = i15;
                            j10 = j11;
                            str2 = ",when:";
                        }
                        a.a("FullScreenNotificationManager", "none fullScreenNotification,notifyId:" + id + str2 + j10);
                        map = map2;
                    } catch (Exception unused) {
                        str12 = str12;
                        activeNotifications = activeNotifications;
                        i10 = length;
                        str = str11;
                        i11 = i15;
                        map = map5;
                        j.f(str12, "ParsePushMessageError", map);
                    }
                } else {
                    str12 = str12;
                    activeNotifications = activeNotifications;
                    i10 = length;
                    map = map5;
                    str = str11;
                    i11 = i15;
                }
                str11 = str;
                map5 = map;
                str12 = str12;
                activeNotifications = activeNotifications;
                length = i10;
                i14 = i11;
                c11 = 3;
                c10 = 1;
            }
        }
    }

    public final void c(Context context, v vVar, PushMessageExt pushMessageExt, int i10, NotificationCustomResult notificationCustomResult, long j10, f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-496342748")) {
            iSurgeon.surgeon$dispatch("-496342748", new Object[]{this, context, vVar, pushMessageExt, Integer.valueOf(i10), notificationCustomResult, Long.valueOf(j10), fVar});
            return;
        }
        String bgExpSubUrl = notificationCustomResult.getBgExpSubUrl();
        String url = pushMessageExt.getUrl();
        qg.a aVar = new qg.a(vVar, i10);
        if (TextUtils.isEmpty(bgExpSubUrl)) {
            bgExpSubUrl = ((PushMessage) pushMessageExt).icon;
        }
        if (TextUtils.isEmpty(bgExpSubUrl)) {
            bgExpSubUrl = "https://ae-pic-a1.aliexpress-media.com/kf/S3202a1fd05e940859020df980d18f5a21.png";
        }
        String str = bgExpSubUrl;
        aVar.c(str, new e(url, fVar, context, notificationCustomResult, pushMessageExt, str, vVar, aVar, i10, j10));
    }

    public final Intent d(Context context, PushMessageExt pushMessageExt, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "817472119")) {
            return (Intent) iSurgeon.surgeon$dispatch("817472119", new Object[]{this, context, pushMessageExt, Integer.valueOf(i10)});
        }
        Intent intentB = android.taobao.windvane.jsbridge.api.c.b("com.alibaba.aliexpresshd.notification.delete.action");
        intentB.setPackage(context.getPackageName());
        try {
            intentB.putExtra("task_uuid", pushMessageExt.getTask_uuid());
            intentB.putExtra("url", pushMessageExt.getUrl());
            intentB.putExtra("title", pushMessageExt.getSubject());
            intentB.putExtra("seid", pushMessageExt.getSeid());
            intentB.putExtra("AliAgooMsgID", pushMessageExt.messageId);
            intentB.putExtra("agoo_notify_id", i10);
            if (n(pushMessageExt)) {
                intentB.putExtra("isFullScreenNotify", true);
                return intentB;
            }
        } catch (Exception e10) {
            HashMap map = new HashMap();
            map.put(AHESnapshotModel.KEY_ERROR_MSG, i.l(CodeInputView.EMPTY_TEXT, e10.getMessage()));
            j.f("Page_Push", "FullScreenBuildDeleteIntent_Error", map);
        }
        return intentB;
    }

    public final void e(v vVar, PushMessageExt pushMessageExt, int i10, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-30819703")) {
            iSurgeon.surgeon$dispatch("-30819703", new Object[]{this, vVar, pushMessageExt, Integer.valueOf(i10), Long.valueOf(j10)});
            return;
        }
        try {
            if (TextUtils.isEmpty(pushMessageExt.getImg())) {
                new qg.e(vVar, pushMessageExt.getIcon(), i10).c();
            } else {
                new qg.b(vVar, i10, pushMessageExt.getIcon(), pushMessageExt.getImg(), ((PushMessage) pushMessageExt).detail).d();
            }
            h.f16915a.d(System.currentTimeMillis());
            p(f16911c, j10);
            j.d("Page_Push", "FullScreenNotify_Show_NormalUI", (Map) null);
        } catch (Exception e10) {
            HashMap map = new HashMap();
            String message = e10.getMessage();
            if (message == null) {
                message = CodeInputView.EMPTY_TEXT;
            }
            map.put(AHESnapshotModel.KEY_ERROR_MSG, message);
            j.f("Page_Push", "CreateFullScreenNormalUIError", map);
        }
    }

    public final PendingIntent f(Context context, PushMessageExt pushMessageExt, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "449342253")) {
            return (PendingIntent) iSurgeon.surgeon$dispatch("449342253", new Object[]{this, context, pushMessageExt, Integer.valueOf(i10)});
        }
        Intent intent = new Intent();
        intent.putExtra("isFullScreenNotify", true);
        Intent intentA = rg.c.a(context, intent, i10);
        i.e(intentA, "getIntent(context, msgIntent, fullScreenNotifyId)");
        intentA.setFlags(335544320);
        intentA.putExtra("url", pushMessageExt.getUrl());
        intentA.putExtra("title", pushMessageExt.getSubject());
        intentA.putExtra("from", "push");
        intentA.putExtra("type", "icbu_ae_web");
        intentA.putExtra("seid", pushMessageExt.getSeid());
        intentA.putExtra("task_uuid", pushMessageExt.getTask_uuid());
        intentA.putExtra("AliAgooMsgID", pushMessageExt.messageId);
        PendingIntent activity = PendingIntent.getActivity(context, 0, intentA, 201326592);
        i.e(activity, "getActivity(\n           ….FLAG_IMMUTABLE\n        )");
        return activity;
    }

    public final NotificationCustomResult h(PushMessageExt pushMessageExt) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1750037400")) {
            return (NotificationCustomResult) iSurgeon.surgeon$dispatch("1750037400", new Object[]{this, pushMessageExt});
        }
        Map<String, String> map = pushMessageExt.exts;
        if (map != null) {
            String str = map.get("fullScreenNotify");
            if (!TextUtils.isEmpty(str)) {
                try {
                    Object object = JSON.parseObject(str, (Class<Object>) NotificationCustomResult.class);
                    i.e(object, "{\n            JSONObject…a\n            )\n        }");
                    return (NotificationCustomResult) object;
                } catch (Exception e10) {
                    a.b("FullScreenNotificationManager", i.l(e10.getMessage(), "ParseFullScreenUIError:"));
                    HashMap map2 = new HashMap();
                    map2.put(AHESnapshotModel.KEY_ERROR_MSG, e10.getMessage());
                    j.f("Page_Push", "ParseFullScreenUIError", map2);
                    return null;
                }
            }
        }
        return null;
    }

    public final boolean m(NotificationCustomResult notificationCustomResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1275185771")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1275185771", new Object[]{this, notificationCustomResult})).booleanValue();
        }
        return "Y".equals(notificationCustomResult.getCustomUI()) && ug.a.g().n();
    }
}
