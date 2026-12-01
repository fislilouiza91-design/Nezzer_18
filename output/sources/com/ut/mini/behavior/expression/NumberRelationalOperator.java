package com.ut.mini.behavior.expression;

import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
abstract class NumberRelationalOperator extends BinaryOperator {
    public abstract boolean apply(double d12, double d13);

    public abstract boolean apply(long j12, long j13);

    @Override // com.ut.mini.behavior.expression.BinaryOperator
    public boolean apply(Object obj, Object obj2) throws ExpressionException {
        return ExpressionUtils.applyNumberRelationalOperator(obj, obj2, this);
    }

    public abstract boolean apply(String str, String str2);

    public abstract boolean apply(BigDecimal bigDecimal, BigDecimal bigDecimal2);

    public abstract boolean apply(BigInteger bigInteger, BigInteger bigInteger2);

    public boolean isEqual(int i12) {
        return i12 == 0;
    }

    public boolean isGreater(int i12) {
        return i12 > 0;
    }

    public boolean isLess(int i12) {
        return i12 < 0;
    }
}
