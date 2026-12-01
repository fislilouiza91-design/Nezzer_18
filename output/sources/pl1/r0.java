package pl1;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.hihonor.push.framework.aidl.DataBuffer;
import com.hihonor.push.framework.aidl.IPushInvoke;
import com.hihonor.push.framework.aidl.MessageCodec;
import com.hihonor.push.framework.aidl.entity.RequestHeader;
import com.hihonor.push.sdk.common.data.ApiException;
import com.hihonor.push.sdk.common.data.UpMsgType;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r0 implements Handler.Callback {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r0 f65851c = new r0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f65853b = new ConcurrentHashMap(5, 0.75f, 1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f65852a = new Handler(androidx.core.app.a0.b("HonorApiManager").getLooper(), this);

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LinkedList f65854a = new LinkedList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final LinkedList f65855b = new LinkedList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final m f65856c = new m(this);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public HonorPushErrorEnum f65857d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final m0 f65858e;

        public a(m0 m0Var) {
            this.f65858e = m0Var;
        }

        public final void a() {
            j.f(r0.this.f65852a);
            m mVar = this.f65856c;
            int i12 = mVar.f65829a.get();
            AtomicInteger atomicInteger = mVar.f65829a;
            if (i12 != 3) {
                if (i12 != 5) {
                    return;
                }
                atomicInteger.set(4);
            } else {
                q qVar = mVar.f65832d;
                if (qVar != null) {
                    qVar.c();
                }
                atomicInteger.set(1);
            }
        }

        public final synchronized void b(HonorPushErrorEnum honorPushErrorEnum) {
            try {
                j.f(r0.this.f65852a);
                for (r rVar : this.f65854a) {
                    ApiException apiException = honorPushErrorEnum.toApiException();
                    if (rVar.f65848a != null) {
                        rVar.a(apiException, null);
                    }
                }
                this.f65854a.clear();
                this.f65857d = honorPushErrorEnum;
                a();
                r0.this.f65853b.remove(this.f65858e);
            } catch (Throwable th2) {
                throw th2;
            }
        }

        public final synchronized void c(r<?> rVar) {
            Object objNewInstance;
            Type type;
            try {
                this.f65855b.add(rVar);
                m mVar = this.f65856c;
                b bVar = new b();
                bVar.f65860a = rVar;
                rVar.getClass();
                try {
                    Type genericSuperclass = rVar.getClass().getGenericSuperclass();
                    Class cls = (genericSuperclass == null || (type = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]) == null) ? null : (Class) type;
                    objNewInstance = (cls == null || cls.isPrimitive()) ? null : cls.newInstance();
                } catch (Exception e12) {
                    l.a("In newResponseInstance, instancing exception." + e12.getMessage());
                }
                com.hihonor.push.sdk.h0 h0Var = new com.hihonor.push.sdk.h0(objNewInstance, bVar);
                IPushInvoke iPushInvoke = mVar.f65830b;
                RequestHeader requestHeader = rVar.f65850c;
                Bundle bundle = new Bundle();
                Bundle bundle2 = new Bundle();
                MessageCodec.formMessageEntity(requestHeader, bundle);
                MessageCodec.formMessageEntity(null, bundle2);
                DataBuffer dataBuffer = new DataBuffer(UpMsgType.REQUEST_PUSH_TOKEN, bundle, bundle2);
                if (iPushInvoke != null) {
                    try {
                        iPushInvoke.call(dataBuffer, h0Var);
                    } catch (Exception e13) {
                        e13.toString();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }

        public final synchronized void d() {
            try {
                j.f(r0.this.f65852a);
                this.f65857d = null;
                Iterator it = this.f65854a.iterator();
                while (it.hasNext()) {
                    c((r) it.next());
                }
                this.f65854a.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static class b implements v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public r<?> f65860a;

        public b() {
            throw null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        a aVar;
        int i12 = message.what;
        if (i12 != 1) {
            if (i12 != 2) {
                return false;
            }
            r rVar = (r) message.obj;
            m0 m0Var = rVar.f65849b;
            if (m0Var == null || !this.f65853b.containsKey(m0Var) || (aVar = (a) this.f65853b.get(m0Var)) == null) {
                return true;
            }
            synchronized (aVar) {
                try {
                    aVar.f65855b.remove(rVar);
                    if (aVar.f65854a.peek() == null || aVar.f65855b.peek() == null) {
                        aVar.a();
                        r0.this.f65853b.remove(aVar.f65858e);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
        r<?> rVar2 = (r) message.obj;
        m0 m0Var2 = rVar2.f65849b;
        a aVar2 = (a) this.f65853b.get(m0Var2);
        if (aVar2 == null) {
            aVar2 = new a(m0Var2);
            this.f65853b.put(m0Var2, aVar2);
        }
        synchronized (aVar2) {
            try {
                j.f(r0.this.f65852a);
                AtomicInteger atomicInteger = aVar2.f65856c.f65829a;
                if (atomicInteger.get() == 3 || atomicInteger.get() == 4) {
                    aVar2.c(rVar2);
                } else {
                    aVar2.f65854a.add(rVar2);
                    HonorPushErrorEnum honorPushErrorEnum = aVar2.f65857d;
                    if (honorPushErrorEnum == null || honorPushErrorEnum.getErrorCode() == 0) {
                        synchronized (aVar2) {
                            try {
                                j.f(r0.this.f65852a);
                                AtomicInteger atomicInteger2 = aVar2.f65856c.f65829a;
                                if (!(atomicInteger2.get() == 3 || atomicInteger2.get() == 4) && aVar2.f65856c.f65829a.get() != 5) {
                                    m mVar = aVar2.f65856c;
                                    mVar.getClass();
                                    int i13 = mVar.f65829a.get();
                                    if (i13 != 3 && i13 != 5 && i13 != 4) {
                                        y yVar = y.f65872e;
                                        int iJ = j.j(yVar.a());
                                        if (iJ == HonorPushErrorEnum.SUCCESS.getErrorCode()) {
                                            mVar.f65829a.set(5);
                                            ql1.a aVarE = j.e(yVar.a());
                                            q qVar = new q();
                                            qVar.f65844b = null;
                                            qVar.f65845c = false;
                                            mVar.f65832d = qVar;
                                            qVar.f65843a = new k(mVar);
                                            if ((TextUtils.isEmpty(aVarE.f66609c) && TextUtils.isEmpty(null)) || TextUtils.isEmpty(aVarE.f66607a)) {
                                                Objects.toString(aVarE);
                                                qVar.b(8002004);
                                            } else {
                                                Intent intent = new Intent();
                                                String str = aVarE.f66607a;
                                                String str2 = aVarE.f66609c;
                                                if (TextUtils.isEmpty(str2)) {
                                                    intent.setAction(null);
                                                    intent.setPackage(str);
                                                } else {
                                                    intent.setComponent(new ComponentName(str, str2));
                                                }
                                                synchronized (q.f65842d) {
                                                    try {
                                                        if (yVar.a().bindService(intent, qVar, 1)) {
                                                            Handler handler = qVar.f65844b;
                                                            if (handler != null) {
                                                                handler.removeMessages(1001);
                                                            } else {
                                                                qVar.f65844b = new Handler(Looper.getMainLooper(), new n(qVar));
                                                            }
                                                            qVar.f65844b.sendEmptyMessageDelayed(1001, 10000L);
                                                        } else {
                                                            qVar.f65845c = true;
                                                            qVar.b(8002001);
                                                        }
                                                    } catch (Throwable th3) {
                                                        throw th3;
                                                    }
                                                }
                                            }
                                        } else {
                                            mVar.a(iJ);
                                        }
                                    }
                                }
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        }
                    } else {
                        aVar2.b(aVar2.f65857d);
                    }
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
        return true;
    }
}
