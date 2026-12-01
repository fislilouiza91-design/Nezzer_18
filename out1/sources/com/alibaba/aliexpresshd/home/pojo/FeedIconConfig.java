package com.alibaba.aliexpresshd.home.pojo;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FeedIconConfig {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String extendInfo;
    public int iconType;
    public String image;
    public String showRedPoint;
    public String title;
    public String uniqueId;

    public String getPostId() {
        JSONObject object;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1410876106")) {
            return (String) iSurgeon.surgeon$dispatch("-1410876106", new Object[]{this});
        }
        if (!TextUtils.isEmpty(this.extendInfo)) {
            try {
                object = JSON.parseObject(this.extendInfo);
            } catch (Exception unused) {
                object = null;
            }
            if (object != null) {
                return object.getString("postId");
            }
        }
        return CodeInputView.EMPTY_TEXT;
    }
}
