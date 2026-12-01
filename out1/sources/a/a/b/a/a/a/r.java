package a.a.b.a.a.a;

import a.a.d.a.a.a.a;
import a.a.d.a.a.a.b;
import android.os.Looper;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import d.d;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import org.json.JSONObject;
import u.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class r implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f4a;

    public r() {
        throw null;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        l lVar = this.f4a;
        lVar.getClass();
        if (Looper.myLooper() != null && Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalThreadStateException("can't in main thread call rpc .");
        }
        a aVar = (a) method.getAnnotation(a.class);
        boolean z10 = method.getAnnotation(b.class) != null;
        Type genericReturnType = method.getGenericReturnType();
        method.getAnnotations();
        ThreadLocal<Object> threadLocal = l.f16274c;
        threadLocal.set(null);
        l.f16275d.set(null);
        if (aVar == null) {
            throw new IllegalStateException("OperationType must be set.");
        }
        byte[] bArrA = lVar.a(objArr, aVar.value(), lVar.f16276a.incrementAndGet(), z10);
        try {
            String str = new String(bArrA);
            Thread.currentThread().getId();
            JSONObject jSONObject = new JSONObject(str);
            int i10 = jSONObject.getInt("resultStatus");
            if (i10 != 1000) {
                throw new p(Integer.valueOf(i10), jSONObject.optString("tips"));
            }
            Object objOptString = genericReturnType == String.class ? jSONObject.optString("result") : d.d(jSONObject.optString("result"), genericReturnType);
            if (genericReturnType != Void.TYPE) {
                threadLocal.set(objOptString);
            }
            return threadLocal.get();
        } catch (Exception e10) {
            StringBuilder sb2 = new StringBuilder("response  =");
            sb2.append(new String(bArrA));
            sb2.append(":");
            sb2.append(e10);
            throw new p(10, sb2.toString() == null ? CodeInputView.EMPTY_TEXT : e10.getMessage());
        }
    }
}
