package com.aliexpress.adc.utils;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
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
                } catch (Exception e12) {
                    e12.printStackTrace();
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
                StringBuilder sb2 = new StringBuilder(inputStreamOpen.available() + 10);
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStreamOpen));
                try {
                    char[] cArr = new char[4096];
                    while (true) {
                        int i12 = bufferedReader2.read(cArr);
                        if (i12 <= 0) {
                            break;
                        }
                        sb2.append(cArr, 0, i12);
                    }
                    String string = sb2.toString();
                    try {
                        bufferedReader2.close();
                    } catch (IOException e13) {
                        e13.printStackTrace();
                    }
                    try {
                        inputStreamOpen.close();
                    } catch (IOException e14) {
                        e14.printStackTrace();
                    }
                    return string;
                } catch (IOException e15) {
                    e = e15;
                    bufferedReader = bufferedReader2;
                    e.printStackTrace();
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e16) {
                            e16.printStackTrace();
                        }
                    }
                    try {
                        inputStreamOpen.close();
                    } catch (IOException e17) {
                        e17.printStackTrace();
                    }
                    return "";
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e18) {
                            e18.printStackTrace();
                        }
                    }
                    try {
                        inputStreamOpen.close();
                        throw th;
                    } catch (IOException e19) {
                        e19.printStackTrace();
                        throw th;
                    }
                }
            } catch (IOException e22) {
                e = e22;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
