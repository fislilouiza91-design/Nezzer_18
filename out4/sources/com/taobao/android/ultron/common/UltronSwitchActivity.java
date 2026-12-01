package com.taobao.android.ultron.common;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.k;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.utils.ApiModifyUtils;
import com.taobao.android.ultron.common.utils.ContainerSwitchUtils;
import com.taobao.android.ultron.common.utils.TimeProfileUtil;
import com.taobao.android.ultron.common.utils.UnifyLog;
import com.taobao.android.ultron.common.utils.WriteRenderDataSwitch;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class UltronSwitchActivity extends Activity {
    private static final String TAG = "UltronSwitchActivity";
    LinearLayout container;

    private void addSwitchInfoView(String str) {
        if (str == null) {
            return;
        }
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setGravity(17);
        this.container.addView(textView);
    }

    private String processContainerDownloadRefresh(Uri uri) {
        if (uri.getQueryParameter("downloadRefresh") == null) {
            return null;
        }
        return ContainerSwitchUtils.toggleContainerDownloadSwitch(getApplicationContext(), Boolean.TRUE.toString().equals(uri.getQueryParameter("downloadRefresh")));
    }

    private String processPurchaseOptSwitch(Uri uri) {
        if (uri.getQueryParameter("perfOpt") == null) {
            return "";
        }
        boolean zEquals = Boolean.TRUE.toString().equals(uri.getQueryParameter("perfOpt"));
        try {
            Field declaredField = Class.forName("com.taobao.android.purchase.TBPurchaseSwitch").getDeclaredField(new String[]{"sForcePerfOpt"}[0]);
            declaredField.setAccessible(true);
            declaredField.set(null, Boolean.valueOf(zEquals));
            if (zEquals) {
                Toast.makeText(getApplicationContext(), "已经打开所有下单优化开关", 0).show();
                return "已经打开所有下单优化开关";
            }
            Toast.makeText(getApplicationContext(), "已经关闭所有下单优化开关", 0).show();
            return "已经关闭所有下单优化开关";
        } catch (Exception e) {
            UnifyLog.e(TAG, e.toString());
            return "";
        }
    }

    private String processReflectFields(Uri uri) {
        if (uri.getQueryParameter("reflectFields") == null) {
            return "";
        }
        String queryParameter = uri.getQueryParameter("reflectFields");
        StringBuilder sb = new StringBuilder("\n");
        try {
            for (JSONObject jSONObject : (JSONArray) JSON.parse(queryParameter)) {
                String string = jSONObject.getString("className");
                String string2 = jSONObject.getString("fieldName");
                String string3 = jSONObject.getString("fieldValue");
                Field declaredField = Class.forName(string).getDeclaredField(string2);
                declaredField.setAccessible(true);
                Class<?> type = declaredField.getType();
                if (type.isAssignableFrom(Integer.TYPE)) {
                    declaredField.set(null, Integer.valueOf(string3));
                } else if (type.isAssignableFrom(Long.TYPE)) {
                    declaredField.set(null, Long.valueOf(string3));
                } else if (type.isAssignableFrom(String.class)) {
                    declaredField.set(null, string3);
                } else {
                    if (!type.isAssignableFrom(Boolean.TYPE)) {
                        sb.append("设置失败，类型没找到");
                        return sb.toString();
                    }
                    declaredField.set(null, Boolean.valueOf(string3));
                }
                sb.append("设置成功:");
                sb.append("\n");
                sb.append("class: ");
                sb.append(string);
                sb.append("\n");
                sb.append("field: ");
                sb.append(string2);
                sb.append(" is ");
                sb.append(string3);
                sb.append("\n");
            }
            return sb.toString();
        } catch (Exception e) {
            UnifyLog.e(TAG, e.toString());
            return "";
        }
    }

    private void processSwitch() {
        Intent intent = getIntent();
        if (intent == null) {
            UnifyLog.e(TAG, "intent == null");
            return;
        }
        Uri data = intent.getData();
        if (data == null) {
            UnifyLog.e(TAG, "uri == null");
            return;
        }
        UnifyLog.e(TAG, k.a(data, "processSwitch uri:"));
        addSwitchInfoView(TimeProfileUtil.processSwitch(this, data));
        addSwitchInfoView(UnifyLog.processSwitch(this, data));
        addSwitchInfoView(ApiModifyUtils.processSwitch(this, data));
        addSwitchInfoView(WriteRenderDataSwitch.processSwitch(this, data));
        addSwitchInfoView(processPurchaseOptSwitch(data));
        addSwitchInfoView(processContainerDownloadRefresh(data));
        addSwitchInfoView(processReflectFields(data));
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ScrollView scrollView = new ScrollView(this);
        LinearLayout linearLayout = new LinearLayout(this);
        this.container = linearLayout;
        linearLayout.setGravity(17);
        scrollView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.topMargin = 60;
        scrollView.addView(this.container, layoutParams);
        setContentView(scrollView);
        try {
            processSwitch();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
