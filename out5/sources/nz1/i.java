package nz1;

import java.util.ArrayList;
import java.util.Date;
import org.greenrobot.greendao.DaoException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface i {

    public static class c extends a {
        public final String d;

        public c(String str, Object... objArr) {
            super(objArr);
            this.d = str;
        }

        @Override // nz1.i
        public final void b(StringBuilder sb) {
            sb.append(this.d);
        }
    }

    void a(ArrayList arrayList);

    void b(StringBuilder sb);

    public static abstract class a implements i {
        public final boolean a;
        public final Object b;
        public final Object[] c;

        public a() {
            this.a = false;
            this.b = null;
            this.c = null;
        }

        @Override // nz1.i
        public final void a(ArrayList arrayList) {
            if (this.a) {
                arrayList.add(this.b);
                return;
            }
            Object[] objArr = this.c;
            if (objArr != null) {
                for (Object obj : objArr) {
                    arrayList.add(obj);
                }
            }
        }

        public a(Object obj) {
            this.b = obj;
            this.a = true;
            this.c = null;
        }

        public a(Object[] objArr) {
            this.b = null;
            this.a = false;
            this.c = objArr;
        }
    }

    public static class b extends a {
        public final org.greenrobot.greendao.e d;
        public final String e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(org.greenrobot.greendao.e eVar, String str, Object[] objArr) {
            super(objArr);
            for (int i = 0; i < objArr.length; i++) {
                objArr[i] = c(eVar, objArr[i]);
            }
            this.d = eVar;
            this.e = str;
        }

        public static Object c(org.greenrobot.greendao.e eVar, Object obj) {
            if (obj != null && obj.getClass().isArray()) {
                throw new DaoException("Illegal value: found array, but simple object required");
            }
            Class<?> cls = eVar.b;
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
        public final void b(StringBuilder sb) {
            int i = mz1.d.a;
            sb.append("T");
            sb.append('.');
            sb.append('\"');
            sb.append(this.d.e);
            sb.append('\"');
            sb.append(this.e);
        }

        public b(org.greenrobot.greendao.e eVar) {
            this.d = eVar;
            this.e = " IS NOT NULL";
        }

        public b(org.greenrobot.greendao.e eVar, String str, Object obj) {
            super(c(eVar, obj));
            this.d = eVar;
            this.e = str;
        }
    }
}
