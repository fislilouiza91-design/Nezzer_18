package com.ugc.aaf.base.util;

import android.text.TextUtils;
import bt1.a;
import com.aliexpress.turtle.base.pojo.ExceptionCatchStrategy;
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
        ((ExceptionCatchStrategy) systemHandlerStrategy).fixList = arrayList;
        ExceptionItem exceptionItem = new ExceptionItem();
        exceptionItem.type = "android.app.RemoteServiceException";
        exceptionItem.causeType = null;
        exceptionItem.stackFrameList = null;
        exceptionItem.detailMessage = "Bad notification posted from package";
        arrayList.add(exceptionItem);
        List list = ((ExceptionCatchStrategy) systemHandlerStrategy).fixList;
        ExceptionItem exceptionItem2 = new ExceptionItem();
        exceptionItem2.type = "android.app.RemoteServiceException";
        exceptionItem2.causeType = null;
        exceptionItem2.stackFrameList = null;
        exceptionItem2.detailMessage = "Bad notification for startForeground";
        b(list, exceptionItem2);
        List list2 = ((ExceptionCatchStrategy) systemHandlerStrategy).fixList;
        ExceptionItem exceptionItem3 = new ExceptionItem();
        exceptionItem3.type = "android.app.RemoteServiceException";
        exceptionItem3.causeType = null;
        exceptionItem3.stackFrameList = null;
        exceptionItem3.detailMessage = "can't deliver broadcast";
        b(list2, exceptionItem3);
        List list3 = ((ExceptionCatchStrategy) systemHandlerStrategy).fixList;
        ExceptionItem exceptionItem4 = new ExceptionItem();
        exceptionItem4.type = "android.view.WindowManager$BadTokenException";
        exceptionItem4.causeType = null;
        exceptionItem4.stackFrameList = null;
        exceptionItem4.detailMessage = "Unable to add window -- token android.os.BinderProxy";
        b(list3, exceptionItem4);
        List list4 = ((ExceptionCatchStrategy) systemHandlerStrategy).fixList;
        ExceptionItem exceptionItem5 = new ExceptionItem();
        exceptionItem5.type = "java.lang.IllegalArgumentException";
        exceptionItem5.causeType = null;
        exceptionItem5.stackFrameList = null;
        exceptionItem5.detailMessage = "reportSizeConfigurations: ActivityRecord not found for";
        b(list4, exceptionItem5);
        List list5 = ((ExceptionCatchStrategy) systemHandlerStrategy).fixList;
        ExceptionItem exceptionItem6 = new ExceptionItem();
        exceptionItem6.type = "java.lang.IllegalArgumentException";
        exceptionItem6.causeType = null;
        exceptionItem6.stackFrameList = null;
        exceptionItem6.detailMessage = "not attached to window manager";
        b(list5, exceptionItem6);
        List list6 = ((ExceptionCatchStrategy) systemHandlerStrategy).fixList;
        ExceptionItem exceptionItem7 = new ExceptionItem();
        exceptionItem7.type = "java.lang.IllegalArgumentException";
        exceptionItem7.causeType = null;
        exceptionItem7.stackFrameList = null;
        exceptionItem7.detailMessage = "Tmp detached view should be removed from RecyclerView";
        b(list6, exceptionItem7);
        List list7 = ((ExceptionCatchStrategy) systemHandlerStrategy).fixList;
        ArrayList arrayList2 = !TextUtils.isEmpty("android.app.ActivityThread.handleDestroyActivity") ? new ArrayList() : null;
        ExceptionItem exceptionItem8 = new ExceptionItem();
        exceptionItem8.type = "java.lang.IllegalArgumentException";
        exceptionItem8.causeType = null;
        exceptionItem8.stackFrameList = arrayList2;
        exceptionItem8.detailMessage = null;
        b(list7, exceptionItem8);
        List list8 = ((ExceptionCatchStrategy) systemHandlerStrategy).fixList;
        ExceptionItem exceptionItem9 = new ExceptionItem();
        exceptionItem9.type = "java.lang.NullPointerException";
        exceptionItem9.causeType = null;
        exceptionItem9.stackFrameList = null;
        exceptionItem9.detailMessage = "Attempt to read from field";
        b(list8, exceptionItem9);
        List list9 = ((ExceptionCatchStrategy) systemHandlerStrategy).fixList;
        ExceptionItem exceptionItem10 = new ExceptionItem();
        exceptionItem10.type = "java.lang.OutOfMemoryError";
        exceptionItem10.causeType = null;
        exceptionItem10.stackFrameList = null;
        exceptionItem10.detailMessage = "pthread_create (1040KB stack) failed";
        b(list9, exceptionItem10);
        List list10 = ((ExceptionCatchStrategy) systemHandlerStrategy).fixList;
        ExceptionItem exceptionItem11 = new ExceptionItem();
        exceptionItem11.type = "android.os.BadParcelableException";
        exceptionItem11.causeType = null;
        exceptionItem11.stackFrameList = null;
        exceptionItem11.detailMessage = "ClassNotFoundException when unmarshalling: androidx.fragment.app.FragmentManagerState";
        b(list10, exceptionItem11);
        List list11 = ((ExceptionCatchStrategy) systemHandlerStrategy).fixList;
        ExceptionItem exceptionItem12 = new ExceptionItem();
        exceptionItem12.type = "android.os.BadParcelableException";
        exceptionItem12.causeType = null;
        exceptionItem12.stackFrameList = null;
        exceptionItem12.detailMessage = "ClassNotFoundException when unmarshalling: android.support.design.widget.BottomNavigationView$SavedState";
        b(list11, exceptionItem12);
        List list12 = ((ExceptionCatchStrategy) systemHandlerStrategy).fixList;
        ExceptionItem exceptionItem13 = new ExceptionItem();
        exceptionItem13.type = "java.lang.RuntimeException";
        exceptionItem13.causeType = "android.os.DeadSystemException";
        exceptionItem13.stackFrameList = null;
        exceptionItem13.detailMessage = "Unable to unbind to service";
        b(list12, exceptionItem13);
        List list13 = ((ExceptionCatchStrategy) systemHandlerStrategy).fixList;
        ArrayList arrayList3 = !TextUtils.isEmpty("android.app.ContextImpl.unbindService") ? new ArrayList() : null;
        ExceptionItem exceptionItem14 = new ExceptionItem();
        exceptionItem14.type = "java.lang.RuntimeException";
        exceptionItem14.causeType = "android.os.DeadSystemException";
        exceptionItem14.stackFrameList = arrayList3;
        exceptionItem14.detailMessage = "android.os.DeadSystemException";
        b(list13, exceptionItem14);
        List list14 = ((ExceptionCatchStrategy) systemHandlerStrategy).fixList;
        ArrayList arrayList4 = !TextUtils.isEmpty("android.app.ContextImpl.registerReceiver") ? new ArrayList() : null;
        ExceptionItem exceptionItem15 = new ExceptionItem();
        exceptionItem15.type = "java.lang.RuntimeException";
        exceptionItem15.causeType = "android.os.DeadSystemException";
        exceptionItem15.stackFrameList = arrayList4;
        exceptionItem15.detailMessage = "android.os.DeadSystemException";
        b(list14, exceptionItem15);
        List list15 = ((ExceptionCatchStrategy) systemHandlerStrategy).fixList;
        ArrayList arrayList5 = !TextUtils.isEmpty("android.app.ContextImpl.registerReceiver") ? new ArrayList() : null;
        ExceptionItem exceptionItem16 = new ExceptionItem();
        exceptionItem16.type = "java.lang.RuntimeException";
        exceptionItem16.causeType = "android.os.DeadSystemException";
        exceptionItem16.stackFrameList = arrayList5;
        exceptionItem16.detailMessage = "android.os.DeadSystemException";
        b(list15, exceptionItem16);
        List list16 = ((ExceptionCatchStrategy) systemHandlerStrategy).fixList;
        ArrayList arrayList6 = !TextUtils.isEmpty("android.hardware.display.DisplayManagerGlobal.getDisplayInfo") ? new ArrayList() : null;
        ExceptionItem exceptionItem17 = new ExceptionItem();
        exceptionItem17.type = "java.lang.RuntimeException";
        exceptionItem17.causeType = "android.os.DeadSystemException";
        exceptionItem17.stackFrameList = arrayList6;
        exceptionItem17.detailMessage = "android.os.DeadSystemException";
        b(list16, exceptionItem17);
        List list17 = ((ExceptionCatchStrategy) systemHandlerStrategy).fixList;
        ExceptionItem exceptionItem18 = new ExceptionItem();
        exceptionItem18.type = "java.lang.RuntimeException";
        exceptionItem18.causeType = "android.os.DeadSystemException";
        exceptionItem18.stackFrameList = null;
        exceptionItem18.detailMessage = null;
        b(list17, exceptionItem18);
        List list18 = ((ExceptionCatchStrategy) systemHandlerStrategy).fixList;
        ExceptionItem exceptionItem19 = new ExceptionItem();
        exceptionItem19.type = "java.lang.RuntimeException";
        exceptionItem19.causeType = "android.util.SuperNotCalledException";
        exceptionItem19.stackFrameList = null;
        exceptionItem19.detailMessage = null;
        b(list18, exceptionItem19);
        List list19 = ((ExceptionCatchStrategy) systemHandlerStrategy).fixList;
        ExceptionItem exceptionItem20 = new ExceptionItem();
        exceptionItem20.type = "java.lang.RuntimeException";
        exceptionItem20.causeType = "android.content.res.Resources$NotFoundException";
        exceptionItem20.stackFrameList = null;
        exceptionItem20.detailMessage = null;
        b(list19, exceptionItem20);
        List list20 = ((ExceptionCatchStrategy) systemHandlerStrategy).fixList;
        ExceptionItem exceptionItem21 = new ExceptionItem();
        exceptionItem21.type = "java.lang.RuntimeException";
        exceptionItem21.causeType = "java.lang.IllegalArgumentException";
        exceptionItem21.stackFrameList = null;
        exceptionItem21.detailMessage = "{com.alibaba.aliexpresshd/com.twitter.sdk.android.core.identity.OAuthActivity}: java.lang.IllegalStateException: Must initialize Twitter before using getInstance()";
        b(list20, exceptionItem21);
        List list21 = ((ExceptionCatchStrategy) systemHandlerStrategy).fixList;
        ExceptionItem exceptionItem22 = new ExceptionItem();
        exceptionItem22.type = "java.lang.RuntimeException";
        exceptionItem22.causeType = "java.lang.IllegalArgumentException";
        exceptionItem22.stackFrameList = null;
        exceptionItem22.detailMessage = "{com.alibaba.aliexpresshd/ru.ok.android.sdk.OkAuthActivity}: java.lang.IllegalStateException: No instance available. Odnoklassniki.createInstance() needs to be called before";
        b(list21, exceptionItem22);
        List list22 = ((ExceptionCatchStrategy) systemHandlerStrategy).fixList;
        ExceptionItem exceptionItem23 = new ExceptionItem();
        exceptionItem23.type = "java.lang.RuntimeException";
        exceptionItem23.causeType = "java.lang.IllegalArgumentException";
        exceptionItem23.stackFrameList = null;
        exceptionItem23.detailMessage = "Odnoklassniki.createInstance() needs to be called before Odnoklassniki.getInstance()";
        b(list22, exceptionItem23);
        List list23 = ((ExceptionCatchStrategy) systemHandlerStrategy).fixList;
        ExceptionItem exceptionItem24 = new ExceptionItem();
        exceptionItem24.type = "java.lang.RuntimeException";
        exceptionItem24.causeType = null;
        exceptionItem24.stackFrameList = null;
        exceptionItem24.detailMessage = "Unable to destroy activity";
        b(list23, exceptionItem24);
        List list24 = ((ExceptionCatchStrategy) systemHandlerStrategy).fixList;
        ExceptionItem exceptionItem25 = new ExceptionItem();
        exceptionItem25.type = "java.lang.RuntimeException";
        exceptionItem25.causeType = null;
        exceptionItem25.stackFrameList = null;
        exceptionItem25.detailMessage = "InputChannel is not initialized";
        b(list24, exceptionItem25);
        List list25 = ((ExceptionCatchStrategy) systemHandlerStrategy).fixList;
        ExceptionItem exceptionItem26 = new ExceptionItem();
        exceptionItem26.type = "java.lang.RuntimeException";
        exceptionItem26.causeType = null;
        exceptionItem26.stackFrameList = null;
        exceptionItem26.detailMessage = "{com.alibaba.aliexpresshd/com.facebook.FacebookActivity}: android.util.AndroidRuntimeException: java.lang.reflect.InvocationTargetException";
        b(list25, exceptionItem26);
        List list26 = ((ExceptionCatchStrategy) systemHandlerStrategy).fixList;
        ExceptionItem exceptionItem27 = new ExceptionItem();
        exceptionItem27.type = "java.lang.RuntimeException";
        exceptionItem27.causeType = "android.util.AndroidRuntimeException";
        exceptionItem27.stackFrameList = null;
        exceptionItem27.detailMessage = "Unable to start activity ComponentInfo{com.alibaba.aliexpresshd/com.huawei.hms.activity.BridgeActivity";
        b(list26, exceptionItem27);
        List list27 = ((ExceptionCatchStrategy) systemHandlerStrategy).fixList;
        ExceptionItem exceptionItem28 = new ExceptionItem();
        exceptionItem28.type = "java.lang.RuntimeException";
        exceptionItem28.causeType = "android.util.AndroidRuntimeException";
        exceptionItem28.stackFrameList = null;
        exceptionItem28.detailMessage = "requestFeature() must be called before adding content";
        b(list27, exceptionItem28);
        List list28 = ((ExceptionCatchStrategy) systemHandlerStrategy).fixList;
        ExceptionItem exceptionItem29 = new ExceptionItem();
        exceptionItem29.type = "java.lang.RuntimeException";
        exceptionItem29.causeType = "java.lang.RuntimeException";
        exceptionItem29.stackFrameList = null;
        exceptionItem29.detailMessage = "Using WebView from more than one process at once with the same data directory is not supported";
        b(list28, exceptionItem29);
        List list29 = ((ExceptionCatchStrategy) systemHandlerStrategy).fixList;
        ExceptionItem exceptionItem30 = new ExceptionItem();
        exceptionItem30.type = "java.lang.RuntimeException";
        exceptionItem30.causeType = "java.lang.NullPointerException";
        exceptionItem30.stackFrameList = null;
        exceptionItem30.detailMessage = "Unable to start activity ComponentInfo{com.alibaba.aliexpresshd/com.alibaba.triver.container.TriverSubActivity$TriverSubActivity1}";
        b(list29, exceptionItem30);
        List list30 = ((ExceptionCatchStrategy) systemHandlerStrategy).fixList;
        ExceptionItem exceptionItem31 = new ExceptionItem();
        exceptionItem31.type = "java.lang.RuntimeException";
        exceptionItem31.causeType = "java.lang.NullPointerException";
        exceptionItem31.stackFrameList = null;
        exceptionItem31.detailMessage = "Unable to start activity ComponentInfo{com.alibaba.aliexpresshd/com.alibaba.triver.container.TriverSubActivity$TriverSubActivity3}";
        b(list30, exceptionItem31);
        List list31 = ((ExceptionCatchStrategy) systemHandlerStrategy).fixList;
        ExceptionItem exceptionItem32 = new ExceptionItem();
        exceptionItem32.type = "java.lang.RuntimeException";
        exceptionItem32.causeType = null;
        exceptionItem32.stackFrameList = null;
        exceptionItem32.detailMessage = "Unable to create service androidx.work.impl.background.systemjob.SystemJobService: java.lang.IllegalStateException: WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().";
        b(list31, exceptionItem32);
        return systemHandlerStrategy;
    }

    public static void d(String str, String str2) {
        k kVar = k.b;
        if (kVar.a != null) {
            for (int i = 0; i < kVar.a.size(); i++) {
                kVar.a.get(i).d(str, str2);
            }
        }
        k();
    }

    public static void e(String str, String str2) {
        k kVar = k.b;
        if (kVar.a != null) {
            for (int i = 0; i < kVar.a.size(); i++) {
                kVar.a.get(i).e(str, str2);
            }
        }
        k();
    }

    public static void f(String str, Throwable th) {
        k kVar = k.b;
        if (kVar.a != null) {
            for (int i = 0; i < kVar.a.size(); i++) {
                kVar.a.get(i).e(str, "", th);
            }
        }
        k();
    }

    public static void j(String str, String str2) {
        k kVar = k.b;
        if (kVar.a != null) {
            for (int i = 0; i < kVar.a.size(); i++) {
                kVar.a.get(i).i(str, str2);
            }
        }
        k();
    }

    public static void k() {
        bt1.c cVar = a.b;
        if (cVar != null) {
            cVar.a();
        } else {
            za0.k.d(g.class).v();
        }
    }

    public static void l(String str, String str2) {
        k kVar = k.b;
        if (kVar.a != null) {
            for (int i = 0; i < kVar.a.size(); i++) {
                kVar.a.get(i).v(str, str2);
            }
        }
        k();
    }

    public static void m(String str, String str2) {
        k kVar = k.b;
        if (kVar.a != null) {
            for (int i = 0; i < kVar.a.size(); i++) {
                kVar.a.get(i).w(str, str2);
            }
        }
        k();
    }

    public static void n(d dVar, StringBuilder sb) {
        int iCharAt = (sb.charAt(1) * '(') + (sb.charAt(0) * 1600) + sb.charAt(2) + 1;
        dVar.e.append(new String(new char[]{(char) (iCharAt / 256), (char) (iCharAt % 256)}));
        sb.delete(0, 3);
    }

    public void a(d dVar) {
        StringBuilder sb = new StringBuilder();
        while (dVar.b()) {
            char cA = dVar.a();
            dVar.f++;
            int iG = g(cA, sb);
            int length = dVar.e.length() + ((sb.length() / 3) << 1);
            dVar.c(length);
            int i = dVar.h.b - length;
            if (!dVar.b()) {
                StringBuilder sb2 = new StringBuilder();
                if (sb.length() % 3 == 2 && (i < 2 || i > 2)) {
                    int length2 = sb.length();
                    sb.delete(length2 - iG, length2);
                    dVar.f--;
                    iG = g(dVar.a(), sb2);
                    dVar.h = null;
                }
                while (sb.length() % 3 == 1 && ((iG <= 3 && i != 1) || iG > 3)) {
                    int length3 = sb.length();
                    sb.delete(length3 - iG, length3);
                    dVar.f--;
                    iG = g(dVar.a(), sb2);
                    dVar.h = null;
                }
                break;
            }
            if (sb.length() % 3 == 0) {
                if (fy1.a.g(dVar.a, dVar.f, h()) != h()) {
                    dVar.g = 0;
                    break;
                }
            }
        }
        i(dVar, sb);
    }

    public int g(char c, StringBuilder sb) {
        if (c == ' ') {
            sb.append((char) 3);
            return 1;
        }
        if (c >= '0' && c <= '9') {
            sb.append((char) (c - ','));
            return 1;
        }
        if (c >= 'A' && c <= 'Z') {
            sb.append((char) (c - '3'));
            return 1;
        }
        if (c < ' ') {
            sb.append((char) 0);
            sb.append(c);
            return 2;
        }
        if (c >= '!' && c <= '/') {
            sb.append((char) 1);
            sb.append((char) (c - '!'));
            return 2;
        }
        if (c >= ':' && c <= '@') {
            sb.append((char) 1);
            sb.append((char) (c - '+'));
            return 2;
        }
        if (c >= '[' && c <= '_') {
            sb.append((char) 1);
            sb.append((char) (c - 'E'));
            return 2;
        }
        if (c < '`' || c > 127) {
            sb.append("\u0001\u001e");
            return g((char) (c - 128), sb) + 2;
        }
        sb.append((char) 2);
        sb.append((char) (c - '`'));
        return 2;
    }

    public int h() {
        return 1;
    }

    public void i(d dVar, StringBuilder sb) {
        int length = (sb.length() / 3) << 1;
        int length2 = sb.length() % 3;
        int length3 = dVar.e.length() + length;
        dVar.c(length3);
        int i = dVar.h.b - length3;
        if (length2 == 2) {
            sb.append((char) 0);
            while (sb.length() >= 3) {
                n(dVar, sb);
            }
            if (dVar.b()) {
                dVar.d((char) 254);
            }
        } else if (i == 1 && length2 == 1) {
            while (sb.length() >= 3) {
                n(dVar, sb);
            }
            if (dVar.b()) {
                dVar.d((char) 254);
            }
            dVar.f--;
        } else {
            if (length2 != 0) {
                throw new IllegalStateException("Unexpected case. Please report!");
            }
            while (sb.length() >= 3) {
                n(dVar, sb);
            }
            if (i > 0 || dVar.b()) {
                dVar.d((char) 254);
            }
        }
        dVar.g = 0;
    }
}
