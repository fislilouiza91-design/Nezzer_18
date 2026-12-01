package u;

import a.a.b.a.a.a.p;
import android.content.Context;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.http.Header;
import org.apache.http.client.utils.URLEncodedUtils;
import org.apache.http.message.BasicHeader;
import org.apache.http.message.BasicNameValuePair;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ThreadLocal<Object> f16274c = new ThreadLocal<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ThreadLocal<Map<String, Object>> f16275d = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AtomicInteger f16276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f16277b;

    public final byte[] a(Object[] objArr, String str, int i10, boolean z10) {
        f fVar;
        ThreadLocal<Map<String, Object>> threadLocal = f16275d;
        Map<String, Object> map = threadLocal.get() != null ? threadLocal.get() : null;
        try {
            ArrayList arrayList = new ArrayList();
            if (map != null) {
                arrayList.add(new BasicNameValuePair("extParam", d.d.f(map)));
            }
            arrayList.add(new BasicNameValuePair("operationType", str));
            arrayList.add(new BasicNameValuePair("id", i10 + CodeInputView.EMPTY_TEXT));
            arrayList.add(new BasicNameValuePair("requestData", objArr == null ? "[]" : d.d.f(objArr)));
            byte[] bytes = URLEncodedUtils.format(arrayList, "utf-8").getBytes();
            b bVar = this.f16277b.f16273a;
            String str2 = (String) bVar.f16233a.a;
            g gVar = new g();
            gVar.f16252a = str2;
            ArrayList<Header> arrayList2 = new ArrayList<>();
            gVar.f16255d = arrayList2;
            gVar.f16256e = new HashMap();
            gVar.f16253b = bytes;
            gVar.f16254c = "application/x-www-form-urlencoded";
            gVar.f16257f = z10;
            gVar.a("id", String.valueOf(i10));
            gVar.a("operationType", str);
            gVar.a("gzip", String.valueOf(false));
            arrayList2.add(new BasicHeader("uuid", UUID.randomUUID().toString()));
            List list = (List) bVar.f16233a.b;
            if (list != null && !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    gVar.f16255d.add((Header) it.next());
                }
            }
            Thread.currentThread().getId();
            gVar.toString();
            try {
                Context applicationContext = bVar.f16234b.f16235a.getApplicationContext();
                f fVar2 = f.f16242h;
                if (fVar2 == null) {
                    synchronized (f.class) {
                        fVar = f.f16242h;
                        if (fVar == null) {
                            fVar = new f(applicationContext);
                            f.f16242h = fVar;
                        }
                    }
                    fVar2 = fVar;
                }
                j jVar = fVar2.a(gVar).get();
                if (jVar == null) {
                    throw new p(9, "response is null");
                }
                byte[] bArr = jVar.f16272a;
                f16275d.set(null);
                return bArr;
            } catch (InterruptedException e10) {
                throw new p(13, CodeInputView.EMPTY_TEXT, e10);
            } catch (CancellationException e11) {
                throw new p(13, CodeInputView.EMPTY_TEXT, e11);
            } catch (ExecutionException e12) {
                Throwable cause = e12.getCause();
                if (cause == null || !(cause instanceof a.a.b.a.a.a.f)) {
                    throw new p(9, CodeInputView.EMPTY_TEXT, e12);
                }
                a.a.b.a.a.a.f fVar3 = (a.a.b.a.a.a.f) cause;
                int i11 = fVar3.f1a;
                switch (i11) {
                    case 1:
                        i11 = 2;
                        break;
                    case 2:
                        i11 = 3;
                        break;
                    case 3:
                        i11 = 4;
                        break;
                    case 4:
                        i11 = 5;
                        break;
                    case 5:
                        i11 = 6;
                        break;
                    case 6:
                        i11 = 7;
                        break;
                    case 7:
                        i11 = 8;
                        break;
                    case 8:
                        i11 = 15;
                        break;
                    case 9:
                        i11 = 16;
                        break;
                }
                throw new p(Integer.valueOf(i11), fVar3.f2b);
            }
        } catch (Exception e13) {
            StringBuilder sb2 = new StringBuilder("request  =");
            sb2.append(objArr);
            sb2.append(":");
            sb2.append(e13);
            throw new p(9, sb2.toString() == null ? CodeInputView.EMPTY_TEXT : e13.getMessage(), e13);
        }
    }
}
