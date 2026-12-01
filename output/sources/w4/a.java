package w4;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import o4.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static Object a(int i12, Object[] objArr) {
        double dDoubleValue;
        long jLongValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1148356133")) {
            return iSurgeon.surgeon$dispatch("-1148356133", new Object[]{objArr, Integer.valueOf(i12)});
        }
        try {
            if (objArr != null) {
                try {
                    if (objArr.length != 0) {
                        int length = objArr.length;
                        boolean z12 = false;
                        long j12 = 0;
                        double d12 = 0.0d;
                        for (int i13 = 0; i13 < length; i13++) {
                            Object obj = objArr[i13];
                            if (obj instanceof String) {
                                String str = (String) obj;
                                if (!z12 && !o.b(str)) {
                                    jLongValue = o.g(str);
                                    dDoubleValue = 0.0d;
                                }
                                dDoubleValue = o.e(str);
                                jLongValue = 0;
                                z12 = true;
                            } else {
                                if (!z12 && !o.c(obj)) {
                                    jLongValue = ((obj instanceof Integer) || (obj instanceof Long)) ? ((Number) obj).longValue() : 0L;
                                    dDoubleValue = 0.0d;
                                }
                                dDoubleValue = ((Number) obj).doubleValue();
                                jLongValue = 0;
                                z12 = true;
                            }
                            if (z12) {
                                if (j12 != 0) {
                                    d12 = j12;
                                    j12 = 0;
                                }
                                if (i13 == 0) {
                                    d12 = dDoubleValue;
                                } else if (i12 == 1) {
                                    d12 += dDoubleValue;
                                } else if (i12 == 2) {
                                    d12 -= dDoubleValue;
                                } else if (i12 == 3) {
                                    d12 *= dDoubleValue;
                                } else if (i12 == 4) {
                                    if (dDoubleValue == 0.0d) {
                                        return 0L;
                                    }
                                    d12 /= dDoubleValue;
                                } else if (i12 == 5) {
                                    if (dDoubleValue == 0.0d) {
                                        return 0L;
                                    }
                                    d12 %= dDoubleValue;
                                }
                            } else if (i13 == 0) {
                                j12 = jLongValue;
                            } else if (i12 == 1) {
                                j12 += jLongValue;
                            } else if (i12 == 2) {
                                j12 -= jLongValue;
                            } else if (i12 == 3) {
                                j12 *= jLongValue;
                            } else if (i12 == 4) {
                                if (jLongValue == 0) {
                                    return 0L;
                                }
                                j12 /= jLongValue;
                            } else if (i12 == 5) {
                                if (jLongValue == 0) {
                                    return 0L;
                                }
                                j12 %= jLongValue;
                            }
                            if (z12 && (d12 == Double.POSITIVE_INFINITY || d12 == Double.NEGATIVE_INFINITY || Double.NaN == d12)) {
                                return Double.valueOf(0.0d);
                            }
                        }
                        return z12 ? Double.valueOf(d12) : Long.valueOf(j12);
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
