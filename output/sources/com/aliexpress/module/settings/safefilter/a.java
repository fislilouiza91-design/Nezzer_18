package com.aliexpress.module.settings.safefilter;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String a(String str, List<InputFormatRule> list) {
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1391458582")) {
            return (String) iSurgeon.surgeon$dispatch("-1391458582", new Object[]{str, list});
        }
        if (str != null && list != null) {
            for (InputFormatRule inputFormatRule : list) {
                if (inputFormatRule != null && (str2 = inputFormatRule.reg) != null && !str2.isEmpty()) {
                    try {
                        Matcher matcher = Pattern.compile(inputFormatRule.reg).matcher(str);
                        String str3 = inputFormatRule.result;
                        if (str3 == null) {
                            str3 = "";
                        }
                        str = inputFormatRule.isGlobal() ? matcher.replaceAll(str3) : matcher.replaceFirst(str3);
                    } catch (Throwable th2) {
                        u.b("InputRuleEngine", "applyFormatRules, rule failed, skip it, reg: " + inputFormatRule.reg + ", error: " + th2);
                    }
                }
            }
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bb  */
    public static InputValidationRule b(String str, List<InputValidationRule> list) {
        boolean z12;
        String str2;
        boolean z13;
        byte b12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-115934282")) {
            return (InputValidationRule) iSurgeon.surgeon$dispatch("-115934282", new Object[]{str, list});
        }
        if (list != null && !list.isEmpty()) {
            Iterator<InputValidationRule> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z12 = true;
                    break;
                }
                InputValidationRule next = it.next();
                if (next != null && "required".equals(next.type)) {
                    z12 = false;
                    break;
                }
            }
            String strTrim = str == null ? "" : str.trim();
            if (z12 && strTrim.isEmpty()) {
                return null;
            }
            for (InputValidationRule inputValidationRule : list) {
                if (inputValidationRule != null && (str2 = inputValidationRule.type) != null) {
                    try {
                        int iHashCode = str2.hashCode();
                        if (iHashCode != -1106363674) {
                            if (iHashCode != -934799095) {
                                if (iHashCode == -393139297 && str2.equals("required")) {
                                    b12 = 0;
                                } else {
                                    b12 = -1;
                                }
                            } else if (str2.equals("regexp")) {
                                b12 = 1;
                            } else {
                                b12 = -1;
                            }
                        } else if (str2.equals("length")) {
                            b12 = 2;
                        } else {
                            b12 = -1;
                        }
                        if (b12 == 0) {
                            z13 = !strTrim.isEmpty();
                        } else if (b12 == 1) {
                            String str3 = inputValidationRule.pattern;
                            if (str3 == null || str3.isEmpty() || Pattern.matches(inputValidationRule.pattern, strTrim)) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                        } else if (b12 == 2 && (strTrim.length() < inputValidationRule.minLength || strTrim.length() > inputValidationRule.maxLength)) {
                            z13 = false;
                        } else {
                            z13 = true;
                        }
                    } catch (Throwable th2) {
                        u.b("InputRuleEngine", "validate, rule check failed, skip it, type: " + inputValidationRule.type + ", errorCode: " + inputValidationRule.errorCode + ", error: " + th2);
                    }
                    if (!z13) {
                        return inputValidationRule;
                    }
                }
            }
        }
        return null;
    }
}
