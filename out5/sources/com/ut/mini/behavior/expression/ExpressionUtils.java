package com.ut.mini.behavior.expression;

import java.math.BigDecimal;
import java.math.BigInteger;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class ExpressionUtils {
    private static final String TAG = "ExpressionUtils";
    private static final Number ZERO = new Integer(0);

    private ExpressionUtils() {
    }

    public static boolean applyNumberRelationalOperator(Object obj, Object obj2, NumberRelationalOperator numberRelationalOperator) throws ExpressionException {
        if (isBigDecimal(obj2)) {
            return numberRelationalOperator.apply((BigDecimal) coerceToPrimitiveNumber(obj, BigDecimal.class), (BigDecimal) coerceToPrimitiveNumber(obj2, BigDecimal.class));
        }
        if (isFloatingPointType(obj2)) {
            return numberRelationalOperator.apply(coerceToPrimitiveNumber(obj, Double.class).doubleValue(), coerceToPrimitiveNumber(obj2, Double.class).doubleValue());
        }
        if (isBigInteger(obj2)) {
            return numberRelationalOperator.apply((BigInteger) coerceToPrimitiveNumber(obj, BigInteger.class), (BigInteger) coerceToPrimitiveNumber(obj2, BigInteger.class));
        }
        if (isIntegerType(obj2)) {
            return numberRelationalOperator.apply(coerceToPrimitiveNumber(obj, Double.class).doubleValue(), coerceToPrimitiveNumber(obj2, Double.class).doubleValue());
        }
        return false;
    }

    public static boolean applyRelationalOperator(Object obj, Object obj2, NumberRelationalOperator numberRelationalOperator) throws ExpressionException {
        if (isBigDecimal(obj)) {
            return numberRelationalOperator.apply((BigDecimal) coerceToPrimitiveNumber(obj, BigDecimal.class), (BigDecimal) coerceToPrimitiveNumber(obj2, BigDecimal.class));
        }
        if (isFloatingPointType(obj)) {
            return numberRelationalOperator.apply(coerceToPrimitiveNumber(obj, Double.class).doubleValue(), coerceToPrimitiveNumber(obj2, Double.class).doubleValue());
        }
        if (isBigInteger(obj)) {
            return numberRelationalOperator.apply((BigInteger) coerceToPrimitiveNumber(obj, BigInteger.class), (BigInteger) coerceToPrimitiveNumber(obj2, BigInteger.class));
        }
        if (isIntegerType(obj)) {
            return numberRelationalOperator.apply(coerceToPrimitiveNumber(obj, Long.class).longValue(), coerceToPrimitiveNumber(obj2, Long.class).longValue());
        }
        if (obj instanceof String) {
            return numberRelationalOperator.apply(coerceToString(obj), coerceToString(obj2));
        }
        if (obj instanceof Comparable) {
            try {
                int iCompareTo = ((Comparable) obj).compareTo(obj2);
                return numberRelationalOperator.apply(iCompareTo, -iCompareTo);
            } catch (Exception e) {
                e.l(TAG, e, new Object[0]);
                return false;
            }
        }
        if (!(obj2 instanceof Comparable)) {
            e.m(TAG, new Object[]{"不支持的类型 OperatorSymbol", numberRelationalOperator.getOperatorSymbol(), "leftClass", obj.getClass().getName(), "rightClass", obj2.getClass().getName()});
            return false;
        }
        try {
            int iCompareTo2 = ((Comparable) obj2).compareTo(obj);
            return numberRelationalOperator.apply(-iCompareTo2, iCompareTo2);
        } catch (Exception e2) {
            e.l(TAG, e2, new Object[0]);
            return false;
        }
    }

    public static Object coerce(Object obj, Class cls) throws ExpressionException {
        if (cls == String.class) {
            return coerceToString(obj);
        }
        if (isNumberClass(cls)) {
            return coerceToPrimitiveNumber(obj, cls);
        }
        if (cls == Character.class || cls == Character.TYPE) {
            return coerceToCharacter(obj);
        }
        if (cls == Boolean.class || cls == Boolean.TYPE) {
            return coerceToBoolean(obj);
        }
        throw new ExpressionException("不支持的类型");
    }

    public static Boolean coerceToBoolean(Object obj) throws ExpressionException {
        if (obj == null || "".equals(obj)) {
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

    public static Character coerceToCharacter(Object obj) throws ExpressionException {
        if (obj == null || "".equals(obj)) {
            return new Character((char) 0);
        }
        if (obj instanceof Character) {
            return (Character) obj;
        }
        if (obj instanceof Boolean) {
            return new Character((char) 0);
        }
        if (obj instanceof Number) {
            return new Character((char) ((Number) obj).shortValue());
        }
        return obj instanceof String ? new Character(((String) obj).charAt(0)) : new Character((char) 0);
    }

    public static Number coerceToPrimitiveNumber(Object obj, Class cls) throws ExpressionException {
        if (obj == null || "".equals(obj)) {
            return coerceToPrimitiveNumber(ZERO, cls);
        }
        if (obj instanceof Character) {
            return coerceToPrimitiveNumber((Number) new Short((short) ((Character) obj).charValue()), cls);
        }
        if (obj instanceof Boolean) {
            return coerceToPrimitiveNumber(ZERO, cls);
        }
        if (obj.getClass() == cls) {
            return (Number) obj;
        }
        if (obj instanceof Number) {
            return coerceToPrimitiveNumber((Number) obj, cls);
        }
        if (!(obj instanceof String)) {
            e.m(TAG, new Object[]{"不支持的类型，valueClass", obj.getClass().getName()});
            return coerceToPrimitiveNumber((Number) 0, cls);
        }
        try {
            return coerceToPrimitiveNumber((String) obj, cls);
        } catch (Exception e) {
            e.l(TAG, e, new Object[0]);
            return coerceToPrimitiveNumber(ZERO, cls);
        }
    }

    public static String coerceToString(Object obj) throws ExpressionException {
        if (obj == null) {
            return "";
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        try {
            return obj.toString();
        } catch (Exception e) {
            e.l(TAG, e, new Object[0]);
            return "";
        }
    }

    public static boolean isBigDecimal(Object obj) {
        return obj instanceof BigDecimal;
    }

    public static boolean isBigInteger(Object obj) {
        return obj instanceof BigInteger;
    }

    public static boolean isFloatingPointType(Object obj) {
        return obj != null && isFloatingPointType((Class) obj.getClass());
    }

    public static boolean isIntegerType(Object obj) {
        return obj != null && isIntegerType((Class) obj.getClass());
    }

    private static boolean isNumberClass(Class cls) {
        return cls == Byte.class || cls == Byte.TYPE || cls == Short.class || cls == Short.TYPE || cls == Integer.class || cls == Integer.TYPE || cls == Long.class || cls == Long.TYPE || cls == Float.class || cls == Float.TYPE || cls == Double.class || cls == Double.TYPE || cls == BigInteger.class || cls == BigDecimal.class;
    }

    public static boolean isFloatingPointType(Class cls) {
        return cls == Float.class || cls == Float.TYPE || cls == Double.class || cls == Double.TYPE;
    }

    public static boolean isIntegerType(Class cls) {
        return cls == Byte.class || cls == Byte.TYPE || cls == Short.class || cls == Short.TYPE || cls == Character.class || cls == Character.TYPE || cls == Integer.class || cls == Integer.TYPE || cls == Long.class || cls == Long.TYPE;
    }

    public static Number coerceToPrimitiveNumber(Number number, Class cls) throws ExpressionException {
        if (cls != Byte.class && cls != Byte.TYPE) {
            if (cls != Short.class && cls != Short.TYPE) {
                if (cls != Integer.class && cls != Integer.TYPE) {
                    if (cls != Long.class && cls != Long.TYPE) {
                        if (cls != Float.class && cls != Float.TYPE) {
                            if (cls != Double.class && cls != Double.TYPE) {
                                if (cls == BigInteger.class) {
                                    if (number instanceof BigDecimal) {
                                        return ((BigDecimal) number).toBigInteger();
                                    }
                                    return BigInteger.valueOf(number.longValue());
                                }
                                if (cls == BigDecimal.class) {
                                    if (number instanceof BigInteger) {
                                        return new BigDecimal((BigInteger) number);
                                    }
                                    return new BigDecimal(number.doubleValue());
                                }
                                return new Integer(0);
                            }
                            return Double.valueOf(number.doubleValue());
                        }
                        return Float.valueOf(number.floatValue());
                    }
                    return Long.valueOf(number.longValue());
                }
                return Integer.valueOf(number.intValue());
            }
            return Short.valueOf(number.shortValue());
        }
        return Byte.valueOf(number.byteValue());
    }

    public static Number coerceToPrimitiveNumber(String str, Class cls) throws ExpressionException {
        if (cls != Byte.class && cls != Byte.TYPE) {
            if (cls != Short.class && cls != Short.TYPE) {
                if (cls != Integer.class && cls != Integer.TYPE) {
                    if (cls != Long.class && cls != Long.TYPE) {
                        if (cls != Float.class && cls != Float.TYPE) {
                            if (cls != Double.class && cls != Double.TYPE) {
                                if (cls == BigInteger.class) {
                                    return new BigInteger(str);
                                }
                                if (cls == BigDecimal.class) {
                                    return new BigDecimal(str);
                                }
                                return new Integer(0);
                            }
                            return Double.valueOf(str);
                        }
                        return Float.valueOf(str);
                    }
                    return Long.valueOf(str);
                }
                return Integer.valueOf(str);
            }
            return Short.valueOf(str);
        }
        return Byte.valueOf(str);
    }
}
