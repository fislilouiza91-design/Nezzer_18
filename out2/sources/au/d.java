package au;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.abtest.bucketing.expression.ExpressionException;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final Integer a = new Integer(0);

    public static boolean a(Object obj, Object obj2, l lVar) throws ExpressionException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "733659324")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("733659324", new Object[]{obj, obj2, lVar})).booleanValue();
        }
        if (g(obj)) {
            return lVar.f((BigDecimal) d(obj, BigDecimal.class), (BigDecimal) d(obj2, BigDecimal.class));
        }
        if (i(obj)) {
            return lVar.c(d(obj, Double.class).doubleValue(), d(obj2, Double.class).doubleValue());
        }
        if (h(obj)) {
            return lVar.g((BigInteger) d(obj, BigInteger.class), (BigInteger) d(obj2, BigInteger.class));
        }
        if (j(obj)) {
            return lVar.d(d(obj, Long.class).longValue(), d(obj2, Long.class).longValue());
        }
        if (obj instanceof String) {
            return lVar.e(f(obj), f(obj2));
        }
        if (obj instanceof Comparable) {
            try {
                int iCompareTo = ((Comparable) obj).compareTo(obj2);
                return lVar.d(iCompareTo, -iCompareTo);
            } catch (Exception e) {
                bu.b.h("ExpressionUtils", e.getMessage(), e);
                return false;
            }
        }
        if (obj2 instanceof Comparable) {
            try {
                int iCompareTo2 = ((Comparable) obj2).compareTo(obj);
                return lVar.d(-iCompareTo2, iCompareTo2);
            } catch (Exception e2) {
                bu.b.h("ExpressionUtils", e2.getMessage(), e2);
                return false;
            }
        }
        bu.b.g("ExpressionUtils", "不支持的类型，OperatorSymbol=" + lVar.b() + ", leftClass=" + obj.getClass().getName() + ", rightClass=" + obj2.getClass().getName());
        return false;
    }

    public static Boolean b(Object obj) throws ExpressionException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "995399251")) {
            return (Boolean) iSurgeon.surgeon$dispatch("995399251", new Object[]{obj});
        }
        if (obj == null || InitSecurityBridge.BLANK_STRING.equals(obj)) {
            return Boolean.FALSE;
        }
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (!(obj instanceof String)) {
            return Boolean.TRUE;
        }
        try {
            return Boolean.valueOf((String) obj);
        } catch (Exception unused) {
            return Boolean.FALSE;
        }
    }

    public static Number c(Number number, Class cls) throws ExpressionException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1941129455")) {
            return (Number) iSurgeon.surgeon$dispatch("1941129455", new Object[]{number, cls});
        }
        if (cls == Byte.class || cls == Byte.TYPE) {
            return new Byte(number.byteValue());
        }
        if (cls == Short.class || cls == Short.TYPE) {
            return new Short(number.shortValue());
        }
        if (cls == Integer.class || cls == Integer.TYPE) {
            return new Integer(number.intValue());
        }
        if (cls == Long.class || cls == Long.TYPE) {
            return new Long(number.longValue());
        }
        if (cls == Float.class || cls == Float.TYPE) {
            return new Float(number.floatValue());
        }
        if (cls == Double.class || cls == Double.TYPE) {
            return new Double(number.doubleValue());
        }
        if (cls == BigInteger.class) {
            return number instanceof BigDecimal ? ((BigDecimal) number).toBigInteger() : BigInteger.valueOf(number.longValue());
        }
        if (cls == BigDecimal.class) {
            return number instanceof BigInteger ? new BigDecimal((BigInteger) number) : new BigDecimal(number.doubleValue());
        }
        return new Integer(0);
    }

    public static Number d(Object obj, Class cls) throws ExpressionException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1552835257")) {
            return (Number) iSurgeon.surgeon$dispatch("1552835257", new Object[]{obj, cls});
        }
        Integer num = a;
        if (obj == null || InitSecurityBridge.BLANK_STRING.equals(obj)) {
            return c(num, cls);
        }
        if (obj instanceof Character) {
            return c(new Short((short) ((Character) obj).charValue()), cls);
        }
        if (obj instanceof Boolean) {
            return c(num, cls);
        }
        if (obj.getClass() == cls) {
            return (Number) obj;
        }
        if (obj instanceof Number) {
            return c((Number) obj, cls);
        }
        if (!(obj instanceof String)) {
            bu.b.g("ExpressionUtils", "不支持的类型，valueClass=".concat(obj.getClass().getName()));
            return c(0, cls);
        }
        try {
            return e((String) obj, cls);
        } catch (Exception e) {
            bu.b.h("ExpressionUtils", e.getMessage(), e);
            return c(num, cls);
        }
    }

    public static Number e(String str, Class cls) throws ExpressionException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-368860889")) {
            return (Number) iSurgeon.surgeon$dispatch("-368860889", new Object[]{str, cls});
        }
        if (cls == Byte.class || cls == Byte.TYPE) {
            return Byte.valueOf(str);
        }
        if (cls == Short.class || cls == Short.TYPE) {
            return Short.valueOf(str);
        }
        if (cls == Integer.class || cls == Integer.TYPE) {
            return Integer.valueOf(str);
        }
        if (cls == Long.class || cls == Long.TYPE) {
            return Long.valueOf(str);
        }
        if (cls == Float.class || cls == Float.TYPE) {
            return Float.valueOf(str);
        }
        if (cls == Double.class || cls == Double.TYPE) {
            return Double.valueOf(str);
        }
        if (cls == BigInteger.class) {
            return new BigInteger(str);
        }
        return cls == BigDecimal.class ? new BigDecimal(str) : new Integer(0);
    }

    public static String f(Object obj) throws ExpressionException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "611076973")) {
            return (String) iSurgeon.surgeon$dispatch("611076973", new Object[]{obj});
        }
        if (obj == null) {
            return InitSecurityBridge.BLANK_STRING;
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        try {
            return obj.toString();
        } catch (Exception e) {
            bu.b.h("ExpressionUtils", e.getMessage(), e);
            return InitSecurityBridge.BLANK_STRING;
        }
    }

    public static boolean g(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1054730531")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1054730531", new Object[]{obj})).booleanValue();
        }
        return obj != null && (obj instanceof BigDecimal);
    }

    public static boolean h(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1834574166")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1834574166", new Object[]{obj})).booleanValue();
        }
        return obj != null && (obj instanceof BigInteger);
    }

    public static boolean i(Object obj) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "994433938")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("994433938", new Object[]{obj})).booleanValue();
        }
        if (obj != null) {
            Class<?> cls = obj.getClass();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1465265487")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1465265487", new Object[]{cls})).booleanValue();
            } else {
                zBooleanValue = cls == Float.class || cls == Float.TYPE || cls == Double.class || cls == Double.TYPE;
            }
            if (zBooleanValue) {
                return true;
            }
        }
        return false;
    }

    public static boolean j(Object obj) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2096955714")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2096955714", new Object[]{obj})).booleanValue();
        }
        if (obj != null) {
            Class<?> cls = obj.getClass();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "118617251")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("118617251", new Object[]{cls})).booleanValue();
            } else {
                zBooleanValue = cls == Byte.class || cls == Byte.TYPE || cls == Short.class || cls == Short.TYPE || cls == Character.class || cls == Character.TYPE || cls == Integer.class || cls == Integer.TYPE || cls == Long.class || cls == Long.TYPE;
            }
            if (zBooleanValue) {
                return true;
            }
        }
        return false;
    }
}
