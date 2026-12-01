package com.ta.audid.upload;

import android.text.TextUtils;
import com.iap.ac.android.rpc.http.impl.HttpUrlTransport;
import com.ta.audid.Constants;
import com.ta.audid.Variables;
import com.ta.audid.utils.MD5Utils;
import com.ta.audid.utils.UtdidLogger;
import com.ta.utdid2.android.utils.Base64;
import com.taobao.accs.data.Message;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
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
        System.setProperty("http.keepAlive", "true");
    }

    /* JADX WARN: Code duplicated, block: B:150:0x01fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:? A[SYNTHETIC] */
    public static HttpResponse sendRequest(String str, String str2, boolean z) throws Throwable {
        HttpURLConnection httpURLConnection;
        DataOutputStream dataOutputStream;
        Throwable th;
        HttpResponse httpResponse = new HttpResponse();
        if (!TextUtils.isEmpty(str)) {
            try {
                URL url = new URL(str);
                if (!TextUtils.isEmpty(url.getHost()) && (httpURLConnection = (HttpURLConnection) url.openConnection()) != null) {
                    httpURLConnection.setDoInput(true);
                    if (z) {
                        httpURLConnection.setDoOutput(true);
                        try {
                            httpURLConnection.setRequestMethod("POST");
                        } catch (ProtocolException e) {
                            UtdidLogger.e("", e, new Object[0]);
                            return httpResponse;
                        }
                    } else {
                        try {
                            httpURLConnection.setRequestMethod("GET");
                        } catch (ProtocolException e2) {
                            UtdidLogger.e("", e2, new Object[0]);
                        }
                    }
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.setConnectTimeout(10000);
                    httpURLConnection.setReadTimeout(10000);
                    httpURLConnection.setInstanceFollowRedirects(true);
                    httpURLConnection.setRequestProperty(HttpUrlTransport.HEADER_CONTENT_TYPE, HttpUrlTransport.DEFAULT_CONTENT_TYPE);
                    httpURLConnection.setRequestProperty("Charset", "UTF-8");
                    StringBuilder sb = new StringBuilder();
                    httpURLConnection.setRequestProperty("x-audid-appkey", "");
                    String packageName = Variables.getInstance().getContext().getPackageName();
                    if (!TextUtils.isEmpty(packageName)) {
                        try {
                            httpURLConnection.setRequestProperty("x-audid-appname", URLEncoder.encode(packageName, "UTF-8"));
                            sb.append(packageName);
                        } catch (Exception unused) {
                        }
                    }
                    httpURLConnection.setRequestProperty("x-audid-sdk", Constants.SDK_VERSION);
                    sb.append(Constants.SDK_VERSION);
                    String currentTimeMillisString = Variables.getInstance().getCurrentTimeMillisString();
                    httpURLConnection.setRequestProperty("x-audid-timestamp", currentTimeMillisString);
                    UtdidLogger.d("", "timestamp:" + currentTimeMillisString);
                    sb.append(currentTimeMillisString);
                    sb.append(str2);
                    httpURLConnection.setRequestProperty(ProtocolConst.KEY_SIGNATURE, Base64.encodeToString(MD5Utils.getHmacMd5Hex(sb.toString()).getBytes(), 2));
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
                            } catch (Throwable th2) {
                                th = th2;
                                dataOutputStream2 = dataOutputStream;
                                try {
                                    UtdidLogger.d("", th);
                                    httpResponse.rt = System.currentTimeMillis() - jCurrentTimeMillis;
                                    if (dataOutputStream2 != null) {
                                        try {
                                        } catch (IOException e3) {
                                            UtdidLogger.d("", e3);
                                        }
                                    }
                                } finally {
                                    if (dataOutputStream2 != null) {
                                        try {
                                            dataOutputStream2.close();
                                        } catch (IOException e4) {
                                            UtdidLogger.d("", e4);
                                        }
                                    }
                                }
                            }
                        }
                        if (dataOutputStream != null) {
                            try {
                                dataOutputStream.close();
                            } catch (IOException e5) {
                                UtdidLogger.d("", e5);
                            }
                        }
                        try {
                            httpResponse.httpResponseCode = httpURLConnection.getResponseCode();
                            httpResponse.signature = httpURLConnection.getHeaderField(ProtocolConst.KEY_SIGNATURE);
                        } catch (Exception e6) {
                            UtdidLogger.d("", e6);
                        }
                        try {
                            httpResponse.timestamp = Long.parseLong(httpURLConnection.getHeaderField("x-audid-timestamp"));
                            UtdidLogger.d("", "repsonse.timestamp:" + httpResponse.timestamp);
                            long currentTimeMillis = Variables.getInstance().getCurrentTimeMillis();
                            long j = httpResponse.timestamp;
                            if (j > 0 && (j > currentTimeMillis + TIME_SCOPE || j < currentTimeMillis - TIME_SCOPE)) {
                                Variables.getInstance().setSystemTime(httpResponse.timestamp);
                            }
                        } catch (Exception unused2) {
                        }
                        httpResponse.rt = System.currentTimeMillis() - jCurrentTimeMillis;
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            try {
                                DataInputStream dataInputStream3 = new DataInputStream(httpURLConnection.getInputStream());
                                try {
                                    try {
                                        byte[] bArr = new byte[Message.FLAG_RET];
                                        while (true) {
                                            int i = dataInputStream3.read(bArr, 0, Message.FLAG_RET);
                                            if (i != -1) {
                                                byteArrayOutputStream.write(bArr, 0, i);
                                            } else {
                                                try {
                                                    break;
                                                } catch (Exception e7) {
                                                    UtdidLogger.d("", e7);
                                                }
                                            }
                                        }
                                        dataInputStream3.close();
                                    } catch (IOException e8) {
                                        e = e8;
                                        dataInputStream2 = dataInputStream3;
                                        UtdidLogger.d("", e);
                                        try {
                                            dataInputStream3 = new DataInputStream(httpURLConnection.getErrorStream());
                                            try {
                                                byte[] bArr2 = new byte[Message.FLAG_RET];
                                                while (true) {
                                                    int i2 = dataInputStream3.read(bArr2, 0, Message.FLAG_RET);
                                                    if (i2 != -1) {
                                                        byteArrayOutputStream.write(bArr2, 0, i2);
                                                    } else {
                                                        try {
                                                            break;
                                                        } catch (Exception e9) {
                                                            UtdidLogger.d("", e9);
                                                        }
                                                    }
                                                }
                                                dataInputStream3.close();
                                            } catch (Exception e10) {
                                                e = e10;
                                                dataInputStream2 = dataInputStream3;
                                                UtdidLogger.d("", e);
                                                if (dataInputStream2 != null) {
                                                    try {
                                                        dataInputStream2.close();
                                                    } catch (Exception e11) {
                                                        UtdidLogger.d("", e11);
                                                    }
                                                }
                                            }
                                        } catch (Exception e12) {
                                            e = e12;
                                        }
                                    }
                                    if (byteArrayOutputStream.size() > 0) {
                                        httpResponse.data = byteArrayOutputStream.toByteArray();
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    dataInputStream = dataInputStream3;
                                    if (dataInputStream != null) {
                                        throw th;
                                    }
                                    try {
                                        dataInputStream.close();
                                        throw th;
                                    } catch (Exception e13) {
                                        UtdidLogger.d("", e13);
                                        throw th;
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                if (dataInputStream != null) {
                                    throw th;
                                }
                                dataInputStream.close();
                                throw th;
                            }
                        } catch (IOException e14) {
                            e = e14;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
            } catch (MalformedURLException e15) {
                UtdidLogger.e("", e15, new Object[0]);
                return httpResponse;
            } catch (IOException e16) {
                UtdidLogger.e("", e16, new Object[0]);
                return httpResponse;
            } catch (Throwable th6) {
                UtdidLogger.e("", th6, new Object[0]);
                return httpResponse;
            }
        }
        return httpResponse;
    }
}
