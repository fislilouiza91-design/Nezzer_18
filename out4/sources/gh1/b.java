package gh1;

import com.taobao.accs.data.Message;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.io.g;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.d;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ Ref.ObjectRef b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ b(URL url, Ref.ObjectRef objectRef, String str, ReentrantLock reentrantLock, Condition condition) {
        this.c = url;
        this.b = objectRef;
        this.d = str;
        this.e = reentrantLock;
        this.f = condition;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        Object obj = this.c;
        Ref.ObjectRef objectRef = this.b;
        Object obj2 = this.d;
        Object obj3 = this.f;
        Object obj4 = this.e;
        switch (this.a) {
            case 0:
                Condition condition = (Condition) obj3;
                URL url = (URL) obj;
                i.f(url, "$openIdKeyUrl");
                i.f(objectRef, "$result");
                String str = (String) obj2;
                i.f(str, "$kid");
                ReentrantLock reentrantLock = (ReentrantLock) obj4;
                i.f(reentrantLock, "$lock");
                l lVarOpenConnection = url.openConnection();
                if (lVarOpenConnection == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
                }
                l lVar = (HttpURLConnection) lVarOpenConnection;
                try {
                    try {
                        InputStream inputStream = lVar.getInputStream();
                        i.e(inputStream, "connection.inputStream");
                        String strB = g.b(new BufferedReader(new InputStreamReader(inputStream, d.b), Message.FLAG_REQ_BIT2));
                        lVar.getInputStream().close();
                        objectRef.element = new JSONObject(strB).optString(str);
                        lVar.disconnect();
                        reentrantLock.lock();
                        try {
                            condition.signal();
                            lVar = l.a;
                        } finally {
                            reentrantLock.unlock();
                        }
                        break;
                    } catch (Throwable th) {
                        lVar.disconnect();
                        reentrantLock.lock();
                        try {
                            condition.signal();
                            l lVar2 = l.a;
                            throw th;
                        } finally {
                            reentrantLock.unlock();
                        }
                    }
                } catch (Exception e) {
                    e.getMessage();
                    lVar.disconnect();
                    reentrantLock.lock();
                    try {
                        condition.signal();
                        lVar = l.a;
                    } finally {
                        reentrantLock.unlock();
                    }
                    break;
                }
                return;
            default:
                jq.c cVar = (jq.c) obj;
                vp.a.a(cVar, (com.aliexpress.adc.bridge.handlers.b.a) obj2, objectRef, (vp.a.a) obj4, (vp.g) obj3);
                return;
        }
    }

    public /* synthetic */ b(jq.c cVar, com.aliexpress.adc.bridge.handlers.b.a aVar, Ref.ObjectRef objectRef, vp.a.a aVar2, vp.g gVar) {
        this.c = cVar;
        this.d = aVar;
        this.b = objectRef;
        this.e = aVar2;
        this.f = gVar;
    }
}
