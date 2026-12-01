package nz1;

import java.util.ArrayList;
import java.util.Date;
import org.greenrobot.greendao.DaoException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface i {

    public static class c extends a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f63582d;

        public c(String str, Object... objArr) {
            super(objArr);
            this.f63582d = str;
        }

        @Override // nz1.i
        public final void b(StringBuilder sb2) {
            sb2.append(this.f63582d);
        }
    }

    void a(ArrayList arrayList);

    void b(StringBuilder sb2);

    public static abstract class a implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f63577a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f63578b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Object[] f63579c;

        public a() {
            this.f63577a = false;
            this.f63578b = null;
            this.f63579c = null;
        }

        @Override // nz1.i
        public final void a(ArrayList arrayList) {
            if (this.f63577a) {
                arrayList.add(this.f63578b);
                return;
            }
            Object[] objArr = this.f63579c;
            if (objArr != null) {
                for (Object obj : objArr) {
                    arrayList.add(obj);
                }
            }
        }

        public a(Object obj) {
            this.f63578b = obj;
            this.f63577a = true;
            this.f63579c = null;
        }

        public a(Object[] objArr) {
            this.f63578b = null;
            this.f63577a = false;
            this.f63579c = objArr;
        }
    }

    public static class b extends a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final org.greenrobot.greendao.e f63580d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f63581e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(org.greenrobot.greendao.e eVar, String str, Object[] objArr) {
            super(objArr);
            for (int i12 = 0; i12 < objArr.length; i12++) {
                objArr[i12] = c(eVar, objArr[i12]);
            }
            this.f63580d = eVar;
            this.f63581e = str;
        }

        public static Object c(org.greenrobot.greendao.e eVar, Object obj) {
            if (obj != null && obj.getClass().isArray()) {
                throw new DaoException("Illegal value: found array, but simple object required");
            }
            Class<?> cls = eVar.f65055b;
            if (cls == Date.class) {
                if (obj instanceof Date) {
                    return Long.valueOf(((Date) obj).getTime());
                }
                if (obj instanceof Long) {
                    return obj;
                }
                throw new DaoException(com.alibaba.fastjson.serializer.a.c(obj, "Illegal date value: expected java.util.Date or Long for value "));
            }
            if (cls == Boolean.TYPE || cls == Boolean.class) {
                if (obj instanceof Boolean) {
                    return Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
                }
                if (obj instanceof Number) {
                    int iIntValue = ((Number) obj).intValue();
                    if (iIntValue != 0 && iIntValue != 1) {
                        throw new DaoException(com.alibaba.fastjson.serializer.a.c(obj, "Illegal boolean value: numbers must be 0 or 1, but was "));
                    }
                } else if (obj instanceof String) {
                    String str = (String) obj;
                    if ("TRUE".equalsIgnoreCase(str)) {
                        return 1;
                    }
                    if ("FALSE".equalsIgnoreCase(str)) {
                        return 0;
                    }
                    throw new DaoException(com.alibaba.fastjson.serializer.a.c(obj, "Illegal boolean value: Strings must be \"TRUE\" or \"FALSE\" (case insensitive), but was "));
                }
            }
            return obj;
        }

        @Override // nz1.i
        public final void b(StringBuilder sb2) {
            int i12 = mz1.d.f62575a;
            sb2.append("T");
            sb2.append('.');
            sb2.append('\"');
            sb2.append(this.f63580d.f65058e);
            sb2.append('\"');
            sb2.append(this.f63581e);
        }

        public b(org.greenrobot.greendao.e eVar) {
            this.f63580d = eVar;
            this.f63581e = " IS NOT NULL";
        }

        public b(org.greenrobot.greendao.e eVar, String str, Object obj) {
            super(c(eVar, obj));
            this.f63580d = eVar;
            this.f63581e = str;
        }
    }
}
