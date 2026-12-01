package to1;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.view.im.ImConversationDetailContainerFragment;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final ArrayList a = new ArrayList();
    public static final HashMap<WeakReference<Context>, WeakReference<EventListener>> b = new HashMap<>();

    public static List<EventListener> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2077714036") ? (List) iSurgeon.surgeon$dispatch("-2077714036", new Object[0]) : a;
    }

    public static void b(Context context, Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-582579538")) {
            iSurgeon.surgeon$dispatch("-582579538", new Object[]{context, event});
            return;
        }
        if (context == null) {
            return;
        }
        HashMap<WeakReference<Context>, WeakReference<EventListener>> map = b;
        for (WeakReference<Context> weakReference : map.keySet()) {
            if (weakReference.get() == context) {
                EventListener eventListener = map.get(weakReference).get();
                if (eventListener != null) {
                    eventListener.onEvent(event);
                    return;
                }
                return;
            }
        }
    }

    public static void c(EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1436481062")) {
            iSurgeon.surgeon$dispatch("1436481062", new Object[]{eventListener});
            return;
        }
        ArrayList arrayList = a;
        if (arrayList.contains(eventListener)) {
            return;
        }
        arrayList.add(eventListener);
    }

    public static void d(FragmentActivity fragmentActivity, EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2096377237")) {
            iSurgeon.surgeon$dispatch("2096377237", new Object[]{fragmentActivity, eventListener});
        } else {
            b.put(new WeakReference<>(fragmentActivity), new WeakReference<>(eventListener));
        }
    }

    public static void e(ImConversationDetailContainerFragment imConversationDetailContainerFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-442589377")) {
            iSurgeon.surgeon$dispatch("-442589377", new Object[]{imConversationDetailContainerFragment});
            return;
        }
        ArrayList arrayList = a;
        if (arrayList.contains(imConversationDetailContainerFragment)) {
            arrayList.remove(imConversationDetailContainerFragment);
        }
    }
}
