package mn1;

import android.os.Handler;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.ahe.MsgCardTemplateData;
import com.lazada.msg.ui.component.messageflow.message.ahe.NullFilterConcurrentHashMap;
import com.lazada.msg.ui.util.r0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class l extends i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final h b;
    public final HashMap c;
    public final Map<String, MsgCardTemplateData> d;
    public final String e;
    public final HashMap f;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "807238326")) {
                iSurgeon.surgeon$dispatch("807238326", new Object[]{this});
            } else {
                l.this.b();
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final Exception a;

        public b(Exception exc) {
            this.a = exc;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-214697351")) {
                iSurgeon.surgeon$dispatch("-214697351", new Object[]{this});
            } else {
                l.this.c(this.a);
            }
        }
    }

    public class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final HashMap a;
        public final HashMap b;

        public c(HashMap map, HashMap map2) {
            this.a = map;
            this.b = map2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1976972617")) {
                iSurgeon.surgeon$dispatch("-1976972617", new Object[]{this});
            } else {
                l.this.d(this.a, this.b);
            }
        }
    }

    public l(h hVar, Handler handler, NullFilterConcurrentHashMap nullFilterConcurrentHashMap, Map map, String str) {
        super(handler);
        this.f = new HashMap();
        this.b = hVar;
        this.c = new HashMap(nullFilterConcurrentHashMap);
        this.d = map;
        this.e = str;
    }

    @MainThread
    public abstract void b();

    @MainThread
    public abstract void c(@NonNull Exception exc);

    @MainThread
    public abstract void d(HashMap map, HashMap map2);

    @WorkerThread
    public final void execute() {
        boolean z = false;
        HashMap map = this.f;
        HashMap map2 = this.c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "796129681")) {
            iSurgeon.surgeon$dispatch("796129681", new Object[]{this});
            return;
        }
        try {
            for (Map.Entry<String, MsgCardTemplateData> entry : this.d.entrySet()) {
                if (map2.containsKey(entry.getKey())) {
                    MsgCardTemplateData msgCardTemplateData = (MsgCardTemplateData) map2.get(entry.getKey());
                    MsgCardTemplateData value = entry.getValue();
                    if (msgCardTemplateData == null || (value != null && value.getVersion() != msgCardTemplateData.getVersion())) {
                        map.put(entry.getKey(), entry.getValue());
                    }
                } else {
                    map.put(entry.getKey(), entry.getValue());
                }
                z = true;
            }
            if (z) {
                map2.putAll(map);
            }
            if (!this.b.e(this.e)) {
                throw new Exception("saveTemplateDataToFile failed");
            }
            e = null;
        } catch (Exception e) {
            e = e;
            e.printStackTrace();
            HashMap map3 = new HashMap();
            map3.put("template_error", e.toString());
            r0.b("im_dx_template_update_error", map3);
        }
        if (e != null) {
            a(new b(e));
        } else if (z) {
            a(new c(map2, map));
        } else {
            a(new a());
        }
    }
}
