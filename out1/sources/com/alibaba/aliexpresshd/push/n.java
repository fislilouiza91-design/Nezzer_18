package com.alibaba.aliexpresshd.push;

import android.app.NotificationManager;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpresshd.notification.PushMessageExt;
import com.alibaba.aliexpresshd.push.pojo.NotificationCustomResult;
import com.alibaba.aliexpresshd.push.pojo.NotificationRevokeResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final n f8786a = new n();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final ArrayList<Integer> f8787b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final ArrayList<Integer> f8788c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final ArrayList<Integer> f8789d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final ArrayList<Integer> f8790e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final String[] f8791f = {"ALL", "CUSTOM", "FULLSCREEN", "GIF", "SPEC"};

    @JvmStatic
    public static final boolean a(@Nullable PushMessageExt pushMessageExt) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1967778205")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1967778205", new Object[]{pushMessageExt})).booleanValue();
        }
        Map<String, String> map = pushMessageExt.exts;
        if (map != null) {
            String str = map.get("revokeNotify");
            if (!TextUtils.isEmpty(str)) {
                try {
                    Object object = JSON.parseObject(str, (Class<Object>) NotificationRevokeResult.class);
                    kotlin.jvm.internal.i.e(object, "{\n            JSONObject…lt::class.java)\n        }");
                    return "Y".equals(((NotificationRevokeResult) object).getRevoke());
                } catch (Exception e10) {
                    HashMap map2 = new HashMap();
                    String message = e10.getMessage();
                    if (message == null) {
                        message = CodeInputView.EMPTY_TEXT;
                    }
                    map2.put(AHESnapshotModel.KEY_ERROR_MSG, message);
                    aj1.j.f("Page_Push", "ParseRevokeError", map2);
                    return false;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x017a  */
    /* JADX WARN: Code duplicated, block: B:92:0x021f  */
    @JvmStatic
    public static final void b(@NotNull PushMessageExt pushMessageExt) {
        boolean zK;
        StatusBarNotification[] activeNotifications;
        String str;
        int i10;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        String str2 = CodeInputView.EMPTY_TEXT;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1573102756")) {
            iSurgeon.surgeon$dispatch("1573102756", new Object[]{pushMessageExt});
            return;
        }
        sf.a.a("NotificationRevokeManager", kotlin.jvm.internal.i.l(pushMessageExt, "revokeNotifications,revokePushMessage: "));
        Map<String, String> map = pushMessageExt.exts;
        if (map == null) {
            return;
        }
        try {
            Object object = JSON.parseObject(map.get("revokeNotify"), (Class<Object>) NotificationRevokeResult.class);
            kotlin.jvm.internal.i.e(object, "{\n            JSONObject…lt::class.java)\n        }");
            NotificationRevokeResult notificationRevokeResult = (NotificationRevokeResult) object;
            n nVar = f8786a;
            String revokeType = notificationRevokeResult.getRevokeType();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1908285182")) {
                zK = ((Boolean) iSurgeon2.surgeon$dispatch("-1908285182", new Object[]{nVar, revokeType})).booleanValue();
            } else {
                sf.a.a("NotificationRevokeManager", kotlin.jvm.internal.i.l(revokeType, "isSupportedByRevokeType,revokeNotify: "));
                zK = TextUtils.isEmpty(revokeType) ? false : kotlin.collections.o.k(revokeType, f8791f);
            }
            if (!zK) {
                sf.a.b("NotificationRevokeManager", "revokeNotifications is not supported");
                return;
            }
            if (kotlin.jvm.internal.i.a(notificationRevokeResult.getRevokeType(), "ALL")) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1523680174")) {
                    iSurgeon3.surgeon$dispatch("1523680174", new Object[]{nVar});
                    return;
                } else {
                    new androidx.core.app.z(com.aidc.immortal.a.f6247a).f1778b.cancelAll();
                    return;
                }
            }
            List<String> types = notificationRevokeResult.getTypes();
            sf.a.a("NotificationRevokeManager", kotlin.jvm.internal.i.l(types, "revokeNotifications,revokeTypes: "));
            Object systemService = com.aidc.immortal.a.f6247a.getSystemService("notification");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.app.NotificationManager");
            }
            NotificationManager notificationManager = (NotificationManager) systemService;
            int i11 = Build.VERSION.SDK_INT;
            ArrayList<Integer> arrayList = f8790e;
            ArrayList<Integer> arrayList2 = f8789d;
            ArrayList<Integer> arrayList3 = f8787b;
            ArrayList<Integer> arrayList4 = f8788c;
            if (i11 >= 23) {
                try {
                    activeNotifications = notificationManager.getActiveNotifications();
                } catch (Exception e10) {
                    HashMap map2 = new HashMap();
                    String message = e10.getMessage();
                    if (message == null) {
                        message = CodeInputView.EMPTY_TEXT;
                    }
                    map2.put(AHESnapshotModel.KEY_ERROR_MSG, message);
                    aj1.j.f("Page_Push", "getActiveNotifications_error", map2);
                    activeNotifications = null;
                }
                if (activeNotifications != null) {
                    kotlin.jvm.internal.a aVarA = kotlin.jvm.internal.b.a(activeNotifications);
                    while (aVarA.hasNext()) {
                        StatusBarNotification statusBarNotification = (StatusBarNotification) aVarA.next();
                        int id = statusBarNotification.getId();
                        if (id != Integer.MAX_VALUE) {
                            Bundle bundle = statusBarNotification.getNotification().extras;
                            try {
                                PushMessageExt pushMessageExt2 = (PushMessageExt) JSON.parseObject(bundle == null ? null : bundle.getString("pushMessage"), PushMessageExt.class);
                                if (pushMessageExt2 != null) {
                                    if (xg.g.n(pushMessageExt2)) {
                                        arrayList4.add(Integer.valueOf(id));
                                    }
                                    if (ug.a.g().m(pushMessageExt2)) {
                                        arrayList3.add(Integer.valueOf(id));
                                    }
                                    ISurgeon iSurgeon4 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon4, "-552472507")) {
                                        i10 = id;
                                        str = str2;
                                        zBooleanValue = ((Boolean) iSurgeon4.surgeon$dispatch("-552472507", new Object[]{nVar, pushMessageExt2})).booleanValue();
                                    } else {
                                        i10 = id;
                                        str = str2;
                                        Map<String, String> map3 = pushMessageExt2.exts;
                                        if (map3 == null) {
                                            zBooleanValue = false;
                                        } else {
                                            String str3 = map3.get("customUI");
                                            if (TextUtils.isEmpty(str3)) {
                                                zBooleanValue = false;
                                            } else {
                                                try {
                                                    NotificationCustomResult notificationCustomResult = (NotificationCustomResult) JSON.parseObject(str3, NotificationCustomResult.class);
                                                    if (notificationCustomResult == null || TextUtils.isEmpty(notificationCustomResult.getGifValue()) || !ug.a.g().p(notificationCustomResult.getGifValue())) {
                                                        zBooleanValue = false;
                                                    } else {
                                                        zBooleanValue = true;
                                                    }
                                                } catch (Exception e11) {
                                                    xg.a.b("NotificationRevokeManager", kotlin.jvm.internal.i.l(e11.getMessage(), "ParseCustomUIError:"));
                                                    HashMap map4 = new HashMap();
                                                    map4.put(AHESnapshotModel.KEY_ERROR_MSG, e11.getMessage());
                                                    aj1.j.f("Page_Push", "ParseCustomUIError", map4);
                                                }
                                            }
                                        }
                                    }
                                    if (zBooleanValue) {
                                        arrayList2.add(Integer.valueOf(i10));
                                    }
                                    ISurgeon iSurgeon5 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon5, "1805328791")) {
                                        zBooleanValue2 = ((Boolean) iSurgeon5.surgeon$dispatch("1805328791", new Object[]{nVar, pushMessageExt2, types})).booleanValue();
                                    } else if (types == null || types.isEmpty()) {
                                        zBooleanValue2 = false;
                                    } else {
                                        String strF = ug.a.g().f(pushMessageExt2);
                                        String strI = xg.g.i(pushMessageExt2);
                                        if (types.contains(strF) || kotlin.collections.y.A(types, strI)) {
                                            zBooleanValue2 = true;
                                        } else {
                                            zBooleanValue2 = false;
                                        }
                                    }
                                    if (zBooleanValue2) {
                                        arrayList.add(Integer.valueOf(i10));
                                    }
                                    str2 = str;
                                }
                            } catch (Exception e12) {
                                str = str2;
                                HashMap map5 = new HashMap();
                                String message2 = e12.getMessage();
                                if (message2 == null) {
                                    message2 = str;
                                }
                                map5.put(AHESnapshotModel.KEY_ERROR_MSG, message2);
                                aj1.j.f("Page_Push", "ParsePushMessageError", map5);
                            }
                        }
                    }
                }
            }
            String revokeType2 = notificationRevokeResult.getRevokeType();
            if (revokeType2 != null) {
                switch (revokeType2) {
                    case "GIF":
                        nVar.c(arrayList2);
                        return;
                    case "SPEC":
                        nVar.c(arrayList);
                        return;
                    case "FULLSCREEN":
                        nVar.c(arrayList4);
                        return;
                    case "CUSTOM":
                        nVar.c(arrayList3);
                        return;
                    default:
                        return;
                }
            }
        } catch (Exception e13) {
            HashMap map6 = new HashMap();
            String message3 = e13.getMessage();
            map6.put(AHESnapshotModel.KEY_ERROR_MSG, message3 == null ? CodeInputView.EMPTY_TEXT : message3);
            aj1.j.f("Page_Push", "ParseRevokeError", map6);
        }
    }

    public final void c(ArrayList<Integer> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1216806194")) {
            iSurgeon.surgeon$dispatch("-1216806194", new Object[]{this, arrayList});
            return;
        }
        if (!arrayList.isEmpty()) {
            for (Integer num : arrayList) {
                androidx.core.app.z zVar = new androidx.core.app.z(com.aidc.immortal.a.f6247a);
                kotlin.jvm.internal.i.e(num, "notifyId");
                zVar.b(num.intValue());
            }
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1847887235")) {
            iSurgeon2.surgeon$dispatch("-1847887235", new Object[]{this});
            return;
        }
        f8787b.clear();
        f8788c.clear();
        f8789d.clear();
        f8790e.clear();
    }
}
