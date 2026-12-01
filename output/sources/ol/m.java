package ol;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m {
    public static Class[] a(Object[] objArr) {
        if (objArr.length <= 0) {
            return null;
        }
        Class[] clsArr = new Class[objArr.length];
        for (int i12 = 0; i12 < objArr.length; i12++) {
            clsArr[i12] = objArr[i12].getClass();
        }
        return clsArr;
    }

    public static Object b(Object obj, String str, Object... objArr) {
        if (obj == null) {
            return null;
        }
        try {
            return obj.getClass().getMethod(str, a(objArr)).invoke(obj, objArr);
        } catch (Throwable th2) {
            th2.toString();
            return null;
        }
    }
}
