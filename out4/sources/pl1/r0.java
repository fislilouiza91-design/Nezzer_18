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
import com.taobao.accs.common.Constants;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r0 implements Handler.Callback {
    public static final r0 c = new r0();
    public final ConcurrentHashMap b = new ConcurrentHashMap(5, 0.75f, 1);
    public final Handler a = new Handler(androidx.core.app.a0.b("HonorApiManager").getLooper(), this);

    public class a {
        public final LinkedList a = new LinkedList();
        public final LinkedList b = new LinkedList();
        public final m c = new m(this);
        public HonorPushErrorEnum d = null;
        public final m0 e;

        public a(m0 m0Var) {
            this.e = m0Var;
        }

        public final void a() {
            j.f(r0.this.a);
            m mVar = this.c;
            int i = mVar.a.get();
            AtomicInteger atomicInteger = mVar.a;
            if (i != 3) {
                if (i != 5) {
                    return;
                }
                atomicInteger.set(4);
            } else {
                q qVar = mVar.d;
                if (qVar != null) {
                    qVar.c();
                }
                atomicInteger.set(1);
            }
        }

        public final synchronized void b(HonorPushErrorEnum honorPushErrorEnum) {
            try {
                j.f(r0.this.a);
                for (r rVar : this.a) {
                    ApiException apiException = honorPushErrorEnum.toApiException();
                    if (rVar.a != null) {
                        rVar.a(apiException, null);
                    }
                }
                this.a.clear();
                this.d = honorPushErrorEnum;
                a();
                r0.this.b.remove(this.e);
            } catch (Throwable th) {
                throw th;
            }
        }

        public final synchronized void c(r<?> rVar) {
            Object objNewInstance;
            Type type;
            try {
                this.b.add(rVar);
                m mVar = this.c;
                b bVar = new b();
                bVar.a = rVar;
                rVar.getClass();
                try {
                    Type genericSuperclass = rVar.getClass().getGenericSuperclass();
                    Class cls = (genericSuperclass == null || (type = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]) == null) ? null : (Class) type;
                    objNewInstance = (cls == null || cls.isPrimitive()) ? null : cls.newInstance();
                } catch (Exception e) {
                    l.a("In newResponseInstance, instancing exception." + e.getMessage());
                }
                com.hihonor.push.sdk.h0 h0Var = new com.hihonor.push.sdk.h0(objNewInstance, bVar);
                IPushInvoke iPushInvoke = mVar.b;
                RequestHeader requestHeader = rVar.c;
                Bundle bundle = new Bundle();
                Bundle bundle2 = new Bundle();
                MessageCodec.formMessageEntity(requestHeader, bundle);
                MessageCodec.formMessageEntity(null, bundle2);
                DataBuffer dataBuffer = new DataBuffer(UpMsgType.REQUEST_PUSH_TOKEN, bundle, bundle2);
                if (iPushInvoke != null) {
                    try {
                        iPushInvoke.call(dataBuffer, h0Var);
                    } catch (Exception e2) {
                        e2.toString();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        public final synchronized void d() {
            try {
                j.f(r0.this.a);
                this.d = null;
                Iterator it = this.a.iterator();
                while (it.hasNext()) {
                    c((r) it.next());
                }
                this.a.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static class b implements v {
        public r<?> a;

        public b() {
            throw null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        a aVar;
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            r rVar = (r) message.obj;
            m0 m0Var = rVar.b;
            if (m0Var == null || !this.b.containsKey(m0Var) || (aVar = (a) this.b.get(m0Var)) == null) {
                return true;
            }
            synchronized (aVar) {
                try {
                    aVar.b.remove(rVar);
                    if (aVar.a.peek() == null || aVar.b.peek() == null) {
                        aVar.a();
                        r0.this.b.remove(aVar.e);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        r<?> rVar2 = (r) message.obj;
        m0 m0Var2 = rVar2.b;
        a aVar2 = (a) this.b.get(m0Var2);
        if (aVar2 == null) {
            aVar2 = new a(m0Var2);
            this.b.put(m0Var2, aVar2);
        }
        synchronized (aVar2) {
            try {
                j.f(r0.this.a);
                AtomicInteger atomicInteger = aVar2.c.a;
                if (atomicInteger.get() == 3 || atomicInteger.get() == 4) {
                    aVar2.c(rVar2);
                } else {
                    aVar2.a.add(rVar2);
                    HonorPushErrorEnum honorPushErrorEnum = aVar2.d;
                    if (honorPushErrorEnum == null || honorPushErrorEnum.getErrorCode() == 0) {
                        synchronized (aVar2) {
                            try {
                                j.f(r0.this.a);
                                AtomicInteger atomicInteger2 = aVar2.c.a;
                                if (!(atomicInteger2.get() == 3 || atomicInteger2.get() == 4) && aVar2.c.a.get() != 5) {
                                    m mVar = aVar2.c;
                                    mVar.getClass();
                                    int i2 = mVar.a.get();
                                    if (i2 != 3 && i2 != 5 && i2 != 4) {
                                        y yVar = y.e;
                                        int iJ = j.j(yVar.a());
                                        if (iJ == HonorPushErrorEnum.SUCCESS.getErrorCode()) {
                                            mVar.a.set(5);
                                            ql1.a aVarE = j.e(yVar.a());
                                            q qVar = new q();
                                            qVar.b = null;
                                            qVar.c = false;
                                            mVar.d = qVar;
                                            qVar.a = new k(mVar);
                                            if ((TextUtils.isEmpty(aVarE.c) && TextUtils.isEmpty(null)) || TextUtils.isEmpty(aVarE.a)) {
                                                Objects.toString(aVarE);
                                                qVar.b(8002004);
                                            } else {
                                                Intent intent = new Intent();
                                                String str = aVarE.a;
                                                String str2 = aVarE.c;
                                                if (TextUtils.isEmpty(str2)) {
                                                    intent.setAction(null);
                                                    intent.setPackage(str);
                                                } else {
                                                    intent.setComponent(new ComponentName(str, str2));
                                                }
                                                synchronized (q.d) {
                                                    try {
                                                        if (yVar.a().bindService(intent, qVar, 1)) {
                                                            Handler handler = qVar.b;
                                                            if (handler != null) {
                                                                handler.removeMessages(1001);
                                                            } else {
                                                                qVar.b = new Handler(Looper.getMainLooper(), new n(qVar));
                                                            }
                                                            qVar.b.sendEmptyMessageDelayed(1001, Constants.TIMEOUT_PING);
                                                        } else {
                                                            qVar.c = true;
                                                            qVar.b(8002001);
                                                        }
                                                    } catch (Throwable th2) {
                                                        throw th2;
                                                    }
                                                }
                                            }
                                        } else {
                                            mVar.a(iJ);
                                        }
                                    }
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    } else {
                        aVar2.b(aVar2.d);
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return true;
    }
}
