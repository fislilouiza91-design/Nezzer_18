package com.alibaba.aliexpresshd.push.automaticallyopen;

import aj1.j;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.core.app.z;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpresshd.PushPullUpWorker;
import com.alibaba.aliexpresshd.notification.PushMessageExt;
import com.alibaba.aliexpresshd.push.automaticallyopen.AutomaticallyOpenManager;
import com.alibaba.aliexpresshd.push.pojo.NotificationCustomResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.api.pojo.PushMessage;
import com.aliexpress.service.utils.u;
import d61.e;
import d61.f;
import dh.k;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xf.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class AutomaticallyOpenManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final AutomaticallyOpenManager f8753a = new AutomaticallyOpenManager();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/alibaba/aliexpresshd/push/automaticallyopen/AutomaticallyOpenManager$OpenType;", CodeInputView.EMPTY_TEXT, "(Ljava/lang/String;I)V", "RECEIVE_PUSH", "USER_PRESENT", "module-push_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum OpenType {
        RECEIVE_PUSH,
        USER_PRESENT
    }

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8754a;

        static {
            int[] iArr = new int[OpenType.values().length];
            iArr[OpenType.RECEIVE_PUSH.ordinal()] = 1;
            iArr[OpenType.USER_PRESENT.ordinal()] = 2;
            f8754a = iArr;
        }
    }

    public static l a(f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-426411969")) {
            return (l) iSurgeon.surgeon$dispatch("-426411969", new Object[]{eVar});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        int iIntValue = InstrumentAPI.support(iSurgeon2, "598701087") ? ((Integer) iSurgeon2.surgeon$dispatch("598701087", new Object[0])).intValue() : b.b(0, "automatically_open_notifyId");
        sf.a.a("AutomaticallyOpenManager", "cancelAutomaticallyOpenNotification,process:" + ((Object) u.c(com.aidc.immortal.a.f6247a)) + ",automaticallyOpenNotifyId:" + iIntValue);
        if (iIntValue != 0) {
            new z(com.aidc.immortal.a.f6247a).b(iIntValue);
            f8753a.h(0, 0L, false);
            HashMap map = new HashMap();
            map.put("automaticallyOpenNotifyId", String.valueOf(iIntValue));
            j.d("Page_Push", "cancelAutomaticallyOpenNotification", map);
        }
        return l.a;
    }

    public static l b(int i10, String str, OpenType openType, f.e eVar) {
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1312170187")) {
            return (l) iSurgeon.surgeon$dispatch("1312170187", new Object[]{Integer.valueOf(i10), str, openType, eVar});
        }
        i.f(openType, "$openType");
        f8753a.h(i10, System.currentTimeMillis(), true);
        HashMap map = new HashMap();
        map.put("url", str);
        if (openType == OpenType.RECEIVE_PUSH) {
            str2 = "receivePush";
        } else {
            str2 = openType == OpenType.USER_PRESENT ? "userPresent" : CodeInputView.EMPTY_TEXT;
        }
        map.put("openType", str2);
        j.d("Page_Push", "AutomaticallyOpenApp", map);
        sf.a.a("AutomaticallyOpenManager", "openAppByOpenTypeIfNeeded success, url:" + ((Object) str) + ",notifyId:" + i10 + ", openType:" + openType);
        return l.a;
    }

    public static l c(f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1896989351")) {
            return (l) iSurgeon.surgeon$dispatch("1896989351", new Object[]{eVar});
        }
        f8753a.h(0, 0L, false);
        return l.a;
    }

    public static void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1847564547")) {
            iSurgeon.surgeon$dispatch("-1847564547", new Object[0]);
        } else {
            e.b().b(new androidx.core.os.l());
        }
    }

    @JvmStatic
    public static final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "779658844")) {
            iSurgeon.surgeon$dispatch("779658844", new Object[0]);
        } else {
            new Handler(Looper.getMainLooper()).postDelayed(new sg1.b(1), 300L);
        }
    }

    @JvmStatic
    public static final boolean f(@Nullable PushMessageExt pushMessageExt) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-48392249")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-48392249", new Object[]{pushMessageExt})).booleanValue();
        }
        Map<String, String> map = pushMessageExt.exts;
        if (map == null) {
            return false;
        }
        return !TextUtils.isEmpty(map.get("automaticallyOpen"));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:29:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:44:0x016a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0179  */
    /* JADX WARN: Code duplicated, block: B:48:0x0185  */
    /* JADX WARN: Code duplicated, block: B:49:0x0187  */
    /* JADX WARN: Code duplicated, block: B:52:0x01af  */
    /* JADX WARN: Code duplicated, block: B:54:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:56:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:57:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:59:0x01de  */
    /* JADX WARN: Code duplicated, block: B:64:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:69:0x0232  */
    /* JADX WARN: Code duplicated, block: B:70:0x023a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0244  */
    /* JADX WARN: Code duplicated, block: B:74:0x0247  */
    /* JADX WARN: Code duplicated, block: B:76:0x0253  */
    /* JADX WARN: Code duplicated, block: B:78:0x0259  */
    /* JADX WARN: Code duplicated, block: B:91:0x01e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0100 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @JvmStatic
    public static final void g(@Nullable PushMessageExt pushMessageExt, final int i10, @NotNull final OpenType openType) throws NoWhenBranchMatchedException {
        NotificationCustomResult notificationCustomResult;
        NotificationCustomResult notificationCustomResult2;
        ISurgeon iSurgeon;
        double dDoubleValue;
        AutomaticallyOpenManager automaticallyOpenManager;
        long jRound;
        long jCurrentTimeMillis;
        ISurgeon iSurgeon2;
        char c10;
        long jC;
        boolean zBooleanValue;
        String fatigueControl;
        Double dF;
        ISurgeon iSurgeon3;
        long jCurrentTimeMillis2;
        String engTime;
        boolean zBooleanValue2;
        int i11;
        boolean zIsEmpty;
        boolean zBooleanValue3 = false;
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1287336922")) {
            iSurgeon4.surgeon$dispatch("1287336922", new Object[]{pushMessageExt, Integer.valueOf(i10), openType});
            return;
        }
        i.f(openType, "openType");
        sf.a.a("AutomaticallyOpenManager", "openAppByOpenTypeIfNeeded, push:" + pushMessageExt + ", notifyId:" + i10 + ", openType:" + openType);
        if (!k.l()) {
            j.d("Page_Push", "openPushUrlIfBackground_Orange_Close", (Map) null);
            return;
        }
        AutomaticallyOpenManager automaticallyOpenManager2 = f8753a;
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "1102120244")) {
            zBooleanValue3 = ((Boolean) iSurgeon5.surgeon$dispatch("1102120244", new Object[]{automaticallyOpenManager2, pushMessageExt, openType})).booleanValue();
        } else {
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "1018067573")) {
                notificationCustomResult = (NotificationCustomResult) iSurgeon6.surgeon$dispatch("1018067573", new Object[]{automaticallyOpenManager2, pushMessageExt});
            } else {
                Map<String, String> map = pushMessageExt.exts;
                if (map != null) {
                    String str = map.get("automaticallyOpen");
                    if (!TextUtils.isEmpty(str)) {
                        try {
                            Object object = JSON.parseObject(str, (Class<Object>) NotificationCustomResult.class);
                            i.e(object, "{\n            JSONObject…a\n            )\n        }");
                            notificationCustomResult = (NotificationCustomResult) object;
                        } catch (Exception e10) {
                            sf.a.b("AutomaticallyOpenManager", i.l(e10.getMessage(), "ParseFullScreenUIError:"));
                            HashMap map2 = new HashMap();
                            map2.put(AHESnapshotModel.KEY_ERROR_MSG, e10.getMessage());
                            j.f("Page_Push", "ParseFullScreenUIError", map2);
                            notificationCustomResult2 = null;
                        }
                    }
                }
                notificationCustomResult2 = null;
                if (notificationCustomResult2 != null) {
                    iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-603240207")) {
                        zBooleanValue = ((Boolean) iSurgeon.surgeon$dispatch("-603240207", new Object[]{automaticallyOpenManager2, notificationCustomResult2})).booleanValue();
                        automaticallyOpenManager = automaticallyOpenManager2;
                        c10 = 0;
                    } else {
                        try {
                            fatigueControl = notificationCustomResult2.getFatigueControl();
                            dDoubleValue = 0.0d;
                            if (fatigueControl != null && (dF = s.f(fatigueControl)) != null) {
                                dDoubleValue = dF.doubleValue();
                            }
                        } catch (Exception e11) {
                            sf.a.b("AutomaticallyOpenManager", i.l(e11.getMessage(), "ParseAutomaticallyOpenNotificationError:"));
                            HashMap map3 = new HashMap();
                            map3.put(AHESnapshotModel.KEY_ERROR_MSG, e11.getMessage());
                            j.f("Page_Push", "Parse_AutomaticallyOpenNotification_Error", map3);
                            dDoubleValue = 24.0d;
                        }
                        automaticallyOpenManager = automaticallyOpenManager2;
                        jRound = Math.round(dDoubleValue * 3600000.0d);
                        StringBuilder sbA = androidx.concurrent.futures.a.a(jRound, "isFatigueAllowed, fatigueControl: ", ", server fatigueControl: ");
                        sbA.append((Object) notificationCustomResult2.getFatigueControl());
                        sf.a.a("AutomaticallyOpenManager", sbA.toString());
                        jCurrentTimeMillis = System.currentTimeMillis();
                        iSurgeon2 = $surgeonFlag;
                        c10 = 0;
                        if (InstrumentAPI.support(iSurgeon2, "339406747")) {
                            jC = ((Long) iSurgeon2.surgeon$dispatch("339406747", new Object[]{automaticallyOpenManager})).longValue();
                        } else {
                            jC = b.c("automatically_open_time_millis");
                        }
                        if (jCurrentTimeMillis - jC > jRound) {
                            zBooleanValue = true;
                        } else {
                            zBooleanValue = false;
                        }
                    }
                    sf.a.a("AutomaticallyOpenManager", "canOpenApp,openType:" + openType + ", fatigueAllowed:" + zBooleanValue + ",action:" + ((Object) notificationCustomResult2.getAction()));
                    if (zBooleanValue) {
                        iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "831671917")) {
                            Object[] objArr = new Object[2];
                            objArr[c10] = automaticallyOpenManager;
                            objArr[1] = notificationCustomResult2;
                            zBooleanValue2 = ((Boolean) iSurgeon3.surgeon$dispatch("831671917", objArr)).booleanValue();
                        } else if (TextUtils.isEmpty(notificationCustomResult2.getEngTime())) {
                            zBooleanValue2 = true;
                        } else {
                            try {
                                jCurrentTimeMillis2 = System.currentTimeMillis();
                                engTime = notificationCustomResult2.getEngTime();
                                i.e(engTime, "result.engTime");
                                if (jCurrentTimeMillis2 - Long.parseLong(engTime) < 0) {
                                    zBooleanValue2 = true;
                                } else {
                                    zBooleanValue2 = false;
                                }
                            } catch (Exception e12) {
                                HashMap map4 = new HashMap();
                                map4.put(AHESnapshotModel.KEY_ERROR_MSG, e12.getMessage());
                                j.f("Page_Push", "isEngTimeAllowed_Error", map4);
                            }
                        }
                        sf.a.a("AutomaticallyOpenManager", "canOpenApp,openType:" + openType + ",  isEngTimeAllowed:" + zBooleanValue2 + ",action:" + ((Object) notificationCustomResult2.getAction()));
                        if (zBooleanValue2) {
                            i11 = a.f8754a[openType.ordinal()];
                            if (i11 != 1) {
                                zIsEmpty = TextUtils.isEmpty(notificationCustomResult2.getAction());
                            } else {
                                if (i11 == 2) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                zIsEmpty = "UserUnlock11".equals(notificationCustomResult2.getAction());
                            }
                            zBooleanValue3 = zIsEmpty;
                        } else {
                            j.d("Page_Push", "openApp_Failed_By_EngTime", (Map) null);
                        }
                    } else {
                        j.d("Page_Push", "openApp_Failed_By_Fatigue", (Map) null);
                    }
                    zBooleanValue3 = false;
                }
            }
            notificationCustomResult2 = notificationCustomResult;
            if (notificationCustomResult2 != null) {
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-603240207")) {
                    zBooleanValue = ((Boolean) iSurgeon.surgeon$dispatch("-603240207", new Object[]{automaticallyOpenManager2, notificationCustomResult2})).booleanValue();
                    automaticallyOpenManager = automaticallyOpenManager2;
                    c10 = 0;
                } else {
                    fatigueControl = notificationCustomResult2.getFatigueControl();
                    dDoubleValue = 0.0d;
                    if (fatigueControl != null) {
                        dDoubleValue = dF.doubleValue();
                    }
                    automaticallyOpenManager = automaticallyOpenManager2;
                    jRound = Math.round(dDoubleValue * 3600000.0d);
                    StringBuilder sbA2 = androidx.concurrent.futures.a.a(jRound, "isFatigueAllowed, fatigueControl: ", ", server fatigueControl: ");
                    sbA2.append((Object) notificationCustomResult2.getFatigueControl());
                    sf.a.a("AutomaticallyOpenManager", sbA2.toString());
                    jCurrentTimeMillis = System.currentTimeMillis();
                    iSurgeon2 = $surgeonFlag;
                    c10 = 0;
                    if (InstrumentAPI.support(iSurgeon2, "339406747")) {
                        jC = ((Long) iSurgeon2.surgeon$dispatch("339406747", new Object[]{automaticallyOpenManager})).longValue();
                    } else {
                        jC = b.c("automatically_open_time_millis");
                    }
                    if (jCurrentTimeMillis - jC > jRound) {
                        zBooleanValue = true;
                    } else {
                        zBooleanValue = false;
                    }
                }
                sf.a.a("AutomaticallyOpenManager", "canOpenApp,openType:" + openType + ", fatigueAllowed:" + zBooleanValue + ",action:" + ((Object) notificationCustomResult2.getAction()));
                if (zBooleanValue) {
                    j.d("Page_Push", "openApp_Failed_By_Fatigue", (Map) null);
                } else {
                    iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "831671917")) {
                        Object[] objArr2 = new Object[2];
                        objArr2[c10] = automaticallyOpenManager;
                        objArr2[1] = notificationCustomResult2;
                        zBooleanValue2 = ((Boolean) iSurgeon3.surgeon$dispatch("831671917", objArr2)).booleanValue();
                    } else if (TextUtils.isEmpty(notificationCustomResult2.getEngTime())) {
                        zBooleanValue2 = true;
                    } else {
                        jCurrentTimeMillis2 = System.currentTimeMillis();
                        engTime = notificationCustomResult2.getEngTime();
                        i.e(engTime, "result.engTime");
                        if (jCurrentTimeMillis2 - Long.parseLong(engTime) < 0) {
                            zBooleanValue2 = true;
                        } else {
                            zBooleanValue2 = false;
                        }
                    }
                    sf.a.a("AutomaticallyOpenManager", "canOpenApp,openType:" + openType + ",  isEngTimeAllowed:" + zBooleanValue2 + ",action:" + ((Object) notificationCustomResult2.getAction()));
                    if (zBooleanValue2) {
                        j.d("Page_Push", "openApp_Failed_By_EngTime", (Map) null);
                    } else {
                        i11 = a.f8754a[openType.ordinal()];
                        if (i11 != 1) {
                            zIsEmpty = TextUtils.isEmpty(notificationCustomResult2.getAction());
                        } else {
                            if (i11 == 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            zIsEmpty = "UserUnlock11".equals(notificationCustomResult2.getAction());
                        }
                        zBooleanValue3 = zIsEmpty;
                    }
                }
                zBooleanValue3 = false;
            }
        }
        if (!zBooleanValue3) {
            j.d("Page_Push", "openAppFailed", (Map) null);
            return;
        }
        final String str2 = ((PushMessage) pushMessageExt).url;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        PushPullUpWorker.a aVar = PushPullUpWorker.f8129a;
        i.c(str2);
        if (aVar.d(str2)) {
            e.b().b(new f.a() { // from class: tg.a
                public final Object run(f.b bVar) {
                    return AutomaticallyOpenManager.b(i10, str2, openType, (f.e) bVar);
                }
            });
            return;
        }
        sf.a.a("AutomaticallyOpenManager", "openAppByOpenTypeIfNeeded failed, url:" + ((Object) str2) + ",notifyId:" + i10 + ", openType:" + openType);
        e.b().b(new tg.b());
    }

    public final void h(int i10, long j10, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "7184339")) {
            iSurgeon.surgeon$dispatch("7184339", new Object[]{this, Integer.valueOf(i10), Long.valueOf(j10), Boolean.valueOf(z10)});
            return;
        }
        sf.a.a("AutomaticallyOpenManager", "saveNotifyData,notifyId:" + i10 + ",timeMillis:" + j10 + ",isSuccess:" + z10);
        b.g("automatically_open_notifyId", i10);
        b.h(j10, "automatically_open_time_millis");
        b.f("automatically_open_is_success", z10);
    }
}
