package com.taobao.monitor.adapter.network;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.taobao.monitor.adapter.common.TBAPMConstants;
import com.taobao.monitor.common.ThreadUtils;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.network.INetworkSender;
import com.taobao.monitor.procedure.Header;
import com.taobao.orange.OConstant;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RealtimeTmqUploadSender implements INetworkSender {
    private static final String TAG = "RealtimeTmqUploadSender";
    private static final String[] PREPARE_HOST = {"http://pre-tmq2.alibaba-inc.com/api/tmqsdk/apm/uploadRealTime"};
    private static final String[] ONLINE_HOST = {"http://tmq-service.taobao.org/api/tmqsdk/apm/uploadRealTime"};

    private static void doPostRequest(final String str, final String str2) {
        ThreadUtils.start(new Runnable() { // from class: com.taobao.monitor.adapter.network.RealtimeTmqUploadSender.1
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                HttpURLConnection httpURLConnection;
                OutputStream outputStream;
                BufferedReader bufferedReader = null;
                try {
                    try {
                        httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                        try {
                            httpURLConnection.setRequestMethod("POST");
                            httpURLConnection.setConnectTimeout(5000);
                            httpURLConnection.setReadTimeout(5000);
                            httpURLConnection.setRequestProperty("Content-Type", "application/json; utf-8");
                            try {
                                outputStream = httpURLConnection.getOutputStream();
                                try {
                                    byte[] bytes = str2.getBytes(OConstant.UTF_8);
                                    outputStream.write(bytes, 0, bytes.length);
                                    outputStream.close();
                                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                                    try {
                                        StringBuilder sb = new StringBuilder();
                                        while (true) {
                                            String line = bufferedReader2.readLine();
                                            if (line == null) {
                                                break;
                                            } else {
                                                sb.append(line);
                                            }
                                        }
                                        DataLoggerUtils.log(RealtimeTmqUploadSender.TAG, sb.toString());
                                        try {
                                            bufferedReader2.close();
                                        } catch (IOException e) {
                                            e.printStackTrace();
                                        }
                                    } catch (MalformedURLException e2) {
                                        e = e2;
                                        bufferedReader = bufferedReader2;
                                        e.printStackTrace();
                                        if (bufferedReader != null) {
                                            try {
                                                bufferedReader.close();
                                            } catch (IOException e3) {
                                                e3.printStackTrace();
                                            }
                                        }
                                        if (httpURLConnection == null) {
                                            return;
                                        }
                                    } catch (ProtocolException e4) {
                                        e = e4;
                                        bufferedReader = bufferedReader2;
                                        e.printStackTrace();
                                        if (bufferedReader != null) {
                                            try {
                                                bufferedReader.close();
                                            } catch (IOException e5) {
                                                e5.printStackTrace();
                                            }
                                        }
                                        if (httpURLConnection == null) {
                                            return;
                                        }
                                    } catch (IOException e6) {
                                        e = e6;
                                        bufferedReader = bufferedReader2;
                                        e.printStackTrace();
                                        if (bufferedReader != null) {
                                            try {
                                                bufferedReader.close();
                                            } catch (IOException e7) {
                                                e7.printStackTrace();
                                            }
                                        }
                                        if (httpURLConnection == null) {
                                            return;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        bufferedReader = bufferedReader2;
                                        if (bufferedReader != null) {
                                            try {
                                                bufferedReader.close();
                                            } catch (IOException e8) {
                                                e8.printStackTrace();
                                            }
                                        }
                                        if (httpURLConnection == null) {
                                            throw th;
                                        }
                                        httpURLConnection.disconnect();
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (outputStream != null) {
                                        outputStream.close();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                outputStream = null;
                            }
                        } catch (MalformedURLException e9) {
                            e = e9;
                        } catch (ProtocolException e10) {
                            e = e10;
                        } catch (IOException e11) {
                            e = e11;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (MalformedURLException e12) {
                    e = e12;
                    httpURLConnection = null;
                } catch (ProtocolException e13) {
                    e = e13;
                    httpURLConnection = null;
                } catch (IOException e14) {
                    e = e14;
                    httpURLConnection = null;
                } catch (Throwable th5) {
                    th = th5;
                    httpURLConnection = null;
                }
                httpURLConnection.disconnect();
            }
        });
    }

    private void sendRealtimeData(String str, String str2) {
        String[] strArr = TBAPMConstants.envIndex == 1 ? PREPARE_HOST : ONLINE_HOST;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("simpleTopic", toSimpleTopic(str));
        jSONObject.put("utdid", Header.utdid);
        jSONObject.put("traceId", TBAPMConstants.sRealtimeTraceId);
        jSONObject.put("traceIdSource", TBAPMConstants.sRealtimeTraceIdSource);
        jSONObject.put("apmData", str2);
        for (String str3 : strArr) {
            DataLoggerUtils.log(TAG, "requestUrl", str3, "simpleTopic", toSimpleTopic(str));
            doPostRequest(str3, jSONObject.toJSONString());
        }
    }

    private String toSimpleTopic(String str) {
        String[] strArrSplit = str.split("/");
        return strArrSplit[strArrSplit.length - 1];
    }

    @Override // com.taobao.monitor.network.INetworkSender
    public void send(String str, String str2, boolean z) {
        try {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(TBAPMConstants.sRealtimeTraceId)) {
                return;
            }
            sendRealtimeData(str, str2);
        } catch (Throwable th) {
            DataLoggerUtils.log(TAG, th);
        }
    }
}
