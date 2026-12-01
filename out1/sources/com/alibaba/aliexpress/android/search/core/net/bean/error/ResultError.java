package com.alibaba.aliexpress.android.search.core.net.bean.error;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.serializer.b;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ResultError implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int CODE_CACHE_EMPTY = 10;
    public static final int CODE_CACHE_TEMPLATE_NOT_VALID = 8;
    public static final int CODE_CANCELED = 2;
    public static final int CODE_EMPTY_CELL = 9;
    public static final int CODE_HANDLE_RESULT_ERROR = 4;
    public static final int CODE_ITEM_LIST_EMPTY = 11;
    public static final int CODE_NETWORK = 1;
    public static final int CODE_PARSE_ERROR = 3;
    public static final int CODE_RAW_DATA_EMPTY = 5;
    public static final int CODE_RAW_DATA_ENCODE = 6;
    public static final int CODE_RAW_DATA_NOT_JSON = 7;
    public static final int CODE_UNKNOWN = 0;
    public static final int CUSTOM_CODE_START = 1000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private Throwable f7079e;
    private JSONObject extraError;
    private int mErrorCode;

    @Nullable
    private String mErrorMsg;
    private NetError mNetError;

    public ResultError(int i10) {
        this.mErrorCode = i10;
    }

    public int getErrorCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-910234629")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-910234629", new Object[]{this})).intValue();
        }
        NetError netError = this.mNetError;
        return netError != null ? netError.getCode() : this.mErrorCode;
    }

    @Nullable
    public String getErrorMsg() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "728764524")) {
            return (String) iSurgeon.surgeon$dispatch("728764524", new Object[]{this});
        }
        NetError netError = this.mNetError;
        return netError != null ? netError.getMsg() : this.mErrorMsg;
    }

    @Nullable
    public Throwable getException() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "250227571")) {
            return (Throwable) iSurgeon.surgeon$dispatch("250227571", new Object[]{this});
        }
        NetError netError = this.mNetError;
        return netError != null ? netError.getException() : this.f7079e;
    }

    public JSONObject getExtraError() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "122179573")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("122179573", new Object[]{this});
        }
        if (this.extraError == null) {
            this.extraError = new JSONObject();
        }
        return this.extraError;
    }

    public String getMtopCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1048839656")) {
            return (String) iSurgeon.surgeon$dispatch("1048839656", new Object[]{this});
        }
        NetError netError = this.mNetError;
        return netError != null ? netError.getMtopCode() : b.c(this.mErrorCode, CodeInputView.EMPTY_TEXT, new StringBuilder());
    }

    public boolean isNetError() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1463498870")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1463498870", new Object[]{this})).booleanValue();
        }
        return this.mErrorCode == 1;
    }

    public void setErrorCode(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "16084591")) {
            iSurgeon.surgeon$dispatch("16084591", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.mErrorCode = i10;
        }
    }

    public void setErrorMsg(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1234535922")) {
            iSurgeon.surgeon$dispatch("1234535922", new Object[]{this, str});
        } else {
            this.mErrorMsg = str;
        }
    }

    public void setException(Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1961726875")) {
            iSurgeon.surgeon$dispatch("1961726875", new Object[]{this, th2});
        } else {
            this.f7079e = th2;
        }
    }

    public void setExtraError(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "994863303")) {
            iSurgeon.surgeon$dispatch("994863303", new Object[]{this, jSONObject});
        } else {
            this.extraError = jSONObject;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1522329893")) {
            return (String) iSurgeon.surgeon$dispatch("1522329893", new Object[]{this});
        }
        NetError netError = this.mNetError;
        if (netError != null) {
            return netError.toString();
        }
        String message = this.mErrorMsg;
        if (TextUtils.isEmpty(message) && getException() != null) {
            message = getException().getMessage();
        }
        return "ResultError(" + this.mErrorCode + "): " + message;
    }

    public ResultError(int i10, @Nullable String str) {
        this.mErrorCode = i10;
        this.mErrorMsg = str;
    }

    public ResultError(int i10, @Nullable Throwable th2) {
        this.mErrorCode = i10;
        this.f7079e = th2;
    }

    public ResultError(NetError netError) {
        this.mErrorCode = 1;
        this.mNetError = netError;
    }
}
