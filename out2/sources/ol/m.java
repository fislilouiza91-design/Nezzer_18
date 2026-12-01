package ol;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m {
    public static Class[] a(Object[] objArr) {
        if (objArr.length <= 0) {
            return null;
        }
        Class[] clsArr = new Class[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            clsArr[i] = objArr[i].getClass();
        }
        return clsArr;
    }

    public static Object b(Object obj, String str, Object... objArr) {
        if (obj == null) {
            return null;
        }
        try {
            return obj.getClass().getMethod(str, a(objArr)).invoke(obj, objArr);
        } catch (Throwable th) {
            th.toString();
            return null;
        }
    }
}
