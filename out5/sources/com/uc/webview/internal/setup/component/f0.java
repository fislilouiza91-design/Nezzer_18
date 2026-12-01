package com.uc.webview.internal.setup.component;

import com.uc.webview.base.cyclone.BSError;
import com.uc.webview.base.cyclone.Z7Error;
import com.uc.webview.export.WebViewClient;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class f0 {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:125:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d9  */
    public static String a(int i) {
        String strA;
        if (i == -10000) {
            strA = "IDLE";
        } else if (i == -9999) {
            strA = "Disable";
        } else if (i == -251) {
            strA = "File Ver 和 Url Ver 不匹配";
        } else if (i != -250) {
            strA = "找到";
            switch (i) {
                case -455:
                    strA = "更新回调";
                    break;
                case -454:
                    break;
                case -453:
                    strA = "获取";
                    break;
                case -452:
                    strA = "查找";
                    break;
                case -451:
                    strA = "更新超时";
                    break;
                case -450:
                    strA = "更新";
                    break;
                default:
                    switch (i) {
                        case -408:
                            strA = "URL 无效";
                            break;
                        case -407:
                            strA = "URL 为空";
                            break;
                        case -406:
                            strA = "下载失败";
                            break;
                        case -405:
                            strA = "Pars 下载器错误";
                            break;
                        case -404:
                            strA = "Pars 下载错误";
                            break;
                        case -403:
                            strA = "Pars 类未找到";
                            break;
                        case -402:
                            strA = "IParsObserver 未找到";
                            break;
                        case -401:
                            strA = "找到资源但文件不存在";
                            break;
                        default:
                            switch (i) {
                                case -303:
                                    strA = "终止(超时)";
                                    break;
                                case -302:
                                    strA = "完成(本地都有)";
                                    break;
                                case -301:
                                    strA = "完成";
                                    break;
                                case -300:
                                    strA = "进入下载流程";
                                    break;
                                default:
                                    switch (i) {
                                        case -280:
                                            strA = "有修改";
                                            break;
                                        case -279:
                                            break;
                                        case -278:
                                            strA = "BaseCache 被修改";
                                            break;
                                        case -277:
                                            strA = "BaseCache 被删除";
                                            break;
                                        default:
                                            switch (i) {
                                                case -272:
                                                    strA = "Patch 失败(兼容性检查失败)";
                                                    break;
                                                case -271:
                                                    strA = "Patch 失败(旧文件不匹配)";
                                                    break;
                                                case -270:
                                                    strA = "Patch 失败(新文件 MD5 错误)";
                                                    break;
                                                case -269:
                                                    strA = "更新任务未就绪";
                                                    break;
                                                default:
                                                    if (i == -122) {
                                                        strA = "完成(没找到包)";
                                                        break;
                                                    } else if (i == -121) {
                                                        strA = "完成";
                                                        break;
                                                    } else if (i == -101) {
                                                        strA = "开始";
                                                        break;
                                                    } else if (i == -100) {
                                                        strA = "触发";
                                                        break;
                                                    } else if (i == -1) {
                                                        strA = "加载默认库成功";
                                                        break;
                                                    } else if (i == 0) {
                                                        strA = "加载组件库成功";
                                                        break;
                                                    } else {
                                                        switch (i) {
                                                            case -266:
                                                                strA = "不是插件包";
                                                                break;
                                                            case -265:
                                                                strA = "小核不存在";
                                                                break;
                                                            case -264:
                                                                strA = "Base not found";
                                                                break;
                                                            case -263:
                                                                strA = "Patch not found";
                                                                break;
                                                            case -262:
                                                                strA = "在黑名单";
                                                                break;
                                                            case -261:
                                                                strA = "New SEQ 不匹配0";
                                                                break;
                                                            case -260:
                                                                strA = "Old SEQ 不匹配0";
                                                                break;
                                                            case -259:
                                                                strA = "New SEQ 不匹配1";
                                                                break;
                                                            case -258:
                                                                strA = "Old SEQ 不匹配1";
                                                                break;
                                                            case -257:
                                                                strA = "New SEQ 不匹配2";
                                                                break;
                                                            case -256:
                                                                strA = "Old SEQ 不匹配2";
                                                                break;
                                                            default:
                                                                if (i == -103) {
                                                                    strA = "等待 URL";
                                                                    break;
                                                                } else {
                                                                    switch (i) {
                                                                        case -153:
                                                                            strA = "启动获取任务异常";
                                                                            break;
                                                                        case -152:
                                                                            strA = "启动更新任务异常";
                                                                            break;
                                                                        case -151:
                                                                            strA = "启动下载任务异常";
                                                                            break;
                                                                        case -150:
                                                                            strA = "启动任务异常";
                                                                            break;
                                                                        case -149:
                                                                            strA = "因下载失败导致 Patch 失败";
                                                                            break;
                                                                        case -148:
                                                                            strA = "超时(未找到必备文件)";
                                                                            break;
                                                                        case -147:
                                                                            strA = "只找到 Patch";
                                                                            break;
                                                                        case BSError.BSDIFF_PATCH_UNZIP_FAILED /* -146 */:
                                                                            strA = "生成 BaseCache 失败";
                                                                            break;
                                                                        case BSError.BSDIFF_PATCH_FILE_DEC_FAILED /* -145 */:
                                                                            strA = "生成 BaseCache 成功";
                                                                            break;
                                                                        case BSError.BSDIFF_PATCH_WORKDIR_NOT_PROVIDED /* -144 */:
                                                                            strA = "Patch 失败";
                                                                            break;
                                                                        case BSError.BSDIFF_PATCH_FILE_INVALID_CHECKSUM /* -143 */:
                                                                            strA = "Patch 成功";
                                                                            break;
                                                                        case BSError.BSDIFF_PATCH_FILE_NOT_EXISTS /* -142 */:
                                                                            strA = "兼容性检查";
                                                                            break;
                                                                        case BSError.BSDIFF_PATCH_OPEN_DIR_FAILED /* -141 */:
                                                                            strA = "开始 Patch";
                                                                            break;
                                                                        case BSError.BSDIFF_PATCH_DATA_INVALID_CTRLC /* -140 */:
                                                                            strA = "完成(已升级)";
                                                                            break;
                                                                        case BSError.BSDIFF_PATCH_DATA_INVALID_CTRLB /* -139 */:
                                                                            strA = "都下载了";
                                                                            break;
                                                                        case BSError.BSDIFF_PATCH_DATA_INVALID_CTRLA /* -138 */:
                                                                            strA = "都找到了";
                                                                            break;
                                                                        case BSError.BSDIFF_PATCH_FILE_INVALID_DIFF_SIZE /* -137 */:
                                                                            strA = "查询";
                                                                            break;
                                                                        case BSError.BSDIFF_PATCH_FILE_LZMA_DECODE_FAILED /* -136 */:
                                                                            strA = "本地都有";
                                                                            break;
                                                                        default:
                                                                            switch (i) {
                                                                                case BSError.BSDIFF_PATCH_FILE_INVALID_FMT /* -134 */:
                                                                                    strA = "重新下载失败";
                                                                                    break;
                                                                                case BSError.BSDIFF_PATCH_FILE_INVALID_VER /* -133 */:
                                                                                    strA = "更新 Base（CD）";
                                                                                    break;
                                                                                case BSError.BSDIFF_PATCH_FILE_INVALID_MAGIC /* -132 */:
                                                                                    strA = "重新下载成功";
                                                                                    break;
                                                                                case BSError.BSDIFF_PATCH_FILE_LOAD_FAILED /* -131 */:
                                                                                    strA = "重新下载";
                                                                                    break;
                                                                                case BSError.BSDIFF_PATCH_FILE_INVALID /* -130 */:
                                                                                    strA = "升级";
                                                                                    break;
                                                                                case BSError.BSDIFF_PATCH_FAILED /* -129 */:
                                                                                    strA = "2 次下载成功";
                                                                                    break;
                                                                                case -128:
                                                                                    strA = "2 次下载";
                                                                                    break;
                                                                                case -127:
                                                                                    strA = "已下载(BaseCache)";
                                                                                    break;
                                                                                case -126:
                                                                                    strA = "已下载";
                                                                                    break;
                                                                                case BSError.BSDIFF_NEW_FILE_SIZE_MISMATC /* -125 */:
                                                                                    strA = "完成(本地有无需下载)";
                                                                                    break;
                                                                                case BSError.BSDIFF_NEW_FILE_INVALID_SIZE /* -124 */:
                                                                                    strA = "完成(下载成功本地有无需解压)";
                                                                                    break;
                                                                                default:
                                                                                    switch (i) {
                                                                                        case -119:
                                                                                            strA = "下载超时";
                                                                                            break;
                                                                                        case -118:
                                                                                            strA = "校验成功";
                                                                                            break;
                                                                                        case -117:
                                                                                            strA = "校验开始";
                                                                                            break;
                                                                                        case BSError.BSDIFF_OLD_FILE_DEC_FAILED /* -116 */:
                                                                                            strA = "解压异常";
                                                                                            break;
                                                                                        case BSError.BSDIFF_OLD_FILE_MD5_MISMATCH /* -115 */:
                                                                                            strA = "解压失败";
                                                                                            break;
                                                                                        case BSError.BSDIFF_OLD_FILE_SIZE_MISMATCB /* -114 */:
                                                                                            strA = "不执行解压(已存在)";
                                                                                            break;
                                                                                        case BSError.BSDIFF_OLD_FILE_SIZE_MISMATCA /* -113 */:
                                                                                            strA = "解压成功";
                                                                                            break;
                                                                                        case BSError.BSDIFF_OLD_FILE_LOAD_FAILEDB /* -112 */:
                                                                                            strA = "解压开始";
                                                                                            break;
                                                                                        case BSError.BSDIFF_OLD_FILE_LOAD_FAILEDA /* -111 */:
                                                                                            strA = "下载失败";
                                                                                            break;
                                                                                        case BSError.BSDIFF_OLD_FILE_INVALID /* -110 */:
                                                                                            strA = "下载失败(没有下载器)";
                                                                                            break;
                                                                                        case BSError.BSDIFF_OOM /* -109 */:
                                                                                            strA = "下载成功";
                                                                                            break;
                                                                                        case -108:
                                                                                            strA = "下载";
                                                                                            break;
                                                                                        case -107:
                                                                                            strA = "被 App 禁用";
                                                                                            break;
                                                                                        case -106:
                                                                                            strA = "URL 已更改";
                                                                                            break;
                                                                                        case -105:
                                                                                            strA = "收到 URL";
                                                                                            break;
                                                                                        default:
                                                                                            switch (i) {
                                                                                                case -28:
                                                                                                    strA = "文件不存在(删除也失败)";
                                                                                                    break;
                                                                                                case -27:
                                                                                                    strA = "32 位使用 64 位(删除也失败)";
                                                                                                    break;
                                                                                                case -26:
                                                                                                    strA = "64 位使用 32 位(删除也失败)";
                                                                                                    break;
                                                                                                default:
                                                                                                    switch (i) {
                                                                                                        case -23:
                                                                                                            strA = "文件不存在";
                                                                                                            break;
                                                                                                        case -22:
                                                                                                            strA = "32 位使用 64 位";
                                                                                                            break;
                                                                                                        case -21:
                                                                                                            strA = "64 位使用 32 位";
                                                                                                            break;
                                                                                                        default:
                                                                                                            switch (i) {
                                                                                                                case Z7Error.SZ_ERROR_ARCHIVE /* -16 */:
                                                                                                                    strA = "dlopen 失败(删除也失败)";
                                                                                                                    break;
                                                                                                                case WebViewClient.ERROR_TOO_MANY_REQUESTS /* -15 */:
                                                                                                                    strA = "不支持";
                                                                                                                    break;
                                                                                                                case -14:
                                                                                                                    strA = "连续发生崩溃";
                                                                                                                    break;
                                                                                                                case -13:
                                                                                                                    strA = "dlopen 失败";
                                                                                                                    break;
                                                                                                                case -12:
                                                                                                                    strA = "库无效(关键函数不存在)";
                                                                                                                    break;
                                                                                                                case -11:
                                                                                                                    strA = "加载默认库失败";
                                                                                                                    break;
                                                                                                                case -10:
                                                                                                                    strA = "未知错误";
                                                                                                                    break;
                                                                                                                case -9:
                                                                                                                    strA = "OK";
                                                                                                                    break;
                                                                                                                case -8:
                                                                                                                    strA = "停止更新";
                                                                                                                    break;
                                                                                                                case -7:
                                                                                                                    strA = "停止更新任务";
                                                                                                                    break;
                                                                                                                case -6:
                                                                                                                    strA = "无效参数";
                                                                                                                    break;
                                                                                                                case -5:
                                                                                                                    strA = "发生错误";
                                                                                                                    break;
                                                                                                                default:
                                                                                                                    switch (i) {
                                                                                                                        case -201:
                                                                                                                            strA = "关键文件不存在";
                                                                                                                            break;
                                                                                                                        case -200:
                                                                                                                            strA = "目录为空";
                                                                                                                            break;
                                                                                                                        case -199:
                                                                                                                            strA = "更新 SD 卡状态";
                                                                                                                            break;
                                                                                                                        default:
                                                                                                                            switch (i) {
                                                                                                                                case -162:
                                                                                                                                    strA = "完成(正运行)";
                                                                                                                                    break;
                                                                                                                                case -161:
                                                                                                                                    strA = "需要下载2";
                                                                                                                                    break;
                                                                                                                                case -160:
                                                                                                                                    strA = "需要下载";
                                                                                                                                    break;
                                                                                                                                default:
                                                                                                                                    strA = androidx.appcompat.view.menu.c.a(i, "Unknown ");
                                                                                                                                    break;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                    }
                                                                                                                    break;
                                                                                                            }
                                                                                                            break;
                                                                                                    }
                                                                                                    break;
                                                                                            }
                                                                                            break;
                                                                                    }
                                                                                    break;
                                                                            }
                                                                            break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            strA = "MD5 不匹配";
        }
        return h0.a.contains(Integer.valueOf(i)) ? com.uc.webview.base.io.f.a(strA, "*") : strA;
    }
}
