package android.taobao.windvane.jsbridge.api;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import aq0.a0;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVFile extends WVApiPlugin {
    public static final long FILE_MAX_SIZE = 5242880;

    private boolean canWriteFile(long j10, String str, boolean z10) {
        return (z10 ? j10 + ((long) str.length()) : (long) str.length()) <= FILE_MAX_SIZE;
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("read".equals(str)) {
            read(str2, wVCallBackContext);
            return true;
        }
        if (!"write".equals(str)) {
            return false;
        }
        write(str2, wVCallBackContext);
        return true;
    }

    public final void read(String str, WVCallBackContext wVCallBackContext) {
        String strOptString;
        String strOptString2;
        String strB;
        if (TextUtils.isEmpty(str)) {
            strOptString = CodeInputView.EMPTY_TEXT;
            strOptString2 = CodeInputView.EMPTY_TEXT;
        } else {
            try {
                JSONObject jSONObject = new JSONObject(str);
                strOptString = jSONObject.optString("fileName");
                strOptString2 = jSONObject.optString("share", "false");
                if (strOptString == null || strOptString.contains(File.separator)) {
                    throw new Exception();
                }
            } catch (Exception unused) {
                wVCallBackContext.error(new WVResult(WVResult.PARAM_ERR));
                return;
            }
        }
        String strA = android.taobao.windvane.cache.a.b().a(false);
        if (strA == null) {
            WVResult wVResult = new WVResult();
            wVResult.addData("error", "GET_DIR_FAILED");
            wVCallBackContext.error(wVResult);
            return;
        }
        if ("true".equalsIgnoreCase(strOptString2)) {
            StringBuilder sbA = m0.b.a(strA);
            sbA.append(File.separator);
            strB = d.b(sbA.toString(), "wvShareFiles");
        } else {
            String host = WVUtils.getHost(this.mWebView.getUrl());
            StringBuilder sbA2 = m0.b.a(strA);
            sbA2.append(File.separator);
            strB = d.b(sbA2.toString(), host);
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(new File(a0.b(m0.b.a(strB), File.separator, strOptString)));
            byte[] bArr = new byte[fileInputStream.available()];
            fileInputStream.read(bArr);
            String str2 = new String(bArr, "UTF-8");
            fileInputStream.close();
            WVResult wVResult2 = new WVResult();
            wVResult2.addData(AHEScrollableLayout.MSG_PROPERTY_data, str2);
            wVCallBackContext.success(wVResult2);
        } catch (FileNotFoundException unused2) {
            WVResult wVResult3 = new WVResult();
            wVResult3.addData("error", "FILE_NOT_FOUND");
            wVCallBackContext.error(wVResult3);
        } catch (Exception e10) {
            WVResult wVResult4 = new WVResult();
            wVResult4.addData("error", "READ_FILE_FAILED");
            wVCallBackContext.error(wVResult4);
            e10.printStackTrace();
        }
    }

    public final void write(String str, WVCallBackContext wVCallBackContext) {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strB;
        if (TextUtils.isEmpty(str)) {
            strOptString = CodeInputView.EMPTY_TEXT;
            strOptString4 = CodeInputView.EMPTY_TEXT;
            strOptString2 = strOptString4;
            strOptString3 = strOptString2;
        } else {
            try {
                JSONObject jSONObject = new JSONObject(str);
                strOptString = jSONObject.optString("mode", "write");
                strOptString2 = jSONObject.optString(AHEScrollableLayout.MSG_PROPERTY_data);
                strOptString3 = jSONObject.optString("fileName");
                strOptString4 = jSONObject.optString("share", "false");
                if (strOptString == null || strOptString3 == null || strOptString3.contains(File.separator)) {
                    throw new Exception();
                }
            } catch (Exception unused) {
                WVResult wVResult = new WVResult();
                wVResult.addData("error", "PARAMS_ERROR");
                wVCallBackContext.error(wVResult);
                return;
            }
        }
        String strA = android.taobao.windvane.cache.a.b().a(false);
        if (strA == null) {
            WVResult wVResult2 = new WVResult();
            wVResult2.addData("error", "GET_DIR_FAILED");
            wVCallBackContext.error(wVResult2);
            return;
        }
        if ("true".equalsIgnoreCase(strOptString4)) {
            StringBuilder sbA = m0.b.a(strA);
            sbA.append(File.separator);
            strB = d.b(sbA.toString(), "wvShareFiles");
        } else {
            String host = WVUtils.getHost(this.mWebView.getUrl());
            StringBuilder sbA2 = m0.b.a(strA);
            sbA2.append(File.separator);
            strB = d.b(sbA2.toString(), host);
        }
        File file = new File(strB);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(a0.b(m0.b.a(strB), File.separator, strOptString3));
        if (!file2.exists()) {
            try {
                file2.createNewFile();
            } catch (IOException unused2) {
                WVResult wVResult3 = new WVResult();
                wVResult3.addData("error", "MAKE_FILE_FAILED");
                wVCallBackContext.error(wVResult3);
                return;
            }
        } else if ("write".equalsIgnoreCase(strOptString)) {
            WVResult wVResult4 = new WVResult();
            wVResult4.addData("error", "FILE_EXIST");
            wVCallBackContext.error(wVResult4);
            return;
        }
        try {
            boolean zEqualsIgnoreCase = "append".equalsIgnoreCase(strOptString);
            if (!canWriteFile(file2.length(), strOptString2, zEqualsIgnoreCase)) {
                WVResult wVResult5 = new WVResult();
                wVResult5.addData("error", "FILE_TOO_LARGE");
                wVCallBackContext.error(wVResult5);
            } else {
                FileOutputStream fileOutputStream = new FileOutputStream(file2, zEqualsIgnoreCase);
                fileOutputStream.write(strOptString2.getBytes());
                fileOutputStream.close();
                wVCallBackContext.success();
            }
        } catch (Exception e10) {
            WVResult wVResult6 = new WVResult();
            wVResult6.addData("error", "WRITE_FILE_FAILED");
            wVCallBackContext.error(wVResult6);
            e10.printStackTrace();
        }
    }
}
