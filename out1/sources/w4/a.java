package w4;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import o4.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static Object a(int i10, Object[] objArr) {
        double dDoubleValue;
        long jLongValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1148356133")) {
            return iSurgeon.surgeon$dispatch("-1148356133", new Object[]{objArr, Integer.valueOf(i10)});
        }
        try {
            if (objArr != null) {
                try {
                    if (objArr.length != 0) {
                        int length = objArr.length;
                        boolean z10 = false;
                        long j10 = 0;
                        double d10 = 0.0d;
                        for (int i11 = 0; i11 < length; i11++) {
                            Object obj = objArr[i11];
                            if (obj instanceof String) {
                                String str = (String) obj;
                                if (!z10 && !o.b(str)) {
                                    jLongValue = o.g(str);
                                    dDoubleValue = 0.0d;
                                }
                                dDoubleValue = o.e(str);
                                jLongValue = 0;
                                z10 = true;
                            } else {
                                if (!z10 && !o.c(obj)) {
                                    jLongValue = ((obj instanceof Integer) || (obj instanceof Long)) ? ((Number) obj).longValue() : 0L;
                                    dDoubleValue = 0.0d;
                                }
                                dDoubleValue = ((Number) obj).doubleValue();
                                jLongValue = 0;
                                z10 = true;
                            }
                            if (z10) {
                                if (j10 != 0) {
                                    d10 = j10;
                                    j10 = 0;
                                }
                                if (i11 == 0) {
                                    d10 = dDoubleValue;
                                } else if (i10 == 1) {
                                    d10 += dDoubleValue;
                                } else if (i10 == 2) {
                                    d10 -= dDoubleValue;
                                } else if (i10 == 3) {
                                    d10 *= dDoubleValue;
                                } else if (i10 == 4) {
                                    if (dDoubleValue == 0.0d) {
                                        return 0L;
                                    }
                                    d10 /= dDoubleValue;
                                } else if (i10 == 5) {
                                    if (dDoubleValue == 0.0d) {
                                        return 0L;
                                    }
                                    d10 %= dDoubleValue;
                                }
                            } else if (i11 == 0) {
                                j10 = jLongValue;
                            } else if (i10 == 1) {
                                j10 += jLongValue;
                            } else if (i10 == 2) {
                                j10 -= jLongValue;
                            } else if (i10 == 3) {
                                j10 *= jLongValue;
                            } else if (i10 == 4) {
                                if (jLongValue == 0) {
                                    return 0L;
                                }
                                j10 /= jLongValue;
                            } else if (i10 == 5) {
                                if (jLongValue == 0) {
                                    return 0L;
                                }
                                j10 %= jLongValue;
                            }
                            if (z10 && (d10 == Double.POSITIVE_INFINITY || d10 == Double.NEGATIVE_INFINITY || Double.NaN == d10)) {
                                return Double.valueOf(0.0d);
                            }
                        }
                        return z10 ? Double.valueOf(d10) : Long.valueOf(j10);
                    }
                } catch (Throwable unused) {
                    return 0L;
                }
            }
            return 0L;
        } catch (Throwable unused2) {
        }
    }
}
