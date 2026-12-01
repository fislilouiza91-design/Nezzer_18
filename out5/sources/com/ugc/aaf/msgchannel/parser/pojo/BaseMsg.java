package com.ugc.aaf.msgchannel.parser.pojo;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.ugc.aaf.base.net.error.InvokeNetError;
import com.ugc.aaf.base.util.j;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class BaseMsg<T> {
    private static final String TAG = "BaseMsg";
    public JSONObject body;
    public int type;
    public String uniqueKey;

    public T getBody(Class<T> cls) throws InvokeNetError {
        JSONObject jSONObject = this.body;
        if (jSONObject == null || jSONObject.size() <= 0 || cls == null) {
            return null;
        }
        if (String.class.equals(cls)) {
            return (T) this.body.toString();
        }
        try {
            T t = (T) JSON.parseObject(JSON.toJSONString(this.body), cls);
            try {
                Method declaredMethod = cls.getDeclaredMethod("fulFill", new Class[0]);
                declaredMethod.setAccessible(true);
                return (T) declaredMethod.invoke(t, new Object[0]);
            } catch (NoSuchMethodException unused) {
                j.l(TAG, "NoSuchMethod of fulFill.");
                return t;
            } catch (SecurityException unused2) {
                j.l(TAG, "Security in fulFill");
                return t;
            }
        } catch (IllegalAccessException e) {
            throw new InvokeNetError(InvokeNetError.CODE_FULFILL_INVOKE_EXCEPTION, e.getMessage(), e, this.body.toString());
        } catch (InvocationTargetException e2) {
            throw new InvokeNetError(InvokeNetError.CODE_FULFILL_INVOKE_EXCEPTION, e2.getMessage(), e2, this.body.toString());
        } catch (Exception e3) {
            throw new InvokeNetError(InvokeNetError.CODE_JSONPROCESS_EXCEPTION, e3.getMessage(), e3, this.body.toString());
        } catch (IncompatibleClassChangeError e4) {
            throw new InvokeNetError(InvokeNetError.CODE_FULFILL_INVOKE_EXCEPTION, "", e4, this.body.toString());
        }
    }
}
