package com.taobao.message.kit.result;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import anet.channel.session.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.exception.ApiException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class Result<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final T data;
    private final String errorCode;
    private final String errorMsg;

    @Nullable
    private final Exception exception;
    private Object mExtra;

    private Result(T t7) {
        this.errorCode = null;
        this.errorMsg = null;
        this.data = t7;
        this.exception = null;
    }

    public static <T> Result<T> error(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1523164262") ? (Result) iSurgeon.surgeon$dispatch("1523164262", new Object[]{str}) : error(String.valueOf(2000), str);
    }

    @Deprecated
    public static <T> Result<T> obtain(T t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2027357419") ? (Result) iSurgeon.surgeon$dispatch("2027357419", new Object[]{t7}) : success(t7);
    }

    public static <T> Result<T> success(T t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-61083889") ? (Result) iSurgeon.surgeon$dispatch("-61083889", new Object[]{t7}) : new Result<>(t7);
    }

    @Nullable
    public String getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-712306719")) {
            return (String) iSurgeon.surgeon$dispatch("-712306719", new Object[]{this});
        }
        if (TextUtils.isEmpty(this.errorCode)) {
            Exception exc = this.exception;
            if (exc instanceof ApiException) {
                return ((ApiException) exc).getCode();
            }
        }
        return this.errorCode;
    }

    public T getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "101397424") ? (T) iSurgeon.surgeon$dispatch("101397424", new Object[]{this}) : this.data;
    }

    @Deprecated
    public String getErrorCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1601003095") ? (String) iSurgeon.surgeon$dispatch("1601003095", new Object[]{this}) : this.errorCode;
    }

    @Deprecated
    public String getErrorMsg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1462187981") ? (String) iSurgeon.surgeon$dispatch("1462187981", new Object[]{this}) : this.errorMsg;
    }

    @Nullable
    public Exception getException() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1945314597") ? (Exception) iSurgeon.surgeon$dispatch("1945314597", new Object[]{this}) : this.exception;
    }

    public Object getExtra() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2031594724") ? iSurgeon.surgeon$dispatch("2031594724", new Object[]{this}) : this.mExtra;
    }

    @Nullable
    public String getMessage() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-834792695")) {
            return (String) iSurgeon.surgeon$dispatch("-834792695", new Object[]{this});
        }
        if (!TextUtils.isEmpty(this.errorMsg)) {
            return this.errorMsg;
        }
        Exception exc = this.exception;
        if (exc == null) {
            return null;
        }
        return exc.getMessage();
    }

    public boolean isSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1954111859")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1954111859", new Object[]{this})).booleanValue();
        }
        return this.errorCode == null;
    }

    public Result<T> setExtra(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1492808556")) {
            return (Result) iSurgeon.surgeon$dispatch("-1492808556", new Object[]{this, obj});
        }
        this.mExtra = obj;
        return this;
    }

    @NonNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "80799076")) {
            return (String) iSurgeon.surgeon$dispatch("80799076", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("Result{errorCode='");
        sb2.append(this.errorCode);
        sb2.append("', errorMsg='");
        sb2.append(this.errorMsg);
        sb2.append("', data=");
        return h.c(sb2, this.data, '}');
    }

    public static <T> Result<T> error(@NonNull Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "939437598")) {
            return (Result) iSurgeon.surgeon$dispatch("939437598", new Object[]{exc});
        }
        String code = exc instanceof ApiException ? ((ApiException) exc).getCode() : null;
        if (code == null) {
            code = String.valueOf(2000);
        }
        return new Result<>(code, exc.getMessage(), exc);
    }

    @Deprecated
    public static <T> Result<T> obtain(String str, String str2, T t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1497485609") ? (Result) iSurgeon.surgeon$dispatch("-1497485609", new Object[]{str, str2, t7}) : new Result<>(str, str2, t7);
    }

    private Result(String str, String str2, T t7) {
        this.errorCode = str;
        this.errorMsg = str2;
        this.data = t7;
        this.exception = new ApiException(str, str2, t7);
    }

    public static <T> Result<T> error(@NonNull String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1478385188") ? (Result) iSurgeon.surgeon$dispatch("-1478385188", new Object[]{str, str2}) : error(str, str2, (Exception) new ApiException(str, str2));
    }

    public static <T> Result<T> error(@NonNull String str, @Nullable String str2, @NonNull Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1964727602") ? (Result) iSurgeon.surgeon$dispatch("1964727602", new Object[]{str, str2, exc}) : error(str, str2, null, exc);
    }

    public static <T> Result<T> error(@NonNull String str, @Nullable String str2, @NonNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "227633920") ? (Result) iSurgeon.surgeon$dispatch("227633920", new Object[]{str, str2, obj}) : error(str, str2, obj, new ApiException(str, str2, obj));
    }

    public static <T> Result<T> error(@NonNull String str, String str2, @Nullable Object obj, @NonNull Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1390316914") ? (Result) iSurgeon.surgeon$dispatch("-1390316914", new Object[]{str, str2, obj, exc}) : new Result<>(str, str2, obj, exc);
    }

    private Result(String str, String str2) {
        this(str, str2, (Exception) new ApiException(str, str2));
    }

    private Result(String str, String str2, @NonNull Exception exc) {
        this(str, str2, null, exc);
    }

    private Result(String str, String str2, @Nullable Object obj, @NonNull Exception exc) {
        this.errorCode = str;
        this.errorMsg = str2;
        this.data = null;
        this.mExtra = obj;
        this.exception = exc;
    }
}
