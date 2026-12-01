package com.aliexpress.adc.utils;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String a(String str) throws Throwable {
        InputStream inputStreamOpen;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1524159967")) {
            return (String) iSurgeon.surgeon$dispatch("1524159967", new Object[]{str});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        BufferedReader bufferedReader = null;
        if (InstrumentAPI.support(iSurgeon2, "-53918652")) {
            inputStreamOpen = (InputStream) iSurgeon2.surgeon$dispatch("-53918652", new Object[]{str});
        } else {
            Context contextB = ir.c.b();
            if (TextUtils.isEmpty(str)) {
                inputStreamOpen = null;
            } else {
                try {
                    inputStreamOpen = contextB.getAssets().open(str);
                } catch (Exception e) {
                    e.printStackTrace();
                    inputStreamOpen = null;
                }
            }
        }
        if (inputStreamOpen == null) {
            return null;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-923859884")) {
            return (String) iSurgeon3.surgeon$dispatch("-923859884", new Object[]{inputStreamOpen});
        }
        try {
            try {
                StringBuilder sb = new StringBuilder(inputStreamOpen.available() + 10);
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStreamOpen));
                try {
                    char[] cArr = new char[4096];
                    while (true) {
                        int i = bufferedReader2.read(cArr);
                        if (i <= 0) {
                            break;
                        }
                        sb.append(cArr, 0, i);
                    }
                    String string = sb.toString();
                    try {
                        bufferedReader2.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    try {
                        inputStreamOpen.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                    return string;
                } catch (IOException e4) {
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
                    try {
                        inputStreamOpen.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                    return InitSecurityBridge.BLANK_STRING;
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e7) {
                            e7.printStackTrace();
                        }
                    }
                    try {
                        inputStreamOpen.close();
                        throw th;
                    } catch (IOException e8) {
                        e8.printStackTrace();
                        throw th;
                    }
                }
            } catch (IOException e9) {
                e = e9;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
