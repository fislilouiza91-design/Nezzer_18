package com.ali.alihadeviceevaluator.network;

import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.taobao.tao.remotebusiness.IRemoteBaseListener;
import com.taobao.tao.remotebusiness.MtopBusiness;
import l7.b;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class RemoteDeviceManager implements IRemoteBaseListener {
    private static final String BIZ_ID_DEVICE_SCORE = "1";
    public static final String TAG = "RemoteDeviceManager";
    private a dataCaptureListener;

    public interface a {
    }

    public RemoteDeviceManager(a aVar) {
        this.dataCaptureListener = aVar;
    }

    public void fetchData(float f10) {
        MtopTaobaoHaQueryRequest mtopTaobaoHaQueryRequest = new MtopTaobaoHaQueryRequest();
        mtopTaobaoHaQueryRequest.setBizid(BIZ_ID_DEVICE_SCORE);
        mtopTaobaoHaQueryRequest.setDeviceModel(Build.MODEL);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("localScore", String.valueOf(f10));
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        String string = jSONObject.toString();
        mtopTaobaoHaQueryRequest.setData(TextUtils.isEmpty(string) ? CodeInputView.EMPTY_TEXT : Base64.encodeToString(string.getBytes(), 0));
        MtopBusiness.build(Mtop.instance("INNER", b.f14581a), mtopTaobaoHaQueryRequest).registerListener(this).startRequest(MtopTaobaoHaQueryResponse.class);
    }

    public void onError(int i10, MtopResponse mtopResponse, Object obj) {
        g7.b bVar = (g7.b) this.dataCaptureListener;
        if (bVar.f13541a != -1.0f) {
            bVar.d(bVar.f13541a);
        } else {
            bVar.d(100.0f);
        }
        bVar.f13543c = false;
    }

    public void onSuccess(int i10, MtopResponse mtopResponse, BaseOutDo baseOutDo, Object obj) {
        if (baseOutDo == null || !(baseOutDo instanceof MtopTaobaoHaQueryResponse)) {
            return;
        }
        try {
            Float fValueOf = Float.valueOf(((MtopTaobaoHaQueryResponse) baseOutDo).m101getData().score);
            a aVar = this.dataCaptureListener;
            float fFloatValue = fValueOf.floatValue();
            g7.b bVar = (g7.b) aVar;
            bVar.f13543c = false;
            b.f14582b.post(new g7.a(bVar, fFloatValue));
        } catch (NumberFormatException e10) {
            e10.printStackTrace();
        }
    }

    public void onSystemError(int i10, MtopResponse mtopResponse, Object obj) {
        g7.b bVar = (g7.b) this.dataCaptureListener;
        if (bVar.f13541a != -1.0f) {
            bVar.d(bVar.f13541a);
        } else {
            bVar.d(100.0f);
        }
        bVar.f13543c = false;
    }
}
