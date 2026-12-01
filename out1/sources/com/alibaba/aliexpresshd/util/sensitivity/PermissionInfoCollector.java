package com.alibaba.aliexpresshd.util.sensitivity;

import aj1.j;
import android.os.Build;
import androidx.core.content.ContextCompat;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpresshd.push.pojo.NotificationSettingResultV1;
import com.alibaba.aliexpresshd.push.pojo.WhatsAppSettingsResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.common.apibase.util.LanguageUtil;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.collections.r;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class PermissionInfoCollector {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f8833e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final e<PermissionInfoCollector> f8834f = f.b(new kv1.a<PermissionInfoCollector>() { // from class: com.alibaba.aliexpresshd.util.sensitivity.PermissionInfoCollector$Companion$instance$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final PermissionInfoCollector m190invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-593145567") ? (PermissionInfoCollector) iSurgeon.surgeon$dispatch("-593145567", new Object[]{this}) : PermissionInfoCollector.b.f8839a.a();
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile int f8835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile int f8836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f8837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile int f8838d;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final PermissionInfoCollector a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2106738583") ? (PermissionInfoCollector) iSurgeon.surgeon$dispatch("2106738583", new Object[]{this}) : (PermissionInfoCollector) PermissionInfoCollector.f8834f.getValue();
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final b f8839a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final PermissionInfoCollector f8840b = new PermissionInfoCollector();

        @NotNull
        public final PermissionInfoCollector a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1625801444") ? (PermissionInfoCollector) iSurgeon.surgeon$dispatch("-1625801444", new Object[]{this}) : f8840b;
        }
    }

    @Nullable
    public final synchronized HashMap<? extends String, String> a() {
        Object obj;
        Object obj2;
        Object obj3;
        ArrayList<WhatsAppSettingsResult.SubscribeStatusItem> arrayList;
        int size;
        int size2;
        int i10 = 0;
        synchronized (this) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "453195558")) {
                return (HashMap) iSurgeon.surgeon$dispatch("453195558", new Object[]{this});
            }
            WhatsAppSettingsResult.SettingResult settingResult = null;
            if (!j61.a.b().k()) {
                sf.a.b("PermissionInfoCollector", "collectAliExpressPermissionInfo failed because not login");
                return null;
            }
            HashMap<? extends String, String> map = new HashMap<>();
            try {
                sf.a.a("PermissionInfoCollector", "Collect edm permission info start");
                try {
                    this.f8837c = 0;
                    this.f8838d = 0;
                    sg.a aVar = new sg.a();
                    aVar.setAppName();
                    NotificationSettingResultV1 notificationSettingResultV1 = (NotificationSettingResultV1) aVar.request();
                    if ((notificationSettingResultV1 == null ? null : notificationSettingResultV1.data) != null) {
                        ArrayList<NotificationSettingResultV1.DataList> arrayList2 = notificationSettingResultV1.data;
                        i.e(arrayList2, "edmResponse.data");
                        if (!arrayList2.isEmpty() && (size2 = notificationSettingResultV1.data.size() - 1) >= 0) {
                            int i11 = 0;
                            while (true) {
                                int i12 = i11 + 1;
                                this.f8837c++;
                                boolean zA = i.a(notificationSettingResultV1.data.get(i11).subscribeStatus, "Y");
                                if (zA) {
                                    this.f8838d++;
                                }
                                map.put(i.l(Integer.valueOf(i11), "edm_permission_"), String.valueOf(zA));
                                if (i12 > size2) {
                                    break;
                                }
                                i11 = i12;
                            }
                        }
                    }
                    sf.a.a("PermissionInfoCollector", "Collect edm permission info end");
                    obj2 = Result.constructor-impl(l.a);
                } catch (Throwable th2) {
                    obj2 = Result.constructor-impl(g.a(th2));
                }
                Throwable th3 = Result.exceptionOrNull-impl(obj2);
                if (th3 != null) {
                    sf.a.b("PermissionInfoCollector", i.l(th3.getMessage(), "collectAliExpressPermissionInfo_Edm_Error,error:"));
                    j.f("Page_Push", "collectAliExpressPermissionInfo_Edm_Error", h0.b(new Pair(AHESnapshotModel.KEY_ERROR_MSG, th3.getMessage())));
                }
                try {
                    sf.a.a("PermissionInfoCollector", "Collect whatsApp permission info start");
                    d dVar = new d();
                    dVar.setAppName();
                    dVar.b(LanguageUtil.getAppLanguage(com.aidc.immortal.a.f6247a));
                    WhatsAppSettingsResult whatsAppSettingsResult = (WhatsAppSettingsResult) dVar.request();
                    if (whatsAppSettingsResult != null) {
                        settingResult = whatsAppSettingsResult.data;
                    }
                    if (settingResult != null && (arrayList = whatsAppSettingsResult.data.subscribeStatusList) != null && !arrayList.isEmpty() && (size = whatsAppSettingsResult.data.subscribeStatusList.size() - 1) >= 0) {
                        while (true) {
                            int i13 = i10 + 1;
                            this.f8837c++;
                            boolean zA2 = i.a(whatsAppSettingsResult.data.subscribeStatusList.get(i10).subscribeStatus, "Y");
                            if (zA2) {
                                this.f8838d++;
                            }
                            map.put(i.l(Integer.valueOf(i10), "whatsApp_permission_"), String.valueOf(zA2));
                            if (i13 > size) {
                                break;
                            }
                            i10 = i13;
                        }
                    }
                    sf.a.a("PermissionInfoCollector", "Collect whatsApp permission info end");
                    obj3 = Result.constructor-impl(l.a);
                } catch (Throwable th4) {
                    obj3 = Result.constructor-impl(g.a(th4));
                }
                Throwable th5 = Result.exceptionOrNull-impl(obj3);
                if (th5 != null) {
                    sf.a.b("PermissionInfoCollector", i.l(th5.getMessage(), "collectAliExpressPermissionInfo_WhatsApp_Error,error:"));
                    j.f("Page_Push", "collectAliExpressPermissionInfo_WhatsApp_Error", h0.b(new Pair(AHESnapshotModel.KEY_ERROR_MSG, th5.getMessage())));
                }
                map.put("totalAEPermissionCount", String.valueOf(this.f8837c));
                map.put("allowAEPermissionCount", String.valueOf(this.f8838d));
                eh.b.b(map);
                sf.a.a("PermissionInfoCollector", "collectAliExpressPermissionInfo end");
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th6) {
                obj = Result.constructor-impl(g.a(th6));
            }
            Throwable th7 = Result.exceptionOrNull-impl(obj);
            if (th7 != null) {
                sf.a.b("PermissionInfoCollector", i.l(th7.getMessage(), "PermissionInfoCollector_Error,error:"));
                j.f("Page_Push", "PermissionInfoCollector_Error", h0.b(new Pair(AHESnapshotModel.KEY_ERROR_MSG, th7.getMessage())));
            }
            return map;
        }
    }

    public final synchronized HashMap<String, String> b() {
        Object obj;
        synchronized (this) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1641813186")) {
                return (HashMap) iSurgeon.surgeon$dispatch("1641813186", new Object[]{this});
            }
            HashMap<String, String> map = new HashMap<>();
            this.f8835a = 0;
            this.f8836b = 0;
            try {
                sf.a.a("PermissionInfoCollector", "collectDevicePermissionInfo start");
                AEApp aEApp = com.aidc.immortal.a.f6247a;
                for (Pair pair : r.g(new Pair[]{new Pair("cameraPermission", "android.permission.CAMERA"), new Pair("recordAudioPermission", "android.permission.RECORD_AUDIO"), new Pair("writeStoragePermission", "android.permission.WRITE_EXTERNAL_STORAGE"), new Pair("accessFineLocationPermission", "android.permission.ACCESS_FINE_LOCATION"), new Pair("accessCoarseLocationPermission", "android.permission.ACCESS_COARSE_LOCATION"), new Pair("readCalendarPermission", "android.permission.READ_CALENDAR"), new Pair("writeCalendarPermission", "android.permission.WRITE_CALENDAR"), new Pair("readPhonePermission", "android.permission.READ_PHONE_STATE")})) {
                    String str = (String) pair.component1();
                    boolean z10 = ContextCompat.a(aEApp, (String) pair.component2()) == 0;
                    map.put(str, String.valueOf(z10));
                    this.f8835a++;
                    if (z10) {
                        this.f8836b++;
                    }
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    for (Pair pair2 : r.g(new Pair[]{new Pair("readMideaImagePermission", "android.permission.READ_MEDIA_IMAGES"), new Pair("readMideaVideoPermission", "android.permission.READ_MEDIA_VIDEO"), new Pair("readMideaAudioPermission", "android.permission.READ_MEDIA_AUDIO")})) {
                        String str2 = (String) pair2.component1();
                        boolean z11 = ContextCompat.a(aEApp, (String) pair2.component2()) == 0;
                        map.put(str2, String.valueOf(z11));
                        this.f8835a++;
                        if (z11) {
                            this.f8836b++;
                        }
                    }
                }
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 33) {
                    boolean z12 = ContextCompat.a(aEApp, "android.permission.POST_NOTIFICATIONS") == 0;
                    map.put("postNotificationPermission", String.valueOf(z12));
                    this.f8835a++;
                    if (z12) {
                        this.f8836b++;
                    }
                }
                if (i10 >= 23) {
                    boolean z13 = ContextCompat.a(aEApp, "android.permission.USE_BIOMETRIC") == 0;
                    map.put("useFingerprintPermission", String.valueOf(z13));
                    this.f8835a++;
                    if (z13) {
                        this.f8836b++;
                    }
                }
                map.put("totalPermissionCount", String.valueOf(this.f8835a));
                map.put("allowPermissionCount", String.valueOf(this.f8836b));
                sf.a.a("PermissionInfoCollector", "collectDevicePermissionInfo end");
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th2) {
                obj = Result.constructor-impl(g.a(th2));
            }
            Throwable th3 = Result.exceptionOrNull-impl(obj);
            if (th3 != null) {
                sf.a.b("PermissionInfoCollector", i.l(th3.getMessage(), "collectDevicePermissionInfo_Error,error:"));
                j.f("Page_Push", "collectDevicePermissionInfo_Error", h0.b(new Pair(AHESnapshotModel.KEY_ERROR_MSG, th3.getMessage())));
            }
            return map;
        }
    }

    @NotNull
    public final synchronized HashMap<String, String> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-711736136")) {
            return (HashMap) iSurgeon.surgeon$dispatch("-711736136", new Object[]{this});
        }
        try {
            HashMap<String, String> map = new HashMap<>();
            map.putAll(b());
            HashMap<? extends String, String> mapA = a();
            if (mapA != null) {
                map.putAll(mapA);
            }
            return map;
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
            return new HashMap<>();
        }
    }

    public final synchronized int d() {
        int i10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1415082237")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1415082237", new Object[]{this})).intValue();
        }
        int i11 = 5;
        if (this.f8836b <= 2) {
            i10 = 15;
        } else {
            i10 = this.f8836b <= 4 ? 10 : 5;
        }
        if (this.f8838d <= 2) {
            i11 = 15;
        } else if (this.f8838d <= 4) {
            i11 = 10;
        }
        return i10 + i11;
    }
}
