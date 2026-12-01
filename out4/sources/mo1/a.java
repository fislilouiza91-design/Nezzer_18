package mo1;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.network.IResultListener;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements IResultListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ Context a;
    public final /* synthetic */ tm1.a.C0129a b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ c f;

    /* JADX INFO: renamed from: mo1.a$a, reason: collision with other inner class name */
    public class C0101a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public C0101a() {
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2014490130")) {
                iSurgeon.surgeon$dispatch("-2014490130", new Object[]{this});
                return;
            }
            a aVar = a.this;
            aVar.f.a.dismiss();
            aVar.b.a();
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1016870557")) {
                iSurgeon.surgeon$dispatch("-1016870557", new Object[]{this});
                return;
            }
            a aVar = a.this;
            c.a(aVar.a, aVar.c, aVar.d, aVar.e, aVar.f, aVar.b);
        }
    }

    public a(Context context, String str, String str2, String str3, c cVar, tm1.a.C0129a c0129a) {
        this.f = cVar;
        this.a = context;
        this.b = c0129a;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    public final void onResult(int i, Map<String, Object> map) {
        c cVar = this.f;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1087182568")) {
            iSurgeon.surgeon$dispatch("1087182568", new Object[]{this, Integer.valueOf(i), map});
            return;
        }
        tm1.a.C0129a c0129a = this.b;
        try {
            if (200 != i) {
                c0129a.c();
                return;
            }
            if (map == null || map.isEmpty()) {
                return;
            }
            if (!new JSONObject((String) map.get("responseData")).optBoolean("result")) {
                c0129a.c();
                return;
            }
            d dVar = new d(this.a);
            cVar.a = dVar;
            dVar.a(new C0101a());
            cVar.a.show();
        } catch (Exception unused) {
            c0129a.c();
        }
    }
}
