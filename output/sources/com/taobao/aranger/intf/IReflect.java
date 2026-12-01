package com.taobao.aranger.intf;

import androidx.annotation.Keep;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Keep
public interface IReflect {
    @Keep
    Method getHideMethod(Class<?> cls, String str, Class<?>... clsArr);
}
