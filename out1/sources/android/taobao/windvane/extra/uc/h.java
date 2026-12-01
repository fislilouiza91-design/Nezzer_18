package android.taobao.windvane.extra.uc;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h implements Handler.Callback {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f385c = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap<WeakReference<WVUCWebView>, String> f386a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f387b;

    public h() {
        p pVar = new p("Windvane");
        pVar.start();
        pVar.f400a = new Handler(pVar.getLooper(), this);
        this.f387b = pVar.a();
    }

    public static synchronized h d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "789164733")) {
            return (h) iSurgeon.surgeon$dispatch("789164733", new Object[0]);
        }
        return f385c;
    }

    public final void a(Hashtable<String, String> hashtable, String str, String str2, WeakReference<WVUCWebView> weakReference) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-360919634")) {
            iSurgeon.surgeon$dispatch("-360919634", new Object[]{this, hashtable, str, str2, weakReference});
            return;
        }
        WVUCWebView wVUCWebView = weakReference.get();
        if (wVUCWebView == null) {
            return;
        }
        wVUCWebView.insertH5MonitorData(str, "url", TextUtils.isEmpty(str) ? CodeInputView.EMPTY_TEXT : str);
        if (TextUtils.isEmpty(str2)) {
            str2 = CodeInputView.EMPTY_TEXT;
        }
        wVUCWebView.insertH5MonitorData(str, "referrer", str2);
        wVUCWebView.insertH5MonitorData(str, "start", String.valueOf(Long.parseLong(hashtable.get("start")) - wVUCWebView.mPageStart));
    }

    public final void b(Hashtable<String, String> hashtable, String str, WeakReference<WVUCWebView> weakReference) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1507844116")) {
            iSurgeon.surgeon$dispatch("1507844116", new Object[]{this, hashtable, str, weakReference});
            return;
        }
        WVUCWebView wVUCWebView = weakReference.get();
        if (wVUCWebView == null) {
            return;
        }
        wVUCWebView.insertH5MonitorData(str, "statusCode", hashtable.get("statusCode"));
        wVUCWebView.insertH5MonitorData(str, "end", String.valueOf(Long.parseLong(hashtable.get("end")) - wVUCWebView.mPageStart));
    }

    public final String c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1495529592")) {
            return (String) iSurgeon.surgeon$dispatch("1495529592", new Object[]{this, str});
        }
        if (TextUtils.isEmpty(str)) {
            return CodeInputView.EMPTY_TEXT;
        }
        ConcurrentHashMap<WeakReference<WVUCWebView>, String> concurrentHashMap = this.f386a;
        Enumeration<WeakReference<WVUCWebView>> enumerationKeys = concurrentHashMap.keys();
        while (enumerationKeys.hasMoreElements()) {
            WeakReference<WVUCWebView> weakReferenceNextElement = enumerationKeys.nextElement();
            WVUCWebView wVUCWebView = weakReferenceNextElement.get();
            if (wVUCWebView != null && str.equals(c1.p.c(concurrentHashMap.get(weakReferenceNextElement)))) {
                c1.n.f();
                return wVUCWebView.bizCode;
            }
        }
        return CodeInputView.EMPTY_TEXT;
    }

    public final void e(int i10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1330972737")) {
            iSurgeon.surgeon$dispatch("1330972737", new Object[]{this, Integer.valueOf(i10), str});
            return;
        }
        if (this.f386a == null || str == null) {
            return;
        }
        Handler handler = this.f387b;
        Message messageObtainMessage = handler.obtainMessage();
        messageObtainMessage.what = 274;
        Hashtable hashtable = new Hashtable();
        hashtable.put("url", str);
        hashtable.put("statusCode", String.valueOf(i10));
        hashtable.put("end", String.valueOf(System.currentTimeMillis()));
        messageObtainMessage.obj = hashtable;
        c1.n.a();
        handler.sendMessage(messageObtainMessage);
    }

    public final void f(String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1560513429")) {
            iSurgeon.surgeon$dispatch("-1560513429", new Object[]{this, map, str});
            return;
        }
        if (this.f386a == null || map == null || str == null) {
            return;
        }
        Handler handler = this.f387b;
        Message messageObtainMessage = handler.obtainMessage();
        messageObtainMessage.what = 273;
        Hashtable hashtable = new Hashtable();
        hashtable.put("url", str);
        String str2 = (String) map.get("Referer");
        if (TextUtils.isEmpty(str2)) {
            str2 = CodeInputView.EMPTY_TEXT;
        }
        hashtable.put("referrer", str2);
        hashtable.put("start", String.valueOf(System.currentTimeMillis()));
        messageObtainMessage.obj = hashtable;
        c1.n.a();
        handler.sendMessage(messageObtainMessage);
    }

    public final void g(WVUCWebView wVUCWebView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-525165961")) {
            iSurgeon.surgeon$dispatch("-525165961", new Object[]{this, wVUCWebView, str});
            return;
        }
        Handler handler = this.f387b;
        Message messageObtainMessage = handler.obtainMessage();
        messageObtainMessage.what = 276;
        ArrayList arrayList = new ArrayList();
        arrayList.add(wVUCWebView);
        arrayList.add(str);
        messageObtainMessage.obj = arrayList;
        handler.sendMessage(messageObtainMessage);
    }

    public final void h(WVUCWebView wVUCWebView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "919564504")) {
            iSurgeon.surgeon$dispatch("919564504", new Object[]{this, wVUCWebView});
            return;
        }
        Handler handler = this.f387b;
        Message messageObtainMessage = handler.obtainMessage();
        messageObtainMessage.what = 275;
        messageObtainMessage.obj = wVUCWebView;
        handler.sendMessage(messageObtainMessage);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x0073  */
    /* JADX WARN: Code duplicated, block: B:26:0x007e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0082  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b2  */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        Object obj;
        ISurgeon iSurgeon;
        ArrayList arrayList;
        String strB;
        Enumeration<WeakReference<WVUCWebView>> enumerationKeys;
        WeakReference<WVUCWebView> weakReferenceNextElement;
        WVUCWebView wVUCWebView;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1997628772")) {
            return ((Boolean) iSurgeon2.surgeon$dispatch("1997628772", new Object[]{this, message})).booleanValue();
        }
        int i10 = message.what;
        ConcurrentHashMap<WeakReference<WVUCWebView>, String> concurrentHashMap = this.f386a;
        switch (i10) {
            case 273:
                Object obj2 = message.obj;
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "2061161933")) {
                    iSurgeon3.surgeon$dispatch("2061161933", new Object[]{this, obj2});
                } else if (obj2 instanceof Hashtable) {
                    Hashtable<String, String> hashtable = (Hashtable) obj2;
                    String strB2 = c1.p.b(c1.p.d(hashtable.get("url")));
                    String strD = c1.p.d(hashtable.get("referrer"));
                    if (TextUtils.isEmpty(strD)) {
                        if (concurrentHashMap.containsValue(strB2)) {
                            Enumeration<WeakReference<WVUCWebView>> enumerationKeys2 = concurrentHashMap.keys();
                            while (enumerationKeys2.hasMoreElements()) {
                                WeakReference<WVUCWebView> weakReferenceNextElement2 = enumerationKeys2.nextElement();
                                weakReferenceNextElement2.get();
                                if (weakReferenceNextElement2.get() != null && concurrentHashMap.get(weakReferenceNextElement2).equals(strB2)) {
                                    a(hashtable, strB2, strD, weakReferenceNextElement2);
                                }
                            }
                        }
                    } else if (concurrentHashMap.containsValue(strD)) {
                        Enumeration<WeakReference<WVUCWebView>> enumerationKeys3 = concurrentHashMap.keys();
                        while (enumerationKeys3.hasMoreElements()) {
                            WeakReference<WVUCWebView> weakReferenceNextElement3 = enumerationKeys3.nextElement();
                            if (weakReferenceNextElement3.get() != null && concurrentHashMap.get(weakReferenceNextElement3).equals(strD)) {
                                a(hashtable, strB2, strD, weakReferenceNextElement3);
                            }
                        }
                    } else {
                        Enumeration<WeakReference<WVUCWebView>> enumerationKeys4 = concurrentHashMap.keys();
                        while (enumerationKeys4.hasMoreElements()) {
                            WeakReference<WVUCWebView> weakReferenceNextElement4 = enumerationKeys4.nextElement();
                            if (weakReferenceNextElement4.get() != null && weakReferenceNextElement4.get().containsH5MonitorData(strD)) {
                                a(hashtable, strB2, strD, weakReferenceNextElement4);
                            }
                        }
                    }
                }
                return false;
            case 274:
                Object obj3 = message.obj;
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-201235952")) {
                    iSurgeon4.surgeon$dispatch("-201235952", new Object[]{this, obj3});
                } else if (obj3 instanceof Hashtable) {
                    Hashtable<String, String> hashtable2 = (Hashtable) obj3;
                    String strB3 = c1.p.b(c1.p.d(hashtable2.get("url")));
                    Enumeration<WeakReference<WVUCWebView>> enumerationKeys5 = concurrentHashMap.keys();
                    while (enumerationKeys5.hasMoreElements()) {
                        WeakReference<WVUCWebView> weakReferenceNextElement5 = enumerationKeys5.nextElement();
                        String str = concurrentHashMap.get(weakReferenceNextElement5);
                        if (str != null && str.contains(strB3)) {
                            b(hashtable2, strB3, weakReferenceNextElement5);
                        }
                    }
                    Enumeration<WeakReference<WVUCWebView>> enumerationKeys6 = concurrentHashMap.keys();
                    while (enumerationKeys6.hasMoreElements()) {
                        WeakReference<WVUCWebView> weakReferenceNextElement6 = enumerationKeys6.nextElement();
                        WVUCWebView wVUCWebView2 = weakReferenceNextElement6.get();
                        if (wVUCWebView2 != null && wVUCWebView2.containsH5MonitorData(strB3)) {
                            b(hashtable2, strB3, weakReferenceNextElement6);
                        }
                    }
                }
                return false;
            case 275:
                Object obj4 = message.obj;
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "1670161599")) {
                    iSurgeon5.surgeon$dispatch("1670161599", new Object[]{this, obj4});
                } else if ((obj4 instanceof WVUCWebView) && concurrentHashMap != null) {
                    Enumeration<WeakReference<WVUCWebView>> enumerationKeys7 = concurrentHashMap.keys();
                    while (enumerationKeys7.hasMoreElements()) {
                        WeakReference<WVUCWebView> weakReferenceNextElement7 = enumerationKeys7.nextElement();
                        WVUCWebView wVUCWebView3 = weakReferenceNextElement7.get();
                        if (wVUCWebView3 != null && obj4.equals(wVUCWebView3)) {
                            concurrentHashMap.remove(weakReferenceNextElement7);
                        }
                    }
                }
                obj = message.obj;
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1678198133")) {
                    iSurgeon.surgeon$dispatch("1678198133", new Object[]{this, obj});
                } else if (obj instanceof ArrayList) {
                    arrayList = (ArrayList) obj;
                    if ((arrayList.get(0) instanceof WVUCWebView) && (arrayList.get(1) instanceof String)) {
                        WVUCWebView wVUCWebView4 = (WVUCWebView) arrayList.get(0);
                        strB = c1.p.b(c1.p.d((String) arrayList.get(1)));
                        enumerationKeys = concurrentHashMap.keys();
                        while (enumerationKeys.hasMoreElements()) {
                            weakReferenceNextElement = enumerationKeys.nextElement();
                            wVUCWebView = weakReferenceNextElement.get();
                            if (wVUCWebView != null && wVUCWebView4.equals(wVUCWebView)) {
                                wVUCWebView.clearH5MonitorData();
                                concurrentHashMap.put(weakReferenceNextElement, strB);
                            }
                        }
                        concurrentHashMap.put(new WeakReference<>(wVUCWebView4), strB);
                    }
                }
                return false;
            case 276:
                obj = message.obj;
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1678198133")) {
                    iSurgeon.surgeon$dispatch("1678198133", new Object[]{this, obj});
                } else if (obj instanceof ArrayList) {
                    arrayList = (ArrayList) obj;
                    if (arrayList.get(0) instanceof WVUCWebView) {
                        WVUCWebView wVUCWebView5 = (WVUCWebView) arrayList.get(0);
                        strB = c1.p.b(c1.p.d((String) arrayList.get(1)));
                        enumerationKeys = concurrentHashMap.keys();
                        while (enumerationKeys.hasMoreElements()) {
                            weakReferenceNextElement = enumerationKeys.nextElement();
                            wVUCWebView = weakReferenceNextElement.get();
                            if (wVUCWebView != null) {
                                wVUCWebView.clearH5MonitorData();
                                concurrentHashMap.put(weakReferenceNextElement, strB);
                            }
                        }
                        concurrentHashMap.put(new WeakReference<>(wVUCWebView5), strB);
                    }
                }
                return false;
            default:
                return false;
        }
    }
}
