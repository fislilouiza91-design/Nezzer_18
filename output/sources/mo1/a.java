package mo1;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.constant.NetworkConstants;
import com.taobao.message.kit.network.IResultListener;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements IResultListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f62089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ tm1.a.C0960a f62090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f62091c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f62092d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f62093e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f62094f;

    /* JADX INFO: renamed from: mo1.a$a, reason: collision with other inner class name */
    public class C0773a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public C0773a() {
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2014490130")) {
                iSurgeon.surgeon$dispatch("-2014490130", new Object[]{this});
                return;
            }
            a aVar = a.this;
            aVar.f62094f.f62100a.dismiss();
            aVar.f62090b.a();
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1016870557")) {
                iSurgeon.surgeon$dispatch("-1016870557", new Object[]{this});
                return;
            }
            a aVar = a.this;
            c.a(aVar.f62089a, aVar.f62091c, aVar.f62092d, aVar.f62093e, aVar.f62094f, aVar.f62090b);
        }
    }

    public a(Context context, String str, String str2, String str3, c cVar, tm1.a.C0960a c0960a) {
        this.f62094f = cVar;
        this.f62089a = context;
        this.f62090b = c0960a;
        this.f62091c = str;
        this.f62092d = str2;
        this.f62093e = str3;
    }

    @Override // com.taobao.message.kit.network.IResultListener
    public final void onResult(int i12, Map<String, Object> map) {
        c cVar = this.f62094f;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1087182568")) {
            iSurgeon.surgeon$dispatch("1087182568", new Object[]{this, Integer.valueOf(i12), map});
            return;
        }
        tm1.a.C0960a c0960a = this.f62090b;
        try {
            if (200 != i12) {
                c0960a.c();
                return;
            }
            if (map == null || map.isEmpty()) {
                return;
            }
            if (!new JSONObject((String) map.get(NetworkConstants.ResponseDataKey.RESPONSE_DATA)).optBoolean("result")) {
                c0960a.c();
                return;
            }
            d dVar = new d(this.f62089a);
            cVar.f62100a = dVar;
            dVar.a(new C0773a());
            cVar.f62100a.show();
        } catch (Exception unused) {
            c0960a.c();
        }
    }
}
