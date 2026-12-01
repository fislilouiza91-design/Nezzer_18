package com.taobao.android.ultron.common.utils;

import android.content.Context;
import android.net.Uri;
import android.widget.Toast;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class WriteRenderDataSwitch {
    public static final String KEY_WRITE_RENDER_DATA = "writeRenderData";

    public static String processSwitch(Context context, Uri uri) {
        String queryParameter;
        if (context == null || uri == null || (queryParameter = uri.getQueryParameter(KEY_WRITE_RENDER_DATA)) == null) {
            return null;
        }
        boolean zEquals = Boolean.TRUE.toString().equals(queryParameter);
        String strConcat = "开关状态: writeRenderData is ".concat(queryParameter);
        try {
            Field declaredField = Class.forName("com.alibaba.android.ultron.vfw.core.ViewEngine").getDeclaredField("sWriteRenderData");
            declaredField.setAccessible(true);
            declaredField.setBoolean(null, zEquals);
        } catch (ClassNotFoundException e12) {
            e12.printStackTrace();
        } catch (IllegalAccessException e13) {
            e13.printStackTrace();
        } catch (NoSuchFieldException e14) {
            e14.printStackTrace();
        }
        Toast.makeText(context.getApplicationContext(), strConcat, 0).show();
        return strConcat;
    }
}
