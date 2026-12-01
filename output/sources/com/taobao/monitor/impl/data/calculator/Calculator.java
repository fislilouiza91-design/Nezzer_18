package com.taobao.monitor.impl.data.calculator;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Calculator {
    private static Map<String, ICalculatorListener> sListener = new ConcurrentHashMap();

    public interface ICalculatorListener {
        void onCalculator(String str, String str2, CalculateResult calculateResult);
    }

    public static void addCalculatorListener(String str, ICalculatorListener iCalculatorListener) {
        if (str != null) {
            sListener.put(str, iCalculatorListener);
        }
    }

    public static ICalculatorListener getCalculatorListener(String str) {
        if (str != null) {
            return sListener.get(str);
        }
        return null;
    }

    public static void removeCalculatorListener(String str) {
        if (str != null) {
            sListener.remove(str);
        }
    }
}
