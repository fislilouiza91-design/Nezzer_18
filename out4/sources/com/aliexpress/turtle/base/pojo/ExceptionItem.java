package com.aliexpress.turtle.base.pojo;

import android.text.TextUtils;
import com.aliexpress.w.library.widget.CodeInputView;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ExceptionItem {
    public String causeType;
    public String detailMessage;
    public List<String> stackFrameList;
    public String type;

    private Throwable getRootCause(Throwable th) {
        Throwable cause = th.getCause();
        while (cause != null && cause.getCause() != null) {
            cause = cause.getCause();
        }
        return cause;
    }

    private boolean matchCauseType(Throwable th) {
        Throwable rootCause;
        if (TextUtils.isEmpty(this.causeType) || this.causeType.contains(CodeInputView.MASK_TEXT)) {
            return true;
        }
        if (th.getCause() != null && (rootCause = getRootCause(th)) != null) {
            if (this.causeType.equals(rootCause.getClass().getName())) {
                return true;
            }
        }
        return false;
    }

    private boolean matchExceptionMessage(String str) {
        if (TextUtils.isEmpty(this.detailMessage) || this.detailMessage.contains(CodeInputView.MASK_TEXT)) {
            return true;
        }
        return !TextUtils.isEmpty(str) && str.contains(this.detailMessage);
    }

    private boolean matchStackFrame(Throwable th) {
        List<String> list = this.stackFrameList;
        if (list == null || list.size() <= 0 || this.stackFrameList.contains(CodeInputView.MASK_TEXT)) {
            return true;
        }
        for (int i = 0; i < this.stackFrameList.size(); i++) {
            if (!stackFrameExist(this.stackFrameList.get(i), th)) {
                return false;
            }
        }
        return true;
    }

    private boolean stackFrameExist(String str, Throwable th) {
        Throwable cause;
        boolean z = false;
        if (!TextUtils.isEmpty(str)) {
            StackTraceElement[] stackTrace = th.getStackTrace();
            if (stackTrace != null && stackTrace.length > 0) {
                for (StackTraceElement stackTraceElement : stackTrace) {
                    if (stackTraceElement != null) {
                        if (str.equals(stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName())) {
                            z = true;
                            break;
                        }
                    }
                }
            }
            if (!z && (cause = th.getCause()) != null) {
                return stackFrameExist(str, cause);
            }
        }
        return z;
    }

    public boolean match(String str, Throwable th) {
        return matchStackFrame(th) && matchExceptionMessage(str) && matchCauseType(th);
    }
}
