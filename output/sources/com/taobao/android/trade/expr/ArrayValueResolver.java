package com.taobao.android.trade.expr;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class ArrayValueResolver implements ValueResolver {
    @Override // com.taobao.android.trade.expr.ValueResolver
    public boolean canResolve(Object obj, Class<?> cls, String str) {
        return cls.isArray();
    }

    @Override // com.taobao.android.trade.expr.ValueResolver
    public Object resolve(Object obj, Class<?> cls, String str) {
        try {
            return Array.get(obj, Integer.parseInt(str));
        } catch (Exception e12) {
            PLog.w(e12.getMessage());
            return null;
        }
    }
}
