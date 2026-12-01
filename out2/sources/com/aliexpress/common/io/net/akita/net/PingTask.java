package com.aliexpress.common.io.net.akita.net;

import anetwork.channel.c;
import anetwork.channel.e;
import anetwork.channel.entity.j;
import anetwork.channel.f;
import anetwork.channel.g;
import anetwork.channel.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.a;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PingTask implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String FROM_PING = "From";
    private static final String LINE_CONNECTOR = "|";
    private static final String PARENTHESE_CLOSE_PING = ")";
    private static final String PARENTHESE_OPEN_PING = "(";
    private static final String PING = "PING";
    private static final String SMALL_FROM_PING = "from";
    private static final String TAG = "PingTask";
    private static final String TIME_PING = "time=";
    private static final String WORD_CONNECTOR = "-";
    private long elapsedTime;
    private String host;
    private String ipToPing;
    private PingFinishCallback pingFinishCallback;
    private int timeOut;
    private int ttlMax;
    private String type;
    private String uri;

    public class NetCallback implements c, f, e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public NetCallback() {
        }

        public void onDataReceived(h hVar, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-424819379")) {
                iSurgeon.surgeon$dispatch("-424819379", new Object[]{this, hVar, obj});
                return;
            }
            l.h(PingTask.TAG, "[onDataReceived] event:" + hVar, new Object[0]);
        }

        public void onFinished(g gVar, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1466458886")) {
                iSurgeon.surgeon$dispatch("-1466458886", new Object[]{this, gVar, obj});
                return;
            }
            l.h(PingTask.TAG, "[onFinished] event:" + gVar, new Object[0]);
        }

        public boolean onResponseCode(int i, Map<String, List<String>> map, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "513429708")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("513429708", new Object[]{this, Integer.valueOf(i), map, obj})).booleanValue();
            }
            l.h(PingTask.TAG, "[onResponseCode] code:" + i + " header" + map, new Object[0]);
            return false;
        }
    }

    public PingTask(int i, int i2, String str, String str2, String str3, PingFinishCallback pingFinishCallback) {
        this.timeOut = i;
        this.ttlMax = i2;
        this.host = str;
        this.uri = str2;
        this.type = str3;
        this.pingFinishCallback = pingFinishCallback;
    }

    private String launchPing(String str, int i) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1449529321")) {
            return (String) iSurgeon.surgeon$dispatch("-1449529321", new Object[]{this, str, Integer.valueOf(i)});
        }
        String str2 = String.format(i > 0 ? "ping -w %d -c 1 -t %d " : "ping -w %d -c 1 ", Integer.valueOf(this.timeOut), Integer.valueOf(i));
        long jNanoTime = System.nanoTime();
        Process processExec = Runtime.getRuntime().exec(str2 + str);
        InputStreamReader inputStreamReader = new InputStreamReader(processExec.getInputStream());
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
        String strA = InitSecurityBridge.BLANK_STRING;
        while (true) {
            String line = bufferedReader.readLine();
            if (line != null) {
                strA = a.a(strA, line, "\n");
            } else {
                try {
                    try {
                        break;
                    } catch (IllegalThreadStateException unused) {
                        processExec.destroy();
                    }
                } catch (Exception e) {
                    l.b(TAG, "destroy error", e, new Object[0]);
                }
            }
        }
        processExec.exitValue();
        this.elapsedTime = (System.nanoTime() - jNanoTime) / 1000000;
        if (i == 0) {
            this.ipToPing = parseIpToPingFromPing(strA);
            l.h(TAG, "modify ipToPing " + this.ipToPing, new Object[0]);
        }
        try {
            bufferedReader.close();
            inputStreamReader.close();
        } catch (Exception e2) {
            l.d(InitSecurityBridge.BLANK_STRING, e2, new Object[0]);
        }
        return strA;
    }

    private String parseIpFromPing(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1727281367")) {
            return (String) iSurgeon.surgeon$dispatch("1727281367", new Object[]{this, str});
        }
        if (!str.contains(FROM_PING) && !str.contains(SMALL_FROM_PING)) {
            return InitSecurityBridge.BLANK_STRING;
        }
        int iIndexOf = str.indexOf(FROM_PING);
        if (iIndexOf == -1) {
            iIndexOf = str.indexOf(SMALL_FROM_PING);
        }
        String strSubstring = str.substring(iIndexOf + 5);
        if (strSubstring.contains(PARENTHESE_OPEN_PING)) {
            return strSubstring.substring(strSubstring.indexOf(PARENTHESE_OPEN_PING) + 1, strSubstring.indexOf(PARENTHESE_CLOSE_PING));
        }
        String strSubstring2 = strSubstring.substring(0, strSubstring.indexOf("\n"));
        return strSubstring2.substring(0, strSubstring2.contains(":") ? strSubstring2.indexOf(":") : strSubstring2.indexOf(" "));
    }

    private String parseIpToPingFromPing(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1328916804")) {
            return (String) iSurgeon.surgeon$dispatch("1328916804", new Object[]{this, str});
        }
        return str.contains(PING) ? str.substring(str.indexOf(PARENTHESE_OPEN_PING) + 1, str.indexOf(PARENTHESE_CLOSE_PING)) : InitSecurityBridge.BLANK_STRING;
    }

    private String parseTimeFromPing(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1651168061")) {
            return (String) iSurgeon.surgeon$dispatch("1651168061", new Object[]{this, str});
        }
        if (!str.contains(TIME_PING)) {
            return InitSecurityBridge.BLANK_STRING;
        }
        String strSubstring = str.substring(str.indexOf(TIME_PING) + 5);
        return strSubstring.substring(0, strSubstring.indexOf(" "));
    }

    public String getUri() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2144720321") ? (String) iSurgeon.surgeon$dispatch("2144720321", new Object[]{this}) : this.uri;
    }

    @Override // java.lang.Runnable
    public void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1327445450")) {
            iSurgeon.surgeon$dispatch("1327445450", new Object[]{this});
            return;
        }
        try {
            l.h(TAG, "run ", new Object[0]);
            ArrayList<TracerouteItem> arrayList = new ArrayList();
            int i = 0;
            while (i <= this.ttlMax) {
                String strLaunchPing = launchPing(i == 0 ? this.host : this.ipToPing, i);
                String ipFromPing = parseIpFromPing(strLaunchPing);
                String timeFromPing = parseTimeFromPing(strLaunchPing);
                if (x.c(timeFromPing)) {
                    timeFromPing = InitSecurityBridge.BLANK_STRING + this.elapsedTime;
                }
                TracerouteItem tracerouteItem = new TracerouteItem(ipFromPing, timeFromPing, i);
                arrayList.add(tracerouteItem);
                String str = tracerouteItem.f2ip;
                if (str != null && str.equals(this.ipToPing) && i > 0) {
                    break;
                } else {
                    i++;
                }
            }
            StringBuilder sb = new StringBuilder(this.host);
            for (TracerouteItem tracerouteItem2 : arrayList) {
                sb.append(LINE_CONNECTOR);
                sb.append(tracerouteItem2.f2ip + WORD_CONNECTOR + tracerouteItem2.time);
            }
            this.pingFinishCallback.callback(sb.toString());
        } catch (Exception e) {
            l.d(TAG, e, new Object[0]);
        }
    }

    public void sendNetworkRequest() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1512229908")) {
            iSurgeon.surgeon$dispatch("-1512229908", new Object[]{this});
            return;
        }
        try {
            y3.a aVar = new y3.a(com.aidc.immortal.a.a, 1);
            String str = "https://" + this.host + "/" + this.uri;
            l.h(TAG, "sendNetworkRequest " + str, new Object[0]);
            aVar.a(new j(str), com.aidc.immortal.a.a, new NetCallback());
        } catch (Exception unused) {
        }
    }

    public void setUri(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-814598699")) {
            iSurgeon.surgeon$dispatch("-814598699", new Object[]{this, str});
        } else {
            this.uri = str;
        }
    }
}
