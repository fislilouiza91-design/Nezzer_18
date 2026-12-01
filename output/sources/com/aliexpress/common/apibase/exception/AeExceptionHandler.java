package com.aliexpress.common.apibase.exception;

import android.content.Context;
import android.widget.Toast;
import androidx.annotation.StringRes;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.pojo.OceanParam2ServerError;
import com.aliexpress.common.io.net.akita.exception.AkInvokeException;
import com.aliexpress.common.io.net.akita.exception.AkServerStatusException;
import com.aliexpress.common.io.net.akita.exception.a;
import com.aliexpress.service.utils.l;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AeExceptionHandler extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String SERVER_ERROR = "Oops! The system is currently busy. Please try again later.";
    private static final String TAG = "AeExceptionHandler";
    private static int serverErrorResId = -1;

    public AeExceptionHandler(Context context) {
        super(context);
    }

    public static void setServerErrorResId(@StringRes int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1619075840")) {
            iSurgeon.surgeon$dispatch("1619075840", new Object[]{Integer.valueOf(i12)});
        } else {
            serverErrorResId = i12;
        }
    }

    @Override // com.aliexpress.common.io.net.akita.exception.a
    public void handle(Exception exc) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-478229729")) {
            iSurgeon.surgeon$dispatch("-478229729", new Object[]{this, exc});
            return;
        }
        if (this.mContext == null) {
            return;
        }
        if (exc instanceof AkInvokeException) {
            if (exc.getCause() != null) {
                exc.getCause().printStackTrace();
                l.b(TAG, ((AkInvokeException) exc).code + " " + exc.getCause().toString(), exc, new Object[0]);
                return;
            }
            return;
        }
        if (exc instanceof AkServerStatusException) {
            OceanParam2ServerError oceanParam2ServerError = (OceanParam2ServerError) ((AkServerStatusException) exc).getServerError(OceanParam2ServerError.class);
            if (oceanParam2ServerError != null) {
                str = "HTTP SERVER_STATUS ERROR: " + oceanParam2ServerError.error_code + " " + oceanParam2ServerError.error_message;
            } else {
                str = "HTTP SERVER_STATUS ERROR: Cannot get head message and code.";
            }
            l.b(TAG, str, exc, new Object[0]);
            int i12 = serverErrorResId;
            if (i12 > 0) {
                Toast.makeText(this.mContext, i12, 0).show();
                return;
            } else {
                Toast.makeText(this.mContext, SERVER_ERROR, 0).show();
                return;
            }
        }
        if (exc instanceof AeResultException) {
            String message = ((AeResultException) exc).getMessage();
            if ("HAVE_HINT_WHEN_BUILD_ORDER_DETAIL_VIEW".equals(message)) {
                Toast.makeText(this.mContext, "Sorry, your order cannot be placed at this time.", 0).show();
            } else {
                Toast.makeText(this.mContext, message, 0).show();
            }
            l.b(TAG, message, exc, new Object[0]);
            return;
        }
        if (exc instanceof AeBusinessException) {
            AeBusinessException aeBusinessException = (AeBusinessException) exc;
            l.b(TAG, aeBusinessException.toString(), aeBusinessException, new Object[0]);
            Toast.makeText(this.mContext, aeBusinessException.toString(), 0).show();
        } else if (exc != null) {
            l.b(TAG, exc.toString(), exc, new Object[0]);
            Toast.makeText(this.mContext, exc.toString(), 0).show();
        }
    }

    public String handleToString(Exception exc) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1368985685")) {
            return (String) iSurgeon.surgeon$dispatch("1368985685", new Object[]{this, exc});
        }
        if (this.mContext == null) {
            return "";
        }
        if (exc instanceof AkInvokeException) {
            if (exc.getCause() != null) {
                exc.getCause().printStackTrace();
                String str2 = ((AkInvokeException) exc).code + " " + exc.getCause().toString();
                l.b(TAG, str2, exc, new Object[0]);
                return str2;
            }
        } else {
            if (exc instanceof AkServerStatusException) {
                AkServerStatusException akServerStatusException = (AkServerStatusException) exc;
                OceanParam2ServerError oceanParam2ServerError = (OceanParam2ServerError) akServerStatusException.getServerError(OceanParam2ServerError.class);
                if (oceanParam2ServerError != null) {
                    str = "HTTP SERVER_STATUS ERROR: " + oceanParam2ServerError.error_code + " " + oceanParam2ServerError.error_message;
                } else {
                    str = "HTTP SERVER_STATUS ERROR: Cannot get head message and code.other message: " + akServerStatusException.code + akServerStatusException.toString();
                }
                l.b(TAG, str, exc, new Object[0]);
                return str;
            }
            if (exc instanceof AeResultException) {
                AeResultException aeResultException = (AeResultException) exc;
                String str3 = "WSMOBILE RESULT ERROR: " + aeResultException.code + AVFSCacheConstants.COMMA_SEP + aeResultException.getMessage();
                l.b(TAG, str3, exc, new Object[0]);
                return str3;
            }
            if (exc instanceof AeBusinessException) {
                AeBusinessException aeBusinessException = (AeBusinessException) exc;
                l.b(TAG, aeBusinessException.toString(), aeBusinessException, new Object[0]);
                return aeBusinessException.toString();
            }
            if (exc != null) {
                l.b(TAG, exc.toString(), exc, new Object[0]);
                return exc.toString();
            }
        }
        return "";
    }
}
