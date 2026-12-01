package bn1;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.databinding.k;
import com.alibaba.fastjson.util.TypeUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.opensdk.component.msgflow.MessageCMDConverter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final b a = new b(this);
    public final MessageCMDConverter b;
    public LinkedHashMap c;
    public final ArrayList d;
    public int e;
    public long f;
    public Handler g;
    public final a h;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1033370854")) {
                iSurgeon.surgeon$dispatch("-1033370854", new Object[]{this});
            } else {
                h.this.f();
            }
        }
    }

    public static class b extends k.a<k<MessageDO>> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final WeakReference<h> a;

        public b(h hVar) {
            this.a = new WeakReference<>(hVar);
        }

        public final void a(k<MessageDO> kVar, int i, int i2) {
            MessageDO<?> messageDO;
            boolean z = false;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2107202827")) {
                iSurgeon.surgeon$dispatch("-2107202827", new Object[]{this, kVar, Integer.valueOf(i), Integer.valueOf(i2)});
                return;
            }
            h hVar = this.a.get();
            if (hVar == null) {
                return;
            }
            Map<String, MessageDO<?>> mapB = hVar.b();
            int i3 = i2 + i;
            while (i < i3) {
                MessageDO<?> messageDO2 = (MessageDO) kVar.get(i);
                if (messageDO2 != null && messageDO2.isCMD()) {
                    String strCastToString = TypeUtils.castToString(g.a(messageDO2).get("cmdType"));
                    if (!TextUtils.isEmpty(strCastToString) && ((messageDO = mapB.get(strCastToString)) == null || messageDO.sendTime < messageDO2.sendTime)) {
                        mapB.put(strCastToString, messageDO2);
                        z = true;
                    }
                }
                i++;
            }
            if (z) {
                hVar.a();
            }
        }

        public final void onChanged(k<MessageDO> kVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1970493431")) {
                iSurgeon.surgeon$dispatch("-1970493431", new Object[]{this, kVar});
            }
        }

        public final void onItemRangeChanged(k<MessageDO> kVar, int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1782348713")) {
                iSurgeon.surgeon$dispatch("-1782348713", new Object[]{this, kVar, Integer.valueOf(i), Integer.valueOf(i2)});
            } else {
                a(kVar, i, i2);
            }
        }

        public final void onItemRangeInserted(k<MessageDO> kVar, int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1789811223")) {
                iSurgeon.surgeon$dispatch("1789811223", new Object[]{this, kVar, Integer.valueOf(i), Integer.valueOf(i2)});
            } else {
                a(kVar, i, i2);
            }
        }

        public final void onItemRangeMoved(k<MessageDO> kVar, int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "799289261")) {
                iSurgeon.surgeon$dispatch("799289261", new Object[]{this, kVar, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            }
        }

        public final void onItemRangeRemoved(k<MessageDO> kVar, int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "739271427")) {
                iSurgeon.surgeon$dispatch("739271427", new Object[]{this, kVar, Integer.valueOf(i), Integer.valueOf(i2)});
            }
        }
    }

    public interface c {
        void a(ArrayList arrayList);
    }

    public h() {
        MessageCMDConverter messageCMDConverter = new MessageCMDConverter();
        this.b = messageCMDConverter;
        this.d = new ArrayList();
        this.e = -1;
        this.h = new a();
        messageCMDConverter.register(new i());
    }

    public final void a() {
        LinkedHashMap linkedHashMap;
        Handler handler;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "699013240")) {
            iSurgeon.surgeon$dispatch("699013240", new Object[]{this});
            return;
        }
        if (this.e == 1) {
            LinkedHashMap linkedHashMap2 = this.c;
            if (linkedHashMap2 != null) {
                linkedHashMap2.clear();
                return;
            }
            return;
        }
        MessageLog.d("CMDDataProvider", "dispatchEvent() called");
        if (this.e != 0 || (linkedHashMap = this.c) == null || linkedHashMap.isEmpty() || (handler = this.g) == null) {
            return;
        }
        a aVar = this.h;
        handler.removeCallbacks(aVar);
        this.g.postDelayed(aVar, 50L);
    }

    public final Map<String, MessageDO<?>> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-740703421")) {
            return (Map) iSurgeon.surgeon$dispatch("-740703421", new Object[]{this});
        }
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        return this.c;
    }

    public final k.a<k<MessageDO>> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-781679128") ? (k.a) iSurgeon.surgeon$dispatch("-781679128", new Object[]{this}) : this.a;
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2125355325")) {
            iSurgeon.surgeon$dispatch("2125355325", new Object[]{this});
            return;
        }
        this.e = 1;
        this.b.unregister();
        this.d.clear();
        Handler handler = this.g;
        if (handler != null) {
            handler.removeCallbacks(this.h);
        }
        LinkedHashMap linkedHashMap = this.c;
        if (linkedHashMap != null) {
            linkedHashMap.clear();
        }
    }

    public final void e(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1277891313")) {
            iSurgeon.surgeon$dispatch("-1277891313", new Object[]{this, Long.valueOf(j)});
            return;
        }
        MessageLog.i("CMDDataProvider", "onStart() called with: cmdStartTime = [" + j + "]");
        if (j <= 0) {
            return;
        }
        int i = this.e;
        if (i == 1) {
            MessageLog.w("CMDDataProvider", "onStart() called but current status[" + this.e + "] is destroyed");
            return;
        }
        if (i == 0) {
            MessageLog.w("CMDDataProvider", "onStart() called but current status[" + this.e + "] is started");
        }
        this.f = Math.max(j, this.f);
        this.e = 0;
        if (this.g == null) {
            this.g = new Handler(Looper.getMainLooper());
        }
        a();
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1088233914")) {
            iSurgeon.surgeon$dispatch("-1088233914", new Object[]{this});
            return;
        }
        LinkedHashMap linkedHashMap = this.c;
        if (linkedHashMap == null || linkedHashMap.isEmpty()) {
            MessageLog.d("CMDDataProvider", "postMessages() called, but messages is empty");
            return;
        }
        MessageLog.d("CMDDataProvider", "postMessages() called " + this.c.size());
        int i = this.e;
        if (i != 0) {
            if (i == 1) {
                this.c.clear();
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList(this.c.size());
        long jMax = 0;
        for (MessageDO messageDO : this.c.values()) {
            long j = messageDO.sendTime;
            if (j > this.f) {
                jMax = Math.max(jMax, j);
                if (Env.isDebug()) {
                    MessageLog.d("CMDDataProvider", "add message: sendTime = " + messageDO.sendTime + ", cmd startTime = " + this.f + ", data = " + messageDO.templateData);
                }
                arrayList.add(this.b.convert(messageDO));
            }
        }
        this.c.clear();
        if (jMax > 0) {
            this.f = jMax;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1265039561")) {
            iSurgeon2.surgeon$dispatch("1265039561", new Object[]{this, arrayList});
            return;
        }
        MessageLog.i("CMDDataProvider", "dispatchToCallback() called with: cmdMessages " + arrayList.size());
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ((c) it.next()).a(arrayList);
        }
    }

    public final void g(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1463580896")) {
            iSurgeon.surgeon$dispatch("1463580896", new Object[]{this, cVar});
        } else if (cVar != null) {
            this.d.add(cVar);
        }
    }

    public final void h(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1332385639")) {
            iSurgeon.surgeon$dispatch("1332385639", new Object[]{this, cVar});
        } else if (cVar != null) {
            this.d.remove(cVar);
        }
    }
}
