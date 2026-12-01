package com.ta.audid.upload;

import android.text.TextUtils;
import com.iap.ac.android.rpc.http.impl.HttpUrlTransport;
import com.ta.audid.Constants;
import com.ta.audid.Variables;
import com.ta.audid.utils.MD5Utils;
import com.ta.audid.utils.UtdidLogger;
import com.ta.utdid2.android.utils.Base64;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLEncoder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class HttpUtils {
    private static final int MAX_CONNECTION_TIME_OUT = 10000;
    private static final int MAX_READ_CONNECTION_STREAM_TIME_OUT = 10000;
    private static final long TIME_SCOPE = 1800000;

    static {
        System.setProperty("http.keepAlive", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
    }

    /* JADX WARN: Code duplicated, block: B:150:0x01fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:? A[SYNTHETIC] */
    public static HttpResponse sendRequest(String str, String str2, boolean z12) throws Throwable {
        HttpURLConnection httpURLConnection;
        DataOutputStream dataOutputStream;
        Throwable th2;
        HttpResponse httpResponse = new HttpResponse();
        if (!TextUtils.isEmpty(str)) {
            try {
                URL url = new URL(str);
                if (!TextUtils.isEmpty(url.getHost()) && (httpURLConnection = (HttpURLConnection) url.openConnection()) != null) {
                    httpURLConnection.setDoInput(true);
                    if (z12) {
                        httpURLConnection.setDoOutput(true);
                        try {
                            httpURLConnection.setRequestMethod("POST");
                        } catch (ProtocolException e12) {
                            UtdidLogger.e("", e12, new Object[0]);
                            return httpResponse;
                        }
                    } else {
                        try {
                            httpURLConnection.setRequestMethod("GET");
                        } catch (ProtocolException e13) {
                            UtdidLogger.e("", e13, new Object[0]);
                        }
                    }
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.setConnectTimeout(10000);
                    httpURLConnection.setReadTimeout(10000);
                    httpURLConnection.setInstanceFollowRedirects(true);
                    httpURLConnection.setRequestProperty(HttpUrlTransport.HEADER_CONTENT_TYPE, HttpUrlTransport.DEFAULT_CONTENT_TYPE);
                    httpURLConnection.setRequestProperty("Charset", "UTF-8");
                    StringBuilder sb2 = new StringBuilder();
                    httpURLConnection.setRequestProperty("x-audid-appkey", "");
                    String packageName = Variables.getInstance().getContext().getPackageName();
                    if (!TextUtils.isEmpty(packageName)) {
                        try {
                            httpURLConnection.setRequestProperty("x-audid-appname", URLEncoder.encode(packageName, "UTF-8"));
                            sb2.append(packageName);
                        } catch (Exception unused) {
                        }
                    }
                    httpURLConnection.setRequestProperty("x-audid-sdk", Constants.SDK_VERSION);
                    sb2.append(Constants.SDK_VERSION);
                    String currentTimeMillisString = Variables.getInstance().getCurrentTimeMillisString();
                    httpURLConnection.setRequestProperty("x-audid-timestamp", currentTimeMillisString);
                    UtdidLogger.d("", "timestamp:" + currentTimeMillisString);
                    sb2.append(currentTimeMillisString);
                    sb2.append(str2);
                    httpURLConnection.setRequestProperty(ProtocolConst.KEY_SIGNATURE, Base64.encodeToString(MD5Utils.getHmacMd5Hex(sb2.toString()).getBytes(), 2));
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    DataOutputStream dataOutputStream2 = null;
                    DataInputStream dataInputStream = null;
                    DataInputStream dataInputStream2 = null;
                    try {
                        httpURLConnection.connect();
                        if (str2 == null || str2.length() <= 0) {
                            dataOutputStream = null;
                        } else {
                            dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                            try {
                                dataOutputStream.writeBytes(str2);
                                dataOutputStream.flush();
                            } catch (Throwable th3) {
                                th = th3;
                                dataOutputStream2 = dataOutputStream;
                                try {
                                    UtdidLogger.d("", th);
                                    httpResponse.f48867rt = System.currentTimeMillis() - jCurrentTimeMillis;
                                    if (dataOutputStream2 != null) {
                                        try {
                                        } catch (IOException e14) {
                                            UtdidLogger.d("", e14);
                                        }
                                    }
                                } finally {
                                    if (dataOutputStream2 != null) {
                                        try {
                                            dataOutputStream2.close();
                                        } catch (IOException e15) {
                                            UtdidLogger.d("", e15);
                                        }
                                    }
                                }
                            }
                        }
                        if (dataOutputStream != null) {
                            try {
                                dataOutputStream.close();
                            } catch (IOException e16) {
                                UtdidLogger.d("", e16);
                            }
                        }
                        try {
                            httpResponse.httpResponseCode = httpURLConnection.getResponseCode();
                            httpResponse.signature = httpURLConnection.getHeaderField(ProtocolConst.KEY_SIGNATURE);
                        } catch (Exception e17) {
                            UtdidLogger.d("", e17);
                        }
                        try {
                            httpResponse.timestamp = Long.parseLong(httpURLConnection.getHeaderField("x-audid-timestamp"));
                            UtdidLogger.d("", "repsonse.timestamp:" + httpResponse.timestamp);
                            long currentTimeMillis = Variables.getInstance().getCurrentTimeMillis();
                            long j12 = httpResponse.timestamp;
                            if (j12 > 0 && (j12 > currentTimeMillis + TIME_SCOPE || j12 < currentTimeMillis - TIME_SCOPE)) {
                                Variables.getInstance().setSystemTime(httpResponse.timestamp);
                            }
                        } catch (Exception unused2) {
                        }
                        httpResponse.f48867rt = System.currentTimeMillis() - jCurrentTimeMillis;
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            try {
                                DataInputStream dataInputStream3 = new DataInputStream(httpURLConnection.getInputStream());
                                try {
                                    try {
                                        byte[] bArr = new byte[2048];
                                        while (true) {
                                            int i12 = dataInputStream3.read(bArr, 0, 2048);
                                            if (i12 != -1) {
                                                byteArrayOutputStream.write(bArr, 0, i12);
                                            } else {
                                                try {
                                                    break;
                                                } catch (Exception e18) {
                                                    UtdidLogger.d("", e18);
                                                }
                                            }
                                        }
                                        dataInputStream3.close();
                                    } catch (IOException e19) {
                                        e = e19;
                                        dataInputStream2 = dataInputStream3;
                                        UtdidLogger.d("", e);
                                        try {
                                            dataInputStream3 = new DataInputStream(httpURLConnection.getErrorStream());
                                            try {
                                                byte[] bArr2 = new byte[2048];
                                                while (true) {
                                                    int i13 = dataInputStream3.read(bArr2, 0, 2048);
                                                    if (i13 != -1) {
                                                        byteArrayOutputStream.write(bArr2, 0, i13);
                                                    } else {
                                                        try {
                                                            break;
                                                        } catch (Exception e22) {
                                                            UtdidLogger.d("", e22);
                                                        }
                                                    }
                                                }
                                                dataInputStream3.close();
                                            } catch (Exception e23) {
                                                e = e23;
                                                dataInputStream2 = dataInputStream3;
                                                UtdidLogger.d("", e);
                                                if (dataInputStream2 != null) {
                                                    try {
                                                        dataInputStream2.close();
                                                    } catch (Exception e24) {
                                                        UtdidLogger.d("", e24);
                                                    }
                                                }
                                            }
                                        } catch (Exception e25) {
                                            e = e25;
                                        }
                                    }
                                    if (byteArrayOutputStream.size() > 0) {
                                        httpResponse.data = byteArrayOutputStream.toByteArray();
                                    }
                                } catch (Throwable th4) {
                                    th2 = th4;
                                    dataInputStream = dataInputStream3;
                                    if (dataInputStream != null) {
                                        throw th2;
                                    }
                                    try {
                                        dataInputStream.close();
                                        throw th2;
                                    } catch (Exception e26) {
                                        UtdidLogger.d("", e26);
                                        throw th2;
                                    }
                                }
                            } catch (Throwable th5) {
                                th2 = th5;
                                if (dataInputStream != null) {
                                    throw th2;
                                }
                                dataInputStream.close();
                                throw th2;
                            }
                        } catch (IOException e27) {
                            e = e27;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                }
            } catch (MalformedURLException e28) {
                UtdidLogger.e("", e28, new Object[0]);
                return httpResponse;
            } catch (IOException e29) {
                UtdidLogger.e("", e29, new Object[0]);
                return httpResponse;
            } catch (Throwable th7) {
                UtdidLogger.e("", th7, new Object[0]);
                return httpResponse;
            }
        }
        return httpResponse;
    }
}
