package com.ugc.aaf.base.util;

import android.text.TextUtils;
import bt1.a;
import com.aliexpress.turtle.base.pojo.ExceptionItem;
import com.aliexpress.turtle.base.pojo.SystemHandlerStrategy;
import java.util.ArrayList;
import java.util.List;
import kl1.c;
import kl1.d;
import za0.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class j implements c {
    public static void b(List list, ExceptionItem exceptionItem) {
        if (list != null) {
            list.add(exceptionItem);
        }
    }

    public static SystemHandlerStrategy c() {
        SystemHandlerStrategy systemHandlerStrategy = new SystemHandlerStrategy();
        systemHandlerStrategy.setEnabled(true);
        systemHandlerStrategy.setFixAll(false);
        ArrayList arrayList = new ArrayList();
        systemHandlerStrategy.fixList = arrayList;
        ExceptionItem exceptionItem = new ExceptionItem();
        exceptionItem.type = "android.app.RemoteServiceException";
        exceptionItem.causeType = null;
        exceptionItem.stackFrameList = null;
        exceptionItem.detailMessage = "Bad notification posted from package";
        arrayList.add(exceptionItem);
        List<ExceptionItem> list = systemHandlerStrategy.fixList;
        ExceptionItem exceptionItem2 = new ExceptionItem();
        exceptionItem2.type = "android.app.RemoteServiceException";
        exceptionItem2.causeType = null;
        exceptionItem2.stackFrameList = null;
        exceptionItem2.detailMessage = "Bad notification for startForeground";
        b(list, exceptionItem2);
        List<ExceptionItem> list2 = systemHandlerStrategy.fixList;
        ExceptionItem exceptionItem3 = new ExceptionItem();
        exceptionItem3.type = "android.app.RemoteServiceException";
        exceptionItem3.causeType = null;
        exceptionItem3.stackFrameList = null;
        exceptionItem3.detailMessage = "can't deliver broadcast";
        b(list2, exceptionItem3);
        List<ExceptionItem> list3 = systemHandlerStrategy.fixList;
        ExceptionItem exceptionItem4 = new ExceptionItem();
        exceptionItem4.type = "android.view.WindowManager$BadTokenException";
        exceptionItem4.causeType = null;
        exceptionItem4.stackFrameList = null;
        exceptionItem4.detailMessage = "Unable to add window -- token android.os.BinderProxy";
        b(list3, exceptionItem4);
        List<ExceptionItem> list4 = systemHandlerStrategy.fixList;
        ExceptionItem exceptionItem5 = new ExceptionItem();
        exceptionItem5.type = "java.lang.IllegalArgumentException";
        exceptionItem5.causeType = null;
        exceptionItem5.stackFrameList = null;
        exceptionItem5.detailMessage = "reportSizeConfigurations: ActivityRecord not found for";
        b(list4, exceptionItem5);
        List<ExceptionItem> list5 = systemHandlerStrategy.fixList;
        ExceptionItem exceptionItem6 = new ExceptionItem();
        exceptionItem6.type = "java.lang.IllegalArgumentException";
        exceptionItem6.causeType = null;
        exceptionItem6.stackFrameList = null;
        exceptionItem6.detailMessage = "not attached to window manager";
        b(list5, exceptionItem6);
        List<ExceptionItem> list6 = systemHandlerStrategy.fixList;
        ExceptionItem exceptionItem7 = new ExceptionItem();
        exceptionItem7.type = "java.lang.IllegalArgumentException";
        exceptionItem7.causeType = null;
        exceptionItem7.stackFrameList = null;
        exceptionItem7.detailMessage = "Tmp detached view should be removed from RecyclerView";
        b(list6, exceptionItem7);
        List<ExceptionItem> list7 = systemHandlerStrategy.fixList;
        ArrayList arrayList2 = !TextUtils.isEmpty("android.app.ActivityThread.handleDestroyActivity") ? new ArrayList() : null;
        ExceptionItem exceptionItem8 = new ExceptionItem();
        exceptionItem8.type = "java.lang.IllegalArgumentException";
        exceptionItem8.causeType = null;
        exceptionItem8.stackFrameList = arrayList2;
        exceptionItem8.detailMessage = null;
        b(list7, exceptionItem8);
        List<ExceptionItem> list8 = systemHandlerStrategy.fixList;
        ExceptionItem exceptionItem9 = new ExceptionItem();
        exceptionItem9.type = "java.lang.NullPointerException";
        exceptionItem9.causeType = null;
        exceptionItem9.stackFrameList = null;
        exceptionItem9.detailMessage = "Attempt to read from field";
        b(list8, exceptionItem9);
        List<ExceptionItem> list9 = systemHandlerStrategy.fixList;
        ExceptionItem exceptionItem10 = new ExceptionItem();
        exceptionItem10.type = "java.lang.OutOfMemoryError";
        exceptionItem10.causeType = null;
        exceptionItem10.stackFrameList = null;
        exceptionItem10.detailMessage = "pthread_create (1040KB stack) failed";
        b(list9, exceptionItem10);
        List<ExceptionItem> list10 = systemHandlerStrategy.fixList;
        ExceptionItem exceptionItem11 = new ExceptionItem();
        exceptionItem11.type = "android.os.BadParcelableException";
        exceptionItem11.causeType = null;
        exceptionItem11.stackFrameList = null;
        exceptionItem11.detailMessage = "ClassNotFoundException when unmarshalling: androidx.fragment.app.FragmentManagerState";
        b(list10, exceptionItem11);
        List<ExceptionItem> list11 = systemHandlerStrategy.fixList;
        ExceptionItem exceptionItem12 = new ExceptionItem();
        exceptionItem12.type = "android.os.BadParcelableException";
        exceptionItem12.causeType = null;
        exceptionItem12.stackFrameList = null;
        exceptionItem12.detailMessage = "ClassNotFoundException when unmarshalling: android.support.design.widget.BottomNavigationView$SavedState";
        b(list11, exceptionItem12);
        List<ExceptionItem> list12 = systemHandlerStrategy.fixList;
        ExceptionItem exceptionItem13 = new ExceptionItem();
        exceptionItem13.type = "java.lang.RuntimeException";
        exceptionItem13.causeType = "android.os.DeadSystemException";
        exceptionItem13.stackFrameList = null;
        exceptionItem13.detailMessage = "Unable to unbind to service";
        b(list12, exceptionItem13);
        List<ExceptionItem> list13 = systemHandlerStrategy.fixList;
        ArrayList arrayList3 = !TextUtils.isEmpty("android.app.ContextImpl.unbindService") ? new ArrayList() : null;
        ExceptionItem exceptionItem14 = new ExceptionItem();
        exceptionItem14.type = "java.lang.RuntimeException";
        exceptionItem14.causeType = "android.os.DeadSystemException";
        exceptionItem14.stackFrameList = arrayList3;
        exceptionItem14.detailMessage = "android.os.DeadSystemException";
        b(list13, exceptionItem14);
        List<ExceptionItem> list14 = systemHandlerStrategy.fixList;
        ArrayList arrayList4 = !TextUtils.isEmpty("android.app.ContextImpl.registerReceiver") ? new ArrayList() : null;
        ExceptionItem exceptionItem15 = new ExceptionItem();
        exceptionItem15.type = "java.lang.RuntimeException";
        exceptionItem15.causeType = "android.os.DeadSystemException";
        exceptionItem15.stackFrameList = arrayList4;
        exceptionItem15.detailMessage = "android.os.DeadSystemException";
        b(list14, exceptionItem15);
        List<ExceptionItem> list15 = systemHandlerStrategy.fixList;
        ArrayList arrayList5 = !TextUtils.isEmpty("android.app.ContextImpl.registerReceiver") ? new ArrayList() : null;
        ExceptionItem exceptionItem16 = new ExceptionItem();
        exceptionItem16.type = "java.lang.RuntimeException";
        exceptionItem16.causeType = "android.os.DeadSystemException";
        exceptionItem16.stackFrameList = arrayList5;
        exceptionItem16.detailMessage = "android.os.DeadSystemException";
        b(list15, exceptionItem16);
        List<ExceptionItem> list16 = systemHandlerStrategy.fixList;
        ArrayList arrayList6 = !TextUtils.isEmpty("android.hardware.display.DisplayManagerGlobal.getDisplayInfo") ? new ArrayList() : null;
        ExceptionItem exceptionItem17 = new ExceptionItem();
        exceptionItem17.type = "java.lang.RuntimeException";
        exceptionItem17.causeType = "android.os.DeadSystemException";
        exceptionItem17.stackFrameList = arrayList6;
        exceptionItem17.detailMessage = "android.os.DeadSystemException";
        b(list16, exceptionItem17);
        List<ExceptionItem> list17 = systemHandlerStrategy.fixList;
        ExceptionItem exceptionItem18 = new ExceptionItem();
        exceptionItem18.type = "java.lang.RuntimeException";
        exceptionItem18.causeType = "android.os.DeadSystemException";
        exceptionItem18.stackFrameList = null;
        exceptionItem18.detailMessage = null;
        b(list17, exceptionItem18);
        List<ExceptionItem> list18 = systemHandlerStrategy.fixList;
        ExceptionItem exceptionItem19 = new ExceptionItem();
        exceptionItem19.type = "java.lang.RuntimeException";
        exceptionItem19.causeType = "android.util.SuperNotCalledException";
        exceptionItem19.stackFrameList = null;
        exceptionItem19.detailMessage = null;
        b(list18, exceptionItem19);
        List<ExceptionItem> list19 = systemHandlerStrategy.fixList;
        ExceptionItem exceptionItem20 = new ExceptionItem();
        exceptionItem20.type = "java.lang.RuntimeException";
        exceptionItem20.causeType = "android.content.res.Resources$NotFoundException";
        exceptionItem20.stackFrameList = null;
        exceptionItem20.detailMessage = null;
        b(list19, exceptionItem20);
        List<ExceptionItem> list20 = systemHandlerStrategy.fixList;
        ExceptionItem exceptionItem21 = new ExceptionItem();
        exceptionItem21.type = "java.lang.RuntimeException";
        exceptionItem21.causeType = "java.lang.IllegalArgumentException";
        exceptionItem21.stackFrameList = null;
        exceptionItem21.detailMessage = "{com.alibaba.aliexpresshd/com.twitter.sdk.android.core.identity.OAuthActivity}: java.lang.IllegalStateException: Must initialize Twitter before using getInstance()";
        b(list20, exceptionItem21);
        List<ExceptionItem> list21 = systemHandlerStrategy.fixList;
        ExceptionItem exceptionItem22 = new ExceptionItem();
        exceptionItem22.type = "java.lang.RuntimeException";
        exceptionItem22.causeType = "java.lang.IllegalArgumentException";
        exceptionItem22.stackFrameList = null;
        exceptionItem22.detailMessage = "{com.alibaba.aliexpresshd/ru.ok.android.sdk.OkAuthActivity}: java.lang.IllegalStateException: No instance available. Odnoklassniki.createInstance() needs to be called before";
        b(list21, exceptionItem22);
        List<ExceptionItem> list22 = systemHandlerStrategy.fixList;
        ExceptionItem exceptionItem23 = new ExceptionItem();
        exceptionItem23.type = "java.lang.RuntimeException";
        exceptionItem23.causeType = "java.lang.IllegalArgumentException";
        exceptionItem23.stackFrameList = null;
        exceptionItem23.detailMessage = "Odnoklassniki.createInstance() needs to be called before Odnoklassniki.getInstance()";
        b(list22, exceptionItem23);
        List<ExceptionItem> list23 = systemHandlerStrategy.fixList;
        ExceptionItem exceptionItem24 = new ExceptionItem();
        exceptionItem24.type = "java.lang.RuntimeException";
        exceptionItem24.causeType = null;
        exceptionItem24.stackFrameList = null;
        exceptionItem24.detailMessage = "Unable to destroy activity";
        b(list23, exceptionItem24);
        List<ExceptionItem> list24 = systemHandlerStrategy.fixList;
        ExceptionItem exceptionItem25 = new ExceptionItem();
        exceptionItem25.type = "java.lang.RuntimeException";
        exceptionItem25.causeType = null;
        exceptionItem25.stackFrameList = null;
        exceptionItem25.detailMessage = "InputChannel is not initialized";
        b(list24, exceptionItem25);
        List<ExceptionItem> list25 = systemHandlerStrategy.fixList;
        ExceptionItem exceptionItem26 = new ExceptionItem();
        exceptionItem26.type = "java.lang.RuntimeException";
        exceptionItem26.causeType = null;
        exceptionItem26.stackFrameList = null;
        exceptionItem26.detailMessage = "{com.alibaba.aliexpresshd/com.facebook.FacebookActivity}: android.util.AndroidRuntimeException: java.lang.reflect.InvocationTargetException";
        b(list25, exceptionItem26);
        List<ExceptionItem> list26 = systemHandlerStrategy.fixList;
        ExceptionItem exceptionItem27 = new ExceptionItem();
        exceptionItem27.type = "java.lang.RuntimeException";
        exceptionItem27.causeType = "android.util.AndroidRuntimeException";
        exceptionItem27.stackFrameList = null;
        exceptionItem27.detailMessage = "Unable to start activity ComponentInfo{com.alibaba.aliexpresshd/com.huawei.hms.activity.BridgeActivity";
        b(list26, exceptionItem27);
        List<ExceptionItem> list27 = systemHandlerStrategy.fixList;
        ExceptionItem exceptionItem28 = new ExceptionItem();
        exceptionItem28.type = "java.lang.RuntimeException";
        exceptionItem28.causeType = "android.util.AndroidRuntimeException";
        exceptionItem28.stackFrameList = null;
        exceptionItem28.detailMessage = "requestFeature() must be called before adding content";
        b(list27, exceptionItem28);
        List<ExceptionItem> list28 = systemHandlerStrategy.fixList;
        ExceptionItem exceptionItem29 = new ExceptionItem();
        exceptionItem29.type = "java.lang.RuntimeException";
        exceptionItem29.causeType = "java.lang.RuntimeException";
        exceptionItem29.stackFrameList = null;
        exceptionItem29.detailMessage = "Using WebView from more than one process at once with the same data directory is not supported";
        b(list28, exceptionItem29);
        List<ExceptionItem> list29 = systemHandlerStrategy.fixList;
        ExceptionItem exceptionItem30 = new ExceptionItem();
        exceptionItem30.type = "java.lang.RuntimeException";
        exceptionItem30.causeType = "java.lang.NullPointerException";
        exceptionItem30.stackFrameList = null;
        exceptionItem30.detailMessage = "Unable to start activity ComponentInfo{com.alibaba.aliexpresshd/com.alibaba.triver.container.TriverSubActivity$TriverSubActivity1}";
        b(list29, exceptionItem30);
        List<ExceptionItem> list30 = systemHandlerStrategy.fixList;
        ExceptionItem exceptionItem31 = new ExceptionItem();
        exceptionItem31.type = "java.lang.RuntimeException";
        exceptionItem31.causeType = "java.lang.NullPointerException";
        exceptionItem31.stackFrameList = null;
        exceptionItem31.detailMessage = "Unable to start activity ComponentInfo{com.alibaba.aliexpresshd/com.alibaba.triver.container.TriverSubActivity$TriverSubActivity3}";
        b(list30, exceptionItem31);
        List<ExceptionItem> list31 = systemHandlerStrategy.fixList;
        ExceptionItem exceptionItem32 = new ExceptionItem();
        exceptionItem32.type = "java.lang.RuntimeException";
        exceptionItem32.causeType = null;
        exceptionItem32.stackFrameList = null;
        exceptionItem32.detailMessage = "Unable to create service androidx.work.impl.background.systemjob.SystemJobService: java.lang.IllegalStateException: WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().";
        b(list31, exceptionItem32);
        return systemHandlerStrategy;
    }

    public static void d(String str, String str2) {
        k kVar = k.f50325b;
        if (kVar.f50326a != null) {
            for (int i12 = 0; i12 < kVar.f50326a.size(); i12++) {
                kVar.f50326a.get(i12).d(str, str2);
            }
        }
        k();
    }

    public static void e(String str, String str2) {
        k kVar = k.f50325b;
        if (kVar.f50326a != null) {
            for (int i12 = 0; i12 < kVar.f50326a.size(); i12++) {
                kVar.f50326a.get(i12).e(str, str2);
            }
        }
        k();
    }

    public static void f(String str, Throwable th2) {
        k kVar = k.f50325b;
        if (kVar.f50326a != null) {
            for (int i12 = 0; i12 < kVar.f50326a.size(); i12++) {
                kVar.f50326a.get(i12).e(str, "", th2);
            }
        }
        k();
    }

    public static void j(String str, String str2) {
        k kVar = k.f50325b;
        if (kVar.f50326a != null) {
            for (int i12 = 0; i12 < kVar.f50326a.size(); i12++) {
                kVar.f50326a.get(i12).i(str, str2);
            }
        }
        k();
    }

    public static void k() {
        bt1.c cVar = a.f6134b;
        if (cVar != null) {
            cVar.a();
        } else {
            ((g) za0.k.d(g.class)).v();
        }
    }

    public static void l(String str, String str2) {
        k kVar = k.f50325b;
        if (kVar.f50326a != null) {
            for (int i12 = 0; i12 < kVar.f50326a.size(); i12++) {
                kVar.f50326a.get(i12).v(str, str2);
            }
        }
        k();
    }

    public static void m(String str, String str2) {
        k kVar = k.f50325b;
        if (kVar.f50326a != null) {
            for (int i12 = 0; i12 < kVar.f50326a.size(); i12++) {
                kVar.f50326a.get(i12).w(str, str2);
            }
        }
        k();
    }

    public static void n(d dVar, StringBuilder sb2) {
        int iCharAt = (sb2.charAt(1) * '(') + (sb2.charAt(0) * 1600) + sb2.charAt(2) + 1;
        dVar.f57825e.append(new String(new char[]{(char) (iCharAt / 256), (char) (iCharAt % 256)}));
        sb2.delete(0, 3);
    }

    @Override // kl1.c
    public void a(d dVar) {
        StringBuilder sb2 = new StringBuilder();
        while (dVar.b()) {
            char cA = dVar.a();
            dVar.f57826f++;
            int iG = g(cA, sb2);
            int length = dVar.f57825e.length() + ((sb2.length() / 3) << 1);
            dVar.c(length);
            int i12 = dVar.f57828h.f57836b - length;
            if (!dVar.b()) {
                StringBuilder sb3 = new StringBuilder();
                if (sb2.length() % 3 == 2 && (i12 < 2 || i12 > 2)) {
                    int length2 = sb2.length();
                    sb2.delete(length2 - iG, length2);
                    dVar.f57826f--;
                    iG = g(dVar.a(), sb3);
                    dVar.f57828h = null;
                }
                while (sb2.length() % 3 == 1 && ((iG <= 3 && i12 != 1) || iG > 3)) {
                    int length3 = sb2.length();
                    sb2.delete(length3 - iG, length3);
                    dVar.f57826f--;
                    iG = g(dVar.a(), sb3);
                    dVar.f57828h = null;
                }
                break;
            }
            if (sb2.length() % 3 == 0) {
                if (fy1.a.g(dVar.f57821a, dVar.f57826f, h()) != h()) {
                    dVar.f57827g = 0;
                    break;
                }
            }
        }
        i(dVar, sb2);
    }

    public int g(char c12, StringBuilder sb2) {
        if (c12 == ' ') {
            sb2.append((char) 3);
            return 1;
        }
        if (c12 >= '0' && c12 <= '9') {
            sb2.append((char) (c12 - ','));
            return 1;
        }
        if (c12 >= 'A' && c12 <= 'Z') {
            sb2.append((char) (c12 - '3'));
            return 1;
        }
        if (c12 < ' ') {
            sb2.append((char) 0);
            sb2.append(c12);
            return 2;
        }
        if (c12 >= '!' && c12 <= '/') {
            sb2.append((char) 1);
            sb2.append((char) (c12 - '!'));
            return 2;
        }
        if (c12 >= ':' && c12 <= '@') {
            sb2.append((char) 1);
            sb2.append((char) (c12 - '+'));
            return 2;
        }
        if (c12 >= '[' && c12 <= '_') {
            sb2.append((char) 1);
            sb2.append((char) (c12 - 'E'));
            return 2;
        }
        if (c12 < '`' || c12 > 127) {
            sb2.append("\u0001\u001e");
            return g((char) (c12 - 128), sb2) + 2;
        }
        sb2.append((char) 2);
        sb2.append((char) (c12 - '`'));
        return 2;
    }

    public int h() {
        return 1;
    }

    public void i(d dVar, StringBuilder sb2) {
        int length = (sb2.length() / 3) << 1;
        int length2 = sb2.length() % 3;
        int length3 = dVar.f57825e.length() + length;
        dVar.c(length3);
        int i12 = dVar.f57828h.f57836b - length3;
        if (length2 == 2) {
            sb2.append((char) 0);
            while (sb2.length() >= 3) {
                n(dVar, sb2);
            }
            if (dVar.b()) {
                dVar.d((char) 254);
            }
        } else if (i12 == 1 && length2 == 1) {
            while (sb2.length() >= 3) {
                n(dVar, sb2);
            }
            if (dVar.b()) {
                dVar.d((char) 254);
            }
            dVar.f57826f--;
        } else {
            if (length2 != 0) {
                throw new IllegalStateException("Unexpected case. Please report!");
            }
            while (sb2.length() >= 3) {
                n(dVar, sb2);
            }
            if (i12 > 0 || dVar.b()) {
                dVar.d((char) 254);
            }
        }
        dVar.f57827g = 0;
    }
}
