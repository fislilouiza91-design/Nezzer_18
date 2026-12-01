package com.taobao.android.trade.expr;

import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class ListValueResolver implements ValueResolver {
    @Override // com.taobao.android.trade.expr.ValueResolver
    public boolean canResolve(Object obj, Class<?> cls, String str) {
        return obj instanceof List;
    }

    @Override // com.taobao.android.trade.expr.ValueResolver
    public Object resolve(Object obj, Class<?> cls, String str) {
        try {
            return ((List) obj).get(Integer.parseInt(str));
        } catch (Exception e12) {
            PLog.w(e12.getMessage());
            return null;
        }
    }
}
